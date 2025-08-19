package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C268090AVw;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPkCommonBannerFlexImpl extends FlexModelBase<IPkCommonBanner> implements IPkCommonBanner, C07WH {
    public final String bannerArea;
    public final String bannerInfo;

    public IPkCommonBannerFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPkCommonBanner.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkCommonBanner
    public String getBannerArea() {
        FlexDataNode dataNode = getDataNode();
        IPkCommonBanner.Companion.getClass();
        return (String) dataNode.get(C268090AVw.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IPkCommonBanner
    public String getBannerInfo() {
        FlexDataNode dataNode = getDataNode();
        IPkCommonBanner.Companion.getClass();
        return (String) dataNode.get(C268090AVw.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPkCommonBannerFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPkCommonBanner.Companion.getClass();
        dataNode.initWith(reader, C268090AVw.LIZLLL);
    }
}
