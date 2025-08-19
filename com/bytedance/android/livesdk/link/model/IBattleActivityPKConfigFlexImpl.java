package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0AXA;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IBattleActivityPKConfigFlexImpl extends FlexModelBase<IBattleActivityPKConfig> implements IBattleActivityPKConfig, C07WH {
    public final String activityName;
    public final List<IImageModel> backgroundImageList;
    public final IText displayTabText;
    public NullableCachedModelProperty<IText> displayTabTextDelegate;
    public final long endTime;
    public final String historyPageUrl;
    public final IImageModel inviteButtonImage;
    public NullableCachedModelProperty<IImageModel> inviteButtonImageDelegate;
    public final String inviteButtonText;
    public final IImageModel randomButtonImage;
    public NullableCachedModelProperty<IImageModel> randomButtonImageDelegate;
    public final String randomButtonText;
    public final String rulePageUrl;
    public final String searchTabText;
    public final long startTime;
    public final String step;
    public final List<IImageModel> tabImageList;
    public final IImageModel topRightImage;
    public NullableCachedModelProperty<IImageModel> topRightImageDelegate;
    public final String topRightUrl;

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public IText getDisplayTabText() {
        return this.displayTabTextDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public IImageModel getInviteButtonImage() {
        return this.inviteButtonImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public IImageModel getRandomButtonImage() {
        return this.randomButtonImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public IImageModel getTopRightImage() {
        return this.topRightImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public String getActivityName() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return (String) dataNode.get(C0AXA.LIZIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public List<IImageModel> getBackgroundImageList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return (List) dataNode.get(C0AXA.LJIIL, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public long getEndTime() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return ((Long) dataNode.get(C0AXA.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public String getHistoryPageUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return (String) dataNode.get(C0AXA.LJIILL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public String getInviteButtonText() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return (String) dataNode.get(C0AXA.LJIIJJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public String getRandomButtonText() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return (String) dataNode.get(C0AXA.LJIIIZ, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public String getRulePageUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return (String) dataNode.get(C0AXA.LJII, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public String getSearchTabText() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return (String) dataNode.get(C0AXA.LJI, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public long getStartTime() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return ((Long) dataNode.get(C0AXA.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public String getStep() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return (String) dataNode.get(C0AXA.LJIILLIIL, "");
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public List<IImageModel> getTabImageList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return (List) dataNode.get(C0AXA.LJFF, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig
    public String getTopRightUrl() {
        FlexDataNode dataNode = getDataNode();
        IBattleActivityPKConfig.Companion.getClass();
        return (String) dataNode.get(C0AXA.LJIILJJIL, "");
    }

    public IBattleActivityPKConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IBattleActivityPKConfig.class));
        IBattleActivityPKConfig.Companion.getClass();
        this.displayTabTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXA.LJ, null);
        this.randomButtonImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXA.LJIIIIZZ, null);
        this.inviteButtonImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXA.LJIIJ, null);
        this.topRightImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXA.LJIILIIL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IBattleActivityPKConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IBattleActivityPKConfig.Companion.getClass();
        this.displayTabTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXA.LJ, null);
        this.randomButtonImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXA.LJIIIIZZ, null);
        this.inviteButtonImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXA.LJIIJ, null);
        this.topRightImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C0AXA.LJIILIIL, null);
        getDataNode().initWith(reader, C0AXA.LJIIZILJ);
    }
}
