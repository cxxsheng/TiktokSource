package X;

import android.content.Context;
import android.net.Uri;
import android.util.LruCache;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594470NDe implements InterfaceC589320MxD {
    public static final AtomicBoolean b = new AtomicBoolean(false);
    public final int a;

    @Override // X.InterfaceC589320MxD
    public final int LLLLILI() {
        return 1;
    }

    @Override // X.InterfaceC589320MxD
    public final int E() {
        return this.a;
    }

    @Override // X.InterfaceC589320MxD
    public final boolean isAsync() {
        boolean zAreEqual;
        Map mapLIZ = C206600k9.LIZ();
        if (mapLIZ != null) {
            zAreEqual = Intrinsics.areEqual(mapLIZ.get("is_sync"), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        return !zAreEqual;
    }

    @Override // X.InterfaceC589320MxD
    public final void run() {
        Context applicationContext;
        IEShoppingHostService iEShoppingHostService;
        if (b.getAndSet(true)) {
            return;
        }
        try {
            Map mapLIZ = C206600k9.LIZ();
            if (mapLIZ != null && Intrinsics.areEqual(mapLIZ.get("pre_register_service"), Boolean.TRUE) && (iEShoppingHostService = (IEShoppingHostService) ECSdk.INSTANCE.getService(IEShoppingHostService.class)) != null && !iEShoppingHostService.hasRegisterExternalBrowserService()) {
                iEShoppingHostService.registerExternalBrowserService();
            }
            Map mapLIZ2 = C206600k9.LIZ();
            if (mapLIZ2 != null && Intrinsics.areEqual(mapLIZ2.get("pre_init_env"), Boolean.TRUE) && (applicationContext = ECAppInfoService.INSTANCE.getApplicationContext()) != null) {
                LruCache<String, C595590NHm> lruCache = C595630NHq.LIZ;
                Uri EMPTY = Uri.EMPTY;
                Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
                C595630NHq.LIZ(applicationContext, EMPTY);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ma.ini.ann60", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public C594470NDe(int i) {
        this.a = i;
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC589320MxD interfaceC589320MxD) {
        return C589330MxE.LIZ(this, interfaceC589320MxD);
    }
}
