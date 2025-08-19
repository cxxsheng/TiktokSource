package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.im.abtest.ImAwemeCanShowOptSettings;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.aweme.AwemeDetailRequestOptimizeSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AwemeFilter;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryCacheModel;
import com.ss.android.ugc.aweme.im.sdk.chat.preload.aweme.AwemePreloadMemoryOptExperiment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v5G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732790v5G {
    public static final C1732790v5G LIZ = new C1732790v5G();

    public static int LJII(int i) {
        switch (i) {
            case 1:
                return 30;
            case 2:
                return 40;
            case 3:
                return 20;
            case 4:
                return 50;
            case 5:
                return 60;
            case 6:
                return 70;
            case 7:
                return 80;
            case 8:
            case 11:
            default:
                return 10;
            case 9:
                return 90;
            case 10:
                return 100;
            case 12:
                return 101;
            case 13:
                return 102;
        }
    }

    public static Integer LIZIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String strLIZLLL = LIZLLL(msg);
        if (strLIZLLL != null) {
            return StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZLLL);
        }
        return null;
    }

    public static String LIZLLL(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return msg.getLocalExt().get("l:aweme_state");
    }

    public static String LJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return msg.getLocalExt().get("l:aweme_legal_title");
    }

    public static String LJFF(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        return msg.getLocalExt().get("l:aweme_info_update_time");
    }

    @JvmStatic
    public static final long LIZJ(Message msg) {
        Long lSafeToLong;
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = msg.getLocalExt().get("l:aweme_info_update_time");
        if (str != null && (lSafeToLong = IMExtKt.safeToLong(str)) != null) {
            return System.currentTimeMillis() - lSafeToLong.longValue();
        }
        return -1L;
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(Message msg) {
        ReferenceInfo referenceInfo;
        Long l;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C1707020uPh.LIZ() && (msg.getMsgType() == 12 || ((referenceInfo = msg.getReferenceInfo()) != null && (l = referenceInfo.ref_message_type) != null && ((int) l.longValue()) == 12))) {
            return true;
        }
        LIZ.getClass();
        Integer numLIZIZ = LIZIZ(msg);
        if (numLIZIZ != null && numLIZIZ.intValue() != 0) {
            return false;
        }
        return true;
    }

    public static int LIZ(Object obj) {
        if (obj == null) {
            IMLog.LIZJ("aweme is not normal when get State by aweme !awemeid->null, reason->aweme is MISSED.");
            if (((Boolean) AwemeDetailRequestOptimizeSettings.LIZ.getValue()).booleanValue()) {
                return 0;
            }
            return 10;
        }
        if (obj instanceof Aweme) {
            return LJI((Aweme) obj);
        }
        if (!(obj instanceof AwemeFilter)) {
            return 0;
        }
        AwemeFilter awemeFilter = (AwemeFilter) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme is not normal when get State by awemeFilter !awemeid->");
        sb.append(awemeFilter.getAwemeId());
        sb.append(", awemeFilter reason->");
        sb.append(awemeFilter.getReason());
        IMLog.LIZJ(StringBuilderCache.release(sb));
        return LJII(awemeFilter.getReason());
    }

    public static void LJIIIZ(List list) {
        if (!C1729080uzH.LIZJ) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Aweme aweme = (Aweme) it.next();
            if (AwemePreloadMemoryOptExperiment.LIZ().LIZ()) {
                ComponentCallbacks2C1729540v01.a.LIZJ(aweme);
            } else {
                AwemePreloadMemoryCacheModel.LJ(aweme);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme user digg ");
            sb.append(aweme.getUserDigg());
            IMLog.LIZ(StringBuilderCache.release(sb));
        }
    }

    public static int LJI(Aweme target) {
        boolean z;
        boolean z2;
        Integer numValueOf;
        AwemeStatus.ReviewResult reviewResult;
        Intrinsics.checkNotNullParameter(target, "target");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getHostEnv().LJIILL();
        if (target.getFollowStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        boolean zLJII = C568800MCl.LJII(target.getAuthorUid());
        if (target.getFollowStatus() != 1 && target.getFollowStatus() != 2) {
            z2 = false;
        } else {
            z2 = true;
        }
        Boolean boolValueOf = null;
        if (z && !zLJII && platformAbility.getPrivacy().LIZ(target)) {
            AwemeStatus status = target.getStatus();
            if (status != null && (reviewResult = status.getReviewResult()) != null) {
                numValueOf = Integer.valueOf(reviewResult.getReviewStatus());
            } else {
                numValueOf = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getStateByAweme isSelfSee ");
            sb.append(target.isSelfSee());
            sb.append(" status ");
            sb.append(numValueOf);
            IMLog.i(StringBuilderCache.release(sb));
            if (!target.isSelfSee()) {
                return 0;
            }
            if (numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 4 || numValueOf.intValue() == -1)) {
                return 0;
            }
        }
        if (target.isDelete()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("aweme is not normal when get State by aweme !awemeid->");
            sb2.append(target.getAid());
            sb2.append(", reason->aweme is DELETE");
            IMLog.LIZJ(StringBuilderCache.release(sb2));
            return 80;
        }
        if (C193400i1.LIZ) {
            if (target.isInReviewing() && !zLJII) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("aweme is not normal when get State by aweme !awemeid->");
                sb3.append(target.getAid());
                sb3.append(", reason->aweme is in REVIEWING");
                IMLog.LIZJ(StringBuilderCache.release(sb3));
                return 20;
            }
        } else if (target.isInReviewing() && !z && !zLJII) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("aweme is not normal when get State by aweme !awemeid->");
            sb4.append(target.getAid());
            sb4.append(", reason->aweme is in REVIEWING");
            IMLog.LIZJ(StringBuilderCache.release(sb4));
            return 20;
        }
        if (target.isProhibited()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("aweme is not normal when get State by aweme !awemeid->");
            sb5.append(target.getAid());
            sb5.append(", reason->aweme is PROHIBITED");
            IMLog.LIZJ(StringBuilderCache.release(sb5));
            return 30;
        }
        if (target.isSelfSee()) {
            if (target.isInReviewing()) {
                if (!zLJII && !z) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("aweme is not normal when get State by aweme !awemeid->");
                    sb6.append(target.getAid());
                    sb6.append(", reason->aweme is REVIEWING and self see.");
                    IMLog.LIZJ(StringBuilderCache.release(sb6));
                    return 20;
                }
            } else if (!zLJII) {
                if (((Boolean) ImAwemeCanShowOptSettings.LIZ.getValue()).booleanValue() && z) {
                    AwemeStatus status2 = target.getStatus();
                    if (status2 != null) {
                        boolValueOf = Boolean.valueOf(status2.shouldShowReviewStatus());
                    }
                    if (!C0G0D.LIZLLL(boolValueOf)) {
                        if (!platformAbility.getPrivacy().LIZ(target) || platformAbility.getPrivacy().LJII(target)) {
                            return 0;
                        }
                        StringBuilder sb7 = StringBuilderCache.get();
                        sb7.append("aweme is not normal when get State by aweme !awemeid->");
                        sb7.append(target.getAid());
                        sb7.append(", reason->aweme is ILLEGAL and self see.");
                        IMLog.LIZJ(StringBuilderCache.release(sb7));
                        return 40;
                    }
                }
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("aweme is not normal when get State by aweme !awemeid->");
                sb8.append(target.getAid());
                sb8.append(", reason->aweme is ILLEGAL and self see 2.");
                IMLog.LIZJ(StringBuilderCache.release(sb8));
                return 40;
            }
        }
        if (platformAbility.getPrivacy().LIZ(target) && !zLJII) {
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("aweme is not normal when get State by aweme !awemeid->");
            sb9.append(target.getAid());
            sb9.append(", reason->aweme is PRIVATE.");
            IMLog.LIZJ(StringBuilderCache.release(sb9));
            return 60;
        }
        if (platformAbility.getPrivacy().LJIIIIZZ(target) && !zLJII && !z) {
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("aweme is not normal when get State by aweme !awemeid->");
            sb10.append(target.getAid());
            sb10.append(", reason->aweme is FRIENDS_SEE.");
            IMLog.LIZJ(StringBuilderCache.release(sb10));
            return 50;
        }
        User author = target.getAuthor();
        if (author == null || !author.isSecret() || z2 || zLJII) {
            return 0;
        }
        StringBuilder sb11 = StringBuilderCache.get();
        sb11.append("aweme is not normal when get State by aweme !awemeid->");
        sb11.append(target.getAid());
        sb11.append(", reason->aweme is from PRIVATE_ACCOUNT.");
        IMLog.LIZJ(StringBuilderCache.release(sb11));
        return 70;
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x0329  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIJ(com.bytedance.im.core.model.Message r14, java.lang.Object r15, java.lang.String r16, java.lang.String r17) {
        /*
            Method dump skipped, instructions count: 905
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1732790v5G.LJIIJ(com.bytedance.im.core.model.Message, java.lang.Object, java.lang.String, java.lang.String):boolean");
    }
}
