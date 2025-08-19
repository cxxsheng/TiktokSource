package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.hybrid.data.entity.ECHybridNetworkVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.shopping.api.mall.model.HomePageDTO;
import java.util.List;
import java.util.Map;

/* renamed from: X.0MnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public interface InterfaceC583130MnE {
    void C3(Map<String, ? extends Object> map);

    void LIZ();

    void LIZIZ(int i, List list);

    void LIZJ(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    void LIZLLL(HomePageDTO homePageDTO);

    void LJ(HomePageDTO homePageDTO);

    void LJFF(String str, ECHybridNetworkVO eCHybridNetworkVO, String str2, boolean z, HomePageDTO homePageDTO);

    void LJI(boolean z, boolean z2, boolean z3);

    void LJII(View view, Bundle bundle);

    void LJIIIIZZ(HomePageDTO homePageDTO, ECHybridListVO eCHybridListVO);

    void LJIIIZ(String str);

    void LJIIJ(Configuration configuration, int i, int i2);

    void LJIIJJI(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, View view);

    void Y3(boolean z);

    void bottomTabChange(boolean z);

    void onCreate(Bundle bundle);

    void onDestroy();

    void onDestroyView();

    void onFirstScreen();

    void onStop();

    void onViewCreated(View view, Bundle bundle);

    void topTabChange(boolean z);
}
