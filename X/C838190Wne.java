package X;

import android.content.Context;
import android.view.View;
import android.widget.PopupWindow;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wne, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838190Wne implements InterfaceC1254104oi {
    public static boolean LJI;
    public User LIZ;
    public final View LIZIZ;
    public final List<String> LIZJ;
    public final Function2<? super View, ? super User, Unit> LIZLLL;
    public final C838160Wnb LJ;
    public final List<C838180Wnd> LJFF;

    @Override // X.InterfaceC1254104oi
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Function2<? super View, ? super User, Unit> function2 = this.LIZLLL;
        if (function2 != null) {
            function2.invoke(v, this.LIZ);
        }
        this.LJ.LIZ();
    }

    public C838190Wne(User user, Context mContext, View parent, List<String> list, Function2<? super View, ? super User, Unit> function2) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LIZ = user;
        this.LIZIZ = parent;
        this.LIZJ = list;
        this.LIZLLL = function2;
        this.LJFF = new ArrayList();
        for (String str : list) {
            if (Intrinsics.areEqual(str, "select_item_remove")) {
                List<C838180Wnd> list2 = this.LJFF;
                C838200Wnf c838200Wnf = new C838200Wnf();
                c838200Wnf.LIZLLL = "select_item_remove";
                c838200Wnf.LIZJ = R.color.TextPrimary;
                c838200Wnf.LIZ = R.drawable.__res_0x7f085022;
                c838200Wnf.LIZIZ = R.string.__res_0x7f116f0d;
                ((ArrayList) list2).add(new C838180Wnd(c838200Wnf));
            } else if (Intrinsics.areEqual(str, "remark_name") && !RelationService.INSTANCE.remarkNameService().LIZJ()) {
                List<C838180Wnd> list3 = this.LJFF;
                C838200Wnf c838200Wnf2 = new C838200Wnf();
                c838200Wnf2.LIZLLL = "remark_name";
                c838200Wnf2.LIZJ = R.color.TextPrimary;
                c838200Wnf2.LIZ = R.drawable.__res_0x7f08501e;
                c838200Wnf2.LIZIZ = R.string.__res_0x7f117b00;
                ((ArrayList) list3).add(new C838180Wnd(c838200Wnf2));
            }
        }
        C838160Wnb c838160Wnb = new C838160Wnb(mContext, this.LJFF);
        this.LJ = c838160Wnb;
        c838160Wnb.LJIIJ = this;
        c838160Wnb.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0Wng
            @Override // android.widget.PopupWindow.OnDismissListener
            public final void onDismiss() {
                C838190Wne.LJI = false;
            }
        });
    }
}
