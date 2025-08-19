package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.base.ui.TeenAvatarImageWithVerify;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2200608cz extends BaseAdapter<User> {
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        return 1;
    }

    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Collection collection = this.mItems;
        Intrinsics.checkNotNullExpressionValue(collection, "getData(...)");
        User user = null;
        int i = -1;
        int i2 = 0;
        for (Object obj : collection) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            User user2 = (User) obj;
            if (Intrinsics.areEqual(user2.getUid(), event.getUid())) {
                i = i2;
                user = user2;
            }
            i2 = i3;
        }
        if (user != null) {
            if (ModelExtKt.LJII(user) != event.getBlock()) {
                if (event.getBlock()) {
                    user.setMinorBlockStatus(1);
                } else {
                    user.setMinorBlockStatus(0);
                }
            }
            if (ModelExtKt.LJIIIZ(user) == event.getSubscribe()) {
                return;
            }
            if (event.getSubscribe()) {
                user.setMinorSubscribeStatus(1);
            } else {
                user.setMinorSubscribeStatus(0);
            }
            notifyItemChanged(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36be, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C2198408cd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder vh, int i) {
        C2198408cd c2198408cd;
        Intrinsics.checkNotNullParameter(vh, "vh");
        if ((vh instanceof C2198408cd) && (c2198408cd = (C2198408cd) vh) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            User user = (User) obj;
            Intrinsics.checkNotNullParameter(user, "user");
            c2198408cd.a = user;
            UserVerify userVerifyLJFF = ModelExtKt.LJFF(0, user);
            TeenAvatarImageWithVerify teenAvatarImageWithVerify = c2198408cd.b;
            if (teenAvatarImageWithVerify != null) {
                teenAvatarImageWithVerify.setVerifyIconSize((int) UIUtils.dip2Px(UiExtKt.LJI(), 16.0f));
            }
            TeenAvatarImageWithVerify teenAvatarImageWithVerify2 = c2198408cd.b;
            if (teenAvatarImageWithVerify2 != null) {
                teenAvatarImageWithVerify2.setTeenOverstepSize(0);
            }
            TeenAvatarImageWithVerify teenAvatarImageWithVerify3 = c2198408cd.b;
            if (teenAvatarImageWithVerify3 != null) {
                teenAvatarImageWithVerify3.setUserData(userVerifyLJFF);
            }
            c2198408cd.c.setText(user.getNickname());
            c2198408cd.h2();
        }
    }
}
