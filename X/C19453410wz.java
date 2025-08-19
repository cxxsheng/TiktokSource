package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.Position;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.friends.recommendlist.viewholder.RawSearchUserListItemViewHolder;
import com.ss.android.ugc.aweme.friends.ui.RawFindFriendsFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10wz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19453410wz extends BaseAdapter<SearchUser> {
    public final LifecycleOwner x;
    public String y;
    public final Set<String> z;

    public C19453410wz(RawFindFriendsFragment owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.x = owner;
        this.z = new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.BaseAdapter
    public final void setData(final List<SearchUser> list) {
        if (list != 0 && !list.isEmpty()) {
            final List listEmptyList = this.mItems;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.mItems = list;
            if (listEmptyList != null && !listEmptyList.isEmpty()) {
                DiffUtil.calculateDiff(new DiffUtil.Callback(listEmptyList, list) { // from class: X.10x0
                    public final List<SearchUser> a;
                    public final List<SearchUser> b;

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getNewListSize() {
                        return this.b.size();
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final int getOldListSize() {
                        return this.a.size();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(listEmptyList, "oldList");
                        Intrinsics.checkNotNullParameter(list, "newList");
                        this.a = listEmptyList;
                        this.b = list;
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areContentsTheSame(int i, int i2) {
                        return Intrinsics.areEqual(this.a.get(i).getUser(), this.b.get(i2).getUser());
                    }

                    @Override // androidx.recyclerview.widget.DiffUtil.Callback
                    public final boolean areItemsTheSame(int i, int i2) {
                        String uid;
                        SearchUser searchUser = this.a.get(i);
                        SearchUser searchUser2 = this.b.get(i2);
                        User user = searchUser.getUser();
                        String uid2 = null;
                        if (user != null) {
                            uid = user.getUid();
                        } else {
                            uid = null;
                        }
                        User user2 = searchUser2.getUser();
                        if (user2 != null) {
                            uid2 = user2.getUid();
                        }
                        return Intrinsics.areEqual(uid, uid2);
                    }
                }).dispatchUpdatesTo(this);
                if (this.mShowFooter) {
                    notifyItemChanged(getItemCount() - 1);
                    return;
                }
                return;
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

    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView.ViewHolder r13) {
        /*
            r12 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            super.onViewAttachedToWindow(r13)
            X.1164 r0 = X.AnonymousClass1164.LIZIZ
            X.0W5j r0 = r0.LJIIJJI()
            com.ss.android.ugc.aweme.setting.PrivacySettingManager r0 = r0.LJIIIIZZ()
            boolean r0 = r0.canBeSearchedByPhoneNumberEnable()
            if (r0 == 0) goto L9c
            boolean r0 = r13 instanceof com.ss.android.ugc.aweme.friends.recommendlist.viewholder.RawSearchUserListItemViewHolder
            r4 = 0
            if (r0 == 0) goto L9c
            java.util.List<T> r1 = r12.mItems
            java.lang.String r0 = "getData(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r13.getAdapterPosition()
            java.lang.Object r3 = kotlin.collections.CollectionsKt.getOrNull(r1, r0)
            com.ss.android.ugc.aweme.discover.model.SearchUser r3 = (com.ss.android.ugc.aweme.discover.model.SearchUser) r3
            java.util.Set<java.lang.String> r2 = r12.z
            java.lang.String r1 = ""
            if (r3 == 0) goto L40
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getUser()
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.getUid()
            if (r0 != 0) goto L41
        L40:
            r0 = r1
        L41:
            boolean r0 = r2.add(r0)
            if (r0 == 0) goto L9c
            java.lang.String r5 = "search_user_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = r12.y
            if (r0 == 0) goto L52
            r1 = r0
        L52:
            java.lang.String r0 = "search_keyword"
            r2.appendParam(r0, r1)
            if (r3 == 0) goto L9f
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getUser()
            if (r0 == 0) goto L9f
            java.lang.String r1 = r0.getUid()
        L63:
            java.lang.String r0 = "to_user_id"
            r2.appendParam(r0, r1)
            if (r3 == 0) goto L78
            com.ss.android.ugc.aweme.profile.model.User r0 = r3.getUser()
            if (r0 == 0) goto L78
            int r0 = r0.getFollowStatus()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L78:
            java.lang.String r0 = "relation_tag"
            r2.appendParam(r0, r4)
            if (r3 == 0) goto L9d
            boolean r0 = r3.isRedPhoneNumber()
            r1 = 1
            if (r0 != r1) goto L9d
        L86:
            java.lang.String r0 = "is_from_phone_num"
            r2.appendParam(r0, r1)
            java.util.Map r6 = r2.builder()
            java.lang.String r7 = "com.ss.android.ugc.aweme.friends.recommendlist.adapter.RawSearchUserListAdapter"
            java.lang.String r8 = "com.ss.android.ugc.aweme.friends.recommendlist.adapter.RawSearchUserListAdapter"
            java.lang.String r9 = "onViewAttachedToWindow"
            java.lang.String r10 = "(Landroidx/recyclerview/widget/RecyclerView$ViewHolder;)V"
            java.lang.String r11 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r5, r6, r7, r8, r9, r10, r11)
        L9c:
            return
        L9d:
            r1 = 0
            goto L86
        L9f:
            r1 = r4
            goto L63
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19453410wz.onViewAttachedToWindow(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new RawSearchUserListItemViewHolder(this.x, parent);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) throws Resources.NotFoundException {
        List<Position> position;
        String uniqueId;
        boolean z;
        String bindPhone;
        TextView textView;
        Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.friends.recommendlist.viewholder.RawSearchUserListItemViewHolder");
        RawSearchUserListItemViewHolder rawSearchUserListItemViewHolder = (RawSearchUserListItemViewHolder) viewHolder;
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        SearchUser searchUser = (SearchUser) obj;
        rawSearchUserListItemViewHolder.getClass();
        Intrinsics.checkNotNullParameter(searchUser, "searchUser");
        rawSearchUserListItemViewHolder.k = searchUser;
        User user = searchUser.getUser();
        if (user != null) {
            ((C19442610vF) rawSearchUserListItemViewHolder.i.getValue()).LJ(user);
            TextView textView2 = rawSearchUserListItemViewHolder.e;
            Context context = rawSearchUserListItemViewHolder.b.getContext();
            String strLIZIZ = UserNameUtils.LIZIZ(user, "");
            if (UserNameUtils.LIZLLL(user).length() > 0) {
                position = searchUser.getRemarkPosition();
            } else {
                position = searchUser.getPosition();
            }
            textView2.setText(C1345890l1E.LIZLLL(context, 0, position, strLIZIZ));
            if (TextUtils.isEmpty(user.getUniqueId())) {
                uniqueId = user.getShortId();
            } else {
                uniqueId = user.getUniqueId();
            }
            String string = rawSearchUserListItemViewHolder.itemView.getContext().getResources().getString(R.string.__res_0x7f110ac3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, "%1", 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                iIndexOf$default = 0;
            }
            String str = String.format(string, Arrays.copyOf(new Object[]{uniqueId}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            rawSearchUserListItemViewHolder.f.setText(C1345890l1E.LIZLLL(rawSearchUserListItemViewHolder.b.getContext(), iIndexOf$default, searchUser.getUniqidPosition(), str));
            if (AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().canBeSearchedByPhoneNumberEnable() && searchUser.isRedPhoneNumber()) {
                User user2 = searchUser.getUser();
                if (user2 != null) {
                    bindPhone = user2.getBindPhone();
                } else {
                    bindPhone = null;
                }
                if (StringExtKt.isNotNullOrEmpty(bindPhone) && (textView = rawSearchUserListItemViewHolder.f) != null) {
                    String string2 = rawSearchUserListItemViewHolder.itemView.getContext().getResources().getString(R.string.__res_0x7f1133df);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str2 = String.format(string2, Arrays.copyOf(new Object[]{user.getBindPhone()}, 1));
                    Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                    textView.setText(str2);
                }
            }
            String string3 = rawSearchUserListItemViewHolder.itemView.getContext().getResources().getString(R.string.__res_0x7f112f04);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            TextView textView3 = rawSearchUserListItemViewHolder.g;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1HGI.LIZ(user.getFollowerCount()));
            sb.append("");
            String str3 = String.format(string3, Arrays.copyOf(new Object[]{StringBuilderCache.release(sb)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            textView3.setText(str3);
            rawSearchUserListItemViewHolder.b.setUserData(new UserVerify(user.getAvatarThumb(), user.getCustomVerify(), user.getEnterpriseVerifyReason(), Integer.valueOf(user.getVerificationType()), user.getWeiboVerify(), user.getAccountCertInfoStruct()));
            rawSearchUserListItemViewHolder.h.setVisibility(0);
            if (UserNameUtils.LIZLLL(user).length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                rawSearchUserListItemViewHolder.h.setText(new SpannableStringBuilder().append((CharSequence) new SpannableString(ViewUtils.getActivity(rawSearchUserListItemViewHolder.itemView).getString(R.string.__res_0x7f113293))).append((CharSequence) C1345890l1E.LIZLLL(rawSearchUserListItemViewHolder.b.getContext(), 0, searchUser.getPosition(), user.getNickname())));
            } else if (TextUtils.isEmpty(user.getSignature())) {
                if (rawSearchUserListItemViewHolder.j) {
                    rawSearchUserListItemViewHolder.h.setVisibility(8);
                } else {
                    rawSearchUserListItemViewHolder.h.setText(R.string.__res_0x7f1183d5);
                }
            } else {
                rawSearchUserListItemViewHolder.h.setText(user.getSignature());
            }
            if (C10W6.LJIIIZ()) {
                rawSearchUserListItemViewHolder.d.setVisibility(8);
            }
            if (user.isLive() && C939240aRL.LIZ()) {
                C930890aDs.LJIIIZ(user.roomId, user.getUid(), rawSearchUserListItemViewHolder.h2().Zk1().LIZJ, user.getRequestId(), "");
                rawSearchUserListItemViewHolder.b.LJII(true);
                rawSearchUserListItemViewHolder.c.setVisibility(0);
            } else {
                rawSearchUserListItemViewHolder.b.LJII(false);
                rawSearchUserListItemViewHolder.c.setVisibility(8);
            }
            Set<String> set = C1221800hn5.LIZ;
            String uid = user.getUid();
            if (uid != null) {
                C1221800hn5.LIZ.add(uid);
            }
        }
    }
}
