package X;

import com.bytedance.forest.model.Response;
import com.lynx.tasm.service.ILynxResourceServiceResponse;
import java.io.File;
import java.io.InputStream;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pp5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530560pp5 implements ILynxResourceServiceResponse {
    public final Response LIZ;

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final String getCharset() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final String getDataType() {
        return this.LIZ.LIZJ();
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final String getFilePath() {
        return this.LIZ.getFilePath();
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final Object getImage() {
        return this.LIZ.LJ();
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Map<String, Long> getPerformanceInfo() {
        return this.LIZ.LIZJ;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final String getSourceType() {
        Response response = this.LIZ;
        return response.getSourceType(response.from);
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final String getSuccessFetcher() {
        return this.LIZ.LJIJI;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final byte[] provideBytes() {
        return this.LIZ.provideBytes();
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final File provideFile() {
        return Response.LJIIIIZZ(this.LIZ);
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final InputStream provideInputStream() {
        return this.LIZ.provideInputStream();
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Integer getErrorCode() {
        return Integer.valueOf(this.LIZ.getErrorInfo().getErrorCode());
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final String getErrorInfoString() {
        return this.LIZ.getErrorInfo().toString();
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final String getFrom() {
        return String.valueOf(this.LIZ.getFrom());
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Boolean getHasBeenPaused() {
        return Boolean.valueOf(this.LIZ.LIZIZ);
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final String getOriginFrom() {
        return String.valueOf(this.LIZ.getOriginFrom());
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Long getVersion() {
        return Long.valueOf(this.LIZ.getVersion());
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Boolean isCache() {
        return Boolean.valueOf(this.LIZ.isCache());
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Boolean isCanceled() {
        return Boolean.valueOf(this.LIZ.LIZ);
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Boolean isPreloaded() {
        return Boolean.valueOf(this.LIZ.LJIIJJI);
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Boolean isRequestReused() {
        return Boolean.valueOf(this.LIZ.LJIIL);
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final Boolean isSucceed() {
        return Boolean.valueOf(this.LIZ.isSucceed());
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Boolean getIsDataTypeEmpty() {
        boolean z;
        String strLIZJ = this.LIZ.LIZJ();
        if (strLIZJ != null && strLIZJ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public C1530560pp5(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.LIZ = response;
    }
}
