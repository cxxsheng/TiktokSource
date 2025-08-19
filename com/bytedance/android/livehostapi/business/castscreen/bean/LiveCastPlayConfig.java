package com.bytedance.android.livehostapi.business.castscreen.bean;

import X.C2265111DeU;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class LiveCastPlayConfig {
    public static final C2265111DeU Companion = new Object() { // from class: X.1DeU
    };
    public Integer continuousPlay;
    public int keepPlayList;
    public int playerType = -1;
    public int uiType = 1;
    public LiveCastDanmakuSetting danmakuSetting = new LiveCastDanmakuSetting();

    public final Integer getContinuousPlay() {
        return this.continuousPlay;
    }

    public final LiveCastDanmakuSetting getDanmakuSetting() {
        return this.danmakuSetting;
    }

    public final int getKeepPlayList() {
        return this.keepPlayList;
    }

    public final int getPlayerType() {
        return this.playerType;
    }

    public final int getUiType() {
        return this.uiType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCastPlayConfig{playerType: ");
        sb.append(this.playerType);
        sb.append(", uiType: ");
        sb.append(this.uiType);
        sb.append(", continuousPlay: ");
        sb.append(this.continuousPlay);
        sb.append(",}");
        return StringBuilderCache.release(sb);
    }

    public final void setContinuousPlay(Integer num) {
        this.continuousPlay = num;
    }

    public final void setKeepPlayList(int i) {
        this.keepPlayList = i;
    }

    public final void setPlayerType(int i) {
        this.playerType = i;
    }

    public final void setUiType(int i) {
        this.uiType = i;
    }

    public final void setDanmakuSetting(LiveCastDanmakuSetting liveCastDanmakuSetting) {
        Intrinsics.checkNotNullParameter(liveCastDanmakuSetting, "<set-?>");
        this.danmakuSetting = liveCastDanmakuSetting;
    }
}
