package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.socialnotice.bean.InteractiveTitleStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CgT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240861CgT implements C14GB {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String a;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String b;

    @SerializedName("hint_with_params")
    public final InteractiveTitleStruct c;

    @SerializedName("visitor")
    public final List<User> d;

    @SerializedName("merge_count")
    public int e;

    @SerializedName("label_text")
    public final String f;

    @SerializedName("label_type")
    public final int g;
    public final User h;
    public final Aweme i;
    public final String j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2240861CgT)) {
            return false;
        }
        C2240861CgT c2240861CgT = (C2240861CgT) obj;
        return Intrinsics.areEqual(this.a, c2240861CgT.a) && Intrinsics.areEqual(this.b, c2240861CgT.b) && Intrinsics.areEqual(this.c, c2240861CgT.c) && Intrinsics.areEqual(this.d, c2240861CgT.d) && this.e == c2240861CgT.e && Intrinsics.areEqual(this.f, c2240861CgT.f) && this.g == c2240861CgT.g && Intrinsics.areEqual(this.h, c2240861CgT.h) && Intrinsics.areEqual(this.i, c2240861CgT.i) && Intrinsics.areEqual(this.j, c2240861CgT.j);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        InteractiveTitleStruct interactiveTitleStruct = this.c;
        int iHashCode3 = (iHashCode2 + (interactiveTitleStruct == null ? 0 : interactiveTitleStruct.hashCode())) * 31;
        List<User> list = this.d;
        int iHashCode4 = (((iHashCode3 + (list == null ? 0 : list.hashCode())) * 31) + this.e) * 31;
        String str3 = this.f;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.g) * 31;
        User user = this.h;
        int iHashCode6 = (iHashCode5 + (user == null ? 0 : user.hashCode())) * 31;
        Aweme aweme = this.i;
        int iHashCode7 = (iHashCode6 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str4 = this.j;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VisitorNoticeStruct(title=");
        sb.append(this.a);
        sb.append(", content=");
        sb.append(this.b);
        sb.append(", hint=");
        sb.append(this.c);
        sb.append(", visitorList=");
        sb.append(this.d);
        sb.append(", mergeCount=");
        sb.append(this.e);
        sb.append(", labelText=");
        sb.append(this.f);
        sb.append(", labelType=");
        sb.append(this.g);
        sb.append(", user=");
        sb.append(this.h);
        sb.append(", aweme=");
        sb.append(this.i);
        sb.append(", labelTracking=");
        sb.append(this.j);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.b;
    }

    public final InteractiveTitleStruct LIZIZ() {
        return this.c;
    }

    public final String LIZJ() {
        return this.a;
    }

    public final List<User> LIZLLL() {
        return this.d;
    }

    @Override // X.C14GB
    public final Aweme getAweme() {
        return this.i;
    }

    @Override // X.C14GB
    public final String getLabelText() {
        return this.f;
    }

    @Override // X.C14GB
    public final String getLabelTracking() {
        return this.j;
    }

    @Override // X.C14GB
    public final int getLabelType() {
        return this.g;
    }

    @Override // X.C14GB
    public final User getUser() {
        return this.h;
    }

    public C2240861CgT() {
        this(null, null, null, null, 0, "", 0, null, null, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2240861CgT(String str, String str2, InteractiveTitleStruct interactiveTitleStruct, List<? extends User> list, int i, String str3, int i2, User user, Aweme aweme, String str4) {
        this.a = str;
        this.b = str2;
        this.c = interactiveTitleStruct;
        this.d = list;
        this.e = i;
        this.f = str3;
        this.g = i2;
        this.h = user;
        this.i = aweme;
        this.j = str4;
    }
}
