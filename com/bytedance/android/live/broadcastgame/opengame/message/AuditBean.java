package com.bytedance.android.live.broadcastgame.opengame.message;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class AuditBean {

    @SerializedName("md5")
    public final String md5;

    @SerializedName("oid")
    public final String oid;

    @SerializedName("repeat")
    public final int repeat;

    private Object[] getObjects() {
        return new Object[]{this.md5, this.oid, Integer.valueOf(this.repeat)};
    }

    public final AuditBean copy(String md5, String oid, int i) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(oid, "oid");
        return new AuditBean(md5, oid, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AuditBean) {
            return CheckNpe.checkEqual(((AuditBean) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AuditBean:%s,%s,%s", getObjects());
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getOid() {
        return this.oid;
    }

    public final int getRepeat() {
        return this.repeat;
    }

    public AuditBean(String md5, String oid, int i) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(oid, "oid");
        this.md5 = md5;
        this.oid = oid;
        this.repeat = i;
    }
}
