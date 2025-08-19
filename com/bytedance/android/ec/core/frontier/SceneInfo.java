package com.bytedance.android.ec.core.frontier;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SceneInfo {
    public final String LIZ;
    public final String LIZIZ;

    public SceneInfo() {
        this(null, null);
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.LIZIZ;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || !(obj instanceof SceneInfo)) {
            return false;
        }
        SceneInfo sceneInfo = (SceneInfo) obj;
        if (Intrinsics.areEqual(this.LIZ, sceneInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, sceneInfo.LIZIZ)) {
            return true;
        }
        return false;
    }

    public SceneInfo(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
