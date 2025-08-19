package X;

import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850370y8u extends C1850330y8q {
    public static final /* synthetic */ int R = 0;

    /* renamed from: O, reason: collision with root package name */
    public final ImageView f3821O;
    public String P;
    public final C1850380y8v Q;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String o2(Boolean bool) {
        return "birthday";
    }

    @Override // X.C1850270y8k, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final InterfaceC1849940y8D p2() {
        return this.Q;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String t2() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void D2(Integer num) {
        Pair<Boolean, String> pair;
        String strLJIIL;
        if (!l2(this.f10837t)) {
            ImageView imageView = this.f3821O;
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f3821O;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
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
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0y8v] */
    public C1850370y8u(View itemView, C0B7U callback) {
        super(itemView, callback);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        this.f3821O = imageView;
        this.P = "birthday";
        if (imageView != null) {
            imageView.setImageResource(R.drawable.im_ic_avatar_birthday_cake);
            imageView.setPadding(0, 0, 0, 0);
        }
        this.v = callback;
        this.Q = new C1850260y8j() { // from class: X.0y8v
            @Override // X.C1850260y8j, X.InterfaceC1849940y8D
            public final List<View> LJFF() {
                ArrayList arrayList = new ArrayList();
                C1850370y8u c1850370y8u = this.LIZIZ;
                ImageView imageView2 = c1850370y8u.g;
                if (imageView2 != null) {
                    arrayList.add(imageView2);
                }
                RemoteImageView remoteImageView = c1850370y8u.h;
                if (remoteImageView != null) {
                    arrayList.add(remoteImageView);
                }
                ImageView imageView3 = c1850370y8u.f3821O;
                if (imageView3 != null) {
                    arrayList.add(imageView3);
                }
                return arrayList;
            }

            {
                super(this.LIZIZ);
            }
        };
    }
}
