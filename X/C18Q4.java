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
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18Q4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18Q4 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ XUploadImageMethodParamModel a;
    public final /* synthetic */ LinkedHashMap b;
    public final /* synthetic */ File c;
    public final /* synthetic */ LinkedHashMap d;
    public final /* synthetic */ InterfaceC21322218Pp e;

    public C18Q4(XUploadImageMethodParamModel xUploadImageMethodParamModel, LinkedHashMap linkedHashMap, File file, LinkedHashMap linkedHashMap2, InterfaceC21322218Pp interfaceC21322218Pp) {
        this.a = xUploadImageMethodParamModel;
        this.b = linkedHashMap;
        this.c = file;
        this.d = linkedHashMap2;
        this.e = interfaceC21322218Pp;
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
        C08DH c08dh = new C08DH() { // from class: X.18Pm
            @Override // X.C08DH
            public final void LIZIZ(Integer num, Throwable th) {
                InterfaceC21322218Pp interfaceC21322218Pp = this.LIZ.e;
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                interfaceC21322218Pp.onFailure(0, message);
            }

            @Override // X.C08DH
            public final void LIZ(JSONObject jSONObject, String str, LinkedHashMap<String, String> linkedHashMap, Integer num, boolean z) {
                String strLIZ;
                String str2 = "";
                try {
                    RifleUtils.LIZLLL.getClass();
                    C21285218Bj c21285218Bj = (C21285218Bj) RifleUtils.LIZIZ().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), C21285218Bj.class);
                    C21285318Bk c21285318BkLIZIZ = c21285218Bj.LIZIZ();
                    if (c21285318BkLIZIZ != null && (strLIZ = c21285318BkLIZIZ.LIZ()) != null && strLIZ.length() > 0) {
                        InterfaceC21322218Pp interfaceC21322218Pp = this.LIZ.e;
                        C21322018Pn c21322018Pn = new C21322018Pn();
                        c21322018Pn.LIZ = c21285318BkLIZIZ.LIZIZ();
                        c21322018Pn.LIZIZ = c21285318BkLIZIZ.LIZ();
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
                        c21322018Pn.LIZJ = linkedHashMap2;
                        interfaceC21322218Pp.LIZ(c21322018Pn, "");
                        return;
                    }
                    Integer numLIZ = c21285218Bj.LIZ();
                    if (numLIZ != null && numLIZ.intValue() == -200) {
                        this.LIZ.e.onFailure(2, "upload file too large");
                    } else {
                        this.LIZ.e.onFailure(0, "urlList is empty");
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.xb.XUploadSensitiveImageMethod$handleSensitiveUploadFile$3$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                    InterfaceC21322218Pp interfaceC21322218Pp2 = this.LIZ.e;
                    String message = th.getMessage();
                    if (message != null) {
                        str2 = message;
                    }
                    interfaceC21322218Pp2.onFailure(0, str2);
                    String TAG = C18Q1.c;
                    Intrinsics.checkExpressionValueIsNotNull(TAG, "TAG");
                    C0KZV.LIZIZ(TAG);
                }
            }
        };
        c1518530pVg.getClass();
        C1518530pVg.LIZ(abstractC1518490pVcLIZIZ, c08dh);
    }
}
