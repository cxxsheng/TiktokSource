package X;

import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.MiniAppDetailData")
/* renamed from: X.09sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2553409sn implements InterfaceC2508409lX {
    public static final C21247717yi i;

    @SerializedName("interact_id")
    public int a;

    @SerializedName("name")
    public String b;

    @SerializedName("icon_url")
    public List<String> c;

    @SerializedName("rank")
    public long d;

    @SerializedName("group_type")
    public long e;

    @SerializedName("support_live_entrance_list")
    public List<Long> f;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String g;
    public final transient ReflectiveFlexDataNode h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2553409sn)) {
            return false;
        }
        C2553409sn c2553409sn = (C2553409sn) obj;
        return this.a == c2553409sn.a && Intrinsics.areEqual(this.b, c2553409sn.b) && Intrinsics.areEqual(this.c, c2553409sn.c) && this.d == c2553409sn.d && this.e == c2553409sn.e && Intrinsics.areEqual(this.f, c2553409sn.f) && Intrinsics.areEqual(this.g, c2553409sn.g);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.h;
    }

    public final int hashCode() {
        int iHashCode = ((((this.a * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        long j = this.d;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<Long> list = this.f;
        return ((i3 + (list == null ? 0 : list.hashCode())) * 31) + this.g.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppDetailData(interactId=");
        sb.append(this.a);
        sb.append(", name=");
        sb.append(this.b);
        sb.append(", iconUrl=");
        sb.append(this.c);
        sb.append(", rank=");
        sb.append(this.d);
        sb.append(", groupType=");
        sb.append(this.e);
        sb.append(", supportiveEntrance=");
        sb.append(this.f);
        sb.append(", extra=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2553409sn() {
        this(0, "", new ArrayList(), 0L, 0L, new ArrayList(), "");
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("interact_id", 1, c0a2z, null);
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("name", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("icon_url", 3, new C1607280rop(c260390A2g), null);
        C21247917yk c21247917yk4 = new C21247917yk("rank", 4, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("group_type", 5, c0a2z, null);
        C21247917yk c21247917yk6 = new C21247917yk("support_live_entrance_list", 7, new C1607280rop(c0a2z), null);
        C21247917yk c21247917yk7 = new C21247917yk(MiPushMessage.KEY_EXTRA, 6, c260390A2g, null);
        int i2 = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk7, c21247917yk2, c21247917yk4, c21247917yk5, c21247917yk, c21247917yk6};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(C2553409sn.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.MiniAppDetailData");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i2];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i2++;
        } while (i2 < 7);
        i = new C21247717yi(C2553409sn.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2553409sn(ProtoReader reader) {
        this(0, "", new ArrayList(), 0L, 0L, new ArrayList(), "");
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.h = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, i);
    }

    public C2553409sn(int i2, String name, List<String> iconUrl, long j, long j2, List<Long> list, String extra) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.a = i2;
        this.b = name;
        this.c = iconUrl;
        this.d = j;
        this.e = j2;
        this.f = list;
        this.g = extra;
        this.h = new ReflectiveFlexDataNode(this);
    }
}
