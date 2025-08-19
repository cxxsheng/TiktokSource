package X;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0Xzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871240Xzr extends SchoolDetailFlowCommonHolder {
    public C871240Xzr() {
        super(R.layout.__res_0x7f0d459c);
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder, com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder
    public final /* bridge */ /* synthetic */ void onBind(C858850Xfs c858850Xfs, int i, List list) throws JSONException {
        onBind(c858850Xfs, i, list);
    }

    @Override // com.ss.android.ugc.aweme.school.detail.holders.SchoolDetailFlowCommonHolder
    /* renamed from: o2 */
    public final void onBind(C858850Xfs item, int i, List<? extends Object> list) throws JSONException {
        Intrinsics.checkNotNullParameter(item, "item");
        super.onBind(item, i, list);
        this.f = "text";
    }
}
