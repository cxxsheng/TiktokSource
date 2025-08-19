package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.se.game.MGBoxIPCFileUtil;
import com.bytedance.bdp.app.miniapp.se.game.MGMetaInfoDataEntity;
import com.bytedance.bdp.app.miniapp.se.game.MGUtil;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.util.MiniAppSchemaParseHelper;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.util.JsonBuilder;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Iz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC488520Iz1 extends AbsAsyncApiHandler {
    public final BdpAppContext LIZ;

    public final void callbackReadDataFailed(String str) {
        callbackData(ApiCallbackData.Builder.createFail(getApiName(), String.format("%s", str), 21304, 4, "D").build());
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
        final C488550Iz4 c488550Iz4 = new C488550Iz4(apiInvokeInfo);
        ApiCallbackData apiCallbackData = c488550Iz4.LIZ;
        if (apiCallbackData != null) {
            callbackData(apiCallbackData);
            return;
        }
        final C488590Iz8 c488590Iz8 = (C488590Iz8) this;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        boolean z = false;
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getMoreGamesInfo: {appId=");
            sb.append(c488550Iz4.LIZIZ);
            sb.append(", ticket=");
            sb.append(c488550Iz4.LIZJ);
            sb.append('}');
            BdpLogger.d("_MG_GET.Info", StringBuilderCache.release(sb));
        }
        final IAppInfo appInfo = c488590Iz8.LIZ.getAppInfo();
        MetaInfo metaInfo = appInfo.getMetaInfo();
        if (metaInfo != null && metaInfo.isGameCenter) {
            z = true;
        }
        if (!z) {
            c488590Iz8.callbackData(ApiCallbackData.Builder.createFail(c488590Iz8.getApiName(), "current app is not gameCenter", 21302, 2, "D").build());
            return;
        }
        if (!TextUtils.equals(MiniAppSchemaParseHelper.INSTANCE.getBizLocation(appInfo.getSchemeInfo()), c488550Iz4.LIZIZ)) {
            c488590Iz8.callbackData(ApiCallbackData.Builder.createFail(c488590Iz8.getApiName(), "incorrect appId", 21303, 3, "D").build());
        } else if (TextUtils.isEmpty(c488550Iz4.LIZJ)) {
            c488590Iz8.callbackReadDataFailed("incorrect ticket");
        } else {
            BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: X.0Iyy
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r10v0, types: [android.app.Application, android.content.Context, java.nio.channels.FileLock] */
                /* JADX WARN: Type inference failed for: r5v0, types: [X.0Iz5] */
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    FileLock fileLockLock;
                    BdpAppContext bdpAppContext = c488590Iz8.LIZ;
                    ?? applicationContext = bdpAppContext.getApplicationContext();
                    String appId = appInfo.getAppId();
                    C488550Iz4 c488550Iz42 = c488550Iz4;
                    String originId = c488550Iz42.LIZIZ;
                    String ticket = c488550Iz42.LIZJ;
                    final C488590Iz8 c488590Iz82 = c488590Iz8;
                    ?? r5 = new Object() { // from class: X.0Iz5
                        public final void LIZ(String str) {
                            callbackReadDataFailed(str);
                        }

                        public final void LIZIZ(JSONObject response) {
                            Intrinsics.checkNotNullParameter(response, "response");
                            callbackOk(new SandboxJsonObject(response));
                        }
                    };
                    if (DebugUtil.DEBUGLOG) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("callGetMoreGamesInfo: ");
                        sb2.append(originId);
                        sb2.append(",『");
                        sb2.append(ticket);
                        sb2.append("』");
                        BdpLogger.d("_MG_C.api", StringBuilderCache.release(sb2));
                    }
                    StringBuilder sb3 = new StringBuilder();
                    String strBuildDelimiter = MGUtil.buildDelimiter(applicationContext, appId);
                    synchronized (MGBoxIPCFileUtil.class) {
                        Intrinsics.checkNotNullParameter(originId, "originId");
                        Intrinsics.checkNotNullParameter(ticket, "ticket");
                        if (DebugUtil.DEBUGLOG) {
                            BdpLogger.d("_MG_MGBoxFileIPCUtil", "readData start");
                        }
                        File fileLIZ = MGBoxIPCFileUtil.LIZ(bdpAppContext, originId);
                        String str = null;
                        try {
                            if (fileLIZ == null) {
                                if (DebugUtil.DEBUGLOG) {
                                    BdpLogger.d("_MG_MGBoxFileIPCUtil", "originFile is not exist");
                                }
                            } else {
                                try {
                                    fileLockLock = new RandomAccessFile(fileLIZ, "rw").getChannel().lock();
                                    if (fileLockLock == null) {
                                        if (DebugUtil.DEBUGLOG) {
                                            BdpLogger.d("_MG_MGBoxFileIPCUtil", "file lock failed");
                                        }
                                    } else {
                                        try {
                                            byte[] bytes = IOUtils.readBytes(fileLIZ.getAbsolutePath());
                                            if (bytes == null) {
                                                BdpLogger.e("_MG_MGBoxFileIPCUtil", "readData: no data content");
                                                sb3.append("target DATA CONTENT is empty");
                                                try {
                                                    fileLockLock.release();
                                                } catch (IOException e) {
                                                    CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.gam.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                }
                                            } else {
                                                Charset UTF_8 = StandardCharsets.UTF_8;
                                                Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
                                                String content = MGUtil.decrypt(new String(bytes, UTF_8), ticket, strBuildDelimiter);
                                                Intrinsics.checkNotNullExpressionValue(content, "content");
                                                if (content.length() == 0) {
                                                    StringBuilder sb4 = StringBuilderCache.get();
                                                    sb4.append("readData: data content:");
                                                    sb4.append(content);
                                                    BdpLogger.e("_MG_MGBoxFileIPCUtil", StringBuilderCache.release(sb4));
                                                    sb3.append("target DATA CONTENT is empty");
                                                    try {
                                                        fileLockLock.release();
                                                    } catch (IOException e2) {
                                                        CatcherTrace.reportThrowable(e2, "c.b.bd.ap.m.se.gam.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                                    }
                                                } else {
                                                    MGBoxIPCFileUtil.LIZIZ(bdpAppContext, new JSONObject(content));
                                                    JSONObject jSONObject = new JSONObject(content);
                                                    String strOptString = jSONObject.optString("originInfo", null);
                                                    if (strOptString != null) {
                                                        MGMetaInfoDataEntity mGMetaInfoDataEntityStr2AppMetaInfoData = MGUtil.str2AppMetaInfoData(strOptString);
                                                        if (mGMetaInfoDataEntityStr2AppMetaInfoData != null) {
                                                            str = mGMetaInfoDataEntityStr2AppMetaInfoData.a;
                                                        }
                                                        if (TextUtils.equals(str, originId)) {
                                                            if (DebugUtil.DEBUGLOG) {
                                                                StringBuilder sb5 = StringBuilderCache.get();
                                                                sb5.append("checkReadContent: succeed. ");
                                                                sb5.append(jSONObject);
                                                                BdpLogger.d("_MG_MGBoxFileIPCUtil", StringBuilderCache.release(sb5));
                                                            }
                                                            try {
                                                                fileLockLock.release();
                                                            } catch (IOException e3) {
                                                                CatcherTrace.reportThrowable(e3, "c.b.bd.ap.m.se.gam.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                                                            }
                                                            JSONObject jSONObjectBuild = new JsonBuilder(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build();
                                                            if (jSONObjectBuild.has("originInfo")) {
                                                                MGMetaInfoDataEntity mGMetaInfoDataEntityStr2AppMetaInfoData2 = MGUtil.str2AppMetaInfoData(jSONObjectBuild.optString("originInfo"));
                                                                JsonBuilder jsonBuilder = new JsonBuilder();
                                                                if (mGMetaInfoDataEntityStr2AppMetaInfoData2 != null) {
                                                                    jsonBuilder.put("appId", mGMetaInfoDataEntityStr2AppMetaInfoData2.a);
                                                                    jsonBuilder.put("appName", mGMetaInfoDataEntityStr2AppMetaInfoData2.b);
                                                                    jsonBuilder.put("ttid", mGMetaInfoDataEntityStr2AppMetaInfoData2.i);
                                                                    jsonBuilder.put("location", mGMetaInfoDataEntityStr2AppMetaInfoData2.h);
                                                                    jsonBuilder.put("icon", mGMetaInfoDataEntityStr2AppMetaInfoData2.c);
                                                                }
                                                                try {
                                                                    jSONObjectBuild.put("originInfo", jsonBuilder.build());
                                                                } catch (JSONException e4) {
                                                                    CatcherTrace.reportThrowable(e4, "c.b.bd.ap.m.se.gam.mgb", "calgmorgami", "org/json/JSONException", ProfileManager.VERSION);
                                                                    BdpLogger.e("_MG_C.api", "callGetMoreGamesInfo put origin failed", e4);
                                                                }
                                                            }
                                                            if (jSONObjectBuild.has("targetInfoMap")) {
                                                                jSONObjectBuild.remove("targetInfoMap");
                                                            }
                                                            r5.LIZIZ(jSONObjectBuild);
                                                            if (DebugUtil.DEBUGLOG) {
                                                                StringBuilder sb6 = StringBuilderCache.get();
                                                                sb6.append("callGetMoreGamesInfo: resp ");
                                                                sb6.append(jSONObjectBuild);
                                                                BdpLogger.d("_MG_C.api", StringBuilderCache.release(sb6));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                    }
                                                    sb3.append("target DATA CONTENT incorrect");
                                                    try {
                                                        fileLockLock.release();
                                                    } catch (IOException e5) {
                                                        CatcherTrace.reportThrowable(e5, "c.b.bd.ap.m.se.gam.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                                                    }
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.gam.mg", "read", "java/lang/Exception", ProfileManager.VERSION);
                                            BdpLogger.e("_MG_MGBoxFileIPCUtil", "writeData: io exception", e);
                                            if (fileLockLock != null) {
                                                try {
                                                    fileLockLock.release();
                                                } catch (IOException e7) {
                                                    CatcherTrace.reportThrowable(e7, "c.b.bd.ap.m.se.gam.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                                                }
                                            }
                                            r5.LIZ(sb3.toString());
                                        }
                                    }
                                } catch (Exception e8) {
                                    e = e8;
                                    fileLockLock = null;
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            r5.LIZ(sb3.toString());
                        } catch (Throwable th2) {
                            if (applicationContext != 0) {
                                try {
                                    applicationContext.release();
                                } catch (IOException e9) {
                                    CatcherTrace.reportThrowable(e9, "c.b.bd.ap.m.se.gam.mg", "read", "java/io/IOException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e9);
                                    throw th2;
                                }
                            }
                        }
                    }
                }
            });
        }
    }

    public AbstractC488520Iz1(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
        this.LIZ = iApiRuntime.getAppContext();
    }
}
