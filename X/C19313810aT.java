package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS36S0300000_38;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.LayoutParamsExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.mate.add.MateButton;
import com.ss.android.ugc.aweme.mate.add.dialog.AddMateEditText;
import com.ss.android.ugc.aweme.mate.experiment.MateApplyMessageTitleSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.10aT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19313810aT extends FrameLayout {
    public User a;
    public final ViewGroup b;
    public final SmartAvatarBorderView c;
    public final SmartAvatarBorderView d;
    public final LottieAnimationView e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final AddMateEditText i;
    public final DuxTextView j;
    public final AddMateEditText k;
    public final ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxTextView f3939m;
    public final MateButton n;
    public final DuxTextView o;
    public String p;
    public String q;
    public String r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f3940t;
    public final String u;

    public final void LIZ() {
        RelationLog.i(this.u, "hideWillFollowHint called");
        DuxTextView duxTextView = this.o;
        if (duxTextView != null) {
            ViewExtensionsKt.makeGone(duxTextView);
        }
        MateButton mateButton = this.n;
        if (mateButton != null) {
            LayoutParamsExtKt.setLayoutMarginBottom(mateButton, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
    }

    public final EditText getInitFocusView() {
        Integer numValueOf;
        String str = this.u;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getInitFocusView called, applyInput visibility: ");
        AddMateEditText addMateEditText = this.i;
        if (addMateEditText != null) {
            numValueOf = Integer.valueOf(addMateEditText.getVisibility());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        RelationLog.i(str, StringBuilderCache.release(sb));
        AddMateEditText addMateEditText2 = this.i;
        if (addMateEditText2 == null || addMateEditText2.getVisibility() != 0) {
            return null;
        }
        return this.i.getInputView();
    }

    public final void setSubmitAction(Function1<? super C19312210aD, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        RelationLog.i(this.u, "setSubmitAction called");
        MateButton mateButton = this.n;
        if (mateButton != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mateButton, new ACListenerS36S0300000_38(mateButton, this, action, 6));
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mat1.add25.di.AddMatePanelView", "com_ss_android_ugc_aweme_mate_add_dialog_AddMatePanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19313810aT(Context context) {
        DuxTextView duxTextView;
        DuxTextView duxTextView2;
        DuxTextView duxTextView3;
        AddMateEditText addMateEditText;
        DuxTextView duxTextView4;
        ViewGroup viewGroup;
        DuxTextView duxTextView5;
        DuxTextView duxTextView6;
        MateButton mateButton;
        AddMateEditText addMateEditText2;
        ViewGroup viewGroup2;
        SmartAvatarBorderView smartAvatarBorderView;
        SmartAvatarBorderView smartAvatarBorderView2;
        LottieAnimationView lottieAnimationView;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3940t = "";
        this.u = "Social_Friends_AddMatePanelView";
        RelationLog.i("Social_Friends_AddMatePanelView", "init called");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d12d7, this);
        if (viewInflate != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3fv_res_0x7f0abf43);
        } else {
            duxTextView = null;
        }
        this.f = duxTextView;
        if (viewInflate != null && (duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3ca_res_0x7f0abeb6)) != null) {
            duxTextView2.setText(BrandService.INSTANCE.getString(R.string.__res_0x7f11569b));
        } else {
            duxTextView2 = null;
        }
        this.g = duxTextView2;
        if (viewInflate != null) {
            duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3fh_res_0x7f0abf35);
        } else {
            duxTextView3 = null;
        }
        this.h = duxTextView3;
        if (viewInflate != null) {
            addMateEditText = (AddMateEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qla);
        } else {
            addMateEditText = null;
        }
        this.i = addMateEditText;
        if (addMateEditText != null) {
            addMateEditText.setMaxLength(45);
            addMateEditText.setHint("我是 ...");
        }
        if (viewInflate != null) {
            duxTextView4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3fx_res_0x7f0abf45);
        } else {
            duxTextView4 = null;
        }
        this.j = duxTextView4;
        if (viewInflate != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p90);
        } else {
            viewGroup = null;
        }
        this.l = viewGroup;
        if (viewInflate != null) {
            duxTextView5 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1r7_res_0x7f0ab49c);
        } else {
            duxTextView5 = null;
        }
        this.f3939m = duxTextView5;
        if (viewInflate != null) {
            duxTextView6 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1_0_res_0x7f0ab7e0);
            mateButton = (MateButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.blr);
        } else {
            duxTextView6 = null;
            mateButton = null;
        }
        this.n = mateButton;
        if (viewInflate != null) {
            addMateEditText2 = (AddMateEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.vym);
        } else {
            addMateEditText2 = null;
        }
        this.k = addMateEditText2;
        if (viewInflate != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.axg);
        } else {
            viewGroup2 = null;
        }
        this.b = viewGroup2;
        if (viewInflate != null) {
            smartAvatarBorderView = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kq5);
        } else {
            smartAvatarBorderView = null;
        }
        this.c = smartAvatarBorderView;
        if (viewInflate != null) {
            smartAvatarBorderView2 = (SmartAvatarBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kam);
        } else {
            smartAvatarBorderView2 = null;
        }
        this.d = smartAvatarBorderView2;
        if (viewInflate != null) {
            lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.axf);
        } else {
            lottieAnimationView = null;
        }
        this.e = lottieAnimationView;
        this.o = viewInflate != null ? (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gmv) : null;
        if (duxTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS16S0200000_2(duxTextView6, this, 778));
        }
        if (mateButton != null) {
            mateButton.setText("发送");
        }
        if (duxTextView3 != null) {
            duxTextView3.setText((String) MateApplyMessageTitleSetting.LIZ.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x02f9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.profile.model.User r12, java.lang.String r13, java.lang.String r14, java.lang.String r15) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 764
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19313810aT.LIZIZ(com.ss.android.ugc.aweme.profile.model.User, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
