package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.popover.menu.DuxPopoverEntranceMenuView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.common.LegacyParams;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lYS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366490lYS extends MomentLongPressBasePresenter {
    public Function0<Unit> C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366490lYS(LegacyParams legacyParams, int i) {
        super(legacyParams, i, false, true);
        Intrinsics.checkNotNullParameter(legacyParams, "legacyParams");
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.item.quick.longpress.MomentLongPressBasePresenter
    public final void b0(float f, float f2) {
        String strLIZJ;
        Pair pair;
        User author;
        if (!C21629519e6.LJJJJLL(this.l)) {
            DuxPopover.Builder builder = new DuxPopover.Builder(getQContext().activity());
            int iLJIIJJI = 0;
            builder.setUseDefaultView(false);
            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f06012a));
            builder.LJJIIJZLJL = true;
            builder.LIZIZ = true;
            DuxPopoverEntranceMenuView.Builder builder2 = new DuxPopoverEntranceMenuView.Builder(getQContext().context());
            Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f081d80);
            Context context = getQContext().context();
            Object[] objArr = new Object[1];
            Aweme aweme = this.l;
            if (aweme != null && (author = aweme.getAuthor()) != null) {
                strLIZJ = C19294910Tw.LIZJ(author, true, true);
            } else {
                strLIZJ = null;
            }
            objArr[0] = strLIZJ;
            builder2.LIZIZ(context.getString(R.string.__res_0x7f112d6a, objArr), numValueOf, new ALambdaS913S0100000_29(this, 280));
            builder2.LJ = Boolean.TRUE;
            builder.setView(builder2.LIZJ());
            builder.LIZ(80);
            DuxPopover duxPopoverBuild = builder.build();
            this.C = new ALambdaS860S0100000_29(duxPopoverBuild, 207);
            View view = this.r;
            if (view != null) {
                Rect rect = new Rect();
                View view2 = this.r;
                if (view2 != null && view2.getGlobalVisibleRect(rect)) {
                    Integer numValueOf2 = Integer.valueOf(((int) f) - ((rect.left + rect.right) / 2));
                    int i = (int) f2;
                    if (this.q) {
                        iLJIIJJI = C14HE.LJIIJJI();
                    }
                    pair = TuplesKt.to(numValueOf2, Integer.valueOf((i + iLJIIJJI) - rect.bottom));
                } else {
                    pair = TuplesKt.to(0, 0);
                }
                PopoverHelper.LIZ.showPopoverSmartly(duxPopoverBuild, view, 80, true, 0.0f, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), false);
            }
        }
    }
}
