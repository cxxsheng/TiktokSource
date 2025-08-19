package com.byted.link.source.bean;

import com.byted.cast.common.bean.Resolution;

/* loaded from: classes43.dex */
public class ChangeResolution extends Cmd {
    public Resolution resolution;

    public ChangeResolution(Resolution resolution) {
        super("Resolution");
        this.resolution = resolution;
    }
}
