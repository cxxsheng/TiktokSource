package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.rifle.utils.RifleUtils;
import com.bytedance.ies.xbridge.model.params.XUploadImageMethodParamModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18Q3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Q3 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ XUploadImageMethodParamModel a;
    public final /* synthetic */ LinkedHashMap b;
    public final /* synthetic */ File c;
    public final /* synthetic */ LinkedHashMap d;
    public final /* synthetic */ InterfaceC21322718Pu e;

    public C18Q3(XUploadImageMethodParamModel xUploadImageMethodParamModel, LinkedHashMap linkedHashMap, File file, LinkedHashMap linkedHashMap2, InterfaceC21322718Pu interfaceC21322718Pu) {
        this.a = xUploadImageMethodParamModel;
        this.b = linkedHashMap;
        this.c = file;
        this.d = linkedHashMap2;
        this.e = interfaceC21322718Pu;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1561650qdE c1561650qdE = new C1561650qdE(this.a.getUrl());
        LinkedHashMap<String, String> headers = this.b;
        Intrinsics.checkNotNullParameter(headers, "headers");
        c1561650qdE.LIZIZ = headers;
        c1561650qdE.LIZJ = true;
        LinkedHashMap<String, File> postFilePart = MapsKt__MapsKt.linkedMapOf(new Pair("file", this.c));
        Intrinsics.checkNotNullParameter(postFilePart, "postFilePart");
        c1561650qdE.LJI = postFilePart;
        LinkedHashMap params = this.d;
        Intrinsics.checkNotNullParameter(params, "params");
        c1561650qdE.LIZLLL = params;
        AbstractC1518490pVc abstractC1518490pVcLIZIZ = c1561650qdE.LIZIZ();
        C1518530pVg c1518530pVg = C1518530pVg.LIZIZ;
        this.a.getUrl();
        C08DH c08dh = new C08DH() { // from class: X.18Pr
            @Override // X.C08DH
            public final void LIZIZ(Integer num, Throwable th) {
                InterfaceC21322718Pu interfaceC21322718Pu = this.LIZ.e;
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                interfaceC21322718Pu.onFailure(message);
            }

            @Override // X.C08DH
            public final void LIZ(JSONObject jSONObject, String str, LinkedHashMap<String, String> linkedHashMap, Integer num, boolean z) {
                List<String> listLIZ;
                try {
                    RifleUtils.LIZLLL.getClass();
                    C409060Fu9 c409060Fu9LIZ = ((C409070FuA) RifleUtils.LIZIZ().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C409070FuA.class)).LIZ();
                    if (c409060Fu9LIZ != null && (listLIZ = c409060Fu9LIZ.LIZ()) != null && (!listLIZ.isEmpty())) {
                        InterfaceC21322718Pu interfaceC21322718Pu = this.LIZ.e;
                        C21322518Ps c21322518Ps = new C21322518Ps();
                        c21322518Ps.LIZ = listLIZ.get(0);
                        c21322518Ps.LIZIZ = c409060Fu9LIZ.toString();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkExpressionValueIsNotNull(itKeys, "body.keys()");
                        while (itKeys.hasNext()) {
                            String key = itKeys.next();
                            Intrinsics.checkExpressionValueIsNotNull(key, "key");
                            Object obj = jSONObject.get(key);
                            Intrinsics.checkExpressionValueIsNotNull(obj, "body.get(key)");
                            linkedHashMap2.put(key, obj);
                        }
                        c21322518Ps.LIZJ = linkedHashMap2;
                        interfaceC21322718Pu.LIZ(c21322518Ps, "");
                        return;
                    }
                    this.LIZ.e.onFailure("urlList is empty");
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.xb.XUploadImageMethod$handleUploadFile$3$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    String TAG = C18Q2.c;
                    Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                    C0KZV.LIZIZ(TAG);
                }
            }
        };
        c1518530pVg.getClass();
        C1518530pVg.LIZ(abstractC1518490pVcLIZIZ, c08dh);
    }
}
