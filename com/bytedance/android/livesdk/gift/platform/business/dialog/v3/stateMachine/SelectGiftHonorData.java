package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class SelectGiftHonorData {
    public final String selectedText;
    public final long showScore;

    private Object[] getObjects() {
        return new Object[]{this.selectedText, Long.valueOf(this.showScore)};
    }

    public final SelectGiftHonorData copy(String selectedText, long j) {
        Intrinsics.checkNotNullParameter(selectedText, "selectedText");
        return new SelectGiftHonorData(selectedText, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SelectGiftHonorData) {
            return CheckNpe.checkEqual(((SelectGiftHonorData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SelectGiftHonorData:%s,%s", getObjects());
    }

    public final String getSelectedText() {
        return this.selectedText;
    }

    public final long getShowScore() {
        return this.showScore;
    }

    public SelectGiftHonorData() {
        this("", 0L);
    }

    public SelectGiftHonorData(String selectedText, long j) {
        Intrinsics.checkNotNullParameter(selectedText, "selectedText");
        this.selectedText = selectedText;
        this.showScore = j;
    }
}
