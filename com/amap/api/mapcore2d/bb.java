package com.amap.api.mapcore2d;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes41.dex */
public abstract class bb {
    public static float j = 1.0f;
    public static Method p;
    public static Method q;
    public static boolean r;
    public static boolean s;
    public b a;
    public int b;
    public Matrix c = new Matrix();
    public Matrix d = new Matrix();
    public PointF e = new PointF();
    public PointF f = new PointF();
    public PointF g = new PointF();
    public float h = 1.0f;
    public float i = 1.0f;
    public boolean k = false;
    public boolean l = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5178m = false;
    public int n = 0;
    public long o = 0;

    public interface b {
        boolean a(float f, float f2);

        boolean a(float f, PointF pointF);

        boolean a(Matrix matrix);

        boolean a(PointF pointF);

        boolean b(float f, PointF pointF);
    }

    public static void b(MotionEvent motionEvent) throws NoSuchMethodException, SecurityException {
        if (s) {
            return;
        }
        s = true;
        try {
            Class<?> cls = motionEvent.getClass();
            Class<?> cls2 = Integer.TYPE;
            p = cls.getMethod("getX", cls2);
            Method method = motionEvent.getClass().getMethod("getY", cls2);
            q = method;
            if (p != null && method != null) {
                r = true;
            }
        } catch (Exception e) {
            cm.a(e, "MutiTouchGestureDetector", "checkSDKForMuti");
        }
    }

    public static class a extends bb {
        public float p;
        public float q;
        public float r;
        public float s;

        /* renamed from: t, reason: collision with root package name */
        public long f5179t;
        public int u;
        public int v;
        public long w;

        private float b(MotionEvent motionEvent) {
            float fFloatValue;
            float fFloatValue2 = 0.0f;
            try {
                fFloatValue = ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bb.p, motionEvent, new Object[]{0})).floatValue() - ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bb.p, motionEvent, new Object[]{1})).floatValue();
            } catch (IllegalAccessException e) {
                cm.a(e, "MutiTouchGestureDetector", "distance");
                fFloatValue = 0.0f;
                fFloatValue2 = ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bb.q, motionEvent, new Object[]{0})).floatValue() - ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bb.q, motionEvent, new Object[]{1})).floatValue();
                return (float) Math.sqrt((fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2));
            } catch (IllegalArgumentException e2) {
                cm.a(e2, "MutiTouchGestureDetector", "distance");
                fFloatValue = 0.0f;
                fFloatValue2 = ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bb.q, motionEvent, new Object[]{0})).floatValue() - ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bb.q, motionEvent, new Object[]{1})).floatValue();
                return (float) Math.sqrt((fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2));
            } catch (InvocationTargetException e3) {
                cm.a(e3, "MutiTouchGestureDetector", "distance");
                fFloatValue = 0.0f;
                fFloatValue2 = ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bb.q, motionEvent, new Object[]{0})).floatValue() - ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bb.q, motionEvent, new Object[]{1})).floatValue();
                return (float) Math.sqrt((fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2));
            }
            try {
                fFloatValue2 = ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bb.q, motionEvent, new Object[]{0})).floatValue() - ((Float) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(bb.q, motionEvent, new Object[]{1})).floatValue();
            } catch (IllegalAccessException e4) {
                cm.a(e4, "MutiTouchGestureDetector", "distance");
            } catch (IllegalArgumentException e5) {
                cm.a(e5, "MutiTouchGestureDetector", "distance");
            } catch (InvocationTargetException e6) {
                cm.a(e6, "MutiTouchGestureDetector", "distance");
            }
            return (float) Math.sqrt((fFloatValue * fFloatValue) + (fFloatValue2 * fFloatValue2));
        }

        /* JADX WARN: Can't wrap try/catch for region: R(10:0|2|(2:23|3)|21|11|14|(1:18)|19|20|(1:(0))) */
        /* JADX WARN: Code restructure failed: missing block: B:12:0x0073, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0074, code lost:
        
            com.amap.api.mapcore2d.cm.a(r0, "MutiTouchGestureDetector", "midPoint");
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x007b  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        private void a(android.graphics.PointF r11, android.view.MotionEvent r12) {
            /*
                r10 = this;
                java.lang.String r7 = "MutiTouchGestureDetector"
                java.lang.String r6 = "midPoint"
                r9 = 0
                r8 = 1
                r5 = 0
                java.lang.reflect.Method r2 = com.amap.api.mapcore2d.bb.b()     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                java.lang.Object[] r1 = new java.lang.Object[r8]     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                r1[r9] = r0     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r12, r1)     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                java.lang.Float r0 = (java.lang.Float) r0     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                float r4 = r0.floatValue()     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                java.lang.reflect.Method r2 = com.amap.api.mapcore2d.bb.b()     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                java.lang.Object[] r1 = new java.lang.Object[r8]     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                r1[r9] = r0     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r12, r1)     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                java.lang.Float r0 = (java.lang.Float) r0     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                float r0 = r0.floatValue()     // Catch: java.lang.IllegalAccessException -> L35 java.lang.IllegalArgumentException -> L3a java.lang.reflect.InvocationTargetException -> L3f
                float r4 = r4 + r0
                goto L44
            L35:
                r0 = move-exception
                com.amap.api.mapcore2d.cm.a(r0, r7, r6)
                goto L43
            L3a:
                r0 = move-exception
                com.amap.api.mapcore2d.cm.a(r0, r7, r6)
                goto L43
            L3f:
                r0 = move-exception
                com.amap.api.mapcore2d.cm.a(r0, r7, r6)
            L43:
                r4 = 0
            L44:
                java.lang.reflect.Method r2 = com.amap.api.mapcore2d.bb.c()     // Catch: java.lang.Throwable -> L73
                java.lang.Object[] r1 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> L73
                java.lang.Integer r0 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L73
                r1[r9] = r0     // Catch: java.lang.Throwable -> L73
                java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r12, r1)     // Catch: java.lang.Throwable -> L73
                java.lang.Float r0 = (java.lang.Float) r0     // Catch: java.lang.Throwable -> L73
                float r3 = r0.floatValue()     // Catch: java.lang.Throwable -> L73
                java.lang.reflect.Method r2 = com.amap.api.mapcore2d.bb.c()     // Catch: java.lang.Throwable -> L73
                java.lang.Object[] r1 = new java.lang.Object[r8]     // Catch: java.lang.Throwable -> L73
                java.lang.Integer r0 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L73
                r1[r9] = r0     // Catch: java.lang.Throwable -> L73
                java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r12, r1)     // Catch: java.lang.Throwable -> L73
                java.lang.Float r0 = (java.lang.Float) r0     // Catch: java.lang.Throwable -> L73
                float r0 = r0.floatValue()     // Catch: java.lang.Throwable -> L73
                float r5 = r3 + r0
                goto L77
            L73:
                r0 = move-exception
                com.amap.api.mapcore2d.cm.a(r0, r7, r6)
            L77:
                int r1 = r10.u
                if (r1 == 0) goto L81
                int r0 = r10.v
                if (r0 == 0) goto L81
                float r4 = (float) r1
                float r5 = (float) r0
            L81:
                r0 = 1073741824(0x40000000, float:2.0)
                float r4 = r4 / r0
                float r5 = r5 / r0
                r11.set(r4, r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.bb.a.a(android.graphics.PointF, android.view.MotionEvent):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean a(android.view.MotionEvent r12, int r13, int r14) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
            /*
                Method dump skipped, instructions count: 390
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.amap.api.mapcore2d.bb.a.a(android.view.MotionEvent, int, int):boolean");
        }
    }

    public static a a(Context context, b bVar) {
        a aVar = new a();
        aVar.a = bVar;
        return aVar;
    }
}
