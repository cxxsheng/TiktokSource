package X;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import com.ss.android.common.AppContext;
import com.ss.android.deviceregister.DeviceCategory;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.deviceregister.dtrait.constant.DTraitRiskType;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.19hN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public interface InterfaceC21649819hN {
    void LIZ(Context context);

    void LIZIZ(Account account);

    String LIZJ();

    void LIZLLL(DeviceCategory deviceCategory);

    boolean LJ(boolean z);

    boolean LJFF(Context context, JSONObject jSONObject, boolean z);

    void LJI(AppContext appContext);

    void LJII(String str);

    String LJIIIIZZ();

    String LJIIIZ(Context context);

    void LJIIJ(boolean z);

    void LJIIJJI(Context context, String str);

    void LJIIL();

    void LJIILIIL(String str);

    void LJIILJJIL(String str, Object obj);

    void LJIILL();

    void LJIILLIIL(Context context, String str);

    void LJIIZILJ(boolean z);

    String LJIJ(Context context);

    void LJIJI(String str);

    void LJIJJ(Context context, boolean z);

    void LJIJJLI(Context context, Map map);

    String LJIL(Context context);

    boolean LJJ();

    void LJJI(Context context);

    void LJJIFFI(String str);

    void LJJII(DeviceRegisterManager.OnDeviceConfigUpdateListener onDeviceConfigUpdateListener);

    String LJJIII();

    void LJJIIJ();

    void LJJIIJZLJL(String str);

    String LJJIIZ(Context context);

    void LJJIIZI(JSONObject jSONObject);

    void LJJIJ();

    void LJJIJIIJI(C0I94 c0i94);

    Map<String, String> LJJIJIIJIL(String str, DTraitRiskType dTraitRiskType, int i);

    Map<String, String> LJJIJIL(Context context);

    void LJJIJL(boolean z);

    void LJJIJLIJ(boolean z);

    void LJJIL();

    String LJJIZ(Context context);

    void LJJJ(boolean z, long j, InterfaceC466570IBg interfaceC466570IBg);

    void LJJJI(C0I96 c0i96);

    void LJJJIL(boolean z);

    void LJJJJ(Context context, JSONObject jSONObject);

    boolean LJJJJI(Context context);

    void LJJJJIZL(Bundle bundle);

    void LJJJJJ(int i);

    String LJJJJJL(Context context);

    void LJJJJL(String str);

    void LJJJJLI(String[] strArr, String[] strArr2);

    String LJJJJLL(Context context);

    void LJJJJZ();

    String LJJJJZI();

    int getAppId();

    String getDeviceId();

    String getInstallId();

    String getRequestId();

    String getSubChannel();

    int getVersionCode();

    String getVersionName();

    void init(Context context, boolean z);

    boolean isLocalTest();

    void onPause();

    void onResume();

    void setAnonymous(boolean z);

    void setChannel(String str);
}
