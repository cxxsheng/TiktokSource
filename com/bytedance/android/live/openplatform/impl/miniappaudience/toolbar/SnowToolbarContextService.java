package com.bytedance.android.live.openplatform.impl.miniappaudience.toolbar;

import X.AbstractC1443570nYm;
import X.AbstractC1465370o7w;
import X.C06KA;
import X.C1469750oF0;
import X.C1469760oF1;
import X.C1469770oF2;
import X.C1469960oFL;
import X.C1470160oFf;
import X.C1470170oFg;
import X.C1470190oFi;
import X.C1470200oFj;
import X.C1470240oFn;
import X.C1470590oGM;
import X.C1473370oKq;
import X.C1673506aA;
import X.C23532093v;
import X.C268930AZc;
import X.C902530ZMa;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import Y.AConsumerS117S0100000_30;
import Y.ADListenerS714S0100000_30;
import android.content.Context;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.container.HybridDialog;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniAppSource;
import com.bytedance.android.live.openplatform.api.model.event.ToolbarEvent;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductJumpSetting;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.awemepaas_adapt.IOpenPlatformFlavorService;
import com.bytedance.android.live.openplatform.impl.base.awemepaas_adapt.OpenPlatformFlavorServiceForDouyin;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.view.AudienceShelfDisplayDialog;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdk.utils.LiveRoomEventParamUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.MonsterSingleTon;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS206S1100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class SnowToolbarContextService extends AbstractC1465370o7w {
    public C1470170oFg a;
    public Disposable b;
    public final C1470160oFf c;

    public final void LJIILIIL() {
        if (!LJIIJJI()) {
            ((AudienceMiniAppAppLogContextService) getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLiveLinkShow(MountedMiniAppSource.ToolbarDirectMicroApp);
        } else {
            ((AudienceMiniAppAppLogContextService) getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLiveLinkShow("live_shelf_card");
        }
    }

    public static void LJIIIIZZ() {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C268930AZc.LIZJ("SnowToolbarContextService", "do spread flowers anim");
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1469760oF1LIZ.i.LIZ(c1469760oF1LIZ, C1469760oF1.k[3])) != null) {
            interfaceC1162304Zu.setValue(new ToolbarEvent(ToolbarEvent.EventType.ShowToolbarAnimation, new C1470240oFn(1, C1470200oFj.LIZ.getValue().LJII(), AFLambdaS328S0000000_30.get$arr$(355))));
        }
    }

    public static boolean LJIIJJI() {
        ShelfInfo value;
        int size;
        ShelfCardInfo shelfCardInfo;
        ProductInfo productInfo;
        ProductJumpSetting productJumpSetting;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        List<ShelfCardInfo> list = null;
        if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ.Zk1()) != null) {
            value = interfaceC1162704ZyZk1.getValue();
            if (value != null) {
                list = value.b;
            }
        } else {
            value = null;
        }
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size > 1 || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting()) {
            return true;
        }
        Integer value2 = C902530ZMa.LIZ.getValue();
        if (value2 == null || value2.intValue() != 1 || list == null || list.size() != 1 || list == null || (shelfCardInfo = list.get(0)) == null || (productInfo = shelfCardInfo.getProductInfo()) == null || (productJumpSetting = productInfo.i) == null || !productJumpSetting.a || C1469960oFL.LIZJ(value)) {
            return false;
        }
        return true;
    }

    public final void LJIIL() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        List<ShelfCardInfo> list;
        ShelfCardInfo shelfCardInfo;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk12;
        ShelfInfo value2;
        String str;
        ShelfInfo value3;
        C23532093v value4;
        String adId;
        String creativeId;
        Object objCreateFailure;
        String strOptString;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk13;
        Observable<AbstractC1443570nYm<ShelfInfo>> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162704Zy<C23532093v> interfaceC1162704ZyAl1;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk14;
        HybridDialog hybridDialog = null;
        if (C1470590oGM.LIZ.getValue().LJFF()) {
            C1470160oFf c1470160oFf = this.c;
            c1470160oFf.getClass();
            C1469760oF1.j.getClass();
            C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
            if (c1469760oF1LIZ != null && (interfaceC1162704ZyZk12 = c1469760oF1LIZ.Zk1()) != null && (value2 = interfaceC1162704ZyZk12.getValue()) != null && (str = value2.p) != null) {
                String host = Uri.parse(str).getHost();
                if (host != null) {
                    int iHashCode = host.hashCode();
                    if (iHashCode != -1665624867) {
                        if (iHashCode == 469921128 && host.equals("webcast_lynxview")) {
                            Uri.Builder builderAppendQueryParameter = Uri.parse(str).buildUpon().appendQueryParameter("mix_container_type", "annie");
                            JSONObject jSONObject = new JSONObject();
                            ILiveSplitEnterRoomUtils.Utils utils = ILiveSplitEnterRoomUtils.Utils.INSTANCE;
                            Gson gson = GsonHelper.get();
                            C1469760oF1 c1469760oF1LIZ2 = C1469750oF0.LIZ();
                            if (c1469760oF1LIZ2 != null && (interfaceC1162704ZyZk14 = c1469760oF1LIZ2.Zk1()) != null) {
                                value3 = interfaceC1162704ZyZk14.getValue();
                            } else {
                                value3 = null;
                            }
                            jSONObject.put("shelfInfo", utils.toJSONObjectOrNull(UtilsKt.LIZJ(GsonProtectorUtils.toJsonTree(gson, value3))));
                            Gson gson2 = GsonHelper.get();
                            C1469760oF1 c1469760oF1LIZ3 = C1469750oF0.LIZ();
                            if (c1469760oF1LIZ3 != null && (interfaceC1162704ZyAl1 = c1469760oF1LIZ3.al1()) != null) {
                                value4 = interfaceC1162704ZyAl1.getValue();
                            } else {
                                value4 = null;
                            }
                            jSONObject.put("imInfo", utils.toJSONObjectOrNull(UtilsKt.LIZJ(GsonProtectorUtils.toJsonTree(gson2, value4))));
                            jSONObject.put("screenCastInfo", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).isLinkCasting());
                            JSONObject jSONObject2 = new JSONObject();
                            LiveAdLog liveAdLogInst = LiveAdLog.inst();
                            if (liveAdLogInst != null) {
                                adId = liveAdLogInst.getAdId();
                            } else {
                                adId = null;
                            }
                            jSONObject2.put("ad_id", adId);
                            LiveAdLog liveAdLogInst2 = LiveAdLog.inst();
                            if (liveAdLogInst2 != null) {
                                creativeId = liveAdLogInst2.getCreativeId();
                            } else {
                                creativeId = null;
                            }
                            jSONObject2.put("cid", creativeId);
                            try {
                                objCreateFailure = new JSONObject(LiveAdLog.inst().getLogExtra());
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min8.to.sno", "oplyshe2", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = null;
                            }
                            JSONObject jSONObject3 = (JSONObject) objCreateFailure;
                            if (jSONObject3 != null) {
                                strOptString = jSONObject3.optString("clickid");
                            } else {
                                strOptString = null;
                            }
                            jSONObject2.put("clickid", strOptString);
                            jSONObject2.put("log_extra", LiveAdLog.inst().getLogExtra());
                            jSONObject2.put("is_ad_channel", LiveRoomEventParamUtils.getIsOtherChannel());
                            jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                            Uri uriBuild = builderAppendQueryParameter.appendQueryParameter("initial_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build();
                            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                            Context context = c1470160oFf.LIZIZ.b;
                            Intrinsics.checkNotNull(uriBuild);
                            HybridDialog hybridDialogShowHybridDialogWithListener = iBaseBrowserService.showHybridDialogWithListener(context, uriBuild, null, new ADListenerS714S0100000_30(c1470160oFf, 18));
                            if (hybridDialogShowHybridDialogWithListener != null) {
                                C1469760oF1.j.getClass();
                                C1469760oF1 c1469760oF1LIZ4 = C1469750oF0.LIZ();
                                if (c1469760oF1LIZ4 != null && (interfaceC1162704ZyZk13 = c1469760oF1LIZ4.Zk1()) != null && (observableOnValueChanged = interfaceC1162704ZyZk13.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(hybridDialogShowHybridDialogWithListener, 958), 417))) != null) {
                                    c1470160oFf.LIZ.LIZ(disposableSubscribe);
                                }
                                hybridDialog = hybridDialogShowHybridDialogWithListener;
                            }
                            c1470160oFf.LIZJ = hybridDialog;
                            return;
                        }
                    } else if (host.equals("microapp")) {
                        c1470160oFf.LIZ();
                        return;
                    }
                }
                c1470160oFf.LIZ();
                return;
            }
            return;
        }
        long cardId = 0;
        if (!LJIIJJI()) {
            ((AudienceLaunchContextService) getOpenPlatformContext().LIZIZ(AudienceLaunchContextService.class)).openMiniApp(MountedMiniAppSource.ToolbarDirectMicroApp, MapsKt__MapsKt.emptyMap());
            AudienceShelfInfoService audienceShelfInfoService = (AudienceShelfInfoService) getOpenPlatformContext().LIZIZ(AudienceShelfInfoService.class);
            C1469760oF1.j.getClass();
            C1469760oF1 c1469760oF1LIZ5 = C1469750oF0.LIZ();
            if (c1469760oF1LIZ5 != null && (interfaceC1162704ZyZk1 = c1469760oF1LIZ5.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && (list = value.b) != null && (shelfCardInfo = (ShelfCardInfo) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                cardId = shelfCardInfo.getCardId();
            }
            audienceShelfInfoService.LJIIJ(2, cardId);
            return;
        }
        C1473370oKq.LIZIZ(PerformanceScene.SHELF_DIALOG).LJIILL();
        AudienceShelfDisplayDialog audienceShelfDisplayDialog = new AudienceShelfDisplayDialog();
        Context context2 = getOpenPlatformContext().b;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        audienceShelfDisplayDialog.show((FragmentActivity) context2);
        ((AudienceShelfInfoService) getOpenPlatformContext().LIZIZ(AudienceShelfInfoService.class)).LJIIJ(2, 0L);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnowToolbarContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.c = new C1470160oFf(openPlatformContext);
    }

    public static boolean LJI(boolean z) {
        IOpenPlatformFlavorService iOpenPlatformFlavorServiceLIZIZ;
        if (C1470200oFj.LIZ.getValue().LJFF() != 0) {
            return false;
        }
        if (z || !C1470190oFi.LIZIZ()) {
            return true;
        }
        if (C1470190oFi.LIZ() != 1) {
            return false;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IOpenPlatformFlavorService.class, false);
        if (serviceFromMap != null) {
            iOpenPlatformFlavorServiceLIZIZ = (IOpenPlatformFlavorService) serviceFromMap;
        } else {
            iOpenPlatformFlavorServiceLIZIZ = OpenPlatformFlavorServiceForDouyin.LIZIZ();
        }
        if (iOpenPlatformFlavorServiceLIZIZ.LIZ() == 0) {
            return true;
        }
        return false;
    }

    public static void LJIIIZ(Function0 onComplete, boolean z) {
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (!C1673506aA.LJFF().LJIJJLI(ToolbarButton.OPEN_PLATFORM_MINI_APP)) {
            onComplete.invoke();
            return;
        }
        int iLIZ = C1470190oFi.LIZ();
        if (C1470190oFi.LIZIZ()) {
            C1469760oF1.j.getClass();
            C1469770oF2 c1469770oF2LIZIZ = C1469750oF0.LIZIZ();
            if ((c1469770oF2LIZIZ == null || !c1469770oF2LIZIZ.LIZ) && !z && iLIZ == 1) {
                LJIIIIZZ();
            }
        }
        if (LJI(z)) {
            C268930AZc.LIZJ("SnowToolbarContextService", "do small card hide anim");
            String strLIZ = C1470200oFj.LIZ.getValue().LIZ();
            if (!C1470190oFi.LIZIZ() || strLIZ == null || strLIZ.length() == 0) {
                strLIZ = "https://p1-webcast.douyinpic.com/obj/live-android/ttlive_card_small_card_anim_hide.webp";
            }
            Pair pair = TuplesKt.to(3, strLIZ);
            LJII(((Number) pair.getFirst()).intValue(), (String) pair.getSecond(), onComplete);
            return;
        }
        onComplete.invoke();
    }

    public static void LJII(int i, String str, Function0 function0) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1469760oF1.j.getClass();
        C1469760oF1 c1469760oF1LIZ = C1469750oF0.LIZ();
        if (c1469760oF1LIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1469760oF1LIZ.i.LIZ(c1469760oF1LIZ, C1469760oF1.k[3])) != null) {
            interfaceC1162304Zu.setValue(new ToolbarEvent(ToolbarEvent.EventType.ShowToolbarAnimation, new C1470240oFn(i, str, new ALambdaS206S1100000_30(str, (String) function0, (Function0<Unit>) 44))));
        }
    }

    public static void LJIIJ(Function0 onComplete, boolean z, boolean z2) {
        boolean z3;
        Pair pair;
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        if (!C1673506aA.LJFF().LJIJJLI(ToolbarButton.OPEN_PLATFORM_MINI_APP)) {
            onComplete.invoke();
            return;
        }
        C1469750oF0 c1469750oF0 = C1469760oF1.j;
        c1469750oF0.getClass();
        C1469770oF2 c1469770oF2LIZIZ = C1469750oF0.LIZIZ();
        if (c1469770oF2LIZIZ != null && c1469770oF2LIZIZ.LIZ) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            C268930AZc.LIZJ("SnowToolbarContextService", "spread flowers anim is running, skip linked anim");
            onComplete.invoke();
            return;
        }
        if (C1470190oFi.LIZIZ()) {
            c1469750oF0.getClass();
            C1469770oF2 c1469770oF2LIZIZ2 = C1469750oF0.LIZIZ();
            if ((c1469770oF2LIZIZ2 == null || !c1469770oF2LIZIZ2.LIZ) && !z2 && C1470190oFi.LIZ() == 1) {
                float score = DeviceScoreHelper.getScore(false);
                if (!z || score > C06KA.LIZ.getValue().LJIJ()) {
                    LJIIIIZZ();
                }
            }
        }
        float score2 = DeviceScoreHelper.getScore(false);
        if ((z && score2 <= C06KA.LIZ.getValue().LJIILLIIL()) || !LJI(z2)) {
            onComplete.invoke();
            return;
        }
        C268930AZc.LIZJ("SnowToolbarContextService", "do small card show anim");
        C1470200oFj c1470200oFj = C1470200oFj.LIZ;
        String strLIZJ = c1470200oFj.getValue().LIZJ();
        C06KA c06ka = C06KA.LIZ;
        if (c06ka.getValue().LJIIIIZZ() != 0 && strLIZJ != null && strLIZJ.length() != 0) {
            if (!c06ka.getValue().LJIIIZ()) {
                z = true;
            }
        } else {
            z = false;
        }
        String str = null;
        if (!z || strLIZJ == null || (pair = TuplesKt.to(4, strLIZJ)) == null) {
            String strLIZIZ = c1470200oFj.getValue().LIZIZ();
            if (C1470190oFi.LIZIZ() && strLIZIZ != null && strLIZIZ.length() != 0) {
                str = strLIZIZ;
            }
            if (str != null) {
                pair = TuplesKt.to(2, str);
            } else {
                pair = TuplesKt.to(2, "https://p1-webcast.douyinpic.com/obj/live-android/ttlive_card_small_card_anim_show.webp");
            }
        }
        LJII(((Number) pair.getFirst()).intValue(), (String) pair.getSecond(), onComplete);
    }
}
