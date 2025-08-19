package X;

import android.view.View;
import android.view.ViewStub;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xy4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843650xy4 extends ExViewStub {
    public DmtTextView a;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1c3d;
    }

    public C1843650xy4(ViewStub viewStub) {
        super(viewStub);
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        if (parentView instanceof DmtTextView) {
            this.a = (DmtTextView) parentView;
        }
    }
}
