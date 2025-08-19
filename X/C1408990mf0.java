package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.verify.api.ZhimaVerifyApi;
import com.bytedance.android.live.core.verify.responbean.CertificationSubmit;
import com.bytedance.android.live.core.verify.utils.IdentityVerifyUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0mf0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1408990mf0 implements C07VH, InterfaceC1417290msO {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1417290msO
    public final void id0(String userId, Activity activity, Bundle bundle, final C1409000mf1 c1409000mf1) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        IdentityVerifyUtil.LJIILJJIL(activity, bundle, null, new InterfaceC1407830md8() { // from class: X.0md7
            @Override // X.InterfaceC1407830md8
            public final Observable<C941030aUE<CertificationSubmit>> onGetZhiMaSubmit(Map<String, String> map) {
                return ((ZhimaVerifyApi) LiveClient.get().getService(ZhimaVerifyApi.class)).getCertificationCommonSubmit(map);
            }
        }, new InterfaceC1408120mdb(c1409000mf1) { // from class: X.0mez
            @Override // X.InterfaceC1408120mdb
            public final void onVerify(boolean z, Map<String, ? extends Object> map) {
            }
        }, "first_withdraw", userId, false);
    }

    @Override // X.InterfaceC1417290msO
    public final void Mc1(Context context, HashMap verifyParams, JSONObject jSONObject, boolean z, final C1417300msP c1417300msP) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(verifyParams, "verifyParams");
        ((IHostVerify) ServiceManager.LJIIJ(IHostVerify.class)).doFaceLive(context, null, verifyParams, jSONObject, z, new InterfaceC1416530mrA() { // from class: X.0msN
            /* JADX WARN: Type inference failed for: r11v0, types: [X.0msM] */
            @Override // X.InterfaceC1416530mrA
            public final void LIZ(C1417240msJ c1417240msJ) {
                int i;
                int i2;
                int i3;
                InterfaceC1417310msQ interfaceC1417310msQ = c1417300msP;
                C1417220msH c1417220msH = c1417240msJ.LIZ;
                if (c1417220msH != null) {
                    i = c1417220msH.LIZ;
                    i2 = c1417220msH.LIZIZ;
                    i3 = c1417220msH.LIZJ;
                } else {
                    i = 0;
                    i2 = 0;
                    i3 = 0;
                }
                C0UQJ c0uqj = new C0UQJ(i, i2, i3);
                int i4 = c1417240msJ.LIZIZ;
                String str = c1417240msJ.LIZJ;
                ?? r11 = new Object(c0uqj, i4, str, c1417240msJ.LIZLLL, c1417240msJ.LJ) { // from class: X.0msM
                    public final C0UQJ LIZ;
                    public final int LIZIZ;
                    public final String LIZJ;
                    public final String LIZLLL;
                    public final JSONObject LJ;

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("RevLiveCertResult(status=");
                        sb.append(this.LIZ);
                        sb.append(", errorCode=");
                        sb.append(this.LIZIZ);
                        sb.append(", errorMsg=");
                        sb.append(this.LIZJ);
                        sb.append(", ticket=");
                        sb.append(this.LIZLLL);
                        sb.append(", extraData=");
                        sb.append(this.LJ);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = c0uqj;
                        this.LIZIZ = i4;
                        this.LIZJ = str;
                        this.LIZLLL = str;
                        this.LJ = jSONObject;
                    }
                };
                if (interfaceC1417310msQ != null) {
                    C1417300msP c1417300msP2 = (C1417300msP) interfaceC1417310msQ;
                    C1418560muR c1418560muR = c1417300msP2.LIZ;
                    boolean z2 = c1417300msP2.LIZIZ;
                    ApiServerException apiServerException = c1417300msP2.LIZJ;
                    PublishSubject publishSubject = c1417300msP2.LIZLLL;
                    if (!c1418560muR.b) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("diamond buy verify result, result=");
                        sb.append(r11.toString());
                        ALogger.i("DiamondBuyVerifyTransformer", StringBuilderCache.release(sb));
                        if (z2) {
                            if (i4 == 0) {
                                c1418560muR.d.put("two_factory_auth_verify_info", apiServerException.getExtra());
                                publishSubject.onNext(1);
                                c1418560muR.LIZIZ("", true);
                            } else {
                                apiServerException.setProcessAndReturn(true);
                                publishSubject.onError(apiServerException);
                                c1418560muR.LIZIZ(str, false);
                            }
                        } else if (i == 1) {
                            c1418560muR.d.put("two_factory_auth_verify_info", apiServerException.getExtra());
                            publishSubject.onNext(1);
                            c1418560muR.LIZIZ("", true);
                        } else {
                            apiServerException.setProcessAndReturn(true);
                            publishSubject.onError(apiServerException);
                            c1418560muR.LIZIZ(str, false);
                        }
                        c1418560muR.b = true;
                    }
                }
            }
        });
    }
}
