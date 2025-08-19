package com.bytedance.android.live.broadcastgame.opengame.message;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class PreUploadCheckBean {

    @SerializedName("etags")
    public final List<String> eTags;

    private Object[] getObjects() {
        return new Object[]{this.eTags};
    }

    public final PreUploadCheckBean copy(List<String> eTags) {
        Intrinsics.checkNotNullParameter(eTags, "eTags");
        return new PreUploadCheckBean(eTags);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PreUploadCheckBean) {
            return CheckNpe.checkEqual(((PreUploadCheckBean) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PreUploadCheckBean:%s", getObjects());
    }

    public final List<String> getETags() {
        return this.eTags;
    }

    public PreUploadCheckBean(List<String> eTags) {
        Intrinsics.checkNotNullParameter(eTags, "eTags");
        this.eTags = eTags;
    }
}
