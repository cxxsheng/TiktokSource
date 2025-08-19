package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.MixStatusStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uDA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699250uDA {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C1699250uDA();
    }

    @JvmStatic
    public static final int LIZ(MixStruct mixStruct) {
        if (mixStruct == null) {
            return -1;
        }
        MixStatusStruct mixStatusStruct = mixStruct.status;
        if (mixStatusStruct != null && mixStatusStruct.getStatus() == 0) {
            return 1000021;
        }
        MixStatusStruct mixStatusStruct2 = mixStruct.status;
        if (mixStatusStruct2 != null && mixStatusStruct2.getStatus() == 1) {
            return 1000022;
        }
        MixStatusStruct mixStatusStruct3 = mixStruct.status;
        if (mixStatusStruct3 != null && mixStatusStruct3.getStatus() == 3) {
            return 1000023;
        }
        MixStatusStruct mixStatusStruct4 = mixStruct.status;
        if (mixStatusStruct4 == null || mixStatusStruct4.getStatus() != 4) {
            return 0;
        }
        return 1000024;
    }

    @JvmStatic
    public static final int LIZIZ(Aweme aweme, boolean z) {
        User author;
        if (aweme == null) {
            return -1;
        }
        if (aweme.isDelete()) {
            return 1000011;
        }
        PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
        if (!privacyPermissionService.LIZ(aweme)) {
            AwemeStatus status = aweme.getStatus();
            if (status != null && Intrinsics.areEqual(status.isPrivate, Boolean.TRUE)) {
                return 1000012;
            }
            if (aweme.isProhibited()) {
                return 1000013;
            }
            if (aweme.isSelfSee()) {
                return 1000014;
            }
            if (aweme.getAuthor() != null && aweme.getFollowStatus() == 0 && privacyPermissionService.LJIIJJI(aweme)) {
                return 1000015;
            }
            if (aweme.getAuthor() != null && aweme.getFollowStatus() == 1 && privacyPermissionService.LJIIJJI(aweme)) {
                return 1000016;
            }
            User author2 = aweme.getAuthor();
            if (author2 != null && author2.isBlocked()) {
                return 1000017;
            }
            User author3 = aweme.getAuthor();
            if (author3 != null && author3.isBlock) {
                return 1000017;
            }
            if (aweme.getAuthor() != null && (author = aweme.getAuthor()) != null && author.isSecret() && aweme.getFollowStatus() == 0) {
                return 1000018;
            }
            if (!z) {
                return 0;
            }
            return LIZ(aweme.getMixInfo());
        }
        return 1000012;
    }
}
