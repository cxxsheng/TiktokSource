package X;

import android.os.Build;
import android.text.TextUtils;

/* renamed from: X.0IDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467270IDy {
    public static String LIZ() {
        if (C442370HGe.LJII()) {
            return "honor";
        }
        if (!TextUtils.isEmpty(C442370HGe.LIZJ("ro.vivo.os.build.display.id"))) {
            return "vivo";
        }
        if (C442370HGe.LJFF()) {
            return "oppo";
        }
        if ("HUAWEI".equalsIgnoreCase(Build.MANUFACTURER)) {
            return "huawei";
        }
        if (C442370HGe.LJIIIZ()) {
            return "xiaomi";
        }
        return "general";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1120000f8t LIZIZ(java.lang.String r11) {
        /*
            java.lang.String r0 = "brand"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            X.0f8t r3 = new X.0f8t
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "https://lf-dy-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/1325/gecko/resource/familiar_close_friends_float_guide_video_v2/close_friends_float_guide_video_v2_"
            r1.append(r0)
            r1.append(r11)
            java.lang.String r2 = ".mp4"
            r1.append(r2)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "close_friends_float_guide_video_v2_"
            r1.append(r0)
            r1.append(r11)
            r1.append(r2)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r6 = ""
            java.lang.String r7 = ""
            int r0 = r11.hashCode()
            switch(r0) {
                case -1206476313: goto L6b;
                case -759499589: goto L61;
                case 3418016: goto L54;
                case 3620012: goto L4d;
                case 99462250: goto L44;
                default: goto L3a;
            }
        L3a:
            r10 = 15000(0x3a98, double:7.411E-320)
        L3c:
            r8 = 582(0x246, float:8.16E-43)
            r9 = 1296(0x510, float:1.816E-42)
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            return r3
        L44:
            java.lang.String r0 = "honor"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L5e
            goto L3a
        L4d:
            java.lang.String r0 = "vivo"
            r11.equals(r0)
            goto L3a
        L54:
            java.lang.String r0 = "oppo"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L5e
            goto L3a
        L5e:
            r10 = 12000(0x2ee0, double:5.929E-320)
            goto L3c
        L61:
            java.lang.String r0 = "xiaomi"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L74
            goto L3a
        L6b:
            java.lang.String r0 = "huawei"
            boolean r0 = r11.equals(r0)
            if (r0 != 0) goto L74
            goto L3a
        L74:
            r10 = 16000(0x3e80, double:7.905E-320)
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C467270IDy.LIZIZ(java.lang.String):X.0f8t");
    }
}
