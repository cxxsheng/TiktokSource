package com.bytedance.alligator.tools.now.camera.api;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public final class MomentAlbumLauncherConfig {
    public static Object[] LIZ() {
        Boolean bool = Boolean.FALSE;
        return new Object[]{null, null, null, bool, bool, bool, null};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MomentAlbumLauncherConfig)) {
            return false;
        }
        obj.getClass();
        return CheckNpe.checkEqual(LIZ(), LIZ());
    }

    public final boolean getCalendarUploadIsRecheck() {
        return false;
    }

    public final boolean getCalendarUploadIsToday() {
        return false;
    }

    public final String getEnterFrom() {
        return null;
    }

    public final String getEnterMethod() {
        return null;
    }

    public final Function1<String, Unit> getOnPhotoSelected() {
        return null;
    }

    public final String getShootWay() {
        return null;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final boolean isCalendarEmpty() {
        return false;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MomentAlbumLauncherConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }
}
