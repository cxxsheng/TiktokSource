package X;

import com.bytedance.im.core.model.Message;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yO2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859750yO2 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Message message) {
        String str;
        Map<String, String> ext;
        if (message != null && (ext = message.getExt()) != null) {
            str = ext.get("a:hint_type");
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual("64", str) && !Intrinsics.areEqual("65", str)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.bytedance.im.core.model.Message r9, boolean r10) {
        /*
            boolean r0 = X.C1859760yO3.LIZ(r9)
            r8 = 0
            if (r0 != 0) goto L8
            return r8
        L8:
            if (r9 == 0) goto L2c
            java.util.Map r1 = r9.getExt()
            if (r1 == 0) goto L2c
            java.lang.String r0 = "a:hint_type"
            java.lang.Object r3 = r1.get(r0)
            java.lang.String r3 = (java.lang.String) r3
        L18:
            java.lang.String r0 = "44"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L2e
            android.content.Context r1 = X.C1740710vI2.LIZJ()
            r0 = 2131839837(0x7f114b5d, float:1.9312937E38)
            java.lang.String r0 = r1.getString(r0)
            return r0
        L2c:
            r3 = r8
            goto L18
        L2e:
            if (r10 == 0) goto L53
            r4 = 0
            if (r9 == 0) goto L50
            long r6 = r9.getCreatedAt()
        L38:
            X.0vXK r0 = com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig r0 = X.C1750190vXK.LIZ()
            com.bytedance.keva.Keva r1 = r0.getUidKeva()
            java.lang.String r0 = "strange_box_last_click_msg_time"
            long r1 = r1.getLong(r0, r4)
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto L53
        L4f:
            return r8
        L50:
            r6 = 0
            goto L38
        L53:
            if (r3 == 0) goto L4f
            int r0 = r3.hashCode()
            switch(r0) {
                case 1722: goto L94;
                case 1723: goto L89;
                case 1724: goto L7e;
                case 1725: goto L73;
                case 1726: goto L68;
                case 1727: goto L5d;
                default: goto L5c;
            }
        L5c:
            return r8
        L5d:
            java.lang.String r0 = "65"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4f
            java.lang.String r8 = "[直播间互动过的商家回复了你]"
            return r8
        L68:
            java.lang.String r0 = "64"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4f
            java.lang.String r8 = "[评论过的商家回复了你]"
            return r8
        L73:
            java.lang.String r0 = "63"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4f
            java.lang.String r8 = "[直播间互动过]"
            return r8
        L7e:
            java.lang.String r0 = "62"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4f
            java.lang.String r8 = "[评论过的商家]"
            return r8
        L89:
            java.lang.String r0 = "61"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4f
            java.lang.String r8 = "[你互动过]"
            return r8
        L94:
            java.lang.String r0 = "60"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L4f
            java.lang.String r8 = "[你评论过]"
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859750yO2.LIZ(com.bytedance.im.core.model.Message, boolean):java.lang.String");
    }
}
