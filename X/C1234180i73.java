package X;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.musicprovider.dependencies.IMusicExternalServiceKt;
import com.ss.android.ugc.network.observer.NetworkState;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0i73, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1234180i73 implements InterfaceC1234150i70 {
    @Override // X.InterfaceC1234150i70
    public final void LIZ(C1234160i71 requestDetectInterceptor, NetworkState networkState, HashMap detailMap, JSONObject detectLog) {
        Activity currentActivity;
        Intrinsics.checkNotNullParameter(requestDetectInterceptor, "requestDetectInterceptor");
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        Intrinsics.checkNotNullParameter(detailMap, "detailMap");
        Intrinsics.checkNotNullParameter(detectLog, "detectLog");
        if (networkState == NetworkState.NO_NETWORK && requestDetectInterceptor.LIZIZ && (currentActivity = IMusicExternalServiceKt.LIZ().LIZ().getCurrentActivity()) != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(currentActivity, new Runnable() { // from class: X.1Ceo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Context application = IMusicExternalServiceKt.LIZ().LIZIZ().getApplication();
                    InterfaceC2259521DPf interfaceC2259521DPfLIZJ = IMusicExternalServiceKt.LIZ().LIZJ();
                    String string = application.getString(R.string.__res_0x7f11b515);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    interfaceC2259521DPfLIZJ.LIZ(application, string);
                }
            });
        }
        C1234190i74.LIZ.LJFF().LJJII(detectLog);
    }
}
