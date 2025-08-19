package X;

import Y.ACallableS19S1100000_34;
import Y.AContinuationS677S0100000_29;
import android.view.View;
import bolts.Task;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.fastreply.SkyLightItemClickExperiment;
import com.ss.android.ugc.aweme.im.sdk.relations.viewholder.TopListActiveStatusViewHolder;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1850270y8k extends TopListActiveStatusViewHolder implements InterfaceC1377440lq7 {
    public static final /* synthetic */ int M = 0;
    public final C1850280y8l L;

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public InterfaceC1849940y8D p2() {
        return this.L;
    }

    @Override // X.InterfaceC1377440lq7
    public final View M0() {
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    @Override // X.InterfaceC1377440lq7
    public final C1377470lqA LLLZZIL() {
        String strLJIILLIIL;
        String strLJIIL;
        String strLJII;
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        Boolean boolValueOf = null;
        if (recommendFriendsInfo != null) {
            strLJIILLIIL = recommendFriendsInfo.LJIILLIIL(false);
        } else {
            strLJIILLIIL = null;
        }
        RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
        if (recommendFriendsInfo2 != null) {
            strLJIIL = recommendFriendsInfo2.LJIIL();
        } else {
            strLJIIL = null;
        }
        RecommendFriendsInfo recommendFriendsInfo3 = this.f10837t;
        if (recommendFriendsInfo3 != null) {
            strLJII = recommendFriendsInfo3.LJII();
        } else {
            strLJII = null;
        }
        RecommendFriendsInfo recommendFriendsInfo4 = this.f10837t;
        if (recommendFriendsInfo4 != null) {
            boolValueOf = Boolean.valueOf(recommendFriendsInfo4.LJIJI());
        }
        return new C1377470lqA(strLJII, strLJIILLIIL, strLJIIL, boolValueOf);
    }

    public final void J2() {
        String strLJIILLIIL;
        String strLJIIL;
        String strLJII;
        RecommendFriendsInfo recommendFriendsInfo = this.f10837t;
        Boolean boolValueOf = null;
        if (recommendFriendsInfo != null) {
            strLJIILLIIL = recommendFriendsInfo.LJIILLIIL(false);
        } else {
            strLJIILLIIL = null;
        }
        RecommendFriendsInfo recommendFriendsInfo2 = this.f10837t;
        if (recommendFriendsInfo2 != null) {
            strLJIIL = recommendFriendsInfo2.LJIIL();
        } else {
            strLJIIL = null;
        }
        RecommendFriendsInfo recommendFriendsInfo3 = this.f10837t;
        if (recommendFriendsInfo3 != null) {
            strLJII = recommendFriendsInfo3.LJII();
        } else {
            strLJII = null;
        }
        RecommendFriendsInfo recommendFriendsInfo4 = this.f10837t;
        if (recommendFriendsInfo4 != null) {
            boolValueOf = Boolean.valueOf(recommendFriendsInfo4.LJIJI());
        }
        Task taskContinueWith = Task.call(new ACallableS19S1100000_34(boolValueOf, strLJIIL, 8), ImThreadManager.LJFF()).continueWith(new C1377690lqW(strLJIILLIIL, strLJII));
        Intrinsics.checkNotNullExpressionValue(taskContinueWith, "continueWith(...)");
        taskContinueWith.continueWith(new AContinuationS677S0100000_29(this, 3), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.relations.viewholder.BaseUserViewHolder
    public void z2(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Integer numLIZ = SkyLightItemClickExperiment.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 0) {
            super.z2(v);
            return;
        }
        Integer numLIZ2 = SkyLightItemClickExperiment.LIZ();
        if (numLIZ2 != null && numLIZ2.intValue() == 3) {
            J2();
        } else {
            super.z2(v);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850270y8k(View itemView, C0B7U c0b7u) {
        super(itemView, c0b7u);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.L = new C1850280y8l(this);
    }
}
