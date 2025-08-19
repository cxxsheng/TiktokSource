package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AJH;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IGiftMarketingBtnFlexImpl extends FlexModelBase<IGiftMarketingBtn> implements IGiftMarketingBtn, C07WH {
    public final int buttonType;
    public final int sendGiftCount;
    public final String textAfterMission;
    public final String textBeforeMission;

    public IGiftMarketingBtnFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IGiftMarketingBtn.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingBtn
    public int getButtonType() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingBtn.Companion.getClass();
        return ((Integer) dataNode.get(C0AJH.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingBtn
    public int getSendGiftCount() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingBtn.Companion.getClass();
        return ((Integer) dataNode.get(C0AJH.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingBtn
    public String getTextAfterMission() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingBtn.Companion.getClass();
        return (String) dataNode.get(C0AJH.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftMarketingBtn
    public String getTextBeforeMission() {
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingBtn.Companion.getClass();
        return (String) dataNode.get(C0AJH.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IGiftMarketingBtnFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IGiftMarketingBtn.Companion.getClass();
        dataNode.initWith(reader, C0AJH.LJFF);
    }
}
