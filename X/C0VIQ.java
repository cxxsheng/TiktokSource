package X;

import android.text.TextUtils;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/* renamed from: X.0VIQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VIQ {
    public static final Set<Integer> LIZ = new HashSet(Arrays.asList(1, 6));

    public static String LIZIZ(String str) {
        if (!TextUtils.isEmpty(str) && str.contains("third_party_")) {
            return str.replace("third_party_", "");
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.lang.String r3) {
        /*
            X.01Z8 r0 = X.C01Z8.LIZIZ
            com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy r0 = r0.LIZ
            java.util.List r2 = r0.getThirdpartyLoginBindSkip()
            boolean r1 = com.bytedance.common.utility.collection.CollectionUtils.isEmpty(r2)
            r0 = 1
            if (r1 == 0) goto L10
            return r0
        L10:
            r3.getClass()
            int r0 = r3.hashCode()
            r1 = -1
            switch(r0) {
                case -1530308138: goto L4e;
                case -1134307907: goto L43;
                case -791575966: goto L39;
                case -471473230: goto L2f;
                case 635922494: goto L26;
                default: goto L1b;
            }
        L1b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            boolean r0 = r2.contains(r0)
            r0 = r0 ^ 1
            return r0
        L26:
            java.lang.String r0 = "toutiao_v2"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
            goto L1b
        L2f:
            java.lang.String r0 = "sina_weibo"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1b
            r1 = 2
            goto L1b
        L39:
            java.lang.String r0 = "weixin"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1b
            r1 = 1
            goto L1b
        L43:
            java.lang.String r0 = "toutiao"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L4c
            goto L1b
        L4c:
            r1 = 3
            goto L1b
        L4e:
            java.lang.String r0 = "qzone_sns"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L1b
            r1 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VIQ.LIZ(java.lang.String):boolean");
    }
}
