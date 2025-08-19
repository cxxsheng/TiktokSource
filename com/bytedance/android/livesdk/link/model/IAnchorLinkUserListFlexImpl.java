package com.bytedance.android.livesdk.link.model;

import X.C07WH;
import X.C0ACP;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUserList;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IAnchorLinkUserListFlexImpl extends FlexModelBase<IAnchorLinkUserList> implements IAnchorLinkUserList, C07WH {
    public final IAudioPunishInfo audioPunishInfo;
    public NullableCachedModelProperty<IAudioPunishInfo> audioPunishInfoDelegate;
    public final IBattleStatsMeta battleStatsMeta;
    public NullableCachedModelProperty<IBattleStatsMeta> battleStatsMetaDelegate;
    public final IAnchorLinkUserList.IBizExtra bizExtra;
    public CachedModelProperty<IAnchorLinkUserList.IBizExtra> bizExtraDelegate;
    public final ILinkStatsMeta linkStatsMeta;
    public NullableCachedModelProperty<ILinkStatsMeta> linkStatsMetaDelegate;
    public final List<IAnchorLinkUser> linkUsers;
    public final Map<Long, IRoomLinkerContent> linkerContentMap;
    public final long version;

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUserList
    public IAudioPunishInfo getAudioPunishInfo() {
        return this.audioPunishInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUserList
    public IBattleStatsMeta getBattleStatsMeta() {
        return this.battleStatsMetaDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUserList
    public IAnchorLinkUserList.IBizExtra getBizExtra() {
        return this.bizExtraDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUserList
    public ILinkStatsMeta getLinkStatsMeta() {
        return this.linkStatsMetaDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUserList
    public List<IAnchorLinkUser> getLinkUsers() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkUserList.Companion.getClass();
        return (List) dataNode.get(C0ACP.LIZIZ, arrayList);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUserList
    public Map<Long, IRoomLinkerContent> getLinkerContentMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkUserList.Companion.getClass();
        return (Map) dataNode.get(C0ACP.LJ, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdk.link.model.IAnchorLinkUserList
    public long getVersion() {
        FlexDataNode dataNode = getDataNode();
        IAnchorLinkUserList.Companion.getClass();
        return ((Long) dataNode.get(C0ACP.LJFF, 0L)).longValue();
    }

    public IAnchorLinkUserListFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IAnchorLinkUserList.class));
        IAnchorLinkUserList.Companion.getClass();
        this.battleStatsMetaDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACP.LIZJ, null);
        this.linkStatsMetaDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACP.LIZLLL, null);
        this.bizExtraDelegate = new CachedModelProperty<>(getDataNode(), C0ACP.LJI, null);
        this.audioPunishInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACP.LJII, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IAnchorLinkUserListFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        IAnchorLinkUserList.Companion.getClass();
        this.battleStatsMetaDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACP.LIZJ, null);
        this.linkStatsMetaDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACP.LIZLLL, null);
        this.bizExtraDelegate = new CachedModelProperty<>(getDataNode(), C0ACP.LJI, null);
        this.audioPunishInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C0ACP.LJII, null);
        getDataNode().initWith(reader, C0ACP.LJIIIIZZ);
    }
}
