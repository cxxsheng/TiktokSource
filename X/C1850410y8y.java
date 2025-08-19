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

/* renamed from: X.0y8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850410y8y extends BaseUserViewHolder {
    public static final /* synthetic */ int I = 0;
    public final ImageView F;
    public final String G;
    public final C1850400y8x H;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String o2(Boolean bool) {
        return "wish";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final InterfaceC1849940y8D p2() {
        return this.H;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final String t2() {
        return this.G;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public final void D2(Integer num) {
        Pair<Boolean, String> pair;
        String strLJIIL;
        if (!l2(this.f10837t)) {
            this.F.setVisibility(8);
            return;
        }
        this.F.setVisibility(0);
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
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0y8x] */
    public C1850410y8y(View itemView, C0B7U c0b7u) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.G = "birthday";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nlg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.F = imageView;
        imageView.setImageResource(R.drawable.im_ic_avatar_birthday_cake);
        imageView.setPadding(0, 0, 0, 0);
        this.v = c0b7u;
        this.H = new C1850260y8j() { // from class: X.0y8x
            @Override // X.C1850260y8j, X.InterfaceC1849940y8D
            public final List<View> LJFF() {
                ArrayList arrayList = new ArrayList();
                C1850410y8y c1850410y8y = this.LIZIZ;
                arrayList.add(c1850410y8y.F);
                ImageView imageView2 = c1850410y8y.g;
                if (imageView2 != null) {
                    arrayList.add(imageView2);
                }
                RemoteImageView remoteImageView = c1850410y8y.h;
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
}
