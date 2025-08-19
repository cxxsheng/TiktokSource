package X;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import java.util.List;

/* renamed from: X.0mFr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1393400mFr {
    boolean LIZ();

    void LIZIZ(boolean z);

    void LIZJ(String str, boolean z);

    boolean LIZLLL();

    boolean LJ(String str, boolean z);

    void LJFF(boolean z);

    void LJI(ComposerBeauty composerBeauty, BeautyCategoryGender beautyCategoryGender);

    String LJII(BeautyCategoryGender beautyCategoryGender, String str);

    void LJIIIIZZ(ComposerBeauty composerBeauty, BeautyCategoryGender beautyCategoryGender);

    String LJIIIZ(BeautyCategoryGender beautyCategoryGender);

    String LJIIJ(BeautyCategoryGender beautyCategoryGender, String str);

    void LJIIJJI(boolean z);

    String LJIIL(ComposerBeauty composerBeauty, BeautyCategoryGender beautyCategoryGender);

    String LJIILIIL(BeautyCategoryGender beautyCategoryGender, String str);

    void LJIILJJIL(ComposerBeauty composerBeauty, BeautyCategoryGender beautyCategoryGender);

    float LJIILL(ComposerBeauty composerBeauty, BeautyCategoryGender beautyCategoryGender, String str, float f);

    void LJIILLIIL(ComposerBeauty composerBeauty, BeautyCategoryGender beautyCategoryGender, String str, float f);

    void LJIIZILJ(BeautyCategoryGender beautyCategoryGender, String str);

    String LJIJ(ComposerBeauty composerBeauty, BeautyCategoryGender beautyCategoryGender);

    void LJIJI(ComposerBeauty composerBeauty, BeautyCategoryGender beautyCategoryGender);

    void LJIJJ(ComposerBeauty composerBeauty, BeautyCategoryGender beautyCategoryGender);

    int getDetectFemaleCount();

    List<BeautyCategory> getPanelDataFromLocal();

    void saveDetectFemaleCount(int i);

    void savePanelData2Local(List<BeautyCategory> list);
}
