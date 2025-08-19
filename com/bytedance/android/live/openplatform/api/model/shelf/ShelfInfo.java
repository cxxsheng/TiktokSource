package com.bytedance.android.live.openplatform.api.model.shelf;

import X.C0A2Z;
import X.C0C2V;
import X.C1469740oEz;
import X.C1607280rop;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

@ProtoMessage("webcast.data.ShelfInfo")
/* loaded from: classes25.dex */
public final class ShelfInfo implements Parcelable, C0C2V, InterfaceC2508409lX {
    public static final Parcelable.Creator<ShelfInfo> CREATOR = new Parcelable.Creator<ShelfInfo>() { // from class: X.0oGc
        @Override // android.os.Parcelable.Creator
        public final ShelfInfo[] newArray(int i) {
            return new ShelfInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ShelfInfo createFromParcel(Parcel parcel) {
            ShelfMicroAppInfo shelfMicroAppInfoCreateFromParcel;
            ArrayList arrayList;
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            LinkedHashMap linkedHashMap = null;
            if (parcel.readInt() == 0) {
                shelfMicroAppInfoCreateFromParcel = null;
            } else {
                shelfMicroAppInfoCreateFromParcel = ShelfMicroAppInfo.CREATOR.createFromParcel(parcel);
            }
            ShelfMicroAppInfo shelfMicroAppInfo = shelfMicroAppInfoCreateFromParcel;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i = parcel.readInt();
                arrayList = new ArrayList(i);
                for (int i2 = 0; i2 != i; i2++) {
                    arrayList.add(ShelfCardInfo.CREATOR.createFromParcel(parcel));
                }
            }
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            long j3 = parcel.readLong();
            int i3 = parcel.readInt();
            int i4 = parcel.readInt();
            if (parcel.readInt() != 0) {
                int i5 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i5);
                for (int i6 = 0; i6 != i5; i6++) {
                    linkedHashMap.put(parcel.readString(), parcel.readString());
                }
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i7 = parcel.readInt();
            int i8 = parcel.readInt();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new ShelfInfo(shelfMicroAppInfo, arrayList, j, j2, j3, i3, i4, linkedHashMap, string, string2, string3, i7, i8, string4, string5, string6, z, parcel.readString(), parcel.readString(), parcel.readString());
        }
    };
    public static final C21247717yi w;

    @SerializedName("app_info")
    public final ShelfMicroAppInfo a;

    @SerializedName("card_info_list")
    public final List<ShelfCardInfo> b;

    @SerializedName("start_id")
    public final long c;

    @SerializedName("source")
    public final long d;

    @SerializedName("status")
    public final long e;

    @SerializedName("punish_status")
    public final int f;

    @SerializedName("mount_type")
    public final int g;

    @SerializedName("start_page_query")
    public final Map<String, String> h;

    @SerializedName("im_extra")
    public final String i;

    @SerializedName("log_extra")
    public final String j;

    @SerializedName("client_extra")
    public final String k;

    @SerializedName("coexist_room")
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("coexist_ka_anchor")
    public final int f6020m;

    @SerializedName("coexist_log_extra")
    public final String n;

    @SerializedName("shelf_info_token")
    public final String o;

    @SerializedName("schema")
    public final String p;

    @IgnoreProtoFieldCheck
    @SerializedName("is_auto_mount")
    public final boolean q;

    @IgnoreProtoFieldCheck
    @SerializedName("open_extra")
    public final String r;

    @IgnoreProtoFieldCheck
    @SerializedName("entry_page_path")
    public final String s;

    /* renamed from: t, reason: collision with root package name */
    @IgnoreProtoFieldCheck
    @SerializedName("mp_live_channel")
    public final String f6021t;
    public JSONObject u;
    public final transient ReflectiveFlexDataNode v;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShelfInfo)) {
            return false;
        }
        ShelfInfo shelfInfo = (ShelfInfo) obj;
        return Intrinsics.areEqual(this.a, shelfInfo.a) && Intrinsics.areEqual(this.b, shelfInfo.b) && this.c == shelfInfo.c && this.d == shelfInfo.d && this.e == shelfInfo.e && this.f == shelfInfo.f && this.g == shelfInfo.g && Intrinsics.areEqual(this.h, shelfInfo.h) && Intrinsics.areEqual(this.i, shelfInfo.i) && Intrinsics.areEqual(this.j, shelfInfo.j) && Intrinsics.areEqual(this.k, shelfInfo.k) && this.l == shelfInfo.l && this.f6020m == shelfInfo.f6020m && Intrinsics.areEqual(this.n, shelfInfo.n) && Intrinsics.areEqual(this.o, shelfInfo.o) && Intrinsics.areEqual(this.p, shelfInfo.p) && this.q == shelfInfo.q && Intrinsics.areEqual(this.r, shelfInfo.r) && Intrinsics.areEqual(this.s, shelfInfo.s) && Intrinsics.areEqual(this.f6021t, shelfInfo.f6021t);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.v;
    }

    public final int hashCode() {
        ShelfMicroAppInfo shelfMicroAppInfo = this.a;
        int iHashCode = (shelfMicroAppInfo == null ? 0 : shelfMicroAppInfo.hashCode()) * 31;
        List<ShelfCardInfo> list = this.b;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        long j = this.c;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.d;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.e;
        int i3 = (((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.f) * 31) + this.g) * 31;
        Map<String, String> map = this.h;
        int iHashCode3 = (i3 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.i;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        int iHashCode6 = (((((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.l) * 31) + this.f6020m) * 31;
        String str4 = this.n;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.o;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.p;
        int iHashCode9 = (((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31) + (this.q ? 1231 : 1237)) * 31;
        String str7 = this.r;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.s;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.f6021t;
        return iHashCode11 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        return "ShelfInfo(appInfo=" + this.a + ", cardInfoList=" + this.b + ", startId=" + this.c + ", source=" + this.d + ", status=" + this.e + ", punishStatus=" + this.f + ", mountType=" + this.g + ", startPageQuery=" + this.h + ", imExtra=" + this.i + ", logExtra=" + this.j + ", clientExtra=" + this.k + ", coexistRoom=" + this.l + ", coexistKAAnchor=" + this.f6020m + ", coexistLogExtra=" + this.n + ", shelfInfoToken=" + this.o + ", schema=" + this.p + ", isAutoMount=" + this.q + ", openExtra=" + this.r + ", entryPagePath=" + this.s + ", mpLiveChannel=" + this.f6021t + ')';
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        ShelfMicroAppInfo shelfMicroAppInfo = this.a;
        if (shelfMicroAppInfo == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            shelfMicroAppInfo.writeToParcel(dest, i);
        }
        List<ShelfCardInfo> list = this.b;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<ShelfCardInfo> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, i);
            }
        }
        dest.writeLong(this.c);
        dest.writeLong(this.d);
        dest.writeLong(this.e);
        dest.writeInt(this.f);
        dest.writeInt(this.g);
        Map<String, String> map = this.h;
        if (map == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dest.writeString(entry.getKey());
                dest.writeString(entry.getValue());
            }
        }
        dest.writeString(this.i);
        dest.writeString(this.j);
        dest.writeString(this.k);
        dest.writeInt(this.l);
        dest.writeInt(this.f6020m);
        dest.writeString(this.n);
        dest.writeString(this.o);
        dest.writeString(this.p);
        dest.writeInt(this.q ? 1 : 0);
        dest.writeString(this.r);
        dest.writeString(this.s);
        dest.writeString(this.f6021t);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MountType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MountType[] $VALUES;
        public static final MountType AdStarMount;
        public static final MountType NormalMount;
        public static final MountType TalentMount;
        public static final MountType UnsetMount;
        public final int value;

        public static EnumEntries<MountType> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static MountType[] values() {
            return (MountType[]) $VALUES.clone();
        }

        static {
            MountType mountType = new MountType("UnsetMount", 0, 0);
            UnsetMount = mountType;
            MountType mountType2 = new MountType("NormalMount", 1, 1);
            NormalMount = mountType2;
            MountType mountType3 = new MountType("AdStarMount", 2, 2);
            AdStarMount = mountType3;
            MountType mountType4 = new MountType("TalentMount", 3, 3);
            TalentMount = mountType4;
            MountType[] mountTypeArr = {mountType, mountType2, mountType3, mountType4};
            $VALUES = mountTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mountTypeArr);
        }

        public static MountType valueOf(String str) {
            return (MountType) Enum.valueOf(MountType.class, str);
        }

        public MountType(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final boolean LIZLLL() {
        if (this.g == MountType.AdStarMount.getValue()) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (this.g == MountType.TalentMount.getValue()) {
            return true;
        }
        return false;
    }

    public ShelfInfo() {
        this(null, null, 0L, 0L, 0L, 0, MountType.UnsetMount.getValue(), null, null, null, null, 0, 0, null, null, null, false, null, null, null);
    }

    public final String LIZIZ() {
        try {
            if (this.u == null) {
                String str = this.n;
                if (str == null) {
                    str = "{}";
                }
                this.u = new JSONObject(str);
            }
            JSONObject jSONObject = this.u;
            if (jSONObject != null) {
                String strOptString = jSONObject.optString("coexist_module");
                if (strOptString != null) {
                    return strOptString;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.o.api.mo.she.she6", "gcoelexpar", "org/json/JSONException", ProfileManager.VERSION);
        }
        return "";
    }

    public final String LIZJ() {
        String schema;
        JSONObject jSONObjectLIZIZ;
        String strOptString;
        ShelfCardInfo shelfCardInfo;
        JSONObject jSONObject = SchemaInfo.LJIILL;
        List<ShelfCardInfo> list = this.b;
        if (list != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            schema = shelfCardInfo.getSchema();
        } else {
            schema = null;
        }
        SchemaInfo schemaInfoLIZ = C1469740oEz.LIZ(schema);
        if (schemaInfoLIZ == null || (jSONObjectLIZIZ = schemaInfoLIZ.LIZIZ()) == null || (strOptString = jSONObjectLIZIZ.optString("enter_position")) == null) {
            return "";
        }
        return strOptString;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("app_info", 1, new C21247617yh("webcast.data.ShelfMicroAppInfo"), AFLambdaS328S0000000_30.get$arr$(314));
        C21247917yk c21247917yk2 = new C21247917yk("card_info_list", 2, new C1607280rop(new C21247617yh("webcast.data.ShelfCardInfo")), AFLambdaS328S0000000_30.get$arr$(315));
        C21247917yk c21247917yk3 = new C21247917yk("start_id", 3, C0A2Z.LIZJ, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("source", 4, c260330A2a, null);
        C21247917yk c21247917yk5 = new C21247917yk("status", 5, c260330A2a, null);
        C21247917yk c21247917yk6 = new C21247917yk("punish_status", 6, c260330A2a, null);
        C21247917yk c21247917yk7 = new C21247917yk("mount_type", 7, c260330A2a, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk8 = new C21247917yk("start_page_query", 96, new C1607300ror(c260390A2g, c260390A2g), null);
        C21247917yk c21247917yk9 = new C21247917yk("im_extra", 97, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("shelf_info_token", 99, c260390A2g, null), new C21247917yk("schema", 100, c260390A2g, null), c21247917yk6, c21247917yk2, c21247917yk3, new C21247917yk("coexist_ka_anchor", 11, c260330A2a, null), new C21247917yk("coexist_log_extra", 95, c260390A2g, null), c21247917yk4, c21247917yk7, c21247917yk8, new C21247917yk("log_extra", 98, c260390A2g, null), c21247917yk9, new C21247917yk("client_extra", 9, c260390A2g, null), c21247917yk, new C21247917yk("coexist_room", 10, c260330A2a, null), c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ShelfInfo.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.ShelfInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        w = new C21247717yi(ShelfInfo.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ShelfInfo(ProtoReader reader) {
        this(null, null, 0L, 0L, 0L, 0, MountType.UnsetMount.getValue(), null, null, null, null, 0, 0, null, null, null, false, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.v = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, w);
    }

    public static ShelfInfo LIZ(ShelfInfo shelfInfo, ShelfMicroAppInfo shelfMicroAppInfo, List list, boolean z, String str, String str2, String str3, int i) {
        long j;
        long j2;
        long j3;
        int i2;
        int i3;
        Map<String, String> map;
        String str4;
        String str5;
        String str6;
        int i4;
        String str7;
        String str8;
        String str9 = str3;
        String str10 = str2;
        boolean z2 = z;
        List list2 = list;
        String str11 = str;
        ShelfMicroAppInfo shelfMicroAppInfo2 = shelfMicroAppInfo;
        if ((i & 1) != 0) {
            shelfMicroAppInfo2 = shelfInfo.a;
        }
        if ((i & 2) != 0) {
            list2 = shelfInfo.b;
        }
        if ((i & 4) != 0) {
            j = shelfInfo.c;
        } else {
            j = 0;
        }
        if ((i & 8) != 0) {
            j2 = shelfInfo.d;
        } else {
            j2 = 0;
        }
        if ((i & 16) != 0) {
            j3 = shelfInfo.e;
        } else {
            j3 = 0;
        }
        int i5 = 0;
        if ((i & 32) != 0) {
            i2 = shelfInfo.f;
        } else {
            i2 = 0;
        }
        if ((i & 64) != 0) {
            i3 = shelfInfo.g;
        } else {
            i3 = 0;
        }
        String str12 = null;
        if ((i & 128) != 0) {
            map = shelfInfo.h;
        } else {
            map = null;
        }
        if ((i & 256) != 0) {
            str4 = shelfInfo.i;
        } else {
            str4 = null;
        }
        if ((i & 512) != 0) {
            str5 = shelfInfo.j;
        } else {
            str5 = null;
        }
        if ((i & 1024) != 0) {
            str6 = shelfInfo.k;
        } else {
            str6 = null;
        }
        if ((i & 2048) != 0) {
            i4 = shelfInfo.l;
        } else {
            i4 = 0;
        }
        if ((i & 4096) != 0) {
            i5 = shelfInfo.f6020m;
        }
        if ((i & 8192) != 0) {
            str7 = shelfInfo.n;
        } else {
            str7 = null;
        }
        if ((i & 16384) != 0) {
            str8 = shelfInfo.o;
        } else {
            str8 = null;
        }
        if ((32768 & i) != 0) {
            str12 = shelfInfo.p;
        }
        if ((65536 & i) != 0) {
            z2 = shelfInfo.q;
        }
        if ((131072 & i) != 0) {
            str11 = shelfInfo.r;
        }
        if ((262144 & i) != 0) {
            str10 = shelfInfo.s;
        }
        if ((i & 524288) != 0) {
            str9 = shelfInfo.f6021t;
        }
        shelfInfo.getClass();
        return new ShelfInfo(shelfMicroAppInfo2, list2, j, j2, j3, i2, i3, map, str4, str5, str6, i4, i5, str7, str8, str12, z2, str11, str10, str9);
    }

    public ShelfInfo(ShelfMicroAppInfo shelfMicroAppInfo, List<ShelfCardInfo> list, long j, long j2, long j3, int i, int i2, Map<String, String> map, String str, String str2, String str3, int i3, int i4, String str4, String str5, String str6, boolean z, String str7, String str8, String str9) {
        this.a = shelfMicroAppInfo;
        this.b = list;
        this.c = j;
        this.d = j2;
        this.e = j3;
        this.f = i;
        this.g = i2;
        this.h = map;
        this.i = str;
        this.j = str2;
        this.k = str3;
        this.l = i3;
        this.f6020m = i4;
        this.n = str4;
        this.o = str5;
        this.p = str6;
        this.q = z;
        this.r = str7;
        this.s = str8;
        this.f6021t = str9;
        this.v = new ReflectiveFlexDataNode(this);
    }
}
