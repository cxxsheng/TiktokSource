package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21197117qY;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IRolePropConfigFlexImpl extends FlexModelBase<IRolePropConfig> implements IRolePropConfig, C07WH {
    public final long allowListId;
    public final String bloodBarStyleWebp;
    public final List<Integer> effectScenes;
    public final boolean globalValid;
    public final String mvpEmojiDecorationId;
    public String mvpEmojiDecorationImg;
    public final List<Integer> playType;
    public final Map<Long, IPropConfig> playerProp;
    public final Map<Long, IPlayerDecoration> teamPlayerProp;
    public final List<Long> topic;

    public IRolePropConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IRolePropConfig.class));
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public long getAllowListId() {
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        return ((Long) dataNode.get(C21197117qY.LJFF, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public String getBloodBarStyleWebp() {
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        return (String) dataNode.get(C21197117qY.LJIIIZ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public List<Integer> getEffectScenes() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        List<Integer> list = (List) dataNode.get(C21197117qY.LIZLLL, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public boolean getGlobalValid() {
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        return ((Boolean) dataNode.get(C21197117qY.LJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public String getMvpEmojiDecorationId() {
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        return (String) dataNode.get(C21197117qY.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public String getMvpEmojiDecorationImg() {
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        return (String) dataNode.get(C21197117qY.LJIIJ, null);
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public List<Integer> getPlayType() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        List<Integer> list = (List) dataNode.get(C21197117qY.LIZIZ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public Map<Long, IPropConfig> getPlayerProp() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        Map<Long, IPropConfig> map = (Map) dataNode.get(C21197117qY.LJI, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public Map<Long, IPlayerDecoration> getTeamPlayerProp() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        Map<Long, IPlayerDecoration> map = (Map) dataNode.get(C21197117qY.LJII, linkedHashMap);
        if (map == null) {
            return null;
        }
        return map;
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public List<Long> getTopic() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        List<Long> list = (List) dataNode.get(C21197117qY.LIZJ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.profit.dress.config.IRolePropConfig
    public void setMvpEmojiDecorationImg(String str) {
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        dataNode.set(C21197117qY.LJIIJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IRolePropConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IRolePropConfig.Companion.getClass();
        dataNode.initWith(reader, C21197117qY.LJIIJJI);
    }
}
