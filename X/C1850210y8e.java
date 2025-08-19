package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImShareFeedTypeExperiment;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.fastreply.SkyLightItemClickExperiment;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850210y8e extends C1850270y8k {
    public static final /* synthetic */ int Q = 0;
    public final ImageView N;

    /* renamed from: O, reason: collision with root package name */
    public String f3819O;
    public final C1850220y8f P;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String o2(Boolean bool) {
        return "mention_feed";
    }

    @Override // X.C1850270y8k, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final InterfaceC1849940y8D p2() {
        return this.P;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String t2() {
        return this.f3819O;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final Integer q2() {
        return 3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0y8f] */
    public C1850210y8e(View itemView) {
        super(itemView, null);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        this.N = imageView;
        this.f3819O = "mention_feed";
        if (imageView != null) {
            imageView.setImageResource(R.drawable.im_bg_mention_feed);
        }
        this.P = new C1850260y8j() { // from class: X.0y8f
            @Override // X.C1850260y8j, X.InterfaceC1849940y8D
            public final List<View> LJFF() {
                ArrayList arrayList = new ArrayList();
                C1850210y8e c1850210y8e = this.LIZIZ;
                ImageView imageView2 = c1850210y8e.N;
                if (imageView2 != null) {
                    arrayList.add(imageView2);
                }
                ImageView imageView3 = c1850210y8e.g;
                if (imageView3 != null) {
                    arrayList.add(imageView3);
                }
                RemoteImageView remoteImageView = c1850210y8e.h;
                if (remoteImageView != null) {
                    arrayList.add(remoteImageView);
                }
                return arrayList;
            }

            {
                super(this.LIZIZ);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void D2(Integer num) {
        Pair<Boolean, String> pair;
        String strLJIIL;
        if (!l2(this.f10837t)) {
            ImageView imageView = this.N;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
            if (recommendFriendsInfo != null) {
                j2(recommendFriendsInfo, getAdapterPosition());
                return;
            }
            return;
        }
        ImageView imageView2 = this.N;
        if (imageView2 != null) {
            imageView2.setVisibility(0);
        }
        RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
        Intrinsics.checkNotNull(recommendFriendsInfo2);
        Pair<Boolean, String> pairM2 = m2(recommendFriendsInfo2);
        HashMap<String, Pair<Boolean, String>> map = BaseUserViewHolder.E;
        if (map != null) {
            RecommendFriendsInfo recommendFriendsInfo3 = this.f10837t;
            if (recommendFriendsInfo3 == null || (strLJIIL = recommendFriendsInfo3.LJIIL()) == null) {
                strLJIIL = "";
            }
            pair = map.get(strLJIIL);
        } else {
            pair = null;
        }
        w2(pairM2, pair, num);
        RecommendFriendsInfo recommendFriendsInfo4 = this.f10837t;
        if (recommendFriendsInfo4 != null) {
            j2(recommendFriendsInfo4, getAdapterPosition());
        }
    }

    @Override // X.C1850270y8k, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void z2(View v) {
        Integer numLIZ;
        String strLJIILLIIL;
        String strLJIIL;
        int i;
        Intrinsics.checkNotNullParameter(v, "v");
        Integer numLIZ2 = SkyLightItemClickExperiment.LIZ();
        if ((numLIZ2 != null && numLIZ2.intValue() == 0) || ((numLIZ = SkyLightItemClickExperiment.LIZ()) != null && numLIZ.intValue() == 2)) {
            InterfaceC1740150vH8 interaction = PlatformAbility.LIZIZ.getInteraction();
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Bundle bundle = new Bundle();
            RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
            if (recommendFriendsInfo == null || (strLJIILLIIL = recommendFriendsInfo.LJIILLIIL(false)) == null) {
                strLJIILLIIL = "";
            }
            RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
            if (recommendFriendsInfo2 == null || (strLJIIL = recommendFriendsInfo2.LJIIL()) == null) {
                strLJIIL = "";
            }
            if ((((Number) ImShareFeedTypeExperiment.LIZ.getValue()).intValue() & 1) == 0) {
                i = 0;
            } else {
                i = 2;
            }
            interaction.LIZJ(context, bundle, strLJIILLIIL, strLJIIL, i);
            return;
        }
        super.z2(v);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder, com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void v2(int i, String text, String str, Integer num, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        super.v2(i, text, str, num, z);
    }
}
