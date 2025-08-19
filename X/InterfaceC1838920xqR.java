package X;

import android.app.Activity;
import android.content.Context;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.im.service.model.ChatEnterParams;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import com.ss.android.ugc.aweme.im.service.model.IContactSelectFragmentDismissListener;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0xqR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1838920xqR {
    void LIZ(C1750440vXj c1750440vXj);

    void LIZIZ(C1056600dUd c1056600dUd);

    void LIZJ(Context context, C1839130xqm c1839130xqm);

    boolean LIZLLL(String str);

    void LJ(Context context, InterfaceC1838970xqW interfaceC1838970xqW);

    void LJFF(List list, String str, ShareParams shareParams, Function1 function1);

    void LJI(Context context, C1839010xqa c1839010xqa, Function1<? super BottomSheetDialog, Boolean> function1, Function1<? super Boolean, Unit> function12);

    void LJII(Activity activity, C1839120xql c1839120xql);

    void LJIIIIZZ(Context context, boolean z, C1839610xrY c1839610xrY, Integer num, SharePackage sharePackage, List<C1840940xth> list, List<IMContact> list2, C961410b16 c961410b16, IContactSelectFragmentDismissListener iContactSelectFragmentDismissListener);

    void LJIIIZ(Context context, ShareParams shareParams, CreateGroupParams createGroupParams, ChatEnterParams chatEnterParams, Function0<Unit> function0);

    boolean LJIIJ(String str);

    void LJIIJJI(C1833860xiH c1833860xiH);

    void jg();
}
