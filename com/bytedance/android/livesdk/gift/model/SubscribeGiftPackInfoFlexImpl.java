package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C264950AJu;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class SubscribeGiftPackInfoFlexImpl extends FlexModelBase<SubscribeGiftPackInfo> implements SubscribeGiftPackInfo, C07WH {
    public String entranceSchemeUrl;
    public String entranceSchemeUrlQueryParams;
    public int leftScores;
    public long offlineTimeSecond;
    public long relatedGiftId;

    public SubscribeGiftPackInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(SubscribeGiftPackInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo
    public String getEntranceSchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        return (String) dataNode.get(C264950AJu.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo
    public String getEntranceSchemeUrlQueryParams() {
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        return (String) dataNode.get(C264950AJu.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo
    public int getLeftScores() {
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        return ((Integer) dataNode.get(C264950AJu.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo
    public long getOfflineTimeSecond() {
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        return ((Long) dataNode.get(C264950AJu.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo
    public long getRelatedGiftId() {
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        return ((Long) dataNode.get(C264950AJu.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo
    public void setEntranceSchemeUrl(String str) {
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        dataNode.set(C264950AJu.LJ, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo
    public void setEntranceSchemeUrlQueryParams(String str) {
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        dataNode.set(C264950AJu.LJFF, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SubscribeGiftPackInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        dataNode.initWith(reader, C264950AJu.LJI);
    }

    @Override // com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo
    public void setLeftScores(int i) {
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        dataNode.set(C264950AJu.LIZLLL, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo
    public void setOfflineTimeSecond(long j) {
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        dataNode.set(C264950AJu.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo
    public void setRelatedGiftId(long j) {
        FlexDataNode dataNode = getDataNode();
        SubscribeGiftPackInfo.Companion.getClass();
        dataNode.set(C264950AJu.LIZIZ, Long.valueOf(j));
    }
}
