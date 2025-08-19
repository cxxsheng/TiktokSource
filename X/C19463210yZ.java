package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.follow.view.MultiLabelView;
import com.ss.android.ugc.aweme.following.refactor.SelfFollowingItemViewHolderRefactor;
import com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment;
import com.ss.android.ugc.aweme.following.ui.moreOption.MoreOptionManager;
import com.ss.android.ugc.aweme.profile.model.FollowListInformationStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserInfoFollowLabel;
import com.ss.android.ugc.aweme.relation.UserCallbackType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10yZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19463210yZ extends BaseAdapter<Object> {
    public final boolean A;
    public final Lazy B;
    public final MoreOptionManager C;
    public final FragmentActivity x;
    public final Fragment y;
    public final boolean z;

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        if (super.getBasicItemCount() == 0) {
            return 0;
        }
        return super.getBasicItemCount();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        if (i < 0) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        Object obj = this.mItems.get(i);
        if (obj instanceof AnonymousClass1106) {
            return ((AnonymousClass1106) obj).LIZ;
        }
        if (obj instanceof C0XKX) {
            return ((C0XKX) obj).LIZ;
        }
        return 0;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        AbstractC19466110z2 abstractC19466110z2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof AbstractC19466110z2) && (abstractC19466110z2 = (AbstractC19466110z2) holder) != null) {
            abstractC19466110z2.s = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(final List<Object> list) {
        AnonymousClass1106 anonymousClass1106;
        User user;
        if (list != null && !list.isEmpty()) {
            final List listEmptyList = this.mItems;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.mItems = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
            if (listEmptyList != null && !listEmptyList.isEmpty()) {
                Keva keva = C111Q.LIZ;
                if (C111Q.LJIIIIZZ) {
                    notifyDataSetChanged();
                    return;
                }
                Object obj = listEmptyList.get(0);
                if ((obj instanceof AnonymousClass1106) && (anonymousClass1106 = (AnonymousClass1106) obj) != null && (user = anonymousClass1106.LIZIZ) != null && user.isCache) {
                    notifyDataSetChanged();
                    return;
                } else {
                    DiffUtil.calculateDiff(new DiffUtil.Callback(listEmptyList, list) { // from class: X.10ye
                        public final List<Object> a;
                        public final List<Object> b;

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final int getNewListSize() {
                            return this.b.size();
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final int getOldListSize() {
                            return this.a.size();
                        }

                        {
                            Intrinsics.checkNotNullParameter(listEmptyList, "oldList");
                            Intrinsics.checkNotNullParameter(list, "newList");
                            this.a = listEmptyList;
                            this.b = list;
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final boolean areContentsTheSame(int i, int i2) {
                            Object obj2 = this.a.get(i);
                            Object obj3 = this.b.get(i2);
                            if ((obj2 instanceof AnonymousClass1106) && (obj3 instanceof AnonymousClass1106)) {
                                return Intrinsics.areEqual(((AnonymousClass1106) obj2).LIZIZ, ((AnonymousClass1106) obj3).LIZIZ);
                            }
                            return Intrinsics.areEqual(obj2, obj3);
                        }

                        @Override // androidx.recyclerview.widget.DiffUtil.Callback
                        public final boolean areItemsTheSame(int i, int i2) {
                            Object obj2 = this.a.get(i);
                            Object obj3 = this.b.get(i2);
                            if ((obj2 instanceof AnonymousClass1106) && (obj3 instanceof AnonymousClass1106)) {
                                return Intrinsics.areEqual(((AnonymousClass1106) obj2).LIZIZ.getUid(), ((AnonymousClass1106) obj3).LIZIZ.getUid());
                            }
                            return Intrinsics.areEqual(obj2, obj3);
                        }
                    }).dispatchUpdatesTo(this);
                    return;
                }
            }
            notifyDataSetChanged();
            return;
        }
        List<T> list2 = this.mItems;
        if (list2 != 0) {
            list2.clear();
        }
        notifyDataSetChanged();
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        String str;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Fragment fragment = this.y;
        C1299610joa c1299610joa = ((C19454010x5) this.B.getValue()).f;
        if (c1299610joa == null || (str = c1299610joa.LIZ) == null) {
            str = "";
        }
        if (i != 0) {
            if (i != 7 && i != 9 && i != 12 && i != 15) {
                if (i != Integer.MAX_VALUE) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1208, parent, false);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    return new SelfFollowingItemViewHolderRefactor(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, fragment, str, this, this.A, this.C);
                }
                Intrinsics.checkNotNull(null);
                return new RecyclerView.ViewHolder() { // from class: X.10yr
                };
            }
            return new C0XKV(parent);
        }
        if (this.z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1208, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            return new SelfFollowingItemViewHolderRefactor(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, fragment, str, this, this.A, this.C);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11fe, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
        return new C19463410yb(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, fragment, str, this, this.A);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        FollowListInformationStruct followListInfoStruct;
        List<UserInfoFollowLabel> followLabelList;
        double d;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (C3108012h.LIZ && i == getItemCount() - 20) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.RelationUser");
            if (!((AnonymousClass1106) obj).LIZIZ.isCache) {
                Fragment fragment = this.y;
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment");
                ((FollowingRelationFragment) fragment).onLoadMore();
            }
        }
        int basicItemViewType = getBasicItemViewType(i);
        if (basicItemViewType != 0) {
            if (basicItemViewType != 7 && basicItemViewType != 9 && basicItemViewType != 12 && basicItemViewType != 15) {
                return;
            }
            Object obj2 = this.mItems.get(i);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.RelationStatusItem");
            ((C0XKV) holder).j2((C0XKX) obj2);
            return;
        }
        boolean z = true;
        Pair<Boolean, String> pair = null;
        if (this.z) {
            SelfFollowingItemViewHolderRefactor selfFollowingItemViewHolderRefactor = (SelfFollowingItemViewHolderRefactor) holder;
            Object obj3 = this.mItems.get(i);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.RelationUser");
            User data = ((AnonymousClass1106) obj3).LIZIZ;
            selfFollowingItemViewHolderRefactor.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            C19460710yA<C19463010yX> c19460710yA = selfFollowingItemViewHolderRefactor.d;
            C19463010yX c19463010yX = new C19463010yX(data, selfFollowingItemViewHolderRefactor.getAdapterPosition());
            c19463010yX.LIZJ = selfFollowingItemViewHolderRefactor.j2();
            c19460710yA.LIZLLL(c19463010yX);
            selfFollowingItemViewHolderRefactor.l = data;
            CharSequence text = selfFollowingItemViewHolderRefactor.i.getText();
            if ((((text == null || text.length() == 0) && (data.getFollowingListEntranceInfoStruct() == null || C1217910hgo.LIZ())) || C3192015n.LIZ || data.isCache) && ((followListInfoStruct = data.getFollowListInfoStruct()) == null || (followLabelList = followListInfoStruct.getFollowLabelList()) == null || followLabelList.isEmpty())) {
                C1214150hak.LJIIIIZZ(selfFollowingItemViewHolderRefactor.j, 0);
            } else {
                C1214150hak.LJIIIIZZ(selfFollowingItemViewHolderRefactor.j, UnitUtils.dp2px(16.0d));
            }
            MultiLabelView multiLabelView = selfFollowingItemViewHolderRefactor.k;
            Intrinsics.checkNotNullExpressionValue(multiLabelView, "multiLabelView");
            ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
            Intrinsics.checkNotNullExpressionValue(iLargeFontModeServiceLIZ, "getService(...)");
            if (iLargeFontModeServiceLIZ.getCurrentFontScale() > FontMode.StandardFont100.getFontScale()) {
                d = 11.0d;
            } else {
                d = 14.0d;
            }
            int iDp2px = UnitUtils.dp2px(d);
            View viewLIZJ = multiLabelView.LIZJ("tag_loyal_fan");
            if (viewLIZJ != null) {
                C1214150hak.LJFF(viewLIZJ, iDp2px);
                C05XK.LIZ(viewLIZJ, 0, UnitUtils.dp2px(12.0d), 0, 0);
            }
            View viewLIZJ2 = multiLabelView.LIZJ("tag_fans_club");
            if (viewLIZJ2 != null) {
                C1214150hak.LJFF(viewLIZJ2, iDp2px);
                C05XK.LIZ(viewLIZJ2, 0, UnitUtils.dp2px(12.0d), 0, 0);
            }
            View viewLIZJ3 = multiLabelView.LIZJ("tag_vip");
            if (viewLIZJ3 == null) {
                return;
            }
            C1214150hak.LJFF(viewLIZJ3, iDp2px);
            C05XK.LIZ(viewLIZJ3, 0, UnitUtils.dp2px(12.0d), 0, 0);
            return;
        }
        C19463410yb c19463410yb = (C19463410yb) holder;
        Object obj4 = this.mItems.get(i);
        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.RelationUser");
        User data2 = ((AnonymousClass1106) obj4).LIZIZ;
        c19463410yb.getClass();
        Intrinsics.checkNotNullParameter(data2, "data");
        if (c19463410yb.getAdapterPosition() == 0) {
            int iDp2px2 = UnitUtils.dp2px(8.0d);
            ViewGroup.LayoutParams layoutParams = c19463410yb.itemView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = iDp2px2;
            }
        }
        c19463410yb.d.LIZLLL(new C19463010yX(data2, c19463410yb.getAdapterPosition()));
        Map<Integer, String> map = C19460310y6.LIZ;
        String str = c19463410yb.e;
        C19460910yC c19460910yCLIZ = c19463410yb.d.LIZLLL.LIZ();
        if (c19460910yCLIZ != null) {
            pair = c19460910yCLIZ.LJ;
        }
        C19460310y6.LJIJI(data2, "other_following", str, pair, false, null);
        boolean zIsUserCancelled = data2.isUserCancelled();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c19463410yb.itemView, R.id.clf).getVisibility() != 0) {
            z = false;
        }
        C19460310y6.LJJIII(zIsUserCancelled, z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        String str;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        for (Object obj : payloads) {
            if ((obj instanceof String) && (str = (String) obj) != null && getBasicItemViewType(i) == 0) {
                if (this.z) {
                    SelfFollowingItemViewHolderRefactor selfFollowingItemViewHolderRefactor = (SelfFollowingItemViewHolderRefactor) holder;
                    Object obj2 = this.mItems.get(i);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.RelationUser");
                    User data = ((AnonymousClass1106) obj2).LIZIZ;
                    selfFollowingItemViewHolderRefactor.getClass();
                    Intrinsics.checkNotNullParameter(data, "data");
                    C19460710yA<C19463010yX> c19460710yA = selfFollowingItemViewHolderRefactor.d;
                    C19463010yX c19463010yX = new C19463010yX(data, selfFollowingItemViewHolderRefactor.getAdapterPosition());
                    c19463010yX.LIZJ = selfFollowingItemViewHolderRefactor.j2();
                    c19460710yA.LIZJ(c19463010yX, str);
                } else {
                    AbstractC19463610yd abstractC19463610yd = (AbstractC19463610yd) holder;
                    Object obj3 = this.mItems.get(i);
                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.RelationUser");
                    User data2 = ((AnonymousClass1106) obj3).LIZIZ;
                    abstractC19463610yd.getClass();
                    Intrinsics.checkNotNullParameter(data2, "data");
                    abstractC19463610yd.d.LIZJ(new C19463010yX(data2, abstractC19463610yd.getAdapterPosition()), str);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19463210yZ(FragmentActivity activity, FollowingRelationFragment parent, boolean z, boolean z2) {
        String str;
        super(false);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.x = activity;
        this.y = parent;
        this.z = z;
        this.A = z2;
        this.B = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 262));
        new C194818113t(C08CP.LIZ(new ALambdaS922S0100000_38(this, 419)), new InterfaceC194819113u() { // from class: X.10yh
            @Override // X.InterfaceC194819113u
            public final /* synthetic */ void LIZIZ(User user, UserCallbackType userCallbackType) {
            }

            @Override // X.InterfaceC194819113u
            public final User LIZ(String str2) {
                Object next;
                AnonymousClass1106 anonymousClass1106;
                Collection collection = this.LIZ.mItems;
                if (collection != null) {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        if ((next instanceof AnonymousClass1106) && Intrinsics.areEqual(((AnonymousClass1106) next).LIZIZ.getUid(), str2)) {
                            break;
                        }
                    }
                    next = null;
                } else {
                    next = null;
                }
                if (!(next instanceof AnonymousClass1106) || (anonymousClass1106 = (AnonymousClass1106) next) == null) {
                    return null;
                }
                return anonymousClass1106.LIZIZ;
            }
        });
        if (z) {
            str = "following";
        } else {
            str = "other_following";
        }
        this.C = MoreOptionManager.Companion.LIZ(activity, parent, str, "", "personal_homepage", MoreOptionManager.Companion.LIZJ());
    }
}
