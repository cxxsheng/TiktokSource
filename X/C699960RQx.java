package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.jvm.JvmStatic;

@ABKey("record_post_task_launch_config")
/* renamed from: X.0RQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699960RQx {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "record_post_task_launch_config", 31744, 0);
    public static final boolean LIZIZ = LIZ(1);
    public static final boolean LIZJ = LIZ(2);
    public static final boolean LIZLLL = LIZ(4);
    public static final boolean LJ = LIZ(8);
    public static final boolean LJFF = LIZ(16);
    public static final long LJI;

    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    static {
        /*
            X.0RQx r0 = new X.0RQx
            com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
            r3 = 31744(0x7c00, float:4.4483E-41)
            r2 = 0
            r1 = 1
            java.lang.String r0 = "record_post_task_launch_config"
            int r0 = r4.getIntValue(r1, r0, r3, r2)
            X.C699960RQx.LIZ = r0
            boolean r0 = LIZ(r1)
            X.C699960RQx.LIZIZ = r0
            r0 = 2
            boolean r0 = LIZ(r0)
            X.C699960RQx.LIZJ = r0
            r0 = 4
            boolean r0 = LIZ(r0)
            X.C699960RQx.LIZLLL = r0
            r0 = 8
            boolean r0 = LIZ(r0)
            X.C699960RQx.LJ = r0
            r0 = 16
            boolean r0 = LIZ(r0)
            X.C699960RQx.LJFF = r0
            r0 = 32
            boolean r0 = LIZ(r0)
            if (r0 == 0) goto L43
            r0 = 3000(0xbb8, double:1.482E-320)
        L40:
            X.C699960RQx.LJI = r0
            return
        L43:
            r0 = 64
            boolean r0 = LIZ(r0)
            if (r0 != 0) goto L61
            r0 = 128(0x80, float:1.794E-43)
            boolean r0 = LIZ(r0)
            if (r0 == 0) goto L56
            r0 = 7000(0x1b58, double:3.4585E-320)
            goto L40
        L56:
            r0 = 256(0x100, float:3.59E-43)
            boolean r0 = LIZ(r0)
            if (r0 == 0) goto L61
            r0 = 10000(0x2710, double:4.9407E-320)
            goto L40
        L61:
            r0 = 5000(0x1388, double:2.4703E-320)
            goto L40
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C699960RQx.<clinit>():void");
    }

    @JvmStatic
    public static final boolean LIZ(int i) {
        if ((i & LIZ) != 0) {
            return true;
        }
        return false;
    }
}
