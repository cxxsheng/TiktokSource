package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.anchorv4.containers.page.BaseProductDetailPage;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.headgausee.HeadGaussRecyclerView;

/* renamed from: X.0Cvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC333710Cvu {
    void LIZ(RecyclerView recyclerView, int i);

    void LIZIZ(RecyclerView recyclerView);

    PageFinder LIZJ();

    void LIZLLL(PackResponseDTO packResponseDTO);

    void LJ(BaseProductDetailPage baseProductDetailPage);

    void LJFF(HeadGaussRecyclerView headGaussRecyclerView);

    Object LJI();

    void LJII(boolean z);

    FragmentManager LJIIIIZZ(boolean z);

    void LJIIIZ(boolean z);

    Fragment getFragment();

    void toggleStatusFont(boolean z);
}
