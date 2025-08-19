package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1612, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1612 extends RecyclerView.ViewHolder {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnonymousClass1612(View view, String str, String str2, String str3, String str4) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        int screenWidth = (int) ((UIUtils.getScreenWidth(this.itemView.getContext()) - UIUtils.dip2Px(this.itemView.getContext(), 20.0f)) / 2);
        this.e = screenWidth;
        ViewGroup.LayoutParams layoutParams = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.height = (screenWidth * 236) / 178;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover), layoutParams2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover).setOutlineProvider(new ViewOutlineProvider() { // from class: X.08L6
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(outline, "outline");
                outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), 4.0f);
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover).setClipToOutline(true);
    }
}
