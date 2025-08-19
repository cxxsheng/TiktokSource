package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import kotlin.Deprecated;

/* renamed from: X.0glu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public interface InterfaceC1182630glu {
    void LIZ(int i, boolean z);

    int LIZIZ();

    void LIZJ(SearchResultParam searchResultParam);

    View LIZLLL();

    void LJ(C1182750gm6 c1182750gm6);

    void LJFF(boolean z);

    View LJI();

    Integer getFilterOffsetPanY(View view);

    Fragment getFragment();

    @Deprecated(message = "不要直接获取RV，容器化不支持了")
    RecyclerView getRecyclerView();
}
