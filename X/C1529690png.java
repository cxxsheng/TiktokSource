package X;

import android.net.Uri;
import com.bytedance.android.anniex.utils.UrlExtKt;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.serviceapi.defaults.annie.BdpLynxConfigService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.forest.model.ErrorInfo;
import com.bytedance.forest.model.GeckoModel;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.NetWorker;
import com.bytedance.forest.utils.UriParser;
import com.bytedance.forest.utils.UriParserKt;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0png, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1529690png implements BdpLynxConfigService {
    public final String a = "BdpLynxConfigServiceImpl";

    @Override // com.bytedance.bdp.serviceapi.defaults.annie.BdpLynxConfigService
    public final String getLynxConfig(String str) throws Throwable {
        boolean z;
        boolean z2;
        String strSafeGetQueryParameter;
        String strSafeGetQueryParameter2;
        boolean z3;
        RequestOperation requestOperationCreateSyncRequest;
        BdpLogger.i(this.a, "start get lynx config");
        if (str == null) {
            BdpLogger.e(this.a, "lynxSchema is null");
            return "";
        }
        Uri lynxUri = Uri.parse(str);
        Intrinsics.checkNotNullExpressionValue(lynxUri, "lynxUri");
        String subUrl = UrlExtKt.getSubUrl(lynxUri);
        if (subUrl != null && subUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            BdpLogger.e(this.a, "surl is null");
            return "";
        }
        Uri uri = Uri.parse(subUrl);
        if (!Intrinsics.areEqual(uri.getScheme(), "http") && !Intrinsics.areEqual(uri.getScheme(), "https")) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            GeckoXAdapter.Companion companion = GeckoXAdapter.Companion;
            String path = uri.getPath();
            if (path == null) {
                path = "";
            }
            GeckoModel channelBundleByPrefix = UriParser.INSTANCE.parseChannelBundleByPrefix(subUrl, companion.getPrefixAsGeckoCDN(path));
            if (channelBundleByPrefix == null) {
                String str2 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Can not parse ak/channel/bundle from ");
                sb.append(subUrl);
                BdpLogger.e(str2, StringBuilderCache.release(sb));
            }
            if (channelBundleByPrefix == null || (strSafeGetQueryParameter = channelBundleByPrefix.getBundle()) == null) {
                strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "bundle");
                if (strSafeGetQueryParameter == null) {
                    strSafeGetQueryParameter = UriParserKt.safeGetQueryParameter(uri, "gecko_bundle");
                }
                if (strSafeGetQueryParameter == null) {
                    strSafeGetQueryParameter = "";
                }
            }
            if (channelBundleByPrefix == null || (strSafeGetQueryParameter2 = channelBundleByPrefix.getChannel()) == null) {
                strSafeGetQueryParameter2 = UriParserKt.safeGetQueryParameter(uri, "channel");
                if (strSafeGetQueryParameter2 == null) {
                    strSafeGetQueryParameter2 = UriParserKt.safeGetQueryParameter(uri, "gecko_channel");
                }
                if (strSafeGetQueryParameter2 == null) {
                    strSafeGetQueryParameter2 = "";
                }
            }
            if (strSafeGetQueryParameter.length() == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                String str3 = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Can not parse res bundle from ");
                sb2.append(subUrl);
                BdpLogger.e(str3, StringBuilderCache.release(sb2));
                return "";
            }
            ErrorInfo errorInfo = null;
            if (!StringsKt__StringsJVMKt.endsWith$default(strSafeGetQueryParameter, "/template.js", false, 2, null)) {
                String str4 = this.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Url:");
                sb3.append(subUrl);
                sb3.append(" not need sub-resources preload");
                BdpLogger.d(str4, StringBuilderCache.release(sb3));
                return "";
            }
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(subUrl, strSafeGetQueryParameter, "app-config.json", false, 4, (Object) null);
            RequestParams requestParams = new RequestParams(Scene.OTHER);
            requestParams.setBundle("app-config.json");
            requestParams.setChannel(strSafeGetQueryParameter2);
            requestParams.setLoadRetryTimes(10);
            requestParams.setDisableBuiltin(true);
            requestParams.LJIILLIIL = NetWorker.TTNet;
            Forest forest = ForestLoader.INSTANCE.getDefault();
            if (forest != null) {
                requestOperationCreateSyncRequest = forest.createSyncRequest(strReplace$default, requestParams);
            } else {
                requestOperationCreateSyncRequest = null;
            }
            if (requestOperationCreateSyncRequest == null) {
                String str5 = this.a;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Can not build RequestOperation for ");
                sb4.append(strReplace$default);
                BdpLogger.e(str5, StringBuilderCache.release(sb4));
                return "";
            }
            Response responseExecute = requestOperationCreateSyncRequest.execute();
            if (responseExecute != null && responseExecute.isSucceed() && responseExecute.provideBytes() != null) {
                try {
                    byte[] bArrProvideBytes = responseExecute.provideBytes();
                    Intrinsics.checkNotNull(bArrProvideBytes);
                    String str6 = new String(bArrProvideBytes, Charsets.UTF_8);
                    if (DebugUtil.DEBUG) {
                        String str7 = this.a;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("get config ");
                        sb5.append(str6);
                        BdpLogger.d(str7, StringBuilderCache.release(sb5));
                    }
                    return str6;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bd.ap.m.ann1.bdp78", "glycon", "java/lang/Throwable", ProfileManager.VERSION);
                    String str8 = this.a;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("get content for ");
                    sb6.append(strReplace$default);
                    sb6.append(" failed, ");
                    sb6.append(th);
                    BdpLogger.e(str8, StringBuilderCache.release(sb6));
                    return "";
                }
            }
            String str9 = this.a;
            Object[] objArr = new Object[1];
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Getting ");
            sb7.append(strReplace$default);
            sb7.append(" failed, msg: ");
            if (responseExecute != null) {
                errorInfo = responseExecute.getErrorInfo();
            }
            sb7.append(errorInfo);
            objArr[0] = StringBuilderCache.release(sb7);
            BdpLogger.e(str9, objArr);
            return "";
        }
        BdpLogger.e(this.a, "surl is not cdnUrl");
        return "";
    }
}
