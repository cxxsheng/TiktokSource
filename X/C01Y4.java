package X;

import com.lynx.tasm.service.ILynxResourceServiceResponse;
import java.io.File;
import java.io.InputStream;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Y4, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01Y4 implements ILynxResourceServiceResponse {
    public final int LIZ;
    public final String LIZIZ;

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final String getCharset() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final String getDataType() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final String getFilePath() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final String getFrom() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final Object getImage() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final String getOriginFrom() {
        return "";
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final String getSourceType() {
        return "";
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final String getSuccessFetcher() {
        return "";
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final byte[] provideBytes() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final File provideFile() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final InputStream provideInputStream() {
        return null;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final String getErrorInfoString() {
        return this.LIZIZ;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final /* bridge */ /* synthetic */ Boolean getHasBeenPaused() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final /* bridge */ /* synthetic */ Boolean getIsDataTypeEmpty() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final /* bridge */ /* synthetic */ Boolean isCache() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final /* bridge */ /* synthetic */ Boolean isCanceled() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final /* bridge */ /* synthetic */ Boolean isPreloaded() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final /* bridge */ /* synthetic */ Boolean isRequestReused() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse, com.lynx.tasm.provider.ILynxResourceResponseDataInfo
    public final /* bridge */ /* synthetic */ Boolean isSucceed() {
        return Boolean.FALSE;
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Integer getErrorCode() {
        return Integer.valueOf(this.LIZ);
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final Map<String, Long> getPerformanceInfo() {
        return new LinkedHashMap();
    }

    @Override // com.lynx.tasm.service.ILynxResourceServiceResponse
    public final /* bridge */ /* synthetic */ Long getVersion() {
        return 0L;
    }

    public C01Y4(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.LIZ = i;
        this.LIZIZ = errorMessage;
    }
}
