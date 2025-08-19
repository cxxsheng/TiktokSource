package com.bytedance.android.live.revlink.impl.settings.config;

import X.C07WH;
import X.C2387681ISd;
import X.InterfaceC210265179w;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes49.dex */
public class PKSimpleAtmosphereAnimationUrlSerialImpl extends SerializableObjectBase<InterfaceC210265179w> implements InterfaceC210265179w, C07WH {
    public final String giftSendAnim;
    public final String leftStarAnim;
    public final String loseEmojiUrl;
    public final String middleUrl;
    public final String pkInProgressAdditionalTailUrl;
    public final String pkInProgressAdditionalUrl;
    public final String pkInProgressUrl;
    public final String pkRoomOptBarBg;
    public final String pkRoomOptStealTower;
    public final String pkRoomOptTeamTaskGiftSendAnim;
    public final String pkSeasonLeftPng;
    public final String pkSeasonRightPng;
    public final String rightStarAnim;
    public final String teamTaskOpt;
    public final String tieEmojiUrl;
    public final String winEmojiUrl;

    public String getGiftSendAnim() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_team_task_opt_gift_send_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJIILIIL, strRelease);
    }

    public String getLeftStarAnim() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_atmosphere_left_anim_douyin.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJIIIIZZ, strRelease);
    }

    public String getLoseEmojiUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/simple_pk_lose_emoji.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJI, strRelease);
    }

    public String getMiddleUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/simple_pk_progressbar_middle_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LIZIZ, strRelease);
    }

    public String getPkInProgressAdditionalTailUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/simple_pk_progressbar_anim_additional_tail2.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJ, strRelease);
    }

    public String getPkInProgressAdditionalUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/simple_pk_progressbar_anim_additional.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LIZLLL, strRelease);
    }

    public String getPkInProgressUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/simple_pk_progressbar_normal_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LIZJ, strRelease);
    }

    public String getPkRoomOptBarBg() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_pk_room_opt_bar_bg.png");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJIILL, strRelease);
    }

    public String getPkRoomOptStealTower() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_pk_room_opt_steal_tower.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJIILJJIL, strRelease);
    }

    public String getPkRoomOptTeamTaskGiftSendAnim() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_pk_room_opt_team_task_gift_send_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJIILLIIL, strRelease);
    }

    public String getPkSeasonLeftPng() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_pk_season_bg_left.png");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJIIJ, strRelease);
    }

    public String getPkSeasonRightPng() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_pk_season_bg_right.png");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJIIJJI, strRelease);
    }

    public String getRightStarAnim() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_atmosphere_right_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJIIIZ, strRelease);
    }

    public String getTeamTaskOpt() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_team_task_opt_progress.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJIIL, strRelease);
    }

    public String getTieEmojiUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/simple_pk_tie_emoji.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJII, strRelease);
    }

    public String getWinEmojiUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/simple_pk_win_emoji.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210265179w.LLIIIL.getClass();
        return (String) dataNode.get(C2387681ISd.LJFF, strRelease);
    }
}
