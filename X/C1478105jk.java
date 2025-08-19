package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05jk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1478105jk extends RecyclerView.ViewHolder {
    public final DmtTextView a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1478105jk(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o55);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(int r4, android.graphics.Paint r5) {
        /*
            r3 = this;
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r1 < r0) goto L20
            if (r5 == 0) goto L20
            android.graphics.Typeface r2 = r5.getTypeface()
            android.graphics.Typeface r0 = r5.getTypeface()
            if (r0 == 0) goto L21
            int r1 = r0.getStyle()
            r0 = 1
            if (r1 != r0) goto L21
        L19:
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r2, r4, r0)
            r5.setTypeface(r0)
        L20:
            return
        L21:
            r0 = 0
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1478105jk.h2(int, android.graphics.Paint):void");
    }
}
