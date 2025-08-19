package com.bytedance.android.livesdk.behavior;

import X.C18567078w;
import X.C923620a29;
import X.C923630a2A;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.core.view.ViewConfigurationCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import java.lang.reflect.Field;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes16.dex */
public final class LiveUserBehaviorComponent extends C18567078w {
    public C923630a2A a;
    public C923630a2A b;
    public int c;
    public TargetAnalysis e;
    public int f;
    public int g;
    public int h;
    public boolean j;
    public boolean k;
    public String d = "0";
    public int i = -1;
    public final Lazy l = LazyKt__LazyJVMKt.lazy((LiveUserBehaviorComponent$mTouchTargetField$2) new Function0<Field>() { // from class: com.bytedance.android.livesdk.behavior.LiveUserBehaviorComponent$mTouchTargetField$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Field invoke() {
            Object obj;
            try {
                Field declaredField = ViewGroup.class.getDeclaredField("mFirstTouchTarget");
                declaredField.setAccessible(true);
                Result.m1866constructorimpl(declaredField);
                obj = declaredField;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.beh.LiveUserBehaviorComponent$mTouchTargetField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            return (Field) obj2;
        }
    });

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f6236m = LazyKt__LazyJVMKt.lazy(new Function0<Field>() { // from class: com.bytedance.android.livesdk.behavior.LiveUserBehaviorComponent$mTouchViewField$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Field invoke() {
            Object obj;
            Field field = (Field) this.this$0.l.getValue();
            Object obj2 = null;
            if (field == null) {
                return null;
            }
            try {
                Field declaredField = field.getType().getDeclaredField("child");
                declaredField.setAccessible(true);
                Result.m1866constructorimpl(declaredField);
                obj = declaredField;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.beh.LiveUserBehaviorComponent$mTouchViewField$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(obj)) {
                obj2 = obj;
            }
            return (Field) obj2;
        }
    });
    public int n = 48;
    public String o = "";

    public void onPageOverScrollEnd() {
        C923630a2A c923630a2A = this.b;
        if (c923630a2A != null) {
            c923630a2A.LIZ(6);
        }
        this.b = null;
    }

    public void onPause() {
        C923630a2A c923630a2A = this.b;
        if (c923630a2A != null) {
            c923630a2A.LIZ(2);
        }
        this.b = null;
    }

    public void onStop() {
        if (C923620a29.LJ.size() > 0) {
            C923620a29.LIZIZ();
        }
        this.k = false;
    }

    public void onStart() {
        int i = this.n;
        C923620a29.LIZIZ = 2;
        C923620a29.LIZLLL = i;
        C923620a29.LIZ.put(Scene.SCENE_SERVICE, String.valueOf(2));
        C923620a29.LIZ.put("touchSlop", String.valueOf(C923620a29.LIZLLL));
        IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
        if (iMiddlewareHostApp != null) {
            iMiddlewareHostApp.registerLiveLifeCycleListener(this);
        }
        this.k = true;
    }

    public final void setRoomId(long j) {
        this.d = String.valueOf(j);
    }

    public void onZoom(boolean z) {
        if (!z) {
            C923630a2A c923630a2A = this.b;
            if (c923630a2A != null) {
                c923630a2A.LIZ(10);
            }
            this.b = null;
        }
    }

    public void onClearScreen(boolean z) {
        int i;
        C923630a2A c923630a2A = this.b;
        if (c923630a2A != null) {
            if (z) {
                i = 7;
            } else {
                i = 8;
            }
            c923630a2A.LIZ(i);
        }
        this.b = null;
    }

    public void onPageScrollStateChanged(int i) {
        C923630a2A c923630a2A;
        if (i == 1 && (c923630a2A = this.a) != null) {
            c923630a2A.LJIIJJI = true;
        }
        C923630a2A c923630a2A2 = this.b;
        if (c923630a2A2 != null && i == 0) {
            if (c923630a2A2.LJIIJJI) {
                int i2 = c923630a2A2.LIZ;
                int i3 = this.c;
                if (i2 < i3) {
                    c923630a2A2.LIZ(4);
                    LIZ(4);
                    this.b = null;
                } else if (i2 > i3) {
                    c923630a2A2.LIZ(3);
                    LIZ(3);
                    this.b = null;
                } else {
                    c923630a2A2.LIZ(1);
                }
            }
            c923630a2A2.LJIIJJI = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final int r21) {
        /*
            r20 = this;
            r15 = r20
            X.0a2A r2 = r15.b
            if (r2 == 0) goto L6a
            int r9 = r2.LJII
            float r0 = r2.LJIIIZ
            float r14 = java.lang.Math.abs(r0)
            float r0 = r2.LJIIIIZZ
            float r8 = java.lang.Math.abs(r0)
            int r1 = r2.LIZ
            int r3 = r2.LIZLLL
            int r7 = r2.LIZIZ
            r0 = 45
            r13 = 0
            if (r0 > r9) goto L96
            r0 = 136(0x88, float:1.9E-43)
            if (r9 < r0) goto L2b
            r0 = 225(0xe1, float:3.15E-43)
            if (r0 > r9) goto L96
            r0 = 316(0x13c, float:4.43E-43)
            if (r9 >= r0) goto L96
        L2b:
            r12 = 1
        L2c:
            double r5 = (double) r8
            double r3 = (double) r3
            r10 = 4600877379321698714(0x3fd999999999999a, double:0.4)
            double r10 = r10 * r3
            int r0 = (r5 > r10 ? 1 : (r5 == r10 ? 0 : -1))
            if (r0 > 0) goto L4a
            int r0 = r7 * 25
            int r0 = r0 / 16
            float r0 = (float) r0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4b
            int r0 = r7 * 400
            int r0 = r0 / 16
            float r0 = (float) r0
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 <= 0) goto L4b
        L4a:
            r13 = 1
        L4b:
            r0 = -1
            if (r9 == r0) goto L74
            if (r12 == 0) goto L6b
            if (r13 == 0) goto L6b
            r17 = 1
        L54:
            java.lang.String r16 = r2.toString()
            android.os.Handler r2 = com.bytedance.android.live.core.utils.GlobalHandler.LIZIZ()
            X.0Zpn r14 = new X.0Zpn
            r18 = r1
            r19 = r21
            r14.<init>(r15, r16, r17, r18, r19)
            r0 = 3000(0xbb8, double:1.482E-320)
            r2.postDelayed(r14, r0)
        L6a:
            return
        L6b:
            if (r9 == r0) goto L74
            if (r12 != 0) goto L74
            if (r13 == 0) goto L74
            r17 = 2
            goto L54
        L74:
            r9 = 4596373779694328218(0x3fc999999999999a, double:0.2)
            double r3 = r3 * r9
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 > 0) goto L90
            int r0 = r7 * 18
            int r0 = r0 / 16
            float r0 = (float) r0
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 <= 0) goto L93
            int r0 = r7 * 150
            int r0 = r0 / 16
            float r0 = (float) r0
            int r0 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r0 <= 0) goto L93
        L90:
            r17 = 3
            goto L54
        L93:
            r17 = 4
            goto L54
        L96:
            r12 = 0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.behavior.LiveUserBehaviorComponent.LIZ(int):void");
    }

    @Override // X.C18567078w, X.InterfaceC1269100j1N
    public final void LJ(boolean z, boolean z2) {
        this.j = z;
    }

    public void onPageSelected(int i, long j) {
        this.d = String.valueOf(j);
        this.c = i;
    }

    public final void updateAIData(int i, int i2) {
        C923630a2A c923630a2A = this.a;
        if (c923630a2A != null) {
            c923630a2A.LJIIJ.put("har", String.valueOf(i));
            c923630a2A.LJIIJ.put("ohr", String.valueOf(i2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v6, types: [android.view.View] */
    public void onTouch(MotionEvent motionEvent, ViewGroup viewGroup) throws JSONException {
        int width;
        int height;
        String strAnalysis;
        Field field;
        Object obj;
        Object obj2;
        ?? r2;
        int width2;
        C923630a2A c923630a2A;
        ViewGroup viewGroup2 = viewGroup;
        if (motionEvent == null) {
            return;
        }
        System.nanoTime();
        int action = motionEvent.getAction() & 255;
        int height2 = 0;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                if (this.f == motionEvent.getPointerId(motionEvent.getActionIndex())) {
                                    C923630a2A c923630a2A2 = this.a;
                                    if (c923630a2A2 != null) {
                                        c923630a2A2.LJ(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), 0);
                                        return;
                                    }
                                    return;
                                }
                                if (this.g == motionEvent.getPointerId(motionEvent.getActionIndex())) {
                                    C923630a2A c923630a2A3 = this.a;
                                    if (c923630a2A3 == null) {
                                        return;
                                    }
                                    c923630a2A3.LJ(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), 1);
                                    return;
                                }
                                if (this.h != motionEvent.getPointerId(motionEvent.getActionIndex()) || (c923630a2A = this.a) == null) {
                                    return;
                                }
                                c923630a2A.LJ(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), 2);
                                return;
                            }
                            return;
                        }
                        if (this.g == 0) {
                            this.g = motionEvent.getPointerId(motionEvent.getActionIndex());
                            C923630a2A c923630a2A4 = this.a;
                            if (c923630a2A4 == null) {
                                return;
                            }
                            c923630a2A4.LIZLLL(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), 1);
                            return;
                        }
                        if (this.h != 0) {
                            return;
                        }
                        this.h = motionEvent.getPointerId(motionEvent.getActionIndex());
                        C923630a2A c923630a2A5 = this.a;
                        if (c923630a2A5 == null) {
                            return;
                        }
                        c923630a2A5.LIZLLL(motionEvent.getX(motionEvent.getActionIndex()), motionEvent.getY(motionEvent.getActionIndex()), 2);
                        return;
                    }
                } else {
                    if (this.a == null) {
                        int i = this.c;
                        String str = this.d;
                        if (viewGroup2 != null) {
                            width2 = viewGroup2.getWidth();
                            height2 = viewGroup2.getHeight();
                        } else {
                            width2 = 0;
                        }
                        this.a = C923620a29.LIZ(motionEvent, i, str, width2, height2, this.o);
                    }
                    C923630a2A c923630a2A6 = this.a;
                    if (c923630a2A6 == null) {
                        return;
                    }
                    c923630a2A6.LIZJ(motionEvent);
                    return;
                }
            }
            C923630a2A c923630a2A7 = this.a;
            if (c923630a2A7 != null) {
                c923630a2A7.LIZIZ(motionEvent);
            }
            if (this.i <= 0) {
                if (viewGroup2 != null) {
                    while ((viewGroup2 instanceof ViewGroup) && (field = (Field) this.l.getValue()) != null && (obj = field.get(viewGroup2)) != null) {
                        try {
                            Field field2 = (Field) this.f6236m.getValue();
                            if (field2 != null) {
                                obj2 = field2.get(obj);
                            } else {
                                obj2 = null;
                            }
                            if (!(obj2 instanceof View) || (r2 = (View) obj2) == 0) {
                                break;
                            } else {
                                viewGroup2 = r2;
                            }
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.beh.liv577", "obttotar", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        }
                    }
                    C923630a2A c923630a2A8 = this.a;
                    if (c923630a2A8 != null) {
                        TargetAnalysis targetAnalysis = this.e;
                        if (targetAnalysis == null || (strAnalysis = targetAnalysis.analysis(viewGroup2)) == null) {
                            strAnalysis = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        c923630a2A8.LJIIJ.put("target", strAnalysis);
                    }
                }
                this.b = this.a;
                System.currentTimeMillis();
            }
            this.a = null;
            this.f = 0;
            this.g = 0;
            this.h = 0;
            return;
        }
        if (this.a == null) {
            int i2 = this.c;
            String str2 = this.d;
            if (viewGroup2 != null) {
                width = viewGroup2.getWidth();
                height = viewGroup2.getHeight();
            } else {
                width = 0;
                height = 0;
            }
            this.a = C923620a29.LIZ(motionEvent, i2, str2, width, height, this.o);
        }
        this.f = motionEvent.getPointerId(0);
    }

    public final void attach(Context context, String str, TargetAnalysis analysis) {
        Intrinsics.checkNotNullParameter(analysis, "analysis");
        if (context != null) {
            this.n = ViewConfigurationCompat.getScaledPagingTouchSlop(ViewConfiguration.get(context));
        }
        if (str == null) {
            str = "";
        }
        this.o = str;
        this.e = analysis;
    }
}
