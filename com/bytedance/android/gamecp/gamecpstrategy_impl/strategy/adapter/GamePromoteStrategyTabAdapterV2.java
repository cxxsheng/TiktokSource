package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter;

import X.C19709111x8;
import X.C19709311xA;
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
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GamePromoteStrategyTabAdapterV2 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final List<GameFeedTabInfo> b;
    public Function2<? super String, ? super Integer, Unit> c;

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
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((GameFeedTabInfo) it.next()).c = Boolean.FALSE;
        }
        GameFeedTabInfo gameFeedTabInfo3 = (GameFeedTabInfo) CollectionsKt___CollectionsKt.getOrNull(arrayList, i);
        if (gameFeedTabInfo3 != null) {
            gameFeedTabInfo3.c = Boolean.TRUE;
        }
        LLLLIL(arrayList);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d13e5, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C19709311xA(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof C19709311xA) {
            C19709311xA c19709311xA = (C19709311xA) holder;
            c19709311xA.a.setText(this.b.get(i).b);
            Boolean bool = this.b.get(i).c;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                i2 = c19709311xA.b;
            } else {
                i2 = c19709311xA.c;
            }
            if (Intrinsics.areEqual(this.b.get(i).c, bool2)) {
                i3 = R.drawable.__res_0x7f0821f2;
            } else {
                i3 = R.drawable.__res_0x7f0821f3;
            }
            c19709311xA.a.setTextColor(i2);
            c19709311xA.a.setBackgroundResource(i3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS10S0101000_6(this, i, 2));
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GamecpTracker.LJIIZILJ(itemView, "secondary_label", MapsKt__MapsKt.mapOf(TuplesKt.to("rank", String.valueOf(i)), TuplesKt.to("label", String.valueOf(this.b.get(i).b)), TuplesKt.to("label_id", String.valueOf(this.b.get(i).a))), new TrackRegisterStrategy() { // from class: X.11xD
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

    public GamePromoteStrategyTabAdapterV2(Context mContext, List<GameFeedTabInfo> dataList, String mEnterFrom) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(mEnterFrom, "mEnterFrom");
        this.a = mContext;
        this.b = dataList;
        this.c = (GamePromoteStrategyTabAdapterV2$tabClickListener$1) new Function2<String, Integer, Unit>() { // from class: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyTabAdapterV2$tabClickListener$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, Integer num) {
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
        if (!(holder instanceof C19709311xA)) {
            return;
        }
        Object obj = payloads.get(0);
        if ((obj instanceof Bundle) && (baseBundle = (BaseBundle) obj) != null) {
            for (String str : baseBundle.keySet()) {
                Intrinsics.checkNotNullExpressionValue(str, "next(...)");
                String str2 = str;
                if (Intrinsics.areEqual(str2, "select_status")) {
                    C19709311xA c19709311xA = (C19709311xA) holder;
                    if (baseBundle.getBoolean(str2)) {
                        c19709311xA.a.setTextColor(c19709311xA.b);
                        c19709311xA.a.setBackgroundResource(R.drawable.__res_0x7f0821f2);
                    } else {
                        c19709311xA.a.setTextColor(c19709311xA.c);
                        c19709311xA.a.setBackgroundResource(R.drawable.__res_0x7f0821f3);
                    }
                }
            }
        }
    }
}
