package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLargeFontModelAB;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.ugc.android.cachalot.core.CachalotContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Y5Q, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y5Q extends SearchCommonCard<C0Y0L> implements C0Y5W {
    public final View A;
    public final C0Y03 B;
    public final C1074350dxG C;
    public final C0Y04 D;
    public final CachalotContext z;

    @Override // com.ss.ugc.android.cachalot.api.IContainerGetter
    public final Object getContainer() {
        return this;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchCommonCard
    public final View LJJLIIJ() {
        return this.A;
    }

    @Override // X.C0Y5W
    public final void LJJIIJ() {
        this.B.x2().LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y5Q(ViewGroup parent, CachalotContext cachalotContext) throws Throwable {
        super(parent, cachalotContext);
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(cachalotContext, "cachalotContext");
        this.z = cachalotContext;
        View view = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3044, parent, false);
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNullParameter(view, "view");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(SearchTools.LJII(16));
        MathKt__MathJVMKt.roundToInt(SearchTools.LJII(14));
        MathKt__MathJVMKt.roundToInt(SearchTools.LJII(18));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(SearchTools.LJII(20));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4jm_res_0x7f0ac62d);
        ViewGroup.LayoutParams layoutParams = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = iRoundToInt2;
                layoutParams2.height = iRoundToInt2;
            } else {
                layoutParams2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a8z);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = iRoundToInt;
                layoutParams3.height = iRoundToInt;
            } else {
                layoutParams3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams3);
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._w_res_0x7f0a0691);
        if (textView != null) {
            if (SearchLargeFontModelAB.LIZ()) {
                textView.setTextSize(1, 12.0f);
            } else {
                textView.setTextSize(0, SearchTools.LJII(12));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.or3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
            if (layoutParams4 != null) {
                layoutParams4.width = C2295108sE.LIZ();
                layoutParams4.height = C2295108sE.LIZ();
                layoutParams = layoutParams4;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams);
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oa__res_0x7f0a5ff4);
        if (textView2 != null) {
            if (SearchLargeFontModelAB.LIZ()) {
                textView2.setTextSize(1, 12.0f);
            } else {
                textView2.setTextSize(0, SearchTools.LJII(12));
            }
        }
        this.A = view;
        this.B = new C0Y03(view);
        this.C = (C1074350dxG) cachalotContext.LIZLLL(C1074350dxG.class);
        this.D = (C0Y04) cachalotContext.LIZLLL(C0Y04.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    @Override // com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindData(java.lang.Object r15, org.json.JSONObject r16) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Y5Q.onBindData(java.lang.Object, org.json.JSONObject):void");
    }
}
