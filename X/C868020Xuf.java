package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.AdChargeConfig;
import com.ss.ugc.aweme.PreviewConfig;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xuf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C868020Xuf {
    public static final /* synthetic */ int LIZ = 0;

    public static AbstractC868010Xue LIZJ(Aweme aweme) {
        if (aweme == null) {
            return null;
        }
        return LIZIZ(-1L, aweme);
    }

    @JvmStatic
    public static final Pair<AdChargeConfig, Boolean> LIZ(Aweme aweme) {
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AdChargeConfig adChargeConfig = aweme.adChargeConfig;
        if (adChargeConfig != null) {
            C0G0D.LJI(Integer.valueOf(adChargeConfig.unlockNum));
        }
        if (C1693080u3D.LIZJ(aweme) && !C0Y4Z.LIZJ(aweme)) {
            z = true;
        } else {
            z = false;
        }
        return new Pair<>(adChargeConfig, Boolean.valueOf(z));
    }

    public static AbstractC868010Xue LIZIZ(long j, Aweme aweme) {
        String uid;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Pair<AdChargeConfig, Boolean> pairLIZ = LIZ(aweme);
        AdChargeConfig first = pairLIZ.getFirst();
        boolean zBooleanValue = pairLIZ.getSecond().booleanValue();
        if (first != null && zBooleanValue) {
            IAccountUserService iAccountUserServiceUserService = AccountProxyService.get().userService();
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (!iAccountUserServiceUserService.isMe(uid)) {
                if (first.hasPaid) {
                    return C868050Xui.LIZ;
                }
                PreviewConfig previewConfig = first.previewConfig;
                if (previewConfig != null && previewConfig.isPreview) {
                    if (j <= 0) {
                        return C868040Xuh.LIZ;
                    }
                    if (j < previewConfig.endTime) {
                        return C868070Xuk.LIZ;
                    }
                    return C868060Xuj.LIZ;
                }
                return C868030Xug.LIZ;
            }
        }
        return C868090Xum.LIZ;
    }
}
