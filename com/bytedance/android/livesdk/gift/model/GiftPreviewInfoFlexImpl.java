package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class GiftPreviewInfoFlexImpl extends FlexModelBase<GiftPreviewInfo> implements GiftPreviewInfo, C07WH {
    public String blockSchemeUrl;
    public String blockToast;
    public boolean clientBlockUseSchemeUrl;
    public boolean clientCheckLeftDiamond;
    public long lockStatus;

    public GiftPreviewInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(GiftPreviewInfo.class));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GiftPreviewInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        getDataNode().initWith(reader, GiftPreviewInfo.META);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPreviewInfo
    public String getBlockSchemeUrl() {
        return (String) getDataNode().get(GiftPreviewInfo.meta_block_scheme_url, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPreviewInfo
    public String getBlockToast() {
        return (String) getDataNode().get(GiftPreviewInfo.meta_block_toast, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPreviewInfo
    public boolean getClientBlockUseSchemeUrl() {
        return ((Boolean) getDataNode().get(GiftPreviewInfo.meta_client_block_use_scheme_url, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPreviewInfo
    public boolean getClientCheckLeftDiamond() {
        return ((Boolean) getDataNode().get(GiftPreviewInfo.meta_client_check_left_diamond, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPreviewInfo
    public long getLockStatus() {
        return ((Long) getDataNode().get(GiftPreviewInfo.meta_lock_status, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPreviewInfo
    public void setBlockSchemeUrl(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getDataNode().set(GiftPreviewInfo.meta_block_scheme_url, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPreviewInfo
    public void setBlockToast(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        getDataNode().set(GiftPreviewInfo.meta_block_toast, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPreviewInfo
    public void setClientBlockUseSchemeUrl(boolean z) {
        getDataNode().set(GiftPreviewInfo.meta_client_block_use_scheme_url, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPreviewInfo
    public void setClientCheckLeftDiamond(boolean z) {
        getDataNode().set(GiftPreviewInfo.meta_client_check_left_diamond, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.gift.model.GiftPreviewInfo
    public void setLockStatus(long j) {
        getDataNode().set(GiftPreviewInfo.meta_lock_status, Long.valueOf(j));
    }
}
