package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.videotalk.selfdiscipline.ui.SelfDisciplineEndView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300080Bil extends RecyclerView.ViewHolder {
    public final ViewGroup a;
    public final SelfDisciplineEndView b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C300080Bil(View itemView, ViewGroup parentView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.b = (SelfDisciplineEndView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._1dr_res_0x7f0ab257);
        this.a = parentView;
    }
}
