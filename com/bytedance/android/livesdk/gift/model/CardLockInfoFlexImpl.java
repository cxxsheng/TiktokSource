package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import com.bytedance.android.livesdk.gift.model.CardLockInfo;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class CardLockInfoFlexImpl extends FlexModelBase<CardLockInfo> implements CardLockInfo, C07WH {
    public final String cellText;
    public int lockStatus;
    public String reason;
    public final String schema;
    public String toast;
    public final boolean useCustomButtonColor;

    public CardLockInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(CardLockInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.CardLockInfo
    public String getCellText() {
        FlexDataNode dataNode = getDataNode();
        CardLockInfo.Companion.getClass();
        return (String) dataNode.get(CardLockInfo.Companion.LJFF, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.CardLockInfo
    public int getLockStatus() {
        FlexDataNode dataNode = getDataNode();
        CardLockInfo.Companion.getClass();
        return ((Integer) dataNode.get(CardLockInfo.Companion.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.CardLockInfo
    public String getReason() {
        FlexDataNode dataNode = getDataNode();
        CardLockInfo.Companion.getClass();
        return (String) dataNode.get(CardLockInfo.Companion.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.CardLockInfo
    public String getSchema() {
        FlexDataNode dataNode = getDataNode();
        CardLockInfo.Companion.getClass();
        return (String) dataNode.get(CardLockInfo.Companion.LJ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.CardLockInfo
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        CardLockInfo.Companion.getClass();
        return (String) dataNode.get(CardLockInfo.Companion.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.gift.model.CardLockInfo
    public boolean getUseCustomButtonColor() {
        FlexDataNode dataNode = getDataNode();
        CardLockInfo.Companion.getClass();
        return ((Boolean) dataNode.get(CardLockInfo.Companion.LJI, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CardLockInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        CardLockInfo.Companion.getClass();
        dataNode.initWith(reader, CardLockInfo.Companion.LJII);
    }

    @Override // com.bytedance.android.livesdk.gift.model.CardLockInfo
    public void setLockStatus(int i) {
        FlexDataNode dataNode = getDataNode();
        CardLockInfo.Companion.getClass();
        dataNode.set(CardLockInfo.Companion.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.gift.model.CardLockInfo
    public void setReason(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        CardLockInfo.Companion.getClass();
        dataNode.set(CardLockInfo.Companion.LIZLLL, value);
    }

    @Override // com.bytedance.android.livesdk.gift.model.CardLockInfo
    public void setToast(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        CardLockInfo.Companion.getClass();
        dataNode.set(CardLockInfo.Companion.LIZJ, value);
    }
}
