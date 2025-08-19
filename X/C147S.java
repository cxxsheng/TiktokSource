package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.147S, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C147S implements AnonymousClass1475 {
    public Class<?>[] a;
    public InterfaceC202597148y[][] b;

    public final void LIZIZ() {
        int length;
        Class<?>[] clsArr = this.a;
        int i = 0;
        if (clsArr != null) {
            length = clsArr.length;
        } else {
            length = 0;
        }
        if (length >= 8) {
            return;
        }
        int iMin = Math.min(length + 2, 8);
        Class<?>[] clsArr2 = new Class[iMin];
        InterfaceC202597148y[][] interfaceC202597148yArr = new InterfaceC202597148y[iMin][];
        Class<?>[] clsArr3 = this.a;
        if (clsArr3 != null) {
            int length2 = clsArr3.length;
            int i2 = 0;
            int i3 = 0;
            while (i2 < length2) {
                clsArr2[i3] = clsArr3[i2];
                i2++;
                i3++;
            }
        }
        InterfaceC202597148y[][] interfaceC202597148yArr2 = this.b;
        if (interfaceC202597148yArr2 != null) {
            int length3 = interfaceC202597148yArr2.length;
            int i4 = 0;
            while (i < length3) {
                interfaceC202597148yArr[i4] = interfaceC202597148yArr2[i];
                i++;
                i4++;
            }
        }
        this.a = clsArr2;
        this.b = interfaceC202597148yArr;
    }

    public final <T extends InterfaceC202597148y> T LIZ(Class<T> clz) {
        InterfaceC202597148y[] interfaceC202597148yArr;
        Intrinsics.checkNotNullParameter(clz, "clz");
        Class<?>[] clsArr = this.a;
        int i = 0;
        if (clsArr != null) {
            int length = clsArr.length;
            int i2 = 0;
            int i3 = 0;
            Integer numValueOf = null;
            while (i2 < length) {
                int i4 = i3 + 1;
                if (Intrinsics.areEqual(clz, clsArr[i2])) {
                    numValueOf = Integer.valueOf(i3);
                }
                i2++;
                i3 = i4;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                InterfaceC202597148y[][] interfaceC202597148yArr2 = this.b;
                if (interfaceC202597148yArr2 != null && (interfaceC202597148yArr = interfaceC202597148yArr2[iIntValue]) != null) {
                    int length2 = interfaceC202597148yArr.length;
                    int i5 = 0;
                    while (i < length2) {
                        T t2 = (T) interfaceC202597148yArr[i];
                        int i6 = i5 + 1;
                        if (t2 != null) {
                            interfaceC202597148yArr[i5] = null;
                            return t2;
                        }
                        i++;
                        i5 = i6;
                    }
                }
            }
        }
        try {
            return clz.newInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.sy.h.obj5", "g", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0083 A[Catch: all -> 0x00d3, TRY_ENTER, TryCatch #0 {, blocks: (B:6:0x0005, B:8:0x0010, B:10:0x0014, B:12:0x001a, B:15:0x002c, B:18:0x0034, B:19:0x0038, B:21:0x003e, B:22:0x0042, B:26:0x004b, B:28:0x0053, B:29:0x0055, B:31:0x005d, B:32:0x0060, B:34:0x0064, B:37:0x006e, B:39:0x0072, B:41:0x0078, B:42:0x007b, B:36:0x006c, B:47:0x0083, B:49:0x0087, B:51:0x008c, B:53:0x009c, B:54:0x00a1, B:56:0x00b5, B:59:0x00bb, B:60:0x00be, B:61:0x00c0, B:62:0x00cb, B:13:0x0020), top: B:68:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LIZJ(X.InterfaceC202597148y r12) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C147S.LIZJ(X.148y):void");
    }
}
