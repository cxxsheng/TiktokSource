package X;

import X.C1030510coY;
import X.C1030520coZ;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYPackageCallback;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS71S2100000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0coY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030510coY implements InterfaceC1026950cio, InterfaceC1676680tcl {
    public static int LJIIJJI;
    public final InterfaceC1659530tB6 LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public Aweme LIZLLL;
    public final C1027550cjm LJ;
    public final Map<String, Aweme> LJFF;
    public boolean LJI;
    public List<C1030530coa> LJII;
    public List<Integer> LJIIIIZZ;
    public boolean LJIIIZ;
    public JSONObject LJIIJ;

    @Override // X.InterfaceC1026950cio
    public final void LIZLLL(int i) {
    }

    @Override // X.InterfaceC1026950cio
    public final void LJFF() {
    }

    @Override // X.InterfaceC1026950cio
    public final void onAttach() {
    }

    @Override // X.InterfaceC1026950cio
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1026950cio
    public final void onPause() {
    }

    @Override // X.InterfaceC1026950cio
    public final void onResume() {
    }

    public final void LJIIZILJ() throws JSONException {
        int iIntValue;
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        final JSONArray jSONArray = new JSONArray();
        try {
            int size = this.LJIIIIZZ.size();
            for (int i = 0; i < size; i++) {
                Integer num = this.LJIIIIZZ.get(i);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = UserPublishActiveness.INVALID_VALUE;
                }
                if (LJIIJJI >= iIntValue) {
                    JSONObject jSONObjectOptJSONObject2 = this.LJIIJ.optJSONObject("params");
                    if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("refresh")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i)) != null) {
                        jSONObjectOptJSONObject.put("real_offset", LJIIJJI);
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    LJIILLIIL("newRefreshItem = " + jSONObjectOptJSONObject);
                    if (jSONObjectOptJSONObject != null) {
                        jSONArray.put(jSONObjectOptJSONObject);
                    }
                }
            }
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "trrreftpi", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "IndexOutOfBoundsException";
            }
            LJIILL(message);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "trrreftpi", "org/json/JSONException", ProfileManager.VERSION);
            String message2 = e2.getMessage();
            if (message2 == null) {
                message2 = "JSONException";
            }
            LJIILL(message2);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "trrreftpi", "java/lang/Exception", ProfileManager.VERSION);
            String message3 = e3.getMessage();
            if (message3 == null) {
                message3 = "Exception";
            }
            LJIILL(message3);
        }
        if (jSONArray.length() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportRefreshToPitaya params = ");
            sb.append(jSONArray);
            LJIILLIIL(StringBuilderCache.release(sb));
            ThreadPoolHelper.getIOExecutor().execute(new Runnable(this) { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.ecfeedcard.ECFeedCardWidget$reportRefreshToPitaya$1
                public CallbackRunnable _d_p;
                public final /* synthetic */ C1030510coY b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                    JSONObject jSONObject = new JSONObject();
                    JSONArray jSONArray2 = jSONArray;
                    C1030510coY c1030510coY = this.b;
                    try {
                        jSONObject.put("method", "refresh");
                        jSONObject.put("params", jSONArray2);
                    } catch (JSONException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.f.ecf.ECFeedCardWidget$reportRefreshToPitaya$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        String message4 = e4.getMessage();
                        if (message4 == null) {
                            message4 = "json exception";
                        }
                        c1030510coY.getClass();
                        C1030510coY.LJIILL(message4);
                    }
                    PTYTaskData pTYTaskData = new PTYTaskData(jSONObject);
                    PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, null, -1.0f);
                    final C1030510coY c1030510coY2 = this.b;
                    final JSONArray jSONArray3 = jSONArray;
                    core.runTask("aweme_ecom_feed_card", pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.ecfeedcard.ECFeedCardWidget$reportRefreshToPitaya$1.2
                        @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                        public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                            C1030510coY c1030510coY3 = c1030510coY2;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("run method refresh success? = ");
                            sb2.append(z);
                            sb2.append(" params = ");
                            sb2.append(jSONArray3);
                            String strRelease = StringBuilderCache.release(sb2);
                            c1030510coY3.getClass();
                            C1030510coY.LJIILLIIL(strRelease);
                        }
                    });
                }
            });
        }
    }

    public static void LJIILL(String str) {
        ECALogService.INSTANCE.logERROR("ECFeedCardWidget", str);
    }

    public static void LJIILLIIL(String str) {
        C858503Gy.LIZ.LIZ("ECFeedCardWidget", str);
    }

    @Override // X.InterfaceC1026950cio
    public final void LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @Override // X.InterfaceC1026950cio
    public final void LJI(C1026620ciH event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public static JSONObject LJIILIIL(String str) {
        try {
            if (str != null) {
                return new JSONObject(str);
            }
            return new JSONObject();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "gexj", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public C1030510coY(InterfaceC1659530tB6 feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.LIZ = feedContext;
        new Gson();
        this.LJ = new C1027550cjm();
        this.LJFF = new LinkedHashMap();
        this.LJII = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIIIZZ = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIIZ = true;
        this.LJIIJ = new JSONObject();
    }

    @Override // X.InterfaceC1026950cio
    public final void LIZIZ(List list) throws JSONException {
        Intrinsics.checkNotNullParameter(list, "list");
        LJIIJJI++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleRefreshResult recommendFeedReqTimes = ");
        sb.append(LJIIJJI);
        LJIILLIIL(StringBuilderCache.release(sb));
        LJIIZILJ();
    }

    @Override // X.InterfaceC1676680tcl
    public final void LJIIIIZZ(C1030540cob result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C1026280chj c1026280chj = C1026280chj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insert fail: ");
        sb.append(result.LIZIZ);
        String content = StringBuilderCache.release(sb);
        c1026280chj.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("insert fail: ");
        sb2.append(result.LIZIZ);
        LJIILLIIL(StringBuilderCache.release(sb2));
        this.LJI = false;
    }

    @Override // X.InterfaceC1026950cio
    public final void LJIIJ(List list) throws JSONException {
        Intrinsics.checkNotNullParameter(list, "list");
        LJIIJJI++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleLoadMore recommendFeedReqTimes = ");
        sb.append(LJIIJJI);
        LJIILLIIL(StringBuilderCache.release(sb));
        LJIIZILJ();
    }

    public static List LJIILJJIL(String str) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArrayOptJSONArray = LJIILIIL(str).optJSONArray("trans_type");
            if (jSONArrayOptJSONArray == null) {
                jSONArrayOptJSONArray = new JSONArray();
            }
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                Intrinsics.checkNotNull(strOptString);
                if (strOptString.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    arrayList.add(strOptString);
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return arrayList;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "gtra5tyli", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return arrayList;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            java.lang.String r5 = "1"
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            r7 = 0
            if (r8 == 0) goto L13
            java.lang.String r0 = r8.ecomVideoBusinessParams     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L13
            org.json.JSONObject r6 = X.C1027390cjW.LJ(r0)     // Catch: java.lang.Throwable -> L70
            goto L14
        L13:
            r6 = r7
        L14:
            if (r8 == 0) goto L1f
            java.lang.String r0 = r8.videoEcomSearchCardInfo     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L1f
            org.json.JSONObject r3 = X.C1027390cjW.LJ(r0)     // Catch: java.lang.Throwable -> L70
            goto L20
        L1f:
            r3 = r7
        L20:
            if (r6 == 0) goto L45
            java.util.Iterator r2 = r6.keys()     // Catch: java.lang.Throwable -> L70
            if (r2 == 0) goto L45
        L28:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L45
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = r6.optString(r1)     // Catch: java.lang.Throwable -> L70
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L28
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L70
            r4.add(r1)     // Catch: java.lang.Throwable -> L70
            goto L28
        L45:
            if (r3 == 0) goto L6c
            java.util.Iterator r2 = r3.keys()     // Catch: java.lang.Throwable -> L70
            if (r2 == 0) goto L6c
        L4d:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L6a
            java.lang.Object r1 = r2.next()     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = r3.optString(r1)     // Catch: java.lang.Throwable -> L70
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L4d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L70
            r4.add(r1)     // Catch: java.lang.Throwable -> L70
            goto L4d
        L6a:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L70
        L6c:
            kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Throwable -> L70
            goto L81
        L70:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Throwable"
            java.lang.String r1 = "c.s.a.u.aw.com2.sd.f.ecf.ecf1"
            java.lang.String r0 = "gcarmarli"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r0)
        L81:
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r4)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1030510coY.LJIIL(com.ss.android.ugc.aweme.feed.model.Aweme):java.util.List");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ac  */
    @Override // X.InterfaceC1676680tcl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C1030540cob r14) {
        /*
            Method dump skipped, instructions count: 281
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1030510coY.LIZ(X.0cob):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    @Override // X.InterfaceC1026950cio
    public final void LJ(final JSONObject message) {
        final C1030520coZ params;
        Aweme aweme;
        String str;
        int iIntValue;
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on message ");
        sb.append(message);
        LJIILLIIL(StringBuilderCache.release(sb));
        try {
            Object objFromJson = new Gson().fromJson(message.optString("params"), C1030520coZ.class);
            Intrinsics.checkNotNull(objFromJson);
            params = (C1030520coZ) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "gfecarpip", "java/lang/Exception", ProfileManager.VERSION);
            params = new C1030520coZ(null, null, null, null, null, null, null);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("FeedCardPitayaParams ");
        sb2.append(params);
        LJIILLIIL(StringBuilderCache.release(sb2));
        if (Intrinsics.areEqual(message.optString("type"), "bridge_runtask")) {
            Intrinsics.checkNotNullParameter(params, "params");
            ThreadPoolHelper.getIOExecutor().execute(new Runnable(this) { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.ecfeedcard.ECFeedCardWidget$runOtherPackageInfo$1
                public CallbackRunnable _d_p;
                public final /* synthetic */ C1030510coY c;

                {
                    this.c = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObjectOptJSONObject;
                    IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                    String strLIZLLL = params.LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    JSONObject jSONObjectOptJSONObject2 = message.optJSONObject("params");
                    if (jSONObjectOptJSONObject2 != null) {
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("params");
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    PTYTaskData pTYTaskData = new PTYTaskData(jSONObjectOptJSONObject);
                    PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, null, -1.0f);
                    final C1030510coY c1030510coY = this.c;
                    final C1030520coZ c1030520coZ = params;
                    final JSONObject jSONObject = message;
                    core.runTask(strLIZLLL, pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.ecfeedcard.ECFeedCardWidget$runOtherPackageInfo$1.1
                        @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                        public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) throws JSONException {
                            JSONObject params2;
                            if (!z) {
                                C1030510coY c1030510coY2 = c1030510coY;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("bridgeRunTask result error: ");
                                sb3.append(pTYError);
                                String strRelease = StringBuilderCache.release(sb3);
                                c1030510coY2.getClass();
                                C1030510coY.LJIILL(strRelease);
                            }
                            JSONObject jSONObject2 = new JSONObject();
                            C1030520coZ c1030520coZ2 = c1030520coZ;
                            C1030510coY c1030510coY3 = c1030510coY;
                            JSONObject jSONObject3 = jSONObject;
                            try {
                                jSONObject2.put("method", c1030520coZ2.LIZLLL());
                                JSONArray jSONArray = new JSONArray();
                                JSONObject jSONObject4 = new JSONObject();
                                jSONObject4.put("success", z);
                                if (pTYTaskData2 == null) {
                                    params2 = null;
                                } else {
                                    params2 = pTYTaskData2.getParams();
                                }
                                jSONObject4.put("params", params2);
                                jSONObject4.put(MiPushMessage.KEY_EXTRA, jSONObject3.optJSONObject(MiPushMessage.KEY_EXTRA));
                                jSONObject2.put("params", jSONArray.put(jSONObject4));
                            } catch (JSONException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.f.ecf.ECFeedCardWidget$runOtherPackageInfo$1$1", "ores", "org/json/JSONException", ProfileManager.VERSION);
                                String message2 = e2.getMessage();
                                if (message2 == null) {
                                    message2 = "json exception";
                                }
                                c1030510coY3.getClass();
                                C1030510coY.LJIILL(message2);
                            }
                            final C1030510coY c1030510coY4 = c1030510coY;
                            c1030510coY4.getClass();
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("runPitayaBridge params = ");
                            sb4.append(jSONObject2);
                            C1030510coY.LJIILLIIL(StringBuilderCache.release(sb4));
                            PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId())).runTask("aweme_ecom_feed_card", new PTYTaskData(jSONObject2), new PTYTaskConfig(false, null, -1.0f), new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.ecfeedcard.ECFeedCardWidget$runPitayaBridge$1
                                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                                public void onResult(boolean z2, PTYError pTYError2, PTYTaskData pTYTaskData3, PTYPackageInfo pTYPackageInfo2) {
                                    C1030510coY c1030510coY5 = c1030510coY4;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("runPitayaBridge success? = ");
                                    sb5.append(z2);
                                    sb5.append(", error=");
                                    sb5.append(pTYError2);
                                    sb5.append(", output=");
                                    sb5.append(pTYTaskData3);
                                    String strRelease2 = StringBuilderCache.release(sb5);
                                    c1030510coY5.getClass();
                                    C1030510coY.LJIILLIIL(strRelease2);
                                }
                            });
                            C1030510coY c1030510coY5 = c1030510coY;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("bridgeRunTask outputJSON ");
                            sb5.append(jSONObject2);
                            String strRelease2 = StringBuilderCache.release(sb5);
                            c1030510coY5.getClass();
                            C1030510coY.LJIILLIIL(strRelease2);
                        }
                    });
                }
            });
        }
        if (Intrinsics.areEqual(message.optString("type"), "config")) {
            this.LJIIIZ = false;
            List<C02M2> listLJFF = params.LJFF();
            if (listLJFF != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
                Iterator it = listLJFF.iterator();
                while (it.hasNext()) {
                    EmptyList.add(((C02M2) it.next()).LIZ());
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            this.LJIIIIZZ = EmptyList;
            List<C1030530coa> listLJ = params.LJ();
            if (listLJ == null) {
                listLJ = CollectionsKt__CollectionsKt.emptyList();
            }
            this.LJII = listLJ;
            Iterator it2 = listLJ.iterator();
            while (it2.hasNext()) {
                ((C1030530coa) it2.next()).LIZJ();
            }
            this.LJIIJ = message;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("refreshConfig ");
            sb3.append(this.LJIIIIZZ);
            sb3.append(", playDurationConfig:");
            sb3.append(this.LJII);
            sb3.append(' ');
            LJIILLIIL(StringBuilderCache.release(sb3));
        }
        if (Intrinsics.areEqual(message.optString("type"), "insert_card")) {
            String strLIZIZ = params.LIZIZ();
            String strLIZ = params.LIZ();
            Integer numLIZJ = params.LIZJ();
            if (LJIIJJI(strLIZIZ, strLIZ) && !this.LJI) {
                this.LJI = true;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("doRealInsert offset is ");
                sb4.append(numLIZJ);
                sb4.append(" businessId is ");
                sb4.append(strLIZ);
                LJIILLIIL(StringBuilderCache.release(sb4));
                JSONObject jSONObjectLJIILIIL = LJIILIIL(strLIZIZ);
                List listLJIILJJIL = LJIILJJIL(strLIZIZ);
                Iterator it3 = ((LinkedHashMap) this.LJFF).keySet().iterator();
                while (it3.hasNext()) {
                    ((ArrayList) listLJIILJJIL).remove(it3.next());
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObjectLJIILIIL.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (Intrinsics.areEqual(next, "trans_type")) {
                        linkedHashMap.put(next, FormatExtensionKtKt.toJSONString(listLJIILJJIL));
                    } else {
                        linkedHashMap.put(next, jSONObjectLJIILIIL.optString(next));
                    }
                }
                if (strLIZ != null) {
                    AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
                    if (numLIZJ != null) {
                        iIntValue = numLIZJ.intValue();
                    } else {
                        iIntValue = 3;
                    }
                    alienCardTemplateManager.LJ(strLIZ, iIntValue, 0, this.LIZ, linkedHashMap, this, new ALambdaS71S2100000_24(this, strLIZIZ, strLIZ, 1));
                } else {
                    this.LJI = false;
                    LJIILL("tryInsertCard businessId is null");
                }
            }
        }
        if (Intrinsics.areEqual(message.optString("type"), "delete_card")) {
            List<String> listLJI = params.LJI();
            String strLIZ2 = params.LIZ();
            if (strLIZ2 != null) {
                LJIILLIIL("tryRemoveCard transTypes is " + listLJI);
                if (listLJI != null) {
                    try {
                        int size = listLJI.size();
                        for (int i = 0; i < size; i++) {
                            String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listLJI, i);
                            if (str2 != null && (aweme = (Aweme) ((LinkedHashMap) this.LJFF).get(str2)) != null) {
                                this.LJFF.remove(str2);
                                AlienCardTemplateManager alienCardTemplateManager2 = AlienCardTemplateManager.LIZ;
                                InterfaceC1659530tB6 interfaceC1659530tB6 = this.LIZ;
                                alienCardTemplateManager2.getClass();
                                boolean zLIZLLL = AlienCardTemplateManager.LIZLLL(aweme, interfaceC1659530tB6, strLIZ2);
                                StringBuilder sb5 = new StringBuilder();
                                sb5.append("tryRemoveCard remove ");
                                sb5.append(strLIZ2);
                                sb5.append(' ');
                                if (zLIZLLL) {
                                    str = "success";
                                } else {
                                    str = "fail";
                                }
                                sb5.append(str);
                                LJIILLIIL(sb5.toString());
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "trremcar", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        }
    }

    public final boolean LJIIJJI(String str, String str2) {
        String aid;
        String aid2;
        if (str2 == null) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(LJIILIIL(str).optString("client_extra", "{}"));
            C1026280chj c1026280chj = C1026280chj.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("need_check_next_video_is_ad = ");
            sb.append(jSONObject.optString("need_check_next_video_is_ad"));
            String content = StringBuilderCache.release(sb);
            c1026280chj.getClass();
            Intrinsics.checkNotNullParameter(content, "content");
            if (Intrinsics.areEqual(jSONObject.optString("need_check_next_video_is_ad"), ProfileManager.VERSION)) {
                IFeedDataContext iFeedDataContextFeedDataContext = this.LIZ.feedDataContext();
                Aweme aweme = this.LIZLLL;
                if (aweme != null) {
                    aid2 = aweme.getAid();
                } else {
                    aid2 = null;
                }
                Aweme item = this.LIZ.feedDataContext().getItem(iFeedDataContextFeedDataContext.getAwemePosition(aid2) + 1);
                if (item != null && item.isAd()) {
                    LJIILLIIL("next position is ad!!!");
                    return false;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "chcanins", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        List listLJIILJJIL = LJIILJJIL(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkCanInsert transTypes ");
        sb2.append(listLJIILJJIL);
        LJIILLIIL(StringBuilderCache.release(sb2));
        Iterator it = ((ArrayList) listLJIILJJIL).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (this.LJFF.containsKey(next)) {
                IFeedDataContext iFeedDataContextFeedDataContext2 = this.LIZ.feedDataContext();
                Aweme aweme2 = (Aweme) ((LinkedHashMap) this.LJFF).get(next);
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                if (iFeedDataContextFeedDataContext2.getAwemePosition(aid) < 0) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1026950cio
    public final void LJIIIZ(int i, int i2) {
        Aweme aweme;
        String aid;
        Integer numLIZIZ;
        Object next;
        int iIndexOf;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectPut;
        JSONObject jSONObjectPut2;
        if (this.LIZIZ && (aweme = this.LIZLLL) != null && (aid = aweme.getAid()) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            try {
                List<String> listLJIIL = LJIIL(this.LIZLLL);
                for (String str : listLJIIL) {
                    Iterator<T> it = this.LJII.iterator();
                    while (true) {
                        numLIZIZ = null;
                        if (it.hasNext()) {
                            next = it.next();
                            if (((C1030530coa) next).LJ.contains(str)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1030530coa c1030530coa = (C1030530coa) next;
                    if (c1030530coa != null) {
                        iIndexOf = this.LJII.indexOf(c1030530coa);
                    } else {
                        iIndexOf = -1;
                    }
                    if (this.LIZJ) {
                        if (c1030530coa != null) {
                            numLIZIZ = c1030530coa.LIZ();
                        }
                    } else if (c1030530coa != null) {
                        numLIZIZ = c1030530coa.LIZIZ();
                    }
                    if (iIndexOf != -1 && numLIZIZ != null) {
                        int iIntValue = numLIZIZ.intValue();
                        Collection arrayList = (List) linkedHashMap.get(Integer.valueOf(iIntValue));
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        JSONObject jSONObjectOptJSONObject2 = this.LJIIJ.optJSONObject("params");
                        if (jSONObjectOptJSONObject2 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("play_duration")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(iIndexOf)) != null && (jSONObjectPut = jSONObjectOptJSONObject.put("aweme_id", aid)) != null && (jSONObjectPut2 = jSONObjectPut.put("can_use_type", FormatExtensionKtKt.toJSONString(listLJIIL))) != null) {
                            linkedHashMap.put(Integer.valueOf(iIntValue), CollectionsKt___CollectionsKt.plus((Collection<? extends JSONObject>) arrayList, jSONObjectPut2));
                        }
                    }
                }
            } catch (IndexOutOfBoundsException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "oplpro2cha1", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "IndexOutOfBoundsException";
                }
                LJIILL(message);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "oplpro2cha1", "org/json/JSONException", ProfileManager.VERSION);
                String message2 = e2.getMessage();
                if (message2 == null) {
                    message2 = "JSONException";
                }
                LJIILL(message2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "oplpro2cha1", "java/lang/Exception", ProfileManager.VERSION);
                String message3 = e3.getMessage();
                if (message3 == null) {
                    message3 = "Exception";
                }
                LJIILL(message3);
            }
            if (linkedHashMap.keySet().contains(Integer.valueOf(i2))) {
                final JSONArray jSONArray = new JSONArray();
                List list = (List) linkedHashMap.get(Integer.valueOf(i2));
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        jSONArray = jSONArray.put(it2.next());
                        Intrinsics.checkNotNullExpressionValue(jSONArray, "put(...)");
                    }
                }
                if (this.LJ.LIZ("time")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start run method play_duration params = ");
                    sb.append(jSONArray);
                    LJIILLIIL(StringBuilderCache.release(sb));
                    ThreadPoolHelper.getIOExecutor().execute(new Runnable(this) { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.ecfeedcard.ECFeedCardWidget$reportDurationToPitaya$1
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ C1030510coY b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                            JSONObject jSONObject = new JSONObject();
                            JSONArray jSONArray2 = jSONArray;
                            C1030510coY c1030510coY = this.b;
                            try {
                                jSONObject.put("method", "play_duration");
                                jSONObject.put("params", jSONArray2);
                            } catch (JSONException e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.f.ecf.ECFeedCardWidget$reportDurationToPitaya$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                String message4 = e4.getMessage();
                                if (message4 == null) {
                                    message4 = "json exception";
                                }
                                c1030510coY.getClass();
                                C1030510coY.LJIILL(message4);
                            }
                            PTYTaskData pTYTaskData = new PTYTaskData(jSONObject);
                            PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, null, -1.0f);
                            final C1030510coY c1030510coY2 = this.b;
                            final JSONArray jSONArray3 = jSONArray;
                            core.runTask("aweme_ecom_feed_card", pTYTaskData, pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.ecfeedcard.ECFeedCardWidget$reportDurationToPitaya$1.2
                                @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
                                public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData2, PTYPackageInfo pTYPackageInfo) {
                                    C1030510coY c1030510coY3 = c1030510coY2;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("run method play_duration success? = ");
                                    sb2.append(z);
                                    sb2.append(" error params = ");
                                    sb2.append(jSONArray3);
                                    String strRelease = StringBuilderCache.release(sb2);
                                    c1030510coY3.getClass();
                                    C1030510coY.LJIILLIIL(strRelease);
                                }
                            });
                        }
                    });
                }
            }
        }
    }

    @Override // X.InterfaceC1026950cio
    public final void LJII(Aweme aweme, C1026570ciC c1026570ciC, String enterFrom) {
        boolean z;
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        String str;
        User author;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZLLL = aweme;
        if (!C21629519e6.LJJJIL(aweme) && !C21629519e6.LJJIJ(aweme)) {
            z = false;
        } else {
            z = true;
        }
        this.LIZJ = z;
        this.LIZIZ = !LJIIL(aweme).isEmpty();
        C1026280chj c1026280chj = C1026280chj.LIZ;
        StringBuilder sb = new StringBuilder("title = ");
        String nickname = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append(" hasCard = ");
        sb.append(this.LIZIZ);
        String content = sb.toString();
        c1026280chj.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        try {
            Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJIIJ), "toString(...)");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.f.ecf.ecf1", "oawsel1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LJIILLIIL("hasCard = " + this.LIZIZ);
        if (this.LJIIIZ) {
            LJIILLIIL("init pitaya aweme_ecom_feed_card");
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.ecfeedcard.ECFeedCardWidget$checkPitaya$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
                    final C1030510coY c1030510coY = this.a;
                    core.queryPackage("aweme_ecom_feed_card", new PTYPackageCallback() { // from class: com.ss.android.ugc.aweme.commerce.sdk.feed.ecfeedcard.ECFeedCardWidget$checkPitaya$1.1
                        @Override // com.bytedance.pitaya.api.PTYPackageCallback
                        public void onResult(boolean z2, PTYError pTYError, PTYPackageInfo pTYPackageInfo) {
                            if (z2) {
                                MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS855S0100000_24(c1030510coY, 424));
                            }
                        }
                    });
                }
            });
        }
        if (aweme != null && aweme.getAwemeType() == 145 && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo.eventTrack) != null && (str = feedCardEventTrackInfo.transType) != null && C1027390cjW.LIZ(str)) {
            this.LJFF.remove(str);
        }
    }
}
