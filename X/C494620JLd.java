package X;

import android.util.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgRequestDialog;
import com.minigame.merge.miniapp.subscribe.SubscribeMsgService;
import com.minigame.merge.miniapp.subscribe.util.SubscribeMsgShowRecordUtil;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0JLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final /* synthetic */ class C494620JLd implements C0JC3 {
    public final /* synthetic */ C494630JLe LIZ;
    public final /* synthetic */ JSONArray LIZIZ;

    public /* synthetic */ C494620JLd(C494630JLe c494630JLe, JSONArray jSONArray) {
        this.LIZ = c494630JLe;
        this.LIZIZ = jSONArray;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0JLg] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0JLh] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0JLf] */
    public final void LIZ() throws JSONException {
        String str;
        C492190JBu templateMsgInfo;
        String str2;
        C494630JLe c494630JLe = this.LIZ;
        JSONArray jSONArray = this.LIZIZ;
        c494630JLe.getClass();
        final BdpAppContext bdpAppContext = c494630JLe.LIZ;
        final ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener = c494630JLe.LIZIZ;
        final ?? r0 = new AbstractC494750JLq(bdpAppContext, extendDataFetchListener) { // from class: X.0JLg
            public final ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> LIZJ;

            {
                this.LIZJ = extendDataFetchListener;
                this.LIZIZ = null;
            }

            @Override // X.AbstractC494750JLq
            public final JSONArray LIZ(JSONArray jSONArray2, ArrayMap<String, String> arrayMap) {
                if (jSONArray2 == null) {
                    return null;
                }
                SubscribeMsgService subscribeMsgService = (SubscribeMsgService) this.LIZ.getService(SubscribeMsgService.class);
                if (subscribeMsgService == null) {
                    return jSONArray2;
                }
                JSONArray jSONArray3 = new JSONArray();
                for (int i = 0; i < jSONArray2.length(); i++) {
                    String strOptString = jSONArray2.optString(i);
                    if (subscribeMsgService.isTemplateMsgSwitchOn(strOptString)) {
                        jSONArray3.put(strOptString);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("template = ");
                        sb.append(strOptString);
                        sb.append(" already switch on");
                        AppBrandLogger.d("SubscribeMsgFilter", StringBuilderCache.release(sb));
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("template = ");
                        sb2.append(strOptString);
                        sb2.append(" already switch off");
                        AppBrandLogger.d("SubscribeMsgFilter", StringBuilderCache.release(sb2));
                        if (arrayMap != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(arrayMap, strOptString, "reject");
                        }
                    }
                }
                if (jSONArray3.length() == 0) {
                    AppBrandLogger.d("SubscribeMsgFilter", "all template switches all off");
                    ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener2 = this.LIZJ;
                    if (extendDataFetchListener2 != null) {
                        extendDataFetchListener2.onCompleted(ExtendDataFetchResult.createCustomizeFail(SubscribeMsgError.TEMPLATES_SWITCHES_ALL_OFF));
                    }
                    return null;
                }
                return jSONArray3;
            }
        };
        final ?? r1 = new AbstractC494750JLq(bdpAppContext, extendDataFetchListener, r0) { // from class: X.0JLf
            public final ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> LIZJ;

            @Override // X.AbstractC494750JLq
            public final JSONArray LIZ(JSONArray jSONArray2, ArrayMap<String, String> arrayMap) {
                if (jSONArray2 == null) {
                    return null;
                }
                SubscribeMsgService subscribeMsgService = (SubscribeMsgService) this.LIZ.getService(SubscribeMsgService.class);
                if (subscribeMsgService == null) {
                    return jSONArray2;
                }
                int i = 1;
                int i2 = 1;
                for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                    C492190JBu templateMsgInfo2 = subscribeMsgService.getTemplateMsgInfo(jSONArray2.optString(i3));
                    if (i3 == 0) {
                        if (templateMsgInfo2 != null) {
                            i2 = templateMsgInfo2.LJFF;
                            i = templateMsgInfo2.LJ;
                        }
                    } else if (templateMsgInfo2 != null && (templateMsgInfo2.LJ != i || templateMsgInfo2.LJFF != i2)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("template type not the same, type = ");
                        sb.append(templateMsgInfo2.LJ);
                        sb.append(" timesType = ");
                        sb.append(templateMsgInfo2.LJFF);
                        AppBrandLogger.d("SubscribeMsgFilter", StringBuilderCache.release(sb));
                        ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener2 = this.LIZJ;
                        if (extendDataFetchListener2 != null) {
                            extendDataFetchListener2.onCompleted(ExtendDataFetchResult.createCustomizeFail(SubscribeMsgError.TEMPLATE_TYPE_MIXED));
                        }
                        return null;
                    }
                }
                return jSONArray2;
            }

            {
                this.LIZJ = extendDataFetchListener;
                this.LIZIZ = r0;
            }
        };
        final ?? r02 = new AbstractC494750JLq(bdpAppContext, extendDataFetchListener, r1) { // from class: X.0JLh
            public final ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> LIZJ;

            @Override // X.AbstractC494750JLq
            public final JSONArray LIZ(JSONArray jSONArray2, ArrayMap<String, String> arrayMap) {
                if (jSONArray2 == null || jSONArray2.length() <= 0) {
                    return null;
                }
                SubscribeMsgService subscribeMsgService = (SubscribeMsgService) this.LIZ.getService(SubscribeMsgService.class);
                if (subscribeMsgService == null) {
                    return jSONArray2;
                }
                JSONArray jSONArray3 = new JSONArray();
                for (int i = 0; i < jSONArray2.length(); i++) {
                    String strOptString = jSONArray2.optString(i);
                    C492190JBu templateMsgInfo2 = subscribeMsgService.getTemplateMsgInfo(strOptString);
                    if (templateMsgInfo2 != null && templateMsgInfo2.LIZLLL == 1) {
                        jSONArray3.put(strOptString);
                    } else {
                        ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener2 = this.LIZJ;
                        if (extendDataFetchListener2 != null) {
                            extendDataFetchListener2.onCompleted(ExtendDataFetchResult.createCustomizeFail(SubscribeMsgError.TEMPLATE_INVALID));
                        }
                        return null;
                    }
                }
                if (jSONArray3.length() == 0) {
                    AppBrandLogger.d("SubscribeMsgFilter", "all template not exist or invalid");
                    ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener3 = this.LIZJ;
                    if (extendDataFetchListener3 != null) {
                        extendDataFetchListener3.onCompleted(ExtendDataFetchResult.createCustomizeFail(SubscribeMsgError.TEMPLATE_INVALID));
                    }
                    return null;
                }
                return jSONArray3;
            }

            {
                this.LIZJ = extendDataFetchListener;
                this.LIZIZ = r1;
            }
        };
        JSONArray jSONArrayLIZIZ = new AbstractC494750JLq(bdpAppContext, extendDataFetchListener, r02) { // from class: X.0JLj
            public final ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> LIZJ;

            @Override // X.AbstractC494750JLq
            public final JSONArray LIZ(JSONArray jSONArray2, ArrayMap<String, String> arrayMap) {
                if (jSONArray2 == null) {
                    return null;
                }
                SubscribeMsgService subscribeMsgService = (SubscribeMsgService) this.LIZ.getService(SubscribeMsgService.class);
                if (subscribeMsgService != null && !subscribeMsgService.isMainSwitchOn()) {
                    AppBrandLogger.d("SubscribeMsgFilter", "mainSwitch off");
                    ExtendDataFetchListener<ArrayMap<String, String>, SubscribeMsgError> extendDataFetchListener2 = this.LIZJ;
                    if (extendDataFetchListener2 != null) {
                        extendDataFetchListener2.onCompleted(ExtendDataFetchResult.createCustomizeFail(SubscribeMsgError.MAIN_SWITCH_OFF));
                    }
                    return null;
                }
                return jSONArray2;
            }

            {
                this.LIZJ = extendDataFetchListener;
                this.LIZIZ = r02;
            }
        }.LIZIZ(jSONArray, c494630JLe.LIZJ);
        if (jSONArrayLIZIZ != null && jSONArrayLIZIZ.length() > 0) {
            ArrayList arrayList = new ArrayList();
            JSONArray jSONArray2 = new JSONArray();
            for (int i = 0; i < jSONArrayLIZIZ.length(); i++) {
                String strOptString = jSONArrayLIZIZ.optString(i);
                if (c494630JLe.LIZLLL.isTemplateMsgNoAsk(strOptString) && c494630JLe.LIZLLL.isTemplateMsgSwitchOn(strOptString)) {
                    arrayList.add(new C0JBW(strOptString, 2));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(c494630JLe.LIZJ, strOptString, "accept");
                } else if (c494630JLe.LIZLLL.getIsTemplateIdRequestedToday(strOptString)) {
                    AppBrandLogger.d("SubscribeMessageProcessor", "templateId $templateId is frequency control");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_put(c494630JLe.LIZJ, strOptString, "frequency_control");
                } else {
                    jSONArray2.put(strOptString);
                    c494630JLe.LIZLLL.recordTemplateIdRequestTime(strOptString);
                }
            }
            if (jSONArray2.length() == 0) {
                c494630JLe.LIZJ(arrayList);
                return;
            }
            SubscribeMsgService subscribeMsgService = c494630JLe.LIZLLL;
            if (subscribeMsgService != null && !subscribeMsgService.checkMainSwitchSimple()) {
                c494630JLe.LIZLLL.recordMainSwitch(true);
            }
            c494630JLe.LIZ.getCurrentActivity();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i2 = 1;
            int i3 = 1;
            for (int i4 = 0; i4 < jSONArray2.length(); i4++) {
                String strOptString2 = jSONArray2.optString(i4);
                SubscribeMsgService subscribeMsgService2 = c494630JLe.LIZLLL;
                if (subscribeMsgService2 != null) {
                    templateMsgInfo = subscribeMsgService2.getTemplateMsgInfo(strOptString2);
                } else {
                    templateMsgInfo = null;
                }
                if (i4 == 0) {
                    if (templateMsgInfo != null) {
                        i2 = templateMsgInfo.LJ;
                        i3 = templateMsgInfo.LJFF;
                        str2 = templateMsgInfo.LIZIZ;
                    }
                    str2 = "";
                } else if (templateMsgInfo != null) {
                    str2 = templateMsgInfo.LIZIZ;
                } else {
                    str2 = "";
                }
                linkedHashMap.put(strOptString2, str2);
                ((SubscribeMsgShowRecordUtil) c494630JLe.LIZ.getService(SubscribeMsgShowRecordUtil.class)).recordTemplateMsgAuthShow(strOptString2);
            }
            boolean z = c494630JLe.LIZLLL.getAuthShowConfig(i2, i3).LIZJ;
            if (i3 == 2) {
                str = "permanent";
            } else {
                str = "once";
            }
            new SubscribeMsgRequestDialog(c494630JLe.LIZ, linkedHashMap, z, new C494770JLs(c494630JLe, str, linkedHashMap, i3, arrayList)).showDialog((FragmentActivity) c494630JLe.LIZ.getCurrentActivity());
            BdpAppContext bdpAppContext2 = c494630JLe.LIZ;
            int i5 = C482310Ip0.LIZIZ;
            C0J9U.LJFF(new RunnableC482550IpO(bdpAppContext2, str), ThreadPools.backGround(), true);
        }
    }
}
