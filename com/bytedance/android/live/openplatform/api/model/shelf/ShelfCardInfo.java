package com.bytedance.android.live.openplatform.api.model.shelf;

import X.C0A2Z;
import X.C1469970oFM;
import X.C1470590oGM;
import X.C1473310oKk;
import X.C1558205wf;
import X.C1607280rop;
import X.C1621630sBy;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.C634170OnM;
import X.InterfaceC1471260oHR;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.openplatform.api.model.shelf.AuditInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

@ProtoMessage("webcast.data.ShelfCardInfo")
/* loaded from: classes25.dex */
public final class ShelfCardInfo implements Parcelable, InterfaceC1471260oHR, InterfaceC2508409lX {
    public static final Parcelable.Creator<ShelfCardInfo> CREATOR = new Parcelable.Creator<ShelfCardInfo>() { // from class: X.0oGm
        @Override // android.os.Parcelable.Creator
        public final ShelfCardInfo[] newArray(int i) {
            return new ShelfCardInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShelfCardInfo createFromParcel(Parcel parcel) {
            boolean z;
            ArrayList arrayList;
            boolean z2;
            boolean z3;
            ArrayList arrayList2;
            ProductInfo productInfoCreateFromParcel;
            boolean z4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            String string5 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(parcel.readParcelable(ShelfCardInfo.class.getClassLoader()));
                }
            }
            String string6 = parcel.readString();
            int i3 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            long j3 = parcel.readLong();
            String string7 = parcel.readString();
            int i4 = parcel.readInt();
            String string8 = parcel.readString();
            String string9 = parcel.readString();
            int i5 = parcel.readInt();
            String string10 = parcel.readString();
            String string11 = parcel.readString();
            String string12 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i6 = parcel.readInt();
                arrayList2 = new ArrayList(i6);
                for (int i7 = 0; i7 != i6; i7++) {
                    arrayList2.add(AuditInfo.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                productInfoCreateFromParcel = null;
            } else {
                productInfoCreateFromParcel = ProductInfo.CREATOR.createFromParcel(parcel);
            }
            ProductInfo productInfo = productInfoCreateFromParcel;
            int i8 = parcel.readInt();
            int i9 = parcel.readInt();
            int i10 = parcel.readInt();
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            return new ShelfCardInfo(j, j2, string, string2, string3, string4, z, string5, arrayList, string6, i3, z2, z3, j3, string7, i4, string8, string9, i5, string10, string11, string12, arrayList2, productInfo, i8, i9, i10, z4, parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readInt());
        }
    };
    public static final C21247717yi L;

    @SerializedName("show_duration")
    public final int A;

    @SerializedName("is_leads_component")
    public final boolean B;

    @SerializedName("selling_point")
    public final String C;

    @SerializedName("pre_set_card_url")
    public final String D;

    @SerializedName("text_poster_url")
    public final String E;

    @SerializedName("text_poster_title")
    public final String F;

    @SerializedName("screen_shot_url")
    public final String G;

    @SerializedName("select_cover_type")
    public final int H;

    @SerializedName("customized_cover_type")
    public final int I;

    /* renamed from: J, reason: collision with root package name */
    public JSONObject f6017J;
    public final transient ReflectiveFlexDataNode K;

    @SerializedName("card_id")
    public final long a;

    @IgnoreProtoFieldCheck
    @SerializedName("local_card_id")
    public final long b;

    @SerializedName("schema")
    public final String c;

    @SerializedName("default_title")
    public final String d;

    @SerializedName("default_cover_url")
    public final String e;

    @SerializedName("customized_title")
    public final String f;

    @IgnoreProtoFieldCheck
    @SerializedName("is_title_changed")
    public final boolean g;

    @SerializedName("customized_cover_url")
    public final String h;

    @SerializedName("image")
    public final List<ImageModel> i;

    @SerializedName("source_page")
    public final String j;

    @SerializedName("review_status")
    public final int k;

    @SerializedName("from_review")
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("can_modify_cover")
    public final boolean f6018m;

    @SerializedName("status")
    public final long n;

    @SerializedName("log_extra")
    public final String o;

    @SerializedName("card_source")
    public final int p;

    @SerializedName("create_info")
    public final String q;

    @SerializedName("review_result_reason")
    public final String r;

    @SerializedName("review_title_status")
    public final int s;

    /* renamed from: t, reason: collision with root package name */
    @SerializedName("reviewing_title")
    public final String f6019t;

    @SerializedName("last_pass_title")
    public final String u;

    @SerializedName("last_pass_img")
    public final String v;

    @SerializedName("audit_info_list")
    public final List<AuditInfo> w;

    @SerializedName("product_info")
    public final ProductInfo x;

    @SerializedName("priority")
    public final int y;

    @SerializedName("top_reason")
    public final int z;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShelfCardInfo)) {
            return false;
        }
        ShelfCardInfo shelfCardInfo = (ShelfCardInfo) obj;
        return this.a == shelfCardInfo.a && this.b == shelfCardInfo.b && Intrinsics.areEqual(this.c, shelfCardInfo.c) && Intrinsics.areEqual(this.d, shelfCardInfo.d) && Intrinsics.areEqual(this.e, shelfCardInfo.e) && Intrinsics.areEqual(this.f, shelfCardInfo.f) && this.g == shelfCardInfo.g && Intrinsics.areEqual(this.h, shelfCardInfo.h) && Intrinsics.areEqual(this.i, shelfCardInfo.i) && Intrinsics.areEqual(this.j, shelfCardInfo.j) && this.k == shelfCardInfo.k && this.l == shelfCardInfo.l && this.f6018m == shelfCardInfo.f6018m && this.n == shelfCardInfo.n && Intrinsics.areEqual(this.o, shelfCardInfo.o) && this.p == shelfCardInfo.p && Intrinsics.areEqual(this.q, shelfCardInfo.q) && Intrinsics.areEqual(this.r, shelfCardInfo.r) && this.s == shelfCardInfo.s && Intrinsics.areEqual(this.f6019t, shelfCardInfo.f6019t) && Intrinsics.areEqual(this.u, shelfCardInfo.u) && Intrinsics.areEqual(this.v, shelfCardInfo.v) && Intrinsics.areEqual(this.w, shelfCardInfo.w) && Intrinsics.areEqual(this.x, shelfCardInfo.x) && this.y == shelfCardInfo.y && this.z == shelfCardInfo.z && this.A == shelfCardInfo.A && this.B == shelfCardInfo.B && Intrinsics.areEqual(this.C, shelfCardInfo.C) && Intrinsics.areEqual(this.D, shelfCardInfo.D) && Intrinsics.areEqual(this.E, shelfCardInfo.E) && Intrinsics.areEqual(this.F, shelfCardInfo.F) && Intrinsics.areEqual(this.G, shelfCardInfo.G) && this.H == shelfCardInfo.H && this.I == shelfCardInfo.I;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.K;
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.b;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.c;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.g ? 1231 : 1237)) * 31;
        String str5 = this.h;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<ImageModel> list = this.i;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str6 = this.j;
        int iHashCode7 = (((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.k) * 31) + (this.l ? 1231 : 1237)) * 31;
        int i3 = this.f6018m ? 1231 : 1237;
        long j3 = this.n;
        int i4 = (((iHashCode7 + i3) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        String str7 = this.o;
        int iHashCode8 = (((i4 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.p) * 31;
        String str8 = this.q;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.r;
        int iHashCode10 = (((iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31) + this.s) * 31;
        String str10 = this.f6019t;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.u;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.v;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        List<AuditInfo> list2 = this.w;
        int iHashCode14 = (iHashCode13 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ProductInfo productInfo = this.x;
        int iHashCode15 = (((((((((iHashCode14 + (productInfo == null ? 0 : productInfo.hashCode())) * 31) + this.y) * 31) + this.z) * 31) + this.A) * 31) + (this.B ? 1231 : 1237)) * 31;
        String str13 = this.C;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.D;
        int iHashCode17 = (iHashCode16 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.E;
        int iHashCode18 = (iHashCode17 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.F;
        int iHashCode19 = (iHashCode18 + (str16 == null ? 0 : str16.hashCode())) * 31;
        String str17 = this.G;
        return ((((iHashCode19 + (str17 != null ? str17.hashCode() : 0)) * 31) + this.H) * 31) + this.I;
    }

    public final String toString() {
        return "ShelfCardInfo(cardId=" + this.a + ", localCardId=" + this.b + ", schema=" + this.c + ", defaultTitle=" + this.d + ", defaultCoverUrl=" + this.e + ", customizedTitle=" + this.f + ", isTitleChanged=" + this.g + ", customizedCoverUrl=" + this.h + ", image=" + this.i + ", sourcePage=" + this.j + ", reviewStatus=" + this.k + ", fromReview=" + this.l + ", canModifyCover=" + this.f6018m + ", status=" + this.n + ", logExtra=" + this.o + ", cardSource=" + this.p + ", createInfo=" + this.q + ", reviewResultReason=" + this.r + ", reviewTitleStatus=" + this.s + ", reviewingTitle=" + this.f6019t + ", lastPassTitle=" + this.u + ", lastPassCoverUrl=" + this.v + ", auditInfoList=" + this.w + ", productInfo=" + this.x + ", priority=" + this.y + ", topReason=" + this.z + ", showDuration=" + this.A + ", isLeadsComponent=" + this.B + ", sellingPoint=" + this.C + ", presetCardUrl=" + this.D + ", textPosterUrl=" + this.E + ", textPosterTitle=" + this.F + ", screenshotUrl=" + this.G + ", selectedCoverType=" + this.H + ", customizedCoverType=" + this.I + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.a);
        dest.writeLong(this.b);
        dest.writeString(this.c);
        dest.writeString(this.d);
        dest.writeString(this.e);
        dest.writeString(this.f);
        dest.writeInt(this.g ? 1 : 0);
        dest.writeString(this.h);
        List<ImageModel> list = this.i;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ImageModel> it = list.iterator();
            while (it.hasNext()) {
                dest.writeParcelable(it.next(), i);
            }
        }
        dest.writeString(this.j);
        dest.writeInt(this.k);
        dest.writeInt(this.l ? 1 : 0);
        dest.writeInt(this.f6018m ? 1 : 0);
        dest.writeLong(this.n);
        dest.writeString(this.o);
        dest.writeInt(this.p);
        dest.writeString(this.q);
        dest.writeString(this.r);
        dest.writeInt(this.s);
        dest.writeString(this.f6019t);
        dest.writeString(this.u);
        dest.writeString(this.v);
        List<AuditInfo> list2 = this.w;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<AuditInfo> it2 = list2.iterator();
            while (it2.hasNext()) {
                it2.next().writeToParcel(dest, i);
            }
        }
        ProductInfo productInfo = this.x;
        if (productInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            productInfo.writeToParcel(dest, i);
        }
        dest.writeInt(this.y);
        dest.writeInt(this.z);
        dest.writeInt(this.A);
        dest.writeInt(this.B ? 1 : 0);
        dest.writeString(this.C);
        dest.writeString(this.D);
        dest.writeString(this.E);
        dest.writeString(this.F);
        dest.writeString(this.G);
        dest.writeInt(this.H);
        dest.writeInt(this.I);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Source {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Source[] $VALUES;
        public static final Source Other;
        public static final Source PC;
        public static final Source Phone;
        public static final Source Saas;
        public final int value;

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }

        static {
            Source source = new Source("Phone", 0, 0);
            Phone = source;
            Source source2 = new Source("PC", 1, 1);
            PC = source2;
            Source source3 = new Source("Saas", 2, 2);
            Saas = source3;
            Source source4 = new Source("Other", 3, 99);
            Other = source4;
            Source[] sourceArr = {source, source2, source3, source4};
            $VALUES = sourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public Source(String str, int i, int i2) {
            this.value = i2;
        }
    }

    @Override // X.InterfaceC1471260oHR
    public final String LIZIZ() {
        return this.C;
    }

    public final List<AuditInfo> LJIIJJI() {
        return this.w;
    }

    public final boolean LJIIL() {
        return this.f6018m;
    }

    public final int LJIILIIL() {
        return this.p;
    }

    public final String LJIILJJIL() {
        return this.q;
    }

    public final int LJIILL() {
        return this.I;
    }

    public final String LJIILLIIL() {
        return this.h;
    }

    public final String LJIIZILJ() {
        return this.f;
    }

    public final String LJIJ() {
        return this.e;
    }

    public final String LJIJI() {
        return this.d;
    }

    public final boolean LJIJJLI() {
        return this.l;
    }

    public final List<ImageModel> LJIL() {
        return this.i;
    }

    public final String LJJ() {
        return this.v;
    }

    public final String LJJI() {
        return this.u;
    }

    public final long LJJIFFI() {
        return this.b;
    }

    public final String LJJII() {
        return this.D;
    }

    public final String LJJIIJ() {
        return this.r;
    }

    public final String LJJIIJZLJL() {
        return this.f6019t;
    }

    public final String LJJIIZ() {
        return this.G;
    }

    public final int LJJIIZI() {
        return this.H;
    }

    public final int LJJIJ() {
        return this.A;
    }

    public final String LJJIJIIJI() {
        return this.j;
    }

    public final String LJJIJIIJIL() {
        return this.F;
    }

    public final String LJJIJIL() {
        return this.E;
    }

    public final int LJJIJL() {
        return this.z;
    }

    public final boolean LJJJ() {
        return this.B;
    }

    public final boolean LJJJJI() {
        return this.g;
    }

    @Override // X.InterfaceC1471260oHR
    public final long getCardId() {
        return this.a;
    }

    public final String getLogExtra() {
        return this.o;
    }

    public final int getPriority() {
        return this.y;
    }

    @Override // X.InterfaceC1471260oHR
    public final ProductInfo getProductInfo() {
        return this.x;
    }

    public final String getSchema() {
        return this.c;
    }

    @Override // X.InterfaceC1471260oHR
    public final long getStatus() {
        return this.n;
    }

    public final boolean LJJJJIZL() {
        boolean z;
        List<AuditInfo> list = this.w;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public final boolean LJJIJLIJ() {
        ProductInfo productInfo = this.x;
        String str = null;
        if (productInfo != null) {
            str = productInfo.a;
        }
        if (str == null || str.length() == 0 || productInfo == null) {
            return false;
        }
        return true;
    }

    public final boolean LJJJI() {
        if (LJJJJIZL()) {
            return LIZLLL(1, 1);
        }
        return LJ(1, 1);
    }

    public final boolean LJJIL() {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (this.f6017J == null) {
                String str = this.q;
                if (str == null) {
                    str = "";
                }
                this.f6017J = new JSONObject(str);
            }
            JSONObject jSONObject = this.f6017J;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA)) != null) {
                if (jSONObjectOptJSONObject.optInt("is_default_cover_from_cache", 0) == 1) {
                    return true;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.api.mo.she.she3", "isdefcovfca", "org/json/JSONException", ProfileManager.VERSION);
        }
        return false;
    }

    public final boolean LJJIZ() {
        JSONObject jSONObjectOptJSONObject;
        try {
            if (this.f6017J == null) {
                String str = this.q;
                if (str == null) {
                    str = "";
                }
                this.f6017J = new JSONObject(str);
            }
            JSONObject jSONObject = this.f6017J;
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA)) != null) {
                if (jSONObjectOptJSONObject.optInt("is_default_title_from_cache", 0) == 1) {
                    return true;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.api.mo.she.she3", "isdeftitfca", "org/json/JSONException", ProfileManager.VERSION);
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x003e A[PHI: r1
      0x003e: PHI (r1v7 java.lang.String) = (r1v2 java.lang.String), (r1v8 java.lang.String) binds: [B:29:0x003c, B:27:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0048 A[PHI: r1
      0x0048: PHI (r1v3 java.lang.String) = (r1v6 java.lang.String), (r1v7 java.lang.String) binds: [B:33:0x0046, B:31:0x0042] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJI() {
        /*
            r4 = this;
            X.0OnM r0 = X.C634170OnM.LIZ
            boolean r0 = r0.LIZJ()
            java.lang.String r3 = ""
            r2 = 1
            if (r0 == 0) goto L23
            com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo r0 = r4.x
            if (r0 == 0) goto L23
            java.lang.String r0 = r0.c
            if (r0 == 0) goto L23
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L23
            com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo r0 = r4.x
            if (r0 == 0) goto L22
            java.lang.String r0 = r0.c
            if (r0 == 0) goto L22
            return r0
        L22:
            return r3
        L23:
            int r1 = r4.H
            if (r1 == r2) goto L59
            r0 = 2
            if (r1 == r0) goto L56
            r0 = 3
            if (r1 == r0) goto L53
            r0 = 4
            if (r1 != r0) goto L3a
            java.lang.String r1 = r4.h
        L32:
            if (r1 == 0) goto L3a
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 == 0) goto L3e
        L3a:
            java.lang.String r1 = r4.h
            if (r1 == 0) goto L44
        L3e:
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 == 0) goto L48
        L44:
            java.lang.String r1 = r4.v
            if (r1 == 0) goto L4e
        L48:
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 == 0) goto L5c
        L4e:
            java.lang.String r1 = r4.e
            if (r1 != 0) goto L5c
            return r3
        L53:
            java.lang.String r1 = r4.G
            goto L32
        L56:
            java.lang.String r1 = r4.E
            goto L32
        L59:
            java.lang.String r1 = r4.D
            goto L32
        L5c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo.LJI():java.lang.String");
    }

    public final String LJJIII() {
        if (LJJJJIZL()) {
            StringBuilder sb = new StringBuilder();
            List<AuditInfo> list = this.w;
            if (list != null) {
                for (AuditInfo auditInfo : list) {
                    if (auditInfo.getAuditStatus() == 2) {
                        String rejectReason = auditInfo.getRejectReason();
                        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(rejectReason) && rejectReason != null) {
                            if (sb.length() > 0) {
                                sb.append("，");
                            }
                            sb.append(rejectReason);
                        }
                    }
                }
            }
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a904);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            String str = String.format(strLJJIII, Arrays.copyOf(new Object[]{sb.toString()}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
        String str2 = this.r;
        if (str2 == null) {
            return "";
        }
        return str2;
    }

    public ShelfCardInfo() {
        this(0L, C1469970oFM.LIZ.getAndIncrement(), null, null, null, null, false, null, null, null, 0, false, true, 0L, null, Source.Phone.getValue(), null, null, 0, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, 0, 0);
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("card_id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("schema", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("default_title", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("default_cover_url", 4, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("customized_title", 5, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("customized_cover_url", 6, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("image", 7, new C1607280rop(new C21247617yh("webcast.data.Image")), AFLambdaS350S0000000_52.get$arr$(92));
        C21247917yk c21247917yk8 = new C21247917yk("source_page", 8, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk9 = new C21247917yk("review_status", 9, c260330A2a, null);
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk10 = new C21247917yk("from_review", 10, c260360A2d, null);
        C21247917yk c21247917yk11 = new C21247917yk("can_modify_cover", 11, c260360A2d, null);
        C21247917yk c21247917yk12 = new C21247917yk("status", 12, c0a2z, null);
        C21247917yk c21247917yk13 = new C21247917yk("log_extra", 96, c260390A2g, null);
        C21247917yk c21247917yk14 = new C21247917yk("card_source", 13, c260330A2a, null);
        C21247917yk c21247917yk15 = new C21247917yk("create_info", 14, c260390A2g, null);
        C21247917yk c21247917yk16 = new C21247917yk("review_result_reason", 15, c260390A2g, null);
        C21247917yk c21247917yk17 = new C21247917yk("review_title_status", 16, c260330A2a, null);
        C21247917yk c21247917yk18 = new C21247917yk("reviewing_title", 17, c260390A2g, null);
        C21247917yk c21247917yk19 = new C21247917yk("last_pass_title", 18, c260390A2g, null);
        C21247917yk c21247917yk20 = new C21247917yk("last_pass_img", 19, c260390A2g, null);
        C21247917yk c21247917yk21 = new C21247917yk("audit_info_list", 95, new C1607280rop(new C21247617yh("webcast.data.AuditInfo")), AFLambdaS328S0000000_30.get$arr$(312));
        C21247917yk c21247917yk22 = new C21247917yk("product_info", 20, new C21247617yh("webcast.data.ProductInfo"), AFLambdaS328S0000000_30.get$arr$(313));
        C21247917yk c21247917yk23 = new C21247917yk("priority", 21, c260330A2a, null);
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk8, new C21247917yk("top_reason", 22, c260330A2a, null), new C21247917yk("text_poster_url", 27, c260390A2g, null), new C21247917yk("screen_shot_url", 29, c260390A2g, null), new C21247917yk("select_cover_type", 32, c260330A2a, null), c21247917yk22, c21247917yk5, c21247917yk13, c21247917yk10, c21247917yk19, c21247917yk6, c21247917yk11, new C21247917yk("text_poster_title", 28, c260390A2g, null), new C21247917yk("customized_cover_type", 31, c260330A2a, null), c21247917yk18, c21247917yk3, c21247917yk16, c21247917yk9, c21247917yk17, c21247917yk14, c21247917yk15, c21247917yk7, c21247917yk20, new C21247917yk("show_duration", 23, c260330A2a, null), c21247917yk23, new C21247917yk("is_leads_component", 24, c260360A2d, null), c21247917yk, c21247917yk4, c21247917yk21, new C21247917yk("selling_point", 26, c260390A2g, null), new C21247917yk("pre_set_card_url", 30, c260390A2g, null), c21247917yk12};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShelfCardInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShelfCardInfo");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 33);
        L = new C21247717yi(ShelfCardInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    public final String LJIIIIZZ(boolean z) {
        String second = LJIIJ(z).getSecond();
        if (second == null) {
            return "";
        }
        return second;
    }

    public final String LJIIIZ(String str) {
        return LIZ(str).getSecond();
    }

    public final boolean LJJJIL(int i) {
        if (LJJJJIZL()) {
            return LIZLLL(i, 2);
        }
        return LJ(i, 2);
    }

    public final boolean LJJJJ(int i) {
        if (LJJJJIZL()) {
            return LIZLLL(i, 3);
        }
        return LJ(i, 5);
    }

    @Override // X.InterfaceC1471260oHR
    public final Pair<Integer, String> LIZ(String str) {
        ProductInfo productInfo;
        String str2;
        String str3;
        C1473310oKk c1473310oKk = C1473310oKk.LIZIZ;
        if (C1473310oKk.LIZIZ.LJFF() && (productInfo = this.x) != null && (str2 = productInfo.b) != null && !StringsKt__StringsKt.isBlank(str2)) {
            ProductInfo productInfo2 = this.x;
            if (productInfo2 == null || (str3 = productInfo2.b) == null) {
                str3 = "";
            }
            return TuplesKt.to(4, str3);
        }
        return LJIJJ(str);
    }

    public final boolean LIZJ(boolean z) {
        String str = this.C;
        if (str == null || str.length() == 0) {
            return false;
        }
        if (z) {
            return C1470590oGM.LIZ.getValue().LJIJ();
        }
        return C1470590oGM.LIZ.getValue().LJ();
    }

    public final String LJII(String str) {
        ProductInfo productInfo;
        String str2;
        String str3;
        if (C634170OnM.LIZ.LJFF() && (productInfo = this.x) != null && (str2 = productInfo.b) != null && !StringsKt__StringsKt.isBlank(str2)) {
            ProductInfo productInfo2 = this.x;
            if (productInfo2 == null || (str3 = productInfo2.b) == null) {
                return "";
            }
            return str3;
        }
        String str4 = this.f6019t;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4) && this.s == 5) {
            return this.f6019t;
        }
        return LJIJJ(str).getSecond();
    }

    public final Pair<Integer, String> LJIJJ(String str) {
        if (this.f != null && (!StringsKt__StringsKt.isBlank(r0))) {
            return TuplesKt.to(2, this.f);
        }
        String str2 = this.d;
        if (str2 == null) {
            if (str == null) {
                str = "小程序";
            }
        } else {
            str = str2;
        }
        return TuplesKt.to(1, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShelfCardInfo(ProtoReader reader) {
        this(0L, C1469970oFM.LIZ.getAndIncrement(), null, null, null, null, false, null, null, null, 0, false, true, 0L, null, Source.Phone.getValue(), null, null, 0, null, null, null, null, null, 0, 0, 0, false, null, null, null, null, null, 0, 0);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.K = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, L);
    }

    public final Pair<Integer, String> LJIIJ(boolean z) {
        Pair<Integer, String> pair;
        List<ImageModel> list;
        ImageModel imageModel;
        List<String> urls;
        String str;
        ProductInfo productInfo;
        String str2;
        String str3;
        Object objFirstOrNull = null;
        if (C1473310oKk.LIZIZ.LIZJ() && (productInfo = this.x) != null && (str2 = productInfo.c) != null && !StringsKt__StringsKt.isBlank(str2)) {
            ProductInfo productInfo2 = this.x;
            if (productInfo2 == null || (str3 = productInfo2.c) == null) {
                str3 = "";
            }
            return TuplesKt.to(-1, str3);
        }
        int i = this.H;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (LJJJI()) {
                            str = this.h;
                        } else {
                            str = this.v;
                        }
                        pair = TuplesKt.to(4, str);
                    }
                    list = this.i;
                    if (list != null && (imageModel = (ImageModel) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null && (urls = imageModel.getUrls()) != null) {
                        objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls);
                    }
                    return TuplesKt.to(0, objFirstOrNull);
                }
                pair = TuplesKt.to(3, this.G);
            } else if (!z ? C1558205wf.LIZ.getValue().LIZIZ() != 1 : !C1470590oGM.LIZ.getValue().LJII()) {
                if (IsNotNullOrEmptyKt.isNotNullOrEmpty(this.D)) {
                    pair = TuplesKt.to(1, this.D);
                } else {
                    pair = TuplesKt.to(3, this.G);
                }
            } else {
                pair = TuplesKt.to(2, this.E);
            }
        } else {
            pair = TuplesKt.to(1, this.D);
        }
        if (pair != null && IsNotNullOrEmptyKt.isNotNullOrEmpty(pair.getSecond())) {
            return pair;
        }
        list = this.i;
        if (list != null) {
            objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urls);
        }
        return TuplesKt.to(0, objFirstOrNull);
    }

    public final boolean LJ(int i, int i2) {
        if (i == -1) {
            if (this.k != i2 && this.s != i2) {
                return false;
            }
        } else if (i != 1) {
            if (i != 2 || this.s != i2) {
                return false;
            }
        } else if (this.k != i2) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL(int i, int i2) {
        Object obj = null;
        if (i == -1) {
            List<AuditInfo> list = this.w;
            if (list != null) {
                for (Object obj2 : list) {
                    if (((AuditInfo) obj2).getAuditStatus() == i2) {
                        if (obj2 != null) {
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        List<AuditInfo> list2 = this.w;
        if (list2 != null) {
            Iterator<T> it = list2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((AuditInfo) next).LIZIZ() == i) {
                    obj = next;
                    break;
                }
            }
            AuditInfo auditInfo = (AuditInfo) obj;
            if (auditInfo != null && auditInfo.getAuditStatus() == i2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ShelfCardInfo LJFF(ShelfCardInfo shelfCardInfo, String str, String str2, String str3, String str4, boolean z, String str5, long j, int i, String str6, List list, ProductInfo productInfo, int i2, String str7, String str8, String str9, String str10, String str11, int i3, int i4, int i5, int i6) {
        long j2;
        List<ImageModel> list2;
        String str12;
        int i7;
        boolean z2;
        boolean z3;
        String str13;
        String str14;
        int i8;
        String str15;
        String str16;
        int i9;
        int i10;
        boolean z4;
        int i11 = i3;
        String str17 = str11;
        String str18 = str8;
        int i12 = i2;
        List list3 = list;
        int i13 = i;
        String str19 = str10;
        String str20 = str5;
        String str21 = str9;
        long j3 = j;
        boolean z5 = z;
        String str22 = str3;
        ProductInfo productInfo2 = productInfo;
        String str23 = str4;
        int i14 = i4;
        String str24 = str6;
        String str25 = str7;
        String str26 = str2;
        String str27 = str;
        long j4 = 0;
        if ((i5 & 1) != 0) {
            j2 = shelfCardInfo.a;
        } else {
            j2 = 0;
        }
        if ((i5 & 2) != 0) {
            j4 = shelfCardInfo.b;
        }
        if ((i5 & 4) != 0) {
            str27 = shelfCardInfo.c;
        }
        if ((i5 & 8) != 0) {
            str26 = shelfCardInfo.d;
        }
        if ((i5 & 16) != 0) {
            str22 = shelfCardInfo.e;
        }
        if ((i5 & 32) != 0) {
            str23 = shelfCardInfo.f;
        }
        if ((i5 & 64) != 0) {
            z5 = shelfCardInfo.g;
        }
        if ((i5 & 128) != 0) {
            str20 = shelfCardInfo.h;
        }
        String str28 = null;
        if ((i5 & 256) != 0) {
            list2 = shelfCardInfo.i;
        } else {
            list2 = null;
        }
        if ((i5 & 512) != 0) {
            str12 = shelfCardInfo.j;
        } else {
            str12 = null;
        }
        if ((i5 & 1024) != 0) {
            i7 = shelfCardInfo.k;
        } else {
            i7 = 0;
        }
        if ((i5 & 2048) != 0) {
            z2 = shelfCardInfo.l;
        } else {
            z2 = false;
        }
        if ((i5 & 4096) != 0) {
            z3 = shelfCardInfo.f6018m;
        } else {
            z3 = false;
        }
        if ((i5 & 8192) != 0) {
            j3 = shelfCardInfo.n;
        }
        if ((i5 & 16384) != 0) {
            str13 = shelfCardInfo.o;
        } else {
            str13 = null;
        }
        if ((32768 & i5) != 0) {
            i13 = shelfCardInfo.p;
        }
        if ((65536 & i5) != 0) {
            str24 = shelfCardInfo.q;
        }
        if ((131072 & i5) != 0) {
            str14 = shelfCardInfo.r;
        } else {
            str14 = null;
        }
        if ((262144 & i5) != 0) {
            i8 = shelfCardInfo.s;
        } else {
            i8 = 0;
        }
        if ((524288 & i5) != 0) {
            str15 = shelfCardInfo.f6019t;
        } else {
            str15 = null;
        }
        if ((1048576 & i5) != 0) {
            str16 = shelfCardInfo.u;
        } else {
            str16 = null;
        }
        if ((2097152 & i5) != 0) {
            str28 = shelfCardInfo.v;
        }
        if ((4194304 & i5) != 0) {
            list3 = shelfCardInfo.w;
        }
        if ((8388608 & i5) != 0) {
            productInfo2 = shelfCardInfo.x;
        }
        if ((16777216 & i5) != 0) {
            i9 = shelfCardInfo.y;
        } else {
            i9 = 0;
        }
        if ((33554432 & i5) != 0) {
            i12 = shelfCardInfo.z;
        }
        if ((67108864 & i5) != 0) {
            i10 = shelfCardInfo.A;
        } else {
            i10 = 0;
        }
        if ((134217728 & i5) != 0) {
            z4 = shelfCardInfo.B;
        } else {
            z4 = false;
        }
        if ((268435456 & i5) != 0) {
            str25 = shelfCardInfo.C;
        }
        if ((536870912 & i5) != 0) {
            str18 = shelfCardInfo.D;
        }
        if ((1073741824 & i5) != 0) {
            str21 = shelfCardInfo.E;
        }
        if ((i5 & Integer.MIN_VALUE) != 0) {
            str19 = shelfCardInfo.F;
        }
        if ((i6 & 1) != 0) {
            str17 = shelfCardInfo.G;
        }
        if ((i6 & 2) != 0) {
            i11 = shelfCardInfo.H;
        }
        if ((i6 & 4) != 0) {
            i14 = shelfCardInfo.I;
        }
        shelfCardInfo.getClass();
        return new ShelfCardInfo(j2, j4, str27, str26, str22, str23, z5, str20, list2, str12, i7, z2, z3, j3, str13, i13, str24, str14, i8, str15, str16, str28, list3, productInfo2, i9, i12, i10, z4, str25, str18, str21, str19, str17, i11, i14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ShelfCardInfo(long j, long j2, String str, String str2, String str3, String str4, boolean z, String str5, List<? extends ImageModel> list, String str6, int i, boolean z2, boolean z3, long j3, String str7, int i2, String str8, String str9, int i3, String str10, String str11, String str12, List<AuditInfo> list2, ProductInfo productInfo, int i4, int i5, int i6, boolean z4, String str13, String str14, String str15, String str16, String str17, int i7, int i8) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = z;
        this.h = str5;
        this.i = list;
        this.j = str6;
        this.k = i;
        this.l = z2;
        this.f6018m = z3;
        this.n = j3;
        this.o = str7;
        this.p = i2;
        this.q = str8;
        this.r = str9;
        this.s = i3;
        this.f6019t = str10;
        this.u = str11;
        this.v = str12;
        this.w = list2;
        this.x = productInfo;
        this.y = i4;
        this.z = i5;
        this.A = i6;
        this.B = z4;
        this.C = str13;
        this.D = str14;
        this.E = str15;
        this.F = str16;
        this.G = str17;
        this.H = i7;
        this.I = i8;
        this.K = new ReflectiveFlexDataNode(this);
    }
}
