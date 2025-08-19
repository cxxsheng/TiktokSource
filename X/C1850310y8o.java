package X;

import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.fastreply.SkyLightItemClickExperiment;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y8o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850310y8o extends C1850270y8k {
    public static final /* synthetic */ int P = 0;
    public final ImageView N;

    /* renamed from: O, reason: collision with root package name */
    public final C1850300y8n f3820O;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String o2(Boolean bool) {
        return "birthday";
    }

    @Override // X.C1850270y8k, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final InterfaceC1849940y8D p2() {
        return this.f3820O;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void D2(Integer num) {
        Pair<Boolean, String> pair;
        String strLJIIL;
        Integer numLIZ = SkyLightItemClickExperiment.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 0) {
            if (!l2(this.f10837t)) {
                this.N.setVisibility(8);
                return;
            }
            this.N.setVisibility(0);
        } else {
            this.N.setVisibility(8);
        }
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        Intrinsics.checkNotNull(recommendFriendsInfo);
        Pair<Boolean, String> pairM2 = m2(recommendFriendsInfo);
        HashMap<String, Pair<Boolean, String>> map = BaseUserViewHolder.E;
        if (map != null) {
            RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
            if (recommendFriendsInfo2 == null || (strLJIIL = recommendFriendsInfo2.LJIIL()) == null) {
                strLJIIL = "";
            }
            pair = map.get(strLJIIL);
        } else {
            pair = null;
        }
        w2(pairM2, pair, num);
        RecommendFriendsInfo recommendFriendsInfo3 = this.f10837t;
        if (recommendFriendsInfo3 != null) {
            j2(recommendFriendsInfo3, getAdapterPosition());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0y8n] */
    public C1850310y8o(View itemView, C0B7U callback) {
        super(itemView, callback);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.N = imageView;
        imageView.setImageResource(R.drawable.im_ic_avatar_birthday_cake);
        imageView.setPadding(0, 0, 0, 0);
        this.v = callback;
        this.f3820O = new C1850280y8l() { // from class: X.0y8n
            @Override // X.C1850260y8j, X.InterfaceC1849940y8D
            public final List<View> LJFF() {
                ArrayList arrayList = new ArrayList();
                C1850310y8o c1850310y8o = this.LIZJ;
                ImageView imageView2 = c1850310y8o.g;
                if (imageView2 != null) {
                    arrayList.add(imageView2);
                }
                RemoteImageView remoteImageView = c1850310y8o.h;
                if (remoteImageView != null) {
                    arrayList.add(remoteImageView);
                }
                arrayList.add(c1850310y8o.N);
                return arrayList;
            }

            {
                super(this.LIZJ);
            }
        };
    }
}
