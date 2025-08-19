package X;

import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.ss.android.legoimpl.configservice.EzPermissionGlobalConfigProviderServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KxX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538560KxX implements PermissionOnPermanentDeniedListener {
    public final /* synthetic */ EzPermissionGlobalConfigProviderServiceImpl LIZ;

    public C538560KxX(EzPermissionGlobalConfigProviderServiceImpl ezPermissionGlobalConfigProviderServiceImpl) {
        this.LIZ = ezPermissionGlobalConfigProviderServiceImpl;
    }

    @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
    public final void onPermanentDenied(List<String> list, Continuation<? super Boolean> continuation) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        final EzPermissionGlobalConfigProviderServiceImpl ezPermissionGlobalConfigProviderServiceImpl = this.LIZ;
        TransmitHandler transmitHandler = ezPermissionGlobalConfigProviderServiceImpl.LIZ;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(new Runnable() { // from class: X.0KxY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0L19 c0l19 = ezPermissionGlobalConfigProviderServiceImpl.LIZIZ;
                    if (c0l19 != null) {
                        c0l19.LIZJ();
                    }
                }
            }, 300L);
        }
        Boolean bool = Boolean.FALSE;
        Result.m1866constructorimpl(bool);
        continuation.resumeWith(bool);
    }
}
