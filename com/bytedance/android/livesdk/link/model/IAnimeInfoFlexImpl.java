package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVR;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnimeInfoFlexImpl extends FlexModelBase<IAnimeInfo> implements IAnimeInfo, C07WH {
    public final int auraType;
    public final int barType;
    public final String buffBarUrl;
    public final String curAuraUrl;
    public final String curBarUrl;
    public final String normalBarUrl;
    public final String stealTowerBarUrl;

    public IAnimeInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnimeInfo.class));
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnimeInfo
    public int getAuraType() {
        FlexDataNode dataNode = getDataNode();
        IAnimeInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AVR.LJII, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnimeInfo
    public int getBarType() {
        FlexDataNode dataNode = getDataNode();
        IAnimeInfo.Companion.getClass();
        return ((Integer) dataNode.get(C0AVR.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnimeInfo
    public String getBuffBarUrl() {
        FlexDataNode dataNode = getDataNode();
        IAnimeInfo.Companion.getClass();
        return (String) dataNode.get(C0AVR.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnimeInfo
    public String getCurAuraUrl() {
        FlexDataNode dataNode = getDataNode();
        IAnimeInfo.Companion.getClass();
        return (String) dataNode.get(C0AVR.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnimeInfo
    public String getCurBarUrl() {
        FlexDataNode dataNode = getDataNode();
        IAnimeInfo.Companion.getClass();
        return (String) dataNode.get(C0AVR.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnimeInfo
    public String getNormalBarUrl() {
        FlexDataNode dataNode = getDataNode();
        IAnimeInfo.Companion.getClass();
        return (String) dataNode.get(C0AVR.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnimeInfo
    public String getStealTowerBarUrl() {
        FlexDataNode dataNode = getDataNode();
        IAnimeInfo.Companion.getClass();
        return (String) dataNode.get(C0AVR.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnimeInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IAnimeInfo.Companion.getClass();
        dataNode.initWith(reader, C0AVR.LJIIIIZZ);
    }
}
