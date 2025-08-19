package X;

import Y.ACListenerS15S0301000_44;
import Y.ACListenerS6S0300000_4;
import Y.ATListenerS256S0000000_44;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackCategoryTag;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21539119Ba extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public Function1<? super AdFeedbackTag, Unit> a;
    public List<AdFeedbackTag> b = new ArrayList();
    public int c;
    public Function0<Unit> d;
    public Context e;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.b.get(i).getItemType();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0939, parent, false);
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        return new C1082740eAn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0935, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    return new C2227808hN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0936, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                return new C21539319Bc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d093a, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
            return new C21539219Bb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0939, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
        return new C1082740eAn(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        AdFeedbackCategoryTag adFeedbackCategoryTag;
        String subText;
        List<AdFeedbackTag> mutableList;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AdFeedbackTag tag = this.b.get(i);
        int itemViewType = holder.getItemViewType();
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    if (itemViewType == 3) {
                        AdFeedbackTag adFeedbackTag = this.b.get(i - 1);
                        C2227808hN c2227808hN = (C2227808hN) holder;
                        Context context = this.e;
                        Intrinsics.checkNotNullParameter(adFeedbackTag, "adFeedbackTag");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2227808hN.itemView, R.id.lyc), new ACListenerS6S0300000_4(context, adFeedbackTag, c2227808hN, 32));
                        return;
                    }
                    return;
                }
                List<AdFeedbackTag> subAdFeedbackTag = tag.getSubAdFeedbackTag();
                if (subAdFeedbackTag == null || (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) subAdFeedbackTag)) == null) {
                    return;
                }
                final C21539319Bc c21539319Bc = (C21539319Bc) holder;
                Context context2 = this.e;
                Function1<? super AdFeedbackTag, Unit> function1 = this.a;
                Function0<Unit> function0 = this.d;
                c21539319Bc.b = mutableList;
                RecyclerView recyclerView = c21539319Bc.a;
                C21539119Ba c21539119Ba = new C21539119Ba();
                List<AdFeedbackTag> list = c21539319Bc.b;
                if (list != null) {
                    c21539119Ba.b = list;
                    c21539119Ba.e = context2;
                    c21539119Ba.c = 0;
                    c21539119Ba.d = function0;
                    c21539119Ba.a = function1;
                    c21539119Ba.notifyDataSetChanged();
                }
                recyclerView.setAdapter(c21539119Ba);
                RecyclerView recyclerView2 = c21539319Bc.a;
                GridLayoutManager gridLayoutManager = new GridLayoutManager(context2, 2, 1, false);
                gridLayoutManager.setSpanSizeLookup(new GridLayoutManager.SpanSizeLookup() { // from class: X.19Bd
                    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
                    public final int getSpanSize(int i3) {
                        Integer numValueOf;
                        RecyclerView.Adapter adapter = c21539319Bc.a.getAdapter();
                        if (adapter != null && (numValueOf = Integer.valueOf(adapter.getItemViewType(i3))) != null) {
                            if (numValueOf.intValue() != 0) {
                                if (numValueOf != null && numValueOf.intValue() != 1) {
                                    if (numValueOf.intValue() != 2 && numValueOf.intValue() != 3) {
                                        return 1;
                                    }
                                } else {
                                    return 1;
                                }
                            }
                            return 2;
                        }
                        return 1;
                    }
                });
                recyclerView2.setLayoutManager(gridLayoutManager);
                return;
            }
            C21539219Bb c21539219Bb = (C21539219Bb) holder;
            Intrinsics.checkNotNullParameter(tag, "tag");
            if (LargeFontModeService.LIZ().isLargeFontMode()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c21539219Bb.itemView, R.id.f84).getLayoutParams().height = (int) DuxUnitExtensionKt.dp2px(52.0f);
            }
            c21539219Bb.a.setText(tag.getName());
            if ((tag instanceof AdFeedbackCategoryTag) && (adFeedbackCategoryTag = (AdFeedbackCategoryTag) tag) != null && (subText = adFeedbackCategoryTag.getSubText()) != null && StringUtilKt.isNotNullOrEmpty(subText)) {
                c21539219Bb.b.setVisibility(0);
                c21539219Bb.b.setText(((AdFeedbackCategoryTag) tag).getSubText());
            } else {
                c21539219Bb.b.setVisibility(8);
            }
            c21539219Bb.h2(tag.isSelect(), tag.isDetailItem());
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c21539219Bb.itemView, new ATListenerS256S0000000_44(0));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c21539219Bb.itemView, new ACListenerS15S0301000_44(i, tag, this, c21539219Bb, 1));
            return;
        }
        C1082740eAn c1082740eAn = (C1082740eAn) holder;
        Integer icon = tag.getIcon();
        String name = tag.getName();
        if (icon != null) {
            c1082740eAn.a.setImageResource(icon.intValue());
        }
        c1082740eAn.b.setText(name);
        if (i == 0) {
            i2 = 4;
        } else {
            i2 = 16;
        }
        ViewGroup.LayoutParams layoutParams = c1082740eAn.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = DuxUnitExtensionKt.dp2px(i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1082740eAn.itemView, marginLayoutParams);
    }
}
