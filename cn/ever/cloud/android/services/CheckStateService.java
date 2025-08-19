package cn.ever.cloud.android.services;

import cn.ever.cloud.android.entity.ToDelAsset;
import cn.ever.cloud.android.repo.ToDelAssetRepository;
import cn.ever.cloud.network.api.ApiClient;
import cn.ever.cloud.utils.LogHelper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.File;
import java.util.List;
import java.util.Objects;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CheckStateService {
    public static final Companion Companion = new Companion();
    public final ApiClient apiClient;
    public final AssetService assetService;
    public final ToDelAssetRepository toDelAssetRepository;

    public static final class Companion {
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.CheckStateService", f = "CheckStateService.kt", i = {0, 0, 0, 0, 0}, l = {53}, m = "checkTranscodeState", n = {"this", "result", "assetIdsMap", "cloudIdsMap", "otherAssets"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    /* renamed from: cn.ever.cloud.android.services.CheckStateService$checkTranscodeState$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public Object L$4;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CheckStateService.this.checkTranscodeState(this);
        }
    }

    public static final class TranscodeState {
        public final List<ToDelAsset> done;
        public final List<ToDelAsset> failed;
        public final List<ToDelAsset> otherTypeAssets;
        public final List<ToDelAsset> transcoding;

        private Object[] getObjects() {
            return new Object[]{this.done, this.transcoding, this.failed, this.otherTypeAssets};
        }

        public final TranscodeState copy(List<ToDelAsset> done, List<ToDelAsset> transcoding, List<ToDelAsset> failed, List<ToDelAsset> otherTypeAssets) {
            Intrinsics.checkNotNullParameter(done, "done");
            Intrinsics.checkNotNullParameter(transcoding, "transcoding");
            Intrinsics.checkNotNullParameter(failed, "failed");
            Intrinsics.checkNotNullParameter(otherTypeAssets, "otherTypeAssets");
            return new TranscodeState(done, transcoding, failed, otherTypeAssets);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TranscodeState) {
                return CheckNpe.checkEqual(((TranscodeState) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("CheckStateService$TranscodeState:%s,%s,%s,%s", getObjects());
        }

        public final List<ToDelAsset> getDone() {
            return this.done;
        }

        public final List<ToDelAsset> getFailed() {
            return this.failed;
        }

        public final List<ToDelAsset> getOtherTypeAssets() {
            return this.otherTypeAssets;
        }

        public final List<ToDelAsset> getTranscoding() {
            return this.transcoding;
        }

        public TranscodeState(List<ToDelAsset> done, List<ToDelAsset> transcoding, List<ToDelAsset> failed, List<ToDelAsset> otherTypeAssets) {
            Intrinsics.checkNotNullParameter(done, "done");
            Intrinsics.checkNotNullParameter(transcoding, "transcoding");
            Intrinsics.checkNotNullParameter(failed, "failed");
            Intrinsics.checkNotNullParameter(otherTypeAssets, "otherTypeAssets");
            this.done = done;
            this.transcoding = transcoding;
            this.failed = failed;
            this.otherTypeAssets = otherTypeAssets;
        }
    }

    private final void handleResult(TranscodeState transcodeState) {
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TranscodeState: ");
        sb.append(transcodeState);
        logHelper.i("CheckStateService", StringBuilderCache.release(sb));
        if (!transcodeState.getDone().isEmpty()) {
            deleteFiles(transcodeState.getDone());
            this.toDelAssetRepository.delete(transcodeState.getDone());
        }
        if (!transcodeState.getFailed().isEmpty()) {
            deleteFiles(transcodeState.getFailed());
            this.toDelAssetRepository.delete(transcodeState.getFailed());
        }
        if (!transcodeState.getOtherTypeAssets().isEmpty()) {
            deleteFiles(transcodeState.getOtherTypeAssets());
            this.toDelAssetRepository.delete(transcodeState.getOtherTypeAssets());
        }
        transcodeState.getTranscoding().isEmpty();
    }

    private final void deleteFiles(List<ToDelAsset> list) {
        boolean z;
        for (ToDelAsset toDelAsset : list) {
            String path = toDelAsset.getPath();
            if (path != null && path.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                try {
                    boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(toDelAsset.getPath()));
                    LogHelper logHelper = LogHelper.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("delete file:");
                    sb.append(toDelAsset.getPath());
                    sb.append(" success: ");
                    sb.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                    logHelper.i("CheckStateService", StringBuilderCache.release(sb));
                } catch (Exception e) {
                    LogHelper logHelper2 = LogHelper.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("delete occur error: ");
                    sb2.append(e.getMessage());
                    logHelper2.e("CheckStateService", StringBuilderCache.release(sb2));
                }
            } else {
                String uri = toDelAsset.getUri();
                if (uri != null && uri.length() != 0) {
                    try {
                        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(toDelAsset.getUri()));
                        LogHelper logHelper3 = LogHelper.INSTANCE;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("delete file:");
                        sb3.append(toDelAsset.getUri());
                        sb3.append(" success: ");
                        sb3.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete2);
                        logHelper3.i("CheckStateService", StringBuilderCache.release(sb3));
                    } catch (Exception e2) {
                        LogHelper logHelper4 = LogHelper.INSTANCE;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("delete occur error: ");
                        sb4.append(e2.getMessage());
                        logHelper4.e("CheckStateService", StringBuilderCache.release(sb4));
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01e9  */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object checkTranscodeState(kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 784
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.CheckStateService.checkTranscodeState(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public CheckStateService(ApiClient apiClient, AssetService assetService, ToDelAssetRepository toDelAssetRepository) {
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(assetService, "assetService");
        Intrinsics.checkNotNullParameter(toDelAssetRepository, "toDelAssetRepository");
        this.apiClient = apiClient;
        this.assetService = assetService;
        this.toDelAssetRepository = toDelAssetRepository;
    }
}
