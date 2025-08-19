package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.bytedance.webx.seclink.request.SecLinkVerifyApi;
import java.nio.charset.Charset;
import java.util.ArrayList;
import org.json.JSONObject;

/* renamed from: X.0j9V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1274140j9V implements InterfaceC1274130j9U {
    @Override // X.InterfaceC1274130j9U
    public final String LIZIZ(String str, JSONObject jSONObject) {
        if (!TextUtils.isEmpty(str)) {
            SecLinkVerifyApi secLinkVerifyApi = (SecLinkVerifyApi) RetrofitUtils.createSsService(C1571500qt7.LIZJ().LJFF(), SecLinkVerifyApi.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Header("Content-Type", "application/json"));
            return secLinkVerifyApi.executePost(str, new TypedByteArray(null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(Charset.forName("UTF-8")), new String[0]), arrayList).execute().body();
        }
        return "";
    }

    @Override // X.InterfaceC1274130j9U
    public final void LIZ(String str, JSONObject jSONObject, final C1571560qtD c1571560qtD) {
        SecLinkVerifyApi secLinkVerifyApi = (SecLinkVerifyApi) RetrofitUtils.createSsService(C1571500qt7.LIZJ().LJFF(), SecLinkVerifyApi.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Header("Content-Type", "application/json"));
        secLinkVerifyApi.executePost(str, new TypedByteArray(null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject).getBytes(Charset.forName("UTF-8")), new String[0]), arrayList).enqueue(new Callback<String>() { // from class: X.0j9S
            @Override // com.bytedance.retrofit2.Callback
            public final void onFailure(Call<String> call, Throwable th) {
                String message;
                InterfaceC1274120j9T interfaceC1274120j9T = c1571560qtD;
                if (interfaceC1274120j9T != null) {
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = "";
                    }
                    ((C1571560qtD) interfaceC1274120j9T).LIZ(message);
                }
            }

            @Override // com.bytedance.retrofit2.Callback
            public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
                String strBody;
                InterfaceC1274120j9T interfaceC1274120j9T = c1571560qtD;
                if (interfaceC1274120j9T != null) {
                    if (ssResponse != null) {
                        strBody = ssResponse.body();
                    } else {
                        strBody = "";
                    }
                    ((C1571560qtD) interfaceC1274120j9T).LIZIZ(strBody);
                }
            }
        });
    }
}
