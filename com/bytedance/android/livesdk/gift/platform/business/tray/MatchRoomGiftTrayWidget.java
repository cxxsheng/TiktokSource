package com.bytedance.android.livesdk.gift.platform.business.tray;

import X.C1486650ogG;
import X.C1646440spz;
import X.InterfaceC1636390sZm;
import X.RunnableC1608080rq7;
import Y.AObjectS169S0100000_32;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.gift.platform.business.tray.MatchRoomGiftTrayWidget;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes27.dex */
public final class MatchRoomGiftTrayWidget extends GiftTrayWidget {
    public final GiftScope r;
    public boolean s = true;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6532t = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(157));
    public final AObjectS169S0100000_32 u = new AObjectS169S0100000_32(this, 30);
    public final RunnableC1608080rq7 v = new Runnable() { // from class: X.0rq7
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            final IAssetsManager iAssetsManager = (IAssetsManager) this.a.f6532t.getValue();
            if (iAssetsManager != null) {
                MatchRoomGiftTrayWidget matchRoomGiftTrayWidget = this.a;
                Iterator it = ((List) C1646420spx.LIZIZ.getValue(null, C1646420spx.LIZ[0])).iterator();
                while (it.hasNext()) {
                    final long jLongValue = ((Number) it.next()).longValue();
                    IAssetsManager iAssetsManager2 = (IAssetsManager) matchRoomGiftTrayWidget.f6532t.getValue();
                    if (iAssetsManager2 != null && iAssetsManager2.Wa(jLongValue) != null) {
                        iAssetsManager.Kg0(jLongValue, null, 2);
                    } else {
                        iAssetsManager.jb(new InterfaceC1640970shA() { // from class: X.0r7K
                            @Override // X.InterfaceC1640970shA
                            public final void LIZIZ() {
                                iAssetsManager.jd(this);
                            }

                            @Override // X.InterfaceC1640970shA
                            public final void LIZ(List<? extends IAssetsModel> assetsModels) {
                                Intrinsics.checkNotNullParameter(assetsModels, "assetsModels");
                                iAssetsManager.Kg0(jLongValue, null, 2);
                                iAssetsManager.jd(this);
                            }
                        });
                        iAssetsManager.Mv0(2, jLongValue, "matchroom", false);
                    }
                }
            }
        }
    };

    @Override // com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d438d;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget, X.InterfaceC1593270rSE
    public final String na() {
        return "MatchRoomGiftTrayWidget";
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        View view;
        this.dataCenter.removeObserver("match_is_public_interact_tab", this.u);
        if (((Boolean) C1646440spz.LJJIL.getValue(null, C1646440spz.LIZ[37])).booleanValue() && (view = this.contentView) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.v);
        }
        super.onUnload();
    }

    public final void vh() {
        int i;
        DataCenter dataCenter;
        boolean z = this.s;
        if (!z && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_clear_gift_message", new Object());
        }
        View view = this.contentView;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
        }
        ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).setNeedShowGiftEffectSwitch(z);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0rq7] */
    public MatchRoomGiftTrayWidget(GiftScope giftScope) {
        this.r = giftScope;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.tray.GiftTrayWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean z;
        Long l;
        View view;
        super.onLoad(objArr);
        this.dataCenter.observe("match_is_public_interact_tab", this.u);
        if (((Boolean) C1646440spz.LJJIL.getValue(null, C1646440spz.LIZ[37])).booleanValue() && (view = this.contentView) != null) {
            TimonTransmit.android_view_View_postDelayed(view, this.v, RangesKt___RangesKt.random(new IntRange(2, 5), Random.Default) * 1000);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (l = (Long) dataCenter.get("multi_selected_tab_id", (String) 0L)) != null && l.longValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        vh();
    }
}
