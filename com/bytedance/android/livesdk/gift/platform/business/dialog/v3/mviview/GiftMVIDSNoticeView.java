package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview;

import X.AbstractC21106817bz;
import X.C0E5W;
import X.C1486800ogV;
import X.C1546310qEU;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C21142717hm;
import X.C2488609iL;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDSNoticeState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class GiftMVIDSNoticeView extends AbstractC21106817bz<GiftPanelState, GiftDSNoticeState, GiftAction> {
    public final Context LJII;
    public final ViewGroup LJIIIIZZ;
    public C17MI LJIIIZ;
    public C2488609iL LJIIJ;
    public Disposable LJIIJJI;
    public int LJIIL;

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftPanelState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(28);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    public GiftMVIDSNoticeView(Context context, ViewGroup containerView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJII = context;
        this.LJIIIIZZ = containerView;
        this.LJIIL = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        Map<String, ? extends Object> linkedHashMap;
        String str;
        JsonObject jsonObject;
        GiftDSNoticeState state = (GiftDSNoticeState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftDSNoticeState, C2488609iL> giftDSNoticeInfo = state.getGiftDSNoticeInfo();
        Object objLIZ = c21111217ch.LIZJ.LIZ(giftDSNoticeInfo);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftDSNoticeInfo);
            this.LJIIJ = (C2488609iL) objLIZ;
        }
        InterfaceC21118517ds<GiftDSNoticeState, Boolean> shouldShow = state.getShouldShow();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(shouldShow);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(shouldShow);
            boolean zBooleanValue = ((Boolean) objLIZ2).booleanValue();
            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, this.LJIIJ);
            if (!(jsonTree instanceof JsonObject) || (jsonObject = (JsonObject) jsonTree) == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(UtilsKt.LJIIIIZZ(jsonObject))) == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIIIIZZ);
            Disposable disposable = this.LJIIJJI;
            if (disposable != null) {
                disposable.dispose();
            }
            if (zBooleanValue) {
                this.LJIIJJI = GiftUtilsKt.LIZ("livesdk_dspanel_height_change", new ALambdaS927S0100000_43(this, 320));
                C2488609iL c2488609iL = this.LJIIJ;
                if (c2488609iL != null && (str = c2488609iL.b) != null) {
                    C21142717hm c21142717hmBD = ((C17AI) C1486800ogV.LIZ(C17AI.class)).bD(this.LJII, AnnieHelper.createLynxSchemeByUrl(str), AFLambdaS402S0000000_43.get$arr$(105));
                    this.LJIIIZ = c21142717hmBD;
                    if (c21142717hmBD != null) {
                        this.LJIIIIZZ.addView((View) c21142717hmBD.b);
                        C17NE<?> c17neM8 = c21142717hmBD.m8();
                        if (c17neM8 != null) {
                            linkedHashMap.put("event_page", "gift");
                            linkedHashMap.put("first_open", Integer.valueOf(this.LJIIL));
                            ((C1546310qEU) c17neM8).load(null, linkedHashMap);
                        }
                        this.LJIIL = 0;
                    }
                }
            }
        }
    }
}
