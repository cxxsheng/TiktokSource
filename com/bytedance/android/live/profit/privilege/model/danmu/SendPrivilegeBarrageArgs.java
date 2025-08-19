package com.bytedance.android.live.profit.privilege.model.danmu;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class SendPrivilegeBarrageArgs {
    public final String content;
    public final long requiredDiamonds;
    public final String rtfContent;
    public final int style;
    public final String tagsExtra;

    public final String getContent() {
        return this.content;
    }

    public final long getRequiredDiamonds() {
        return this.requiredDiamonds;
    }

    public final String getRtfContent() {
        return this.rtfContent;
    }

    public final int getStyle() {
        return this.style;
    }

    public final String getTagsExtra() {
        return this.tagsExtra;
    }

    public SendPrivilegeBarrageArgs(String content, int i, String str, long j, String str2) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.content = content;
        this.style = i;
        this.rtfContent = str;
        this.requiredDiamonds = j;
        this.tagsExtra = str2;
    }
}
