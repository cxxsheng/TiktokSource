package com.bytedance.android.live.liveinteract.multianchor.model;

import X.C07WH;
import X.C265120AKl;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class LinkmicPositionItemFlexImpl extends FlexModelBase<LinkmicPositionItem> implements LinkmicPositionItem, C07WH {
    public String activeName;
    public long clientUIPosition;
    public long position;
    public int positionType;
    public int status;
    public int verifyStatus;

    public LinkmicPositionItemFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(LinkmicPositionItem.class));
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public String getActiveName() {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        return (String) dataNode.get(C265120AKl.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public long getClientUIPosition() {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        return ((Long) dataNode.get(C265120AKl.LJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public long getPosition() {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        return ((Long) dataNode.get(C265120AKl.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public int getPositionType() {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        return ((Integer) dataNode.get(C265120AKl.LJFF, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public int getStatus() {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        return ((Integer) dataNode.get(C265120AKl.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public int getVerifyStatus() {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        return ((Integer) dataNode.get(C265120AKl.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public void setActiveName(String str) {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        dataNode.set(C265120AKl.LIZLLL, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicPositionItemFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        dataNode.initWith(reader, C265120AKl.LJII);
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public void setClientUIPosition(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        dataNode.set(C265120AKl.LJI, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public void setPosition(long j) {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        dataNode.set(C265120AKl.LIZIZ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public void setPositionType(int i) {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        dataNode.set(C265120AKl.LJFF, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public void setStatus(int i) {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        dataNode.set(C265120AKl.LIZJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem
    public void setVerifyStatus(int i) {
        FlexDataNode dataNode = getDataNode();
        LinkmicPositionItem.Companion.getClass();
        dataNode.set(C265120AKl.LJ, Integer.valueOf(i));
    }
}
