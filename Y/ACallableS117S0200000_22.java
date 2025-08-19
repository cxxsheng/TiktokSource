package Y;

import X.AnonymousClass1980;
import X.C03AO;
import X.C1007470cDO;
import X.C913790ZmI;
import X.C914890Zo4;
import X.C921390ZyY;
import X.C921460Zyf;
import X.C934840aKF;
import X.C937760aOx;
import X.C937900aPB;
import X.C937920aPD;
import X.InterfaceC914670Zni;
import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.setting.PushSettingUpdater;
import com.bytedance.android.live.core.setting.TTLiveSettingUtil;
import com.bytedance.android.live.core.setting.v2.update.SettingIncStrategy;
import com.bytedance.android.livesdk.chatroom.room.backend.LiveRoomBackendUtils;
import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.TopViewMaskManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.nita.Nita;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCommonMobWidget;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponent;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStatusComponentV2;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ugc.aweme.AnchorTextInfo;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import com.ss.ugc.aweme.CommonAnchorStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ACallableS117S0200000_22 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final Object call$1(ACallableS117S0200000_22 aCallableS117S0200000_22) {
        return TTLiveSettingUtil.lambda$updateSettingsV2$0((JsonObject) aCallableS117S0200000_22.l0, (JsonObject) aCallableS117S0200000_22.l1);
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS117S0200000_22 aCallableS117S0200000_22) {
        return ((C913790ZmI) aCallableS117S0200000_22.l0).LIZ((Bitmap) aCallableS117S0200000_22.l1);
    }

    public static final Object call$10(ACallableS117S0200000_22 aCallableS117S0200000_22) {
        ((CheckLiveStatusComponentV2) aCallableS117S0200000_22.l0).u.LJIILJJIL((C03AO) aCallableS117S0200000_22.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$9(ACallableS117S0200000_22 aCallableS117S0200000_22) {
        ((CheckLiveStatusComponent) aCallableS117S0200000_22.l0).s.LJIILJJIL((C03AO) aCallableS117S0200000_22.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS117S0200000_22 aCallableS117S0200000_22) {
        return LiveRoomBackendUtils.LIZLLL(((C921460Zyf) aCallableS117S0200000_22.l1).c.c, (BackendData) aCallableS117S0200000_22.l0);
    }

    public static final Object call$4(ACallableS117S0200000_22 aCallableS117S0200000_22) {
        C921390ZyY c921390ZyY = (C921390ZyY) aCallableS117S0200000_22.l1;
        return c921390ZyY.a.generateBackendWrapperData(c921390ZyY.b.c, aCallableS117S0200000_22.l0);
    }

    public static final Object call$6(ACallableS117S0200000_22 aCallableS117S0200000_22) {
        ((InterfaceC914670Zni) aCallableS117S0200000_22.l0).onResult(((JSONObject) aCallableS117S0200000_22.l1).optBoolean("extra_show"), ((JSONObject) aCallableS117S0200000_22.l1).optString("cid"));
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS117S0200000_22 aCallableS117S0200000_22) throws JSONException {
        ((LivePreviewCommonMobWidget) aCallableS117S0200000_22.l0).Hi((Aweme) aCallableS117S0200000_22.l1);
        ((LivePreviewCommonMobWidget) aCallableS117S0200000_22.l0).Ci((Aweme) aCallableS117S0200000_22.l1);
        LivePreviewCommonMobWidget livePreviewCommonMobWidget = (LivePreviewCommonMobWidget) aCallableS117S0200000_22.l0;
        Aweme aweme = (Aweme) aCallableS117S0200000_22.l1;
        livePreviewCommonMobWidget.getClass();
        LivePreviewCommonMobWidget.Ki(aweme);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS117S0200000_22 aCallableS117S0200000_22) {
        JsonObject jsonObject = (JsonObject) aCallableS117S0200000_22.l0;
        JsonObject jsonObject2 = (JsonObject) aCallableS117S0200000_22.l1;
        C937920aPD.LIZ("update setting v2 from cold launch");
        C937760aOx c937760aOx = SettingIncStrategy.LIZ;
        boolean zLIZIZ = SettingIncStrategy.LIZIZ(SettingIncStrategy.IncScene.COLD_LAUNCH, jsonObject, jsonObject2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update setting v2, result: ");
        sb.append(zLIZIZ);
        sb.append(" thread = ");
        sb.append(ThreadMethodProxy.currentThread().getId());
        C937920aPD.LIZ(StringBuilderCache.release(sb));
        C937900aPB.LIZJ(jsonObject2);
        PushSettingUpdater.LIZ(jsonObject2, "cold_launch");
        C937920aPD.LIZ("update annie setting");
        C914890Zo4.LIZIZ();
        return GsonProtectorUtils.toJson(GsonHelper.get(), SettingIncStrategy.LIZ.LIZ.LIZ.LJFF());
    }

    public static final Object call$8(ACallableS117S0200000_22 aCallableS117S0200000_22) {
        ArrayList arrayList = new ArrayList();
        List list = (List) aCallableS117S0200000_22.l0;
        if (list != null) {
            Iterator it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                it.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (i < (list.size() * 2) / 3) {
                    arrayList.add(Integer.valueOf(R.layout.__res_0x7f0d1970));
                }
                i = i2;
            }
        }
        C934840aKF c934840aKF = new C934840aKF(CollectionsKt___CollectionsKt.toIntArray(arrayList), null);
        Nita nita = Nita.INSTANCE;
        nita.addNitaView(c934840aKF);
        nita.preCreateView("chat_room_vh_layout", 1, (Context) aCallableS117S0200000_22.l1);
        return nita;
    }

    public static final Object call$11(ACallableS117S0200000_22 aCallableS117S0200000_22) {
        CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct;
        String aid;
        Long l;
        String str;
        Integer numValueOf;
        String str2;
        String str3;
        String str4;
        AnchorTextInfo anchorTextInfo;
        AnchorTextInfo anchorTextInfo2;
        CommonAnchorStruct commonAnchorStruct;
        C1007470cDO c1007470cDO = new C1007470cDO();
        Aweme aweme = ((VideoItemParams) aCallableS117S0200000_22.l0).getAweme();
        if (aweme != null && (commonAnchorStruct = aweme.commonAnchor) != null) {
            commonAnchorBasicInfoStruct = commonAnchorStruct.basicInfo;
        } else {
            commonAnchorBasicInfoStruct = null;
        }
        VideoItemParams videoItemParams = (VideoItemParams) aCallableS117S0200000_22.l0;
        c1007470cDO.LIZLLL("enter_from", videoItemParams.getEventType());
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        c1007470cDO.LIZLLL("group_id", aid);
        Aweme aweme3 = videoItemParams.getAweme();
        if (aweme3 != null) {
            l = aweme3.authorUserId;
        } else {
            l = null;
        }
        c1007470cDO.LIZJ(l, "author_id");
        if (commonAnchorBasicInfoStruct != null) {
            str = commonAnchorBasicInfoStruct.id;
        } else {
            str = null;
        }
        c1007470cDO.LIZLLL("anchor_id", str);
        if (commonAnchorBasicInfoStruct != null) {
            numValueOf = Integer.valueOf(commonAnchorBasicInfoStruct.type);
        } else {
            numValueOf = null;
        }
        c1007470cDO.LIZJ(numValueOf, "anchor_type");
        if (commonAnchorBasicInfoStruct != null) {
            str2 = commonAnchorBasicInfoStruct.name;
        } else {
            str2 = null;
        }
        c1007470cDO.LIZLLL("anchor_name", str2);
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo2 = commonAnchorBasicInfoStruct.title) != null) {
            str3 = anchorTextInfo2.content;
        } else {
            str3 = null;
        }
        c1007470cDO.LIZLLL("anchor_title_tag", str3);
        if (commonAnchorBasicInfoStruct != null && (anchorTextInfo = commonAnchorBasicInfoStruct.desc) != null) {
            str4 = anchorTextInfo.content;
        } else {
            str4 = null;
        }
        c1007470cDO.LIZLLL("anchor_title", str4);
        c1007470cDO.LIZLLL("time", ((Long) aCallableS117S0200000_22.l1).toString());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("anchor_bind_time", c1007470cDO.LIZ, "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil", "com.ss.android.ugc.aweme.feed.anchor.framework.util.AnchorFrameworkMobUtil$mobAnchorBindTime$1", "call", "()Ljava/lang/Void;", "0");
        return null;
    }

    public static final Object call$5(ACallableS117S0200000_22 aCallableS117S0200000_22) throws JSONException {
        int i;
        Context context = (Context) aCallableS117S0200000_22.l0;
        Aweme aweme = ((TopViewMaskManager) aCallableS117S0200000_22.l1).LIZIZ;
        if (CommonAdDataBaseUtils.LJJJ(aweme) && SplashAdServices.LJII().LIZIZ() != 0) {
            if (!SplashAdServices.LJII().isColdStart()) {
                i = 2;
            } else {
                i = 1;
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - SplashAdServices.LJII().LIZIZ();
            SplashAdServices.LJII().LJIIIZ();
            HashMap map = new HashMap();
            map.put("feedduration", String.valueOf(jCurrentTimeMillis));
            map.put("awemelaunch", String.valueOf(i));
            HashMap map2 = new HashMap();
            map2.put("ad_extra_data", GsonProtectorUtils.toJson(new Gson(), map));
            AnonymousClass1980.onRawAdEvent(context, "feed_show", aweme, AnonymousClass1980.LJIILJJIL(context, aweme, map2, false));
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("duration", jCurrentTimeMillis);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.fee", "lawe1spspti", "org/json/JSONException", ProfileManager.VERSION);
            }
            TerminalMonitor.monitorStatusRate("awesome_splash_splash_time", 0, jSONObject);
        }
        return Unit.INSTANCE;
    }

    public ACallableS117S0200000_22(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
