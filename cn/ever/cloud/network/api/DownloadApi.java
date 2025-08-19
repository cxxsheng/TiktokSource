package cn.ever.cloud.network.api;

import cn.ever.cloud.network.retrofit.NetTypedInput;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public interface DownloadApi {
    Object streamDownload(String str, long j, long j2, Long l, Continuation<? super NetTypedInput> continuation);

    Object streamDownload(String str, long j, Long l, Continuation<? super NetTypedInput> continuation);

    public static final class DefaultImpls {
        public static /* synthetic */ Object streamDownload$default(DownloadApi downloadApi, String str, long j, Long l, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    l = null;
                }
                return downloadApi.streamDownload(str, j, l, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: streamDownload");
        }

        public static /* synthetic */ Object streamDownload$default(DownloadApi downloadApi, String str, long j, long j2, Long l, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    l = null;
                }
                return downloadApi.streamDownload(str, j, j2, l, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: streamDownload");
        }
    }
}
