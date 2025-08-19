package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.aweme.im.platform.host.business.relation.wrapper.RelationRPServiceProxyKt$wrap$1;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveChatSearchShareFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0y4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1847830y4o {
    Boolean LIZ(AbstractC2246591Cpi abstractC2246591Cpi);

    void LIZIZ(String str, List list);

    void LIZJ();

    void LJFF(RecyclerView.ViewHolder viewHolder);

    boolean LJI();

    boolean LJII(InterfaceC1844670xzi interfaceC1844670xzi);

    void LJIIIIZZ(String str, String str2, String str3, String str4);

    boolean LJIIIZ(Aweme aweme);

    boolean LJIIJ();

    void LJIIJJI(String str, Function1<? super Boolean, Unit> function1);

    int LJIIL();

    boolean LJIILIIL(int i);

    boolean LJIILJJIL();

    void LJIILL(String str, String str2, Map<String, String> map);

    int LJIILLIIL(User user);

    boolean LJIIZILJ(Aweme aweme);

    void LJIJ();

    boolean LJIJI();

    void LJIJJ();

    void LJIJJLI();

    void LJIL();

    void LJJ();

    String LJJI(InterfaceC375520Eh9 interfaceC375520Eh9, boolean z, boolean z2, boolean z3);

    void LJJIFFI();

    void LJJII();

    void LJJIII();

    void LJJIIJ();

    void LJJIIJZLJL();

    void LJJIIZ();

    String LJJIIZI();

    void LJJIJ();

    void LJJIJIIJI();

    void LJJIJIIJIL();

    void LJJIJIL();

    void LJJIJL();

    void LJJIJLIJ();

    void LJJIL();

    C19327410cf LJJIZ(int i, boolean z, boolean z2);

    void LJJJ();

    void LJJJI();

    void LJJJIL();

    boolean LJJJJ(Integer num);

    void LJJJJI(int i, C19326410cV c19326410cV, Message message, String str);

    String LJJJJIZL();

    C19327510cg LJJJJJ(Context context, InterfaceC2248001Crz interfaceC2248001Crz);

    int LJJJJJL(boolean z);

    void LJJJJL(int i, String str);

    C19326210cT LJJJJLI(Context context, Function0 function0);

    void LJJJJLL();

    void LJJJJZ();

    void LJJJJZI();

    void LJJJLIIL(String str);

    EnterF2fParams LJJJLL(String str, String str2, HashMap map);

    void LJJJLZIJ();

    void LJJJZ();

    void LJJL();

    void LJJLI();

    void LJJLIIIIJ();

    void LJJLIIIJ();

    void LJJLIIIJILLIZJL(Function3<? super String, ? super String, ? super Integer, Unit> function3);

    void LJJLIIIJJI();

    void LJJLIIIJJIZ(String str);

    void LJJLIIIJL();

    void LJJLIIIJLJLI();

    void LJJLIIIJLLLLLLLZ();

    void LJJLIIJ();

    RecyclerView.ViewHolder LJJLIL(ViewGroup viewGroup, String str, boolean z, Function0<Unit> function0);

    C19326210cT LJJLJ(IncentiveChatSearchShareFragment incentiveChatSearchShareFragment, String str, String str2);

    void LJJLJLI();

    void LJJLL();

    AbstractC2246591Cpi LJJZ(Context context, InterfaceC1847900y4v interfaceC1847900y4v);

    void LJJZZI();

    String getUniqueKey();

    RelationRPServiceProxyKt$wrap$1 rpService();
}
