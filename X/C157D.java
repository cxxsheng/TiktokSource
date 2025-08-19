package X;

import Y.AObjectS519S0100000_41;
import android.content.Context;
import android.content.Intent;
import android.os.Message;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeList;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.MultiNoticeResponse;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Pair;

/* renamed from: X.157D, reason: invalid class name */
/* loaded from: classes37.dex */
public interface C157D {
    void LIZ();

    boolean LIZIZ();

    String LIZJ(int i);

    void LIZLLL();

    C159O LJ(Context context, LifecycleOwner lifecycleOwner);

    String LJFF(String str);

    void LJI(Integer num, String str, int i, int i2, Integer num2);

    void LJII(InterfaceC20462214vJ interfaceC20462214vJ);

    void LJIIIIZZ(Integer num);

    void LJIIIZ();

    void LJIIJ(MultiNoticeResponse multiNoticeResponse);

    void LJIIJJI(Context context, String str);

    boolean LJIIL(String str);

    void LJIILIIL(Context context, int i, int i2, String str, Intent intent);

    void LJIILJJIL(int i, int i2);

    void LJIILL(Message message, NoticeList noticeList);

    C1866960yZf LJIILLIIL();

    boolean LJIIZILJ(int i);

    Set<Integer> LJIJ();

    void LJIJI(int i, int i2);

    boolean LJIJJ();

    int LJIJJLI();

    void LJIL(String str);

    void LJJ(AbstractC1861480yQp abstractC1861480yQp, AObjectS519S0100000_41 aObjectS519S0100000_41);

    void LJJI();

    int LJJIFFI(AbstractC1867550yac abstractC1867550yac);

    void LJJII();

    int LJJIII();

    boolean LJJIIJ();

    int LJJIIJZLJL();

    void LJJIIZ();

    void LJJIIZI();

    String LJJIJ(InterfaceC1857400yKF interfaceC1857400yKF);

    boolean LJJIJIIJI(AbstractC1867550yac abstractC1867550yac);

    void LJJIJIIJIL();

    void LJJIJIL(InterfaceC1863870yUg interfaceC1863870yUg);

    int LJJIJL();

    void LJJIJLIJ(String str, String str2);

    void LJJIL();

    List LJJIZ();

    void LJJJ();

    int LJJJI();

    void LJJJIL();

    void LJJJJ(AbstractC1861480yQp abstractC1861480yQp, AObjectS519S0100000_41 aObjectS519S0100000_41);

    void LJJJJI();

    void LJJJJIZL();

    int LJJJJJ();

    Long LJJJJJL(BaseNotice baseNotice);

    void LJJJJL(int i, int i2);

    boolean LJJJJLI(InterfaceC1862270yS6 interfaceC1862270yS6);

    boolean LJJJJLL();

    int LJJJJZ();

    void LJJJJZI();

    int LJJJLIIL();

    int LJJJLL();

    int LJJJLZIJ();

    int LJJJZ();

    int LJJL();

    void LJJLI();

    void LJJLIIIIJ();

    int LJJLIIIJ(InterfaceC1862270yS6 interfaceC1862270yS6);

    void LJJLIIIJILLIZJL();

    void LJJLIIIJJI();

    Integer LJJLIIIJJIZ(int i);

    void LJJLIIIJL();

    void LJJLIIIJLJLI();

    int LJJLIIIJLLLLLLLZ();

    HashMap<Integer, Integer> LJJLIIJ();

    boolean LJJLIL(int i);

    void LJJLJ(int i, int i2);

    int LJJLJLI();

    C2241801Chz LJJLL(C2241781Chx c2241781Chx);

    void LJJZ();

    C20461114v8 LJJZZI(InterfaceC1862270yS6 interfaceC1862270yS6);

    void LJJZZIII();

    boolean LJL();

    List<Integer> LJLI();

    C159P LJLIIIL(Context context, LifecycleOwner lifecycleOwner);

    void LJLIIL(List list, AObjectS519S0100000_41 aObjectS519S0100000_41);

    void LJLIL(int i, BaseNotice baseNotice);

    Pair LJLILLLLZI(AbstractC1861480yQp abstractC1861480yQp);

    List<Integer> LJLJI();

    void LJLJJI(boolean z, MultiNoticeResponse multiNoticeResponse, List<? extends C205079156k> list);

    void LJLJJL();

    void LJLJJLL();

    boolean LJLJL(AbstractC1861480yQp abstractC1861480yQp, AObjectS519S0100000_41 aObjectS519S0100000_41);

    int LJLJLJ();

    boolean LJLJLLL();

    void LJLL();

    C20461114v8 LJLLI(AbstractC1867550yac abstractC1867550yac);

    boolean LJLLILLLL(AbstractC1859570yNk abstractC1859570yNk);

    int LJLLJ();

    List<Integer> LJLLL();

    int LJLLLL();

    void clear();

    C205126158f getNewsPresenter();

    void onSuccess(int i);

    boolean removeReadAwemeId(int i, String str);

    void setCouldReduceUnreadDotCountAwemeIds(int i, Set<String> set);
}
