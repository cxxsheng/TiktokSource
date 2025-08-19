package X;

import Y.ACListenerS3S0201000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackCategoryTag;
import com.ss.android.ugc.aweme.feed.model.AdFeedbackTag;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08dk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2205308dk extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C08PU a;
    public List<? extends AdFeedbackTag> b = CollectionsKt__CollectionsKt.emptyList();
    public final Set<Integer> c = new LinkedHashSet();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return !this.b.get(i).isHeader() ? 1 : 0;
    }

    public C2205308dk(C2219908g6 c2219908g6) {
        this.a = c2219908g6;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0939, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C2205508dm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d093a, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new C2205408dl(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d0939, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C2205508dm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C2205508dm c2205508dm;
        int i2;
        String subText;
        Intrinsics.checkNotNullParameter(holder, "holder");
        AdFeedbackTag tag = this.b.get(i);
        int itemViewType = holder.getItemViewType();
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        AdFeedbackCategoryTag adFeedbackCategoryTag = null;
        if (itemViewType != 0) {
            if (itemViewType == 1) {
                C2205408dl c2205408dl = (C2205408dl) holder;
                Intrinsics.checkNotNullParameter(tag, "tag");
                if (LargeFontModeService.LIZ().isLargeFontMode()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c2205408dl.itemView, R.id.f84).getLayoutParams().height = (int) DuxUnitExtensionKt.dp2px(52.0f);
                }
                c2205408dl.a.setText(tag.getName());
                if (tag instanceof AdFeedbackCategoryTag) {
                    adFeedbackCategoryTag = (AdFeedbackCategoryTag) tag;
                }
                if (adFeedbackCategoryTag != null && (subText = adFeedbackCategoryTag.getSubText()) != null && StringExtKt.isNotNullOrEmpty(subText)) {
                    c2205408dl.b.setVisibility(0);
                    c2205408dl.b.setText(((AdFeedbackCategoryTag) tag).getSubText());
                } else {
                    c2205408dl.b.setVisibility(8);
                }
                c2205408dl.h2(false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2205408dl.itemView, new ACListenerS3S0201000_4(i, this, c2205408dl, 25));
                return;
            }
            return;
        }
        if (!(holder instanceof C2205508dm) || (c2205508dm = (C2205508dm) holder) == null) {
            return;
        }
        Integer icon = tag.getIcon();
        String name = tag.getName();
        if (icon != null) {
            c2205508dm.a.setImageResource(icon.intValue());
        }
        c2205508dm.b.setText(name);
        if (i == 0) {
            i2 = 4;
        } else {
            i2 = 16;
        }
        ViewGroup.LayoutParams layoutParams = c2205508dm.itemView.getLayoutParams();
        if ((layoutParams instanceof GridLayoutManager.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = DuxUnitExtensionKt.dp2px(i2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c2205508dm.itemView, marginLayoutParams);
    }
}
