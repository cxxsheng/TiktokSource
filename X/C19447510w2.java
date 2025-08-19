package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.recommend.list.view.FamiliarRecommendUsersDialog;
import com.ss.android.ugc.aweme.feed.recommend.list.viewholder.FamiliarRecommendUsersViewHolder;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19447510w2 extends AbstractC19301710Wm<C19447710w4> {
    public String A;
    public final String B;
    public final Object C;
    public Aweme D;
    public final Set<String> E;
    public View F;
    public String G;
    public final LifecycleOwner y;
    public String z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        List<T> list = this.mItems;
        if (list != 0) {
            return list.size();
        }
        return 0;
    }

    public final String LLLLZLL() {
        long j;
        long j2;
        AwemeStatistics statistics;
        AwemeStatistics statistics2;
        AwemeStatistics statistics3;
        CopyOnWriteArraySet<String> copyOnWriteArraySet = C2251941CyL.LIZ;
        Aweme aweme = this.D;
        long j3 = 0;
        if (ABManager.getInstance().getBooleanValue(true, "familiar_recommend_entrance_count_label_switch", 31744, false)) {
            if (aweme != null && (statistics3 = aweme.getStatistics()) != null) {
                j = statistics3.recommendCount;
            } else {
                j = 0;
            }
            if (j > SettingsManager.getInstance().getIntValue("familiar_recommend_entrance_count_dialog_condition", 0)) {
                C1077650e2a c1077650e2a = C1077650e2a.LIZ;
                Aweme aweme2 = this.D;
                if (aweme2 != null && (statistics2 = aweme2.getStatistics()) != null) {
                    j2 = statistics2.recommendCount;
                } else {
                    j2 = 0;
                }
                String strLIZIZ = C1077650e2a.LIZIZ(c1077650e2a, j2, "", true, false, false, 24);
                Aweme aweme3 = this.D;
                if (aweme3 != null && (statistics = aweme3.getStatistics()) != null) {
                    j3 = statistics.recommendCount;
                }
                String str = "人推荐了这个视频";
                if (TextUtils.equals(strLIZIZ, String.valueOf(j3))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLIZIZ);
                    sb.append(' ');
                    String stringValue = SettingsManager.getInstance().getStringValue("familiar_recommend_entrance_count_label_dialog_text", "人推荐了这个视频");
                    if (stringValue != null) {
                        str = stringValue;
                    }
                    sb.append(str);
                    return StringBuilderCache.release(sb);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strLIZIZ);
                String stringValue2 = SettingsManager.getInstance().getStringValue("familiar_recommend_entrance_count_label_dialog_text", "人推荐了这个视频");
                if (stringValue2 != null) {
                    str = stringValue2;
                }
                sb2.append(str);
                return StringBuilderCache.release(sb2);
            }
            return null;
        }
        return null;
    }

    @Override // X.AbstractC1334170kiK
    public final void LLLLLLLLL(DmtStatusView dmtStatusView) {
        this.F = dmtStatusView;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i >= 0 && i < this.mItems.size()) {
            return ((C19447710w4) this.mItems.get(i)).LIZ;
        }
        return 1000;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        C19447310w0 c19447310w0;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof C19447310w0) && (c19447310w0 = (C19447310w0) holder) != null) {
            c19447310w0.onViewAttachedToWindow();
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        C19447310w0 c19447310w0;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof C19447310w0) && (c19447310w0 = (C19447310w0) holder) != null) {
            c19447310w0.onViewDetachedFromWindow();
        }
    }

    public C19447510w2(FamiliarRecommendUsersDialog owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.y = owner;
        this.z = "";
        this.A = "";
        this.B = "";
        this.C = new Object();
        this.E = new HashSet();
        this.G = "";
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (viewHolder != null) {
            view = viewHolder.itemView;
        } else {
            view = null;
        }
        if (view instanceof DmtStatusView) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            if ((layoutParams instanceof RecyclerView.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.height = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewHolder.itemView, marginLayoutParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004a  */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setData(java.util.List<X.C19447710w4> r11) {
        /*
            r10 = this;
            r9 = 1
            if (r11 == 0) goto L4a
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r8 = r11.iterator()
        Lc:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r6 = r8.next()
            r5 = r6
            X.10w4 r5 = (X.C19447710w4) r5
            com.ss.ugc.aweme.FriendRecommendLabelUserStruct r0 = r5.LIZIZ
            if (r0 == 0) goto L2c
            com.ss.android.ugc.aweme.feed.model.RelationLabelUser r0 = r0.user
            if (r0 == 0) goto L2c
            long r3 = r0.getUid()
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L2c
            goto Lc
        L2c:
            com.ss.ugc.aweme.FriendRecommendLabelUserStruct r0 = r5.LIZIZ
            if (r0 == 0) goto L42
            com.ss.android.ugc.aweme.feed.model.RelationLabelUser r0 = r0.user
            if (r0 == 0) goto L42
            java.lang.String r0 = r0.getSecUid()
        L38:
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto Lc
            r7.add(r6)
            goto Lc
        L42:
            r0 = 0
            goto L38
        L44:
            java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r7)
            if (r2 != 0) goto L4f
        L4a:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
        L4f:
            boolean r0 = X.C19447010vx.LIZ()
            if (r0 == 0) goto L87
            boolean r1 = r2.isEmpty()
            java.util.List<T> r0 = r10.mItems
            if (r0 == 0) goto L64
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L64
            r9 = 0
        L64:
            r9 = r9 ^ r1
            if (r9 == 0) goto L6b
            super.setData(r2)
            return
        L6b:
            X.10w3 r1 = new X.10w3
            java.util.List<T> r0 = r10.mItems
            if (r0 != 0) goto L75
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
        L75:
            r1.<init>(r0, r2)
            androidx.recyclerview.widget.DiffUtil$DiffResult r1 = androidx.recyclerview.widget.DiffUtil.calculateDiff(r1)
            java.lang.String r0 = "calculateDiff(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r10.mItems = r2
            r1.dispatchUpdatesTo(r10)
            return
        L87:
            super.setData(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19447510w2.setData(java.util.List):void");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        FriendRecommendLabelUserStruct friendRecommendLabelUserStruct;
        FamiliarRecommendUsersViewHolder familiarRecommendUsersViewHolder;
        C19447710w4 c19447710w4 = (C19447710w4) this.mItems.get(i);
        if ((viewHolder instanceof FamiliarRecommendUsersViewHolder) && (friendRecommendLabelUserStruct = c19447710w4.LIZIZ) != null && (familiarRecommendUsersViewHolder = (FamiliarRecommendUsersViewHolder) viewHolder) != null) {
            familiarRecommendUsersViewHolder.q = this.D;
            String previousPage = this.z;
            Intrinsics.checkNotNullParameter(previousPage, "previousPage");
            familiarRecommendUsersViewHolder.j = previousPage;
            String enterFrom = this.A;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            familiarRecommendUsersViewHolder.k = enterFrom;
            String enterCommentMethod = this.B;
            Intrinsics.checkNotNullParameter(enterCommentMethod, "enterCommentMethod");
            familiarRecommendUsersViewHolder.l = enterCommentMethod;
            String str = this.G;
            if (str == null) {
                str = "";
            }
            familiarRecommendUsersViewHolder.s = str;
            familiarRecommendUsersViewHolder.f10070t = Integer.valueOf(c19447710w4.LIZ);
            familiarRecommendUsersViewHolder.h2(i, friendRecommendLabelUserStruct);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1000) {
            C19447810w5 c19447810w5 = new C19447810w5(parent);
            c19447810w5.LIZIZ = this.y;
            String str = this.z;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c19447810w5.LIZJ = str;
            String str2 = this.A;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c19447810w5.LIZLLL = str2;
            String str3 = this.B;
            Intrinsics.checkNotNullParameter(str3, "<set-?>");
            c19447810w5.LJ = str3;
            int i3 = FamiliarRecommendUsersViewHolder.A;
            if (C19447010vx.LIZ()) {
                i2 = R.layout.__res_0x7f0d10b8;
            } else {
                i2 = R.layout.__res_0x7f0d10d5;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c19447810w5.LIZ.getContext()), i2, c19447810w5.LIZ, false);
            LifecycleOwner lifecycleOwner = c19447810w5.LIZIZ;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            FamiliarRecommendUsersViewHolder familiarRecommendUsersViewHolder = new FamiliarRecommendUsersViewHolder(lifecycleOwner, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            familiarRecommendUsersViewHolder.j = c19447810w5.LIZJ;
            familiarRecommendUsersViewHolder.k = c19447810w5.LIZLLL;
            familiarRecommendUsersViewHolder.l = c19447810w5.LJ;
            Object pageOwner = this.C;
            Intrinsics.checkNotNullParameter(pageOwner, "pageOwner");
            familiarRecommendUsersViewHolder.o = pageOwner;
            Set<String> showIdSet = this.E;
            Intrinsics.checkNotNullParameter(showIdSet, "showIdSet");
            familiarRecommendUsersViewHolder.p = showIdSet;
            return familiarRecommendUsersViewHolder;
        }
        final View view = new View(parent.getContext());
        return new C19447310w0(view) { // from class: X.10w1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(view);
                Intrinsics.checkNotNullParameter(view, "itemView");
            }
        };
    }
}
