package X;

import android.content.Context;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.11mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19643611mZ implements IGameDownloadListener {
    public final /* synthetic */ JsonObject a;
    public final /* synthetic */ IGameCPService b;
    public final /* synthetic */ C19643711ma c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Ref.IntRef e;

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LLJJ(int i) {
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void R(int i) {
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onUpdate() {
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onCancel() {
        C19643711ma.LJIIJJI(this.c, this.d, this.a, 4, this.e.element, 0, 0, null, 112);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onReady() {
        String strReplace$default;
        String string;
        JsonElement jsonElement = this.a.get("gameId");
        if (jsonElement != null && (string = jsonElement.toString()) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "\"", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        IGameCPService iGameCPService = this.b;
        if (iGameCPService != null && iGameCPService.isRestoreFailed(strReplace$default)) {
            LJJLIIIJJI(new ProgressData(0, "0Kb/s", 0, "0Kb/s", 0, 0L, 0L, 0.0f, "", "0", false));
            onError(0);
        } else {
            C19643711ma.LJIIJJI(this.c, this.d, this.a, 0, this.e.element, 0, 0, null, 112);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onError(int i) {
        C19643711ma.LJIIJJI(this.c, this.d, this.a, 5, this.e.element, 0, i, null, 64);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJIJJ(int i) {
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                break;
            default:
                C19643711ma.LJIIJJI(this.c, this.d, this.a, i, this.e.element, 0, 0, null, 112);
                break;
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIIJ(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        this.c.LJIIL(progressData.getDownloadRedeemText());
        C19643711ma c19643711ma = this.c;
        Context context = this.d;
        JsonObject jsonObject = this.a;
        int i = this.e.element;
        c19643711ma.getClass();
        C19643711ma.LJIIJJI(c19643711ma, context, jsonObject, 2, i, C19643711ma.LJIIIZ(progressData), 0, this.c.a, 32);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJLIIIJJI(ProgressData progressData) {
        Intrinsics.checkNotNullParameter(progressData, "progressData");
        C19643711ma c19643711ma = this.c;
        Context context = this.d;
        JsonObject jsonObject = this.a;
        int i = this.e.element;
        c19643711ma.getClass();
        int iLJIIIZ = C19643711ma.LJIIIZ(progressData);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgress: RegisterGamePromoteDownloadMethod,progressData=");
        sb.append(progressData);
        GameCPLogger.LIZ("registerGamePromoteDownload", StringBuilderCache.release(sb));
        C19643711ma.LJIIJJI(c19643711ma, context, jsonObject, 1, i, iLJIIIZ, 0, null, 96);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void onInstalled(InstalledFinishData installedFinishData) {
        String strReplace$default;
        String string;
        Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
        C19643711ma.LJIIJJI(this.c, this.d, this.a, 6, this.e.element, 0, 0, null, 112);
        JsonElement jsonElement = this.a.get("gameId");
        if (jsonElement != null && (string = jsonElement.toString()) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "\"", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        IGameCPService iGameCPService = this.b;
        if (iGameCPService != null) {
            iGameCPService.unregisterAirCompressListener(strReplace$default);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
    public final void LJJI(String str) {
        String strReplace$default;
        String string;
        JsonElement jsonElement = this.a.get("gameId");
        if (jsonElement != null && (string = jsonElement.toString()) != null) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "\"", "", false, 4, (Object) null);
        } else {
            strReplace$default = null;
        }
        IGameCPService iGameCPService = this.b;
        if (iGameCPService != null && iGameCPService.isSupportAirCompress(str)) {
            LJJLIIIJJI(new ProgressData(99, "0Kb/s", 0, "0Kb/s", 99, 0L, 0L, 0.0f, "", "0", false));
            IGameCPService iGameCPService2 = this.b;
            final C19643711ma c19643711ma = this.c;
            final Context context = this.d;
            final JsonObject jsonObject = this.a;
            final Ref.IntRef intRef = this.e;
            iGameCPService2.registerAirCompressListener(strReplace$default, str, new IAirCompressListener() { // from class: X.11mb
                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void LIZIZ(double d) {
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void onAirCompressFailed() {
                    this.LJJLIIIJJI(new ProgressData(0, "0Kb/s", 0, "0Kb/s", 0, 0L, 0L, 0.0f, "", "0", false));
                    this.onError(0);
                }

                @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                public final void LIZ(int i) {
                    C19643711ma.LJIIJJI(c19643711ma, context, jsonObject, 3, intRef.element, 0, 0, null, 112);
                }
            });
            return;
        }
        C19643711ma.LJIIJJI(this.c, this.d, this.a, 3, this.e.element, 0, 0, null, 112);
    }

    public C19643611mZ(JsonObject jsonObject, IGameCPService iGameCPService, C19643711ma c19643711ma, Context context, Ref.IntRef intRef) {
        this.a = jsonObject;
        this.b = iGameCPService;
        this.c = c19643711ma;
        this.d = context;
        this.e = intRef;
    }
}
