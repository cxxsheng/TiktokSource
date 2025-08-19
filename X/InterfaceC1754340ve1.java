package X;

import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.IIMContact;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0ve1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1754340ve1 {
    boolean LIZIZ();

    void LIZJ(boolean z);

    void LIZLLL(String str);

    void LJFF();

    boolean LJI(String str);

    boolean LJII();

    void LJIIIIZZ(FragmentActivity fragmentActivity, IIMContact iIMContact, InterfaceC1754360ve3 interfaceC1754360ve3, Object obj);

    int LJIIIZ();

    void LJIIJ(Function1<? super Boolean, Unit> function1);

    void LJIIJJI(C1836680xmp c1836680xmp);

    void LJIIL();

    void LJIILIIL();

    void LJIILJJIL();

    void LJIILL(FragmentActivity fragmentActivity, IIMContact iIMContact, C1848030y58 c1848030y58, IImShareCallback iImShareCallback);

    void LJIILLIIL(String str, HashMap map, Function1 function1);

    void LJIIZILJ(C1836680xmp c1836680xmp);

    void LJIJ(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra);

    C158B LJIJI();

    void LJIJJ(Object obj);

    void LJIJJLI(List<Message> list);

    void LJIL(Conversation conversation);

    void LJJ(int i, List list);

    void LJJI();

    void LJJIFFI(Message message, C1743890vNA c1743890vNA);

    void LJJII(Message message);

    void LJJIII();

    void removeAllInnerPushByForce();
}
