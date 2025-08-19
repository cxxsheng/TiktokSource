package X;

import android.content.Context;
import android.text.Editable;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupDesEditDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEnterLimitFragment;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupNameEditBottomDialog;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0vWe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public interface InterfaceC1749770vWe {
    void LIZ(FragmentManager fragmentManager, String str);

    void LIZIZ(Context context, String str, String str2, String str3);

    void LIZJ(Context context, String str, String str2, boolean z);

    void LIZLLL(String str, String str2);

    String LJ();

    void LJFF(FragmentActivity fragmentActivity, Conversation conversation);

    void LJI(Conversation conversation, Context context);

    void LJII(Context context, String str);

    GroupDesEditDialog LJIIIIZZ(String str);

    boolean LJIIIZ(FragmentActivity fragmentActivity);

    String LJIIJ();

    String LJIIJJI(int i, String str, String str2);

    void LJIIL(FragmentActivity fragmentActivity, String str, Map<String, String> map);

    void LJIILIIL(Context context, String str);

    void LJIILJJIL(Context context, String str, String str2, String str3);

    String LJIILL(int i, Editable editable, boolean z);

    void LJIILLIIL(FragmentActivity fragmentActivity, String str);

    GroupEnterLimitFragment LJIIZILJ(Function1 function1, InterfaceC398820Fdd interfaceC398820Fdd, FragmentActivity fragmentActivity);

    GroupNameEditBottomDialog LJIJ(String str, String str2);

    void LJIJI(FragmentActivity fragmentActivity, String str, String str2);

    void LJIJJ(FragmentActivity fragmentActivity, FragmentManager fragmentManager, String str, Function2 function2);

    InterfaceC398910Fdm<?> LJIJJLI(String str);

    String LJIL();

    void LJJ(Context context, String str, String str2, String str3);

    String LJJI();
}
