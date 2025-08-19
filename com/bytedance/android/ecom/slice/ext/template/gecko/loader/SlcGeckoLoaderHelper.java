package com.bytedance.android.ecom.slice.ext.template.gecko.loader;

import X.C1896810zLo;
import X.C1896860zLt;
import android.net.Uri;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.utils.SlcLogUtil;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoConfig;
import com.bytedance.android.ecom.slice.ext.template.gecko.ISlcGeckoDebug;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcGeckoTemplateMgr;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS130S1000000_37;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.ALambdaS88S1000000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class SlcGeckoLoaderHelper {
    public static final SlcGeckoLoaderHelper INSTANCE = new SlcGeckoLoaderHelper();

    public final String getTemplateNameByUrl(String str) {
        try {
            int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', 0, false, 6, (Object) null);
            int iLastIndexOf$default2 = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '/', iLastIndexOf$default - 1, false, 4, (Object) null);
            if (iLastIndexOf$default < 0 || iLastIndexOf$default2 < 0) {
                return "";
            }
            String strSubstring = str.substring(iLastIndexOf$default2 + 1, iLastIndexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return strSubstring;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.sl.ext2.tem.ge.loa.SlcGeckoLoaderHelper", "getTemplateNameByUrl", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.assertNotPossible(th, new ALambdaS130S1000000_37(str, 1));
            return "";
        }
    }

    public static GeckoModel LIZIZ(String str) {
        String prefixAsGeckoCDN;
        try {
            Uri mainUri = Uri.parse(str);
            Intrinsics.checkExpressionValueIsNotNull(mainUri, "mainUri");
            String path = mainUri.getPath();
            if (path != null && (prefixAsGeckoCDN = GeckoXAdapter.Companion.getPrefixAsGeckoCDN(path)) != null) {
                GeckoModel channelBundleByPrefix = UriParser.INSTANCE.parseChannelBundleByPrefix(str, prefixAsGeckoCDN);
                if (channelBundleByPrefix == null) {
                    SlcLogUtil.INSTANCE.e(new ALambdaS88S1000000_37(str, 4));
                }
                return channelBundleByPrefix;
            }
            SlcLogUtil.INSTANCE.e(new ALambdaS88S1000000_37(str, 3));
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.sl.ext2.tem.ge.loa.SlcGeckoLoaderHelper", "ggecmod", "java/lang/Throwable", ProfileManager.VERSION);
            SlcLogUtil.INSTANCE.e(new ALambdaS162S1100000_37(str, th, 13));
            SlcDebug.ensureNotReachHere(th, th.getMessage());
            return null;
        }
    }

    public static RequestParams LIZ(String str, String str2, C1896860zLt c1896860zLt) {
        List<Pair<String, Boolean>> selectedForestFetchers;
        String strForceGeckoAccessKey;
        ISlcGeckoDebug slcGeckoDebug;
        Object next;
        boolean z;
        Object next2;
        boolean z2;
        Object next3;
        ISlcGeckoDebug slcGeckoDebug2;
        ISlcGeckoConfig config = SlcGeckoTemplateMgr.INSTANCE.getConfig();
        if (config != null && (slcGeckoDebug2 = config.getSlcGeckoDebug()) != null) {
            selectedForestFetchers = slcGeckoDebug2.getSelectedForestFetchers();
        } else {
            selectedForestFetchers = null;
        }
        boolean z3 = false;
        if (selectedForestFetchers != null && !selectedForestFetchers.isEmpty()) {
            Iterator<T> it = selectedForestFetchers.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Pair) next).getFirst(), "GECKO")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Pair pair = (Pair) next;
            if (pair != null && ((Boolean) pair.getSecond()).booleanValue()) {
                z = false;
            } else {
                z = true;
            }
            c1896860zLt.LIZ = z;
            Iterator<T> it2 = selectedForestFetchers.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(((Pair) next2).getFirst(), "BUILTIN")) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            Pair pair2 = (Pair) next2;
            if (pair2 != null && ((Boolean) pair2.getSecond()).booleanValue()) {
                z2 = false;
            } else {
                z2 = true;
            }
            c1896860zLt.LIZIZ = z2;
            Iterator<T> it3 = selectedForestFetchers.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next3 = it3.next();
                    if (Intrinsics.areEqual(((Pair) next3).getFirst(), "CDN")) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            Pair pair3 = (Pair) next3;
            if (pair3 == null || !((Boolean) pair3.getSecond()).booleanValue()) {
                z3 = true;
            }
            c1896860zLt.LIZJ = z3;
        }
        ISlcGeckoConfig config2 = SlcGeckoTemplateMgr.INSTANCE.getConfig();
        if (config2 == null || (slcGeckoDebug = config2.getSlcGeckoDebug()) == null || (strForceGeckoAccessKey = slcGeckoDebug.forceGeckoAccessKey()) == null) {
            strForceGeckoAccessKey = "";
        }
        RequestParams requestParams = new RequestParams(null, 1, null);
        requestParams.setDisableBuiltin(c1896860zLt.LIZIZ);
        requestParams.setDisableOffline(c1896860zLt.LIZ);
        requestParams.setDisableCdn(c1896860zLt.LIZJ);
        requestParams.setBundle(str2);
        requestParams.setChannel(str);
        requestParams.setAccessKey(strForceGeckoAccessKey);
        return requestParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0185 A[Catch: Exception -> 0x01b3, TryCatch #4 {Exception -> 0x01b3, blocks: (B:32:0x0132, B:34:0x0140, B:36:0x0146, B:38:0x0174, B:46:0x0181, B:47:0x0184, B:48:0x0185, B:37:0x0170), top: B:71:0x0132, inners: #2 }] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2, types: [com.bytedance.forest.model.Response, java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1896810zLo LIZLLL(com.bytedance.forest.Forest r26, java.lang.String r27, X.C1896860zLt r28) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 499
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.slice.ext.template.gecko.loader.SlcGeckoLoaderHelper.LIZLLL(com.bytedance.forest.Forest, java.lang.String, X.0zLt):X.0zLo");
    }

    public static void LIZJ(Forest forest, String str, C1896860zLt c1896860zLt, Function1 function1) {
        GeckoModel geckoModelLIZIZ = LIZIZ(str);
        if (geckoModelLIZIZ == null) {
            function1.invoke(new C1896810zLo(null, "解析url失败", null, "parse_url", null, false, 53));
        } else {
            forest.fetchResourceAsync(str, LIZ(geckoModelLIZIZ.getChannel(), geckoModelLIZIZ.getBundle(), c1896860zLt), new ALambdaS162S1100000_37(str, function1, 10));
        }
    }
}
