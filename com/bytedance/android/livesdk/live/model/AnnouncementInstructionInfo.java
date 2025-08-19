package com.bytedance.android.livesdk.live.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class AnnouncementInstructionInfo {
    public final AnnouncementInstructionTitle header;
    public final List<AnnouncementInstructionImage> list;

    public final AnnouncementInstructionTitle getHeader() {
        return this.header;
    }

    public final List<AnnouncementInstructionImage> getList() {
        return this.list;
    }

    public AnnouncementInstructionInfo(AnnouncementInstructionTitle header, List<AnnouncementInstructionImage> list) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(list, "list");
        this.header = header;
        this.list = list;
    }
}
