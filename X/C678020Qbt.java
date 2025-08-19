package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.GroupEntryLimitMultiSelectFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qbt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C678020Qbt extends RecyclerView.ViewHolder {
    public final C678030Qbu a;
    public final CommonItemView b;
    public String c;
    public final /* synthetic */ GroupEntryLimitMultiSelectFragment d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C678020Qbt(GroupEntryLimitMultiSelectFragment groupEntryLimitMultiSelectFragment, View view, C678030Qbu adapter) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.d = groupEntryLimitMultiSelectFragment;
        this.a = adapter;
        this.b = (CommonItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.esn);
        this.c = "";
    }
}
