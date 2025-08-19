package X;

import android.content.Context;
import androidx.fragment.app.DialogFragment;
import com.aweme.im.platform.host.business.push.Scene;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import org.json.JSONObject;

/* renamed from: X.0yYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1866530yYy {
    boolean LIZ();

    void LIZIZ(C0UTZ c0utz, Function2<? super Boolean, ? super C1848410y5k, Unit> function2);

    void LIZJ(String str, String str2, String str3, String str4, HashMap<String, Object> map);

    void LIZLLL(JSONObject jSONObject, Function1 function1);

    void LJ();

    DialogFragment LJFF(String str, PushGuideMessage pushGuideMessage);

    void LJI(String str);

    void LJII();

    void LJIIIIZZ(Function4<? super String, ? super String, ? super String, ? super String, Unit> function4);

    void LJIIIZ(String str, Function1<? super C15EI, Unit> function1);

    void LJIIJ(Context context, C1865950yY2 c1865950yY2, String str);

    void LJIIJJI();

    String LJIIL();

    void LJIILIIL();

    boolean LJIILJJIL();

    void LJIILL(Context context, Scene scene, InterfaceC1848420y5l interfaceC1848420y5l);

    void clearMiPushNotification(Context context, int i);
}
