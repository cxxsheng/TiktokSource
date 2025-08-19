package com.bytedance.android.live.openplatform.impl.minigameaudience.launch;

import X.AbstractC1469580oEj;
import X.C1469540oEf;
import X.C1469660oEr;
import X.C1606010rmm;
import X.C1621630sBy;
import X.InterfaceC1485280oe3;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameaudience.applog.AudienceMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar.CandyToolbarContextService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS149S0400000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class AudienceLaunchMgContextService extends AbstractC1469580oEj {
    public final String a;
    public long b;
    public CompositeDisposable c;
    public final boolean d;

    @Override // X.AbstractC1465370o7w
    public final void onDestroy() {
        super.onDestroy();
        this.b = 0L;
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("event", "onDestroy"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min39.lau.AudienceLaunchMgContextService", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        iHostLiveOpenPlatformLJIJJ.dispatchMiniGameEvent("live_room_lifecycle_event", jSONObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceLaunchMgContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        this.a = "AudienceLaunchMgContextService";
        this.d = !new SSettingKey<Boolean>() { // from class: X.0Omr
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
    }

    @Override // X.AbstractC1469580oEj
    public final Map<String, String> LJI(HashMap<String, String> map) {
        String strLJIIJ;
        Integer numValueOf;
        boolean zAreEqual;
        String strLIZIZ;
        String strLJII;
        Map<String, String> mapLJI = super.LJI(map);
        C1469540oEf c1469540oEf = ((CandyToolbarContextService) getOpenPlatformContext().LIZIZ(CandyToolbarContextService.class)).b;
        String str = "";
        if (c1469540oEf == null || (strLJIIJ = c1469540oEf.LJIIJ()) == null) {
            strLJIIJ = "";
        }
        mapLJI.put("task_id", strLJIIJ);
        if (c1469540oEf != null && (strLJII = c1469540oEf.LJII()) != null) {
            str = strLJII;
        }
        mapLJI.put("mp_name", str);
        if (c1469540oEf != null) {
            numValueOf = Integer.valueOf(c1469540oEf.LJFF());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                mapLJI.put("game_type", "micro_game");
            } else if (numValueOf.intValue() == 2) {
                mapLJI.put("game_type", "game_station");
            }
        }
        mapLJI.put("is_anchor", "0");
        String adId = LiveAdLog.inst().getAdId();
        Intrinsics.checkNotNullExpressionValue(adId, "getAdId(...)");
        mapLJI.put("ad_id", adId);
        DataCenter dataCenter = getOpenPlatformContext().c;
        if (dataCenter != null) {
            zAreEqual = Intrinsics.areEqual(dataCenter.get("enter_from_dou_plus", (String) Boolean.FALSE), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            mapLJI.put("if_dou", ProfileManager.VERSION);
        } else {
            mapLJI.put("if_dou", "0");
        }
        String strLIZ = C1469660oEr.LIZ();
        if (strLIZ == null || StringsKt__StringsKt.isBlank(strLIZ)) {
            strLIZ = null;
        }
        String str2 = "natural";
        if (strLIZ == null) {
            strLIZ = "natural";
        }
        mapLJI.put("is_other_channel", strLIZ);
        String strLIZ2 = C1469660oEr.LIZ();
        if (strLIZ2 != null && !StringsKt__StringsKt.isBlank(strLIZ2)) {
            str2 = strLIZ2;
        }
        mapLJI.put("is_ad_channel", str2);
        mapLJI.putAll(C1469660oEr.LIZIZ());
        if (c1469540oEf != null && (strLIZIZ = c1469540oEf.LIZIZ()) != null && strLIZIZ.length() > 0 && !mapLJI.containsKey("clickid")) {
            mapLJI.put("click_id_nature", strLIZIZ);
        }
        AudienceMiniGameAppLogContextService audienceMiniGameAppLogContextService = (AudienceMiniGameAppLogContextService) getOpenPlatformContext().LIZIZ(AudienceMiniGameAppLogContextService.class);
        mapLJI.putAll(audienceMiniGameAppLogContextService.LJII());
        HashMap<String, String> mapLJI2 = audienceMiniGameAppLogContextService.LJI();
        if (mapLJI2 != null) {
            mapLJI.putAll(mapLJI2);
        }
        return mapLJI;
    }

    public final void LJIIJ(MountedMiniGameSource source, HashMap<String, String> map, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(source, "source");
        ALambdaS149S0400000_30 aLambdaS149S0400000_30 = new ALambdaS149S0400000_30((HashMap) map, (HashMap<String, String>) this, (AudienceLaunchMgContextService) source, (MountedMiniGameSource) function1, (Function1<? super String, Unit>) 2);
        if (!((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin()) {
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            Context context = getOpenPlatformContext().b;
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(C1621630sBy.LJJIII(R.string.__res_0x7f11946d));
            builder.setSource("open_platform");
            builder.setFromType(-1);
            Disposable disposableSubscribe = interfaceC1485280oe3User.login(context, builder.build()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, (AudienceLaunchMgContextService) aLambdaS149S0400000_30, (Function0<Unit>) 115), 427), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 976), 427));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            autoDispose(disposableSubscribe);
            return;
        }
        aLambdaS149S0400000_30.invoke();
    }
}
