package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.host.btm.SaasBtmItem;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.0cQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public interface InterfaceC1015660cQb {
    View LIZ(XContextProviderFactory xContextProviderFactory);

    void LIZIZ(Object obj, Map<String, ? extends Object> map, boolean z);

    String LIZJ(String str, Map<String, ? extends Object> map);

    void LIZLLL(String str, String str2, Map<String, ? extends Object> map);

    String LJ(View view, Object obj);

    Map<String, Object> LJFF(Object obj, String str);

    void LJI();

    JSONObject LJII(SaasBtmItem saasBtmItem);

    void LJIIIIZZ(Object obj, String str, boolean z);

    String LJIIIZ(Object obj, String str, Map<String, ? extends Object> map);

    Object LJIIJ();

    void LJIIJJI(Object obj, Map<String, ? extends Object> map);

    String LJIIL();

    Object LJIILIIL();

    Map<String, Object> LJIILJJIL();

    void LJIILL(DitoFragment ditoFragment, Boolean bool, Boolean bool2);

    boolean LJIILLIIL();

    void LJIIZILJ(Object obj, String str, boolean z);

    void LJIJ(Context context, String str, Map<String, String> map, Function1<? super Map<String, String>, Unit> function1);

    boolean LJIJI();

    C1015670cQc LJIJJ(Object obj);

    Map LJIJJLI(int i, String str);

    String LJIL(Object obj);

    JSONObject LJJ(int i, Object obj, boolean z);

    String LJJI(String str, JSONObject jSONObject, XContextProviderFactory xContextProviderFactory, View view);

    boolean LJJIFFI();

    String LJJII(String str, JSONObject jSONObject, XContextProviderFactory xContextProviderFactory);

    void bind(Object obj);

    boolean registerBtmPage(View view, String str, String str2);

    void registerBtmPageOnCreate(Activity activity, String str, String str2);

    void registerBtmPageOnCreate(Fragment fragment, String str, String str2);
}
