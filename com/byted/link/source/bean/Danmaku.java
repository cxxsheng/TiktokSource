package com.byted.link.source.bean;

import com.byted.cast.common.bean.DanmakuBean;

/* loaded from: classes43.dex */
public class Danmaku extends Cmd {
    public DanmakuBean danmakuSetting;

    public Danmaku(DanmakuBean danmakuBean) {
        super("Danmaku");
        this.danmakuSetting = danmakuBean;
    }
}
