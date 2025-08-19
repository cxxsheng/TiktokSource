package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C2564509ua;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class PageExtraFlexImpl extends FlexModelBase<PageExtra> implements PageExtra, C07WH {
    public final String bannerGiftInfo;

    public PageExtraFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(PageExtra.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.PageExtra
    public String getBannerGiftInfo() {
        FlexDataNode dataNode = getDataNode();
        PageExtra.Companion.getClass();
        return (String) dataNode.get(C2564509ua.LIZIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PageExtraFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        PageExtra.Companion.getClass();
        dataNode.initWith(reader, C2564509ua.LIZJ);
    }
}
