package X;

import android.accounts.Account;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.applog.IBDAccountCallback;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.ILaunchObserver;
import com.bytedance.applog.isolate.DataIsolateKey;
import com.bytedance.bdinstall.Level;
import java.net.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.19jr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public interface InterfaceC21665219jr {
    void LIZ(Context context);

    void LIZIZ(Account account);

    void LIZJ(Context context);

    boolean LIZLLL();

    void LJ(boolean z);

    void LJFF(boolean z);

    Map<String, String> LJI();

    void LJII(JSONObject jSONObject);

    void LJIIIIZZ(String str);

    void LJIIIZ(boolean z);

    boolean LJIIJ();

    void LJIIJJI(boolean z);

    void LJIIL(boolean z);

    void LJIILIIL(Context context, JSONObject jSONObject);

    void LJIILJJIL(boolean z);

    void LJIILL(int i);

    void LJIILLIIL(boolean z);

    C0IC3 LJIIZILJ();

    int LJIJ();

    void LJIJI();

    void LJIJJ(IBDAccountCallback iBDAccountCallback);

    void LJIJJLI(String str, Bundle bundle);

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

    void LJJIJIL(String str);

    void LJJIJL(String str, String str2);

    void LJJIJLIJ(String str, int i);

    void LJJIL(Proxy proxy);

    IBDAccountCallback LJJIZ();

    void LJJJ(boolean z);

    void LJJJI();

    void LJJJIL(boolean z);

    void LJJJJ(String str, Object obj);

    void LJJJJI(String str);

    boolean LJJJJIZL();

    void LJJJJJ();

    void LJJJJJL();

    void LJJJJL(InterfaceC21659719iy interfaceC21659719iy);

    void LJJJJLI();

    AbstractC21666219k1 LJJJJLL();

    void LJJJJZ(String str);

    boolean LJJJJZI();

    void LJJJLIIL(boolean z);

    String LJJJLL();

    void LJJJLZIJ(boolean z);

    void LJJJZ(boolean z);

    void LJJL(boolean z);

    void LJJLI(boolean z, String str);

    void LJJLIIIIJ(boolean z);

    void LJJLIIIJ(boolean z);

    boolean LJJLIIIJILLIZJL();

    void LJJLIIIJJI(long j);

    void LJJLIIIJJIZ(IDataObserver iDataObserver);

    void LJJLIIIJL(boolean z);

    void LJJLIIIJLJLI(InterfaceC21672819l5 interfaceC21672819l5);

    boolean LJJLIIIJLLLLLLLZ();

    Integer LJJLIIJ();

    void LJJLIL(String str, String str2, int i);

    boolean LJJLJ(String str, JSONObject jSONObject);

    void LJJLJLI(boolean z);

    void LJJLL(IDataObserver iDataObserver);

    void LJJZ(InterfaceC21673319lA interfaceC21673319lA);

    void LJJZZI(boolean z);

    boolean LJJZZIII();

    void LJL(HashSet<String> hashSet, int i, int i2);

    void LJLI();

    void LJLIIIL(String str);

    void LJLIIL(InterfaceC21673319lA interfaceC21673319lA);

    void LJLIL();

    void LJLILLLLZI();

    void LJLJI(long j, InterfaceC466510IBa interfaceC466510IBa);

    void LJLJJI(int i);

    <T> T LJLJJL(String str, T t2, Class<T> cls);

    void LJLJJLL(HashMap<String, Object> map);

    void LJLJL(String str);

    String LJLJLJ(Context context, StringBuilder sb, boolean z, Level level);

    void LJLJLLL(C0I9R c0i9r);

    void LJLL();

    void LJLLI(String str);

    boolean LJLLILLLL(String str);

    void LJLLJ(long j);

    String LJLLL();

    InterfaceC21418218l7 LJLLLL();

    String LJLLLLLL(Context context, String str, boolean z, Level level);

    void LJLZ(boolean z);

    C21661919jK LJZ();

    void LJZI(long j, long j2, String str, String str2, String str3, String str4);

    void LJZL(InterfaceC21664519jk interfaceC21664519jk);

    void LL(int i);

    void LLD();

    void LLF(Context context, C21658919iq c21658919iq);

    void LLFF(ILaunchObserver iLaunchObserver);

    InterfaceC466660IBp LLFFF();

    void LLFII(boolean z);

    void LLFZ(InterfaceC21418218l7 interfaceC21418218l7);

    void LLI(String str);

    boolean LLIFFJFJJ();

    void LLII(Context context, Map<String, String> map, boolean z, Level level);

    void LLIIII(int i);

    void LLIIIILZ(InterfaceC21672819l5 interfaceC21672819l5);

    String LLIIIJ();

    void LLIIIL();

    void LLIIIZ();

    void LLIIJI(InterfaceC466680IBr interfaceC466680IBr);

    void LLIIJLIL(boolean z);

    boolean LLIIL();

    void LLIILII(boolean z);

    void LLIILZL(C21659119is c21659119is);

    void LLIIZ(C0IC3 c0ic3);

    void LLIL(InterfaceC21664419jj interfaceC21664419jj);

    void LLILII(String str, Bundle bundle, String str2, String str3, String str4);

    boolean LLILIL();

    void LLILL(DataIsolateKey dataIsolateKey);

    void LLILLIZIL(Map<String, String> map);

    void LLILLJJLI(int i);

    void LLILLL(ILaunchObserver iLaunchObserver);

    void LLILZ(boolean z, long j, InterfaceC466510IBa interfaceC466510IBa);

    void LLILZIL(boolean z);

    void LLILZLL(boolean z);

    boolean LLIZ();

    void LLIZLLLIL(boolean z);

    void LLJ(int i, InterfaceC21673319lA interfaceC21673319lA);

    boolean LLJI();

    void flush();

    String getAbSdkVersion();

    String getAid();

    String getAppId();

    InterfaceC1152100fyf getCommonParams();

    Context getContext();

    String getDid();

    JSONObject getHeader();

    C21658919iq getInitConfig();

    InterfaceC444260HNl getNetClient();

    String getOpenUdid();

    String getSessionId();

    String getSsid();

    String getUserID();

    boolean isNewUser();

    void onActivityPause();

    void onActivityResumed(Activity activity);

    void onEvent(String str);

    void onEvent(String str, String str2);

    void onEvent(String str, String str2, String str3, long j, long j2);

    void onEvent(String str, String str2, String str3, long j, long j2, JSONObject jSONObject);

    void onEventV3(String str);

    void onEventV3(String str, JSONObject jSONObject);

    void onInternalEventV3(String str, JSONObject jSONObject, String str2, String str3, String str4);

    void onMiscEvent(String str, JSONObject jSONObject);

    void setPageName(String str);

    void start();

    void stop();
}
