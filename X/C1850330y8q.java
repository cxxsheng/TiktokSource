package X;

import android.content.Context;
import android.view.View;
import com.bytedance.dux.tools.ContextExtKt;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.VirtualAvatarGuest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1850330y8q extends C1850270y8k {
    public static final /* synthetic */ int N = 0;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder
    public final int G2() {
        VirtualAvatarGuest virtualAvatarGuestLJIJ;
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo != null && (virtualAvatarGuestLJIJ = recommendFriendsInfo.LJIJ()) != null && virtualAvatarGuestLJIJ.LIZIZ() != null) {
            return 1;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public void u2() {
        String strLJIIL;
        boolean z;
        boolean z2;
        String str;
        String str2;
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        if (recommendFriendsInfo == null) {
            return;
        }
        if (recommendFriendsInfo.LJIJJLI()) {
            strLJIIL = recommendFriendsInfo.LJII();
        } else {
            strLJIIL = recommendFriendsInfo.LJIIL();
        }
        String strLJII = null;
        int iLJIJI = UserActiveStatusManager.LJIJI(strLJIIL, null, recommendFriendsInfo.LJIJJLI());
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        int i = 0;
        if (iLJIJI > 0) {
            z = true;
        } else {
            z = false;
        }
        String strO2 = o2(Boolean.valueOf(z));
        RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
        if (recommendFriendsInfo2 != null && recommendFriendsInfo2.LJJIFFI()) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str3 = "";
        if (z2) {
            str = "private";
        } else {
            RecommendFriendsInfo recommendFriendsInfo3 = this.f10837t;
            if (recommendFriendsInfo3 == null || !recommendFriendsInfo3.LJIJJLI()) {
                str = "";
            } else {
                str = "group";
            }
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJIL(iLJIJI, "online_dot");
        c1849320y7D.LJJIFFI("chat_type", str);
        RecommendFriendsInfo recommendFriendsInfo4 = this.f10837t;
        if (recommendFriendsInfo4 != null) {
            strLJII = recommendFriendsInfo4.LJII();
        }
        c1849320y7D.LJJIFFI("to_conversation_id", strLJII);
        RecommendFriendsInfo recommendFriendsInfo5 = this.f10837t;
        if (recommendFriendsInfo5 == null || (str2 = recommendFriendsInfo5.v) == null) {
            str2 = "";
        }
        c1849320y7D.LJJIFFI("request_id", str2);
        RemoteImageView remoteImageView = this.o;
        if (remoteImageView != null && remoteImageView.getVisibility() == 0) {
            i = 1;
        }
        c1849320y7D.LJIL(i, "has_avatar");
        c1849320y7D.LJIL(G2(), "has_emotion");
        c1849320y7D.LJIL(getAdapterPosition() + 1, "index");
        String str4 = this.s;
        if (str4 != null) {
            str3 = str4;
        }
        c1849320y7D.LJJIFFI("to_user_id", str3);
        c1849320y7D.LJJIFFI("type", "friend");
        c1849320y7D.LJJIFFI("awe_type", strO2);
        c1849320y7D.LJJIFFI("click_type", "cell");
        c1849320y7D.LJJIFFI("content_type", C1851580yAr.LIZ(this.f10837t));
        C1736950vBy c1736950vByLIZJ = C579310Mh4.LIZJ();
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ContextExtKt.LIZ(context);
        c1736950vByLIZJ.getClass();
        c1849320y7D.LJJIFFI("message_page_from", C1850840y9f.LIZ);
        C1866710yZG.LJFF("online_board_cell_click", c1849320y7D.builder());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850330y8q(View itemView, C0B7U callback) {
        super(itemView, callback);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
