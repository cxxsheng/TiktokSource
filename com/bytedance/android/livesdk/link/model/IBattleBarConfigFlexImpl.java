package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AVQ;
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
public class IBattleBarConfigFlexImpl extends FlexModelBase<IBattleBarConfig> implements IBattleBarConfig, C07WH {
    public final IAnimeInfo animeInfo;
    public CachedModelProperty<IAnimeInfo> animeInfoDelegate;
    public final String leftColor;
    public final String leftScoreViewColor;
    public final String rightColor;
    public final String rightScoreViewColor;

    @Override // com.bytedance.android.livesdk.link.model.IBattleBarConfig
    public IAnimeInfo getAnimeInfo() {
        return this.animeInfoDelegate.getValue();
    }

    public IBattleBarConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleBarConfig.class));
        IBattleBarConfig.Companion.getClass();
        this.animeInfoDelegate = new CachedModelProperty<>(getDataNode(), C0AVQ.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleBarConfig
    public String getLeftColor() {
        FlexDataNode dataNode = getDataNode();
        IBattleBarConfig.Companion.getClass();
        return (String) dataNode.get(C0AVQ.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleBarConfig
    public String getLeftScoreViewColor() {
        FlexDataNode dataNode = getDataNode();
        IBattleBarConfig.Companion.getClass();
        return (String) dataNode.get(C0AVQ.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleBarConfig
    public String getRightColor() {
        FlexDataNode dataNode = getDataNode();
        IBattleBarConfig.Companion.getClass();
        return (String) dataNode.get(C0AVQ.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleBarConfig
    public String getRightScoreViewColor() {
        FlexDataNode dataNode = getDataNode();
        IBattleBarConfig.Companion.getClass();
        return (String) dataNode.get(C0AVQ.LJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleBarConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleBarConfig.Companion.getClass();
        this.animeInfoDelegate = new CachedModelProperty<>(getDataNode(), C0AVQ.LJFF, null);
        getDataNode().initWith(reader, C0AVQ.LJI);
    }
}
