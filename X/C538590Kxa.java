package X;

import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.ss.android.legoimpl.configservice.EzPermissionGlobalConfigProviderServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kxa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538590Kxa implements PermissionResultListener {
    public final /* synthetic */ EzPermissionGlobalConfigProviderServiceImpl a;

    public C538590Kxa(EzPermissionGlobalConfigProviderServiceImpl ezPermissionGlobalConfigProviderServiceImpl) {
        this.a = ezPermissionGlobalConfigProviderServiceImpl;
    }

    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
    public final void onResult(boolean z, List<String> list, List<String> list2) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        final EzPermissionGlobalConfigProviderServiceImpl ezPermissionGlobalConfigProviderServiceImpl = this.a;
        TransmitHandler transmitHandler = ezPermissionGlobalConfigProviderServiceImpl.LIZ;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(new Runnable() { // from class: X.0KxZ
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
    }
}
