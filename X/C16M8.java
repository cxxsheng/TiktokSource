package X;

import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.dito.core.DitoFragment;
import java.util.HashMap;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* renamed from: X.16M8, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16M8 {
    void LIZ(Fragment fragment, FrameLayout frameLayout, HashMap<String, String> map);

    boolean LIZIZ();

    void LIZJ(int i);

    void LIZLLL(FragmentActivity fragmentActivity, Window window);

    void LJ(FragmentActivity fragmentActivity, Window window);

    void LJFF();

    void LJI(FragmentActivity fragmentActivity, Window window);

    long LJII();

    void LJIIIIZZ(FragmentActivity fragmentActivity, Window window);

    void LJIIIZ(DitoFragment ditoFragment, FrameLayout frameLayout, C1916950zsI c1916950zsI);

    Boolean LJIIJ();

    void LJIIJJI();

    void LJIIL(FrameLayout frameLayout, Fragment fragment);

    boolean LJIILIIL();

    void LJIILJJIL(FragmentActivity fragmentActivity, String str, boolean z, HashMap map, Function0 function0);

    JSONObject getCurrentRoomInfo(FragmentActivity fragmentActivity);

    Integer getFloatWindowBottomMargin();

    boolean isFloatWindowShowing();

    void setFloatWindowBottomMargin(int i);
}
