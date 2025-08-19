package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.setting.privacy.mateaddpermission.MateAddPermissionSettingManager;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.0Edb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373320Edb extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public C373320Edb(CoroutineExceptionHandler.Key key) {
        super(key);
    }

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        MateAddPermissionSettingManager mateAddPermissionSettingManager = MateAddPermissionSettingManager.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoroutineScope Exception: msg=");
        sb.append(th.getMessage());
        MateAddPermissionSettingManager.LJ(StringBuilderCache.release(sb));
        EnsureManager.ensureNotReachHere(th);
    }
}
