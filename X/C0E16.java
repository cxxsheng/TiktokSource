package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.orderlist.common.freq.OrderFreqControlManager;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0E16, reason: invalid class name */
/* loaded from: classes53.dex */
public interface C0E16 {
    SlcRenderContext LIZ();

    void LIZIZ(int i, boolean z);

    void LIZJ();

    void LIZLLL(String str, C361830E0k c361830E0k);

    void LJ(Map<String, String> map);

    InterfaceC362410E2q LJFF();

    InterfaceC359500DwP LJI();

    C0E1R LJII();

    void LJIIIIZZ(C0E00 c0e00);

    void LJIIIZ(JSONObject jSONObject);

    void LJIIJ(JSONObject jSONObject);

    void LJIIJJI();

    void LJIIL(String str);

    OrderFreqControlManager LJIILIIL();

    void LJIILJJIL();

    void LJIILL(int i);

    void LJIILLIIL(C0E6Y c0e6y);

    void LJIIZILJ(float f);

    void LJIJ(String str, C361890E0q c361890E0q);

    View LJIJI();

    String getCurrentSessionId();

    void quitPage();

    void scrollToTop();
}
