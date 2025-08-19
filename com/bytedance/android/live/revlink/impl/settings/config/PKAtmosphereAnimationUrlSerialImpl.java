package com.bytedance.android.live.revlink.impl.settings.config;

import X.C07WH;
import X.C21245117yI;
import X.InterfaceC210264179v;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PKAtmosphereAnimationUrlSerialImpl extends SerializableObjectBase<InterfaceC210264179v> implements InterfaceC210264179v, C07WH {
    public final String bigLoseEmojiUrl;
    public final String bigWinEmojiUrl;
    public final String leftStarAnim;
    public final String middleUrl;
    public final String multiAnchorPkStealTowerEmojiUrl;
    public final String rightStarAnim;
    public final String smallLoseEmojiUrl;
    public final String smallWinEmojiUrl;
    public final String strongToRightUrl;
    public final String weakToRightUrl;

    public String getBigLoseEmojiUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_big_lose_emoji.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210264179v.LLIIIJ.getClass();
        return (String) dataNode.get(C21245117yI.LJI, strRelease);
    }

    public String getBigWinEmojiUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_big_win_emoji.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210264179v.LLIIIJ.getClass();
        return (String) dataNode.get(C21245117yI.LJ, strRelease);
    }

    public String getLeftStarAnim() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_atmosphere_left_anim_douyin.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210264179v.LLIIIJ.getClass();
        return (String) dataNode.get(C21245117yI.LJIIIIZZ, strRelease);
    }

    public String getMiddleUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_progressbar_middle.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210264179v.LLIIIJ.getClass();
        return (String) dataNode.get(C21245117yI.LIZIZ, strRelease);
    }

    public String getMultiAnchorPkStealTowerEmojiUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_atmosphere_steal_tower_rush_emoji.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210264179v.LLIIIJ.getClass();
        return (String) dataNode.get(C21245117yI.LJIIJ, strRelease);
    }

    public String getRightStarAnim() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_atmosphere_right_anim.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210264179v.LLIIIJ.getClass();
        return (String) dataNode.get(C21245117yI.LJIIIZ, strRelease);
    }

    public String getSmallLoseEmojiUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_small_lose_emoji.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210264179v.LLIIIJ.getClass();
        return (String) dataNode.get(C21245117yI.LJII, strRelease);
    }

    public String getSmallWinEmojiUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_small_win_emoji.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210264179v.LLIIIJ.getClass();
        return (String) dataNode.get(C21245117yI.LJFF, strRelease);
    }

    public String getStrongToRightUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_progressbar_anim_strong_to_right.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210264179v.LLIIIJ.getClass();
        return (String) dataNode.get(C21245117yI.LIZLLL, strRelease);
    }

    public String getWeakToRightUrl() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/pk_progressbar_anim_weak_to_right.webp");
        String strRelease = StringBuilderCache.release(sb);
        FlexDataNode dataNode = getDataNode();
        InterfaceC210264179v.LLIIIJ.getClass();
        return (String) dataNode.get(C21245117yI.LIZJ, strRelease);
    }
}
