package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.sessioncontent.pager.BasicSessionContentUI;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0yQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1861440yQl {
    AbstractC1859050yMu LIZ(String str);

    void LIZIZ();

    List<Integer> LIZJ();

    void LIZLLL();

    boolean LJ(AbstractC1859050yMu abstractC1859050yMu);

    void LJFF();

    void LJI(int i);

    void LJII();

    boolean LJIIIIZZ(SessionInteract sessionInteract);

    InterfaceC1857280yK3 LJIIIZ(String str);

    List<InterfaceC1857280yK3> LJIIJ(String str);

    List<InterfaceC1857400yKF> LJIIJJI(String str);

    int LJIIL(InterfaceC1857280yK3 interfaceC1857280yK3);

    void LJIILIIL();

    boolean LJIILJJIL();

    void LJIILL();

    void LJIILLIIL(C1861980yRd c1861980yRd);

    void LJIIZILJ(long j);

    void LJIJ(AbstractC1859580yNl abstractC1859580yNl);

    boolean LJIJI();

    boolean LJIJJ(long j);

    void LJIJJLI(AbstractC1859050yMu abstractC1859050yMu);

    void LJIL(Fragment fragment, Function1 function1);

    void LJJ(BasicSessionContentUI basicSessionContentUI);

    void LJJI();

    int LJJIFFI(int[] iArr);

    int LJJII(String str);

    C1721260umf LJJIII(InterfaceC1728110uxi interfaceC1728110uxi);

    boolean LJJIIJ();

    void LJJIIJZLJL(int i, int i2);

    void LJJIIZ(Context context, Function1<? super Boolean, Unit> function1);

    void LJJIIZI(C1861980yRd c1861980yRd);

    void LJJIJ(AbstractC1859050yMu abstractC1859050yMu);

    String LJJIJIIJI(int i);

    boolean LJJIJIIJIL(int i);

    void LJJIJIL(int i, int i2);

    void LJJIJL(String str, int i, int i2, int i3, int i4, String str2, Function1<? super Map<String, String>, Unit> function1, Function0<String> function0);

    void LJJIJLIJ();

    void LJJIL(SessionInteract sessionInteract);

    void LJJIZ(AbstractC1861480yQp abstractC1861480yQp);

    Map<Integer, Integer> getImUnreadGroupAndCount();

    int getInteractiveNoticeUnreadCount();

    int getNoticeCountByGroup(int i);

    Map<Integer, Integer> getNoticeUnReadCountInUseArray();

    boolean isMsgTabDowngradeExpOpen();

    void setNoticeUnReadCount(int i, int i2, boolean z);
}
