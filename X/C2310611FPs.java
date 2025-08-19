package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.global.config.settings.pojo.CapsuleContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.DefaultContent;
import com.ss.android.ugc.aweme.global.config.settings.pojo.ResourceMaterial;
import com.ss.android.ugc.aweme.global.config.settings.pojo.UgAwemeActivitySetting;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@SingleCreationIgnoreTag
/* renamed from: X.1FPs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2310611FPs {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, int i, String str, Map paramsMap) {
        String activityId;
        String cycleId;
        ResourceMaterial value;
        CapsuleContent capsuleContent;
        DefaultContent defaultContent;
        String text;
        ResourceMaterial value2;
        String activityName;
        Integer numValueOf;
        String id;
        JSONObject jSONObject;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        if (context != null) {
            try {
                Activity activityLIZ = C1220130hkO.LIZ(context);
                Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                C1FPV c1fpv = (C1FPV) ViewModelProviders.of((FragmentActivity) activityLIZ).get(C1FPV.class);
                UgAwemeActivitySetting value3 = c1fpv.e.getValue();
                if (value3 != null) {
                    activityId = value3.getActivityId();
                } else {
                    activityId = null;
                }
                if (!paramsMap.containsKey("activity_id")) {
                    paramsMap.put("activity_id", activityId);
                }
                if (!paramsMap.containsKey("material_id")) {
                    ResourceMaterial value4 = c1fpv.a.getValue();
                    if (value4 != null) {
                        id = value4.getId();
                    } else {
                        id = null;
                    }
                    paramsMap.put("material_id", id);
                }
                if (!paramsMap.containsKey("pendant_type")) {
                    ResourceMaterial value5 = c1fpv.a.getValue();
                    if (value5 != null) {
                        numValueOf = Integer.valueOf(value5.getPendantType());
                    } else {
                        numValueOf = null;
                    }
                    paramsMap.put("pendant_type", numValueOf);
                }
                if (!paramsMap.containsKey("activity_name") && (value2 = c1fpv.a.getValue()) != null && (activityName = value2.getActivityName()) != null && IMExtensionsKt.isNonNullOrEmpty(activityName)) {
                    paramsMap.put("activity_name", activityName);
                }
                if (!paramsMap.containsKey(MiPushMessage.KEY_CONTENT) && (value = c1fpv.a.getValue()) != null && (capsuleContent = value.getCapsuleContent()) != null && (defaultContent = capsuleContent.getDefaultContent()) != null && (text = defaultContent.getText()) != null && IMExtensionsKt.isNonNullOrEmpty(text)) {
                    paramsMap.put(MiPushMessage.KEY_CONTENT, text);
                }
                if (!paramsMap.containsKey("cid")) {
                    ResourceMaterial value6 = c1fpv.a.getValue();
                    if (value6 != null) {
                        cycleId = value6.getCycleId();
                    } else {
                        cycleId = null;
                    }
                    if (IMExtensionsKt.isNonNullOrEmpty(cycleId) && cycleId != null) {
                        paramsMap.put("cid", cycleId);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.spe.ut.TerminalMonitorUtils", "mo", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        if (!paramsMap.containsKey("pendant_state")) {
            paramsMap.put("pendant_state", Integer.valueOf(C2310641FPv.LIZIZ(C2310641FPv.LIZ())));
        }
        try {
            jSONObject = new JSONObject(paramsMap);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.spe.ut.TerminalMonitorUtils", "bu", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject = null;
        }
        TerminalMonitor.monitorStatusRate(str, i, jSONObject);
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" - status=");
        sb.append(i);
        sb.append(" - ");
        try {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(paramsMap));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.spe.ut.TerminalMonitorUtils", "bu", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease == null) {
            strRelease = "";
        }
        campaignLogger.w("TerminalMonitorUtils", strRelease);
        Result.m1866constructorimpl(Unit.INSTANCE);
    }
}
