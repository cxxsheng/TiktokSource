package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240871CgU implements C14GB {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String b;

    @SerializedName("aweme")
    public final Aweme c;

    @SerializedName("from_user")
    public final User d;

    @SerializedName("image_url")
    public final UrlModel e;

    @SerializedName("forward_id")
    public final String f;

    @SerializedName("label_text")
    public final String g;

    @SerializedName("label_type")
    public final int h;

    @SerializedName("label_tracking")
    public final String i;

    @SerializedName("status")
    public final int j;

    @SerializedName("relation_label")
    public final RelationDynamicLabel k;

    @SerializedName("parent_id")
    public final String l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2240871CgU)) {
            return false;
        }
        C2240871CgU c2240871CgU = (C2240871CgU) obj;
        return Intrinsics.areEqual(this.a, c2240871CgU.a) && Intrinsics.areEqual(this.b, c2240871CgU.b) && Intrinsics.areEqual(this.c, c2240871CgU.c) && Intrinsics.areEqual(this.d, c2240871CgU.d) && Intrinsics.areEqual(this.e, c2240871CgU.e) && Intrinsics.areEqual(this.f, c2240871CgU.f) && Intrinsics.areEqual(this.g, c2240871CgU.g) && this.h == c2240871CgU.h && Intrinsics.areEqual(this.i, c2240871CgU.i) && this.j == c2240871CgU.j && Intrinsics.areEqual(this.k, c2240871CgU.k) && Intrinsics.areEqual(this.l, c2240871CgU.l);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Aweme aweme = this.c;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        User user = this.d;
        int iHashCode4 = (iHashCode3 + (user == null ? 0 : user.hashCode())) * 31;
        UrlModel urlModel = this.e;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str3 = this.f;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.g;
        int iHashCode7 = (((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.h) * 31;
        String str5 = this.i;
        int iHashCode8 = (((iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.j) * 31;
        RelationDynamicLabel relationDynamicLabel = this.k;
        int iHashCode9 = (iHashCode8 + (relationDynamicLabel == null ? 0 : relationDynamicLabel.hashCode())) * 31;
        String str6 = this.l;
        return iHashCode9 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "ForwardNotice(content=" + this.a + ", title=" + this.b + ", aweme=" + this.c + ", user=" + this.d + ", imageUrl=" + this.e + ", forwardId=" + this.f + ", labelText=" + this.g + ", labelType=" + this.h + ", labelTracking=" + this.i + ", status=" + this.j + ", relationLabel=" + this.k + ", parentId=" + this.l + ')';
    }

    public final String LIZ() {
        return this.a;
    }

    public final String LIZIZ() {
        return this.f;
    }

    public final UrlModel LIZJ() {
        return this.e;
    }

    @Override // X.C14GB
    public final Aweme getAweme() {
        return this.c;
    }

    @Override // X.C14GB
    public final String getLabelText() {
        return this.g;
    }

    @Override // X.C14GB
    public final String getLabelTracking() {
        return this.i;
    }

    @Override // X.C14GB
    public final int getLabelType() {
        return this.h;
    }

    public final RelationDynamicLabel getRelationLabel() {
        return this.k;
    }

    @Override // X.C14GB
    public final User getUser() {
        return this.d;
    }

    public C2240871CgU(String str, String str2, Aweme aweme, User user, UrlModel urlModel, String str3, String str4, int i, String str5, int i2, RelationDynamicLabel relationDynamicLabel, String str6) {
        this.a = str;
        this.b = str2;
        this.c = aweme;
        this.d = user;
        this.e = urlModel;
        this.f = str3;
        this.g = str4;
        this.h = i;
        this.i = str5;
        this.j = i2;
        this.k = relationDynamicLabel;
        this.l = str6;
    }
}
