package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cpi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329870Cpi extends FrameLayout {
    public static final int f;
    public static final int g;
    public static final int h;
    public static final int i;
    public static final int j;
    public static final int k;
    public static final int l;
    public final InterfaceC329980Cpt a;
    public C329910Cpm b;
    public C1067403zh c;
    public C1067403zh d;
    public boolean e;

    public final boolean getTouched() {
        return this.e;
    }

    public final ViewGroup getVideoContainer() {
        C329910Cpm c329910Cpm = this.b;
        if (c329910Cpm == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoWrapper");
            c329910Cpm = null;
        }
        return c329910Cpm.getVideoContainer();
    }

    static {
        int iLIZ = C357840Dtj.LIZ(144);
        f = iLIZ;
        int iLIZ2 = C357840Dtj.LIZ(80);
        g = iLIZ2;
        h = iLIZ;
        i = iLIZ2;
        j = C357840Dtj.LIZ(12);
        int iLIZ3 = C357840Dtj.LIZ(8);
        k = iLIZ3;
        l = iLIZ + (iLIZ3 * 2);
    }

    public final void LIZ() {
        C1067403zh c1067403zh = null;
        if (this.a.LLLILZLLLI()) {
            C1067403zh c1067403zh2 = this.d;
            if (c1067403zh2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivAudio");
            } else {
                c1067403zh = c1067403zh2;
            }
            c1067403zh.setImageResource(R.drawable.__res_0x7f08042c);
            return;
        }
        C1067403zh c1067403zh3 = this.d;
        if (c1067403zh3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAudio");
        } else {
            c1067403zh = c1067403zh3;
        }
        c1067403zh.setImageResource(R.drawable.__res_0x7f08042d);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r6 = this;
            X.0Cpm r5 = r6.b
            r4 = 0
            if (r5 != 0) goto Lb
            java.lang.String r0 = "videoWrapper"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r5 = r4
        Lb:
            X.0Cpt r0 = r6.a
            com.bytedance.android.ec.host.api.player.IPlayAbility r0 = r0.LIZLLL()
            r3 = 0
            if (r0 == 0) goto L4b
            boolean r0 = r0.isPlaying()
            r1 = 1
            if (r0 != r1) goto L4b
        L1b:
            r0 = r1 ^ 1
            r5.h = r0
            java.lang.String r2 = "ivPause"
            if (r1 == 0) goto L3f
            android.view.View r1 = r5.e
            if (r1 != 0) goto L2b
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r1 = r4
        L2b:
            r0 = 8
            r1.setVisibility(r0)
        L30:
            X.049k r0 = r5.i
            if (r0 != 0) goto L3d
            java.lang.String r0 = "shadowView"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L39:
            r4.invalidate()
            return
        L3d:
            r4 = r0
            goto L39
        L3f:
            android.view.View r0 = r5.e
            if (r0 != 0) goto L47
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r2)
            r0 = r4
        L47:
            r0.setVisibility(r3)
            goto L30
        L4b:
            r1 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C329870Cpi.LIZIZ():void");
    }

    public final void setTouched(boolean z) {
        this.e = z;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.e = true;
        Boolean boolValueOf = Boolean.valueOf(super.onInterceptTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vi.float.FloatVideoView", "com_bytedance_android_shopping_anchorv4_video_float_FloatVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vi.float.FloatVideoView", "com_bytedance_android_shopping_anchorv4_video_float_FloatVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C329870Cpi(Context context, C329890Cpk ability) {
        int iLIZ;
        int iLIZ2;
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.a = ability;
        C329850Cpg c329850Cpg = ability.LIZLLL.LIZ.LJ;
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C329910Cpm c329910Cpm = new C329910Cpm(context2, ability);
        c329910Cpm.setRadius(C357840Dtj.LIZ(12));
        this.b = c329910Cpm;
        Pair<Integer, Integer> pair = c329850Cpg.LJI;
        if (pair != null) {
            iLIZ = C357840Dtj.LIZ(Integer.valueOf(pair.getFirst().intValue()));
        } else {
            iLIZ = i;
        }
        Pair<Integer, Integer> pair2 = c329850Cpg.LJI;
        if (pair2 != null) {
            iLIZ2 = C357840Dtj.LIZ(Integer.valueOf(pair2.getSecond().intValue()));
        } else {
            iLIZ2 = h;
        }
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(iLIZ, iLIZ2);
        int i2 = j;
        layoutParams3.leftMargin = i2;
        layoutParams3.rightMargin = i2;
        int i3 = k;
        layoutParams3.topMargin = i3;
        layoutParams3.bottomMargin = i3;
        addView(c329910Cpm, layoutParams3);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        C1067403zh c1067403zh = new C1067403zh(context3);
        this.c = c1067403zh;
        int iLIZ3 = C357840Dtj.LIZ(24);
        int iLIZ4 = C357840Dtj.LIZ(24);
        int iLIZ5 = C357840Dtj.LIZ(2);
        int iLIZ6 = C357840Dtj.LIZ(10);
        ViewGroup.LayoutParams layoutParams4 = c1067403zh.a.getLayoutParams();
        C329910Cpm c329910Cpm2 = null;
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams4) != null) {
            layoutParams2.width = iLIZ3;
            layoutParams2.height = iLIZ4;
            layoutParams2.leftMargin = iLIZ5;
            layoutParams2.topMargin = iLIZ6;
        }
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(C357840Dtj.LIZ(40), C357840Dtj.LIZ(40));
        layoutParams5.gravity = 53;
        addView(c1067403zh, layoutParams5);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        C1067403zh c1067403zh2 = new C1067403zh(context4);
        this.d = c1067403zh2;
        int iLIZ7 = C357840Dtj.LIZ(24);
        int iLIZ8 = C357840Dtj.LIZ(24);
        int iLIZ9 = C357840Dtj.LIZ(6);
        int iLIZ10 = C357840Dtj.LIZ(9);
        ViewGroup.LayoutParams layoutParams6 = c1067403zh2.a.getLayoutParams();
        if ((layoutParams6 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams6) != null) {
            layoutParams.width = iLIZ7;
            layoutParams.height = iLIZ8;
            layoutParams.leftMargin = iLIZ9;
            layoutParams.topMargin = iLIZ10;
        }
        FrameLayout.LayoutParams layoutParams7 = new FrameLayout.LayoutParams(C357840Dtj.LIZ(44), C357840Dtj.LIZ(44));
        layoutParams7.gravity = 85;
        addView(c1067403zh2, layoutParams7);
        C326560CkN c326560CkN = ability.LIZLLL.LIZ.LJII;
        if (c326560CkN != null) {
            if (!c326560CkN.LIZJ) {
                C1067403zh c1067403zh3 = this.d;
                if (c1067403zh3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivAudio");
                    c1067403zh3 = null;
                }
                c1067403zh3.setVisibility(8);
            } else {
                C1067403zh c1067403zh4 = this.d;
                if (c1067403zh4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivAudio");
                    c1067403zh4 = null;
                }
                c1067403zh4.setVisibility(0);
            }
        }
        C1067403zh c1067403zh5 = this.d;
        if (c1067403zh5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAudio");
            c1067403zh5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1067403zh5, new ACListenerS41S0100000_3(this, 242));
        C1067403zh c1067403zh6 = this.c;
        if (c1067403zh6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            c1067403zh6 = null;
        }
        c1067403zh6.setImageResource(R.drawable.__res_0x7f08042e);
        C1067403zh c1067403zh7 = this.c;
        if (c1067403zh7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            c1067403zh7 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1067403zh7, new ACListenerS41S0100000_3(this, 243));
        LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS41S0100000_3(this, 244));
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(ability.LIZLLL.LIZ.LJ.LIZLLL);
        if (strTakeIfNotEmpty != null) {
            C329910Cpm c329910Cpm3 = this.b;
            if (c329910Cpm3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoWrapper");
            } else {
                c329910Cpm2 = c329910Cpm3;
            }
            c329910Cpm2.getTvBottomLeft().setText(strTakeIfNotEmpty);
        }
    }
}
