package com.bytedance.android.live.broadcastgame.opengame.message;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UploadCheckRsp {

    @SerializedName("exist_etags")
    public final Map<String, String> rs;

    private Object[] getObjects() {
        return new Object[]{this.rs};
    }

    public final UploadCheckRsp copy(Map<String, String> rs) {
        Intrinsics.checkNotNullParameter(rs, "rs");
        return new UploadCheckRsp(rs);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadCheckRsp) {
            return CheckNpe.checkEqual(((UploadCheckRsp) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UploadCheckRsp:%s", getObjects());
    }

    public final Map<String, String> getRs() {
        return this.rs;
    }

    public UploadCheckRsp(Map<String, String> rs) {
        Intrinsics.checkNotNullParameter(rs, "rs");
        this.rs = rs;
    }
}
