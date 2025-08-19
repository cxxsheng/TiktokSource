package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.bpea.cert.token.TokenCert;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.15MI, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C15MI {
    @Deprecated(message = "请不要使用该方法，如果需要使用该方法请联系@cassie.wang", replaceWith = @ReplaceWith(expression = "com.bytedance.locallife.host.location.ILifeLocationService.requestLocationPermission", imports = {}))
    void LIZ(Activity activity, TokenCert tokenCert, String str, C20776816Bv c20776816Bv, C15M3 c15m3, String str2);

    C20726815wt LIZIZ();

    boolean LIZJ();

    boolean LIZLLL();

    void LJ();

    boolean LJFF();

    C1908300zeL LJI(TokenCert tokenCert);

    void LJII(FragmentActivity fragmentActivity, Function0 function0, Function0 function02);

    C1908300zeL LJIIIIZZ(TokenCert tokenCert);

    void LJIIIZ(Activity activity, TokenCert tokenCert, Function0<Unit> function0, Function0<Unit> function02);

    Map<String, Object> LJIIJ(Map<String, ? extends Object> map);

    void LJIIJJI(TokenCert tokenCert, C15MW c15mw);

    void LJIIL(Activity activity, String str, InterfaceC20546415Lf interfaceC20546415Lf, String str2);

    void LJIILIIL(Activity activity, TokenCert tokenCert, String str, C20776916Bw c20776916Bw, C15M3 c15m3, String str2, Boolean bool);

    void LJIILJJIL(Activity activity, Function0 function0, C20548515Ma c20548515Ma);

    void LJIILL(TokenCert tokenCert, C20548615Mb c20548615Mb);

    boolean isLocationEnabled();
}
