package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.161a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207487161a {
    public static boolean LIZ(Aweme aweme, IntentChannel channel) {
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Intrinsics.checkNotNullParameter(channel, "channel");
        ShareInfo shareInfo = aweme.getShareInfo();
        if (shareInfo != null && (numLIZJ = LIZJ(shareInfo, channel.key())) != null && numLIZJ.intValue() == 1) {
            return true;
        }
        return false;
    }

    public static Integer LIZJ(ShareInfo shareInfo, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String str = shareInfo.shareChannelConfig;
            if (str == null) {
                str = "{}";
            }
            return Integer.valueOf(JSONObjectProtectorUtils.getInt(new JSONObject(str), key));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.imp.sha157", "gshcha2j", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0092  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(X.InterfaceC1094210eTI r7, int r8) {
        /*
            java.lang.String r0 = "channel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.161b r0 = X.C207488161b.LIZ
            r0.getClass()
            X.161c r0 = X.C207488161b.LIZJ
            java.lang.String r5 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.improve.SharePlatformSdkModel"
            if (r0 == 0) goto La6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r5)
        L13:
            X.161d r6 = r0.LIZ()
            X.161e r3 = r0.LIZIZ()
            X.161f r2 = r0.LIZJ()
            java.lang.String r1 = r7.key()
            int r0 = r1.hashCode()
            r5 = 1
            r4 = 0
            switch(r0) {
                case -929929834: goto L83;
                case -791575966: goto L7a;
                case 3616: goto L4f;
                case 108102557: goto L58;
                case 113011944: goto L2d;
                default: goto L2c;
            }
        L2c:
            return r4
        L2d:
            java.lang.String r0 = "weibo"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
            boolean r0 = r2.LIZ()
            if (r0 == 0) goto L2c
            X.161g[] r3 = r2.LIZIZ()
            int r2 = r3.length
            r1 = 0
        L41:
            if (r1 >= r2) goto Lcf
            r0 = r3[r1]
            int r0 = r0.LIZ()
            if (r0 != r8) goto L4c
            return r5
        L4c:
            int r1 = r1 + 1
            goto L41
        L4f:
            java.lang.String r0 = "qq"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L60
            return r4
        L58:
            java.lang.String r0 = "qzone"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
        L60:
            boolean r0 = r6.LIZ()
            if (r0 == 0) goto L2c
            X.161g[] r3 = r6.LIZIZ()
            int r2 = r3.length
            r1 = 0
        L6c:
            if (r1 >= r2) goto Ld0
            r0 = r3[r1]
            int r0 = r0.LIZ()
            if (r0 != r8) goto L77
            return r5
        L77:
            int r1 = r1 + 1
            goto L6c
        L7a:
            java.lang.String r0 = "weixin"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8c
            return r4
        L83:
            java.lang.String r0 = "weixin_moments"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8c
            return r4
        L8c:
            boolean r0 = r3.LIZ()
            if (r0 == 0) goto L2c
            X.161g[] r3 = r3.LIZIZ()
            int r2 = r3.length
            r1 = 0
        L98:
            if (r1 >= r2) goto L2c
            r0 = r3[r1]
            int r0 = r0.LIZ()
            if (r0 != r8) goto La3
            return r5
        La3:
            int r1 = r1 + 1
            goto L98
        La6:
            com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()     // Catch: java.lang.Exception -> Lba
            java.lang.String r2 = "android_platform_share_sdk"
            java.lang.Class<X.161c> r0 = X.C207489161c.class
            X.161c r1 = X.C207488161b.LIZIZ     // Catch: java.lang.Exception -> Lba
            java.lang.Object r0 = r3.getValueSafely(r2, r0, r1)     // Catch: java.lang.Exception -> Lba
            X.161c r0 = (X.C207489161c) r0     // Catch: java.lang.Exception -> Lba
            if (r0 != 0) goto Lc8
            r0 = r1
            goto Lc8
        Lba:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sha.imp.sha117"
            java.lang.String r0 = "gva"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            X.161c r0 = X.C207488161b.LIZIZ
        Lc8:
            X.C207488161b.LIZJ = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r5)
            goto L13
        Lcf:
            return r4
        Ld0:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C207487161a.LIZIZ(X.0eTI, int):boolean");
    }
}
