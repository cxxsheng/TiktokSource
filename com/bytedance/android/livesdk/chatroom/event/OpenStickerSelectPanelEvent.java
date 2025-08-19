package com.bytedance.android.livesdk.chatroom.event;

import X.C1434820nKf;
import X.InterfaceC1418720muh;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenStickerSelectPanelEvent {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final InterfaceC1418720muh LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OpenStickerSelectPanelEvent) {
            return CheckNpe.checkEqual(((OpenStickerSelectPanelEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenStickerSelectPanelEvent:%s,%s,%s,%s", LIZ());
    }

    public final InterfaceC1418720muh getListener() {
        return this.LIZLLL;
    }

    public final String getPanel() {
        return this.LIZ;
    }

    public final String getSelectEffectID() {
        return this.LIZJ;
    }

    public final String getTab() {
        return this.LIZIZ;
    }

    public OpenStickerSelectPanelEvent(String panel, String tab, String selectEffectID, C1434820nKf listener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(selectEffectID, "selectEffectID");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = panel;
        this.LIZIZ = tab;
        this.LIZJ = selectEffectID;
        this.LIZLLL = listener;
    }
}
