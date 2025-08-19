package X;

import Y.ATListenerS644S0100000_38;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.dialog.vm.CFSelectPanelCombineViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.117c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194905117c extends Fragment implements SceneInterface {
    public static final /* synthetic */ int l = 0;
    public C117Y c;
    public CFSelectPanelCombineViewModel d;
    public C194903117a e;
    public RecyclerView f;
    public C1067510dmE g;
    public DmtStatusView h;
    public View j;
    public EditText k;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/closefriends/dialog/fragment/CloseFriendSearchFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CloseFriendSearchFragment";
    }

    public final void hideSoftInput() {
        Object systemService;
        InputMethodManager inputMethodManager;
        FragmentActivity activity = getActivity();
        IBinder windowToken = null;
        if (activity != null) {
            systemService = activity.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            EditText editText = this.k;
            if (editText != null) {
                windowToken = editText.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        FrameLayout frameLayout;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_f_res_0x7f0a1999);
        this.k = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a1992);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c___res_0x7f0a1990);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 181));
        }
        this.h = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_4);
        final Context context = getContext();
        C1067510dmE c1067510dmE = null;
        if (context != null) {
            frameLayout = new FrameLayout(context) { // from class: X.03wb
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context, null, 0);
                    Intrinsics.checkNotNullParameter(context, "context");
                    View.inflate(context, R.layout.__res_0x7f0d12eb, this);
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.di.ui.CFSelectPanelSearchEmptyView", "com_ss_android_ugc_aweme_closefriends_dialog_ui_CFSelectPanelSearchEmptyView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            };
        } else {
            frameLayout = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyView(frameLayout);
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView != null) {
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c_3);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext(), 1, false);
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            c1067510dmE = new C1067510dmE(parentFragment, this.c);
            c1067510dmE.setShowFooter(false);
        }
        this.g = c1067510dmE;
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c1067510dmE);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3_l_res_0x7f0ac420);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ATListenerS644S0100000_38(this, 0));
        }
        Fragment parentFragment2 = getParentFragment();
        if (parentFragment2 != null) {
            this.d = C1069780dpt.LIZ(parentFragment2);
            this.e = C194909117g.LIZ(parentFragment2);
        }
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel = this.d;
        if (cFSelectPanelCombineViewModel != null && (mutableLiveData4 = cFSelectPanelCombineViewModel.l) != null) {
            mutableLiveData4.observe(getViewLifecycleOwner(), new C508010JpM(new ALambdaS922S0100000_38(this, 184)));
        }
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel2 = this.d;
        if (cFSelectPanelCombineViewModel2 != null && (mutableLiveData3 = cFSelectPanelCombineViewModel2.r) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new C508010JpM(new ALambdaS922S0100000_38(this, 185)));
        }
        C194903117a c194903117a = this.e;
        if (c194903117a != null && (mutableLiveData2 = c194903117a.c) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new C508010JpM(new ALambdaS922S0100000_38(this, 182)));
        }
        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel3 = this.d;
        if (cFSelectPanelCombineViewModel3 != null && (mutableLiveData = cFSelectPanelCombineViewModel3.o) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C508010JpM(new ALambdaS922S0100000_38(this, 183)));
        }
        EditText editText = this.k;
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.117b
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    List<C1033440ctH> list;
                    boolean z;
                    MutableLiveData mutableLiveData5;
                    C1080120e6Z.LIZ("cf_panel_search_fra: afterTextChanged");
                    C194903117a c194903117a2 = this.a.e;
                    if (c194903117a2 != null) {
                        String word = String.valueOf(editable);
                        CFSelectPanelCombineViewModel cFSelectPanelCombineViewModel4 = this.a.d;
                        if (cFSelectPanelCombineViewModel4 != null && (mutableLiveData5 = cFSelectPanelCombineViewModel4.l) != null) {
                            list = (List) mutableLiveData5.getValue();
                        } else {
                            list = null;
                        }
                        Intrinsics.checkNotNullParameter(word, "word");
                        if (list != null && !list.isEmpty()) {
                            z = false;
                        } else {
                            z = true;
                        }
                        if (z) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("search, ");
                            sb.append(word);
                            sb.append(", but data list is null");
                            String strRelease = StringBuilderCache.release(sb);
                            SocialLog socialLog = SocialLog.LIZ;
                            SocialLog.LJ(6, "cf_select_panel", strRelease, null);
                            return;
                        }
                        if (word.length() != 0 && !StringsKt__StringsKt.isBlank(word)) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("search, ");
                            sb2.append(word);
                            C1080120e6Z.LIZ(StringBuilderCache.release(sb2));
                            String string = StringsKt__StringsKt.trim((CharSequence) word).toString();
                            Locale ROOT = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                            String lowerCase = string.toLowerCase(ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : list) {
                                User user = ((C1033440ctH) obj).LIZ;
                                if (user != null && (C194903117a.Yk1(user.getNickname(), lowerCase) || C194903117a.Yk1(UserNameUtils.LIZLLL(user), lowerCase) || C194903117a.Yk1(C10W6.LIZLLL(user), lowerCase))) {
                                    arrayList.add(obj);
                                }
                            }
                            c194903117a2.a.setValue(arrayList);
                            return;
                        }
                        C1080120e6Z.LIZ("search, search word and input null");
                        c194903117a2.Zk1(list);
                    }
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    C1080120e6Z.LIZ("cf_panel_search_fra: beforeTextChanged");
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    C1080120e6Z.LIZ("cf_panel_search_fra: onTextChanged");
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12ec, viewGroup, false);
    }
}
