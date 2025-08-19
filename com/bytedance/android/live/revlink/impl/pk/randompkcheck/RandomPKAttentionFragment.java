package com.bytedance.android.live.revlink.impl.pk.randompkcheck;

import X.AnonymousClass1768;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C176G;
import X.C176L;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C17PT;
import X.C20864516e0;
import X.C20876716fy;
import X.C20887816hl;
import X.C20901916k2;
import X.C20954316sU;
import X.C20982616x3;
import X.C20985616xX;
import X.C210030170v;
import X.C210031170w;
import X.C21223317um;
import X.C658270Pl8;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1461790o2A;
import X.InterfaceC15980067j;
import X.InterfaceC1641530si4;
import X.InterfaceC1641620siD;
import X.InterfaceC1642330sjM;
import X.InterfaceC20862616dh;
import X.InterfaceC20867216eR;
import X.InterfaceC20946916rI;
import X.InterfaceC20981816wv;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS44S0110000_43;
import Y.AObjectS830S0100000_43;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.Switch;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.platform.hybrid.api.HybridType;
import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKAttentionFragment;
import com.bytedance.android.live.uikit.rtl.AutoRTLImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.DouyinLoadingLayout;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RandomPKAttentionFragment extends LiveDialogFragment {
    public static final C176L Companion = new Object() { // from class: X.176L
    };
    public Switch attentionSwitch;
    public C20982616x3 autoMatchParams;
    public ViewGroup fragmentContainer;
    public Boolean fromJsb;
    public C17MI hybridCard;
    public DouyinLoadingLayout loadingView;
    public TextView mAgreeBtn;
    public FrameLayout mAgreeBtnContainer;
    public AutoRTLImageView mBackBtn;
    public ViewGroup mHybridContainer;
    public RandomMatchCheckSource source;
    public FrameLayout switchContainer;
    public final CompositeDisposable cd = new CompositeDisposable();
    public String jsbMatchInfo = "";

    public static final boolean onViewCreated$lambda$2() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/randompkcheck/RandomPKAttentionFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "RandomPKAttentionFragment";
    }

    public final C20982616x3 getAutoMatchParams() {
        return this.autoMatchParams;
    }

    public final Boolean getFromJsb() {
        return this.fromJsb;
    }

    public final String getJsbMatchInfo() {
        return this.jsbMatchInfo;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.cd.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideKeyBoard() {
        Dialog dialog;
        View currentFocus;
        Dialog dialog2 = getDialog();
        Context context = getContext();
        if (dialog2 != null && context != null && (dialog = getDialog()) != null && (currentFocus = dialog.getCurrentFocus()) != null) {
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
            }
        }
    }

    private final void initSwitch() {
        Switch r1 = this.attentionSwitch;
        if (r1 != null) {
            r1.setClickable(false);
        }
        Switch r12 = this.attentionSwitch;
        if (r12 != null) {
            C210030170v.d.getClass();
            r12.setChecked(!C210031170w.LIZIZ());
        }
        FrameLayout frameLayout = this.switchContainer;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS80S0100000_43(this, 107));
        }
    }

    private final void loadAttentionWebView() {
        DouyinLoadingLayout douyinLoadingLayout = this.loadingView;
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.setVisibility(0);
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        C20887816hl c20887816hl = C20887816hl.LIZ;
        c20887816hl.getClass();
        this.hybridCard = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(context, Uri.parse((String) C20887816hl.LIZLLL.getValue(c20887816hl, C20887816hl.LIZIZ[1])), new AObjectS332S0100000_43(this, 246));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAgreeBtnClick() {
        String connection_type = C20876716fy.LIZIZ(this.source);
        Intrinsics.checkNotNullParameter(connection_type, "connection_type");
        HashMap map = new HashMap();
        map.put("connection_type", connection_type);
        C20876716fy.LIZ(map);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_randommatch_announcement_bottom_agree", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            updataAutoConfirm(true, new AObjectS332S0100000_43(this, 248));
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public final void setAutoMatchParams(C20982616x3 c20982616x3) {
        this.autoMatchParams = c20982616x3;
    }

    public final void setFromJsb(Boolean bool) {
        this.fromJsb = bool;
    }

    public final void setJsbMatchInfo(String str) {
        this.jsbMatchInfo = str;
    }

    private final HybridType getType(C17MI c17mi) {
        C17NE<?> c17neM8;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            return c17neM8.jq0();
        }
        return null;
    }

    public static final Unit initSwitch$lambda$11$lambda$10(boolean z) {
        C210030170v.d.getClass();
        C210031170w.LIZJ(false, true);
        return Unit.INSTANCE;
    }

    public static final Unit initSwitch$lambda$11$lambda$7(boolean z) {
        C210030170v.d.getClass();
        C210031170w.LIZJ(true, true);
        return Unit.INSTANCE;
    }

    public static final Unit updataAutoConfirm$lambda$15(Throwable th) {
        C21223317um.LIZJ(4, "randon_pk_attention_fragment", "on confirm autocheck error", null);
        return Unit.INSTANCE;
    }

    @JvmStatic
    public static final RandomPKAttentionFragment newInstance(RandomMatchCheckSource source) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        RandomPKAttentionFragment randomPKAttentionFragment = new RandomPKAttentionFragment();
        randomPKAttentionFragment.source = source;
        return randomPKAttentionFragment;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        dialogOnCreateDialog.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.176H
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                this.a.hideKeyBoard();
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, C1621630sBy.LIZJ(484.0f));
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
            window.setWindowAnimations(R.style.__res_0x7f120ba7);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtZk1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        super.onCreate(bundle);
        C210030170v.d.getClass();
        C210030170v c210030170vLIZ = C210031170w.LIZ();
        if (c210030170vLIZ != null && (interfaceC1162204ZtZk1 = c210030170vLIZ.Zk1()) != null && (observableOnValueChanged = interfaceC1162204ZtZk1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 247), 501))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
    }

    public static final Unit loadAttentionWebView$lambda$22(RandomPKAttentionFragment randomPKAttentionFragment, InterfaceC1641530si4 createCardOrNull) {
        Intrinsics.checkNotNullParameter(createCardOrNull, "$this$createCardOrNull");
        createCardOrNull.LJ(new AObjectS332S0100000_43(randomPKAttentionFragment, 250));
        return Unit.INSTANCE;
    }

    public static final Unit loadAttentionWebView$lambda$22$lambda$21(RandomPKAttentionFragment randomPKAttentionFragment, InterfaceC1641620siD componentLifecycle) {
        Intrinsics.checkNotNullParameter(componentLifecycle, "$this$componentLifecycle");
        componentLifecycle.LIZIZ(new AObjectS332S0100000_43(randomPKAttentionFragment, 249));
        componentLifecycle.LIZJ(new AObjectS830S0100000_43(randomPKAttentionFragment, 5));
        return Unit.INSTANCE;
    }

    public static final Unit onCreate$lambda$0(RandomPKAttentionFragment randomPKAttentionFragment, Boolean bool) {
        FrameLayout frameLayout;
        Switch r1 = randomPKAttentionFragment.attentionSwitch;
        if (r1 != null) {
            r1.setChecked(!bool.booleanValue());
        }
        if (bool.booleanValue() && (frameLayout = randomPKAttentionFragment.mAgreeBtnContainer) != null) {
            frameLayout.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static final Unit loadAttentionWebView$lambda$22$lambda$21$lambda$19(RandomPKAttentionFragment randomPKAttentionFragment, View view) {
        ViewGroup viewGroup;
        WebView webView;
        C17MI c17mi = randomPKAttentionFragment.hybridCard;
        View viewMd = null;
        if (c17mi != null) {
            viewMd = c17mi.Md();
        }
        if (randomPKAttentionFragment.getType(randomPKAttentionFragment.hybridCard) == HybridType.H5 && (view instanceof WebView) && (webView = (WebView) view) != null) {
            webView.setBackgroundColor(0);
        }
        ViewGroup viewGroup2 = randomPKAttentionFragment.mHybridContainer;
        if (viewGroup2 != null && viewGroup2.indexOfChild(viewMd) == -1 && (viewGroup = randomPKAttentionFragment.mHybridContainer) != null) {
            viewGroup.addView(viewMd);
        }
        DouyinLoadingLayout douyinLoadingLayout = randomPKAttentionFragment.loadingView;
        if (douyinLoadingLayout != null) {
            douyinLoadingLayout.setVisibility(8);
        }
        return Unit.INSTANCE;
    }

    public static final Unit onAgreeBtnClick$lambda$18(RandomPKAttentionFragment randomPKAttentionFragment, boolean z) {
        Switch r1 = randomPKAttentionFragment.attentionSwitch;
        if (r1 != null) {
            r1.setChecked(false);
        }
        FrameLayout frameLayout = randomPKAttentionFragment.mAgreeBtnContainer;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        C210030170v.d.getClass();
        C210031170w.LIZJ(true, true);
        if (Intrinsics.areEqual(randomPKAttentionFragment.fromJsb, Boolean.TRUE)) {
            AnonymousClass1768.LJIJJLI(true);
            InterfaceC20862616dh.a2.getClass();
            C20985616xX c20985616xXLIZ = C20864516e0.LIZ();
            if (c20985616xXLIZ != null) {
                String str = randomPKAttentionFragment.jsbMatchInfo;
                if (str == null) {
                    str = "";
                }
                c20985616xXLIZ.al1(str);
            }
            randomPKAttentionFragment.dismiss();
            return Unit.INSTANCE;
        }
        C20982616x3 c20982616x3 = randomPKAttentionFragment.autoMatchParams;
        if (c20982616x3 != null) {
            InterfaceC20946916rI interfaceC20946916rILJJIL = C20901916k2.LJJIL();
            if (interfaceC20946916rILJJIL != null) {
                interfaceC20946916rILJJIL.LIZLLL(c20982616x3);
            }
        } else {
            C210031170w.LIZLLL("announcement_bottom");
        }
        C210031170w.LIZLLL("announcement_bottom");
        randomPKAttentionFragment.dismiss();
        return Unit.INSTANCE;
    }

    private final void updataAutoConfirm(boolean z, Function1<? super Boolean, Unit> function1) {
        IRoom room;
        String secUid;
        Disposable disposableSubscribe;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            HashMap map = new HashMap();
            map.put("auto_confirm", Boolean.valueOf(z));
            InterfaceC20981816wv interfaceC20981816wvLIZ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ);
            long id = room.getId();
            IBaseUser owner = room.getOwner();
            if (owner != null) {
                secUid = owner.getSecUid();
            } else {
                secUid = null;
            }
            Observable observableLJJIJLIJ = interfaceC20981816wvLIZ.LJJIJLIJ(14, secUid, id, map);
            if (observableLJJIJLIJ != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable observableCompose = observableLJJIJLIJ.compose(new C945080aal());
                if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS44S0110000_43(function1, z, 2), 499), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(126), LivePhotoEditExperiments.DEFAULT))) != null) {
                    RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void initSwitch$lambda$11(RandomPKAttentionFragment randomPKAttentionFragment, View view) {
        boolean z;
        Switch r0 = randomPKAttentionFragment.attentionSwitch;
        if (r0 != null && r0.isChecked()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C210030170v.d.getClass();
            String currentUserId = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId();
            if (currentUserId == null) {
                currentUserId = "0";
            }
            Boolean bool = (Boolean) ((HashMap) AnonymousClass1768.LJJLIIIJLLLLLLLZ.getValue(null, AnonymousClass1768.LIZ[65])).get(currentUserId);
            if (bool != null && bool.booleanValue()) {
                C20876716fy.LIZLLL(C20876716fy.LIZJ(randomPKAttentionFragment.source), ProfileManager.VERSION);
                randomPKAttentionFragment.updataAutoConfirm(true, new AObjectS134S0000000_43(NitaOptAB.OPEN_ALL));
                return;
            }
            C20876716fy.LIZLLL(C20876716fy.LIZJ(randomPKAttentionFragment.source), "0");
            C176G c176g = RandomPKCheckFragment.Companion;
            RandomMatchCheckSource randomMatchCheckSource = RandomMatchCheckSource.AttentionFragment;
            RandomMatchCheckSource randomMatchCheckSource2 = randomPKAttentionFragment.source;
            Boolean bool2 = Boolean.FALSE;
            c176g.getClass();
            RandomPKCheckFragment randomPKCheckFragmentLIZ = C176G.LIZ(randomMatchCheckSource, randomMatchCheckSource2, bool2, "");
            FragmentManager fragmentManager = randomPKAttentionFragment.getFragmentManager();
            if (fragmentManager == null) {
                return;
            }
            randomPKCheckFragmentLIZ.show(fragmentManager, "random_pk_check_fragment");
            return;
        }
        Switch r02 = randomPKAttentionFragment.attentionSwitch;
        if (r02 == null || r02.isChecked()) {
            return;
        }
        C20876716fy.LIZLLL(C20876716fy.LIZJ(randomPKAttentionFragment.source), ProfileManager.VERSION);
        randomPKAttentionFragment.updataAutoConfirm(false, new AObjectS134S0000000_43(128));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        AutoRTLImageView autoRTLImageView;
        FrameLayout frameLayout;
        String str;
        C17NE<?> c17neM8;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.176K
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return RandomPKAttentionFragment.onViewCreated$lambda$2();
            }
        });
        this.loadingView = (DouyinLoadingLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.py9);
        this.mHybridContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a6i);
        loadAttentionWebView();
        C17MI c17mi = this.hybridCard;
        if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
            c17neM8.load();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.back_btn);
        TextView textView = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof AutoRTLImageView) {
            autoRTLImageView = (AutoRTLImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        } else {
            autoRTLImageView = null;
        }
        boolean zIsChecked = true;
        if (autoRTLImageView != null) {
            autoRTLImageView.setImageDrawable(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086acd));
            LiveAccessibilityHelper.LIZIZ(autoRTLImageView, "返回", true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS80S0100000_43(this, 108));
        } else {
            autoRTLImageView = null;
        }
        this.mBackBtn = autoRTLImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._9x_res_0x7f0a05f0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        } else {
            frameLayout = null;
        }
        this.mAgreeBtnContainer = frameLayout;
        RandomMatchCheckSource randomMatchCheckSource = this.source;
        if (randomMatchCheckSource == RandomMatchCheckSource.Setting) {
            if (frameLayout != null) {
                frameLayout.setVisibility(8);
            }
        } else {
            String connection_type = C20876716fy.LIZIZ(randomMatchCheckSource);
            Intrinsics.checkNotNullParameter(connection_type, "connection_type");
            HashMap map = new HashMap();
            map.put("connection_type", connection_type);
            C20876716fy.LIZ(map);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_randommatch_announcement_bottom_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._9w_res_0x7f0a05ef);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof TextView) {
            textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        }
        this.mAgreeBtn = textView;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS80S0100000_43(this, 109));
        }
        this.switchContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a6h);
        this.attentionSwitch = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zng);
        initSwitch();
        Switch r0 = this.attentionSwitch;
        if (r0 != null) {
            zIsChecked = r0.isChecked();
        }
        String source = C20876716fy.LIZJ(this.source);
        Intrinsics.checkNotNullParameter(source, "source");
        HashMap map2 = new HashMap();
        if (zIsChecked) {
            str = "on";
        } else {
            str = "off";
        }
        map2.put("status", str);
        map2.put("source", source);
        C20876716fy.LIZ(map2);
        C1148580fsz c1148580fsz2 = new C1148580fsz();
        new C1148680ft9(c1148580fsz2.LIZ).LIZIZ(map2);
        RevenueGlobalScope.Companion companion2 = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF2 = ScopeManager.LJFF(companion2, InterfaceC20867216eR.class);
        if (objLJFF2 != null) {
            ((InterfaceC20867216eR) objLJFF2).LLIZLLLIL("livesdk_randommatch_announcements_show", c1148580fsz2.LIZIZ, c1148580fsz2.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d4095, viewGroup);
    }

    public static final Unit updataAutoConfirm$lambda$13(Function1 function1, boolean z, ExtraResponse extraResponse) {
        C21223317um.LIZJ(4, "randon_pk_attention_fragment", "on confirm autocheck succeed", null);
        function1.invoke(Boolean.valueOf(z));
        return Unit.INSTANCE;
    }

    public static final Unit loadAttentionWebView$lambda$22$lambda$21$lambda$20(RandomPKAttentionFragment randomPKAttentionFragment, View view, String str, String str2) {
        ViewGroup viewGroup = randomPKAttentionFragment.mHybridContainer;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        return Unit.INSTANCE;
    }
}
