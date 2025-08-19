package X;

import Y.AContinuationS683S0100000_38;
import Y.AObjectS327S0100000_38;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.titlebar.ButtonTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.livedata.LiveDataBus;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.api.RemarkApi;
import com.ss.android.ugc.aweme.profile.model.CommitRemarkNameResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.MultilineInputFragment_ViewBinding;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.aweme.utils.permission.AwemePermissionUtils;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;

/* renamed from: X.10ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19340810ep extends AmeBaseFragment {
    public static final /* synthetic */ int s = 0;
    public ButtonTitleBar c;
    public EditText d;
    public ImageView e;
    public TextView f;
    public RelativeLayout g;
    public DmtTextView h;
    public DmtTextView j;
    public int k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public RemarkApi f3944m;
    public String n;
    public String o;
    public String p;
    public User q;
    public boolean r;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/ui/MultilineInputFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MultilineInputFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        KeyboardUtils.dismissKeyboard(this.d);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.d.requestFocus();
        KeyboardUtils.LIZIZ(this.d);
    }

    public final void onClick(View view) {
        if (view.getId() == R.id.back_btn) {
            if (getActivity() != null) {
                getActivity().onBackPressed();
                return;
            }
            return;
        }
        if (view.getId() == R.id.right_btn) {
            if (this.r) {
                String string = this.d.getText().toString();
                InterfaceC19305110Xu interfaceC19305110XuRemarkNameService = RelationService.INSTANCE.remarkNameService();
                AObjectS327S0100000_38 aObjectS327S0100000_38 = new AObjectS327S0100000_38(this, 21);
                C10XW c10xw = new C10XW();
                aObjectS327S0100000_38.invoke(c10xw);
                interfaceC19305110XuRemarkNameService.LJFF(new C19304810Xr(c10xw));
                C556160Lkp.LIZ.LJJJJLI(new C19340310ek(string, this.n, this.q.getSecUid(), "", "", 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<CommitRemarkNameResponse>() { // from class: X.10ej
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable disposable) {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable th) {
                        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11774b).show();
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(CommitRemarkNameResponse commitRemarkNameResponse) {
                        CommitRemarkNameResponse commitRemarkNameResponse2 = commitRemarkNameResponse;
                        if (commitRemarkNameResponse2.LIZ()) {
                            this.a.q.setRemarkName(commitRemarkNameResponse2.remarkName);
                            if (IMProxy.get().getContactService().LJI()) {
                                IMProxy.get().getContactService().LJIILLIIL(IMProxy.get().getContactService().convert(this.a.q));
                            } else {
                                IMProxy.get().getContactService().LJJIJ(IMProxy.get().getContactService().convert(this.a.q));
                            }
                        } else if (commitRemarkNameResponse2.statusCode == 2550) {
                            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f1175c7).show();
                        } else {
                            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), commitRemarkNameResponse2.statusMsg).show();
                        }
                        if (this.a.getActivity() != null) {
                            this.a.getActivity().onBackPressed();
                        }
                    }
                });
            } else {
                LiveDataBus liveDataBus = LiveDataBus.get();
                liveDataBus.getClass();
                liveDataBus.with("aweme.main.profile.multi_line_input.remark_name", Object.class).postValue(this.d.getText().toString());
            }
            this.c.getEndBtn().setAlpha(0.34f);
            this.c.getEndBtn().setEnabled(false);
            if (getActivity() == null || this.r) {
                return;
            }
            getActivity().onBackPressed();
            return;
        }
        if (view.getId() == R.id.mqw) {
            this.d.setText("");
            return;
        }
        if (view.getId() != R.id._2_z_res_0x7f0abddf || TextUtils.isEmpty(this.o)) {
            return;
        }
        String str = this.o;
        if (Character.codePointCount(str, 0, str.length()) > this.k) {
            String str2 = this.o;
            this.o = str2.substring(str2.offsetByCodePoints(0, 0), this.o.offsetByCodePoints(0, this.k));
        }
        this.d.setText(this.o);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("action_type", "click");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_name_notice", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.MultilineInputFragment", "com.ss.android.ugc.aweme.profile.ui.MultilineInputFragment", "onClick", "(Landroid/view/View;)V", "0");
        this.g.animate().alpha(0.0f).setDuration(50L);
        this.j.setClickable(false);
        this.f.animate().alpha(1.0f).setDuration(50L).setStartDelay(50L);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String secUid;
        this.mUnBinder = new MultilineInputFragment_ViewBinding(this, view);
        super.onViewCreated(view, bundle);
        this.c.setTitle(getArguments().getInt("titleId"));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lyp)).setText(getArguments().getInt("inputTypeNameId"));
        this.d.setHint(getArguments().getInt("inputHintId"));
        this.d.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.10er
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (keyEvent != null && keyEvent.getKeyCode() == 66) {
                    return true;
                }
                return false;
            }
        });
        this.g.setAlpha(0.0f);
        this.j.setClickable(false);
        this.d.addTextChangedListener(new SimpleTextWatcher() { // from class: X.10eq
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String strSubstring;
                if (this.a.isViewValid() && this.a.getActivity() != null) {
                    int iCodePointCount = Character.codePointCount(editable, 0, editable.length());
                    C19340810ep c19340810ep = this.a;
                    if (iCodePointCount > c19340810ep.k) {
                        FragmentActivity activity = c19340810ep.getActivity();
                        C19340810ep c19340810ep2 = this.a;
                        DmtToast.makeNegativeToast(activity, c19340810ep2.getString(R.string.__res_0x7f1156d5, String.valueOf(c19340810ep2.k))).show();
                        int selectionEnd = Selection.getSelectionEnd(editable);
                        String string = editable.toString();
                        String strSubstring2 = "";
                        if (selectionEnd == 0) {
                            strSubstring = "";
                        } else {
                            strSubstring = string.substring(0, selectionEnd);
                        }
                        if (selectionEnd != string.length()) {
                            strSubstring2 = string.substring(selectionEnd);
                        }
                        int iCodePointCount2 = Character.codePointCount(strSubstring2, 0, strSubstring2.length());
                        StringBuilder sb = new StringBuilder();
                        int i = this.a.k - iCodePointCount2;
                        for (int i2 = 0; i2 < i; i2++) {
                            sb.append(Character.toChars(Character.codePointAt(strSubstring, sb.length())));
                        }
                        sb.append(strSubstring2);
                        this.a.d.setText(sb.toString());
                        Selection.setSelection(this.a.d.getText(), Math.min(this.a.d.length() - strSubstring2.length(), this.a.d.length()));
                        C19340810ep c19340810ep3 = this.a;
                        c19340810ep3.f.setText(c19340810ep3.getString(R.string.__res_0x7f1111f4, Integer.valueOf(Character.codePointCount(c19340810ep3.d.getText(), 0, this.a.d.length())), Integer.valueOf(this.a.k)));
                    } else {
                        c19340810ep.f.setText(c19340810ep.getString(R.string.__res_0x7f1111f4, Integer.valueOf(iCodePointCount), Integer.valueOf(this.a.k)));
                    }
                    C19340810ep c19340810ep4 = this.a;
                    String string2 = c19340810ep4.d.getText().toString();
                    if (!TextUtils.equals(string2, c19340810ep4.l) && (string2.length() == 0 || string2.trim().length() > 0)) {
                        C19340810ep c19340810ep5 = this.a;
                        c19340810ep5.c.getEndBtn().setAlpha(1.0f);
                        c19340810ep5.c.getEndBtn().setEnabled(true);
                    } else {
                        C19340810ep c19340810ep6 = this.a;
                        c19340810ep6.c.getEndBtn().setAlpha(0.34f);
                        c19340810ep6.c.getEndBtn().setEnabled(false);
                    }
                    if (editable.length() > 0) {
                        this.a.e.setVisibility(0);
                    } else {
                        this.a.e.setVisibility(8);
                    }
                }
            }
        });
        String str = this.l;
        if (Character.codePointCount(str, 0, str.length()) > this.k) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < this.k; i++) {
                sb.append(Character.toChars(Character.codePointAt(this.l, sb.length())));
            }
            this.d.setText(sb.toString());
        } else {
            this.d.setText(this.l);
        }
        if (TextUtils.isEmpty(this.d.getText()) && AwemePermissionUtils.LIZ(getActivity(), new String[]{"android.permission.READ_CONTACTS"})) {
            if (this.f3944m == null) {
                this.f3944m = (RemarkApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(Api.LIZIZ).create(RemarkApi.class);
            }
            RemarkApi remarkApi = this.f3944m;
            String str2 = this.n;
            User user = this.q;
            if (user != null && user.getSecUid() != null) {
                secUid = this.q.getSecUid();
            } else {
                secUid = "";
            }
            remarkApi.getContackBookRemarkName(str2, secUid).continueWith(new AContinuationS683S0100000_38(this, 12), Task.UI_THREAD_EXECUTOR);
        }
    }

    public static C19340810ep uV(String str, String str2, Bundle bundle) {
        bundle.putInt("titleId", R.string.__res_0x7f112a3e);
        bundle.putInt("inputTypeNameId", R.string.__res_0x7f1175c6);
        bundle.putInt("inputHintId", R.string.__res_0x7f11682b);
        bundle.putInt("inputMaxLength", 20);
        bundle.putString("defaultInputText", str);
        bundle.putString("userId", str2);
        C19340810ep c19340810ep = new C19340810ep();
        c19340810ep.setArguments(bundle);
        return c19340810ep;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2ab3, viewGroup, false);
        this.q = (User) getArguments().getSerializable("user");
        this.r = getArguments().getBoolean("need_commit_remark_immediate", false);
        this.k = getArguments().getInt("inputMaxLength", 0);
        String str = "";
        String string = getArguments().getString("defaultInputText", "");
        this.l = string;
        if (string != null) {
            str = string;
        }
        this.l = str;
        this.n = getArguments().getString("userId");
        String string2 = getArguments().getString("enter_from");
        this.p = string2;
        if (TextUtils.isEmpty(string2)) {
            this.p = "others_homepage";
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
