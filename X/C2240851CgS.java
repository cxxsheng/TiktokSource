package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CgS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240851CgS implements C14GB {

    @SerializedName("from_user")
    public User a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String c;
    public final Aweme d;
    public final String e;
    public final int f;
    public final String g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2240851CgS)) {
            return false;
        }
        C2240851CgS c2240851CgS = (C2240851CgS) obj;
        return Intrinsics.areEqual(this.a, c2240851CgS.a) && Intrinsics.areEqual(this.b, c2240851CgS.b) && Intrinsics.areEqual(this.c, c2240851CgS.c) && Intrinsics.areEqual(this.d, c2240851CgS.d) && Intrinsics.areEqual(this.e, c2240851CgS.e) && this.f == c2240851CgS.f && Intrinsics.areEqual(this.g, c2240851CgS.g);
    }

    public final int hashCode() {
        User user = this.a;
        int iHashCode = (user == null ? 0 : user.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Aweme aweme = this.d;
        int iHashCode4 = (iHashCode3 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.f) * 31;
        String str4 = this.g;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendNoticeStruct(user=");
        sb.append(this.a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", aweme=");
        sb.append(this.d);
        sb.append(", labelText=");
        sb.append(this.e);
        sb.append(", labelType=");
        sb.append(this.f);
        sb.append(", labelTracking=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.b;
    }

    public final String LIZIZ() {
        return this.c;
    }

    @Override // X.C14GB
    public final Aweme getAweme() {
        return this.d;
    }

    @Override // X.C14GB
    public final String getLabelTracking() {
        return this.g;
    }

    @Override // X.C14GB
    public final int getLabelType() {
        return this.f;
    }

    @Override // X.C14GB
    public final User getUser() {
        return this.a;
    }

    public C2240851CgS() {
        this(null, null, null, null, "", 0, "");
    }

    public C2240851CgS(User user, String str, String str2, Aweme aweme, String str3, int i, String str4) {
        this.a = user;
        this.b = str;
        this.c = str2;
        this.d = aweme;
        this.e = str3;
        this.f = i;
        this.g = str4;
    }
}
