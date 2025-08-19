package X;

import android.content.res.Configuration;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.search.visualsearch.VisualSearchBehavior;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0h5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1194750h5S {
    void LIZ(Fragment fragment, RelativeLayout relativeLayout, ImageView imageView, boolean z);

    void LIZIZ(Function0<Unit> function0);

    void LIZJ(float f);

    void LIZLLL();

    void LJ(VisualSearchBehavior<?> visualSearchBehavior);

    void LJFF(int i);

    void LJI();

    void LJII();

    void detach();

    void onConfigurationChanged(Configuration configuration);

    void onDestroy();
}
