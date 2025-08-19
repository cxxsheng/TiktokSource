package X;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.RecommendMissionCardBody;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.RecommendMissionStyle1;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.RecommendMissionStyle2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0crh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032460crh extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final List<Object> a = new ArrayList();
    public RecommendMissionCardBody b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.a).size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            if (((ArrayList) this.a).get(i) instanceof RecommendMissionStyle2) {
                return 2;
            }
            ((ArrayList) this.a).get(i);
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        String logExtra;
        String logExtra2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        Integer missionSource = null;
        if (holder instanceof C1032420crd) {
            C1032420crd c1032420crd = (C1032420crd) holder;
            c1032420crd.getClass();
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            RecommendMissionStyle2 recommendMissionStyle2 = c1032420crd.e;
            if (recommendMissionStyle2 != null) {
                logExtra2 = recommendMissionStyle2.getLogExtra();
            } else {
                logExtra2 = null;
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("log_extra", logExtra2);
            RecommendMissionCardBody recommendMissionCardBody = c1032420crd.f;
            if (recommendMissionCardBody != null) {
                missionSource = recommendMissionCardBody.getMissionSource();
            }
            c1849320y7D.LJI(missionSource, "task_source");
            C1866710yZG.LJFF("recommend_task_show", c1849320y7D.builder());
            return;
        }
        if (!(holder instanceof C1032430cre)) {
            return;
        }
        C1032430cre c1032430cre = (C1032430cre) holder;
        c1032430cre.getClass();
        InterfaceC559030LpS interfaceC559030LpSLIZLLL2 = C1866710yZG.LIZLLL();
        RecommendMissionStyle1 recommendMissionStyle1 = c1032430cre.e;
        if (recommendMissionStyle1 != null) {
            logExtra = recommendMissionStyle1.getLogExtra();
        } else {
            logExtra = null;
        }
        C1849320y7D c1849320y7D2 = (C1849320y7D) interfaceC559030LpSLIZLLL2;
        c1849320y7D2.LJJIFFI("log_extra", logExtra);
        RecommendMissionCardBody recommendMissionCardBody2 = c1032430cre.f;
        if (recommendMissionCardBody2 != null) {
            missionSource = recommendMissionCardBody2.getMissionSource();
        }
        c1849320y7D2.LJI(missionSource, "task_source");
        C1866710yZG.LJFF("recommend_task_show", c1849320y7D2.builder());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d12, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            return new C1032420crd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d13, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
        return new C1032430cre(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i >= 0 && i < ((ArrayList) this.a).size()) {
            Object obj = ((ArrayList) this.a).get(i);
            if ((holder instanceof C1032420crd) && (obj instanceof RecommendMissionStyle2)) {
                C1032420crd c1032420crd = (C1032420crd) holder;
                RecommendMissionCardBody recommendMissionCardBody = this.b;
                RecommendMissionStyle2 model = (RecommendMissionStyle2) obj;
                c1032420crd.getClass();
                Intrinsics.checkNotNullParameter(model, "model");
                c1032420crd.f = recommendMissionCardBody;
                c1032420crd.e = model;
                C555440Ljf c555440Ljf = new C555440Ljf(c1032420crd.a);
                c555440Ljf.LIZ.LIZLLL = model.getIcon();
                c555440Ljf.LIZ("cause_RecommendIconViewHolder");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
                c1032420crd.b.setText(model.getTitle());
                c1032420crd.d.setText(model.getButtonName());
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (!TextUtils.isEmpty(model.getAttributeTitle())) {
                    spannableStringBuilder.append((CharSequence) model.getAttributeTitle()).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1032420crd.c.getContext(), R.color.__res_0x7f060198)), 0, spannableStringBuilder.length(), 33);
                }
                if (!TextUtils.isEmpty(model.getAttributeValue())) {
                    spannableStringBuilder.append((CharSequence) " ").append((CharSequence) model.getAttributeValue()).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1032420crd.c.getContext(), R.color.__res_0x7f060156)), spannableStringBuilder.length(), spannableStringBuilder.length(), 33);
                }
                c1032420crd.c.setText(spannableStringBuilder);
                return;
            }
            if (!(holder instanceof C1032430cre) || !(obj instanceof RecommendMissionStyle1)) {
                return;
            }
            C1032430cre c1032430cre = (C1032430cre) holder;
            RecommendMissionCardBody recommendMissionCardBody2 = this.b;
            RecommendMissionStyle1 model2 = (RecommendMissionStyle1) obj;
            c1032430cre.getClass();
            Intrinsics.checkNotNullParameter(model2, "model");
            c1032430cre.f = recommendMissionCardBody2;
            c1032430cre.e = model2;
            c1032430cre.a.setText(model2.getTitle());
            c1032430cre.b.setText(model2.getDesc());
            c1032430cre.d.setText(model2.getButtonName());
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            if (!TextUtils.isEmpty(model2.getAttributeTitle())) {
                spannableStringBuilder2.append((CharSequence) model2.getAttributeTitle()).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1032430cre.c.getContext(), R.color.__res_0x7f060198)), 0, spannableStringBuilder2.length(), 33);
            }
            if (!TextUtils.isEmpty(model2.getAttributeValue())) {
                spannableStringBuilder2.append((CharSequence) " ").append((CharSequence) model2.getAttributeValue()).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1032430cre.c.getContext(), R.color.__res_0x7f060156)), spannableStringBuilder2.length(), spannableStringBuilder2.length(), 33);
            }
            c1032430cre.c.setText(spannableStringBuilder2);
        }
    }
}
