package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter;

import X.C19709111x8;
import X.C19709411xB;
import Y.ACListenerS10S0101000_6;
import android.content.Context;
import android.os.BaseBundle;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameStrategySecondaryLabelAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final List<GameFeedTabInfo> b;
    public final String c;
    public String d;
    public int e;
    public Function2<? super Integer, ? super String, Unit> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final void LLLLIL(List<GameFeedTabInfo> newList) {
        Intrinsics.checkNotNullParameter(newList, "newList");
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new C19709111x8(this.b, newList));
        Intrinsics.checkNotNullExpressionValue(diffResultCalculateDiff, "calculateDiff(...)");
        diffResultCalculateDiff.dispatchUpdatesTo(this);
        this.b.clear();
        this.b.addAll(newList);
    }

    public final void LLLLJI(int i) {
        List<GameFeedTabInfo> list = this.b;
        ArrayList arrayList = new ArrayList();
        for (GameFeedTabInfo gameFeedTabInfo : list) {
            GameFeedTabInfo gameFeedTabInfo2 = new GameFeedTabInfo();
            gameFeedTabInfo2.a = gameFeedTabInfo.a;
            gameFeedTabInfo2.b = gameFeedTabInfo.b;
            gameFeedTabInfo2.c = gameFeedTabInfo.c;
            gameFeedTabInfo2.d = gameFeedTabInfo.d;
            gameFeedTabInfo2.e = gameFeedTabInfo.e;
            gameFeedTabInfo2.f = gameFeedTabInfo.f;
            arrayList.add(gameFeedTabInfo2);
        }
        GameFeedTabInfo gameFeedTabInfo3 = (GameFeedTabInfo) CollectionsKt___CollectionsKt.getOrNull(arrayList, this.e);
        if (gameFeedTabInfo3 != null) {
            gameFeedTabInfo3.c = Boolean.FALSE;
        }
        GameFeedTabInfo gameFeedTabInfo4 = (GameFeedTabInfo) CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
        if (gameFeedTabInfo4 != null) {
            gameFeedTabInfo4.c = Boolean.TRUE;
        }
        this.e = i;
        LLLLIL(arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13e3, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C19709411xB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C19709411xB) {
            C19709411xB c19709411xB = (C19709411xB) holder;
            c19709411xB.a.setText(this.b.get(i).b);
            if (Intrinsics.areEqual(this.b.get(i).c, Boolean.TRUE)) {
                c19709411xB.a.setTextColor(c19709411xB.b);
            } else {
                c19709411xB.a.setTextColor(c19709411xB.c);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS10S0101000_6(this, i, 3));
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GamecpTracker.LJIIZILJ(itemView, "l3_label", MapsKt__MapsKt.mapOf(TuplesKt.to("upper_label", this.d), TuplesKt.to("label_id", String.valueOf(this.b.get(i).a)), TuplesKt.to("label_name", String.valueOf(this.b.get(i).b)), TuplesKt.to("panel_status", this.c)), new TrackRegisterStrategy() { // from class: X.11xE
                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final boolean enableViewEffectiveDetachCheck() {
                    return true;
                }

                @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
                public final int getAutoReportStrategy() {
                    return 7;
                }
            }, false, 48);
        }
    }

    public GameStrategySecondaryLabelAdapter(Context mContext, List<GameFeedTabInfo> dataList, String panelStatus) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(panelStatus, "panelStatus");
        this.a = mContext;
        this.b = dataList;
        this.c = panelStatus;
        this.d = "";
        this.f = (GameStrategySecondaryLabelAdapter$tabClickListener$1) new Function2<Integer, String, Unit>() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategySecondaryLabelAdapter$tabClickListener$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                num.intValue();
                Intrinsics.checkNotNullParameter(str, "<unused var>");
                return Unit.INSTANCE;
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
        BaseBundle baseBundle;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        if (!(holder instanceof C19709411xB)) {
            return;
        }
        Object obj = payloads.get(0);
        if ((obj instanceof Bundle) && (baseBundle = (BaseBundle) obj) != null) {
            for (String str : baseBundle.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                if (Intrinsics.areEqual(str2, "select_status")) {
                    C19709411xB c19709411xB = (C19709411xB) holder;
                    if (baseBundle.getBoolean(str2)) {
                        c19709411xB.a.setTextColor(c19709411xB.b);
                    } else {
                        c19709411xB.a.setTextColor(c19709411xB.c);
                    }
                }
            }
        }
    }
}
