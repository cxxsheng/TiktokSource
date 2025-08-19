package com.bytedance.android.live.openplatform.impl.miniappanchor.api.response;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.api.stamp.PresetCard")
/* loaded from: classes25.dex */
public final class PresetCard implements InterfaceC2508409lX {
    public static final C21247717yi h;

    @SerializedName("image")
    public final ImageModel a;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String b;

    @SerializedName("schema")
    public final String c;

    @SerializedName("source_path")
    public final String d;

    @SerializedName("is_product")
    public final boolean e;

    @SerializedName("product_info")
    public final ProductInfo f;
    public final transient ReflectiveFlexDataNode g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PresetCard)) {
            return false;
        }
        PresetCard presetCard = (PresetCard) obj;
        return Intrinsics.areEqual(this.a, presetCard.a) && Intrinsics.areEqual(this.b, presetCard.b) && Intrinsics.areEqual(this.c, presetCard.c) && Intrinsics.areEqual(this.d, presetCard.d) && this.e == presetCard.e && Intrinsics.areEqual(this.f, presetCard.f);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.g;
    }

    public final int hashCode() {
        ImageModel imageModel = this.a;
        int iHashCode = (imageModel == null ? 0 : imageModel.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.d;
        int iHashCode4 = (((iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.e ? 1231 : 1237)) * 31;
        ProductInfo productInfo = this.f;
        return iHashCode4 + (productInfo != null ? productInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PresetCard(image=");
        sb.append(this.a);
        sb.append(", title=");
        sb.append(this.b);
        sb.append(", schema=");
        sb.append(this.c);
        sb.append(", sourcePath=");
        sb.append(this.d);
        sb.append(", isProduct=");
        sb.append(this.e);
        sb.append(", productInfo=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ImageModel LIZ() {
        return this.a;
    }

    public final ProductInfo LIZIZ() {
        return this.f;
    }

    public final String LIZJ() {
        return this.d;
    }

    public final String getSchema() {
        return this.c;
    }

    public final String getTitle() {
        return this.b;
    }

    public PresetCard() {
        this(null, null, null, null, false, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("image", 1, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(96));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk2 = new C21247917yk(MiPushMessage.KEY_TITLE, 2, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("schema", 3, c260390A2g, null), new C21247917yk("is_product", 5, C260360A2d.LIZJ, null), c21247917yk, new C21247917yk("product_info", 6, new C21247617yh("webcast.data.ProductInfo"), AFLambdaS328S0000000_30.get$arr$(329)), new C21247917yk("source_path", 4, c260390A2g, null), c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PresetCard.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.PresetCard");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        h = new C21247717yi(PresetCard.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PresetCard(ProtoReader reader) {
        this(null, null, null, null, false, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.g = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, h);
    }

    public PresetCard(ImageModel imageModel, String str, String str2, String str3, boolean z, ProductInfo productInfo) {
        this.a = imageModel;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = z;
        this.f = productInfo;
        this.g = new ReflectiveFlexDataNode(this);
    }
}
