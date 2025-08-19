package com.bytedance.android.btm.impl.page.model;

import X.C1F0D;
import X.C1F0N;
import X.C1F0V;
import X.C1F0X;
import X.C2302851EyG;
import X.C2302921EyN;
import X.C2303321Ez1;
import X.C2303741Ezh;
import X.C2303881Ezv;
import X.C2304071F0o;
import X.C2304081F0p;
import X.C2304091F0q;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.PageProp;
import com.bytedance.android.btm.api.cache.ISavable;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmIdNode;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.ShowIdUpdateReason;
import com.bytedance.android.btm.impl.chain.BtmChainRecorder;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BufferQueue;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer3.BtmPageLifecycleCallbackV2;
import com.bytedance.android.btm.impl.page.unknown.UnionBufferBtm;
import com.bytedance.android.btm.impl.page.unknown.UnionData;
import com.bytedance.android.btm.impl.pageshow.PageShowLog;
import com.bytedance.android.btm.impl.pageshow.checker.DuplicatedEnterPageChecker;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS11S2101000_50;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS224S1100000_50;
import kotlin.jvm.internal.ALambdaS55S0010000_4;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class PageInfo extends UnionData implements ISavable<PageInfo> {
    public static final C1F0N Companion = new Object() { // from class: X.1F0N
    };
    public static final long serialVersionUID = 20211213;
    public final String TAG_CLASS_PREFIX = "PageInfo_";
    public final String TAG_ONPAUSE;
    public final String TAG_ONRESUME;
    public final String TAG_PARSEPAGEBTM;
    public final String TAG_PUTSOURCEBTM;
    public final String TAG_SETPROP;
    public final String TAG_UPDATE_SHOW_ID;
    public transient BtmIdNode a;
    public transient String b;
    public String btmPre;
    public boolean btmPreHasCreatedToken;
    public boolean btmPreIsToken;
    public boolean btmPreSetFromSourceBtmToken;
    public transient String c;
    public String classSimpleName;
    public boolean couldUpdateInstanceId;
    public transient BtmIdNode d;
    public long duration;
    public transient BtmIdNode e;
    public UnionBufferBtm earlierUnionBuffer;
    public boolean enterPage;
    public long enterTime;
    public Boolean firstShow;
    public boolean hasSendEnterPage;
    public String instanceId;
    public boolean isBeforeFirstResume;
    public boolean isFirstPage;
    public String lastPageShowId;
    public long lastPauseTime;
    public long lastResumeTime;
    public boolean needUpdateShowIdWhenResume;
    public String pageShowId;
    public boolean reuse;
    public String scene;
    public int step;
    public boolean updateBySourceBtmTokenInThisDisplay;

    @Deprecated(message = "use getForwardPageId instead")
    public static /* synthetic */ void enterPage$annotations() {
    }

    public final void onDestroy() {
    }

    public final String getBtmPre() {
        return this.btmPre;
    }

    public final boolean getBtmPreHasCreatedToken() {
        return this.btmPreHasCreatedToken;
    }

    public final boolean getBtmPreIsToken() {
        return this.btmPreIsToken;
    }

    public final boolean getBtmPreSetFromSourceBtmToken() {
        return this.btmPreSetFromSourceBtmToken;
    }

    public final String getClassSimpleName() {
        return this.classSimpleName;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final UnionBufferBtm getEarlierUnionBuffer() {
        return this.earlierUnionBuffer;
    }

    public final boolean getEnterPage() {
        return this.enterPage;
    }

    public final long getEnterTime() {
        return this.enterTime;
    }

    public final Boolean getFirstShow() {
        return this.firstShow;
    }

    public final boolean getHasSendEnterPage() {
        return this.hasSendEnterPage;
    }

    public final String getInstanceId() {
        return this.instanceId;
    }

    public final String getLastPageShowId() {
        return this.lastPageShowId;
    }

    public final long getLastPauseTime() {
        return this.lastPauseTime;
    }

    public final long getLastResumeTime() {
        return this.lastResumeTime;
    }

    public final String getLatestBtmId() {
        return this.b;
    }

    public final BtmIdNode getLatestBtmIdNode() {
        return this.d;
    }

    public final String getLatestPageBtmId() {
        return this.c;
    }

    public final BtmIdNode getLatestPageBtmIdNode() {
        return this.e;
    }

    public final boolean getNeedUpdateShowIdWhenResume() {
        return this.needUpdateShowIdWhenResume;
    }

    public final String getPageShowId() {
        return this.pageShowId;
    }

    public final BtmIdNode getPreBtmIdNode() {
        return this.a;
    }

    public final boolean getReuse() {
        return this.reuse;
    }

    public final String getScene() {
        return this.scene;
    }

    public final int getStep() {
        return this.step;
    }

    public final boolean getUpdateBySourceBtmTokenInThisDisplay() {
        return this.updateBySourceBtmTokenInThisDisplay;
    }

    public final boolean isBeforeFirstResume() {
        return this.isBeforeFirstResume;
    }

    public final boolean isFirstPage() {
        return this.isFirstPage;
    }

    public String save() {
        return toString();
    }

    public PageInfo copy() {
        PageInfoStack.Companion.getClass();
        PageInfo pageInfoCreate = C2303741Ezh.LIZ().create();
        copy(pageInfoCreate);
        return pageInfoCreate;
    }

    public final boolean isFromBackground() {
        return !C2303321Ez1.LIZIZ().LJLILLLLZI(this.enterTime, Long.MAX_VALUE).isEmpty();
    }

    public final boolean isFirstResumeV2() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJIJIIJIL() == 1) {
            if (this.isBeforeFirstResume || this.firstShow == null || this.reuse) {
                return true;
            }
            return false;
        }
        return this.isBeforeFirstResume;
    }

    public final void reset() {
        this.step = 1;
        this.btmPre = null;
        this.enterTime = 0L;
        this.duration = 0L;
        this.lastResumeTime = 0L;
        this.lastPauseTime = 0L;
        this.scene = LiveAudienceAvatarConfig.DEFAULT;
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJIL() != 1) {
            String str = this.pageShowId;
            this.lastPageShowId = str;
            AtomicLong atomicLong = C1F0X.LIZ;
            this.pageShowId = C1F0X.LIZ(this.instanceId, str);
        }
    }

    public PageInfo() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageInfo_");
        sb.append("setProp");
        this.TAG_SETPROP = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PageInfo_");
        sb2.append("putSourceBtm");
        this.TAG_PUTSOURCEBTM = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("PageInfo_");
        sb3.append("onResume");
        this.TAG_ONRESUME = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("PageInfo_");
        sb4.append("onPause");
        this.TAG_ONPAUSE = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("PageInfo_");
        sb5.append("parsePageBtm");
        this.TAG_PARSEPAGEBTM = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("PageInfo_");
        sb6.append("updateShowId");
        this.TAG_UPDATE_SHOW_ID = StringBuilderCache.release(sb6);
        AtomicLong atomicLong = C1F0X.LIZ;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
        this.instanceId = string;
        this.pageShowId = C1F0X.LIZ(string, null);
        this.lastPageShowId = "";
        this.step = 1;
        this.scene = LiveAudienceAvatarConfig.DEFAULT;
        this.isBeforeFirstResume = true;
    }

    public final void resetDataAfterPageShow() {
        if (((Boolean) DuplicatedEnterPageChecker.LIZIZ.getValue()).booleanValue()) {
            Iterator<Map.Entry<String, C1F0D>> it = DuplicatedEnterPageChecker.LIZ.entrySet().iterator();
            final ArrayList arrayList = new ArrayList();
            while (it.hasNext()) {
                Map.Entry<String, C1F0D> next = it.next();
                Map.Entry<String, C1F0D> entry = next;
                if (!Intrinsics.areEqual(entry.getValue().LIZLLL, getPageShowId()) && entry.getValue().LIZLLL != null) {
                    next = null;
                }
                Map.Entry<String, C1F0D> entry2 = next;
                if (entry2 != null) {
                    arrayList.add(entry2.getValue());
                    it.remove();
                }
            }
            if (arrayList.size() > 1) {
                Lazy lazy = BtmMonitor.LIZ;
                new Runnable() { // from class: com.bytedance.android.btm.impl.pageshow.checker.DuplicatedEnterPageChecker$monitor$$inlined$monitor$btm_impl_cnRelease$2
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean a = true;
                    public final /* synthetic */ int c = 2500;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IMonitorDepend monitorDepend;
                        try {
                            C1F0D c1f0d = (C1F0D) CollectionsKt___CollectionsKt.first(arrayList);
                            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS410S0000000_50.get$arr$(3), 31, null);
                            JSONObject jSONObjectPut = new JSONObject().put("error_code", this.c).put("page_name", c1f0d.LIZIZ);
                            Regex regex = BtmFormatUtils.LIZ;
                            Triple triple = new Triple(Integer.valueOf(this.c), jSONObjectPut.put("btm_page", BtmFormatUtils.LIZIZ(c1f0d.LIZJ)).put("size", arrayList.size()).put("jump_btm_list", strJoinToString$default), new JSONObject().put("btm_event_list", CollectionsKt___CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, AFLambdaS410S0000000_50.get$arr$(4), 30, null)).put("btm_show_id", c1f0d.LIZLLL));
                            int iIntValue = ((Number) triple.getFirst()).intValue();
                            JSONObject jSONObject = (JSONObject) triple.getSecond();
                            JSONObject jSONObject2 = (JSONObject) triple.getThird();
                            C2304071F0o c2304071F0oLJIIIZ = BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIIIZ();
                            String str = "";
                            try {
                                if (c2304071F0oLJIIIZ.LJ() == 1 && c2304071F0oLJIIIZ.LIZLLL().containsKey(Integer.valueOf(iIntValue))) {
                                    C2304091F0q c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZLLL().get(Integer.valueOf(iIntValue));
                                    if (c2304091F0qLIZ == null) {
                                        c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZ();
                                    }
                                    Lazy lazy2 = BtmMonitor.LIZ;
                                    try {
                                        C2304081F0p c2304081F0pLIZJ = BtmMonitor.LIZJ(c2304091F0qLIZ, jSONObject);
                                        if ((c2304081F0pLIZJ.LIZ() < 2 || c2304071F0oLJIIIZ.LIZJ() != 0) && (monitorDepend = BtmHostDependManager.INSTANCE.getMonitorDepend()) != null) {
                                            monitorDepend.monitorEvent("btmsdk_monitor", jSONObject, null, jSONObject2);
                                        }
                                        if (c2304091F0qLIZ.LIZIZ() == 1) {
                                            String strOptString = jSONObject.optString("btm");
                                            if (strOptString == null) {
                                                strOptString = "";
                                            }
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            Iterator<String> itKeys = jSONObject.keys();
                                            Intrinsics.checkExpressionValueIsNotNull(itKeys, "category.keys()");
                                            while (itKeys.hasNext()) {
                                                String key = itKeys.next();
                                                Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                                linkedHashMap.put(key, jSONObject.opt(key));
                                            }
                                            if (jSONObject2 != null) {
                                                Iterator<String> itKeys2 = jSONObject2.keys();
                                                Intrinsics.checkExpressionValueIsNotNull(itKeys2, "extraLog.keys()");
                                                while (itKeys2.hasNext()) {
                                                    String key2 = itKeys2.next();
                                                    Intrinsics.checkExpressionValueIsNotNull(key2, "key");
                                                    linkedHashMap.put(key2, jSONObject2.opt(key2));
                                                }
                                            }
                                            linkedHashMap.put("error_code_level", Integer.valueOf(c2304081F0pLIZJ.LIZ()));
                                            linkedHashMap.put("error_code_sdk_error", Integer.valueOf(c2304091F0qLIZ.LIZLLL()));
                                            if (c2304091F0qLIZ.LIZ().size() > 1) {
                                                linkedHashMap.put("error_code_param", c2304081F0pLIZJ.LIZIZ());
                                                linkedHashMap.put("error_code_value", c2304081F0pLIZJ.LIZJ());
                                            }
                                            C2302851EyG.LIZ(iIntValue, strOptString, linkedHashMap);
                                        }
                                        if (c2304091F0qLIZ.LIZJ() == 1 && c2304071F0oLJIIIZ.LIZIZ() == 1) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("BtmSDK_Monitor_");
                                            sb.append(iIntValue);
                                            C2302921EyN.LIZ(iIntValue, StringBuilderCache.release(sb));
                                        }
                                        ALogger.INSTANCE.btmMonitor(String.valueOf(iIntValue), this.a, Integer.valueOf(c2304081F0pLIZJ.LIZ()), new ALambdaS571S0200000_46(jSONObject, jSONObject2, 12));
                                    } catch (Throwable th) {
                                        th = th;
                                        CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pageshow.che.DuplicatedEnterPageChecker$monitor$$inlined$monitor$btm_impl_cnRelease$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                } else {
                                    IMonitorDepend monitorDepend2 = BtmHostDependManager.INSTANCE.getMonitorDepend();
                                    if (monitorDepend2 != null) {
                                        monitorDepend2.monitorEvent("btmsdk_monitor", jSONObject, null, jSONObject2);
                                    }
                                    Lazy lazy3 = BtmMonitor.LIZ;
                                    try {
                                        String strOptString2 = jSONObject.optString("btm");
                                        if (strOptString2 != null) {
                                            str = strOptString2;
                                        }
                                        JSONObject jSONObject3 = new JSONObject();
                                        jSONObject3.put("category", jSONObject);
                                        jSONObject3.put("extraLog", jSONObject2);
                                        C2302851EyG.LIZIZ(iIntValue, str, jSONObject3);
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.b.a.bt.im.pageshow.che.DuplicatedEnterPageChecker$monitor$$inlined$monitor$btm_impl_cnRelease$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                                    }
                                    C2302921EyN.LIZIZ(iIntValue, "BtmSDK_Monitor_" + iIntValue);
                                    ALogger.INSTANCE.btmMonitor(String.valueOf(iIntValue), this.a, null, new ALambdaS571S0200000_46(jSONObject, jSONObject2, 13));
                                }
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pageshow.che.DuplicatedEnterPageChecker$monitor$$inlined$monitor$btm_impl_cnRelease$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                }.run();
            }
        }
        String str = this.pageShowId;
        this.enterTime = 0L;
        this.duration = 0L;
        if (C1F0V.LIZ) {
            this.needUpdateShowIdWhenResume = true;
        } else {
            this.lastPageShowId = str;
            AtomicLong atomicLong = C1F0X.LIZ;
            this.pageShowId = C1F0X.LIZ(this.instanceId, str);
        }
        this.couldUpdateInstanceId = true;
        this.hasSendEnterPage = false;
        ALogger aLogger = ALogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.TAG_CLASS_PREFIX);
        sb.append("resetDataAfterPageShow");
        aLogger.btmPage(StringBuilderCache.release(sb), false, new ALambdaS215S1100000_39(this, str, 12));
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME, getClassName());
            jSONObject.put("page_btm", getPageBtm());
            jSONObject.put("btm_pre", this.btmPre);
            jSONObject.put("btm_pre_from_source_btm_token", this.btmPreSetFromSourceBtmToken);
            jSONObject.put("update_token_this_display", this.updateBySourceBtmTokenInThisDisplay);
            jSONObject.put("btm_pre_is_token", this.btmPreIsToken);
            jSONObject.put("btm_pre_has_created_token", this.btmPreHasCreatedToken);
            jSONObject.put("step", this.step);
            jSONObject.put("union_pre", getUnionPre());
            jSONObject.put("union_step", getUnionStep());
            jSONObject.put("page_id", getPageId());
            jSONObject.put("enter_time", this.enterTime);
            jSONObject.put("duration", this.duration);
            jSONObject.put("first_show", this.firstShow);
            jSONObject.put(Scene.SCENE_SERVICE, this.scene);
            jSONObject.put("page_show_id", this.pageShowId);
            jSONObject.put("last_page_show_id", this.lastPageShowId);
            jSONObject.put("last_resume_time", this.lastResumeTime);
            jSONObject.put("last_pause_time", this.lastPauseTime);
            jSONObject.put("is_first_page", this.isFirstPage);
            jSONObject.put("has_send_enter_page", this.hasSendEnterPage);
            jSONObject.put("btm_instance_id", this.instanceId);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.mo.PageInfo", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().safeApply {…eId)\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final void setBeforeFirstResume(boolean z) {
        this.isBeforeFirstResume = z;
    }

    public final void setBtmPre(String str) {
        this.btmPre = str;
    }

    public final void setBtmPreHasCreatedToken(boolean z) {
        this.btmPreHasCreatedToken = z;
    }

    public final void setBtmPreIsToken(boolean z) {
        this.btmPreIsToken = z;
    }

    public final void setBtmPreSetFromSourceBtmToken(boolean z) {
        this.btmPreSetFromSourceBtmToken = z;
    }

    public final void setClassSimpleName(String str) {
        this.classSimpleName = str;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setEarlierUnionBuffer(UnionBufferBtm unionBufferBtm) {
        this.earlierUnionBuffer = unionBufferBtm;
    }

    public final void setEnterPage(boolean z) {
        this.enterPage = z;
    }

    public final void setEnterTime(long j) {
        this.enterTime = j;
    }

    public final void setFirstPage(boolean z) {
        this.isFirstPage = z;
    }

    public final void setFirstShow(Boolean bool) {
        this.firstShow = bool;
    }

    public final void setHasSendEnterPage(boolean z) {
        this.hasSendEnterPage = z;
    }

    public final void setInstanceId(String str) {
        this.instanceId = str;
    }

    public final void setLastPageShowId(String str) {
        this.lastPageShowId = str;
    }

    public final void setLastPauseTime(long j) {
        this.lastPauseTime = j;
    }

    public final void setLastResumeTime(long j) {
        this.lastResumeTime = j;
    }

    public final void setLatestBtmId(String str) {
        this.b = str;
    }

    public final void setLatestBtmIdNode(BtmIdNode btmIdNode) {
        this.d = btmIdNode;
    }

    public final void setLatestPageBtmId(String str) {
        this.c = str;
    }

    public final void setLatestPageBtmIdNode(BtmIdNode btmIdNode) {
        this.e = btmIdNode;
    }

    public final void setNeedUpdateShowIdWhenResume(boolean z) {
        this.needUpdateShowIdWhenResume = z;
    }

    public final void setPageShowId(String str) {
        this.pageShowId = str;
    }

    public final void setPreBtmIdNode(BtmIdNode btmIdNode) {
        this.a = btmIdNode;
    }

    public final void setReuse(boolean z) {
        this.reuse = z;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setStep(int i) {
        this.step = i;
    }

    public final void setUpdateBySourceBtmTokenInThisDisplay(boolean z) {
        this.updateBySourceBtmTokenInThisDisplay = z;
    }

    public /* bridge */ /* synthetic */ Object parse(String str) {
        parse(str);
        return this;
    }

    public final void onResume(ResumeFuncOrigin resumeFuncOrigin) {
        updateShowIdIfNeed(ShowIdUpdateReason.PageInfoResume);
        onlyResume(resumeFuncOrigin);
        PageShowLog.LIZLLL.getClass();
        PageShowLog.LJII(this, resumeFuncOrigin);
    }

    public final void updateShowIdIfNeed(ShowIdUpdateReason showIdUpdateReason) {
        if (this.needUpdateShowIdWhenResume && C1F0V.LIZ) {
            ALogger.INSTANCE.btmPage(this.TAG_UPDATE_SHOW_ID, false, new ALambdaS564S0200000_39(copy(), showIdUpdateReason, 7));
            this.needUpdateShowIdWhenResume = false;
            String str = this.pageShowId;
            this.lastPageShowId = str;
            AtomicLong atomicLong = C1F0X.LIZ;
            this.pageShowId = C1F0X.LIZ(this.instanceId, str);
        }
    }

    public final PageInfo copy(PageInfo pageInfo) {
        pageInfo.setPageId(getPageId());
        pageInfo.btmPre = this.btmPre;
        pageInfo.setPageBtm(getPageBtm());
        pageInfo.step = this.step;
        pageInfo.enterTime = this.enterTime;
        pageInfo.duration = this.duration;
        pageInfo.lastResumeTime = this.lastResumeTime;
        pageInfo.lastPauseTime = this.lastPauseTime;
        pageInfo.firstShow = this.firstShow;
        pageInfo.setClassName(getClassName());
        pageInfo.scene = this.scene;
        pageInfo.isFirstPage = this.isFirstPage;
        pageInfo.isBeforeFirstResume = this.isBeforeFirstResume;
        pageInfo.pageShowId = this.pageShowId;
        pageInfo.lastPageShowId = this.lastPageShowId;
        pageInfo.instanceId = this.instanceId;
        pageInfo.setUnionPre(getUnionPre());
        pageInfo.setUnionStep(getUnionStep());
        pageInfo.earlierUnionBuffer = this.earlierUnionBuffer;
        pageInfo.b = this.b;
        pageInfo.c = this.c;
        pageInfo.btmPreSetFromSourceBtmToken = this.btmPreSetFromSourceBtmToken;
        pageInfo.updateBySourceBtmTokenInThisDisplay = this.updateBySourceBtmTokenInThisDisplay;
        pageInfo.btmPreIsToken = this.btmPreIsToken;
        pageInfo.btmPreHasCreatedToken = this.btmPreHasCreatedToken;
        return pageInfo;
    }

    public final void onlyResume(ResumeFuncOrigin resumeFuncOrigin) {
        if (BtmPageLifecycleCallbackV2.LIZ) {
            this.isFirstPage = true;
            BtmPageLifecycleCallbackV2.LIZ = false;
        }
        this.isBeforeFirstResume = false;
        PageInfo pageInfoCopy = copy();
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmPage(this.TAG_ONRESUME, false, new ALambdaS564S0200000_39(pageInfoCopy, resumeFuncOrigin, 6));
        this.lastResumeTime = SystemClock.elapsedRealtime();
        if (this.enterTime <= 0) {
            this.enterTime = System.currentTimeMillis();
            aLogger.btmPage(this.TAG_ONRESUME, false, new ALambdaS870S0100000_39(this, 14));
            this.duration = 0L;
        }
        if (this.reuse) {
            BtmSetting btmSetting = BtmSetting.LIZLLL;
            if (btmSetting.LIZIZ().LIZJ().LJIJJ() != 0) {
                if ((btmSetting.LIZIZ().LIZJ().LJIJJ() & 1) != 0) {
                    this.firstShow = null;
                    this.duration = 0L;
                }
                if ((btmSetting.LIZIZ().LIZJ().LJIJJ() & 2) != 0 && this.couldUpdateInstanceId) {
                    this.couldUpdateInstanceId = false;
                    AtomicLong atomicLong = C1F0X.LIZ;
                    String string = UUID.randomUUID().toString();
                    Intrinsics.checkExpressionValueIsNotNull(string, "UUID.randomUUID().toString()");
                    this.instanceId = string;
                    if (btmSetting.LIZIZ().LIZJ().LJJI() == 1) {
                        this.pageShowId = C1F0X.LIZ(this.instanceId, null);
                    }
                }
            }
        }
        Boolean bool = this.firstShow;
        if (bool == null) {
            aLogger.btmPage(this.TAG_ONRESUME, false, new ALambdaS55S0010000_4(this.reuse, 1));
            this.firstShow = Boolean.TRUE;
        } else if (Intrinsics.areEqual(bool, Boolean.TRUE) && this.duration == 0) {
            aLogger.btmPage(this.TAG_ONRESUME, false, AFLambdaS348S0000000_50.get$arr$(154));
            this.firstShow = Boolean.FALSE;
        }
        this.reuse = false;
    }

    public PageInfo parse(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            setClassName(jSONObject.optString(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME));
            String strOptString = jSONObject.optString("page_btm");
            if (strOptString == null || strOptString.length() == 0) {
                strOptString = null;
            }
            setPageBtm(strOptString);
            this.btmPre = jSONObject.optString("btm_pre");
            this.btmPreSetFromSourceBtmToken = jSONObject.optBoolean("btm_pre_from_source_btm_token");
            this.updateBySourceBtmTokenInThisDisplay = jSONObject.optBoolean("update_token_this_display");
            this.btmPreIsToken = jSONObject.optBoolean("btm_pre_is_token");
            this.btmPreHasCreatedToken = jSONObject.optBoolean("btm_pre_has_created_token");
            this.step = jSONObject.optInt("step");
            setUnionPre(jSONObject.optString("union_pre"));
            setUnionStep(jSONObject.optInt("union_step"));
            String strOptString2 = jSONObject.optString("page_id");
            Intrinsics.checkExpressionValueIsNotNull(strOptString2, "optString(\"page_id\")");
            setPageId(strOptString2);
            this.enterTime = jSONObject.optLong("enter_time");
            this.duration = jSONObject.optLong("duration");
            this.firstShow = Boolean.valueOf(jSONObject.optBoolean("first_show"));
            String strOptString3 = jSONObject.optString(Scene.SCENE_SERVICE);
            Intrinsics.checkExpressionValueIsNotNull(strOptString3, "optString(\"scene\")");
            this.scene = strOptString3;
            String strOptString4 = jSONObject.optString("page_show_id");
            Intrinsics.checkExpressionValueIsNotNull(strOptString4, "optString(\"page_show_id\")");
            this.pageShowId = strOptString4;
            String strOptString5 = jSONObject.optString("last_page_show_id");
            Intrinsics.checkExpressionValueIsNotNull(strOptString5, "optString(\"last_page_show_id\")");
            this.lastPageShowId = strOptString5;
            this.lastResumeTime = jSONObject.optLong("last_resume_time");
            this.lastPauseTime = jSONObject.optLong("last_pause_time");
            this.isFirstPage = jSONObject.optBoolean("is_first_page");
            this.hasSendEnterPage = jSONObject.optBoolean("has_send_enter_page", true);
            String strOptString6 = jSONObject.optString("btm_instance_id");
            Intrinsics.checkExpressionValueIsNotNull(strOptString6, "optString(\"btm_instance_id\")");
            this.instanceId = strOptString6;
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bt.im.pag.mo.PageInfo", "pa", "java/lang/Exception", ProfileManager.VERSION);
            IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, 1498, "PageInfo#parse", null, e, false, 20, null);
            return this;
        }
    }

    public final void parsePageBtm(String str) {
        if (str != null && str.length() != 0) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"."}, false, 0, 6, (Object) null);
            if (listSplit$default.size() == 1 && StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(0), "b", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(BtmHostDependManager.INSTANCE.getDefaultA());
                sb.append(".");
                sb.append((String) listSplit$default.get(0));
                sb.append(".c0.d0");
                setPageBtm(StringBuilderCache.release(sb));
            } else if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "bUnknown", false, 2, (Object) null)) {
                setPageBtm(str);
            } else if (StringsKt__StringsJVMKt.startsWith$default((String) listSplit$default.get(0), "a", false, 2, null) && listSplit$default.size() >= 2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) listSplit$default.get(0));
                sb2.append(".");
                sb2.append((String) listSplit$default.get(1));
                sb2.append(".c0.d0");
                setPageBtm(StringBuilderCache.release(sb2));
            } else {
                BtmMonitor btmMonitor = BtmMonitor.LIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(str);
                sb3.append(", format error");
                IMonitor.DefaultImpls.monitor$default(btmMonitor, 1102, StringBuilderCache.release(sb3), null, null, false, 28, null);
                return;
            }
            ALogger.INSTANCE.btmPage(this.TAG_PARSEPAGEBTM, false, new ALambdaS105S1000000_7(str, 31));
            return;
        }
        ALogger.INSTANCE.btmPage(this.TAG_PARSEPAGEBTM, false, AFLambdaS348S0000000_50.get$arr$(155));
    }

    public void onPause(Object obj, C2303881Ezv c2303881Ezv) {
        String string;
        Flag flag;
        Flag flag2;
        PageInfo pageInfoCopy = copy();
        Flag flag3 = null;
        if (c2303881Ezv != null) {
            string = c2303881Ezv.toString();
        } else {
            string = null;
        }
        ALogger.INSTANCE.btmPage(this.TAG_ONPAUSE, false, new ALambdaS215S1100000_39(pageInfoCopy, string, 11));
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.lastPauseTime = jElapsedRealtime;
        long j = this.lastResumeTime;
        if (j > 0) {
            this.duration += jElapsedRealtime - j;
        } else {
            BtmMonitor btmMonitor = BtmMonitor.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lastResumeTime is ");
            sb.append(this.lastResumeTime);
            IMonitor.DefaultImpls.monitor$default(btmMonitor, 1104, StringBuilderCache.release(sb), null, null, false, 28, null);
        }
        BtmChainRecorder btmChainRecorderLIZJ = C2303321Ez1.LJFF.LIZJ();
        String str = this.pageShowId;
        long j2 = this.duration;
        Map<String, Long> syncShowIdDurationMap = btmChainRecorderLIZJ.LJII;
        Intrinsics.checkExpressionValueIsNotNull(syncShowIdDurationMap, "syncShowIdDurationMap");
        syncShowIdDurationMap.put(str, Long.valueOf(j2));
        if (c2303881Ezv != null) {
            flag = c2303881Ezv.LIZJ;
        } else {
            flag = null;
        }
        if (flag != Flag.BACKGROUND) {
            if (c2303881Ezv != null) {
                flag2 = c2303881Ezv.LIZJ;
            } else {
                flag2 = null;
            }
            if (flag2 == Flag.FORWARD) {
                PageShowLog.LIZLLL.LJIIL(this, c2303881Ezv, false);
            } else {
                if (c2303881Ezv != null) {
                    flag3 = c2303881Ezv.LIZJ;
                }
                if (flag3 == Flag.BACK) {
                    PageShowLog.LIZLLL.LJIIL(this, c2303881Ezv, true);
                }
            }
        }
        this.updateBySourceBtmTokenInThisDisplay = false;
    }

    public final void setProp(PageProp pageProp, Object obj, PageInfoStack pageInfoStack) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJII() == 1) {
            pageProp.setAuto(true);
        }
        ALogger.INSTANCE.btmPage(this.TAG_SETPROP, false, new ALambdaS224S1100000_50(pageProp, obj.getClass().getName(), 2));
        parsePageBtm(pageProp.getBtm());
        setClassName(obj.getClass().getName());
        this.classSimpleName = obj.getClass().getSimpleName();
        pageInfoStack.setPageProp(pageProp);
    }

    public final void putSourceBtm(String str, int i, String str2, boolean z, boolean z2) {
        ALogger.INSTANCE.btmPage(this.TAG_PUTSOURCEBTM, false, new ALambdaS11S2101000_50(this, str, i, str2, 0));
        if (Intrinsics.areEqual(getPageId(), str2)) {
            BtmMonitor btmMonitor = BtmMonitor.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pre=");
            sb.append(str);
            sb.append(", step=");
            sb.append(i);
            IMonitor.DefaultImpls.monitor$default(btmMonitor, 1123, StringBuilderCache.release(sb), null, null, false, 28, null);
            return;
        }
        if (z) {
            reset();
        }
        this.btmPre = str;
        this.step = i;
        this.btmPreIsToken = z2;
        boolean z3 = true;
        if (z2) {
            this.btmPreHasCreatedToken = true;
            return;
        }
        Map<String, BufferBtm> syncSourceBtmTokenBufferBtmMap = BufferQueue.LJIIJ;
        Intrinsics.checkExpressionValueIsNotNull(syncSourceBtmTokenBufferBtmMap, "syncSourceBtmTokenBufferBtmMap");
        Iterator<Map.Entry<String, BufferBtm>> it = syncSourceBtmTokenBufferBtmMap.entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                Map.Entry<String, BufferBtm> next = it.next();
                Regex regex = BtmFormatUtils.LIZ;
                if (Intrinsics.areEqual(str, BtmFormatUtils.LJI(next.getKey()))) {
                    break;
                }
            } else {
                z3 = false;
                break;
            }
        }
        this.btmPreHasCreatedToken = z3;
    }
}
