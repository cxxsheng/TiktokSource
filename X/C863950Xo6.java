package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Xo6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C863950Xo6 implements InterfaceC864560Xp5<SearchCardParams, C863150Xmo> {
    public static String LIZJ(SearchCardParams searchCardParams) {
        Aweme aweme;
        User author;
        String str;
        Aweme aweme2;
        User author2;
        Aweme aweme3;
        User author3;
        String str2 = null;
        if (searchCardParams != null && (aweme = searchCardParams.f8617m) != null && (author = aweme.getAuthor()) != null && author.roomData != null) {
            if (searchCardParams != null && (aweme3 = searchCardParams.f8617m) != null && (author3 = aweme3.getAuthor()) != null) {
                str = author3.roomData;
            } else {
                str = null;
            }
            if (!TextUtils.equals(str, "")) {
                if (searchCardParams != null && (aweme2 = searchCardParams.f8617m) != null && (author2 = aweme2.getAuthor()) != null) {
                    str2 = author2.roomData;
                }
                try {
                    String string = JSONObjectProtectorUtils.getString(new JSONObject(str2).optJSONObject("paid_live_data"), "view_right");
                    if (!Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                        if (Intrinsics.areEqual(string, "2")) {
                            return "regular";
                        }
                        return "try";
                    }
                    return "regular";
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.com7.he.ava.mo.ava2", "gvrim", "java/lang/Throwable", ProfileManager.VERSION);
                    return "try";
                }
            }
            return "try";
        }
        return "try";
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C863970Xo8 LIZIZ(com.ss.android.ugc.aweme.base.SearchCardParams r22) {
        /*
            r21 = this;
            java.lang.String r0 = "sourceModel"
            r8 = r22
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.f8617m
            if (r0 == 0) goto Lbe
            com.ss.android.ugc.aweme.profile.model.User r7 = r0.getAuthor()
            if (r7 == 0) goto Lbe
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r8.f8617m
            r2 = 0
            if (r6 == 0) goto Lb2
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.getAuthor()
            r5 = 1
            if (r0 == 0) goto La0
            long r3 = r0.liveStatus
            int r1 = (int) r3
            r0 = 3
            if (r1 != r0) goto La0
        L23:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.f8617m
            r3 = 0
            if (r0 == 0) goto L7f
            r0.isLive()
            if (r5 == 0) goto L83
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r1 = "#0075FF"
            java.lang.String r0 = "#15B1F4"
            r4.<init>(r1, r0)
        L36:
            com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model.LiveStatus r16 = com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model.LiveStatus.FIRST_LIVE
        L38:
            com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model.AvatarSize r17 = com.ss.android.ugc.aweme.discover.mixfeed.components.header.avatar.model.AvatarSize.SIZE_40
            if (r4 == 0) goto L7c
            java.lang.Object r1 = r4.getFirst()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r4.getSecond()
            java.lang.String r0 = (java.lang.String) r0
        L48:
            X.0Xo9 r15 = new X.0Xo9
            com.ss.android.ugc.aweme.utils.UserVerify r8 = new com.ss.android.ugc.aweme.utils.UserVerify
            com.ss.android.ugc.aweme.base.model.UrlModel r9 = r7.getAvatarThumb()
            java.lang.String r10 = r7.getCustomVerify()
            java.lang.String r11 = r7.getEnterpriseVerifyReason()
            int r4 = r7.getVerificationType()
            java.lang.Integer r12 = java.lang.Integer.valueOf(r4)
            java.lang.String r13 = r7.getWeiboVerify()
            com.ss.android.ugc.aweme.profile.model.UserCertInfo r14 = r7.getAccountCertInfoStruct()
            r8.<init>(r9, r10, r11, r12, r13, r14)
            r4 = 14
            r15.<init>(r8, r2, r3, r4)
            X.0Xo8 r14 = new X.0Xo8
            r20 = 4
            r18 = r1
            r19 = r0
            r14.<init>(r15, r16, r17, r18, r19, r20)
            return r14
        L7c:
            r1 = r3
            r0 = r3
            goto L48
        L7f:
            r4 = r3
            if (r5 == 0) goto L9d
            goto L36
        L83:
            com.ss.aweme.paas.CallScope r1 = new com.ss.aweme.paas.CallScope
            r1.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r1.getHasMatched()
            if (r0 != 0) goto Lb5
            r1.getCallResult()
            kotlin.Pair r4 = new kotlin.Pair
            java.lang.String r1 = "#FF1764"
            java.lang.String r0 = "#ED3495"
            r4.<init>(r1, r0)
        L9d:
            r16 = r3
            goto L38
        La0:
            com.ss.android.ugc.aweme.profile.model.User r0 = r6.getAuthor()
            boolean r0 = X.C928740aAP.LJ(r0)
            if (r0 != 0) goto L23
            boolean r0 = X.C928740aAP.LIZLLL(r6)
            if (r0 == 0) goto Lb2
            goto L23
        Lb2:
            r5 = 0
            goto L23
        Lb5:
            r1.getCallResult()
            kotlin.KotlinNothingValueException r0 = new kotlin.KotlinNothingValueException
            r0.<init>()
            throw r0
        Lbe:
            X.0Xo8 r0 = new X.0Xo8
            r1 = 0
            r6 = 63
            r2 = r1
            r3 = r1
            r4 = r1
            r5 = r1
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C863950Xo6.LIZIZ(com.ss.android.ugc.aweme.base.SearchCardParams):X.0Xo8");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0184 A[PHI: r36
      0x0184: PHI (r36v3 java.lang.String) = (r36v0 java.lang.String), (r36v4 java.lang.String) binds: [B:14:0x0032, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x017c  */
    @Override // X.InterfaceC864560Xp5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C863150Xmo LIZ(com.ss.android.ugc.aweme.base.SearchCardParams r52) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C863950Xo6.LIZ(java.lang.Object):java.lang.Object");
    }
}
