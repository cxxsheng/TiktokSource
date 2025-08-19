package X;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826720WOl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initSafeView ");
        sb.append(z);
        String msg = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C826710WOk.LIZ = z;
        if (!z) {
            return;
        }
        C826710WOk.LIZIZ = new InterfaceC826700WOj() { // from class: X.0iAP
            @Override // X.InterfaceC826700WOj
            public final void LIZ() {
            }

            @Override // X.InterfaceC826700WOj
            public final void LIZIZ() {
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0068  */
            @Override // X.InterfaceC826700WOj
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZJ() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 245
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1236260iAP.LIZJ():void");
            }
        };
        if (!C826730WOm.LIZ) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ContextWrapper contextWrapper = (ContextWrapper) applicationContext;
            if (contextWrapper != null && C826710WOk.LIZ) {
                try {
                    ((Application) contextWrapper.getApplicationContext()).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0WOh
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity) {
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(final Activity activity, Bundle bundle) {
                            System.currentTimeMillis();
                            if (C826710WOk.LIZ) {
                                ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i) instanceof C826690WOi) {
                                        return;
                                    }
                                }
                                FrameLayout frameLayout = new FrameLayout(activity) { // from class: X.0WOi
                                    public static final /* synthetic */ int a = 0;

                                    @Override // android.view.View, android.view.ViewParent
                                    public final void requestLayout() {
                                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper() && C826710WOk.LIZIZ != null) {
                                            new HashMap();
                                            C826710WOk.LIZIZ.LIZJ();
                                        }
                                        super.requestLayout();
                                    }

                                    @Override // android.view.ViewGroup, android.view.View
                                    public final void dispatchDraw(Canvas canvas) {
                                        C826710WOk.LIZIZ.LIZIZ();
                                        super.dispatchDraw(canvas);
                                        C826710WOk.LIZIZ.LIZIZ();
                                    }

                                    @Override // android.view.View
                                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                        if (boolValueOf != null) {
                                            boolean zBooleanValue = boolValueOf.booleanValue();
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                                }
                                            } catch (Exception unused) {
                                            }
                                            return zBooleanValue;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }

                                    @Override // android.view.ViewGroup, android.view.ViewParent
                                    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
                                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper() && C826710WOk.LIZIZ != null) {
                                            new HashMap();
                                            C826710WOk.LIZIZ.LIZJ();
                                        }
                                        return super.invalidateChildInParent(iArr, rect);
                                    }

                                    @Override // android.view.ViewGroup, android.view.ViewParent
                                    public final void onDescendantInvalidated(View view, View view2) {
                                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper() && C826710WOk.LIZIZ != null) {
                                            new HashMap();
                                            C826710WOk.LIZIZ.LIZJ();
                                        }
                                        super.onDescendantInvalidated(view, view2);
                                    }

                                    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
                                    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
                                        C826710WOk.LIZIZ.LIZ();
                                        super.onLayout(z2, i2, i3, i4, i5);
                                        C826710WOk.LIZIZ.LIZ();
                                    }
                                };
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                                while (viewGroup.getChildCount() > 0) {
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                    frameLayout.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                                }
                                viewGroup.addView(frameLayout, 0);
                            }
                        }
                    });
                    C826730WOm.LIZ = true;
                } catch (Throwable unused) {
                }
            }
        }
    }
}
