package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.openplatform.impl.base.context.ContextServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.miniappcommon.launch.CommonLaunchContextService;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@ContextServiceImpl(audienceService = "com.bytedance.android.live.openplatform.impl.miniappaudience.launch.AudienceLaunchContextService", liveAnchorService = "com.bytedance.android.live.openplatform.impl.miniappanchor.launch.LiveAnchorLaunchContextService", previewAnchorService = "com.bytedance.android.live.openplatform.impl.miniappanchor.launch.PreviewAnchorLaunchContextService")
/* renamed from: X.0oEk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1469590oEk extends AbstractC1465370o7w {
    public static final C1469640oEp Companion = new Object() { // from class: X.0oEp
    };

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1469590oEk(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final Map<String, String> getMergedAdParams(Map<String, String> map) {
        Object objCreateFailure;
        String strOptString;
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(map);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String adId = LiveAdLog.inst().getAdId();
        Intrinsics.checkNotNullExpressionValue(adId, "getAdId(...)");
        linkedHashMap2.put("aid", adId);
        String creativeId = LiveAdLog.inst().getCreativeId();
        Intrinsics.checkNotNullExpressionValue(creativeId, "getCreativeId(...)");
        linkedHashMap2.put("cid", creativeId);
        String logExtra = LiveAdLog.inst().getLogExtra();
        try {
            objCreateFailure = new JSONObject(logExtra);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min26.lau.lau8", "gmer1adp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        String str2 = "";
        if (jSONObject == null || (strOptString = jSONObject.optString("clickid")) == null) {
            strOptString = "";
        }
        linkedHashMap2.put("clickid", strOptString);
        Intrinsics.checkNotNull(logExtra);
        linkedHashMap2.put("log_extra", logExtra);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty((String) entry.getValue())) {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
        }
        linkedHashMap.putAll(linkedHashMap3);
        if (linkedHashMap.isEmpty()) {
            return MapsKt__MapsKt.emptyMap();
        }
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        try {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(KtExtensionKt.LJI(linkedHashMap));
            Result.m1866constructorimpl(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.o.im.min26.lau.lau8", "gmer1adp", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
            str = objCreateFailure2;
        }
        if (!Result.m1872isFailureimpl(str)) {
            str2 = str;
        }
        linkedHashMap4.put("ad_params", str2);
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str3 = (String) entry2.getKey();
            int iHashCode = str3.hashCode();
            if (iHashCode != 96572) {
                if (iHashCode != 98494) {
                    if (iHashCode == 860524707 && str3.equals("clickid")) {
                        linkedHashMap4.put("clickid", entry2.getValue());
                    }
                } else if (str3.equals("cid")) {
                    linkedHashMap4.put("cid", entry2.getValue());
                    linkedHashMap4.put("creativeid", entry2.getValue());
                }
            } else if (str3.equals("aid")) {
                linkedHashMap4.put("aid", entry2.getValue());
                linkedHashMap4.put("adid", entry2.getValue());
            }
        }
        return linkedHashMap4;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getLaunchSchema(java.lang.String r10, X.C1469600oEl r11) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1469590oEk.getLaunchSchema(java.lang.String, X.0oEl):java.lang.String");
    }

    public void openMiniApp(String schema, C1469600oEl launchParams, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        ((CommonLaunchContextService) getOpenPlatformContext().LIZIZ(CommonLaunchContextService.class)).openMicroApp(getLaunchSchema(schema, launchParams), null, function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void openMiniApp$default(AbstractC1469590oEk abstractC1469590oEk, String str, C1469600oEl c1469600oEl, Function0 function0, int i, Object obj) {
        if (obj == null) {
            if ((i & 4) != 0) {
                function0 = null;
            }
            abstractC1469590oEk.openMiniApp(str, c1469600oEl, function0);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: openMiniApp");
    }
}
