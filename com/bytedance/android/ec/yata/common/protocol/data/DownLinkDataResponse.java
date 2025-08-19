package com.bytedance.android.ec.yata.common.protocol.data;

import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.ALambdaS136S1200000_7;

/* loaded from: classes53.dex */
public final class DownLinkDataResponse extends BaseResponse {
    public static final /* synthetic */ int LJI = 0;

    @SerializedName("is_custom_error")
    public boolean LJ;

    @SerializedName("yata_data")
    public final DownLinkData LJFF;

    public final DownLinkData getYataData() {
        return this.LJFF;
    }

    public DownLinkDataResponse() {
        this(null);
    }

    public int hashCode() {
        return Objects.hash(this.LJFF);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DownLinkDataResponse:%s", this.LJFF);
    }

    public DownLinkDataResponse(DownLinkData downLinkData) {
        this.LJFF = downLinkData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownLinkDataResponse)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((DownLinkDataResponse) obj).LJFF}, new Object[]{this.LJFF});
    }

    public static final class Companion {
        public static DownLinkDataResponse LIZ(String str, List list) {
            DownLinkDataResponse downLinkDataResponse = new DownLinkDataResponse(null);
            downLinkDataResponse.setStatusCode(null);
            downLinkDataResponse.setHeaders(list);
            downLinkDataResponse.LJ = true;
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            ALambdaS136S1200000_7 aLambdaS136S1200000_7 = new ALambdaS136S1200000_7(downLinkDataResponse, list, str, 2);
            yaTaLog.getClass();
            YaTaLog.LIZJ("net-error", aLambdaS136S1200000_7);
            return downLinkDataResponse;
        }
    }
}
