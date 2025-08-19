package com.bytedance.android.live.openplatform.impl.miniappanchor.api.request;

import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.constant.OpenPlatformConstants$LaunchSource;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.stamp.ModifyShelfRequest")
/* loaded from: classes25.dex */
public final class ModifyShelfRequest implements InterfaceC2508409lX {

    /* renamed from: m, reason: collision with root package name */
    public static final C21247717yi f6022m;

    @SerializedName(Constants.APP_ID)
    public final String a;

    @SerializedName("room_id")
    public final long b;

    @SerializedName("start_id")
    public final long c;

    @SerializedName("launch_source")
    public final long d;

    @SerializedName("schema")
    public final String e;

    @SerializedName("is_before_start")
    public final boolean f;

    @SerializedName("card_info_list")
    public final List<ShelfCardInfo> g;

    @SerializedName("mount_type")
    public final int h;

    @SerializedName("mp_live_channel")
    public final String i;

    @SerializedName("open_extra")
    public final String j;

    @SerializedName("client_extra")
    public final String k;
    public final transient ReflectiveFlexDataNode l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ModifyShelfRequest)) {
            return false;
        }
        ModifyShelfRequest modifyShelfRequest = (ModifyShelfRequest) obj;
        return Intrinsics.areEqual(this.a, modifyShelfRequest.a) && this.b == modifyShelfRequest.b && this.c == modifyShelfRequest.c && this.d == modifyShelfRequest.d && Intrinsics.areEqual(this.e, modifyShelfRequest.e) && this.f == modifyShelfRequest.f && Intrinsics.areEqual(this.g, modifyShelfRequest.g) && this.h == modifyShelfRequest.h && Intrinsics.areEqual(this.i, modifyShelfRequest.i) && Intrinsics.areEqual(this.j, modifyShelfRequest.j) && Intrinsics.areEqual(this.k, modifyShelfRequest.k);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.l;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.b;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.c;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.d;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str2 = this.e;
        int iHashCode2 = (((i3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.f ? 1231 : 1237)) * 31;
        List<ShelfCardInfo> list = this.g;
        int iHashCode3 = (((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.h) * 31;
        String str3 = this.i;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.j;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.k;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "ModifyShelfRequest(appId=" + this.a + ", roomId=" + this.b + ", startId=" + this.c + ", launchSource=" + this.d + ", schema=" + this.e + ", isBeforeStart=" + this.f + ", cardInfoList=" + this.g + ", mountType=" + this.h + ", mpLiveChannel=" + this.i + ", openExtra=" + this.j + ", clientExtra=" + this.k + ')';
    }

    public ModifyShelfRequest() {
        this(null, -1L, -1L, OpenPlatformConstants$LaunchSource.Panel.getValue(), null, false, null, ShelfInfo.MountType.UnsetMount.getValue(), null, null, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(Constants.APP_ID, 1, c260390A2g, null);
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk("room_id", 2, c0a2z, null);
        C21247917yk c21247917yk3 = new C21247917yk("start_id", 7, c0a2z, null);
        C21247917yk c21247917yk4 = new C21247917yk("launch_source", 3, c0a2z, null);
        C21247917yk c21247917yk5 = new C21247917yk("schema", 4, c260390A2g, null);
        C21247917yk c21247917yk6 = new C21247917yk("is_before_start", 5, C260360A2d.LIZJ, null);
        C21247917yk c21247917yk7 = new C21247917yk("card_info_list", 6, new C1607280rop(new C21247617yh("webcast.data.ShelfCardInfo")), AFLambdaS328S0000000_30.get$arr$(325));
        C21247917yk c21247917yk8 = new C21247917yk("mount_type", 8, C260330A2a.LIZJ, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk5, c21247917yk7, c21247917yk3, new C21247917yk("mp_live_channel", 10, c260390A2g, null), new C21247917yk("client_extra", 9, c260390A2g, null), c21247917yk6, c21247917yk4, c21247917yk8, new C21247917yk("open_extra", 99, c260390A2g, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(ModifyShelfRequest.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.ModifyShelfRequest");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 11);
        f6022m = new C21247717yi(ModifyShelfRequest.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ModifyShelfRequest(ProtoReader reader) {
        this(null, -1L, -1L, OpenPlatformConstants$LaunchSource.Panel.getValue(), null, false, null, ShelfInfo.MountType.UnsetMount.getValue(), null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.l = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f6022m);
    }

    public ModifyShelfRequest(String str, long j, long j2, long j3, String str2, boolean z, List<ShelfCardInfo> list, int i, String str3, String str4, String str5) {
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = str2;
        this.f = z;
        this.g = list;
        this.h = i;
        this.i = str3;
        this.j = str4;
        this.k = str5;
        this.l = new ReflectiveFlexDataNode(this);
    }
}
