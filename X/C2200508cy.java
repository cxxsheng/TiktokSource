package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserCertInfo;
import com.ss.android.ugc.aweme.teen.base.ui.TeenAvatarImageWithVerify;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.search.api.model.TeenSearchRequestParam;
import com.ss.android.ugc.aweme.teen.search.ui.adapter.SearchUserViewHolder;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08cy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2200508cy extends BaseAdapter<User> {
    public final C08SP x;
    public TeenSearchRequestParam y;

    public C2200508cy(C08SP getSearchMobParams) {
        Intrinsics.checkNotNullParameter(getSearchMobParams, "getSearchMobParams");
        this.x = getSearchMobParams;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36ee, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new SearchUserViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder vh, int i) {
        SearchUserViewHolder searchUserViewHolder;
        String labelText;
        String labelText2;
        Intrinsics.checkNotNullParameter(vh, "vh");
        User user = null;
        if ((vh instanceof SearchUserViewHolder) && (searchUserViewHolder = (SearchUserViewHolder) vh) != null) {
            Object obj = this.mItems.get(i);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            User user2 = (User) obj;
            TeenSearchRequestParam teenSearchRequestParam = this.y;
            if (teenSearchRequestParam != null) {
                teenSearchRequestParam.getKeyword();
            }
            Intrinsics.checkNotNullParameter(user2, "user");
            searchUserViewHolder.b = user2;
            searchUserViewHolder.c = i;
            if (i == 0) {
                searchUserViewHolder.d = user2.getRequestId();
            }
            UserVerify userVerifyLJFF = ModelExtKt.LJFF(0, user2);
            TeenAvatarImageWithVerify teenAvatarImageWithVerify = searchUserViewHolder.e;
            if (teenAvatarImageWithVerify != null) {
                teenAvatarImageWithVerify.setTeenOverstepSize(0);
            }
            TeenAvatarImageWithVerify teenAvatarImageWithVerify2 = searchUserViewHolder.e;
            if (teenAvatarImageWithVerify2 != null) {
                teenAvatarImageWithVerify2.setUserData(userVerifyLJFF);
            }
            searchUserViewHolder.f.setText(user2.getNickname());
            UserCertInfo accountCertInfoStruct = user2.getAccountCertInfoStruct();
            if (accountCertInfoStruct != null) {
                labelText = accountCertInfoStruct.getLabelText();
            } else {
                labelText = null;
            }
            if (StringExtKt.isNotNullOrEmpty(labelText)) {
                DmtTextView dmtTextView = searchUserViewHolder.j;
                UserCertInfo accountCertInfoStruct2 = user2.getAccountCertInfoStruct();
                if (accountCertInfoStruct2 != null) {
                    labelText2 = accountCertInfoStruct2.getLabelText();
                } else {
                    labelText2 = null;
                }
                dmtTextView.setText(labelText2);
                searchUserViewHolder.j.setVisibility(0);
            } else {
                searchUserViewHolder.j.setVisibility(4);
            }
            searchUserViewHolder.h2();
            searchUserViewHolder.i2();
            C1298460jmj c1298460jmj = C1298460jmj.LIZ;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            User user3 = searchUserViewHolder.b;
            if (user3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("impr_id", user3.getRequestId());
            C882420Ycn c882420Ycn = C1972707hK.LIZ;
            User user4 = searchUserViewHolder.b;
            if (user4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LJFF(user4.getRequestId()));
            String requestId = searchUserViewHolder.d;
            if (requestId == null) {
                User user5 = searchUserViewHolder.b;
                if (user5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("user");
                    user5 = null;
                }
                requestId = user5.getRequestId();
            }
            eventMapBuilderNewBuilder.appendParam("search_id", requestId);
            User user6 = searchUserViewHolder.b;
            if (user6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user6 = null;
            }
            eventMapBuilderNewBuilder.appendParam("search_result_id", user6.getUid());
            eventMapBuilderNewBuilder.appendParam("rank", searchUserViewHolder.c);
            eventMapBuilderNewBuilder.appendParam("enter_from", "search_result");
            eventMapBuilderNewBuilder.appendParam("is_aladdin", 0);
            eventMapBuilderNewBuilder.appendParam("token_type", "person");
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) searchUserViewHolder.a.Hj());
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            c1298460jmj.onEvent("search_result_show", mapBuilder);
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_from", "search_result");
            User user7 = searchUserViewHolder.b;
            if (user7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("user");
                user7 = null;
            }
            eventMapBuilderNewBuilder2.appendParam("author_id", user7.getUid());
            String requestId2 = searchUserViewHolder.d;
            if (requestId2 == null) {
                User user8 = searchUserViewHolder.b;
                if (user8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("user");
                } else {
                    user = user8;
                }
                requestId2 = user.getRequestId();
            }
            eventMapBuilderNewBuilder2.appendParam("search_id", requestId2);
            eventMapBuilderNewBuilder2.appendParam("show_type", "author_card");
            Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
            c1298460jmj.onEvent("teen_author_card_show", mapBuilder2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder vh, int i, List<Object> payloads) {
        SearchUserViewHolder searchUserViewHolder;
        Intrinsics.checkNotNullParameter(vh, "vh");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindBasicViewHolder(vh, i);
            return;
        }
        if (!(vh instanceof SearchUserViewHolder) || (searchUserViewHolder = (SearchUserViewHolder) vh) == null) {
            return;
        }
        Object obj = this.mItems.get(i);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        User user = (User) obj;
        Intrinsics.checkNotNullParameter(user, "user");
        searchUserViewHolder.b = user;
        searchUserViewHolder.h2();
        searchUserViewHolder.i2();
    }
}
