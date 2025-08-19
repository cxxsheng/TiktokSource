package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("open.private.im_api.ShowPrivateMsgEntranceResponse.Data")
/* renamed from: X.0AZa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268910AZa implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f1347m;

    @SerializedName("status_code")
    public final int a;

    @SerializedName("status_msg")
    public final String b;

    @SerializedName("text")
    public final String c;

    @SerializedName("nick_name")
    public final String d;

    @SerializedName("desc")
    public final String e;

    @SerializedName("avatar")
    public final String f;

    @SerializedName("identity")
    public final String g;

    @SerializedName("schema")
    public final String h;

    @SerializedName("enter_text")
    public final String i;

    @SerializedName("bdp_log_extra")
    public final Map<String, String> j;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> k;
    public final transient ReflectiveFlexDataNode l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C268910AZa)) {
            return false;
        }
        C268910AZa c268910AZa = (C268910AZa) obj;
        return this.a == c268910AZa.a && Intrinsics.areEqual(this.b, c268910AZa.b) && Intrinsics.areEqual(this.c, c268910AZa.c) && Intrinsics.areEqual(this.d, c268910AZa.d) && Intrinsics.areEqual(this.e, c268910AZa.e) && Intrinsics.areEqual(this.f, c268910AZa.f) && Intrinsics.areEqual(this.g, c268910AZa.g) && Intrinsics.areEqual(this.h, c268910AZa.h) && Intrinsics.areEqual(this.i, c268910AZa.i) && Intrinsics.areEqual(this.j, c268910AZa.j) && Intrinsics.areEqual(this.k, c268910AZa.k);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.l;
    }

    public final int hashCode() {
        int i = this.a * 31;
        String str = this.b;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.h;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.i;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, String> map = this.j;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.k;
        return iHashCode9 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        return "ShowPrivateMsgEntranceResponse(statusCode=" + this.a + ", statusMsg=" + this.b + ", text=" + this.c + ", nickName=" + this.d + ", desc=" + this.e + ", avatar=" + this.f + ", identity=" + this.g + ", schema=" + this.h + ", enterText=" + this.i + ", bdpLogExtra=" + this.j + ", extra=" + this.k + ')';
    }

    public final Map<String, String> LIZ() {
        return this.j;
    }

    public final String LIZIZ() {
        return this.i;
    }

    public final String LIZJ() {
        return this.g;
    }

    public final String getAvatar() {
        return this.f;
    }

    public final String getDesc() {
        return this.e;
    }

    public final Map<String, String> getExtra() {
        return this.k;
    }

    public final String getNickName() {
        return this.d;
    }

    public final String getSchema() {
        return this.h;
    }

    public final String getText() {
        return this.c;
    }

    public C268910AZa() {
        this(0, null, null, null, null, null, null, null, null, null, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("status_code", 1, C0A2Z.LIZJ, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("status_msg", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("text", 3, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("nick_name", 5, c260390A2g, null);
        C21247917yk c21247917yk5 = new C21247917yk("desc", 6, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("avatar", 4, c260390A2g, null);
        C21247917yk c21247917yk7 = new C21247917yk("identity", 7, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("schema", 8, c260390A2g, null), c21247917yk, c21247917yk7, c21247917yk4, new C21247917yk("bdp_log_extra", 9, new C1607300ror(c260390A2g, c260390A2g), null), new C21247917yk(MiPushMessage.KEY_EXTRA, 110, new C1607300ror(c260390A2g, c260390A2g), null), c21247917yk2, c21247917yk3, c21247917yk6, new C21247917yk("enter_text", 11, c260390A2g, null), c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C268910AZa.class));
        C21247617yh c21247617yh = new C21247617yh("open.private.im_api.ShowPrivateMsgEntranceResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        f1347m = new C21247717yi(C268910AZa.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C268910AZa(ProtoReader reader) {
        this(0, null, null, null, null, null, null, null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.l = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f1347m);
    }

    public C268910AZa(int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map<String, String> map, Map<String, String> map2) {
        this.a = i;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.h = str7;
        this.i = str8;
        this.j = map;
        this.k = map2;
        this.l = new ReflectiveFlexDataNode(this);
    }
}
