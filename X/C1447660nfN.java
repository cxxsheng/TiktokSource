package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewControllerExtend;
import com.bytedance.android.livesdkapi.room.state.UserState;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nfN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447660nfN implements IStartLivePreviewControllerExtend {
    public final List<InterfaceC1447630nfK> LIZ;

    @Override // X.InterfaceC1447630nfK
    public final void onCreate() {
        for (InterfaceC1447630nfK interfaceC1447630nfK : this.LIZ) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCreate#");
            sb.append(interfaceC1447630nfK.hashCode());
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            interfaceC1447630nfK.onCreate();
        }
    }

    @Override // X.InterfaceC1447630nfK
    public final void onDestroy() {
        for (InterfaceC1447630nfK interfaceC1447630nfK : this.LIZ) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroy#");
            sb.append(interfaceC1447630nfK.hashCode());
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            interfaceC1447630nfK.onDestroy();
        }
    }

    @Override // X.InterfaceC1447630nfK
    public final void onDestroyView() {
        for (InterfaceC1447630nfK interfaceC1447630nfK : this.LIZ) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDestroyView#");
            sb.append(interfaceC1447630nfK.hashCode());
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            interfaceC1447630nfK.onDestroyView();
        }
    }

    @Override // com.bytedance.android.livesdkapi.room.controller.IStartLivePreviewControllerExtend
    public final boolean onRecycler() {
        IStartLivePreviewControllerExtend iStartLivePreviewControllerExtend;
        for (InterfaceC1447630nfK interfaceC1447630nfK : this.LIZ) {
            if ((interfaceC1447630nfK instanceof IStartLivePreviewControllerExtend) && (iStartLivePreviewControllerExtend = (IStartLivePreviewControllerExtend) interfaceC1447630nfK) != null && iStartLivePreviewControllerExtend.onRecycler()) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1447630nfK
    public final void onStart() {
        for (InterfaceC1447630nfK interfaceC1447630nfK : this.LIZ) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStart#");
            sb.append(interfaceC1447630nfK.hashCode());
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            interfaceC1447630nfK.onStart();
        }
    }

    @Override // X.InterfaceC1447630nfK
    public final void onStop() {
        for (InterfaceC1447630nfK interfaceC1447630nfK : this.LIZ) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onStop#");
            sb.append(interfaceC1447630nfK.hashCode());
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            interfaceC1447630nfK.onStop();
        }
    }

    @Override // X.InterfaceC1447630nfK
    public final void onViewCreated() {
        for (InterfaceC1447630nfK interfaceC1447630nfK : this.LIZ) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewCreated#");
            sb.append(interfaceC1447630nfK.hashCode());
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            interfaceC1447630nfK.onViewCreated();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1447660nfN(List<? extends InterfaceC1447630nfK> controllers) {
        Intrinsics.checkNotNullParameter(controllers, "controllers");
        this.LIZ = controllers;
    }

    @Override // X.InterfaceC1447630nfK
    public final void LIZ(C2344331Giy handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        for (InterfaceC1447630nfK interfaceC1447630nfK : this.LIZ) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewHandlerAttached#");
            sb.append(interfaceC1447630nfK.hashCode());
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            interfaceC1447630nfK.LIZ(handler);
        }
    }

    @Override // X.InterfaceC1447630nfK
    public final void LIZIZ(UserState userState) {
        Intrinsics.checkNotNullParameter(userState, "userState");
        for (InterfaceC1447630nfK interfaceC1447630nfK : this.LIZ) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserInfoChanged#");
            sb.append(interfaceC1447630nfK.hashCode());
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            interfaceC1447630nfK.LIZIZ(userState);
        }
    }

    @Override // X.InterfaceC1447630nfK
    public final void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        for (InterfaceC1447630nfK interfaceC1447630nfK : this.LIZ) {
            boolean z = C1560905x6.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onContextAttached#");
            sb.append(interfaceC1447630nfK.hashCode());
            C1560905x6.LIZJ(StringBuilderCache.release(sb));
            interfaceC1447630nfK.onContextAttached(context);
        }
    }
}
