package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C2584409xn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorLinkmicEntranceInfoFlexImpl extends FlexModelBase<IAnchorLinkmicEntranceInfo> implements IAnchorLinkmicEntranceInfo, C07WH {
    public final IImageModel anchorIcon;
    public NullableCachedModelProperty<IImageModel> anchorIconDelegate;
    public final IImageModel icon;
    public NullableCachedModelProperty<IImageModel> iconDelegate;
    public final Map<Long, ILeadInfo> leadBubbleMap;
    public final String leadPkFreqKey;
    public final IImageModel leadPkImage;
    public NullableCachedModelProperty<IImageModel> leadPkImageDelegate;
    public final IImageModel link2PkImage;
    public NullableCachedModelProperty<IImageModel> link2PkImageDelegate;
    public final int panelType;
    public final IImageModel pk2LinkImage;
    public NullableCachedModelProperty<IImageModel> pk2LinkImageDelegate;
    public final IImageModel pkIcon;
    public NullableCachedModelProperty<IImageModel> pkIconDelegate;
    public final String text;
    public final String wordType;

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public IImageModel getAnchorIcon() {
        return this.anchorIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public IImageModel getIcon() {
        return this.iconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public IImageModel getLeadPkImage() {
        return this.leadPkImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public IImageModel getLink2PkImage() {
        return this.link2PkImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public IImageModel getPk2LinkImage() {
        return this.pk2LinkImageDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public IImageModel getPkIcon() {
        return this.pkIconDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public Map<Long, ILeadInfo> getLeadBubbleMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicEntranceInfo.Companion.getClass();
        Map<Long, ILeadInfo> map = (Map) dataNode.get(C2584409xn.LJIIJJI, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public String getLeadPkFreqKey() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicEntranceInfo.Companion.getClass();
        return (String) dataNode.get(C2584409xn.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public int getPanelType() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicEntranceInfo.Companion.getClass();
        return ((Integer) dataNode.get(C2584409xn.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public String getText() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicEntranceInfo.Companion.getClass();
        return (String) dataNode.get(C2584409xn.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkmicEntranceInfo
    public String getWordType() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkmicEntranceInfo.Companion.getClass();
        return (String) dataNode.get(C2584409xn.LJIIJ, "");
    }

    public IAnchorLinkmicEntranceInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorLinkmicEntranceInfo.class));
        IAnchorLinkmicEntranceInfo.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LIZJ, null);
        this.pk2LinkImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LJ, null);
        this.link2PkImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LJFF, null);
        this.leadPkImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LJI, null);
        this.pkIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LJIIIIZZ, null);
        this.anchorIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LJIIIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorLinkmicEntranceInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAnchorLinkmicEntranceInfo.Companion.getClass();
        this.iconDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LIZJ, null);
        this.pk2LinkImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LJ, null);
        this.link2PkImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LJFF, null);
        this.leadPkImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LJI, null);
        this.pkIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LJIIIIZZ, null);
        this.anchorIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C2584409xn.LJIIIZ, null);
        getDataNode().initWith(reader, C2584409xn.LJIIL);
    }
}
