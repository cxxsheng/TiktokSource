package X;

import Y.AObjectS152S0100000_14;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.promotion.ECUIPromotionClientData;
import com.bytedance.android.ec.model.response.ExtendInfoContent;
import com.bytedance.android.ec.model.response.ExtendInfoHeader;
import com.bytedance.android.ec.model.response.ExtendInfoRow;
import com.bytedance.android.ec.model.response.ExtendInfoTable;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS1001S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ORi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623630ORi extends AbstractC623640ORj {
    public RunnableC623650ORk c;

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null) {
            explainCardViewModel.w.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 17));
        }
    }

    public final TextView V(String str) {
        TextView textView = new TextView(getQContext().context());
        textView.setText(str);
        textView.setTextSize(2, 10.0f);
        textView.setTextColor(ViewCompat.MEASURED_STATE_MASK);
        textView.setGravity(8388627);
        textView.setEllipsize(null);
        textView.setMaxLines(1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new RelativeLayout.LayoutParams(-2, -1));
        return textView;
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0ORk] */
    public final void W(final int i, final List<ExtendInfoContent> list) {
        QLiveData<ECUIPromotion> qLiveData;
        ECUIPromotion value;
        ECUIPromotionClientData clientData;
        ECUIPromotion value2;
        QLiveData<ECUIPromotion> qLiveData2;
        List<ExtendInfoRow> rows;
        ExtendInfoHeader header;
        ViewGroup viewGroup = (ViewGroup) getQuery().view();
        ExtendInfoContent extendInfoContent = (ExtendInfoContent) CollectionsKt___CollectionsKt.getOrNull(list, i);
        if (extendInfoContent != null) {
            if (extendInfoContent.getType() == 1) {
                View view = (View) CollectionsKt___CollectionsKt.lastOrNull((List) ViewKt.getChildren(viewGroup));
                ExtendInfoTable table = extendInfoContent.getTable();
                LinearLayout linearLayout = new LinearLayout(getQContext().context());
                linearLayout.setOrientation(1);
                linearLayout.setBackgroundColor(-1);
                linearLayout.setPadding(UtilityKotlinExtentionsKt.LIZJ(8), 0, UtilityKotlinExtentionsKt.LIZJ(8), 0);
                if (table != null && (header = table.getHeader()) != null) {
                    LinearLayout linearLayoutU = U(header.getName(), header.getValue(), true);
                    linearLayoutU.setTag("header");
                    linearLayout.addView(linearLayoutU);
                }
                LinearLayout linearLayout2 = new LinearLayout(getQContext().context());
                linearLayout2.setOrientation(1);
                linearLayout2.setTag("row");
                if (table != null && (rows = table.getRows()) != null) {
                    int i2 = 0;
                    for (Object obj : rows) {
                        int i3 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ExtendInfoRow extendInfoRow = (ExtendInfoRow) obj;
                        linearLayout2.addView(U(extendInfoRow.getName(), extendInfoRow.getValue(), false));
                        i2 = i3;
                    }
                }
                linearLayout.addView(linearLayout2);
                viewGroup.addView(linearLayout);
                if (i == 0) {
                    linearLayout.setTranslationY(viewGroup.getHeight());
                    linearLayout.animate().translationY(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(500L).start();
                } else {
                    linearLayout.setTranslationX(viewGroup.getWidth());
                    linearLayout.animate().translationX(0.0f).setInterpolator(new FastOutSlowInInterpolator()).setDuration(500L).start();
                    if (view != null) {
                        view.animate().translationX(-viewGroup.getWidth()).setInterpolator(new FastOutSlowInInterpolator()).setDuration(500L).start();
                    }
                }
                this.c = new Runnable() { // from class: X.0ORk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.W(i + 1, list);
                    }
                };
                TimonTransmit.android_view_View_postDelayed(getQuery().view(), this.c, extendInfoContent.getDuration());
                C623610ORg trackInfo = extendInfoContent.getTrackInfo();
                if (trackInfo != null) {
                    ExplainCardViewModel explainCardViewModel = this.b;
                    String strLIZ = trackInfo.LIZ();
                    ExplainCardViewModel explainCardViewModel2 = this.b;
                    if (explainCardViewModel2 != null && (qLiveData2 = explainCardViewModel2.j) != null) {
                        value2 = qLiveData2.getValue();
                    } else {
                        value2 = null;
                    }
                    UtilityKotlinExtentionsKt.LJ(explainCardViewModel, strLIZ, value2, new ALambdaS1001S0100000_14(trackInfo, 2));
                }
                ExplainCardViewModel explainCardViewModel3 = this.b;
                if (explainCardViewModel3 != null && (qLiveData = explainCardViewModel3.j) != null && (value = qLiveData.getValue()) != null && (clientData = value.getClientData()) != null) {
                    clientData.LJIIIZ = extendInfoContent;
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unsupported type: ");
            sb.append(extendInfoContent.getType());
            ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }

    public final LinearLayout U(String str, String str2, boolean z) {
        LinearLayout linearLayout = new LinearLayout(getQContext().context());
        linearLayout.setOrientation(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new LinearLayout.LayoutParams(-1, UtilityKotlinExtentionsKt.LIZJ(21)));
        linearLayout.setGravity(16);
        RelativeLayout relativeLayout = new RelativeLayout(getQContext().context());
        C291470BNu.LIZJ(relativeLayout, 8388611);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout, new LinearLayout.LayoutParams(-2, -1));
        TextView textViewV = V(str);
        if (z) {
            textViewV.setTextColor(PluginResourcesKt.color(getQContext().context(), R.color.__res_0x7f061954));
        }
        ViewGroup.LayoutParams layoutParams = textViewV.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams).addRule(20, -1);
        relativeLayout.addView(textViewV);
        linearLayout.addView(relativeLayout);
        int iLIZJ = UtilityKotlinExtentionsKt.LIZJ(8);
        TextView textView = new TextView(getQContext().context());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new LinearLayout.LayoutParams(iLIZJ, 0));
        linearLayout.addView(textView);
        RelativeLayout relativeLayout2 = new RelativeLayout(getQContext().context());
        C291470BNu.LIZJ(relativeLayout2, 8388613);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(relativeLayout2, new LinearLayout.LayoutParams(0, -1, 1.0f));
        final TextView textViewV2 = V(str2);
        if (z) {
            textViewV2.setTextColor(PluginResourcesKt.color(getQContext().context(), R.color.__res_0x7f061954));
        }
        ViewGroup.LayoutParams layoutParams2 = textViewV2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        ((RelativeLayout.LayoutParams) layoutParams2).addRule(21, -1);
        TimonTransmit.android_view_View_post(textViewV2, new Runnable() { // from class: X.0ORm
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                textViewV2.setGravity(8388629);
            }
        });
        relativeLayout2.addView(textViewV2);
        linearLayout.addView(relativeLayout2);
        return linearLayout;
    }
}
