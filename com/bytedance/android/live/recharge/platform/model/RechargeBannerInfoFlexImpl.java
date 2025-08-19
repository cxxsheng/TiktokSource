package com.bytedance.android.live.recharge.platform.model;

import X.C07WH;
import X.C21236017wp;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RechargeBannerInfoFlexImpl extends FlexModelBase<RechargeBannerInfo> implements RechargeBannerInfo, C07WH {
    public final String bannerBgImage;
    public final String bannerBottomDescColor;
    public final String bannerBottomDescText;
    public final String bannerGuideDescIcon;
    public final String bannerIconImage;
    public final long bannerId;
    public final String bannerTopDescColor;
    public final String bannerTopDescText;
    public final int bannerType;
    public final long currentProgress;
    public final String progressBgColor;
    public final String progressIndicatorColor;
    public final String schemeUrl;
    public final boolean screenShield;
    public final long totalProgress;
    public final long validEndTime;

    public RechargeBannerInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(RechargeBannerInfo.class));
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public String getBannerBgImage() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return (String) dataNode.get(C21236017wp.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public String getBannerBottomDescColor() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return (String) dataNode.get(C21236017wp.LJI, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public String getBannerBottomDescText() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return (String) dataNode.get(C21236017wp.LJFF, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public String getBannerGuideDescIcon() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return (String) dataNode.get(C21236017wp.LJIILL, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public String getBannerIconImage() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return (String) dataNode.get(C21236017wp.LJII, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public long getBannerId() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return ((Long) dataNode.get(C21236017wp.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public String getBannerTopDescColor() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return (String) dataNode.get(C21236017wp.LJ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public String getBannerTopDescText() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return (String) dataNode.get(C21236017wp.LIZLLL, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public int getBannerType() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return ((Integer) dataNode.get(C21236017wp.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public long getCurrentProgress() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return ((Long) dataNode.get(C21236017wp.LJIIJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public String getProgressBgColor() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return (String) dataNode.get(C21236017wp.LJIIL, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public String getProgressIndicatorColor() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return (String) dataNode.get(C21236017wp.LJIILIIL, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public String getSchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return (String) dataNode.get(C21236017wp.LJIIIZ, null);
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public boolean getScreenShield() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return ((Boolean) dataNode.get(C21236017wp.LJIILLIIL, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public long getTotalProgress() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return ((Long) dataNode.get(C21236017wp.LJIIJJI, 0L)).longValue();
    }

    @Override // com.bytedance.android.live.recharge.platform.model.RechargeBannerInfo
    public long getValidEndTime() {
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        return ((Long) dataNode.get(C21236017wp.LJIILJJIL, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RechargeBannerInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        RechargeBannerInfo.Companion.getClass();
        dataNode.initWith(reader, C21236017wp.LJIIZILJ);
    }
}
