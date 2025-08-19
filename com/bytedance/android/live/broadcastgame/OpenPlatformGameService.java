package com.bytedance.android.live.broadcastgame;

import X.C1464710o6s;
import X.C1464830o74;
import X.C1477260oR7;
import X.InterfaceC1464730o6u;
import X.InterfaceC1464820o73;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.livesdkapi.openplatform.IOpenPlatformGameService;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenPlatformGameService implements IOpenPlatformGameService {
    public static final C1464830o74 Companion = new Object() { // from class: X.0o74
    };
    public static final InterfaceC1464730o6u diComponent;
    public InterfaceC1464820o73 openPlatformService;

    public final InterfaceC1464820o73 getOpenPlatformService() {
        return this.openPlatformService;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0o74] */
    static {
        C1464710o6s c1464710o6sLIZ = C1477260oR7.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1464710o6sLIZ, "create(...)");
        diComponent = c1464710o6sLIZ;
    }

    public OpenPlatformGameService() {
        setOpenPlatformService(((C1464710o6s) diComponent).LIZLLL.get());
    }

    public final void setOpenPlatformService(InterfaceC1464820o73 interfaceC1464820o73) {
        this.openPlatformService = interfaceC1464820o73;
    }

    @Override // com.bytedance.android.livesdkapi.openplatform.IOpenPlatformGameService
    public Dialog openOuterGameFeedback(Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            return interfaceC1464820o73.openOuterGameFeedback(context, z);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.openplatform.IOpenPlatformGameService
    public Disposable openCertificatePage(Context context, Function0<Unit> onCertificate) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onCertificate, "onCertificate");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            return interfaceC1464820o73.openCertificatePage(context, onCertificate);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.openplatform.IOpenPlatformGameService
    public Dialog openOuterGameReport(Context context, String develop, String appId, String appName, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(develop, "develop");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        InterfaceC1464820o73 interfaceC1464820o73 = this.openPlatformService;
        if (interfaceC1464820o73 != null) {
            return interfaceC1464820o73.openOuterGameReport(context, develop, appId, appName, z);
        }
        return null;
    }
}
