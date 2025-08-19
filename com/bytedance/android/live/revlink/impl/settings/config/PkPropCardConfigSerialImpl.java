package com.bytedance.android.live.revlink.impl.settings.config;

import X.C07WH;
import X.C17UL;
import X.InterfaceC20911016lV;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PkPropCardConfigSerialImpl extends SerializableObjectBase<InterfaceC20911016lV> implements InterfaceC20911016lV, C07WH {
    public final String allFogUrl;
    public final String borrowBuffUrl;
    public final String fierceBuffUrl;
    public final boolean livePkPropCardEnable;
    public final int livePkPropCardNewGuideCount;
    public final int livePkPropCardThreshold;
    public final String oppositeFogUrl;
    public final String pkPropCardDetailLynxUrl;
    public final String pkPropCardUsingDetailLynxUrl;
    public final Map<Integer, Integer> ratio2TextSizeMap;
    public final String selfFogUrl;

    @Override // X.InterfaceC20911016lV
    public boolean getLivePkPropCardEnable() {
        Boolean bool = Boolean.TRUE;
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return ((Boolean) dataNode.get(C17UL.LIZIZ, bool)).booleanValue();
    }

    @Override // X.InterfaceC20911016lV
    public int getLivePkPropCardNewGuideCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return ((Integer) dataNode.get(C17UL.LIZLLL, 3)).intValue();
    }

    @Override // X.InterfaceC20911016lV
    public int getLivePkPropCardThreshold() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return ((Integer) dataNode.get(C17UL.LIZJ, 299)).intValue();
    }

    public String getPkPropCardDetailLynxUrl() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return (String) dataNode.get(C17UL.LJIIJ, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_pk_hybrid_douyin%2Fpages%2Fprop_card_desc%2Ftemplate.js&type=popup&gravity=bottom&width_percent=100&rate_height=382&radius=8&web_bg_color=%23ffffff");
    }

    public String getPkPropCardUsingDetailLynxUrl() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return (String) dataNode.get(C17UL.LJIIJJI, "sslocal://webcast_lynxview?url=https%3A%2F%2Flf-webcast-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fwebcast%2Fmono%2Flynx%2Frevenue_pk_panel_lynx_douyin%2Fpages%2Fprop_card_detail%2Ftemplate.js?business_type=rev_link&gravity=bottom&type=popup&rate_height=382&radius=8&pull_down_close=1&pull_down_indicator_not_show=1&compat_lynx_foldview=1");
    }

    public String getAllFogUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_prop_card_all_fog_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return (String) dataNode.get(C17UL.LJI, strRelease);
    }

    public String getBorrowBuffUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_prop_card_borrow_buff_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return (String) dataNode.get(C17UL.LJIIIIZZ, strRelease);
    }

    public String getFierceBuffUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_prop_card_fierce_buff_anim2.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return (String) dataNode.get(C17UL.LJII, strRelease);
    }

    public String getOppositeFogUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_prop_card_opposite_fog_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return (String) dataNode.get(C17UL.LJFF, strRelease);
    }

    public String getSelfFogUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_prop_card_self_fog_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return (String) dataNode.get(C17UL.LJ, strRelease);
    }

    public Map<Integer, Integer> getRatio2TextSizeMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(150, 12);
        linkedHashMap.put(300, 14);
        linkedHashMap.put(Integer.valueOf(LivePhotoEditExperiments.DEFAULT), 16);
        linkedHashMap.put(35, 12);
        linkedHashMap.put(65, 14);
        linkedHashMap.put(100, 16);
        FlexDataNode dataNode = getDataNode();
        InterfaceC20911016lV.LLIIIZ.getClass();
        return (Map) dataNode.get(C17UL.LJIIIZ, linkedHashMap);
    }
}
