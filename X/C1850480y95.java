package X;

import android.content.Context;
import android.view.View;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;

/* renamed from: X.0y95, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850480y95 implements InterfaceC1849730y7s {
    public final /* synthetic */ C1850490y96 LIZ;
    public final /* synthetic */ IMContact LIZIZ;
    public final /* synthetic */ RecommendFriendsInfo LIZJ;

    @Override // X.InterfaceC1849730y7s
    public final void LIZ() {
        Context context;
        View view = this.LIZ.LIZIZ;
        if (view != null && (context = view.getContext()) != null) {
            C1745020vOz.LJII(context, R.string.__res_0x7f11483f, 0, 12);
        }
    }

    @Override // X.InterfaceC1849730y7s
    public final void postSuccess() {
        boolean z;
        String str;
        String strLJJIL;
        String strLJIILLIIL;
        View view;
        Context context;
        RecommendFriendsInfo recommendFriendsInfo;
        RecommendFriendsInfo recommendFriendsInfo2 = this.LIZ.LIZ;
        if (recommendFriendsInfo2 != null && recommendFriendsInfo2.LJJIFFI()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        if (z) {
            str = "private";
        } else {
            RecommendFriendsInfo recommendFriendsInfo3 = this.LIZ.LIZ;
            if (recommendFriendsInfo3 == null || !recommendFriendsInfo3.LJIJJLI()) {
                str = "";
            } else {
                str = "group";
            }
        }
        RecommendFriendsInfo recommendFriendsInfo4 = this.LIZ.LIZ;
        if (recommendFriendsInfo4 == null || !recommendFriendsInfo4.LJIJJLI() ? (strLJJIL = IMInternalProxy.get().getContactService().LJJIL(this.LIZIZ)) == null : !((recommendFriendsInfo = this.LIZ.LIZ) != null && (strLJJIL = recommendFriendsInfo.LJII()) != null)) {
            strLJJIL = "";
        }
        RecommendFriendsInfo recommendFriendsInfo5 = this.LIZ.LIZ;
        if (recommendFriendsInfo5 != null) {
            strLJIILLIIL = recommendFriendsInfo5.LJIILLIIL(false);
        } else {
            strLJIILLIIL = null;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (strLJIILLIIL != null) {
            str2 = strLJIILLIIL;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("to_user_id", str2);
        c1849320y7D.LJJIFFI("enter_from", "online_board");
        c1849320y7D.LJJIFFI("enter_method", "long_press");
        c1849320y7D.LJJIFFI("conversation_id", strLJJIL);
        c1849320y7D.LJJIFFI("chat_type", str);
        C1866710yZG.LJFF("confirm_disrecommend", c1849320y7D.builder());
        C1850490y96 c1850490y96 = this.LIZ;
        RecommendFriendsInfo recommendFriendsInfo6 = this.LIZJ;
        c1850490y96.getClass();
        String strLJII = recommendFriendsInfo6.LJII();
        if (strLJII != null && strLJII.length() != 0) {
            EventBusWrapper.post(new C1850540y9B(strLJII));
        } else {
            IMLog.e("OnlineListLongPressHelp", "reduceRecommendUser but convId is null");
        }
        if (C194300iA.LIZ && (view = this.LIZ.LIZIZ) != null && (context = view.getContext()) != null) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, context, context.getString(R.string.__res_0x7f114844), null, null, 0, false, null, false, 252, null);
        }
    }

    public C1850480y95(C1850490y96 c1850490y96, IMContact iMContact, RecommendFriendsInfo recommendFriendsInfo) {
        this.LIZ = c1850490y96;
        this.LIZIZ = iMContact;
        this.LIZJ = recommendFriendsInfo;
    }
}
