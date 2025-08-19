package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model;

import X.C0A2Z;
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
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.stamp.MicroappBanner")
/* loaded from: classes51.dex */
public final class MiniAppBanner implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName("group_id")
    public long a;

    @SerializedName("image_url")
    public ImageModel b;

    @SerializedName("type")
    public int c;

    @SerializedName("schema")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MiniAppBanner)) {
            return false;
        }
        MiniAppBanner miniAppBanner = (MiniAppBanner) obj;
        return this.a == miniAppBanner.a && Intrinsics.areEqual(this.b, miniAppBanner.b) && this.c == miniAppBanner.c && Intrinsics.areEqual(this.d, miniAppBanner.d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public final int hashCode() {
        long j = this.a;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        ImageModel imageModel = this.b;
        int iHashCode = (((i + (imageModel == null ? 0 : imageModel.hashCode())) * 31) + this.c) * 31;
        String str = this.d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppBanner(groupId=");
        sb.append(this.a);
        sb.append(", imageUrl=");
        sb.append(this.b);
        sb.append(", type=");
        sb.append(this.c);
        sb.append(", schema=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public MiniAppBanner() {
        this(0L, null, 0, null);
    }

    static {
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("schema", 4, C260390A2g.LIZJ, null), new C21247917yk("group_id", 1, C260330A2a.LIZJ, null), new C21247917yk("image_url", 2, new C21247617yh("webcast.data.Image"), AFLambdaS301S0000000_5.get$arr$(664)), new C21247917yk("type", 3, C0A2Z.LIZJ, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(MiniAppBanner.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.MicroappBanner");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(MiniAppBanner.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MiniAppBanner(ProtoReader reader) {
        this(0L, null, 0, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    public MiniAppBanner(long j, ImageModel imageModel, int i, String str) {
        this.a = j;
        this.b = imageModel;
        this.c = i;
        this.d = str;
        this.e = new ReflectiveFlexDataNode(this);
    }
}
