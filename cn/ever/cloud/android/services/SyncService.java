package cn.ever.cloud.android.services;

import androidx.core.view.MotionEventCompat;
import cn.ever.cloud.android.entity.KeyValue;
import cn.ever.cloud.android.remote.SyncRemoteRepo;
import cn.ever.cloud.android.repo.AssetRepository;
import cn.ever.cloud.android.repo.KeyValueRepository;
import cn.ever.cloud.android.repo.UserRepository;
import cn.ever.cloud.utils.DebugUtil;
import cn.ever.cloud.utils.LogHelper;
import cn.ever.cloud.utils.monitor.MonitorKit;
import com.GlobalProxyLancet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SyncService {
    public static final Companion Companion = new Companion();
    public final AlbumService albumService;
    public final AssetRepository assetRepository;
    public final KeyValueRepository kvRepo;
    public final SyncRemoteRepo remoteRepo;
    public final UserRepository userRepository;

    public static final class Companion {
    }

    @DebugMetadata(c = "cn.ever.cloud.android.services.SyncService", f = "SyncService.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {MotionEventCompat.AXIS_GENERIC_10, MotionEventCompat.AXIS_GENERIC_15}, m = "pull", n = {"this", "cursor", "assets", "tags", "this", "cursor", "res", "assets", "tags"}, s = {"L$0", "L$1", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1"})
    /* renamed from: cn.ever.cloud.android.services.SyncService$pull$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int I$0;
        public int I$1;
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SyncService.this.pull(this);
        }
    }

    private final String getCursor() {
        String value;
        KeyValue keyValue = this.kvRepo.getKeyValue("asset_page_token");
        if (keyValue != null && (value = keyValue.getValue()) != null) {
            return value;
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0118 A[Catch: all -> 0x01a3, TryCatch #1 {all -> 0x01a3, blocks: (B:25:0x00fd, B:26:0x0100, B:28:0x0118, B:29:0x0121, B:31:0x013d, B:32:0x0145, B:34:0x014f, B:35:0x0153, B:38:0x0186, B:22:0x009d, B:21:0x009a), top: B:66:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x013d A[Catch: all -> 0x01a3, TryCatch #1 {all -> 0x01a3, blocks: (B:25:0x00fd, B:26:0x0100, B:28:0x0118, B:29:0x0121, B:31:0x013d, B:32:0x0145, B:34:0x014f, B:35:0x0153, B:38:0x0186, B:22:0x009d, B:21:0x009a), top: B:66:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x014f A[Catch: all -> 0x01a3, TryCatch #1 {all -> 0x01a3, blocks: (B:25:0x00fd, B:26:0x0100, B:28:0x0118, B:29:0x0121, B:31:0x013d, B:32:0x0145, B:34:0x014f, B:35:0x0153, B:38:0x0186, B:22:0x009d, B:21:0x009a), top: B:66:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01c7  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v9, types: [cn.ever.cloud.android.services.SyncService] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00f9 -> B:26:0x0100). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object pull(kotlin.coroutines.Continuation<? super kotlin.Unit> r16) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.SyncService.pull(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void monitorSyncError(int i, String str) {
        MonitorKit.INSTANCE.sync("pullError", Integer.valueOf(i), str);
    }

    private final void monitorResult(int i, int i2, int i3) {
        long jServiceEndAndGetDuration;
        try {
            jServiceEndAndGetDuration = MonitorKit.INSTANCE.serviceEndAndGetDuration("pullRequest", "SyncService");
        } catch (Throwable th) {
            LogHelper.INSTANCE.e("SyncService", String.valueOf(th.getMessage()));
            if (DebugUtil.INSTANCE.debug()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            jServiceEndAndGetDuration = -1;
        }
        MonitorKit.INSTANCE.sync("pullRequest", Integer.valueOf(i), Long.valueOf(jServiceEndAndGetDuration), Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public SyncService(AssetRepository assetRepository, AlbumService albumService, SyncRemoteRepo remoteRepo, KeyValueRepository kvRepo, UserRepository userRepository) {
        Intrinsics.checkNotNullParameter(assetRepository, "assetRepository");
        Intrinsics.checkNotNullParameter(albumService, "albumService");
        Intrinsics.checkNotNullParameter(remoteRepo, "remoteRepo");
        Intrinsics.checkNotNullParameter(kvRepo, "kvRepo");
        Intrinsics.checkNotNullParameter(userRepository, "userRepository");
        this.assetRepository = assetRepository;
        this.albumService = albumService;
        this.remoteRepo = remoteRepo;
        this.kvRepo = kvRepo;
        this.userRepository = userRepository;
    }
}
