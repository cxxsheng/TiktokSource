package X;

import android.content.Context;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IJatoInterface;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import defpackage.v2;

/* renamed from: X.0tg1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678700tg1 {
    public final ViewOnLayoutChangeListenerC1678670tfy LIZ;
    public View.OnAttachStateChangeListener LIZIZ;
    public final C1052003xD LIZJ;
    public final C0ZR5 LIZLLL;
    public View LJ;
    public View LJFF;
    public final FrameLayout LJI;
    public final ImageView LJII;

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0tfy] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.03xD, android.view.View, android.view.ViewGroup] */
    public C1678700tg1(final Context context) {
        int i;
        IJatoInterface iJatoInterface;
        ?? r8 = new FrameLayout(context) { // from class: X.03xD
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.w.SurfaceViewAnchor", "com_ss_android_ugc_aweme_common_widget_SurfaceViewAnchor_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.LIZJ = r8;
        r8.setBackgroundResource(R.color.ConstBGInverse);
        C0ZR5 c0zr5 = new C0ZR5(context);
        this.LIZLLL = c0zr5;
        if ((PlayerSettingCenter.isProxyPositionChangeListenerOfSurfaceView() && Build.VERSION.SDK_INT == 29) || (PlayerSettingCenter.isEnableSurfaceViewPositionChangeProxyForAndroid11() && Build.VERSION.SDK_INT == 30)) {
            new C20179713qq().LIZIZ(c0zr5);
        }
        if (PlayerSettingCenter.isFixAndroidNineCrashForSurfaceView() && (((i = Build.VERSION.SDK_INT) == 27 || i == 28) && (iJatoInterface = (IJatoInterface) InjectedConfigManager.getConfig(IJatoInterface.class)) != null && iJatoInterface.isJatoLibraryLoaded())) {
            iJatoInterface.fixAndroid8and9CrashForSurfaceViewClass(C0ZR5.class);
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.LJI = frameLayout;
        r8.addView(frameLayout, 0, new FrameLayout.LayoutParams(-1, -1, 17));
        frameLayout.setVisibility(8);
        ImageView imageView = new ImageView(context);
        this.LJII = imageView;
        r8.addView(imageView, 1, new FrameLayout.LayoutParams(-1, -1, 17));
        imageView.setVisibility(8);
        FrameLayout frameLayout2 = new FrameLayout(context);
        r8.addView(frameLayout2, 2, new FrameLayout.LayoutParams(-1, -1, 17));
        frameLayout2.addView(c0zr5, 0, new FrameLayout.LayoutParams(-1, -1, 17));
        this.LIZ = new View.OnLayoutChangeListener() { // from class: X.0tfy
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                C1678700tg1 c1678700tg1 = this.a;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) c1678700tg1.LIZJ.getLayoutParams();
                int i10 = i4 - i2;
                if (c1678700tg1.LIZJ.getWidth() != i10 || c1678700tg1.LIZJ.getHeight() != i5 - i3) {
                    layoutParams.width = Math.abs(i10);
                    layoutParams.height = Math.abs(i5 - i3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1678700tg1.LIZJ, layoutParams);
                    if (PlayerLog.LIZ) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("SOne layout Anchor for feedRoot: ");
                        sb.append(c1678700tg1.LIZJ.hashCode());
                        sb.append(" ");
                        sb.append(view.hashCode());
                        sb.append(" width:");
                        sb.append(c1678700tg1.LIZJ.getWidth());
                        sb.append("->");
                        sb.append(layoutParams.width);
                        sb.append(" height:");
                        sb.append(c1678700tg1.LIZJ.getHeight());
                        sb.append("->");
                        sb.append(layoutParams.height);
                        PlayerLog.LIZ(StringBuilderCache.release(sb));
                    }
                }
                float f = i3;
                if (c1678700tg1.LIZJ.getTranslationY() != f || c1678700tg1.LIZJ.getTranslationX() != i2) {
                    if (PlayerLog.LIZ) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("SOne translation Anchor for feedRoot: ");
                        sb2.append(c1678700tg1.LIZJ.hashCode());
                        sb2.append(" ");
                        sb2.append(view.hashCode());
                        sb2.append(" X: ");
                        sb2.append(c1678700tg1.LIZJ.getTranslationX());
                        sb2.append("->");
                        sb2.append(i2);
                        sb2.append(" Y: ");
                        sb2.append(c1678700tg1.LIZJ.getTranslationY());
                        sb2.append("->");
                        sb2.append(i3);
                        PlayerLog.LIZ(StringBuilderCache.release(sb2));
                    }
                    c1678700tg1.LIZJ.setTranslationY(f);
                    c1678700tg1.LIZJ.setTranslationX(i2);
                }
            }
        };
    }
}
