package X;

import Y.ACListenerS16S0200000_2;
import Y.AContinuationS687S0100000_42;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressApi;
import com.ss.android.ugc.aweme.miniapp_impl.address.AddressChooseDialog;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.util.concurrent.Callable;

/* renamed from: X.16ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20849516ba extends Fragment implements SceneInterface {
    public boolean c;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public AddressChooseDialog h;
    public long j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4301m;
    public EditText n;
    public EditText o;
    public DmtTextView p;
    public RelativeLayout q;
    public EditText r;
    public Button s;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp_impl/address/fragment/EditAddressFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "EditAddressFragment";
    }

    public final <T extends View> T findViewById(int i) {
        View view = getView();
        if (view != null) {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = getArguments().getBoolean("isAdd");
        this.d = getArguments().getBoolean("isFirstAdd");
        this.j = getArguments().getLong("id");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        int i;
        super.onActivityCreated(bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.he9), new ACListenerS16S0200000_2(this, this, 1295));
        TextView textView = (TextView) findViewById(R.id.gv5);
        if (this.c) {
            i = R.string.__res_0x7f1102a7;
        } else {
            i = R.string.__res_0x7f1129bf;
        }
        textView.setText(getString(i));
        this.q = (RelativeLayout) findViewById(R.id.n_4_res_0x7f0a5fc4);
        EditText editText = (EditText) findViewById(R.id.hez);
        this.n = editText;
        editText.addTextChangedListener(new TextWatcher() { // from class: X.16bb
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Button button;
                C20849516ba c20849516ba = this.a;
                if (c20849516ba.k && c20849516ba.l && c20849516ba.f4301m && c20849516ba.e > 0 && (button = c20849516ba.s) != null) {
                    button.setEnabled(true);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                if (charSequence.length() == 0) {
                    C20849516ba c20849516ba = this.a;
                    c20849516ba.k = false;
                    c20849516ba.s.setEnabled(false);
                } else {
                    C20849516ba c20849516ba2 = this.a;
                    c20849516ba2.k = true;
                    if (c20849516ba2.l && c20849516ba2.f4301m) {
                        c20849516ba2.s.setEnabled(true);
                    }
                }
                if (charSequence.toString().trim().length() > 50) {
                    this.a.n.setText(charSequence.toString().substring(0, 50));
                    this.a.n.setSelection(50);
                    DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getActivity().getString(R.string.__res_0x7f1138f3)).show();
                }
            }
        });
        EditText editText2 = (EditText) findViewById(R.id.hg8);
        this.o = editText2;
        editText2.addTextChangedListener(new TextWatcher() { // from class: X.16bc
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Button button;
                C20849516ba c20849516ba = this.a;
                if (c20849516ba.k && c20849516ba.l && c20849516ba.f4301m && c20849516ba.e > 0 && (button = c20849516ba.s) != null) {
                    button.setEnabled(true);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                if (charSequence.length() == 0) {
                    C20849516ba c20849516ba = this.a;
                    c20849516ba.l = false;
                    c20849516ba.s.setEnabled(false);
                } else {
                    this.a.l = true;
                }
                if (charSequence.toString().trim().length() > 11) {
                    this.a.o.setText(charSequence.toString().substring(0, 11));
                    this.a.o.setSelection(11);
                    DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getActivity().getString(R.string.__res_0x7f1138f7)).show();
                }
            }
        });
        DmtTextView dmtTextView = (DmtTextView) findViewById(R.id._69_res_0x7f0a0584);
        this.p = dmtTextView;
        dmtTextView.addTextChangedListener(new TextWatcher() { // from class: X.16be
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Button button;
                C20849516ba c20849516ba = this.a;
                if (c20849516ba.k && c20849516ba.l && c20849516ba.f4301m && c20849516ba.e > 0 && (button = c20849516ba.s) != null) {
                    button.setEnabled(true);
                }
            }
        });
        EditText editText3 = (EditText) findViewById(R.id.hey);
        this.r = editText3;
        editText3.addTextChangedListener(new TextWatcher() { // from class: X.16bd
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                Button button;
                C20849516ba c20849516ba = this.a;
                if (c20849516ba.k && c20849516ba.l && c20849516ba.f4301m && c20849516ba.e > 0 && (button = c20849516ba.s) != null) {
                    button.setEnabled(true);
                }
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
                if (charSequence.length() == 0) {
                    C20849516ba c20849516ba = this.a;
                    c20849516ba.f4301m = false;
                    c20849516ba.s.setEnabled(false);
                } else {
                    this.a.f4301m = true;
                }
                if (charSequence.toString().trim().length() > 50) {
                    this.a.r.setText(charSequence.toString().substring(0, 50));
                    this.a.r.setSelection(50);
                    DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getActivity().getString(R.string.__res_0x7f1138e7)).show();
                }
            }
        });
        Button button = (Button) findViewById(R.id.cnf);
        this.s = button;
        if (this.c) {
            this.k = false;
            this.l = false;
            this.f4301m = false;
            button.setEnabled(false);
        } else {
            this.k = true;
            this.l = true;
            this.f4301m = true;
            button.setEnabled(true);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.s, new DebounceOnClickListener() { // from class: X.16bZ
            {
                super(1000L);
            }

            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                final String strTrim = this.a.n.getText().toString().trim();
                if (TextUtils.isEmpty(strTrim)) {
                    DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getActivity().getString(R.string.__res_0x7f114e86)).show();
                    return;
                }
                if (strTrim.length() < 2) {
                    DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getActivity().getString(R.string.__res_0x7f1138f3)).show();
                    return;
                }
                final String strTrim2 = this.a.o.getText().toString().trim();
                if (!TextUtils.isEmpty(strTrim2) && strTrim2.length() == 11) {
                    try {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^1\\d{10}$").matcher(strTrim2).matches()) {
                            C20849516ba c20849516ba = this.a;
                            if (c20849516ba.e <= 0) {
                                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getActivity().getString(R.string.__res_0x7f114e85)).show();
                                return;
                            }
                            final String strTrim3 = c20849516ba.r.getText().toString().trim();
                            if (TextUtils.isEmpty(strTrim3)) {
                                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getActivity().getString(R.string.__res_0x7f114e84)).show();
                                return;
                            }
                            C20849516ba c20849516ba2 = this.a;
                            if (c20849516ba2.c) {
                                final long j = 0;
                                final int i2 = c20849516ba2.g;
                                Task.callInBackground(new Callable<BaseResponse>() { // from class: X.13E2
                                    @Override // java.util.concurrent.Callable
                                    public final BaseResponse call() {
                                        return AddressApi.LIZIZ(i2, j, 1, strTrim, strTrim2, strTrim3);
                                    }
                                }).continueWith(new AContinuationS687S0100000_42(c20849516ba2, 14), Task.UI_THREAD_EXECUTOR);
                                return;
                            } else {
                                final long j2 = c20849516ba2.j;
                                final int i3 = c20849516ba2.g;
                                Task.callInBackground(new Callable<BaseResponse>() { // from class: X.13E2
                                    @Override // java.util.concurrent.Callable
                                    public final BaseResponse call() {
                                        return AddressApi.LIZIZ(i3, j2, 1, strTrim, strTrim2, strTrim3);
                                    }
                                }).continueWith(new AContinuationS687S0100000_42(c20849516ba2, 14), Task.UI_THREAD_EXECUTOR);
                                return;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.add.fra.EditAddressFragment$6", "docl", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getActivity().getString(R.string.__res_0x7f114e87)).show();
                    return;
                }
                DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), this.a.getActivity().getString(R.string.__res_0x7f1138f7)).show();
            }
        });
        TextView textView2 = (TextView) findViewById(R.id._6__res_0x7f0a0586);
        View viewFindViewById = findViewById(R.id._6__res_0x7f0a0587);
        C2227381Bzp c2227381Bzp = new C2227381Bzp(this, textView2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.q, c2227381Bzp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, c2227381Bzp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, c2227381Bzp);
        if (!this.c) {
            this.n.setText(getArguments().getString("name"));
            this.o.setText(getArguments().getString("telephone"));
            DmtTextView dmtTextView2 = this.p;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getArguments().getString("province"));
            sb.append(" ");
            sb.append(getArguments().getString("city"));
            sb.append(" ");
            sb.append(getArguments().getString("district"));
            dmtTextView2.setText(StringBuilderCache.release(sb));
            this.r.setText(getArguments().getString("detail"));
            this.e = getArguments().getInt("province_code");
            this.f = getArguments().getInt("city_code");
            this.g = getArguments().getInt("district_code");
            findViewById(R.id._6__res_0x7f0a0586).setAlpha(0.0f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), R.layout.__res_0x7f0d1282, viewGroup, false);
    }
}
