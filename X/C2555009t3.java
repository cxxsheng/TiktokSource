package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.gamecp.business.download.ai.GameUnionType;
import com.bytedance.android.gamecp.common.model.GameStageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.SimpleGameInfo")
/* renamed from: X.09t3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2555009t3 implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f1333m;
    public final String a;
    public final String b;

    @SerializedName("game_id")
    public String c;

    @SerializedName("name")
    public String d;

    @SerializedName("android_package_size")
    public String e;

    @SerializedName("tags")
    public List<String> f;

    @SerializedName("android_package_name")
    public String g;

    @SerializedName("game_stage")
    public int h;

    @SerializedName("game_union_type")
    public long i;

    @SerializedName("game_category_id")
    public long j;

    @SerializedName("game_tag_id")
    public long k;
    public final transient ReflectiveFlexDataNode l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2555009t3)) {
            return false;
        }
        C2555009t3 c2555009t3 = (C2555009t3) obj;
        return Intrinsics.areEqual(this.a, c2555009t3.a) && Intrinsics.areEqual(this.b, c2555009t3.b) && Intrinsics.areEqual(this.c, c2555009t3.c) && Intrinsics.areEqual(this.d, c2555009t3.d) && Intrinsics.areEqual(this.e, c2555009t3.e) && Intrinsics.areEqual(this.f, c2555009t3.f) && Intrinsics.areEqual(this.g, c2555009t3.g) && this.h == c2555009t3.h && this.i == c2555009t3.i && this.j == c2555009t3.j && this.k == c2555009t3.k;
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.l;
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        List<String> list = this.f;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.g.hashCode()) * 31) + this.h) * 31;
        long j = this.i;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.j;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.k;
        return i2 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        return "SimpleGameInfo(from=" + this.a + ", downloadStatus=" + this.b + ", id=" + this.c + ", name=" + this.d + ", androidPackageSize=" + this.e + ", tags=" + this.f + ", androidPackageName=" + this.g + ", gameStage=" + this.h + ", gameUnionType=" + this.i + ", gameCategoryId=" + this.j + ", gameTagId=" + this.k + ')';
    }

    public C2555009t3() {
        this("", "", "", "", "", new ArrayList(), "", GameStageType.NONE.getType(), GameUnionType.UNION_GAME.getType(), 0L, 0L);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("game_id", 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("android_package_size", 4, c260390A2g, null);
        C21247917yk c21247917yk4 = new C21247917yk("tags", 3, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk5 = new C21247917yk("android_package_name", 6, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("game_stage", 7, C260330A2a.LIZJ, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk7 = new C21247917yk("game_union_type", 8, c0a2z, null);
        C21247917yk c21247917yk8 = new C21247917yk("game_category_id", 9, c0a2z, null);
        C21247917yk c21247917yk9 = new C21247917yk("game_tag_id", 10, c0a2z, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk5, c21247917yk6, c21247917yk9, c21247917yk8, c21247917yk2, c21247917yk7, c21247917yk, c21247917yk4};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2555009t3.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.SimpleGameInfo");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        f1333m = new C21247717yi(C2555009t3.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2555009t3(ProtoReader reader) {
        this("", "", "", "", "", new ArrayList(), "", GameStageType.NONE.getType(), GameUnionType.UNION_GAME.getType(), 0L, 0L);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.l = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f1333m);
    }

    public C2555009t3(String from, String downloadStatus, String id, String name, String androidPackageSize, List<String> list, String androidPackageName, int i, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(androidPackageSize, "androidPackageSize");
        Intrinsics.checkNotNullParameter(androidPackageName, "androidPackageName");
        this.a = from;
        this.b = downloadStatus;
        this.c = id;
        this.d = name;
        this.e = androidPackageSize;
        this.f = list;
        this.g = androidPackageName;
        this.h = i;
        this.i = j;
        this.j = j2;
        this.k = j3;
        this.l = new ReflectiveFlexDataNode(this);
    }
}
