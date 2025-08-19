package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ixigua.videomanage.view.CreateMultiLineEllipsizeTextView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1G3e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2330231G3e extends RecyclerView.ViewHolder {
    public final CreateMultiLineEllipsizeTextView a;
    public final TextView b;
    public final TextView c;
    public final View d;

    public final void h2(boolean z) {
        if (z) {
            UIUtils.setViewVisibility(this.b, 0);
            UIUtils.setViewVisibility(this.c, 8);
            this.a.LJIJJLI();
        } else {
            UIUtils.setViewVisibility(this.c, 0);
            UIUtils.setViewVisibility(this.b, 8);
            this.a.LJIL();
        }
    }

    public C2330231G3e(View view) {
        super(view);
        Context application = C1345780l13.LIZ().getApplication();
        CreateMultiLineEllipsizeTextView createMultiLineEllipsizeTextView = (CreateMultiLineEllipsizeTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        this.a = createMultiLineEllipsizeTextView;
        createMultiLineEllipsizeTextView.setMaxLines(2);
        int screenWidth = UIUtils.getScreenWidth(view.getContext()) - (((int) UIUtils.dip2Px(application, 32.0f)) * 2);
        if (screenWidth > 0) {
            createMultiLineEllipsizeTextView.b = screenWidth;
        }
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e4b);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e3y);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f_b);
    }
}
