package X;

import Y.ACListenerS39S0200000_26;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gov, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184500gov extends C1184480got {
    public final InterfaceC1184520gox n;
    public final TextView o;
    public int p;
    public int q;

    @Override // X.C1184480got
    public final void s2(PoiClassFilterOptionStruct struct, int i) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        super.s2(struct, i);
        PoiOptionStruct poiOptionStruct = this.f3013m;
        if (poiOptionStruct != null) {
            this.o.setText(poiOptionStruct.getName());
            u2(this.o, poiOptionStruct.isSelected);
            if (Intrinsics.areEqual(poiOptionStruct.value, "0")) {
                this.n.LIZJ(this.o);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1184500gov(View itemView, InterfaceC1184530goy itemClickListener, C1184470gos innerClickListener) {
        super(itemView, itemClickListener, innerClickListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        Intrinsics.checkNotNullParameter(innerClickListener, "innerClickListener");
        this.n = innerClickListener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._28u_res_0x7f0abd8a);
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        textView.setTextSize(0, SearchTools.LJII(14));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.o = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS39S0200000_26(this, itemClickListener, 5));
        int iDp2px = UnitUtils.dp2px(8.0d);
        if (textView.getPaint().measureText("综合") + textView.getPaddingStart() + textView.getPaddingEnd() > ((UIUtils.getScreenWidth(itemView.getContext()) / 2) - iDp2px) / 3) {
            int iPx2dp = UnitUtils.px2dp(r3 - r1);
            this.p = 0;
            this.q = 0;
            if (iPx2dp <= 12) {
                int i = 12 - iPx2dp;
                this.p = i;
                this.q = i + 8;
            } else if (iPx2dp <= 20) {
                this.q = 20 - iPx2dp;
            }
            textView.setPadding(UnitUtils.dp2px(this.p), textView.getPaddingTop(), UnitUtils.dp2px(this.q), textView.getPaddingBottom());
        }
    }
}
