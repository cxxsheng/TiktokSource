package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0wCF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775560wCF implements IMomentUser {

    @SerializedName(alternate = {"LIZIZ", "LIZ"}, value = "actual_user")
    public final User LIZ;
    public final List<String> LIZIZ;

    public final User LIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser
    public final List<String> getAvatarUrlList() {
        return this.LIZIZ;
    }

    public C1775560wCF() {
        this(null);
    }

    public final Integer LIZIZ() {
        int gender;
        User user = this.LIZ;
        if (user != null) {
            gender = user.getGender();
        } else {
            gender = 0;
        }
        return Integer.valueOf(gender);
    }

    public final String LIZJ() {
        User user = this.LIZ;
        if (user != null) {
            return user.getUid();
        }
        return null;
    }

    public final boolean LIZLLL() {
        User user = this.LIZ;
        if (user != null) {
            return user.isSecret();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser
    public final int getFriendCount() {
        User user = this.LIZ;
        if (user == null) {
            return 0;
        }
        return RangesKt___RangesKt.coerceAtLeast(user.getNewFriendCount(), 0);
    }

    public C1775560wCF(User user) {
        UrlModel avatarThumb;
        List<String> urlList;
        UrlModel avatarMedium;
        List<String> urlList2;
        this.LIZ = user;
        this.LIZIZ = (user == null || (avatarMedium = user.getAvatarMedium()) == null || (urlList2 = avatarMedium.getUrlList()) == null) ? CollectionsKt__CollectionsKt.emptyList() : urlList2;
        if (user != null && (avatarThumb = user.getAvatarThumb()) != null && (urlList = avatarThumb.getUrlList()) != null) {
            CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList);
        }
    }
}
