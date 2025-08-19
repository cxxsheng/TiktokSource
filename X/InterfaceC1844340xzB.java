package X;

import android.content.Context;
import android.view.View;
import androidx.appcompat.app.AppCompatDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.IncentiveChatSearchShareFragment;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.invitepanel.adapter.IncentiveGroupSelectListAdapter;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.ui.IncentiveShareView;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.share.command.Schema;
import io.reactivex.Observable;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0xzB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1844340xzB {
    IncentiveShareView LIZ(Context context, String[] strArr, Integer num, Function1 function1);

    boolean LIZIZ(LifecycleOwner lifecycleOwner, FollowUserButton followUserButton, String str, String str2, String str3, Function1 function1);

    boolean LIZJ();

    IncentiveGroupSelectListAdapter LIZLLL(LifecycleOwner lifecycleOwner, Fragment fragment, InterfaceC396580Fa1 interfaceC396580Fa1);

    void LJ();

    Integer LJFF(String str);

    int LJI(String str);

    String LJII(String str);

    void LJIIIIZZ(int i, String str);

    void LJIIIZ(String str, List list, Function1 function1);

    View LJIIJ(Context context, int i, String str, String str2, Integer num);

    String LJIIJJI();

    void LJIIL();

    Observable LJIILIIL(String str, String str2, int i, String str3, String str4, String str5, PitayaTaskInfo pitayaTaskInfo);

    void LJIILJJIL(boolean z, Integer num, String str, String str2, String str3, PitayaTaskInfo pitayaTaskInfo, String str4);

    String LJIILL();

    IncentiveChatSearchShareFragment LJIILLIIL();

    void LJIIZILJ(String str, String str2, String str3, boolean z, String str4, String str5, String str6, Integer num);

    void LJIJ(Context context, int i, C1847420y49 c1847420y49, C1844460xzN c1844460xzN, String str, String str2, String str3, PitayaTaskInfo pitayaTaskInfo, Function0<Unit> function0, Function1<? super Integer, Unit> function1);

    List<String> LJIJI();

    boolean LJIJJ(FollowUserButton followUserButton, String str, String str2, int i, String str3);

    boolean LJIJJLI();

    void LJIL(int i, int i2, Context context);

    Observable LJJ(int i, String str, String str2, String str3);

    Observable<C1844510xzS<C0KA0>> LJJI(String str, String str2, String str3, String str4);

    String LJJIFFI(int i);

    void LJJII(String str, String str2);

    int LJJIII();

    Observable LJJIIJ(String str, boolean z, String str2, String str3, Integer num, String str4, String str5, int i);

    void LJJIIJZLJL(int i, String str, String str2);

    void LJJIIZ(Context context, Schema schema, Function2<? super Boolean, ? super AppCompatDialog, Unit> function2);

    boolean LJJIIZI();

    String getPanelTitle();
}
