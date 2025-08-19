package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendSubIcon;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendUserResponse;
import com.ss.android.ugc.aweme.im.sdk.relations.fastreply.SkyLightItemClickExperiment;
import com.ss.android.ugc.aweme.message2.onlinelist.TopOnlineLogic;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y9G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850590y9G extends C1850270y8k {

    /* renamed from: O, reason: collision with root package name */
    public static WeakReference<View> f3822O;
    public final AppCompatTextView N;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void F2(Integer num) {
        D2(num);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String o2(Boolean bool) {
        String strLJIIIZ;
        RecommendFriendSubIcon recommendFriendSubIconLJIILJJIL;
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo != null && (recommendFriendSubIconLJIILJJIL = recommendFriendsInfo.LJIILJJIL()) != null) {
            strLJIIIZ = recommendFriendSubIconLJIILJJIL.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        if (TextUtils.isEmpty(strLJIIIZ)) {
            return "recommend";
        }
        return strLJIIIZ;
    }

    @Override // X.C1850270y8k, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void z2(View v) {
        Integer numLIZ;
        String imprId;
        List<Long> listLLJLILLLLZIIL;
        String strJoinToString$default;
        LogPbBean logPb;
        Intrinsics.checkNotNullParameter(v, "v");
        Integer numLIZ2 = SkyLightItemClickExperiment.LIZ();
        if ((numLIZ2 != null && numLIZ2.intValue() == 2) || ((numLIZ = SkyLightItemClickExperiment.LIZ()) != null && numLIZ.intValue() == 0)) {
            TopOnlineLogic.Companion.getClass();
            RecommendUserResponse recommendUserResponse = TopOnlineLogic.recommendUserResponse;
            String str = "";
            if (recommendUserResponse == null || (logPb = recommendUserResponse.getLogPb()) == null || (imprId = logPb.getImprId()) == null) {
                imprId = "";
            }
            C0B7U c0b7u = this.v;
            if (c0b7u != null && (listLLJLILLLLZIIL = c0b7u.LLJLILLLLZIIL()) != null && (!listLLJLILLLLZIIL.isEmpty()) && (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(listLLJLILLLLZIIL, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null)) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(strJoinToString$default);
                sb.append(']');
                String strRelease = StringBuilderCache.release(sb);
                if (strRelease != null) {
                    str = strRelease;
                }
            }
            RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1850580y9F.LIZ(recommendFriendsInfo, context, Integer.valueOf(h2()), this.A, imprId, str);
            return;
        }
        super.z2(v);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0053  */
    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D2(java.lang.Integer r9) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1850590y9G.D2(java.lang.Integer):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850590y9G(View itemView, C0B7U c0b7u) {
        super(itemView, c0b7u);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_description);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        AppCompatTextView appCompatTextView = (AppCompatTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.N = appCompatTextView;
        appCompatTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.white));
        appCompatTextView.setBackgroundResource(R.drawable.im_bg_session_chatroom);
        this.v = c0b7u;
    }
}
