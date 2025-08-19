package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.AbsMissionCardStyle;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.MissionCardBody;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.RecommendMissionCardBody;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20538815Ih extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C15IZ a;
    public List<Object> b;
    public final HashSet<String> c;
    public final HashSet<String> d;
    public int e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C20538815Ih(C1865250yWu listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = new ArrayList();
        this.c = new HashSet<>();
        this.d = new HashSet<>();
        this.e = 1;
    }

    public final void LLLLJI(String actionType) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        if (TextUtils.isEmpty(actionType)) {
            return;
        }
        HashSet<String> hashSet = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(actionType);
        sb.append(this.e);
        if (hashSet.contains(StringBuilderCache.release(sb))) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", actionType);
        if (!Intrinsics.areEqual("click_fold", actionType)) {
            c1849320y7D.LJIL(this.e, "index");
        }
        C1866710yZG.LJFF("workbench_view_more", c1849320y7D.builder());
        HashSet<String> hashSet2 = this.c;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(actionType);
        sb2.append(this.e);
        hashSet2.add(StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual("click_spread", actionType)) {
            this.e++;
        } else {
            if (!Intrinsics.areEqual("click_fold", actionType)) {
                return;
            }
            this.e = 1;
            this.d.clear();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        Object obj = this.b.get(i);
        if (obj instanceof MissionCardBody) {
            Integer taskStyle = ((MissionCardBody) obj).getTaskStyle();
            if (taskStyle == null || taskStyle.intValue() == 1) {
                return 1;
            }
            int i2 = 2;
            if (taskStyle.intValue() != 2) {
                i2 = 3;
                if (taskStyle.intValue() != 3) {
                    if (taskStyle.intValue() != 4) {
                        return 1;
                    }
                    return 4;
                }
            }
            return i2;
        }
        if (obj instanceof RecommendMissionCardBody) {
            return 7;
        }
        if (obj instanceof C1865280yWx) {
            return 5;
        }
        if (obj instanceof C1865260yWv) {
            return 8;
        }
        return 6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        AbsMissionCardStyle style4 = null;
        if (holder instanceof C20538515Ie) {
            MissionCardBody missionCardBody = ((C20539015Ij) holder).j;
            if (missionCardBody != null) {
                style4 = missionCardBody.getStyle1();
            }
            LLLLIL(missionCardBody, style4);
            return;
        }
        if (holder instanceof C20538715Ig) {
            MissionCardBody missionCardBody2 = ((C20539015Ij) holder).j;
            if (missionCardBody2 != null) {
                style4 = missionCardBody2.getStyle2();
            }
            LLLLIL(missionCardBody2, style4);
            return;
        }
        if (holder instanceof C20538615If) {
            MissionCardBody missionCardBody3 = ((C20539015Ij) holder).j;
            if (missionCardBody3 != null) {
                style4 = missionCardBody3.getStyle3();
            }
            LLLLIL(missionCardBody3, style4);
            return;
        }
        if (holder instanceof C20538915Ii) {
            MissionCardBody missionCardBody4 = ((C20539015Ij) holder).j;
            if (missionCardBody4 != null) {
                style4 = missionCardBody4.getStyle4();
            }
            LLLLIL(missionCardBody4, style4);
            return;
        }
        if (!(holder instanceof C549490La4)) {
            return;
        }
        LLLLJI("show");
    }

    public final void LLLLIL(MissionCardBody missionCardBody, AbsMissionCardStyle absMissionCardStyle) {
        String string;
        if (missionCardBody == null || absMissionCardStyle == null || CollectionsKt___CollectionsKt.contains(this.c, missionCardBody.getMissionId())) {
            return;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("page_type", "business_task");
        c1849320y7D.LJJIFFI("task_status", String.valueOf(absMissionCardStyle.getStatus()));
        c1849320y7D.LJJIFFI("task_id", missionCardBody.getMissionId());
        c1849320y7D.LJJIFFI("log_extra", missionCardBody.getLogExtra());
        Integer missionSource = missionCardBody.getMissionSource();
        if (missionSource != null) {
            string = missionSource.toString();
        } else {
            string = null;
        }
        c1849320y7D.LJJIFFI("task_type", string);
        C1866710yZG.LJFF("business_task_detail_show", c1849320y7D.builder());
        String missionId = missionCardBody.getMissionId();
        if (missionId != null) {
            this.c.add(missionId);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i) {
            case 1:
                int i2 = C20538515Ie.q;
                C15IZ listener = this.a;
                Intrinsics.checkNotNullParameter(listener, "listener");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d09, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C20538515Ie(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, listener);
            case 2:
                int i3 = C20538715Ig.v;
                C15IZ listener2 = this.a;
                Intrinsics.checkNotNullParameter(listener2, "listener");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d0a, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                return new C20538715Ig(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, listener2);
            case 3:
                int i4 = C20538615If.q;
                C15IZ listener3 = this.a;
                Intrinsics.checkNotNullParameter(listener3, "listener");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d0b, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
                return new C20538615If(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, listener3);
            case 4:
                int i5 = C20538915Ii.r;
                C15IZ listener4 = this.a;
                Intrinsics.checkNotNullParameter(listener4, "listener");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d0c, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, "inflate(...)");
                return new C20538915Ii(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4, listener4);
            case 5:
                int i6 = C549490La4.f;
                C15IZ listener5 = this.a;
                Intrinsics.checkNotNullParameter(listener5, "listener");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d0e, parent, false);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5.setTag(50331648, Integer.valueOf((int) DuxUnitExtensionKt.LIZ(0.5f)));
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
                return new C549490La4(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5, listener5);
            case 6:
            default:
                int i7 = C20539215Il.a;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d06, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
                return new C20539215Il(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate6);
            case 7:
                int i8 = C1032440crf.e;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d11, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7, "inflate(...)");
                return new C1032440crf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate7);
            case 8:
                int i9 = C20539115Ik.b;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1d15, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
                return new C20539115Ik(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0230  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r11, int r12) {
        /*
            Method dump skipped, instructions count: 1163
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20538815Ih.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }
}
