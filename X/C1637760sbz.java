package X;

import Y.ACListenerS53S0100000_16;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GiftIconMaskView;
import com.bytedance.android.livesdk.gift.vs.tray.view.VSGiftTrayAnimationView$normalGiftAnimationCallback$1;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sbz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637760sbz extends FrameLayout {
    public long a;
    public Animator b;
    public boolean c;
    public NormalGiftMessage d;
    public Disposable e;
    public boolean f;
    public final InterfaceC1637790sc2 g;
    public final InterfaceC1637730sbw h;
    public InterfaceC1637740sbx i;
    public InterfaceC1637940scH j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f3522m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f3523t;
    public final Lazy u;
    public final Lazy v;
    public final Lazy w;
    public final Lazy x;
    public final VSGiftTrayAnimationView$normalGiftAnimationCallback$1 y;

    private final HSImageView getAvatarBorderIv() {
        return (HSImageView) this.f3522m.getValue();
    }

    private final TextView getComboCount() {
        return (TextView) this.w.getValue();
    }

    private final TextView getComboCountX() {
        return (TextView) this.v.getValue();
    }

    private final View getDummyView() {
        return (View) this.r.getValue();
    }

    private final HSImageView getDynamicGiftIcon() {
        return (HSImageView) this.q.getValue();
    }

    private final TextView getGiftDescriptionTv() {
        return (TextView) this.o.getValue();
    }

    private final View getGroupBody() {
        return (View) this.s.getValue();
    }

    private final TextView getGroupCount() {
        return (TextView) this.f3523t.getValue();
    }

    private final View getLinearLayout() {
        return (View) this.x.getValue();
    }

    private final HSImageView getNormalGiftBgView() {
        return (HSImageView) this.k.getValue();
    }

    private final ImageView getUserAvatarIv() {
        return (ImageView) this.l.getValue();
    }

    private final TextView getUserNameTv() {
        return (TextView) this.n.getValue();
    }

    public final View getComboBody() {
        return (View) this.u.getValue();
    }

    public final GiftIconMaskView getGiftIconAnimationView() {
        return (GiftIconMaskView) this.p.getValue();
    }

    private final boolean getShowDynamicGiftIcon() {
        boolean z;
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        IImageModel trayDynamicImg;
        List<String> urls;
        NormalGiftMessage normalGiftMessage = this.d;
        if (normalGiftMessage != null && (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) != null && (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) != null && (trayDynamicImg = trayInfo.getTrayDynamicImg()) != null && (urls = trayDynamicImg.getUrls()) != null && !urls.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final void LIZJ() {
        LIZLLL();
        getComboCount().setText(ProfileManager.VERSION);
        getComboBody().setVisibility(8);
        setAlpha(1.0f);
        getGiftIconAnimationView().LIZJ();
    }

    public final void LIZLLL() {
        if (this.f) {
            return;
        }
        Animator animator = this.b;
        boolean z = false;
        if (animator != null && animator.isRunning()) {
            z = true;
        }
        if (z) {
            Animator animator2 = this.b;
            if (animator2 != null) {
                animator2.removeAllListeners();
            }
            Animator animator3 = this.b;
            if (animator3 != null) {
                animator3.cancel();
            }
            this.b = null;
        }
        this.i = null;
        getGiftIconAnimationView().LIZJ();
    }

    public final void setGiftControllerCallback(InterfaceC1637940scH interfaceC1637940scH) {
        this.j = interfaceC1637940scH;
    }

    public final void setShowCombo(boolean z) {
        this.c = z;
    }

    private final void setGiftMessageAndDuration(NormalGiftMessage normalGiftMessage) {
        long jLIZJ;
        if (!(normalGiftMessage instanceof C1638530sdE)) {
            jLIZJ = this.g.LJFF(C1637980scL.LJIIIIZZ(normalGiftMessage), normalGiftMessage.getTotalMoney());
        } else {
            jLIZJ = this.g.LIZJ(C1637980scL.LJIIIIZZ(normalGiftMessage), normalGiftMessage.LJIJ(false));
        }
        this.a = jLIZJ;
    }

    public final void LIZIZ(long j) {
        if (this.f) {
            return;
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        getComboCount().setText(String.valueOf(j));
        Animator animatorLIZ = this.h.LIZ(getComboBody(), this.y);
        this.b = animatorLIZ;
        if (animatorLIZ != null) {
            animatorLIZ.start();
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.tra23.v.vsg", "com_bytedance_android_livesdk_gift_vs_tray_view_VSGiftTrayAnimationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1637760sbz(Context context) {
        InterfaceC1637730sbw c1635240sXv;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = true;
        this.g = C1638780sdd.LIZ();
        if (C1646420spx.LIZ()) {
            c1635240sXv = new C1635330sY4();
        } else if (C1643510slG.LIZ() > 0) {
            c1635240sXv = new C1635270sXy();
        } else {
            c1635240sXv = new C1635240sXv();
        }
        this.h = c1635240sXv;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 193));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 194));
        this.f3522m = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 182));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 195));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 188));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 189));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 187));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 186));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, BuildConfig.VERSION_CODE));
        this.f3523t = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 191));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 183));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 185));
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 184));
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 192));
        this.y = new VSGiftTrayAnimationView$normalGiftAnimationCallback$1(this);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d4354, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getUserAvatarIv(), new ACListenerS53S0100000_16(this, 18));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04ev
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1193404ev.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1193404ev viewOnClickListenerC1193404ev, View view) {
                String simpleName;
                viewOnClickListenerC1193404ev.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1193404ev.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.tra23.v.VSGiftTrayAnimationView$2", "com_bytedance_android_livesdk_gift_vs_tray_view_VSGiftTrayAnimationView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), "font/ttlive_base_gift_combo_font.ttf");
            getComboCountX().setTypeface(typefaceCreateFromAsset);
            getComboCount().setTypeface(typefaceCreateFromAsset);
            getGroupCount().setTypeface(typefaceCreateFromAsset);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.tra23.v.vsg", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load font asset exception: ");
            sb.append(e.getMessage());
            C21223317um.LIZJ(4, "NormalGiftCombViewV2", StringBuilderCache.release(sb), null);
        }
        if (PadConfigUtils.LIZJ() || C1648180ssn.LIZ()) {
            HSImageView normalGiftBgView = getNormalGiftBgView();
            Intrinsics.checkNotNullExpressionValue(normalGiftBgView, "<get-normalGiftBgView>(...)");
            C1638160scd.LIZIZ(normalGiftBgView, C1621630sBy.LIZJ(20.0f));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0171  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setGiftMessage(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r13) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1637760sbz.setGiftMessage(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):void");
    }

    public static Bitmap LIZ(int i, int i2, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postScale(i / width, i2 / height);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, width, height, matrix, true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.gi.vs.tra23.v.vsg", "gnebit", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
