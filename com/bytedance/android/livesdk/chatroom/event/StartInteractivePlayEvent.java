package com.bytedance.android.livesdk.chatroom.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class StartInteractivePlayEvent {
    public final String LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final Integer isAuthorized() {
        return this.LIZJ;
    }

    public final String isCastScreenChecked() {
        return this.LIZ;
    }

    public final String isExplainCardChecked() {
        return this.LIZIZ;
    }

    public StartInteractivePlayEvent(String isCastScreenChecked, String isExplainCardChecked, Integer num, String pageSource, String oeSource) {
        Intrinsics.checkNotNullParameter(isCastScreenChecked, "isCastScreenChecked");
        Intrinsics.checkNotNullParameter(isExplainCardChecked, "isExplainCardChecked");
        Intrinsics.checkNotNullParameter(pageSource, "pageSource");
        Intrinsics.checkNotNullParameter(oeSource, "oeSource");
        this.LIZ = isCastScreenChecked;
        this.LIZIZ = isExplainCardChecked;
        this.LIZJ = num;
        this.LIZLLL = pageSource;
        this.LJ = oeSource;
    }
}
