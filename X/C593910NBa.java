package X;

import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.util.AsyncKt;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0NBa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593910NBa implements IECLynxCardLifeCycle {
    public final IECLynxCardLifeCycle a;

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRealSuccess() {
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onDestroy() {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onDestroy();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onFirstScreen() {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onFirstScreen();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadStart() {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onLoadStart();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadSuccess() {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onLoadSuccess();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRuntimeReady() {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onRuntimeReady();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onPreCreateView(boolean z) {
        IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
    }

    public C593910NBa(IECLynxCardLifeCycle iECLynxCardLifeCycle) {
        this.a = iECLynxCardLifeCycle;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void createViewDuration(long j) {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.createViewDuration(j);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onCreateKitViewEnd(long j) {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onCreateKitViewEnd(j);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onReceivedError(LynxServiceError lynxServiceError) {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onReceivedError(lynxServiceError);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingSetup(Map<String, ? extends Object> map) {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onTimingSetup(map);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onTimingSetupPref(eCLynxCardPerfSession);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onTimingUpdatePref(eCLynxCardPerfSession);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void useCache(String cache) {
        Intrinsics.checkNotNullParameter(cache, "cache");
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.useCache(cache);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTransDataTime(long j, long j2) {
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onTransDataTime(j, j2);
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadFailed(final ECLynxCardErrorType type, Integer num, final String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        IECLynxCardLifeCycle iECLynxCardLifeCycle = this.a;
        if (iECLynxCardLifeCycle != null) {
            iECLynxCardLifeCycle.onLoadFailed(type, num, str);
        }
        C590410Myy.LIZ.getClass();
        AsyncKt.safeAsync(new Runnable() { // from class: X.0NBT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean z;
                C590410Myy c590410Myy = C590410Myy.LIZ;
                JSONObject jSONObject = new JSONObject();
                ECLynxCardErrorType eCLynxCardErrorType = type;
                String str2 = str;
                jSONObject.put("success", "false");
                Intrinsics.checkNotNullParameter(eCLynxCardErrorType, "<this>");
                if (eCLynxCardErrorType == ECLynxCardErrorType.TIMEOUT) {
                    z = true;
                } else {
                    z = false;
                }
                jSONObject.put("is_timeout", String.valueOf(z));
                if (str2 != null) {
                    jSONObject.put("error_msg", str2);
                }
                c590410Myy.getClass();
                C590410Myy.LIZ("ec_lynx_card_render_result", jSONObject, null, null);
            }
        });
    }
}
