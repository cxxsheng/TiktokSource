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
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

@ProtoMessage("webcast.api.stamp.GetPresetCardResponse.Data")
/* loaded from: classes25.dex */
public final class GetPresetCardResponse implements InterfaceC2508409lX {
    public static final C21247717yi k;

    @SerializedName("has_set")
    public final boolean a;

    @SerializedName("image")
    public final ImageModel b;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String c;

    @SerializedName("image_cache")
    public final ImageModel d;

    @SerializedName("title_cache")
    public final String e;

    @SerializedName("is_product")
    public final boolean f;

    @SerializedName("product_info")
    public final ProductInfo g;

    @SerializedName("RGB")
    public final String h;

    @SerializedName("word_RGB")
    public final String i;
    public final transient ReflectiveFlexDataNode j;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetPresetCardResponse)) {
            return false;
        }
        GetPresetCardResponse getPresetCardResponse = (GetPresetCardResponse) obj;
        return this.a == getPresetCardResponse.a && Intrinsics.areEqual(this.b, getPresetCardResponse.b) && Intrinsics.areEqual(this.c, getPresetCardResponse.c) && Intrinsics.areEqual(this.d, getPresetCardResponse.d) && Intrinsics.areEqual(this.e, getPresetCardResponse.e) && this.f == getPresetCardResponse.f && Intrinsics.areEqual(this.g, getPresetCardResponse.g) && Intrinsics.areEqual(this.h, getPresetCardResponse.h) && Intrinsics.areEqual(this.i, getPresetCardResponse.i);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.j;
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        ImageModel imageModel = this.b;
        int iHashCode = (i + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ImageModel imageModel2 = this.d;
        int iHashCode3 = (iHashCode2 + (imageModel2 == null ? 0 : imageModel2.hashCode())) * 31;
        String str2 = this.e;
        int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.f ? 1231 : 1237)) * 31;
        ProductInfo productInfo = this.g;
        int iHashCode5 = (iHashCode4 + (productInfo == null ? 0 : productInfo.hashCode())) * 31;
        String str3 = this.h;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.i;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetPresetCardResponse(hasSet=");
        sb.append(this.a);
        sb.append(", image=");
        sb.append(this.b);
        sb.append(", title=");
        sb.append(this.c);
        sb.append(", cacheImage=");
        sb.append(this.d);
        sb.append(", cacheTitle=");
        sb.append(this.e);
        sb.append(", isProduct=");
        sb.append(this.f);
        sb.append(", productInfo=");
        sb.append(this.g);
        sb.append(", iconBackgroundColor=");
        sb.append(this.h);
        sb.append(", textPosterTitleColor=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZLLL() {
        return this.a;
    }

    public final String LJ() {
        return this.h;
    }

    public final ProductInfo LJI() {
        return this.g;
    }

    public final String LJII() {
        return this.i;
    }

    public GetPresetCardResponse() {
        this(false, null, null, null, null, false, null, null, null);
    }

    public final boolean LJIIIZ() {
        if (this.e != null && (!StringsKt__StringsKt.isBlank(r0))) {
            return true;
        }
        return false;
    }

    public final String LIZIZ() {
        List<String> urls;
        ImageModel imageModel = this.d;
        if (imageModel != null && (urls = imageModel.getUrls()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
        }
        return null;
    }

    public final String LIZJ() {
        String str = this.c;
        String str2 = this.e;
        if (str2 != null && (!StringsKt__StringsKt.isBlank(str2))) {
            str = str2;
        } else {
            if (str != null) {
            }
            return null;
        }
        if (!(!StringsKt__StringsKt.isBlank(str))) {
            return null;
        }
        return str;
    }

    public final String LJFF() {
        List<String> urls;
        ImageModel imageModel = this.b;
        if (imageModel != null && (urls = imageModel.getUrls()) != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
        }
        return null;
    }

    public final boolean LJIIIIZZ() {
        List<String> urls;
        String str;
        ImageModel imageModel = this.d;
        if (imageModel != null && (urls = imageModel.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    static {
        C260360A2d c260360A2d = C260360A2d.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("has_set", 1, c260360A2d, null);
        C21247917yk c21247917yk2 = new C21247917yk("image", 2, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(94));
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_TITLE, 3, c260390A2g, null);
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("is_product", 6, c260360A2d, null), c21247917yk2, c21247917yk, new C21247917yk("image_cache", 4, new C21247617yh("webcast.data.Image"), AFLambdaS350S0000000_52.get$arr$(95)), new C21247917yk("product_info", 7, new C21247617yh("webcast.data.ProductInfo"), AFLambdaS328S0000000_30.get$arr$(327)), c21247917yk3, new C21247917yk("RGB", 10, c260390A2g, null), new C21247917yk("word_RGB", 12, c260390A2g, null), new C21247917yk("title_cache", 5, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetPresetCardResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.GetPresetCardResponse.Data");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 9);
        k = new C21247717yi(GetPresetCardResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GetPresetCardResponse(ProtoReader reader) {
        this(false, null, null, null, null, false, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.j = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, k);
    }

    public static GetPresetCardResponse LIZ(GetPresetCardResponse getPresetCardResponse, ProductInfo productInfo) {
        boolean z = getPresetCardResponse.a;
        ImageModel imageModel = getPresetCardResponse.b;
        String str = getPresetCardResponse.c;
        ImageModel imageModel2 = getPresetCardResponse.d;
        String str2 = getPresetCardResponse.e;
        boolean z2 = getPresetCardResponse.f;
        String str3 = getPresetCardResponse.h;
        String str4 = getPresetCardResponse.i;
        getPresetCardResponse.getClass();
        return new GetPresetCardResponse(z, imageModel, str, imageModel2, str2, z2, productInfo, str3, str4);
    }

    public GetPresetCardResponse(boolean z, ImageModel imageModel, String str, ImageModel imageModel2, String str2, boolean z2, ProductInfo productInfo, String str3, String str4) {
        this.a = z;
        this.b = imageModel;
        this.c = str;
        this.d = imageModel2;
        this.e = str2;
        this.f = z2;
        this.g = productInfo;
        this.h = str3;
        this.i = str4;
        this.j = new ReflectiveFlexDataNode(this);
    }
}
