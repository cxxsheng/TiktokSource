package com.bytedance.android.live.broadcastgame.opengame.message;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UploadFileRsp {

    @SerializedName("etag")
    public final String md5;
    public final String oid;
    public final String uri;

    private Object[] getObjects() {
        return new Object[]{this.md5, this.oid, this.uri};
    }

    public final UploadFileRsp copy(String md5, String oid, String uri) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(oid, "oid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new UploadFileRsp(md5, oid, uri);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof UploadFileRsp) {
            return CheckNpe.checkEqual(((UploadFileRsp) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("UploadFileRsp:%s,%s,%s", getObjects());
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getOid() {
        return this.oid;
    }

    public final String getUri() {
        return this.uri;
    }

    public UploadFileRsp(String md5, String oid, String uri) {
        Intrinsics.checkNotNullParameter(md5, "md5");
        Intrinsics.checkNotNullParameter(oid, "oid");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.md5 = md5;
        this.oid = oid;
        this.uri = uri;
    }
}
