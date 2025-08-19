package X;

import com.bytedance.als.ui.state.UIEvent;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C694830R7e {
    public final boolean LIZ;
    public final UIEvent<Integer> LIZIZ;
    public final UIEvent<Boolean> LIZJ;
    public final UIEvent<Boolean> LIZLLL;
    public final UIEvent<Boolean> LJ;
    public final UIEvent<Boolean> LJFF;
    public final UIEvent<Boolean> LJI;
    public final UIEvent<String> LJII;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C694830R7e) {
            return CheckNpe.checkEqual(((C694830R7e) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecordSettingState:%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public C694830R7e(boolean z, UIEvent<Integer> maxDurationChangeEvent, UIEvent<Boolean> enableVolumeKeyRecordEvent, UIEvent<Boolean> enableClickToTakePhotoEvent, UIEvent<Boolean> enableFrontMirrorEvent, UIEvent<Boolean> enableNetEvent, UIEvent<Boolean> enableMultiCamZoomEvent, UIEvent<String> changeRatioEvent) {
        Intrinsics.checkNotNullParameter(maxDurationChangeEvent, "maxDurationChangeEvent");
        Intrinsics.checkNotNullParameter(enableVolumeKeyRecordEvent, "enableVolumeKeyRecordEvent");
        Intrinsics.checkNotNullParameter(enableClickToTakePhotoEvent, "enableClickToTakePhotoEvent");
        Intrinsics.checkNotNullParameter(enableFrontMirrorEvent, "enableFrontMirrorEvent");
        Intrinsics.checkNotNullParameter(enableNetEvent, "enableNetEvent");
        Intrinsics.checkNotNullParameter(enableMultiCamZoomEvent, "enableMultiCamZoomEvent");
        Intrinsics.checkNotNullParameter(changeRatioEvent, "changeRatioEvent");
        this.LIZ = z;
        this.LIZIZ = maxDurationChangeEvent;
        this.LIZJ = enableVolumeKeyRecordEvent;
        this.LIZLLL = enableClickToTakePhotoEvent;
        this.LJ = enableFrontMirrorEvent;
        this.LJFF = enableNetEvent;
        this.LJI = enableMultiCamZoomEvent;
        this.LJII = changeRatioEvent;
    }

    public static C694830R7e LIZ(C694830R7e c694830R7e, boolean z, UIEvent uIEvent, UIEvent uIEvent2, UIEvent uIEvent3, UIEvent uIEvent4, UIEvent uIEvent5, UIEvent uIEvent6, int i) {
        UIEvent<Boolean> enableClickToTakePhotoEvent;
        UIEvent changeRatioEvent = uIEvent6;
        UIEvent enableMultiCamZoomEvent = uIEvent5;
        UIEvent enableNetEvent = uIEvent4;
        UIEvent enableFrontMirrorEvent = uIEvent3;
        UIEvent enableVolumeKeyRecordEvent = uIEvent2;
        UIEvent maxDurationChangeEvent = uIEvent;
        boolean z2 = z;
        if ((i & 1) != 0) {
            z2 = c694830R7e.LIZ;
        }
        if ((i & 2) != 0) {
            maxDurationChangeEvent = c694830R7e.LIZIZ;
        }
        if ((i & 4) != 0) {
            enableVolumeKeyRecordEvent = c694830R7e.LIZJ;
        }
        if ((i & 8) != 0) {
            enableClickToTakePhotoEvent = c694830R7e.LIZLLL;
        } else {
            enableClickToTakePhotoEvent = null;
        }
        if ((i & 16) != 0) {
            enableFrontMirrorEvent = c694830R7e.LJ;
        }
        if ((i & 32) != 0) {
            enableNetEvent = c694830R7e.LJFF;
        }
        if ((i & 64) != 0) {
            enableMultiCamZoomEvent = c694830R7e.LJI;
        }
        if ((i & 128) != 0) {
            changeRatioEvent = c694830R7e.LJII;
        }
        c694830R7e.getClass();
        Intrinsics.checkNotNullParameter(maxDurationChangeEvent, "maxDurationChangeEvent");
        Intrinsics.checkNotNullParameter(enableVolumeKeyRecordEvent, "enableVolumeKeyRecordEvent");
        Intrinsics.checkNotNullParameter(enableClickToTakePhotoEvent, "enableClickToTakePhotoEvent");
        Intrinsics.checkNotNullParameter(enableFrontMirrorEvent, "enableFrontMirrorEvent");
        Intrinsics.checkNotNullParameter(enableNetEvent, "enableNetEvent");
        Intrinsics.checkNotNullParameter(enableMultiCamZoomEvent, "enableMultiCamZoomEvent");
        Intrinsics.checkNotNullParameter(changeRatioEvent, "changeRatioEvent");
        return new C694830R7e(z2, maxDurationChangeEvent, enableVolumeKeyRecordEvent, enableClickToTakePhotoEvent, enableFrontMirrorEvent, enableNetEvent, enableMultiCamZoomEvent, changeRatioEvent);
    }
}
