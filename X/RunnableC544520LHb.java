package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.common.BaseShareContext;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.local_test.services.openplatform.IOpenPlatformLocalService;
import com.ss.android.ugc.aweme.openplatform.manager.OneActionCheck;
import com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob;
import com.ss.android.ugc.aweme.openplatform.share.ShareMobExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0LHb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC544520LHb implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ ShareCallbackMob a;
    public final /* synthetic */ Function1<EventJsonBuilder, Unit> b;

    /* JADX WARN: Multi-variable type inference failed */
    public RunnableC544520LHb(ShareCallbackMob shareCallbackMob, Function1<? super EventJsonBuilder, Unit> function1) {
        this.a = shareCallbackMob;
        this.b = function1;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        Object obj;
        JSONObject jSONObject;
        boolean z;
        String str;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        ShareCallbackMob shareCallbackMob = this.a;
        BaseShareContext baseShareContext = shareCallbackMob.LIZ;
        if (baseShareContext != null) {
            eventJsonBuilderNewBuilder.addValuePair("share_action", "share");
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            ShareMobExtKt.LIZ(baseShareContext, eventJsonBuilderNewBuilder, shareCallbackMob.LIZJ);
        }
        ShareCallbackMob shareCallbackMob2 = this.a;
        C0LHN c0lhn = shareCallbackMob2.LIZIZ;
        if (c0lhn != null) {
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            String str2 = c0lhn.LIZIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            eventJsonBuilderNewBuilder.addValuePair("client_key", str2);
            String str4 = c0lhn.LIZIZ;
            if (str4 != null && str4.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            String str5 = "0";
            if (z) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            eventJsonBuilderNewBuilder.addValuePair("enter_method", str);
            eventJsonBuilderNewBuilder.addValuePair("terminal_page", String.valueOf(ShareCallbackMob.TerminalPage.IM.ordinal()));
            String callerVersion = c0lhn.getCallerVersion();
            if (callerVersion == null) {
                callerVersion = "";
            }
            eventJsonBuilderNewBuilder.addValuePair("sdk_version", callerVersion);
            if (shareCallbackMob2.LJFF) {
                str5 = ProfileManager.VERSION;
            }
            eventJsonBuilderNewBuilder.addValuePair("is_cold_start", str5);
            String str6 = c0lhn.LJII;
            if (str6 != null) {
                str3 = str6;
            }
            eventJsonBuilderNewBuilder.addValuePair("im_share_type", str3);
            eventJsonBuilderNewBuilder.addValuePair("share_action", "im");
            eventJsonBuilderNewBuilder.addValuePair("local_share_id", c0lhn.LJIIIIZZ);
        }
        Function1<EventJsonBuilder, Unit> function1 = this.b;
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        function1.invoke(eventJsonBuilderNewBuilder);
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("monitor_openlatform_business_callback", jSONObjectBuild, "com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob", "com.ss.android.ugc.aweme.openplatform.share.ShareCallbackMob$mob$1", "run", "()V", "0");
        IOpenPlatformLocalService openPlatformLocalService = LocalTest.get().getOpenPlatformLocalService();
        if (openPlatformLocalService != null) {
            openPlatformLocalService.onShareMob("monitor_openlatform_business_callback", PrefetchConfigKt.toStringMap(jSONObjectBuild));
        }
        BaseShareContext baseShareContext2 = this.a.LIZ;
        if (baseShareContext2 != null) {
            HashMap<String, Object> hasMap = eventJsonBuilderNewBuilder.getHasMap();
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
            if (hasMap != null) {
                obj = hasMap.get("callback_type");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "start")) {
                C544530LHc c544530LHc = OneActionCheck.LJFF;
                OneActionCheck value = OneActionCheck.LJI.getValue();
                String openShareLocalId = baseShareContext2.openShareLocalId;
                Intrinsics.checkNotNullExpressionValue(openShareLocalId, "openShareLocalId");
                value.getClass();
                Map<String, ?> all = value.LIZ().getAll();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("all=");
                sb.append(all.keySet());
                sb.append("  actions=");
                sb.append(value.LIZLLL.getValue());
                sb.append(" actionId=");
                sb.append(openShareLocalId);
                C535900KtF.LIZ("OneActionCheck", StringBuilderCache.release(sb));
                synchronized (c544530LHc) {
                    Intrinsics.checkNotNull(all);
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        if (!((ConcurrentHashMap) value.LIZLLL.getValue()).containsKey(entry.getKey())) {
                            String string = value.LIZ().getString(entry.getKey(), "");
                            value.LIZ().erase(entry.getKey());
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("丢失了回调 actionId=");
                            sb2.append(entry.getKey());
                            sb2.append(" params=");
                            sb2.append(string);
                            C535900KtF.LIZJ("OneActionCheck", StringBuilderCache.release(sb2), null);
                            try {
                                jSONObject = new JSONObject(string);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.man.one2", "st", "java/lang/Exception", ProfileManager.VERSION);
                                jSONObject = null;
                            }
                            value.LIZIZ.invoke(jSONObject);
                        }
                    }
                }
                ((ConcurrentHashMap) value.LIZLLL.getValue()).put(openShareLocalId, "");
                Keva kevaLIZ = value.LIZ();
                if (jSONObjectBuild != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectBuild);
                }
                kevaLIZ.storeString(openShareLocalId, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return;
            }
            if (Intrinsics.areEqual(obj, "middle")) {
                C544530LHc c544530LHc2 = OneActionCheck.LJFF;
                OneActionCheck value2 = OneActionCheck.LJI.getValue();
                String openShareLocalId2 = baseShareContext2.openShareLocalId;
                Intrinsics.checkNotNullExpressionValue(openShareLocalId2, "openShareLocalId");
                value2.getClass();
                try {
                    JSONObject jSONObject2 = new JSONObject(value2.LIZ().getString(openShareLocalId2, ""));
                    if (jSONObjectBuild != null) {
                        Iterator<String> itKeys = jSONObjectBuild.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            jSONObject2.put(next, jSONObjectBuild.opt(next));
                        }
                    }
                    value2.LIZ().storeString(openShareLocalId2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    return;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.man.one2", "up", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            if (Intrinsics.areEqual(obj, "end") && !Intrinsics.areEqual(eventJsonBuilderNewBuilder.getHasMap().get("is_from_draft"), ProfileManager.VERSION)) {
                C544530LHc c544530LHc3 = OneActionCheck.LJFF;
                OneActionCheck value3 = OneActionCheck.LJI.getValue();
                String openShareLocalId3 = baseShareContext2.openShareLocalId;
                Intrinsics.checkNotNullExpressionValue(openShareLocalId3, "openShareLocalId");
                value3.getClass();
                if (!((ConcurrentHashMap) value3.LIZLLL.getValue()).containsKey(openShareLocalId3)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("多次了回调 actionId=");
                    sb3.append(openShareLocalId3);
                    sb3.append(" params=");
                    sb3.append(jSONObjectBuild);
                    C535900KtF.LIZJ("OneActionCheck", StringBuilderCache.release(sb3), null);
                    value3.LIZ().erase(openShareLocalId3);
                    value3.LIZJ.invoke(jSONObjectBuild);
                    return;
                }
                ((ConcurrentHashMap) value3.LIZLLL.getValue()).remove(openShareLocalId3);
                value3.LIZ().erase(openShareLocalId3);
            }
        }
    }
}
