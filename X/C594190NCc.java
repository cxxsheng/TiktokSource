package X;

import android.content.Context;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594190NCc implements InterfaceC590720MzT {
    public static final InterfaceC594200NCd LIZ;

    @Override // X.InterfaceC590720MzT
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsKt.arrayListOf("search");
    }

    @Override // X.InterfaceC590720MzT
    public final boolean checkPluginReady() {
        InterfaceC594200NCd interfaceC594200NCd = LIZ;
        if (interfaceC594200NCd != null) {
            return interfaceC594200NCd.checkPluginReady();
        }
        return true;
    }

    static {
        InterfaceC594200NCd iECPluginService;
        new C594190NCc();
        IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
        if (iECHostService != null) {
            iECPluginService = iECHostService.getIECPluginService();
        } else {
            iECPluginService = null;
        }
        LIZ = iECPluginService;
    }

    @Override // X.InterfaceC590720MzT
    public final void LIZ(Context context, Function2<? super String, ? super Boolean, Unit> onSuccess, Function2<? super String, ? super Boolean, Unit> onFail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        InterfaceC594200NCd interfaceC594200NCd = LIZ;
        if (interfaceC594200NCd != null) {
            interfaceC594200NCd.LIZ(context, onSuccess, onFail);
        }
    }
}
