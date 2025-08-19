package com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component;

import X.C19626811jr;
import X.C19638211lh;
import X.C19664911q0;
import X.C19705311wW;
import X.InterfaceC19618611iX;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AudienceStrategyComponentV3 extends GameDetailComponent<C19705311wW> {
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<C19705311wW> pureWidget, JSONObject jSONObject) {
    }

    public AudienceStrategyComponentV3() {
        super("strategy_v3");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC673990QPa LIZLLL(boolean r19, int r20, org.json.JSONObject r21) {
        /*
            r18 = this;
            r5 = 0
            r3 = r21
            if (r3 == 0) goto L83
            java.lang.String r4 = "data"
            org.json.JSONObject r0 = r3.optJSONObject(r4)
            if (r0 == 0) goto L86
            java.lang.String r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
        L11:
            java.lang.Class<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameStrategyInfo> r0 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameStrategyInfo.class
            java.lang.Object r2 = X.C637502Ty.LJII(r0, r1)
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameStrategyInfo r2 = (com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameStrategyInfo) r2
            if (r2 == 0) goto L83
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r1 = r2.b
            r10 = 0
            if (r1 == 0) goto L32
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L32
            java.lang.Object r0 = r1.get(r10)
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo r0 = (com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo) r0
            java.lang.String r14 = r0.a
            if (r14 != 0) goto L34
        L32:
            java.lang.String r14 = ""
        L34:
            r9 = 1
            org.json.JSONObject r1 = r3.optJSONObject(r4)
            if (r1 == 0) goto L41
            java.lang.String r0 = "jump_all_enable"
            boolean r10 = r1.optBoolean(r0, r10)
        L41:
            org.json.JSONObject r1 = r3.optJSONObject(r4)
            if (r1 == 0) goto L84
            java.lang.String r0 = "title_name"
            java.lang.String r8 = r1.optString(r0)
        L4d:
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r13 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle.NORMAL
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r0 = r2.a
            if (r0 == 0) goto L5c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5e
        L5c:
            com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle r13 = com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyUIStyle.EMPTY
        L5e:
            java.lang.String r0 = "metadata"
            org.json.JSONObject r1 = r3.optJSONObject(r0)
            if (r1 == 0) goto L6c
            java.lang.String r0 = "node_selector"
            java.lang.String r5 = r1.optString(r0)
        L6c:
            r16 = r5
            java.lang.String r6 = X.C19643411mX.LIZIZ(r3)
            java.lang.String r7 = X.C19643411mX.LIZJ(r3)
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem> r11 = r2.a
            java.util.List<com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo> r12 = r2.b
            X.11wW r5 = new X.11wW
            r15 = 35
            r17 = 2304(0x900, float:3.229E-42)
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
        L83:
            return r5
        L84:
            r8 = r5
            goto L4d
        L86:
            r1 = r5
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceStrategyComponentV3.LIZLLL(boolean, int, org.json.JSONObject):X.0QPa");
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final PureWidget<C19705311wW> LIZ(C19664911q0 c19664911q0, SVEAdapter<DetailPageViewItemProps, ?> sVEAdapter, FragmentManager fragmentManager, Function1<? super PureWidget<C19705311wW>, Unit> function1) {
        boolean zAreEqual;
        C19626811jr c19626811jr;
        C19638211lh c19638211lhLIZJ;
        InterfaceC19618611iX interfaceC19618611iX = this.LJII;
        if ((interfaceC19618611iX instanceof C19626811jr) && (c19626811jr = (C19626811jr) interfaceC19618611iX) != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null) {
            zAreEqual = Intrinsics.areEqual(c19638211lhLIZJ.LJII(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        AudienceGameDetailStrategyWidget audienceGameDetailStrategyWidget = new AudienceGameDetailStrategyWidget(1, true, !zAreEqual);
        audienceGameDetailStrategyWidget.l = new ALambdaS923S0100000_39(this, 314);
        return audienceGameDetailStrategyWidget;
    }
}
