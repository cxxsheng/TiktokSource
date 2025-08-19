package X;

import android.graphics.Bitmap;
import com.bytedance.qss.module.move_event.data.ViewListRecord;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2337341GUn implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RunnableC2337331GUm a;

    public RunnableC2337341GUn(RunnableC2337331GUm runnableC2337331GUm) {
        this.a = runnableC2337331GUm;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RunnableC2337361GUp runnableC2337361GUp = this.a.a;
        WindowCallbackC2337301GUj windowCallbackC2337301GUj = runnableC2337361GUp.a;
        String str = runnableC2337361GUp.b;
        Object obj = ((LinkedHashMap) C2335061GLt.LIZIZ).get(str);
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        windowCallbackC2337301GUj.LIZLLL(str, (Bitmap) obj, new Runnable() { // from class: X.1GUo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function0 function0;
                RunnableC2337361GUp runnableC2337361GUp2 = this.a.a.a;
                WindowCallbackC2337301GUj windowCallbackC2337301GUj2 = runnableC2337361GUp2.a;
                String str2 = runnableC2337361GUp2.b;
                windowCallbackC2337301GUj2.getClass();
                LinkedHashMap linkedHashMap = (LinkedHashMap) C2335061GLt.LIZ;
                if (linkedHashMap.get(str2) != null) {
                    LinkedHashMap linkedHashMap2 = (LinkedHashMap) C2335061GLt.LIZIZ;
                    if (linkedHashMap2.get(str2) != null) {
                        C2337371GUq c2337371GUq = new C2337371GUq();
                        Object obj2 = linkedHashMap.get(str2);
                        if (obj2 == null) {
                            Intrinsics.throwNpe();
                        }
                        Bitmap bitmap = (Bitmap) obj2;
                        Object obj3 = linkedHashMap2.get(str2);
                        if (obj3 == null) {
                            Intrinsics.throwNpe();
                        }
                        Bitmap bitmap2 = (Bitmap) obj3;
                        int height = bitmap.getHeight() / 5;
                        c2337371GUq.LIZ = C2337371GUq.LIZ(bitmap, 0, bitmap.getWidth(), height);
                        int i = height * 2;
                        c2337371GUq.LIZIZ = C2337371GUq.LIZ(bitmap, height, bitmap.getWidth(), i);
                        int i2 = height * 3;
                        c2337371GUq.LIZJ = C2337371GUq.LIZ(bitmap, i, bitmap.getWidth(), i2);
                        int i3 = height * 4;
                        c2337371GUq.LIZLLL = C2337371GUq.LIZ(bitmap, i2, bitmap.getWidth(), i3);
                        int i4 = height * 5;
                        c2337371GUq.LJ = C2337371GUq.LIZ(bitmap, i3, bitmap.getWidth(), i4);
                        c2337371GUq.LJFF = C2337371GUq.LIZ(bitmap2, 0, bitmap2.getWidth(), height);
                        c2337371GUq.LJI = C2337371GUq.LIZ(bitmap2, height, bitmap2.getWidth(), i);
                        c2337371GUq.LJII = C2337371GUq.LIZ(bitmap2, i, bitmap2.getWidth(), i2);
                        c2337371GUq.LJIIIIZZ = C2337371GUq.LIZ(bitmap2, i2, bitmap2.getWidth(), i3);
                        c2337371GUq.LJIIIZ = C2337371GUq.LIZ(bitmap2, i3, bitmap2.getWidth(), i4);
                        Intrinsics.checkNotNullExpressionValue(String.format("data2 %f %f %f %f %f", Arrays.copyOf(new Object[]{Double.valueOf(c2337371GUq.LJFF), Double.valueOf(c2337371GUq.LJI), Double.valueOf(c2337371GUq.LJII), Double.valueOf(c2337371GUq.LJIIIIZZ), Double.valueOf(c2337371GUq.LJIIIZ)}, 5)), "java.lang.String.format(format, *args)");
                        double d = c2337371GUq.LIZ;
                        if (d != -1.0d && c2337371GUq.LIZIZ != -1.0d && c2337371GUq.LIZJ != -1.0d && c2337371GUq.LIZLLL != -1.0d && c2337371GUq.LJ != -1.0d && c2337371GUq.LJFF != -1.0d && c2337371GUq.LJI != -1.0d && c2337371GUq.LJII != -1.0d && c2337371GUq.LJIIIIZZ != -1.0d && c2337371GUq.LJIIIZ != -1.0d) {
                            double dAbs = Math.abs(d - c2337371GUq.LJFF);
                            double dAbs2 = Math.abs(c2337371GUq.LIZIZ - c2337371GUq.LJI);
                            double dAbs3 = Math.abs(c2337371GUq.LIZJ - c2337371GUq.LJII);
                            double dAbs4 = Math.abs(c2337371GUq.LIZLLL - c2337371GUq.LJIIIIZZ);
                            double dAbs5 = Math.abs(c2337371GUq.LJ - c2337371GUq.LJIIIZ);
                            Intrinsics.checkNotNullExpressionValue(String.format("Diff %f %f %f %f %f", Arrays.copyOf(new Object[]{Double.valueOf(dAbs), Double.valueOf(dAbs2), Double.valueOf(dAbs3), Double.valueOf(dAbs4), Double.valueOf(dAbs5)}, 5)), "java.lang.String.format(format, *args)");
                            if (dAbs < 0.01d && dAbs2 < 0.01d && dAbs3 < 0.01d && dAbs4 < 0.01d && dAbs5 < 0.01d && (function0 = (Function0) ((LinkedHashMap) C1GTK.LIZJ).get(this.a.a.a.b)) != null && ((Boolean) function0.invoke()).booleanValue()) {
                                if (this.a.a.a.a.n == 0 || System.currentTimeMillis() - this.a.a.a.a.n > 60000) {
                                    this.a.a.a.a.getClass();
                                    WindowCallbackC2337301GUj.LIZJ("DetectFreeze");
                                    ViewListRecord.LIZ();
                                    this.a.a.a.a.n = System.currentTimeMillis();
                                }
                            }
                        }
                    }
                }
            }
        }, "second");
    }
}
