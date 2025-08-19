package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.applog.IBDAccountCallback;
import com.ss.android.common.AppContext;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.applog.GlobalEventCallback;
import com.ss.android.deviceregister.DeviceCategory;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.19hK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public interface InterfaceC21649519hK {
    void LIZ(Context context);

    void LIZIZ();

    void LIZJ(Context context);

    void LIZLLL(DeviceCategory deviceCategory);

    void LJ(boolean z);

    void LJFF(boolean z);

    void LJI(AppContext appContext);

    void LJII(JSONObject jSONObject);

    void LJIIIIZZ(String str);

    void LJIIIZ(boolean z);

    void LJIIJ(boolean z);

    void LJIIJJI(boolean z);

    void LJIIL(boolean z);

    void LJIILIIL(Context context, JSONObject jSONObject);

    void LJIILJJIL(boolean z);

    void LJIILL(int i);

    void LJIILLIIL(boolean z);

    C0IC3 LJIIZILJ();

    int LJIJ();

    void LJIJI(long j);

    void LJIJJ(IBDAccountCallback iBDAccountCallback);

    AppLog LJIJJLI(Context context);

    void LJIL(String str, String str2);

    void LJJ(boolean z);

    void LJJI(boolean z);

    void LJJIFFI(boolean z);

    void LJJII(List<String> list, boolean z);

    void LJJIII(boolean z);

    void LJJIIJ(boolean z);

    void LJJIIJZLJL(boolean z);

    void LJJIIZ();

    void LJJIIZI(int i);

    void LJJIJ(boolean z);

    void LJJIJIIJI(String str, String str2);

    void LJJIJIIJIL(boolean z);

    void LJJIJIL(boolean z);

    void LJJIJL(Map<String, String> map);

    void LJJIJLIJ(String str, JSONObject jSONObject);

    void LJJIL(int i);

    void LJJIZ(boolean z, boolean z2, boolean z3, boolean z4);

    void LJJJ(InterfaceC1756900vi9 interfaceC1756900vi9);

    void LJJJI(long j);

    void LJJJIL(String str);

    void LJJJJ(int i, int i2);

    JSONObject LJJJJI();

    void LJJJJIZL(InterfaceC1137080faR interfaceC1137080faR);

    void LJJJJJ(InterfaceC21652219hl interfaceC21652219hl);

    void LJJJJJL(InterfaceC21655219iF interfaceC21655219iF);

    String LJJJJL(Context context);

    void LJJJJLI(String str, int i, int i2);

    String LJJJJLL();

    void LJJJJZ(boolean z);

    void LJJJJZI(InterfaceC1270690j3w interfaceC1270690j3w);

    void LJJJLIIL(String str);

    void LJJJLL(String str);

    void LJJJLZIJ();

    void LJJJZ(boolean z);

    void LJJL(GlobalEventCallback globalEventCallback);

    void LJJLI(String str);

    void LJJLIIIIJ(boolean z);

    String LJJLIIIJ();

    void LJJLIIIJILLIZJL();

    int LJJLIIIJJI();

    void LJJLIIIJJIZ(Bundle bundle);

    void LJJLIIIJL(String str);

    void LJJLIIIJLJLI();

    void LJJLIIIJLLLLLLLZ(Context context);

    boolean LJJLIIJ();

    boolean LJJLIL(String str, JSONObject jSONObject);

    long LJJLJ();

    boolean LJJLJLI();

    void LJJLL(String str);

    void LJJZ(InterfaceC21651419hd interfaceC21651419hd);

    void LJJZZI(AppLog.ConfigUpdateListenerEnhanced configUpdateListenerEnhanced);

    void LJJZZIII(InterfaceC21656119iO interfaceC21656119iO);

    void LJL(Context context);

    void LJLI(String str);

    String LJLIIIL();

    void LJLIIL(boolean z);

    boolean LJLIL(String str);

    void LJLILLLLZI(String str, int i, long j);

    String LJLJI();

    String LJLJJI(Context context);

    JSONObject LJLJJL();

    boolean LJLJJLL(String str);

    String LJLJL();

    InterfaceC21652419hn LJLJLJ();

    void LJLJLLL(boolean z);

    void LJLL();

    void LJLLI(Context context, boolean z, C21659019ir c21659019ir);

    void LJLLILLLL(InterfaceC21655219iF interfaceC21655219iF);

    void LJLLJ(Context context, boolean z, long j, InterfaceC466570IBg interfaceC466570IBg);

    void LJLLL();

    void LJLLLL(C0IC6 c0ic6);

    int checkHttpRequestException(Throwable th, String[] strArr);

    void flush();

    InterfaceC1152100fyf getCommonParams();

    String getCurrentSessionId();

    String getInstallId();

    String getServerDeviceId();

    String getSessionKey();

    String getSubChannel();

    String getUserId();

    void onActivityCreate(String str);

    void onAppQuit();

    void onEvent(Context context, String str, String str2, String str3, long j, long j2, boolean z, JSONObject jSONObject);

    void onPause(Context context, String str, int i);

    void onResume(Context context, String str, int i);

    void registerHeaderCustomCallback(InterfaceC21652419hn interfaceC21652419hn);

    void setAbSDKVersion(String str);

    void setAnonymous(boolean z);

    void setPageName(String str);

    void setUserId(long j);
}
