package X;

import android.content.Context;
import com.ss.android.mannor.api.download.IMannorDownloadHandler;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1IW5, reason: invalid class name */
/* loaded from: classes50.dex */
public final class C1IW5 implements IMannorDownloadHandler {
    public final IJsAppDownloadManager LIZ;

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void LIZLLL() {
        this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void onDestroy() {
        this.LIZ.onDestroy();
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void LIZIZ(JSONObject jSONObject) {
        this.LIZ.LIZIZ(jSONObject);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void cancelDownload(JSONObject jSONObject) {
        this.LIZ.cancelDownload(jSONObject);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void unSubscribe(JSONObject jSONObject) {
        this.LIZ.unSubscribe(jSONObject);
    }

    public C1IW5(IJsAppDownloadManager jsAppDownloadManager) {
        Intrinsics.checkNotNullParameter(jsAppDownloadManager, "jsAppDownloadManager");
        this.LIZ = jsAppDownloadManager;
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void LJ(JSONObject jSONObject, final InterfaceC1565110qio interfaceC1565110qio) {
        this.LIZ.LJ(jSONObject, new C11UZ() { // from class: X.1IW8
            @Override // X.C11UZ
            public final void onFailed() {
                InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                if (interfaceC1565110qio2 != null) {
                    interfaceC1565110qio2.onFailed(0, "empty");
                }
            }

            @Override // X.C11UZ
            public final void onSuccess() {
                InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                if (interfaceC1565110qio2 != null) {
                    interfaceC1565110qio2.onSuccess(null);
                }
            }

            @Override // X.C11UZ
            public final void onRawSuccess(JSONObject jSONObject2) {
                InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                if (interfaceC1565110qio2 != null) {
                    interfaceC1565110qio2.onRawSuccess(jSONObject2);
                }
            }
        });
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void LJFF(JSONObject jSONObject, final InterfaceC1565110qio interfaceC1565110qio) {
        this.LIZ.LJII(jSONObject, new C11UZ() { // from class: X.1IW7
            @Override // X.C11UZ
            public final void onFailed() {
                InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                if (interfaceC1565110qio2 != null) {
                    interfaceC1565110qio2.onFailed(0, "empty");
                }
            }

            @Override // X.C11UZ
            public final void onSuccess() {
                InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                if (interfaceC1565110qio2 != null) {
                    interfaceC1565110qio2.onSuccess(null);
                }
            }

            @Override // X.C11UZ
            public final void onRawSuccess(JSONObject jSONObject2) {
                InterfaceC1565110qio interfaceC1565110qio2 = interfaceC1565110qio;
                if (interfaceC1565110qio2 != null) {
                    interfaceC1565110qio2.onRawSuccess(jSONObject2);
                }
            }
        });
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void download(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.download(context, jSONObject);
    }

    @Override // com.ss.android.mannor.api.download.IMannorDownloadHandler
    public final void subscribe(Context context, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.subscribe(context, jSONObject);
    }
}
