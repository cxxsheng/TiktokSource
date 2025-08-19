package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.route_preload.PreloadScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ieT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254900ieT implements InterfaceC1255020ief {
    public final String LIZ;
    public final C1251120iYN LIZIZ;

    @Override // X.InterfaceC1255020ief
    public final Object LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1255020ief
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1255020ief
    public final PreloadScene getScene() {
        if (this.LIZIZ.LJFF()) {
            return PreloadScene.PUSH;
        }
        return PreloadScene.DEEPLINK_EXTERNAL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{scene=");
        sb.append(getScene());
        sb.append(", routeUrl=");
        sb.append(this.LIZ);
        sb.append(", preloadExtraData=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1254900ieT(C1251120iYN launchInfo, String routeUrl) {
        Intrinsics.checkNotNullParameter(routeUrl, "routeUrl");
        Intrinsics.checkNotNullParameter(launchInfo, "launchInfo");
        this.LIZ = routeUrl;
        this.LIZIZ = launchInfo;
    }
}
