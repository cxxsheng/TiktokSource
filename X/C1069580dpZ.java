package X;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dpZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1069580dpZ extends RecyclerView.ViewHolder {
    public final View a;
    public final ImageView b;
    public final DmtTextView c;
    public final int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1069580dpZ(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.afn);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.si5);
        this.d = (UIUtils.getScreenWidth(ApplicationHolder.getApplication()) - ((int) UIUtils.dip2Px(ApplicationHolder.getApplication(), 348.0f))) / 4;
    }
}
