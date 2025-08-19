package X;

import Y.ACListenerS27S0300000_26;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiClassFilterOptionStruct;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.PoiOptionStruct;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0gou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184490gou extends C1184480got {
    public final TextView n;
    public final SmartImageView o;
    public final ConstraintLayout p;
    public int q;
    public boolean r;

    @Override // X.C1184480got
    public final void s2(PoiClassFilterOptionStruct struct, int i) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        super.s2(struct, i);
        PoiOptionStruct poiOptionStruct = this.f3013m;
        if (poiOptionStruct != null) {
            this.n.setText(poiOptionStruct.getName());
            TextView title = this.n;
            Intrinsics.checkNotNullExpressionValue(title, "title");
            u2(title, poiOptionStruct.isSelected);
            SmartImageView icon = this.o;
            Intrinsics.checkNotNullExpressionValue(icon, "icon");
            C1184480got.t2(icon, poiOptionStruct, poiOptionStruct.isSelected);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1184490gou(final View itemView, InterfaceC1184530goy itemClickListener, C1184470gos innerClickListener) {
        super(itemView, itemClickListener, innerClickListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        Intrinsics.checkNotNullParameter(innerClickListener, "innerClickListener");
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._28v_res_0x7f0abd8b);
        textView.setTextSize(0, SearchTools.LJII(14));
        this.n = textView;
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lmp);
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(SearchTools.LJII(16));
        layoutParams.width = iRoundToInt;
        layoutParams.height = iRoundToInt;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        this.o = smartImageView;
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pq3);
        this.p = constraintLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS27S0300000_26(this, innerClickListener, itemClickListener, 0));
        if (this.r) {
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), UnitUtils.dp2px(this.q), constraintLayout.getPaddingBottom());
        } else {
            TimonTransmit.android_view_View_post(constraintLayout, new Runnable() { // from class: X.0gow
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.p.getWidth() > UIUtils.getScreenWidth(itemView.getContext()) / 2) {
                        int iPx2dp = UnitUtils.px2dp(r1 - r0);
                        C1184490gou c1184490gou = this.a;
                        c1184490gou.q = 0;
                        if (iPx2dp <= 16) {
                            c1184490gou.q = 16 - iPx2dp;
                        }
                        ConstraintLayout constraintLayout2 = c1184490gou.p;
                        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), this.a.p.getPaddingTop(), UnitUtils.dp2px(this.a.q), this.a.p.getPaddingBottom());
                        this.a.r = true;
                    }
                }
            });
        }
    }
}
