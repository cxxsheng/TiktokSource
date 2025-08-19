package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.viewmodel.GroupChooseVM;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.188a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212765188a extends RecyclerView.ViewHolder {
    public final View a;
    public final GroupChooseVM b;
    public final HSImageView c;
    public final TextView d;
    public final ImageView e;
    public final int f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C212765188a(View itemRootView, GroupChooseVM groupChooseVM) {
        super(itemRootView);
        Intrinsics.checkNotNullParameter(itemRootView, "itemRootView");
        this.a = itemRootView;
        this.b = groupChooseVM;
        this.f = UtilityKotlinExtentionsKt.LJIIJ(56);
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.iv_avatar);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id._2dm_res_0x7f0ab89b);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemRootView, R.id.nes);
    }
}
