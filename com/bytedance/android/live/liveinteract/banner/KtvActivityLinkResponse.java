package com.bytedance.android.live.liveinteract.banner;

import X.C07WH;
import X.C0A2E;
import X.C0A2Z;
import X.C1607300ror;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.multilink.base.model.IKtvActivityLinkResponse;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class KtvActivityLinkResponse extends FlexModelBase<IKtvActivityLinkResponse> implements IKtvActivityLinkResponse, InterfaceC2508409lX, C07WH {
    public static final C0A2E Companion = new Object() { // from class: X.0A2E
    };
    public static final InterfaceC21248117ym<KtvActivityLinkResponse> META;
    public static final InterfaceC21252217zR meta_activity_links;

    @SerializedName("activity_links")
    public final Map<Long, LabelBannerUrl> bannerUrl_links;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvActivityLinkResponse(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, META);
    }

    public KtvActivityLinkResponse() {
        super(IKtvActivityLinkResponse.class);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.IKtvActivityLinkResponse
    public Map<Long, LabelBannerUrl> getBannerUrl_links() {
        return (Map) getDataNode().get(meta_activity_links, MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0A2E] */
    static {
        C21247917yk c21247917yk = new C21247917yk("activity_links", 1, new C1607300ror(C0A2Z.LIZJ, new C21247617yh("webcast.api.linkmic_audience.GetDynamicActivityLinksResponse.UrlInfo")), AFLambdaS301S0000000_5.get$arr$(567));
        meta_activity_links = c21247917yk;
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvActivityLinkResponse.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.api.linkmic_audience.GetDynamicActivityLinksResponse.ResponseData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        InterfaceC21252217zR interfaceC21252217zR = new InterfaceC21252217zR[]{c21247917yk}[0];
        if (interfaceC21252217zR instanceof C21247917yk) {
            arrayList2.add(interfaceC21252217zR);
        }
        META = new C21247817yj(KtvActivityLinkResponse.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }
}
