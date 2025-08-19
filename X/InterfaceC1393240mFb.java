package X;

import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.dependence.beauty.data.ComposerBeautyBuriedInfoCopy;
import com.ss.android.ugc.aweme.dependence.beauty.utils.SafeMutableLiveData;
import com.ss.android.ugc.aweme.shortvideo.beauty.BeautyMetadata;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategoryGender;
import com.ss.android.ugc.aweme.tools.beauty.manager.BeautyDownloadManager;
import com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetArrayList;
import com.ss.android.ugc.aweme.tools.beauty.manager.LikeSetConcurrentArrayList;
import com.ss.android.ugc.aweme.tools.beauty.service.BeautyFilterConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0mFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public interface InterfaceC1393240mFb {
    boolean LIZ();

    void LIZIZ(boolean z);

    void LIZJ(String str, boolean z);

    boolean LJ(String str, boolean z);

    void LJFF(C1393710mGM c1393710mGM);

    void LJI();

    void LJII(ComposerBeauty composerBeauty, String str, float f);

    void LJIIIIZZ(ComposerBeauty composerBeauty, InterfaceC1394070mGw interfaceC1394070mGw);

    LikeSetArrayList<BeautyComposerInfo> LJIIIZ();

    SafeMutableLiveData<Boolean> LJIIJ();

    void LJIIJJI(ComposerBeauty composerBeauty);

    void LJIIL(ComposerBeauty composerBeauty);

    String LJIILIIL(String str);

    void LJIILJJIL();

    void LJIILL(ComposerBeauty composerBeauty, C1393690mGK c1393690mGK, boolean z);

    C0TM6 LJIILLIIL(boolean z, boolean z2, boolean z3, Function1<? super C0TM6, Unit> function1);

    SafeMutableLiveData<ComposerBeauty> LJIIZILJ();

    void LJIJ(BeautyCategory beautyCategory);

    SafeMutableLiveData<Map<String, Integer>> LJIJI();

    boolean LJIJJ(ComposerBeauty composerBeauty);

    @Deprecated(message = "for mob will be delete")
    C705770RfY LJIJJLI();

    Map<String, LikeSetArrayList<BeautyComposerInfo>> LJIL();

    @Deprecated(message = "for mob will be delete")
    ComposerBeautyBuriedInfoCopy LJJ();

    SafeMutableLiveData<LikeSetConcurrentArrayList<ComposerBeauty>> LJJI();

    C694510R5y<ArrayList<BeautyComposerInfo>> LJJIFFI();

    BeautyDownloadManager LJJII();

    int LJJIII(String str);

    String LJJIIJ(ComposerBeauty composerBeauty);

    List<BeautyCategory> LJJIIJZLJL();

    List<BeautyCategory> LJJIIZ();

    void LJJIIZI(ComposerBeauty composerBeauty);

    void LJJIJ(ComposerBeauty composerBeauty);

    void LJJIJIIJI(String str, InterfaceC1392940mF7 interfaceC1392940mF7);

    boolean LJJIJIIJIL();

    void LJJIJIL(ComposerBeauty composerBeauty);

    String LJJIJL();

    void LJJIJLIJ(C1394050mGu c1394050mGu);

    boolean LJJIL();

    void LJJIZ(InterfaceC1392960mF9 interfaceC1392960mF9);

    List<ComposerBeauty> LJJJ();

    void LJJJI(BeautyCategoryGender beautyCategoryGender);

    void LJJJIL(boolean z);

    void LJJJJ(boolean z, BeautyCategoryGender beautyCategoryGender);

    void LJJJJI(ComposerBeauty composerBeauty);

    BeautyFilterConfig LJJJJIZL();

    float LJJJJJ(ComposerBeauty composerBeauty, String str, float f);

    SafeMutableLiveData<List<BeautyComposerInfo>> LJJJJJL();

    void LJJJJL(ComposerBeauty composerBeauty);

    void LJJJJLI(ComposerBeauty composerBeauty, boolean z);

    String LJJJJLL(ComposerBeauty composerBeauty);

    boolean LJJJJZ(BeautyCategory beautyCategory);

    void LJJJJZI(Function2<? super String, ? super String, int[]> function2);

    BeautyMetadata Sd();

    BeautyCategoryGender getCurGender();

    SafeMutableLiveData<List<BeautyComposerInfo>> getInitComposerNodes();

    void r6();

    void release();
}
