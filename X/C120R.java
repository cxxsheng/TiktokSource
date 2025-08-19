package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.120R, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C120R implements C11N4 {
    public final Context a;
    public volatile C120X b;
    public final List<AbstractC1810530x6e> c;

    public final void LIZ() {
        if (this.b != null) {
            return;
        }
        synchronized (C120R.class) {
            if (this.b != null) {
                return;
            }
            if (GameCPManager.getGameCPService() != null) {
                this.b = GameCPManager.getGameCPService().a(this.a);
                this.b.LJJJJLL(this);
            }
        }
    }

    public C120R(Context context) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.a = context;
        arrayList.add(new AbstractC1810530x6e() { // from class: X.120W
            {
                super(this.LIZIZ, "gsdk.subscribeApp");
            }

            @Override // X.AbstractC1810530x6e
            public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LIZIZ.LIZ();
                if (this.LIZIZ.b != null) {
                    this.LIZIZ.b.LJJIIZ(jSONObject);
                    return true;
                }
                return true;
            }
        });
        arrayList.add(new AbstractC1810530x6e() { // from class: X.120V
            {
                super(this.LIZIZ, "gsdk.unsubscribeApp");
            }

            @Override // X.AbstractC1810530x6e
            public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LIZIZ.LIZ();
                if (this.LIZIZ.b != null) {
                    this.LIZIZ.b.LJJZZIII(jSONObject);
                    return true;
                }
                return true;
            }
        });
        arrayList.add(new AbstractC1810530x6e() { // from class: X.120U
            {
                super(this.LIZIZ, "gsdk.downloadApp");
            }

            @Override // X.AbstractC1810530x6e
            public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LIZIZ.LIZ();
                if (this.LIZIZ.b != null) {
                    this.LIZIZ.b.LLIILZL(jSONObject);
                    return true;
                }
                return true;
            }
        });
        arrayList.add(new AbstractC1810530x6e() { // from class: X.120T
            {
                super(this.LIZIZ, "gsdk.cancelDownloadApp");
            }

            @Override // X.AbstractC1810530x6e
            public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LIZIZ.LIZ();
                if (this.LIZIZ.b != null) {
                    this.LIZIZ.b.cancelDownloadApp(jSONObject);
                    return true;
                }
                return true;
            }
        });
        arrayList.add(new AbstractC1810530x6e() { // from class: X.120S
            {
                super(this.LIZIZ, "gsdk.orderApp");
            }

            @Override // X.AbstractC1810530x6e
            public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LIZIZ.LIZ();
                if (this.LIZIZ.b != null) {
                    return this.LIZIZ.b.LJLIL(jSONObject);
                }
                return false;
            }
        });
        arrayList.add(new AbstractC1810530x6e() { // from class: X.120Y
            {
                super(this.LIZIZ, "gsdk.getDownloadList");
            }

            @Override // X.AbstractC1810530x6e
            public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                this.LIZIZ.LIZ();
                if (this.LIZIZ.b != null) {
                    this.LIZIZ.b.LLILLJJLI(jSONObject);
                    return true;
                }
                return true;
            }
        });
        arrayList.add(new AbstractC1810530x6e(this) { // from class: X.120Z
            @Override // X.AbstractC1810530x6e
            public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) {
                return true;
            }

            {
                super(this, "gsdk.preconnect");
            }
        });
        arrayList.add(new AbstractC1810530x6e(this) { // from class: X.11QF
            {
                super(this, "gsdk.getSdkInfo");
            }

            @Override // X.AbstractC1810530x6e
            public final boolean LIZ(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
                GameCenterBase.LJIIIIZZ().getClass();
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.putOpt("host", "gsdkdownload");
                    jSONObject3.putOpt("version", "1.1.6");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gam28", "gsdi", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                jSONObject2.put("data", jSONObject3);
                return true;
            }
        });
    }

    @Override // X.C11N4
    public final void LJ(String str, JSONObject jSONObject) {
        ((BdpHostMethodService) BdpManager.getInst().getService(BdpHostMethodService.class)).dispatchHostEvent(str, jSONObject);
    }
}
