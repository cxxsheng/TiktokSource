package com.bytedance.android.btm.impl.monitor;

import X.C20308514Rs;
import X.C2302851EyG;
import X.C2302921EyN;
import X.C2303321Ez1;
import X.C2303921Ezz;
import X.C2304071F0o;
import X.C2304081F0p;
import X.C2304091F0q;
import X.C2304101F0r;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.depend.IMonitorDepend;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.impl.chain.BtmChainRecorder;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.thread.ThreadUtils;
import com.bytedance.android.btm.impl.util.BtmFormatUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.Reference;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__ReversedViewsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS417S0000000_4;
import kotlin.jvm.internal.ALambdaS17S1110000_22;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BtmMonitor implements IMonitor {
    public static final BtmMonitor LIZJ = new BtmMonitor();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(4));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(3));

    /* renamed from: com.bytedance.android.btm.impl.monitor.BtmMonitor$checkPageBtm$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;
        public final /* synthetic */ String a;
        public final /* synthetic */ int b;
        public final /* synthetic */ String c;

        public AnonymousClass1(String str, int i, String str2) {
            this.a = str;
            this.b = i;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.length() == 0) {
                IMonitor.DefaultImpls.monitor$default(BtmMonitor.LIZJ, this.b, null, null, null, false, new ALambdaS934S0100000_50(this, 19), 30, null);
            }
        }
    }

    public static String LIZLLL() {
        String canonicalName;
        JSONObject jSONObject = new JSONObject();
        int i = 10;
        for (Reference reference : CollectionsKt__ReversedViewsKt.asReversedMutable(C20308514Rs.LIZ)) {
            if (i > 0) {
                Object obj = reference.get();
                if (obj != null && (canonicalName = obj.getClass().getCanonicalName()) != null) {
                    try {
                        String str = BtmPageRecorder.LIZ;
                        jSONObject.put(canonicalName, BtmPageRecorder.LJIIIIZZ(obj));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.bt.im.mon.BtmMonitor", "getPageList", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                i--;
            } else {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "jsonObject.toString()");
                return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "jsonObject.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
    }

    @Override // com.bytedance.android.btm.api.inner.IMonitor
    public final void check(boolean z, Function0<? extends Object> function0) {
        if (!z) {
            function0.invoke().toString();
            BtmHostDependManager.INSTANCE.getDebug();
        }
    }

    public static C2304081F0p LIZJ(C2304091F0q c2304091F0q, JSONObject jSONObject) {
        for (C2304081F0p c2304081F0p : c2304091F0q.LIZ()) {
            if (c2304081F0p.LIZJ().isEmpty() || c2304081F0p.LIZJ().contains(jSONObject.optString(c2304081F0p.LIZIZ()))) {
                return c2304081F0p;
            }
        }
        return new C2304081F0p();
    }

    @Override // com.bytedance.android.btm.api.inner.IMonitor
    public final void checkPageBtm(String str, String str2, int i) {
        BtmThreadExecutor.DefaultImpls.submitCPUTask$default(C2304101F0r.LJ, new AnonymousClass1(str, i, str2), false, 2, null);
    }

    public static void LJI(Throwable th, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException, NoSuchAlgorithmException {
        String string;
        if (th == null || ThreadUtils.LIZIZ()) {
            return;
        }
        String stackTraceString = Log.getStackTraceString(th);
        Intrinsics.checkExpressionValueIsNotNull(stackTraceString, "Log.getStackTraceString(throwable)");
        int iMin = Math.min(stackTraceString.length(), 1000);
        String strSubstring = stackTraceString.substring(0, iMin);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
        if (iMin > 0) {
            jSONObject2.put("stack_trace", strSubstring);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                Intrinsics.checkExpressionValueIsNotNull(messageDigest, "MessageDigest.getInstance(\"MD5\")");
                byte[] bytes = strSubstring.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
                byte[] bArrDigest = messageDigest.digest(bytes);
                Intrinsics.checkExpressionValueIsNotNull(bArrDigest, "instance.digest(content.toByteArray())");
                StringBuffer stringBuffer = new StringBuffer();
                for (byte b : bArrDigest) {
                    String hexString = Integer.toHexString(b & 255);
                    if (hexString.length() < 2) {
                        hexString = '0' + hexString;
                    }
                    stringBuffer.append(hexString);
                }
                string = stringBuffer.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "sb.toString()");
            } catch (NoSuchAlgorithmException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.bt.im.uti.ToolUtils", "md5Encode", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                string = "";
            }
            if (string.length() > 0) {
                jSONObject.put("trace_id", string);
            }
        }
    }

    public static void LIZ(BtmItem btmItem, final String str, final Object obj, final PageInfo pageInfo) {
        final Boolean bool = null;
        final String btm = btmItem.getBtm();
        final boolean enterPage = btmItem.getEnterPage();
        C2303921Ezz.LIZ(new Function0<Unit>() { // from class: com.bytedance.android.btm.impl.monitor.BtmMonitor$checkBtm$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                BtmMonitor btmMonitor = BtmMonitor.LIZJ;
                String str2 = btm;
                boolean z = enterPage;
                String str3 = str;
                Object objLIZ = obj;
                if (objLIZ == null) {
                    objLIZ = C20308514Rs.LIZ();
                }
                btmMonitor.LIZIZ(str2, z, str3, objLIZ, pageInfo, bool);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.bytedance.android.btm.api.inner.IMonitor
    public final void monitor(int i, String str, Object obj, Throwable th, boolean z) {
        String str2 = BtmPageRecorder.LIZ;
        LJFF(this, i, str, obj, BtmPageRecorder.LJII(obj), false, false, th, z, null, null, CameraPositionConfigMaxFrameSize.DEFAULT);
    }

    @Override // com.bytedance.android.btm.api.inner.IMonitor
    public final void monitor(int i, String str, Object obj, Throwable th, boolean z, Function1<? super JSONObject, Unit> function1) {
        String str2 = BtmPageRecorder.LIZ;
        LJFF(this, i, str, obj, BtmPageRecorder.LJII(obj), false, false, th, z, null, function1, 256);
    }

    public final void LIZIZ(String str, boolean z, String str2, Object obj, PageInfo pageInfo, Boolean bool) {
        int i;
        if (str.length() == 0) {
            if (z) {
                i = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
            } else {
                i = 2028;
            }
            LJFF(this, i, null, obj, pageInfo, false, false, null, false, null, new ALambdaS17S1110000_22(str2, z, bool, 0), 498);
        }
    }

    public static void LJ(final int i, PageInfo pageInfo, String str, Function0 function0, Function1 function1, Function2 function2, int i2) {
        final AFLambdaS417S0000000_4 aFLambdaS417S0000000_4 = function2;
        final AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = function1;
        final PageInfo pageInfo2 = pageInfo;
        final AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = function0;
        final String str2 = str;
        if ((i2 & 2) != 0) {
            pageInfo2 = null;
        }
        if ((i2 & 4) != 0) {
            str2 = "null";
        }
        if ((i2 & 8) != 0) {
            aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(124);
        }
        final Throwable th = null;
        final boolean z = false;
        if ((i2 & 64) != 0) {
            aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(2);
        }
        if ((i2 & 128) != 0) {
            aFLambdaS417S0000000_4 = AFLambdaS417S0000000_4.get$arr$(0);
        }
        C2304101F0r.LJ.submitCPUTask(new Runnable() { // from class: com.bytedance.android.btm.impl.monitor.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMonitorDepend monitorDepend;
                String pageBtm;
                String btmPre;
                String btmPre2;
                try {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("error_code", i);
                        PageInfo pageInfo3 = pageInfo2;
                        if (pageInfo3 == null || (pageBtm = pageInfo3.getPageBtm()) == null) {
                            pageBtm = "null";
                        }
                        jSONObject.put("btm_page", pageBtm);
                        jSONObject.put("btm", str2);
                        Regex regex = BtmFormatUtils.LIZ;
                        PageInfo pageInfo4 = pageInfo2;
                        if (pageInfo4 != null) {
                            btmPre = pageInfo4.getBtmPre();
                        } else {
                            btmPre = null;
                        }
                        jSONObject.put("btm_pre_page", BtmFormatUtils.LIZIZ(btmPre));
                        PageInfo pageInfo5 = pageInfo2;
                        if (pageInfo5 != null) {
                            btmPre2 = pageInfo5.getBtmPre();
                        } else {
                            btmPre2 = null;
                        }
                        jSONObject.put("btm_pre", BtmFormatUtils.LJI(btmPre2));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    aFLambdaS397S0000000_39.invoke(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("lazy_msg", String.valueOf(aFLambdaS348S0000000_50.invoke()));
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    aFLambdaS417S0000000_4.invoke(jSONObject2, MiPushMessage.KEY_EXTRA);
                    Lazy lazy = BtmMonitor.LIZ;
                    BtmMonitor.LJI(th, jSONObject, jSONObject2);
                    PageInfo pageInfo6 = pageInfo2;
                    if (pageInfo6 == null || pageInfo6.getPageBtm() == null) {
                        jSONObject.optString("btm_page");
                    }
                    Triple triple = new Triple(Integer.valueOf(i), jSONObject, jSONObject2);
                    int iIntValue = ((Number) triple.getFirst()).intValue();
                    JSONObject jSONObject3 = (JSONObject) triple.getSecond();
                    JSONObject jSONObject4 = (JSONObject) triple.getThird();
                    C2304071F0o c2304071F0oLJIIIZ = BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIIIZ();
                    String str3 = "";
                    try {
                        if (c2304071F0oLJIIIZ.LJ() == 1 && c2304071F0oLJIIIZ.LIZLLL().containsKey(Integer.valueOf(iIntValue))) {
                            C2304091F0q c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZLLL().get(Integer.valueOf(iIntValue));
                            if (c2304091F0qLIZ == null) {
                                c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZ();
                            }
                            try {
                                C2304081F0p c2304081F0pLIZJ = BtmMonitor.LIZJ(c2304091F0qLIZ, jSONObject3);
                                if ((c2304081F0pLIZJ.LIZ() < 2 || c2304071F0oLJIIIZ.LIZJ() != 0) && (monitorDepend = BtmHostDependManager.INSTANCE.getMonitorDepend()) != null) {
                                    monitorDepend.monitorEvent("btmsdk_monitor", jSONObject3, null, jSONObject4);
                                }
                                if (c2304091F0qLIZ.LIZIZ() == 1) {
                                    String strOptString = jSONObject3.optString("btm");
                                    if (strOptString == null) {
                                        strOptString = "";
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    Iterator<String> itKeys = jSONObject3.keys();
                                    Intrinsics.checkExpressionValueIsNotNull(itKeys, "category.keys()");
                                    while (itKeys.hasNext()) {
                                        String key = itKeys.next();
                                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                        linkedHashMap.put(key, jSONObject3.opt(key));
                                    }
                                    if (jSONObject4 != null) {
                                        Iterator<String> itKeys2 = jSONObject4.keys();
                                        Intrinsics.checkExpressionValueIsNotNull(itKeys2, "extraLog.keys()");
                                        while (itKeys2.hasNext()) {
                                            String key2 = itKeys2.next();
                                            Intrinsics.checkExpressionValueIsNotNull(key2, "key");
                                            linkedHashMap.put(key2, jSONObject4.opt(key2));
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
                                    C2302921EyN.LIZ(iIntValue, "BtmSDK_Monitor_" + iIntValue);
                                }
                                ALogger.INSTANCE.btmMonitor(String.valueOf(iIntValue), z, Integer.valueOf(c2304081F0pLIZJ.LIZ()), new ALambdaS571S0200000_46(jSONObject3, jSONObject4, 6));
                            } catch (Throwable th4) {
                                th = th4;
                                CatcherTrace.reportThrowable(th, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        } else {
                            IMonitorDepend monitorDepend2 = BtmHostDependManager.INSTANCE.getMonitorDepend();
                            if (monitorDepend2 != null) {
                                monitorDepend2.monitorEvent("btmsdk_monitor", jSONObject3, null, jSONObject4);
                            }
                            try {
                                try {
                                    String strOptString2 = jSONObject3.optString("btm");
                                    if (strOptString2 != null) {
                                        str3 = strOptString2;
                                    }
                                    JSONObject jSONObject5 = new JSONObject();
                                    jSONObject5.put("category", jSONObject3);
                                    jSONObject5.put("extraLog", jSONObject4);
                                    C2302851EyG.LIZIZ(iIntValue, str3, jSONObject5);
                                    Result.m1866constructorimpl(Unit.INSTANCE);
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th5));
                                }
                                C2302921EyN.LIZIZ(iIntValue, "BtmSDK_Monitor_" + iIntValue);
                                ALogger.INSTANCE.btmMonitor(String.valueOf(iIntValue), z, null, new ALambdaS571S0200000_46(jSONObject3, jSONObject4, 7));
                            } catch (Throwable th6) {
                                th = th6;
                                CatcherTrace.reportThrowable(th, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    CatcherTrace.reportThrowable(th, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }, true);
    }

    @Override // com.bytedance.android.btm.api.inner.IMonitor
    public final void monitor(final int i, final String str, final String str2, final Object obj, Throwable th, final boolean z, final Function1<? super JSONObject, Unit> function1) {
        final Throwable th2 = th;
        String str3 = BtmPageRecorder.LIZ;
        final PageInfo pageInfoLJII = BtmPageRecorder.LJII(obj);
        final boolean z2 = false;
        final AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(123);
        if (th2 == null) {
            th2 = null;
        }
        Runnable runnable = new Runnable(z, pageInfoLJII, obj, i, function1, str2, aFLambdaS348S0000000_50, z2, th2, str) { // from class: com.bytedance.android.btm.impl.monitor.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$1
            public CallbackRunnable _d_p;
            public final /* synthetic */ boolean a;
            public final /* synthetic */ PageInfo b;
            public final /* synthetic */ Object c;
            public final /* synthetic */ int d;
            public final /* synthetic */ Function1 e;
            public final /* synthetic */ String f;
            public final /* synthetic */ Function0 g;
            public final /* synthetic */ boolean h;
            public final /* synthetic */ Throwable i;

            @Override // java.lang.Runnable
            public final void run() {
                IMonitorDepend monitorDepend;
                String btmPre;
                String canonicalName;
                Integer numValueOf;
                String pageBtm;
                String btmPre2;
                String btmPre3;
                try {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        PageInfo pageInfo = this.b;
                        if (pageInfo == null || (canonicalName = pageInfo.getClassName()) == null) {
                            Object obj2 = this.c;
                            if (obj2 != null) {
                                canonicalName = obj2.getClass().getCanonicalName();
                            } else {
                                canonicalName = null;
                            }
                        }
                        jSONObject.put("page_name", canonicalName);
                        jSONObject.put("error_code", this.d);
                        PageInfo pageInfo2 = this.b;
                        if (pageInfo2 != null) {
                            numValueOf = Integer.valueOf(pageInfo2.getStep());
                        } else {
                            numValueOf = null;
                        }
                        jSONObject.put("step", numValueOf);
                        PageInfo pageInfo3 = this.b;
                        if (pageInfo3 == null || (pageBtm = pageInfo3.getPageBtm()) == null) {
                            pageBtm = "null";
                        }
                        jSONObject.put("btm_page", pageBtm);
                        Regex regex = BtmFormatUtils.LIZ;
                        PageInfo pageInfo4 = this.b;
                        if (pageInfo4 != null) {
                            btmPre2 = pageInfo4.getBtmPre();
                        } else {
                            btmPre2 = null;
                        }
                        jSONObject.put("btm_pre_page", BtmFormatUtils.LIZIZ(btmPre2));
                        PageInfo pageInfo5 = this.b;
                        if (pageInfo5 != null) {
                            btmPre3 = pageInfo5.getBtmPre();
                        } else {
                            btmPre3 = null;
                        }
                        jSONObject.put("btm_pre", BtmFormatUtils.LJI(btmPre3));
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    this.e.invoke(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("error_msg", this.f);
                        jSONObject2.put("lazy_msg", String.valueOf(this.g.invoke()));
                        if (this.h) {
                            Lazy lazy = BtmMonitor.LIZ;
                            jSONObject2.put("page_list", BtmMonitor.LIZLLL());
                        }
                        BtmChainRecorder btmChainRecorderLIZJ = C2303321Ez1.LJFF.LIZJ();
                        PageInfo pageInfo6 = this.b;
                        if (pageInfo6 != null) {
                            btmPre = pageInfo6.getBtmPre();
                        } else {
                            btmPre = null;
                        }
                        jSONObject2.put("btm_chain", btmChainRecorderLIZJ.LIZ(10, btmPre));
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    Lazy lazy2 = BtmMonitor.LIZ;
                    BtmMonitor.LJI(this.i, jSONObject, jSONObject2);
                    Triple triple = new Triple(Integer.valueOf(this.d), jSONObject, jSONObject2);
                    int iIntValue = ((Number) triple.getFirst()).intValue();
                    JSONObject jSONObject3 = (JSONObject) triple.getSecond();
                    JSONObject jSONObject4 = (JSONObject) triple.getThird();
                    C2304071F0o c2304071F0oLJIIIZ = BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIIIZ();
                    String str4 = "";
                    try {
                        if (c2304071F0oLJIIIZ.LJ() == 1 && c2304071F0oLJIIIZ.LIZLLL().containsKey(Integer.valueOf(iIntValue))) {
                            C2304091F0q c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZLLL().get(Integer.valueOf(iIntValue));
                            if (c2304091F0qLIZ == null) {
                                c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZ();
                            }
                            try {
                                C2304081F0p c2304081F0pLIZJ = BtmMonitor.LIZJ(c2304091F0qLIZ, jSONObject3);
                                if ((c2304081F0pLIZJ.LIZ() < 2 || c2304071F0oLJIIIZ.LIZJ() != 0) && (monitorDepend = BtmHostDependManager.INSTANCE.getMonitorDepend()) != null) {
                                    monitorDepend.monitorEvent("btmsdk_monitor", jSONObject3, null, jSONObject4);
                                }
                                if (c2304091F0qLIZ.LIZIZ() == 1) {
                                    String strOptString = jSONObject3.optString("btm");
                                    if (strOptString == null) {
                                        strOptString = "";
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    Iterator<String> itKeys = jSONObject3.keys();
                                    Intrinsics.checkExpressionValueIsNotNull(itKeys, "category.keys()");
                                    while (itKeys.hasNext()) {
                                        String key = itKeys.next();
                                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                        linkedHashMap.put(key, jSONObject3.opt(key));
                                    }
                                    if (jSONObject4 != null) {
                                        Iterator<String> itKeys2 = jSONObject4.keys();
                                        Intrinsics.checkExpressionValueIsNotNull(itKeys2, "extraLog.keys()");
                                        while (itKeys2.hasNext()) {
                                            String key2 = itKeys2.next();
                                            Intrinsics.checkExpressionValueIsNotNull(key2, "key");
                                            linkedHashMap.put(key2, jSONObject4.opt(key2));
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
                                    C2302921EyN.LIZ(iIntValue, "BtmSDK_Monitor_" + iIntValue);
                                }
                                ALogger.INSTANCE.btmMonitor(String.valueOf(iIntValue), this.a, Integer.valueOf(c2304081F0pLIZJ.LIZ()), new ALambdaS571S0200000_46(jSONObject3, jSONObject4, 4));
                            } catch (Throwable th5) {
                                th = th5;
                                CatcherTrace.reportThrowable(th, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        } else {
                            IMonitorDepend monitorDepend2 = BtmHostDependManager.INSTANCE.getMonitorDepend();
                            if (monitorDepend2 != null) {
                                monitorDepend2.monitorEvent("btmsdk_monitor", jSONObject3, null, jSONObject4);
                            }
                            try {
                                String strOptString2 = jSONObject3.optString("btm");
                                if (strOptString2 != null) {
                                    str4 = strOptString2;
                                }
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("category", jSONObject3);
                                jSONObject5.put("extraLog", jSONObject4);
                                C2302851EyG.LIZIZ(iIntValue, str4, jSONObject5);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th6) {
                                CatcherTrace.reportThrowable(th6, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th6));
                            }
                            C2302921EyN.LIZIZ(iIntValue, "BtmSDK_Monitor_" + iIntValue);
                            ALogger.INSTANCE.btmMonitor(String.valueOf(iIntValue), this.a, null, new ALambdaS571S0200000_46(jSONObject3, jSONObject4, 5));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    CatcherTrace.reportThrowable(th, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        if (z) {
            runnable.run();
        } else {
            C2304101F0r.LJ.submitCPUTask(runnable, true);
        }
    }

    public static void LJFF(BtmMonitor btmMonitor, final int i, String str, Object obj, PageInfo pageInfo, boolean z, boolean z2, Throwable th, boolean z3, Function0 function0, Function1 function1, int i2) {
        final AFLambdaS397S0000000_39 aFLambdaS397S0000000_39 = function1;
        final boolean z4 = z;
        final AFLambdaS348S0000000_50 aFLambdaS348S0000000_50 = function0;
        final PageInfo pageInfo2 = pageInfo;
        final Object obj2 = obj;
        final String str2 = str;
        if ((i2 & 2) != 0) {
            str2 = "";
        }
        final Throwable th2 = null;
        if ((i2 & 4) != 0) {
            obj2 = null;
        }
        if ((i2 & 8) != 0) {
            pageInfo2 = null;
        }
        final boolean z5 = false;
        if ((i2 & 16) != 0) {
            z4 = false;
        }
        if ((i2 & 32) != 0) {
            z2 = false;
        }
        if ((i2 & 64) != 0) {
            th = null;
        }
        if ((i2 & 128) == 0) {
            z5 = z3;
        }
        if ((i2 & 256) != 0) {
            aFLambdaS348S0000000_50 = AFLambdaS348S0000000_50.get$arr$(125);
        }
        if ((i2 & 512) != 0) {
            aFLambdaS397S0000000_39 = AFLambdaS397S0000000_39.get$arr$(3);
        }
        btmMonitor.getClass();
        if (th != null) {
            th2 = th;
        } else if (z2) {
            th2 = new Throwable();
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.android.btm.impl.monitor.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMonitorDepend monitorDepend;
                String btmPre;
                String canonicalName;
                Integer numValueOf;
                String pageBtm;
                String btmPre2;
                String btmPre3;
                try {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        PageInfo pageInfo3 = pageInfo2;
                        if (pageInfo3 == null || (canonicalName = pageInfo3.getClassName()) == null) {
                            Object obj3 = obj2;
                            if (obj3 != null) {
                                canonicalName = obj3.getClass().getCanonicalName();
                            } else {
                                canonicalName = null;
                            }
                        }
                        jSONObject.put("page_name", canonicalName);
                        jSONObject.put("error_code", i);
                        PageInfo pageInfo4 = pageInfo2;
                        if (pageInfo4 != null) {
                            numValueOf = Integer.valueOf(pageInfo4.getStep());
                        } else {
                            numValueOf = null;
                        }
                        jSONObject.put("step", numValueOf);
                        PageInfo pageInfo5 = pageInfo2;
                        if (pageInfo5 == null || (pageBtm = pageInfo5.getPageBtm()) == null) {
                            pageBtm = "null";
                        }
                        jSONObject.put("btm_page", pageBtm);
                        Regex regex = BtmFormatUtils.LIZ;
                        PageInfo pageInfo6 = pageInfo2;
                        if (pageInfo6 != null) {
                            btmPre2 = pageInfo6.getBtmPre();
                        } else {
                            btmPre2 = null;
                        }
                        jSONObject.put("btm_pre_page", BtmFormatUtils.LIZIZ(btmPre2));
                        PageInfo pageInfo7 = pageInfo2;
                        if (pageInfo7 != null) {
                            btmPre3 = pageInfo7.getBtmPre();
                        } else {
                            btmPre3 = null;
                        }
                        jSONObject.put("btm_pre", BtmFormatUtils.LJI(btmPre3));
                    } catch (Throwable th3) {
                        CatcherTrace.reportThrowable(th3, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    aFLambdaS397S0000000_39.invoke(jSONObject);
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("error_msg", str2);
                        jSONObject2.put("lazy_msg", String.valueOf(aFLambdaS348S0000000_50.invoke()));
                        if (z4) {
                            Lazy lazy = BtmMonitor.LIZ;
                            jSONObject2.put("page_list", BtmMonitor.LIZLLL());
                        }
                        BtmChainRecorder btmChainRecorderLIZJ = C2303321Ez1.LJFF.LIZJ();
                        PageInfo pageInfo8 = pageInfo2;
                        if (pageInfo8 != null) {
                            btmPre = pageInfo8.getBtmPre();
                        } else {
                            btmPre = null;
                        }
                        jSONObject2.put("btm_chain", btmChainRecorderLIZJ.LIZ(10, btmPre));
                    } catch (Throwable th4) {
                        CatcherTrace.reportThrowable(th4, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    Lazy lazy2 = BtmMonitor.LIZ;
                    BtmMonitor.LJI(th2, jSONObject, jSONObject2);
                    Triple triple = new Triple(Integer.valueOf(i), jSONObject, jSONObject2);
                    int iIntValue = ((Number) triple.getFirst()).intValue();
                    JSONObject jSONObject3 = (JSONObject) triple.getSecond();
                    JSONObject jSONObject4 = (JSONObject) triple.getThird();
                    C2304071F0o c2304071F0oLJIIIZ = BtmSetting.LIZLLL.LIZIZ().LIZLLL().LJIIIZ();
                    String str3 = "";
                    try {
                        if (c2304071F0oLJIIIZ.LJ() == 1 && c2304071F0oLJIIIZ.LIZLLL().containsKey(Integer.valueOf(iIntValue))) {
                            C2304091F0q c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZLLL().get(Integer.valueOf(iIntValue));
                            if (c2304091F0qLIZ == null) {
                                c2304091F0qLIZ = c2304071F0oLJIIIZ.LIZ();
                            }
                            try {
                                C2304081F0p c2304081F0pLIZJ = BtmMonitor.LIZJ(c2304091F0qLIZ, jSONObject3);
                                if ((c2304081F0pLIZJ.LIZ() < 2 || c2304071F0oLJIIIZ.LIZJ() != 0) && (monitorDepend = BtmHostDependManager.INSTANCE.getMonitorDepend()) != null) {
                                    monitorDepend.monitorEvent("btmsdk_monitor", jSONObject3, null, jSONObject4);
                                }
                                if (c2304091F0qLIZ.LIZIZ() == 1) {
                                    String strOptString = jSONObject3.optString("btm");
                                    if (strOptString == null) {
                                        strOptString = "";
                                    }
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    Iterator<String> itKeys = jSONObject3.keys();
                                    Intrinsics.checkExpressionValueIsNotNull(itKeys, "category.keys()");
                                    while (itKeys.hasNext()) {
                                        String key = itKeys.next();
                                        Intrinsics.checkExpressionValueIsNotNull(key, "key");
                                        linkedHashMap.put(key, jSONObject3.opt(key));
                                    }
                                    if (jSONObject4 != null) {
                                        Iterator<String> itKeys2 = jSONObject4.keys();
                                        Intrinsics.checkExpressionValueIsNotNull(itKeys2, "extraLog.keys()");
                                        while (itKeys2.hasNext()) {
                                            String key2 = itKeys2.next();
                                            Intrinsics.checkExpressionValueIsNotNull(key2, "key");
                                            linkedHashMap.put(key2, jSONObject4.opt(key2));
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
                                    C2302921EyN.LIZ(iIntValue, "BtmSDK_Monitor_" + iIntValue);
                                }
                                ALogger.INSTANCE.btmMonitor(String.valueOf(iIntValue), z5, Integer.valueOf(c2304081F0pLIZJ.LIZ()), new ALambdaS571S0200000_46(jSONObject3, jSONObject4, 8));
                            } catch (Throwable th5) {
                                th = th5;
                                CatcherTrace.reportThrowable(th, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        } else {
                            IMonitorDepend monitorDepend2 = BtmHostDependManager.INSTANCE.getMonitorDepend();
                            if (monitorDepend2 != null) {
                                monitorDepend2.monitorEvent("btmsdk_monitor", jSONObject3, null, jSONObject4);
                            }
                            try {
                                String strOptString2 = jSONObject3.optString("btm");
                                if (strOptString2 != null) {
                                    str3 = strOptString2;
                                }
                                JSONObject jSONObject5 = new JSONObject();
                                jSONObject5.put("category", jSONObject3);
                                jSONObject5.put("extraLog", jSONObject4);
                                C2302851EyG.LIZIZ(iIntValue, str3, jSONObject5);
                                Result.m1866constructorimpl(Unit.INSTANCE);
                            } catch (Throwable th6) {
                                CatcherTrace.reportThrowable(th6, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th6));
                            }
                            C2302921EyN.LIZIZ(iIntValue, "BtmSDK_Monitor_" + iIntValue);
                            ALogger.INSTANCE.btmMonitor(String.valueOf(iIntValue), z5, null, new ALambdaS571S0200000_46(jSONObject3, jSONObject4, 9));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th7) {
                        th = th7;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    CatcherTrace.reportThrowable(th, "c.b.a.bt.im.mon.BtmMonitor$monitor$$inlined$monitor$btm_impl_cnRelease$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        };
        if (z5) {
            runnable.run();
        } else {
            C2304101F0r.LJ.submitCPUTask(runnable, true);
        }
    }
}
