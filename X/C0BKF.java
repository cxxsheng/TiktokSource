package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.teen.search.general.model.TeenSugWord;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BKF, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BKF extends BaseAdapter<TeenSugWord> {
    public Function1<? super String, Unit> x;
    public Function1<? super String, Unit> y;
    public String z = "";
    public HashMap<String, String> A = new HashMap<>();

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d36f2, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0BKC(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x, this.y);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r15, int r16) {
        /*
            r14 = this;
            boolean r0 = r15 instanceof X.C0BKC
            r4 = 0
            if (r0 == 0) goto Lcc
            X.0BKC r15 = (X.C0BKC) r15
            if (r15 == 0) goto Lcc
            java.util.List<T> r0 = r14.mItems
            r1 = r16
            java.lang.Object r3 = r0.get(r1)
            com.ss.android.ugc.aweme.teen.search.general.model.TeenSugWord r3 = (com.ss.android.ugc.aweme.teen.search.general.model.TeenSugWord) r3
            if (r3 == 0) goto Lcc
            java.lang.String r12 = r3.getWord()
            if (r12 == 0) goto Lcc
            r15.a = r3
            com.bytedance.ies.dmt.ui.widget.DmtTextView r11 = r15.c
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            if (r0 == 0) goto L6e
            r0 = 2131100018(0x7f060172, float:1.7812406E38)
        L28:
            int r10 = com.ss.android.ugc.aweme.teen.base.utils.UiExtKt.LJII(r0)
            android.text.SpannableString r9 = new android.text.SpannableString
            r9.<init>(r12)
            X.0BKF r0 = r15.g
            java.lang.String r8 = r0.z
            int r7 = r8.length()
            r1 = -1
            r6 = 0
        L3b:
            r5 = 1
            if (r6 >= r7) goto L72
            char r2 = r8.charAt(r6)
            int r13 = r1 + 1
        L44:
            int r0 = r12.length()
            if (r13 >= r0) goto L61
            char r0 = r12.charAt(r13)
            boolean r0 = kotlin.text.CharsKt.equals(r0, r2, r5)
            if (r0 == 0) goto L6b
            android.text.style.ForegroundColorSpan r2 = new android.text.style.ForegroundColorSpan
            r2.<init>(r10)
            int r1 = r13 + 1
            r0 = 33
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(r9, r2, r13, r1, r0)
            r1 = r13
        L61:
            int r0 = r12.length()
            int r0 = r0 - r5
            if (r1 == r0) goto L72
            int r6 = r6 + 1
            goto L3b
        L6b:
            int r13 = r13 + 1
            goto L44
        L6e:
            r0 = 2131099990(0x7f060156, float:1.7812349E38)
            goto L28
        L72:
            r11.setText(r9)
            java.lang.Integer r0 = r3.getIcon()
            if (r0 == 0) goto Ld0
            int r0 = r0.intValue()
            if (r0 != r5) goto Ld0
            android.view.View r1 = r15.itemView
            r0 = 2131404377(0x7f0aa659, float:1.8429719E38)
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            android.widget.ImageView r5 = (android.widget.ImageView) r5
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r15.c
            android.text.TextPaint r1 = r0.getPaint()
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r15.c
            java.lang.CharSequence r0 = r0.getText()
            java.lang.String r0 = r0.toString()
            float r6 = r1.measureText(r0)
            r0 = 20
            double r0 = (double) r0
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            float r0 = (float) r0
            float r6 = r6 + r0
            int r0 = com.ss.android.ugc.aweme.teen.base.utils.UiExtKt.LJIILIIL()
            float r2 = (float) r0
            r0 = 104(0x68, float:1.46E-43)
            double r0 = (double) r0
            int r0 = com.ss.android.ugc.aweme.base.utils.UnitUtils.dp2px(r0)
            float r0 = (float) r0
            float r2 = r2 - r0
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 > 0) goto Lcd
            r0 = 0
        Lbc:
            r5.setVisibility(r0)
            int r0 = r5.getVisibility()
            if (r0 != 0) goto Ld0
            java.lang.String r0 = "douyin_hot"
        Lc7:
            r15.b = r0
            r15.h2(r3, r0, r4)
        Lcc:
            return
        Lcd:
            r0 = 8
            goto Lbc
        Ld0:
            java.lang.String r0 = "normal_sug"
            goto Lc7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BKF.onBindBasicViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
