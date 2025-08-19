package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model;

import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.ALambdaS836S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@ProtoMessage("webcast.api.stamp.MicroappInteractEntranceCell")
/* loaded from: classes51.dex */
public final class MiniAppEntranceCell implements InterfaceC2508409lX {
    public static final C21247717yi k;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String a;

    @SerializedName("desc")
    public final String b;

    @SerializedName("icon")
    public final ImageModel c;

    @SerializedName("group_id")
    public final long d;

    @SerializedName("appid")
    public final String e;

    @SerializedName("schema")
    public final String f;

    @SerializedName("call_server_scenes")
    public final List<String> g;

    @SerializedName("extend_extra")
    public final String h;
    public final Lazy i;
    public final transient ReflectiveFlexDataNode j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniAppEntranceCell)) {
            return false;
        }
        MiniAppEntranceCell miniAppEntranceCell = (MiniAppEntranceCell) obj;
        return Intrinsics.areEqual(this.a, miniAppEntranceCell.a) && Intrinsics.areEqual(this.b, miniAppEntranceCell.b) && Intrinsics.areEqual(this.c, miniAppEntranceCell.c) && this.d == miniAppEntranceCell.d && Intrinsics.areEqual(this.e, miniAppEntranceCell.e) && Intrinsics.areEqual(this.f, miniAppEntranceCell.f) && Intrinsics.areEqual(this.g, miniAppEntranceCell.g) && Intrinsics.areEqual(this.h, miniAppEntranceCell.h);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.j;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ImageModel imageModel = this.c;
        int iHashCode3 = imageModel == null ? 0 : imageModel.hashCode();
        long j = this.d;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.e;
        int iHashCode4 = (i + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<String> list = this.g;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str5 = this.h;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppEntranceCell(title=");
        sb.append(this.a);
        sb.append(", desc=");
        sb.append(this.b);
        sb.append(", icon=");
        sb.append(this.c);
        sb.append(", groupId=");
        sb.append(this.d);
        sb.append(", appId=");
        sb.append(this.e);
        sb.append(", schema=");
        sb.append(this.f);
        sb.append(", serverScenes=");
        sb.append(this.g);
        sb.append(", extendExtra=");
        sb.append(this.h);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public MiniAppEntranceCell() {
        this(null, null, null, 0L, null, null, new ArrayList(), null);
    }

    public final String getRecommendReason() {
        String strOptString = ((JSONObject) this.i.getValue()).optString("recommend_reason", "");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        return strOptString;
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        C21247917yk c21247917yk2 = new C21247917yk("desc", 2, c260390A2g, null);
        C21247917yk c21247917yk3 = new C21247917yk("icon", 3, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(665));
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("schema", 6, c260390A2g, null), new C21247917yk("group_id", 4, C260330A2a.LIZJ, null), new C21247917yk("appid", 5, c260390A2g, null), c21247917yk3, new C21247917yk("call_server_scenes", 7, new C1607280rop(c260390A2g), null), c21247917yk, new C21247917yk("extend_extra", 101, c260390A2g, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MiniAppEntranceCell.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.MicroappInteractEntranceCell");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 8);
        k = new C21247717yi(MiniAppEntranceCell.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniAppEntranceCell(ProtoReader reader) {
        this(null, null, null, 0L, null, null, new ArrayList(), null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 1));
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.j = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }

    public MiniAppEntranceCell(String str, String str2, ImageModel imageModel, long j, String str3, String str4, List<String> list, String str5) {
        this.a = str;
        this.b = str2;
        this.c = imageModel;
        this.d = j;
        this.e = str3;
        this.f = str4;
        this.g = list;
        this.h = str5;
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS836S0100000_5(this, 1));
        this.j = new ReflectiveFlexDataNode(this);
    }
}
