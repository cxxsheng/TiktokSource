package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bizlogic.maintain.remark.RemarkEditDialogConfig;
import com.ss.android.ugc.aweme.following.ui.moreOption.option.ItemType;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10xH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19455210xH extends AbstractViewOnClickListenerC19455010xF {
    public final int b;
    public final int c;
    public final int d;
    public final String e;

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public int LIZIZ() {
        return this.c;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public int LIZJ() {
        return this.d;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final int LIZLLL() {
        return this.b;
    }

    @Override // X.AbstractViewOnClickListenerC19455010xF
    public final String getTag() {
        return this.e;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19455210xH(C19455710xM param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = R.string.__res_0x7f117b00;
        this.c = R.drawable.__res_0x7f08501e;
        this.d = R.color.TextPrimary;
        this.e = ItemType.EDIT_REMARK_NAME.getItem();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (ObjectExtKt.tryAsFragmentActivity(this.a.LIZ) != null) {
            RemarkEditDialogConfig.Builder builder = new RemarkEditDialogConfig.Builder();
            builder.LIZ = this.a.LIZLLL;
            RemarkEditDialogConfig remarkEditDialogConfigLIZ = builder.LIZ();
            C854750XYg c854750XYg = new C854750XYg();
            C19455710xM c19455710xM = this.a;
            c854750XYg.LIZ = c19455710xM.LIZJ;
            c854750XYg.LIZJ = c19455710xM.LJFF;
            RelationService.INSTANCE.socialProfileService().LIZIZ(remarkEditDialogConfigLIZ, c854750XYg.LIZ());
        }
        this.a.LJ.invoke();
    }
}
