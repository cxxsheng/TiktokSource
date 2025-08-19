package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.OfflineKevaUtils;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13m3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20150013m3 implements InterfaceC2221041Bpb {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);

    @Override // X.InterfaceC2221041Bpb
    public final String getModule() {
        return "OFFLINE";
    }

    @Override // X.InterfaceC2221041Bpb
    public final File LIZIZ() {
        return new File("/data/data/com.ss.android.ugc.aweme/files/offline_mode_cache");
    }

    @Override // X.InterfaceC2221041Bpb
    public final boolean LIZJ() {
        C20187213s3.LIZJ(false);
        return true;
    }

    @Override // X.InterfaceC2221041Bpb
    public final long LIZ() {
        PthreadTimer pthreadTimer = C20187213s3.LIZ;
        if (!Intrinsics.areEqual(OfflineKevaUtils.LJI(), "") && !OfflineKevaUtils.LJI().equals(AccountProxyService.userService().getCurUserId())) {
            C20187213s3.LIZJ(false);
            String curUserId = AccountProxyService.userService().getCurUserId();
            Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
            OfflineKevaUtils.LJIJI(curUserId);
        }
        return OfflineKevaUtils.LJ();
    }
}
