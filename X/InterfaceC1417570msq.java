package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import com.android.ttcjpaysdk.base.service.IHostApi;
import com.android.ttcjpaysdk.base.service.IPayLifecycle;
import com.android.ttcjpaysdk.base.service.ITTCJPayComponent;
import com.android.ttcjpaysdk.ttcjpayapi.TTCJPayAlipayAuthCallback;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0msq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1417570msq extends AnonymousClass0782 {
    void LJIIIIZZ();

    void LJIIJ(Context context, String str, String str2, String str3, String str4);

    void LJIILJJIL(Context context, String str, String str2, Map map, String str3, Map map2, Map map3, C1417870mtK c1417870mtK);

    void LJIILL(Context context, String str, int i, boolean z, String str2, Uri uri);

    void LJIILLIIL(Context context, Map map, Map map2, String str, int i, String str2, String str3, String str4, String str5, C1418450muG c1418450muG);

    void LJIIZILJ(Context context, String str, String str2, String str3, String str4);

    void LJJIFFI(Context context, JSONObject jSONObject, JSONObject jSONObject2, String str, int i, String str2, C1417860mtJ c1417860mtJ);

    void LJJIIZI(Activity activity, String str, String str2, String str3, String str4, String str5, String str6, InterfaceC1414690moC interfaceC1414690moC);

    C1410980miD LJJIJIIJI();

    void LJJIJIIJIL();

    void LJJIJL(Activity activity, C1414650mo8 c1414650mo8, C1414670moA c1414670moA);

    void LJJIJLIJ(Activity activity, C21168417lv c21168417lv, Map map, Map map2, int i);

    ITTCJPayComponent LJJJI(IPayLifecycle iPayLifecycle, IHostApi iHostApi);

    void LJJJIL(Context context, String str);

    String LJJJJZI();

    void LJJJZ();

    void LJJLIIIIJ(int i, Map map);

    void LJJLIIIJ(Activity activity, C21168417lv c21168417lv, Map map, Map map2, boolean z, boolean z2, JSONObject jSONObject);

    void LJJLIIIJILLIZJL(C21168417lv c21168417lv);

    void LJJLIIIJL(Activity activity, String str, String str2, String str3, C1417580msr c1417580msr);

    void authAlipay(Activity activity, String str, boolean z, TTCJPayAlipayAuthCallback tTCJPayAlipayAuthCallback);

    String getBioType();

    void releaseAll();
}
