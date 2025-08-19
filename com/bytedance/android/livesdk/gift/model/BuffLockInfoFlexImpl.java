package com.bytedance.android.livesdk.gift.model;

import X.C07WH;
import X.C0AOD;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class BuffLockInfoFlexImpl extends FlexModelBase<BuffLockInfo> implements BuffLockInfo, C07WH {
    public String cellText;
    public boolean locked;
    public String schema;
    public String toast;
    public final boolean useCustomButtonColor;

    public BuffLockInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(BuffLockInfo.class));
    }

    @Override // com.bytedance.android.livesdk.gift.model.BuffLockInfo
    public String getCellText() {
        FlexDataNode dataNode = getDataNode();
        BuffLockInfo.Companion.getClass();
        return (String) dataNode.get(C0AOD.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.BuffLockInfo
    public boolean getLocked() {
        FlexDataNode dataNode = getDataNode();
        BuffLockInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0AOD.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.BuffLockInfo
    public String getSchema() {
        FlexDataNode dataNode = getDataNode();
        BuffLockInfo.Companion.getClass();
        return (String) dataNode.get(C0AOD.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.BuffLockInfo
    public String getToast() {
        FlexDataNode dataNode = getDataNode();
        BuffLockInfo.Companion.getClass();
        return (String) dataNode.get(C0AOD.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.gift.model.BuffLockInfo
    public boolean getUseCustomButtonColor() {
        FlexDataNode dataNode = getDataNode();
        BuffLockInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C0AOD.LJFF, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.model.BuffLockInfo
    public void setCellText(String str) {
        FlexDataNode dataNode = getDataNode();
        BuffLockInfo.Companion.getClass();
        dataNode.set(C0AOD.LJ, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.BuffLockInfo
    public void setSchema(String str) {
        FlexDataNode dataNode = getDataNode();
        BuffLockInfo.Companion.getClass();
        dataNode.set(C0AOD.LIZLLL, str);
    }

    @Override // com.bytedance.android.livesdk.gift.model.BuffLockInfo
    public void setToast(String str) {
        FlexDataNode dataNode = getDataNode();
        BuffLockInfo.Companion.getClass();
        dataNode.set(C0AOD.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BuffLockInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        BuffLockInfo.Companion.getClass();
        dataNode.initWith(reader, C0AOD.LJI);
    }

    @Override // com.bytedance.android.livesdk.gift.model.BuffLockInfo
    public void setLocked(boolean z) {
        FlexDataNode dataNode = getDataNode();
        BuffLockInfo.Companion.getClass();
        dataNode.set(C0AOD.LIZIZ, Boolean.valueOf(z));
    }
}
