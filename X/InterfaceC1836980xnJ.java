package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.im.core.model.IMError;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.group.impl.business.join.dialog.CommandEnterGroupDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupInviteContent;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0xnJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1836980xnJ {
    void LIZ(C1836970xnI c1836970xnI);

    boolean LIZIZ(String str, List<String> list, Integer num, Function3<? super List<String>, ? super List<String>, ? super IMError, Unit> function3);

    void LIZJ(Context context, int i, String str, Map<String, String> map, Bundle bundle, Consumer<Boolean> consumer);

    void LIZLLL(FragmentActivity fragmentActivity, String str, List list, BottomSheetDialog bottomSheetDialog, Map map, String str2, Function1 function1, int i);

    void LJ(Context context, String str, Function1<? super Boolean, Unit> function1);

    void LJFF(List list, int i, int i2);

    void LJI(FragmentManager fragmentManager, C1836610xmi c1836610xmi);

    CommandEnterGroupDialog LJII(FragmentManager fragmentManager, C1837050xnQ c1837050xnQ);

    void LJIIIIZZ(AddGroupMemberParams addGroupMemberParams);

    void LJIIIZ(String str, List list, boolean z, int i, C1724660us9 c1724660us9, InterfaceC1709990uUU interfaceC1709990uUU);

    void LJIIJ(Context context, String str, HashMap map);

    GroupInviteContent LJIIJJI(String str);

    GroupInviteContent LJIIL(SharePackage sharePackage);

    void LJIILIIL(FragmentManager fragmentManager, C1837050xnQ c1837050xnQ);

    void LJIILJJIL(Bundle bundle, String str);

    void LJIILL(String str, String str2, String str3, List list);

    void LJIILLIIL(FragmentManager fragmentManager, C1837050xnQ c1837050xnQ);
}
