package com.bytedance.android.live.openplatform.impl.miniappanchor.api.response;

import X.C1469690oEu;
import X.C1469970oFM;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260390A2g;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.api.utils.SchemaInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

@ProtoMessage("webcast.api.stamp.PresetCardList")
/* loaded from: classes25.dex */
public final class PresetCardList implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName(Constants.APP_ID)
    public final String a;

    @SerializedName("app_name")
    public final String b;

    @SerializedName("app_icon")
    public final String c;

    @SerializedName("preset_card_list")
    public final List<PresetCard> d;
    public final transient ReflectiveFlexDataNode e;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PresetCardList)) {
            return false;
        }
        PresetCardList presetCardList = (PresetCardList) obj;
        return Intrinsics.areEqual(this.a, presetCardList.a) && Intrinsics.areEqual(this.b, presetCardList.b) && Intrinsics.areEqual(this.c, presetCardList.c) && Intrinsics.areEqual(this.d, presetCardList.d);
    }

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<PresetCard> list = this.d;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PresetCardList(appId=");
        sb.append(this.a);
        sb.append(", appName=");
        sb.append(this.b);
        sb.append(", appIcon=");
        sb.append(this.c);
        sb.append(", presetCardList=");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public PresetCardList() {
        this(null, null, null, null);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("app_name", 2, c260390A2g, null), new C21247917yk("app_icon", 3, c260390A2g, null), new C21247917yk("preset_card_list", 4, new C1607280rop(new C21247617yh("webcast.api.stamp.PresetCard")), AFLambdaS328S0000000_30.get$arr$(330)), new C21247917yk(Constants.APP_ID, 1, c260390A2g, null)};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(PresetCardList.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.stamp.PresetCardList");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(PresetCardList.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PresetCardList(ProtoReader reader) {
        this(null, null, null, null);
        Intrinsics.checkNotNullParameter(reader, "reader");
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }

    public final ShelfMicroAppInfo LIZIZ(boolean z) {
        String str = this.a;
        String str2 = this.b;
        String strLJII = null;
        ImageModel imageModel = new ImageModel(null, CollectionsKt__CollectionsJVMKt.listOf(this.c));
        C1469690oEu c1469690oEu = new C1469690oEu();
        String str3 = this.a;
        if (str3 == null) {
            str3 = "";
        }
        c1469690oEu.LIZ(str3);
        SchemaInfo schemaInfoLIZJ = c1469690oEu.LIZJ();
        if (schemaInfoLIZJ != null) {
            strLJII = schemaInfoLIZJ.LJII();
        }
        return new ShelfMicroAppInfo(str, str2, imageModel, strLJII, z ? 1 : 0, null);
    }

    public final List<ShelfCardInfo> LIZ(boolean z) {
        String str;
        String str2;
        List<String> urls;
        List<String> urls2;
        ArrayList arrayList = new ArrayList();
        List<PresetCard> list = this.d;
        if (list != null) {
            for (PresetCard presetCard : list) {
                String strLIZJ = presetCard.LIZJ();
                String schema = presetCard.getSchema();
                String title = presetCard.getTitle();
                ImageModel imageModelLIZ = presetCard.LIZ();
                String str3 = null;
                if (imageModelLIZ != null && (urls2 = imageModelLIZ.getUrls()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls2);
                } else {
                    str = null;
                }
                int value = ShelfCardInfo.Source.Phone.getValue();
                JSONObject jSONObject = new JSONObject();
                if (z) {
                    str2 = "in_live";
                } else {
                    str2 = "before_live";
                }
                jSONObject.put("adding_page_live_status", str2);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                ProductInfo productInfoLIZIZ = presetCard.LIZIZ();
                ImageModel imageModelLIZ2 = presetCard.LIZ();
                if (imageModelLIZ2 != null && (urls = imageModelLIZ2.getUrls()) != null) {
                    str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
                }
                arrayList.add(new ShelfCardInfo(0L, C1469970oFM.LIZ.getAndIncrement(), schema, title, str, null, false, null, null, strLIZJ, 0, false, true, 0L, null, value, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, 0, null, null, null, null, productInfoLIZIZ, 0, 0, 0, false, null, str3, null, presetCard.getTitle(), null, 1, 0));
            }
        }
        return arrayList;
    }

    public PresetCardList(String str, String str2, String str3, List<PresetCard> list) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = list;
        this.e = new ReflectiveFlexDataNode(this);
    }
}
