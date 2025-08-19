package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.newprivacylist.PrivacyListItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XKL, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XKL {
    public final User LIZ;
    public final PrivacyListItemType LIZIZ;

    public C0XKL() {
        this((PrivacyListItemType) null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XKL)) {
            return false;
        }
        C0XKL c0xkl = (C0XKL) obj;
        return Intrinsics.areEqual(this.LIZ, c0xkl.LIZ) && this.LIZIZ == c0xkl.LIZIZ;
    }

    public final int hashCode() {
        User user = this.LIZ;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        PrivacyListItemType privacyListItemType = this.LIZIZ;
        return iHashCode + (privacyListItemType != null ? privacyListItemType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivacyListItem(user=");
        sb.append(this.LIZ);
        sb.append(", itemType=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0XKL(PrivacyListItemType privacyListItemType, int i) {
        this((User) null, (i & 2) != 0 ? PrivacyListItemType.NORMAL : privacyListItemType);
    }

    public C0XKL(User user, PrivacyListItemType privacyListItemType) {
        this.LIZ = user;
        this.LIZIZ = privacyListItemType;
    }
}
