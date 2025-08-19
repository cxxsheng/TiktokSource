package com.bytedance.android.bst.impl.inner;

import X.C1F10;
import X.C1F20;
import X.C1F21;
import X.C1F2O;
import X.C20308514Rs;
import X.C20523315Ci;
import X.C2304101F0r;
import X.C2304431F1y;
import android.app.Activity;
import android.app.Application;
import android.util.AndroidRuntimeException;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.bst.api.inner.IBstMonitorService;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.inner.AlogUploadService;
import com.bytedance.android.bst.impl.inner.AlogUploadService$init$timerTask$1;
import com.bytedance.android.bst.impl.inner.BstInnerService;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.bst.IBstInnerService;
import com.bytedance.android.btm.api.claymore.ClaymoreServiceLoaderKt;
import com.bytedance.android.btm.api.model.EventModelV1;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS123S1200000_42;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BstInnerService implements IBstInnerService {
    public static final C20523315Ci Companion = new Object() { // from class: X.15Ci
    };
    public boolean initFinished;
    public boolean needHook;
    public String hookTag = "";
    public final AlogUploadService alogUploadService = new AlogUploadService();
    public final ArrayList<String> excludeTags = CollectionsKt__CollectionsKt.arrayListOf("0", "0.25", "0.5");
    public final C1F10 backupEventService = new C1F10();
    public final C1F20 activityTracker = new C1F20();

    @Override // com.bytedance.android.btm.api.bst.IBstInnerService
    public void forceUploadAlog() {
        this.alogUploadService.LIZLLL = true;
    }

    @Override // com.bytedance.android.btm.api.bst.IBstInnerService
    public Activity pickTopActivity() {
        WeakReference<Activity> weakReference = this.activityTracker.LIZ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // com.bytedance.android.btm.api.bst.IBstInnerService
    public void init() {
        C1F20 c1f20 = this.activityTracker;
        c1f20.getClass();
        Application app2 = BtmHostDependManager.INSTANCE.getApp();
        if (app2 == null) {
            ExtKt.bstLog("ActivityTracker", "application is null");
        } else {
            C1F2O c1f2o = new C1F2O(null);
            app2.registerActivityLifecycleCallbacks(c1f2o.LIZJ);
            ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(c1f20, 5);
            HashMap<String, ArrayList<Function1<Activity, Unit>>> map = c1f2o.LIZ;
            ArrayList<Function1<Activity, Unit>> arrayList = map.get("onActivityResumed");
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put("onActivityResumed", arrayList);
            }
            arrayList.add(aLambdaS934S0100000_50);
        }
        Lazy lazy = SettingsManager.LIZ;
        C2304431F1y c2304431F1y = new C2304431F1y() { // from class: X.1F1z
            @Override // X.C2304431F1y
            public final void LIZ() {
                this.LIZ.hookTag = SettingsManager.LIZLLL.LIZLLL();
                BstInnerService bstInnerService = this.LIZ;
                boolean z = false;
                if (SettingsManager.LJI() && SettingsManager.LJII() && this.LIZ.hookTag.length() > 0) {
                    z = true;
                }
                bstInnerService.needHook = z;
                BstInnerService bstInnerService2 = this.LIZ;
                if (bstInnerService2.needHook) {
                    AlogUploadService alogUploadService = bstInnerService2.alogUploadService;
                    alogUploadService.getClass();
                    C1F14 c1f14LIZ = SettingsManager.LIZJ.LIZ();
                    alogUploadService.LIZ = c1f14LIZ.LJFF();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isEnable: ");
                    sb.append(alogUploadService.LIZ);
                    ExtKt.bstLog("AlogUploadService", StringBuilderCache.release(sb));
                    if (alogUploadService.LIZ) {
                        ((ArrayList) alogUploadService.LIZJ).addAll(c1f14LIZ.LIZ());
                        new PthreadTimer("AlogUploadService").schedule(new AlogUploadService$init$timerTask$1(alogUploadService), 0L, 1000 * SettingsManager.LIZJ.LIZ().LIZJ());
                    }
                    C1F10 c1f10 = this.LIZ.backupEventService;
                    c1f10.getClass();
                    c1f10.LIZJ = SettingsManager.LIZJ.LIZJ();
                }
                this.LIZ.initFinished = true;
            }
        };
        if (!SettingsManager.LIZIZ) {
            SettingsManager.LJFF.add(c2304431F1y);
        } else {
            c2304431F1y.LIZ();
        }
    }

    public final void appendCurPageInfo(JSONObject jSONObject) {
        String name;
        String strLJI;
        Object objLIZ = C20308514Rs.LIZ();
        String name2 = "null";
        if (objLIZ == null) {
            name = "null";
        } else {
            name = objLIZ.getClass().getName();
        }
        String str = C20308514Rs.LIZLLL;
        if (str == null || (strLJI = BtmFormatUtils.LJI(str)) == null) {
            strLJI = "null";
        }
        Activity activityPickTopActivity = pickTopActivity();
        if (activityPickTopActivity != null) {
            name2 = activityPickTopActivity.getClass().getName();
        }
        jSONObject.put("bst_btm_resume_page", name);
        jSONObject.put("bst_btm_last_resume_page", strLJI);
        jSONObject.put("bst_top_activity", name2);
    }

    @Override // com.bytedance.android.btm.api.bst.IBstInnerService
    public void hookApplog(EventModelV1 eventModelV1) throws JSONException {
        JSONObject ext_json;
        IBstMonitorService iBstMonitorService = (IBstMonitorService) ClaymoreServiceLoaderKt.load(IBstMonitorService.class);
        if (iBstMonitorService != null) {
            iBstMonitorService.onReceiveAppLog(eventModelV1);
        }
        if (!this.initFinished) {
            return;
        }
        try {
            if (this.needHook && Intrinsics.areEqual(this.hookTag, "0") && (ext_json = eventModelV1.getExt_json()) != null && ext_json.has("bst_tag")) {
                this.backupEventService.LIZ(eventModelV1);
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bst.im.inn1.BstInnerService", "hookApplog", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        JSONObject ext_json2 = eventModelV1.getExt_json();
        if (ext_json2 != null) {
            try {
                if (ext_json2.has("bst_tag")) {
                    if (this.excludeTags.contains(ext_json2.optString("bst_tag"))) {
                        return;
                    }
                    ext_json2.remove("bst_tag");
                    if (this.needHook) {
                        ext_json2.putOpt("bst_tag", this.hookTag);
                        AlogUploadService alogUploadService = this.alogUploadService;
                        if (alogUploadService.LIZ) {
                            ALambdaS575S0200000_50 aLambdaS575S0200000_50 = new ALambdaS575S0200000_50(alogUploadService, eventModelV1, 10);
                            TransmitHandler transmitHandler = com.bytedance.android.bst.impl.ext.ExtKt.LIZ;
                            C2304101F0r c2304101F0r = C2304101F0r.LJ;
                            C1F21 c1f21 = new C1F21(aLambdaS575S0200000_50);
                            c2304101F0r.getClass();
                            C2304101F0r.LIZIZ(c1f21);
                            return;
                        }
                        return;
                    }
                    ext_json2.putOpt("bst_tag", GeckoXAdapter.INVALID_BUCKET_ID);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bst.im.inn1.BstInnerService", "hookApplog", "java/lang/Exception", ProfileManager.VERSION);
                ExtKt.bstLog("BstInnerService", ExtKt.LIZLLL(e));
            }
        }
    }

    @Override // com.bytedance.android.btm.api.bst.IBstInnerService
    public void monitor(int i, String str, String str2, Throwable th, boolean z, boolean z2, Function1<? super JSONObject, Unit> function1) {
        Throwable androidRuntimeException = th;
        Lazy lazy = SettingsManager.LIZ;
        if (SettingsManager.LIZJ.LJFF()) {
            if (androidRuntimeException == null) {
                if (z) {
                    androidRuntimeException = new AndroidRuntimeException("monitor");
                } else {
                    androidRuntimeException = null;
                }
            }
            BtmSDK.INSTANCE.getService().getMonitor().monitor(i, str2, null, androidRuntimeException, z2, new ALambdaS123S1200000_42(this, str, function1, 0));
            forceUploadAlog();
        }
    }
}
