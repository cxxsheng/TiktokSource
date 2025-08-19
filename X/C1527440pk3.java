package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.base.utils.logger.LoggerContext;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderUtils;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.kit.resourceloader.loggger.RLLogger;
import com.bytedance.ies.bullet.kit.resourceloader.model.RLChannelBundleModel;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ILoaderDepender;
import com.bytedance.ies.bullet.service.base.resourceloader.config.ResourceLoaderConfig;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0pk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527440pk3 {
    public static final C1527440pk3 LIZ = new C1527440pk3();
    public static final ConcurrentHashMap<String, Pattern> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, RLChannelBundleModel> LIZJ = new ConcurrentHashMap<>();

    public static boolean LIZJ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static Pattern LIZ(String str) {
        ConcurrentHashMap<String, Pattern> concurrentHashMap = LIZIZ;
        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = concurrentHashMap.get(str);
        if (patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("/(([^/]+)/([^?]*))");
            patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(StringBuilderCache.release(sb));
            concurrentHashMap.put(str, patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
        }
        Intrinsics.checkNotNull(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
        return patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile;
    }

    public static String LIZIZ(String str) {
        if (str.length() <= 0 || StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, "/", 0, false, 6, (Object) null) != str.length() - 1) {
            return str;
        }
        String strSubstring = str.substring(0, str.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static RLChannelBundleModel LIZLLL(String url, ResourceLoaderConfig config, String bid, boolean z, TaskConfig taskConfig) {
        Object obj;
        Comparable bundlePath;
        Object objCreateFailure;
        String str;
        Object objCreateFailure2;
        RLChannelBundleModel rLChannelBundleModel;
        Comparable channel;
        Comparable comparableValueOf;
        RLChannelBundleModel rLChannelBundleModel2;
        Comparable channel2;
        C1526470piU c1526470piU;
        String channel3;
        String bundlePath2;
        String str2 = "";
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        LoggerContext loggerContext = new LoggerContext();
        loggerContext.pushStage("resourceSession", taskConfig.getResourceLoaderSession());
        Uri uri = Uri.parse(url);
        ILoaderDepender loaderDepender = config.getDftGeckoCfg().getLoaderDepender();
        try {
            ResourceLoaderUtils resourceLoaderUtils = ResourceLoaderUtils.INSTANCE;
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            String strLIZIZ = ResourceLoaderUtils.LIZIZ(uri);
            String str3 = strLIZIZ;
            if (strLIZIZ == null) {
                str3 = "";
            }
            String queryParameter = uri.getQueryParameter("res_url");
            if (queryParameter == null) {
                queryParameter = "";
            }
            boolean zLIZJ = LIZJ(str3);
            Object obj2 = str3;
            if (!zLIZJ) {
                obj2 = str3;
                if (queryParameter.length() <= 0) {
                    obj2 = url;
                }
            }
            Result.m1866constructorimpl(obj2);
            obj = obj2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.ki.res1.cha12", "pa", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure3 = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure3);
            obj = objCreateFailure3;
        }
        boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
        Object obj3 = obj;
        if (zM1872isFailureimpl) {
            obj3 = "";
        }
        String str4 = (String) obj3;
        ConcurrentHashMap<String, RLChannelBundleModel> concurrentHashMap = LIZJ;
        if (concurrentHashMap.get(str4) != null) {
            HybridLogger hybridLogger = HybridLogger.INSTANCE;
            Pair[] pairArr = new Pair[2];
            RLChannelBundleModel rLChannelBundleModel3 = concurrentHashMap.get(str4);
            if (rLChannelBundleModel3 != null) {
                channel3 = rLChannelBundleModel3.getChannel();
            } else {
                channel3 = null;
            }
            pairArr[0] = TuplesKt.to("channel", channel3);
            RLChannelBundleModel rLChannelBundleModel4 = concurrentHashMap.get(str4);
            if (rLChannelBundleModel4 != null) {
                bundlePath2 = rLChannelBundleModel4.getBundlePath();
            } else {
                bundlePath2 = null;
            }
            pairArr[1] = TuplesKt.to("bundle", bundlePath2);
            hybridLogger.i("XResourceLoader", "get RLChannelBundleModel from ResultMap", MapsKt__MapsKt.mapOf(pairArr), loggerContext);
            return concurrentHashMap.get(str4);
        }
        if (z) {
            Uri uri2 = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(url)");
            bundlePath = null;
            TaskConfig taskConfig2 = new TaskConfig("");
            taskConfig2.from(taskConfig);
            taskConfig2.setCdnUrl(str4);
            TaskConfig taskConfigMergeConfig = loaderDepender.mergeConfig(uri2, taskConfig2);
            if (taskConfigMergeConfig.getChannel().length() > 0 && taskConfigMergeConfig.getBundle().length() > 0) {
                HybridLogger.INSTANCE.i("XResourceLoader", "get RLChannelBundleModel from loaderDepender", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", taskConfigMergeConfig.getChannel()), TuplesKt.to("bundle", taskConfigMergeConfig.getBundle())), loggerContext);
                return new RLChannelBundleModel(taskConfigMergeConfig.getChannel(), taskConfigMergeConfig.getBundle(), true);
            }
        } else {
            bundlePath = null;
        }
        if (Intrinsics.areEqual(taskConfig.getResTag(), "web")) {
            str = "";
        } else {
            try {
                objCreateFailure = uri.getQueryParameter("channel");
                if (objCreateFailure == null) {
                    objCreateFailure = "";
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.bul.ki.res1.cha12", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = "";
            }
            str = (String) objCreateFailure;
        }
        if (!Intrinsics.areEqual(taskConfig.getResTag(), "web")) {
            try {
                objCreateFailure2 = uri.getQueryParameter("bundle");
                if (objCreateFailure2 == null) {
                    objCreateFailure2 = "";
                }
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.ie.bul.ki.res1.cha12", "pa", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = "";
            }
            str2 = (String) objCreateFailure2;
        }
        if (str.length() > 0 && str2.length() > 0) {
            HybridLogger.INSTANCE.i("XResourceLoader", "get RLChannelBundleModel from uri", MapsKt__MapsKt.mapOf(TuplesKt.to("channel", str), TuplesKt.to("bundle", str2)), loggerContext);
            return new RLChannelBundleModel(str, str2, true);
        }
        ArrayList arrayList = new ArrayList();
        if (!taskConfig.getSpecifiedPrefix().isEmpty()) {
            arrayList.addAll(taskConfig.getSpecifiedPrefix());
        } else {
            arrayList.addAll(config.getPrefix());
        }
        String queryParameter2 = uri.getQueryParameter("prefix");
        if (queryParameter2 != null && (!TextUtils.isEmpty(StringsKt__StringsKt.trim((CharSequence) queryParameter2).toString()))) {
            arrayList.add(LIZIZ(queryParameter2));
        }
        TaskContext taskContext = taskConfig.getTaskContext();
        if (taskContext != null && (c1526470piU = (C1526470piU) taskContext.LIZ(C1526470piU.class)) != null) {
            arrayList.add(c1526470piU.LIZ);
            RLLogger.LIZ(O.C("ChannelBundleParser get url prefix: ", c1526470piU.LIZ));
        }
        if (config.getEnableParseInSingleCycle()) {
            if (str4.length() != 0) {
                try {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str5 = (String) it.next();
                        if (str5.length() != 0) {
                            Matcher matcher = LIZ(LIZIZ(str5)).matcher(str4);
                            if (matcher.find() && matcher.groupCount() == 3) {
                                String strGroup = matcher.group(2);
                                String strGroup2 = matcher.group(3);
                                if (LIZJ(strGroup) && LIZJ(strGroup2)) {
                                    Intrinsics.checkNotNull(strGroup);
                                    Intrinsics.checkNotNull(strGroup2);
                                    RLChannelBundleModel rLChannelBundleModel5 = new RLChannelBundleModel(strGroup, strGroup2, true);
                                    LIZJ.put(str4, rLChannelBundleModel5);
                                    rLChannelBundleModel2 = rLChannelBundleModel5;
                                    break;
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.bul.ki.res1.cha12", "pawpre12sincy", "java/lang/Exception", ProfileManager.VERSION);
                }
                rLChannelBundleModel2 = bundlePath;
            } else {
                rLChannelBundleModel2 = bundlePath;
            }
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            Pair[] pairArr2 = new Pair[2];
            if (rLChannelBundleModel2 != 0) {
                channel2 = rLChannelBundleModel2.getChannel();
            } else {
                channel2 = bundlePath;
            }
            pairArr2[0] = TuplesKt.to("channel", channel2);
            if (rLChannelBundleModel2 != 0) {
                bundlePath = rLChannelBundleModel2.getBundlePath();
            }
            pairArr2[1] = TuplesKt.to("bundle", bundlePath);
            hybridLogger2.i("XResourceLoader", "get RLChannelBundleModel from parse prefix with single cycle", MapsKt__MapsKt.mapOf(pairArr2), loggerContext);
            return rLChannelBundleModel2;
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String str6 = (String) it2.next();
            if ((!TextUtils.isEmpty(StringsKt__StringsKt.trim((CharSequence) str6).toString())) && str6 != null) {
                comparableValueOf = Boolean.valueOf(arrayList2.add(LIZIZ(str6)));
            } else {
                comparableValueOf = bundlePath;
            }
            arrayList3.add(comparableValueOf);
        }
        if (str4.length() != 0) {
            try {
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    String str7 = (String) it3.next();
                    if (str7.length() != 0) {
                        Matcher matcher2 = LIZ(str7).matcher(str4);
                        if (matcher2.find() && matcher2.groupCount() == 3) {
                            String strGroup3 = matcher2.group(2);
                            String strGroup4 = matcher2.group(3);
                            if (LIZJ(strGroup3) && LIZJ(strGroup4)) {
                                Intrinsics.checkNotNull(strGroup3);
                                Intrinsics.checkNotNull(strGroup4);
                                RLChannelBundleModel rLChannelBundleModel6 = new RLChannelBundleModel(strGroup3, strGroup4, true);
                                LIZJ.put(str4, rLChannelBundleModel6);
                                rLChannelBundleModel = rLChannelBundleModel6;
                                break;
                            }
                        }
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.bul.ki.res1.cha12", "pawpre12", "java/lang/Exception", ProfileManager.VERSION);
            }
            rLChannelBundleModel = bundlePath;
        } else {
            rLChannelBundleModel = bundlePath;
        }
        HybridLogger hybridLogger3 = HybridLogger.INSTANCE;
        Pair[] pairArr3 = new Pair[2];
        if (rLChannelBundleModel != 0) {
            channel = rLChannelBundleModel.getChannel();
        } else {
            channel = bundlePath;
        }
        pairArr3[0] = TuplesKt.to("channel", channel);
        if (rLChannelBundleModel != 0) {
            bundlePath = rLChannelBundleModel.getBundlePath();
        }
        pairArr3[1] = TuplesKt.to("bundle", bundlePath);
        hybridLogger3.i("XResourceLoader", "get RLChannelBundleModel from parse prefix", MapsKt__MapsKt.mapOf(pairArr3), loggerContext);
        return rLChannelBundleModel;
    }
}
