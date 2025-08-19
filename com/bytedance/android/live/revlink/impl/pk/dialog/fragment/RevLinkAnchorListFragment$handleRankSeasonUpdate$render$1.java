package com.bytedance.android.live.revlink.impl.pk.dialog.fragment;

import X.C176P;
import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.link.model.IRivalRankSeasonInfo;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public final /* synthetic */ class RevLinkAnchorListFragment$handleRankSeasonUpdate$render$1 extends FunctionReferenceImpl implements Function1<IRivalRankSeasonInfo, Unit> {
    public RevLinkAnchorListFragment$handleRankSeasonUpdate$render$1(Object obj) {
        super(1, obj, C176P.class, "updateForNoRank", "updateForNoRank(Lcom/bytedance/android/livesdk/link/model/IRivalRankSeasonInfo;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IRivalRankSeasonInfo iRivalRankSeasonInfo) {
        invoke2(iRivalRankSeasonInfo);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IRivalRankSeasonInfo iRivalRankSeasonInfo) {
        C176P c176p = (C176P) this.receiver;
        View view_$_findCachedViewById = c176p._$_findCachedViewById(R.id.amu);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById, true);
        }
        View view_$_findCachedViewById2 = c176p._$_findCachedViewById(R.id.ana);
        if (view_$_findCachedViewById2 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById2, false);
        }
        View view_$_findCachedViewById3 = c176p._$_findCachedViewById(R.id.tfq);
        if (view_$_findCachedViewById3 != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById3, false);
        }
    }
}
