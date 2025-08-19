package X;

import Y.AObjectS169S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.lynxView.BaseLynxGiftView;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftLynxEffectMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1640680sgh implements InterfaceC1639820sfJ {
    public final DataCenter LIZ;
    public final ViewGroup LIZIZ;
    public final Activity LIZJ;
    public final C2140908Ke LIZLLL;
    public final Map<String, BaseStatefulMethod.Provider> LJ;
    public final Map<String, String> LJFF;
    public InterfaceC1606650rno LJI;
    public final GiftLynxEffectMonitor LJII;
    public final C1640700sgj LJIIIIZZ;
    public final AObjectS169S0100000_32 LJIIIZ;
    public final AObjectS169S0100000_32 LJIIJ;
    public int LJIIJJI;

    @Override // X.InterfaceC1639820sfJ
    public final void onCancel() {
        C2140908Ke c2140908Ke = this.LIZLLL;
        if (c2140908Ke != null) {
            c2140908Ke.LIZ();
        }
        InterfaceC1641120shP linkRegionServiceExternal = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkRegionServiceExternal();
        if (linkRegionServiceExternal != null) {
            linkRegionServiceExternal.Hq0(this.LJIIIZ);
        }
        InterfaceC1641120shP linkRegionServiceExternal2 = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkRegionServiceExternal();
        if (linkRegionServiceExternal2 != null) {
            linkRegionServiceExternal2.Hq0(this.LJIIJ);
        }
    }

    @Override // X.InterfaceC1639820sfJ
    public final void onDestroy() {
        C2140908Ke c2140908Ke = this.LIZLLL;
        if (c2140908Ke != null) {
            c2140908Ke.LIZ();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZIZ, this.LIZLLL);
        InterfaceC1606650rno interfaceC1606650rno = this.LJI;
        if (interfaceC1606650rno != null) {
            interfaceC1606650rno.onEnd();
        }
        this.LJII.getClass();
        InterfaceC1641120shP linkRegionServiceExternal = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkRegionServiceExternal();
        if (linkRegionServiceExternal != null) {
            linkRegionServiceExternal.Hq0(this.LJIIIZ);
        }
        InterfaceC1641120shP linkRegionServiceExternal2 = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getLinkRegionServiceExternal();
        if (linkRegionServiceExternal2 != null) {
            linkRegionServiceExternal2.Hq0(this.LJIIJ);
        }
    }

    public static int LIZIZ() {
        LiveMode streamType;
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        C17G4 roomContext2;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext2 = interfaceC1487320ohL.getRoomContext()) != null && (interfaceC1702306eoIsAnchor = roomContext2.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            InterfaceC20938116ps interfaceC20938116ps = (InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class);
            if (interfaceC20938116ps == null) {
                return 0;
            }
            return interfaceC20938116ps.getCurrentScene();
        }
        InterfaceC1487320ohL interfaceC1487320ohL2 = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL2 != null && (roomContext = interfaceC1487320ohL2.getRoomContext()) != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            streamType = value.getStreamType();
        } else {
            streamType = null;
        }
        if (streamType == LiveMode.THIRD_PARTY) {
            int iLIZ = C20866216eH.LIZ();
            if (C270180Abd.LIZ(iLIZ, 4)) {
                return 1;
            }
            if (C270180Abd.LIZ(iLIZ, 64)) {
                return 7;
            }
            InterfaceC20938116ps interfaceC20938116ps2 = (InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class);
            if (interfaceC20938116ps2 == null) {
                return 0;
            }
            return interfaceC20938116ps2.getCurrentScene();
        }
        InterfaceC20938116ps interfaceC20938116ps3 = (InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class);
        if (interfaceC20938116ps3 == null) {
            return 0;
        }
        return interfaceC20938116ps3.getCurrentScene();
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x0645  */
    @Override // X.InterfaceC1639820sfJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1639680sf5 LIZ(com.bytedance.android.livesdk.gift.effect.model.EffectMessage r19, com.bytedance.android.live.core.resources.IAssetsModel r20) {
        /*
            Method dump skipped, instructions count: 1734
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1640680sgh.LIZ(com.bytedance.android.livesdk.gift.effect.model.EffectMessage, com.bytedance.android.live.core.resources.IAssetsModel):X.0sf5");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0sgj] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.08Ke, android.view.View] */
    public C1640680sgh(DataCenter dataCenter, ViewGroup container, Activity activity) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = dataCenter;
        this.LIZIZ = container;
        this.LIZJ = activity;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJ = linkedHashMap;
        this.LJFF = new LinkedHashMap();
        this.LJII = new GiftLynxEffectMonitor();
        BaseStatefulMethod.Provider provider = new BaseStatefulMethod.Provider() { // from class: X.0sgk
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
            public final BaseStatefulMethod provideMethod() {
                final C1640680sgh c1640680sgh = this.a;
                return new AbstractC1410820mhx<C1414390mni, Object>() { // from class: X.0sgi
                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                    public final void invoke(Object params, CallContext context) {
                        Intrinsics.checkNotNullParameter(params, "params");
                        Intrinsics.checkNotNullParameter(context, "context");
                        C2140908Ke c2140908Ke = c1640680sgh.LIZLLL;
                        if (c2140908Ke != null) {
                            c2140908Ke.LIZ();
                        }
                        InterfaceC1606650rno interfaceC1606650rno = c1640680sgh.LJI;
                        if (interfaceC1606650rno != null) {
                            interfaceC1606650rno.onEnd();
                        }
                        c1640680sgh.LJII.getClass();
                    }
                };
            }
        };
        this.LJIIIIZZ = new C1640720sgl() { // from class: X.0sgj
            @Override // X.C1640720sgl
            public final void LIZ() {
                InterfaceC1606650rno interfaceC1606650rno = this.LIZ.LJI;
                if (interfaceC1606650rno != null) {
                    interfaceC1606650rno.onEnd();
                }
                this.LIZ.LJII.LIZIZ(true);
            }

            @Override // X.C1640720sgl
            public final void LIZIZ(View lynxView) {
                Intrinsics.checkNotNullParameter(lynxView, "lynxView");
                InterfaceC1606650rno interfaceC1606650rno = this.LIZ.LJI;
                if (interfaceC1606650rno != null) {
                    interfaceC1606650rno.onStart();
                }
                this.LIZ.LJII.LIZ();
            }
        };
        this.LJIIIZ = new AObjectS169S0100000_32(this, 63);
        this.LJIIJ = new AObjectS169S0100000_32(this, 64);
        final Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ?? r2 = new BaseLynxGiftView(context) { // from class: X.08Ke
            @Override // android.view.ViewGroup, android.view.View
            public final boolean dispatchTouchEvent(MotionEvent ev) {
                Intrinsics.checkNotNullParameter(ev, "ev");
                return false;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, null, 0);
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // com.bytedance.android.livesdk.gift.platform.business.effect.giftview.lynxView.BaseLynxGiftView, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.gif11.AssembleLynxGiftView", "com_bytedance_android_livesdk_gift_platform_business_effect_giftview_AssembleLynxGiftView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
        this.LIZLLL = r2;
        container.addView(r2);
        linkedHashMap.put("closeGiftWebView", provider);
    }
}
