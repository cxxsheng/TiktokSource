package com.bytedance.android.live.profit.dress.config;

import X.C07WH;
import X.C21198217qj;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class ILinkmicPlayModeStarWishConfigFlexImpl extends FlexModelBase<ILinkmicPlayModeStarWishConfig> implements ILinkmicPlayModeStarWishConfig, C07WH {
    public final long allowListId;
    public final String bannerBgImg;
    public String bannerBgImgAudience;
    public final List<Integer> effectScenes;
    public final boolean globalValid;
    public final String honorRanklistBgImg;
    public final String playModeDetailImg;
    public final String startPlayModeBgImg;

    public ILinkmicPlayModeStarWishConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicPlayModeStarWishConfig.class));
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig
    public long getAllowListId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        return ((Long) dataNode.get(C21198217qj.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig
    public String getBannerBgImg() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        return (String) dataNode.get(C21198217qj.LJI, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig
    public String getBannerBgImgAudience() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        return (String) dataNode.get(C21198217qj.LJII, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig
    public List<Integer> getEffectScenes() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        List<Integer> list = (List) dataNode.get(C21198217qj.LIZIZ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig
    public boolean getGlobalValid() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        return ((Boolean) dataNode.get(C21198217qj.LIZJ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig
    public String getHonorRanklistBgImg() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        return (String) dataNode.get(C21198217qj.LJFF, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig
    public String getPlayModeDetailImg() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        return (String) dataNode.get(C21198217qj.LJIIIIZZ, "");
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig
    public String getStartPlayModeBgImg() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        return (String) dataNode.get(C21198217qj.LJ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicPlayModeStarWishConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        dataNode.initWith(reader, C21198217qj.LJIIIZ);
    }

    @Override // com.bytedance.android.live.profit.dress.config.ILinkmicPlayModeStarWishConfig
    public void setBannerBgImgAudience(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        ILinkmicPlayModeStarWishConfig.Companion.getClass();
        dataNode.set(C21198217qj.LJII, value);
    }
}
