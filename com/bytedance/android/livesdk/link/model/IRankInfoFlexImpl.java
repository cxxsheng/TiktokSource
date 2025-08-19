package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AX3;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IRankInfoFlexImpl extends FlexModelBase<IRankInfo> implements IRankInfo, C07WH {
    public final IImageModel rankBadge;
    public CachedModelProperty<IImageModel> rankBadgeDelegate;
    public final String rankDetail;
    public final String rankIndex;
    public final IImageModel rankTag;
    public CachedModelProperty<IImageModel> rankTagDelegate;

    @Override // com.bytedance.android.livesdk.link.model.IRankInfo
    public IImageModel getRankBadge() {
        return this.rankBadgeDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRankInfo
    public IImageModel getRankTag() {
        return this.rankTagDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IRankInfo
    public String getRankDetail() {
        FlexDataNode dataNode = getDataNode();
        IRankInfo.Companion.getClass();
        return (String) dataNode.get(C0AX3.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IRankInfo
    public String getRankIndex() {
        FlexDataNode dataNode = getDataNode();
        IRankInfo.Companion.getClass();
        return (String) dataNode.get(C0AX3.LIZLLL, "");
    }

    public IRankInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRankInfo.class));
        IRankInfo.Companion.getClass();
        this.rankBadgeDelegate = new CachedModelProperty<>(getDataNode(), C0AX3.LIZJ, null);
        this.rankTagDelegate = new CachedModelProperty<>(getDataNode(), C0AX3.LJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRankInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IRankInfo.Companion.getClass();
        this.rankBadgeDelegate = new CachedModelProperty<>(getDataNode(), C0AX3.LIZJ, null);
        this.rankTagDelegate = new CachedModelProperty<>(getDataNode(), C0AX3.LJ, null);
        getDataNode().initWith(reader, C0AX3.LJFF);
    }
}
