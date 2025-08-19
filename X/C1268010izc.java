package X;

import Y.ACListenerS547S0100000_20;
import Y.ACListenerS552S0100000_28;
import Y.ADListenerS712S0100000_28;
import android.app.Activity;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.aweme.storage.FileCacheManagerServiceImpl;
import com.bytedance.applog.AppLog;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.drawable.DoubleColorBallAnimationViewOld;
import com.bytedance.helios.statichook.config.ApiHookConfig;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.api.director.AccountInfo;
import com.bytedance.oscar.api.director.AppGraphResponse;
import com.bytedance.oscar.api.director.CaseInfo;
import com.bytedance.oscar.api.director.CaseVersion;
import com.bytedance.oscar.api.director.Data;
import com.bytedance.oscar.api.director.MrCancelResponse;
import com.bytedance.oscar.api.director.MrInfo;
import com.bytedance.oscar.api.director.MrRecordResponse;
import com.bytedance.oscar.api.director.Session;
import com.bytedance.oscar.channel.CaseInfoModel;
import com.bytedance.oscar.channel.CmdManager;
import com.bytedance.oscar.channel.NetFilterList;
import com.bytedance.oscar.channel.adbmodel.GetAccountData;
import com.bytedance.oscar.channel.model.GetAccountResponse;
import com.bytedance.oscar.channel.model.ServerCmd;
import com.bytedance.oscar.channel.model.ServerCmdData;
import com.bytedance.oscar.common.device.DeviceUtils;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.screen.ScreenUtils;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.ttnet.http.RequestContext;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.anywheredoor_api.core.AnyDoorManager;
import com.ss.android.anywheredoor_api.service.IAnyDoorService;
import com.ss.android.ugc.aweme.IFileCacheManagerService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.legoImp.task.LoginTasks;
import com.ss.android.ugc.aweme.oscar.OscarInitLauncher;
import com.ss.android.ugc.aweme.oscar.Upload2CaseaiApi;
import com.ss.android.ugc.aweme.qrcode.view.ScanQRCodeActivityV2;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;

/* renamed from: X.0izc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268010izc implements InterfaceC857830XeE {
    @Override // X.InterfaceC857830XeE
    public final void LIZ() {
    }

    @Override // X.InterfaceC857830XeE
    public final void LJIIJJI() {
    }

    @Override // X.InterfaceC857830XeE
    public final void LJIILL() {
    }

    @Override // X.InterfaceC857830XeE
    public final void LJJIIJ() {
    }

    @Override // X.InterfaceC857830XeE
    public final String LJJIII() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // X.InterfaceC857830XeE
    public final boolean isLogin() {
        return LoginTasks.INSTANCE.isLogin();
    }

    @Override // X.InterfaceC857830XeE
    public final String versionName() {
        return AppContextManager.INSTANCE.getVersionName();
    }

    @Override // X.InterfaceC857830XeE
    public final String LIZLLL() {
        DeviceUtils.LJI.getClass();
        Lazy lazy = DeviceUtils.LIZLLL;
        KProperty[] kPropertyArr = DeviceUtils.LIZ;
        return (String) lazy.getValue();
    }

    @Override // X.InterfaceC857830XeE
    public final String LJFF() {
        return ApplicationHolder.getResources().getText(R.string.app_name).toString();
    }

    @Override // X.InterfaceC857830XeE
    public final String LJIIJ() {
        DeviceUtils.LJI.getClass();
        Lazy lazy = DeviceUtils.LIZLLL;
        KProperty[] kPropertyArr = DeviceUtils.LIZ;
        return (String) lazy.getValue();
    }

    @Override // X.InterfaceC857830XeE
    public final String LJIJJ() {
        String packageName = AppContextManager.INSTANCE.getApplicationContext().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return packageName;
    }

    @Override // X.InterfaceC857830XeE
    public final String LJIJJLI() {
        DeviceUtils.LJI.getClass();
        Lazy lazy = DeviceUtils.LIZJ;
        KProperty[] kPropertyArr = DeviceUtils.LIZ;
        return (String) lazy.getValue();
    }

    @Override // X.InterfaceC857830XeE
    public final String appId() {
        return String.valueOf(AppContextManager.INSTANCE.getAppId());
    }

    @Override // X.InterfaceC857830XeE
    public final String appName() {
        return ApplicationHolder.getResources().getText(R.string.app_name).toString();
    }

    @Override // X.InterfaceC857830XeE
    public final void restartApp() {
        LargeFontModeService.LIZ().restartApp(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // X.InterfaceC857830XeE
    public final String updateVersionCode() {
        return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
    }

    @Override // X.InterfaceC857830XeE
    public final void LJIILJJIL() {
        CmdManager.LJJI.getClass();
        WebSocket webSocket = CmdManager.LJIILL;
        if (webSocket != null) {
            webSocket.close(1000, "kill process");
        }
        OscarInitLauncher.LIZ().post(new Runnable() { // from class: X.0ik8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Activity[] activityStack = ActivityStack.getActivityStack();
                for (int length = activityStack.length - 1; -1 < length; length--) {
                    activityStack[length].finish();
                }
                OscarInitLauncher.LIZ().postDelayed(new Runnable() { // from class: X.0H0E
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_killProcess(Process.myPid());
                    }
                }, 500L);
            }
        });
    }

    @Override // X.InterfaceC857830XeE
    public final String LJIIZILJ() {
        int[] iArrLIZLLL = ScreenUtils.LIZLLL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iArrLIZLLL[0]);
        sb.append('*');
        sb.append(iArrLIZLLL[1]);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC857830XeE
    public final String LJJIFFI() {
        String strLIZ = C442250HFs.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()).LIZ("JENKINS_BUILD_RESULT");
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getStringValue(...)");
        return strLIZ;
    }

    @Override // X.InterfaceC857830XeE
    public final String getCurrentPage() {
        AppLifeCircleMgr.g.getClass();
        Activity topActivity = AppLifeCircleMgr.getTopActivity();
        if (topActivity != null) {
            return topActivity.getClass().getName();
        }
        return "";
    }

    @Override // X.InterfaceC857830XeE
    public final void logout() {
        LLog.LIZJ("OSCAR_OscarInitLauncher", "prepare 2 logout!", new Object[0]);
        if (isLogin()) {
            LoginTasks.INSTANCE.logout(AppContextManager.INSTANCE.getApplicationContext());
        }
    }

    @Override // X.InterfaceC857830XeE
    public final String LJJ() {
        String curUserId = AccountProxyService.userService().getCurUserId();
        curUserId.toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uid:");
        sb.append(curUserId);
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
        return curUserId;
    }

    @Override // X.InterfaceC857830XeE
    public final String LJJII() {
        String did;
        if (!TextUtils.isEmpty(OscarInitLauncher.LIZLLL)) {
            did = OscarInitLauncher.LIZLLL;
            Intrinsics.checkNotNull(did);
        } else if (!TextUtils.isEmpty(AppLog.getDid())) {
            did = AppLog.getDid();
            Intrinsics.checkNotNullExpressionValue(did, "getDid(...)");
        } else {
            did = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("did:");
        sb.append(did);
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
        return did;
    }

    @Override // X.InterfaceC857830XeE
    public final String LJJIIJZLJL() {
        String did;
        if (!TextUtils.isEmpty(OscarInitLauncher.LIZLLL)) {
            did = OscarInitLauncher.LIZLLL;
            Intrinsics.checkNotNull(did);
        } else if (!TextUtils.isEmpty(AppLog.getDid())) {
            did = AppLog.getDid();
            Intrinsics.checkNotNullExpressionValue(did, "getDid(...)");
        } else {
            did = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("udid:");
        sb.append(did);
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
        return did;
    }

    @Override // X.InterfaceC857830XeE
    public final List<String> LJJIIZ() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{DoubleColorBallAnimationView.class.getName(), com.bytedance.android.annie.view.DoubleColorBallAnimationView.class.getName(), com.bytedance.ott.sourceui.api.live.base.view.DoubleColorBallAnimationView.class.getName(), com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView.class.getName(), DoubleColorBallAnimationViewOld.class.getName()});
    }

    @Override // X.InterfaceC857830XeE
    public final void LIZIZ() {
        try {
            IStorageManagerService iStorageManagerServiceLIZ = StorageManagerService.LIZ();
            IFileCacheManagerService iFileCacheManagerServiceLJIIJ = FileCacheManagerServiceImpl.LJIIJ();
            List<InterfaceC2221041Bpb> storageList = iStorageManagerServiceLIZ.getStorageList();
            if (storageList != null && (r2 = storageList.iterator()) != null) {
                for (InterfaceC2221041Bpb interfaceC2221041Bpb : storageList) {
                    if (interfaceC2221041Bpb != null) {
                        interfaceC2221041Bpb.LIZJ();
                    }
                }
            }
            AppLifeCircleMgr.g.getClass();
            Activity topActivity = AppLifeCircleMgr.getTopActivity();
            if (topActivity == null) {
                return;
            }
            iFileCacheManagerServiceLJIIJ.LJII(topActivity);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.os.OscarInitLauncher$doRealStart$2", "cleanCache", "java/lang/Exception", ProfileManager.VERSION);
            LLog.LIZJ("OSCAR_OscarInitLauncher", "cleanCache failed with error:" + e, new Object[0]);
        }
    }

    @Override // X.InterfaceC857830XeE
    public final NetFilterList LJIIIIZZ() {
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        C1258160ijj.LIZIZ.getClass();
        SsResponse<NetFilterList> ssResponseExecute = ((Upload2CaseaiApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1258160ijj.LIZ).useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class)).getNetFilter().execute();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getNetFilterFromNet response:");
        sb.append(ssResponseExecute.body());
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
        return ssResponseExecute.body();
    }

    @Override // X.InterfaceC857830XeE
    public final void deleteRecordPermission() {
        LLog.LIZIZ("OSCAR_OscarInitLauncher", "deleteRecordPermission...", new Object[0]);
        Map<Integer, C1246850iRU> map = ApiHookConfig.LIZIZ;
        Intrinsics.checkNotNull(map);
        Iterator<Map.Entry<Integer, C1246850iRU>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, C1246850iRU> next = it.next();
            if (ArraysKt___ArraysKt.contains(OscarInitLauncher.LJI, next.getValue().LIZIZ)) {
                it.remove();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("find RecordPermission:");
                sb.append(next.getValue().LIZIZ);
                sb.append(" and delete it!");
                LLog.LIZJ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
            }
        }
    }

    @Override // X.InterfaceC857830XeE
    public final String getCurrentTag() {
        String str = OscarInitLauncher.LIZ;
        C1267880izP c1267880izP = C1267940izV.LIZ;
        c1267880izP.getClass();
        ArrayList arrayList = new ArrayList();
        for (C1267870izO c1267870izO = c1267880izP.LIZJ; c1267870izO != null; c1267870izO = c1267870izO.LIZ) {
            T t2 = c1267870izO.LIZJ;
            if (t2 != 0) {
                arrayList.add(t2);
            }
        }
        Iterator it = arrayList.iterator();
        String strRelease = "";
        while (it.hasNext()) {
            AbstractC1267890izQ abstractC1267890izQ = (AbstractC1267890izQ) it.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(abstractC1267890izQ.LIZJ);
            sb.append(strRelease);
            sb.append(']');
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    @Override // X.InterfaceC857830XeE
    public final AccountInfo getPublicAccountList() throws ExecutionException, InterruptedException {
        AccountInfo accountInfo;
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        C1258160ijj.LIZIZ.getClass();
        ListenableFuture<AccountInfo> publicAccountList = ((Upload2CaseaiApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1258160ijj.LIZ).useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class)).getPublicAccountList(1);
        if (publicAccountList != null) {
            accountInfo = publicAccountList.get();
        } else {
            accountInfo = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPublicAccountList response success:");
        sb.append(accountInfo);
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
        return accountInfo;
    }

    @Override // X.InterfaceC857830XeE
    public final String LJIIL() {
        C1268030ize c1268030izeLJJLIIIJLJLI;
        Upload2CaseaiApi.BuildInfoStruct buildInfoStruct;
        String str = OscarInitLauncher.LIZ;
        if (str != null) {
            Intrinsics.checkNotNull(str);
            return str;
        }
        String strLIZ = C442250HFs.LIZIZ(AppContextManager.INSTANCE.getApplicationContext()).LIZ("JENKINS_BUILD_RESULT");
        String str2 = "";
        if (!TextUtils.isEmpty(strLIZ)) {
            LLog.LIZIZ("OSCAR_OscarInitLauncher", "build info url=" + strLIZ, new Object[0]);
            try {
                ListenableFuture<Upload2CaseaiApi.BuildInfoStruct> mrId = ((Upload2CaseaiApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(strLIZ).useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class)).getMrId(strLIZ);
                if (mrId != null && (buildInfoStruct = mrId.get()) != null) {
                    c1268030izeLJJLIIIJLJLI = buildInfoStruct.LJJLIIIJLJLI();
                } else {
                    c1268030izeLJJLIIIJLJLI = null;
                }
                if (c1268030izeLJJLIIIJLJLI != null) {
                    String strLIZ2 = c1268030izeLJJLIIIJLJLI.LIZ();
                    if (strLIZ2 != null) {
                        str2 = strLIZ2;
                    }
                    OscarInitLauncher.LIZ = str2;
                    return str2;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.os.OscarInitLauncher$doRealStart$2", "getMrId", "java/lang/Exception", ProfileManager.VERSION);
                LLog.LIZJ("OSCAR_OscarInitLauncher", "get build info failed=" + e, new Object[0]);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return str2;
    }

    @Override // X.InterfaceC857830XeE
    public final void getUserAccountName() throws ExecutionException, InterruptedException {
        MrInfo mrInfo;
        MrInfo.Data data;
        String strLJIIL = LJIIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mrId=");
        sb.append(strLJIIL);
        LLog.LIZJ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
        String author = null;
        if (!TextUtils.isEmpty(strLJIIL)) {
            ListenableFuture<MrInfo> mrInfo2 = ((Upload2CaseaiApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://bits.bytedance.net").useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class)).getMrInfo(strLJIIL, "Bearer 5a8a29735f5ec83af64ac67a617bd15d");
            if (mrInfo2 != null) {
                mrInfo = mrInfo2.get();
            } else {
                mrInfo = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mrInfo:");
            sb2.append(mrInfo);
            LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb2), new Object[0]);
            if (mrInfo != null && (data = mrInfo.getData()) != null) {
                author = data.getAuthor();
            }
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("author is ");
        sb3.append(author);
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb3), new Object[0]);
    }

    @Override // X.InterfaceC857830XeE
    public final void LJII() throws ExecutionException, InterruptedException {
        MrRecordResponse mrRecordResponse;
        Session session;
        Session session2;
        String error;
        String caseId;
        String version;
        MrCancelResponse mrCancelResponse;
        CaseInfo caseInfo;
        CaseVersion caseVersion;
        CaseInfo caseInfo2;
        CaseVersion caseVersion2;
        Session session3;
        try {
            String strLJIIL = LJIIL();
            if (TextUtils.isEmpty(strLJIIL)) {
                OscarInitLauncher.LIZ().post(new Runnable() { // from class: X.0iz0
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C823920WDr.LIZ("不是MR包，无法本地录制");
                    }
                });
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepareMrRecord mr_id=");
            sb.append(strLJIIL);
            LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
            Lazy lazy = OscarInitLauncher.LJII;
            String string = ((SharedPreferences) lazy.getValue()).getString("account_id", "");
            String string2 = ((SharedPreferences) lazy.getValue()).getString("anydoor_id", "");
            String string3 = ((SharedPreferences) lazy.getValue()).getString("libra_id", "");
            getUserAccountName();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("prepareMrRecord accountId:");
            sb2.append(string);
            sb2.append(", anyDoorId:");
            sb2.append(string2);
            sb2.append(", libraId:");
            sb2.append(string3);
            sb2.append(", owner:");
            sb2.append("linzhonglong");
            LLog.LIZJ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb2), new Object[0]);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("op", "record");
            linkedHashMap.put("data", MapsKt__MapsKt.mapOf(TuplesKt.to("device_id", LJJII()), TuplesKt.to("user", "linzhonglong"), TuplesKt.to("case_info", MapsKt__MapsKt.mapOf(TuplesKt.to("owner", "linzhonglong"), TuplesKt.to("platform", "Android"), TuplesKt.to("account_id", string), TuplesKt.to("anywhere_id", string2), TuplesKt.to("libra_id", string3)))));
            String strLIZIZ = C857760Xe7.LIZIZ(linkedHashMap);
            RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), strLIZIZ);
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            C1258160ijj.LIZIZ.getClass();
            Upload2CaseaiApi upload2CaseaiApi = (Upload2CaseaiApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1258160ijj.LIZ).useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class);
            ListenableFuture<MrRecordResponse> listenableFutureCreateMRRecord = upload2CaseaiApi.createMRRecord(strLJIIL, requestBodyCreate);
            String error2 = null;
            if (listenableFutureCreateMRRecord != null) {
                mrRecordResponse = listenableFutureCreateMRRecord.get();
            } else {
                mrRecordResponse = null;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("prepareMrRecord:");
            sb3.append(strLJIIL);
            sb3.append(" body:");
            sb3.append(strLIZIZ);
            sb3.append(", response success:");
            sb3.append(mrRecordResponse);
            LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb3), new Object[0]);
            if (mrRecordResponse != null) {
                Data data = mrRecordResponse.getData();
                if (data != null && (session2 = data.getSession()) != null) {
                    if (Intrinsics.areEqual(session2.getSuccess(), Boolean.FALSE)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("该用例生成失败, meg:");
                        Data data2 = mrRecordResponse.getData();
                        if (data2 != null && (session3 = data2.getSession()) != null) {
                            error = session3.getError();
                        } else {
                            error = null;
                        }
                        sb4.append(error);
                        LLog.LIZJ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb4), new Object[0]);
                        Data data3 = mrRecordResponse.getData();
                        if (data3 != null && (caseInfo2 = data3.getCaseInfo()) != null && (caseVersion2 = caseInfo2.getCaseVersion()) != null) {
                            caseId = caseVersion2.getCaseId();
                        } else {
                            caseId = null;
                        }
                        Data data4 = mrRecordResponse.getData();
                        if (data4 != null && (caseInfo = data4.getCaseInfo()) != null && (caseVersion = caseInfo.getCaseVersion()) != null) {
                            version = caseVersion.getVersion();
                        } else {
                            version = null;
                        }
                        String strLJJII = LJJII();
                        getUserAccountName();
                        ListenableFuture<MrCancelResponse> listenableFutureCancelMrRecord = upload2CaseaiApi.cancelMrRecord(caseId, version, strLJJII, "linzhonglong");
                        if (listenableFutureCancelMrRecord != null) {
                            mrCancelResponse = listenableFutureCancelMrRecord.get();
                            if (mrCancelResponse != null && mrCancelResponse.getSuccess()) {
                                LLog.LIZIZ("OSCAR_OscarInitLauncher", "cancelMrRecord success!", new Object[0]);
                                return;
                            }
                        } else {
                            mrCancelResponse = null;
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("cancelMrRecord failed, ");
                        if (mrCancelResponse != null) {
                            error2 = mrCancelResponse.getError();
                        }
                        sb5.append(error2);
                        LLog.LIZJ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb5), new Object[0]);
                        return;
                    }
                    if (mrRecordResponse == null) {
                        return;
                    }
                }
                Data data5 = mrRecordResponse.getData();
                if (data5 != null && (session = data5.getSession()) != null && Intrinsics.areEqual(session.getSuccess(), Boolean.TRUE)) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("MR:");
                    sb6.append(strLJIIL);
                    sb6.append("录制成功");
                    LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb6), new Object[0]);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.os.OscarInitLauncher$doRealStart$2", "prepareMrRecord", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("prepareMrRecord failed: ");
            sb7.append(e);
            LLog.LIZJ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb7), new Object[0]);
        }
    }

    @Override // X.InterfaceC857830XeE
    public final void LJIILLIIL(final Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!EzPermission.isGranted(activity, "android.permission.CAMERA")) {
            final C1224420hrJ c1224420hrJ = new C1224420hrJ(activity);
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-camera_qrcode_scan_request_permission"));
            ezPermissionRequestBuilderWith.permissions("android.permission.CAMERA");
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0k8E
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    C0L19 c0l19;
                    Intrinsics.checkNotNullParameter(list, "<unused var>");
                    Intrinsics.checkNotNullParameter(list2, "<unused var>");
                    C1224420hrJ c1224420hrJ2 = c1224420hrJ;
                    TransmitHandler transmitHandler = c1224420hrJ2.LIZIZ;
                    if (transmitHandler != null) {
                        QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                    }
                    if (c1224420hrJ2.LIZJ && (c0l19 = c1224420hrJ2.LIZ) != null) {
                        c0l19.LIZJ();
                    }
                    c1224420hrJ2.LIZJ = false;
                    if (z) {
                        ScanQRCodeActivityV2.h4(1001, activity);
                        return;
                    }
                    C1268010izc c1268010izc = this;
                    Activity activity2 = activity;
                    c1268010izc.getClass();
                    DmtDialog.Builder builder = new DmtDialog.Builder(activity2);
                    builder.setMessage(R.string.__res_0x7f1166c3);
                    builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS552S0100000_28(activity2, 33));
                    builder.setPositiveButton(R.string.__res_0x7f111e64, new ACListenerS547S0100000_20(activity2, 9));
                    Dialog dialogShowDefaultDialog = builder.create().showDefaultDialog();
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogShowDefaultDialog, new ADListenerS712S0100000_28(activity2, 26));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogShowDefaultDialog);
                }
            });
            return;
        }
        ScanQRCodeActivityV2.h4(1001, activity);
    }

    @Override // X.InterfaceC857830XeE
    public final AppGraphResponse LJI(String str) throws ExecutionException, InterruptedException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uploadGraphData json: ");
        sb.append(str);
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
        AppGraphResponse appGraphResponse = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        C1258160ijj.LIZIZ.getClass();
        Upload2CaseaiApi upload2CaseaiApi = (Upload2CaseaiApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1258160ijj.LIZ).useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class);
        MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
        Intrinsics.checkNotNull(str);
        ListenableFuture<AppGraphResponse> listenableFutureUploadGraphData = upload2CaseaiApi.uploadGraphData(RequestBody.create(mediaType, str));
        if (listenableFutureUploadGraphData != null) {
            appGraphResponse = listenableFutureUploadGraphData.get();
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("uploadGraphData response success:");
        sb2.append(appGraphResponse);
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb2), new Object[0]);
        return appGraphResponse;
    }

    @Override // X.InterfaceC857830XeE
    public final AccountInfo getPersonalAccountList(String owner) throws ExecutionException, InterruptedException {
        AccountInfo accountInfo;
        Intrinsics.checkNotNullParameter(owner, "owner");
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        C1258160ijj.LIZIZ.getClass();
        ListenableFuture<AccountInfo> personalAccountList = ((Upload2CaseaiApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1258160ijj.LIZ).useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class)).getPersonalAccountList(owner);
        if (personalAccountList != null) {
            accountInfo = personalAccountList.get();
        } else {
            accountInfo = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getPersonalAccountList response success:");
        sb.append(accountInfo);
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
        return accountInfo;
    }

    @Override // X.InterfaceC857830XeE
    public final String LJIILIIL(File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            LLog.LIZIZ("OSCAR_OscarInitLauncher", "start report", new Object[0]);
            MultipartBody.Builder builder = new MultipartBody.Builder();
            builder.setType(MultipartBody.FORM);
            builder.addFormDataPart("uploadfile", file.getName(), RequestBody.create(MediaType.get("multipart/form-data"), file));
            MultipartBody multipartBodyBuild = builder.build();
            RequestContext requestContext = new RequestContext();
            requestContext.timeout_connect = 120000L;
            requestContext.timeout_read = 120000L;
            requestContext.timeout_write = 120000L;
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            C1258160ijj.LIZIZ.getClass();
            SsResponse<OscarInitLauncher.TosUrl> ssResponseExecute = ((Upload2CaseaiApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1258160ijj.LIZ).useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class)).upload2Tos(multipartBodyBuild, requestContext).execute();
            if (ssResponseExecute.isSuccessful()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tosUrl:");
                sb.append(ssResponseExecute.body().getData());
                LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
                return ssResponseExecute.body().getData();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("finish report:");
            sb2.append(ssResponseExecute.code());
            sb2.append(" msg:");
            sb2.append(ssResponseExecute.body());
            sb2.append('}');
            LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb2), new Object[0]);
            return "";
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.os.OscarInitLauncher$doRealStart$2", "reportFile2Tos", "java/lang/Exception", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("OSCAR_OscarInitLauncher", e, "", new Object[0]);
            return "";
        }
    }

    @Override // X.InterfaceC857830XeE
    public final void LJIJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mockAnyDoor id:");
        sb.append(str);
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
        if (((Boolean) OscarInitLauncher.LIZIZ.getValue()).booleanValue()) {
            IAnyDoorService anyDoorService = AnyDoorManager.INSTANCE.getAnyDoorService();
            if (!TextUtils.isEmpty(str)) {
                if (anyDoorService != null) {
                    LLog.LIZIZ("OSCAR_OscarInitLauncher", "prepare mockAnyDoorByCaseAI:" + str, new Object[0]);
                    try {
                        anyDoorService.LIZIZ();
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.os.osc1", "mocany1doobcas1ai", "java/lang/Exception", ProfileManager.VERSION);
                        LLog.LIZJ("OSCAR_OscarInitLauncher", "service mockByNodeID failed:" + e, new Object[0]);
                        return;
                    }
                }
                return;
            }
            try {
                LLog.LIZJ("OSCAR_OscarInitLauncher", "closeMockByNodeID", new Object[0]);
                if (anyDoorService != null) {
                    anyDoorService.LIZ();
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.os.osc1", "mocany1doobcas1ai", "java/lang/Exception", ProfileManager.VERSION);
                LLog.LIZJ("OSCAR_OscarInitLauncher", "service closeMockByNodeID failed:" + e2, new Object[0]);
            }
        }
    }

    @Override // X.InterfaceC857830XeE
    public final boolean LJJI(String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        try {
            LLog.LIZIZ("OSCAR_OscarInitLauncher", "start bind device", new Object[0]);
            RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), json);
            RequestContext requestContext = new RequestContext();
            requestContext.timeout_connect = 30000L;
            requestContext.timeout_read = 30000L;
            requestContext.timeout_write = 30000L;
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            C1258160ijj.LIZIZ.getClass();
            SsResponse<Object> ssResponseExecute = ((Upload2CaseaiApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1258160ijj.LIZ).useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class)).bindDevice(requestBodyCreate, requestContext).execute();
            LLog.LIZIZ("OSCAR_OscarInitLauncher", "finish bind device", new Object[0]);
            if (ssResponseExecute.isSuccessful()) {
                Object objBody = ssResponseExecute.body();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("response success:");
                sb.append(objBody);
                LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
                CmdManager cmdManager = CmdManager.LJJI;
                String did = AppLog.getDid();
                String did2 = AppLog.getDid();
                cmdManager.getClass();
                CmdManager.LJI(did, did2);
                return true;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Error Code:");
            sb2.append(ssResponseExecute.code());
            LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb2), new Object[0]);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.os.OscarInitLauncher$doRealStart$2", "bindDevice", "java/lang/Exception", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("OSCAR_OscarInitLauncher", e, "", new Object[0]);
            return false;
        }
    }

    @Override // X.InterfaceC857830XeE
    public final WebSocket LIZJ(String did, String udid) throws Exception {
        if (TextUtils.isEmpty(did) || TextUtils.isEmpty(udid) || StringsKt__StringsJVMKt.equals$default(did, "null", false, 2, null) || StringsKt__StringsJVMKt.equals$default(udid, "null", false, 2, null)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createSocket...");
        sb.append(did);
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
        OscarInitLauncher.LIZJ = true;
        C1268040izf c1268040izf = Upload2CaseaiApi.LIZ;
        Intrinsics.checkNotNull(udid);
        Intrinsics.checkNotNull(did);
        c1268040izf.getClass();
        Intrinsics.checkNotNullParameter(udid, "udid");
        Intrinsics.checkNotNullParameter(did, "did");
        try {
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            builder.readTimeout(120L, timeUnit);
            builder.writeTimeout(120L, timeUnit);
            builder.connectTimeout(120L, timeUnit);
            builder.pingInterval(10L, timeUnit);
            OkHttpClient okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build = GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
            Request.Builder builder2 = new Request.Builder();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("wss://caseai.bytedance.net/device?platform=Android&udid=");
            sb2.append(udid);
            sb2.append("&did=");
            sb2.append(did);
            builder2.url(StringBuilderCache.release(sb2));
            WebSocket webSocketNewWebSocket = okHttpClientCom_bytedance_oscar_channel_OscarOkhttpLancet_build.newWebSocket(builder2.build(), new WebSocketListener() { // from class: X.0Xez
                @Override // okhttp3.WebSocketListener
                public final void onMessage(WebSocket webSocket, ByteString byteString) {
                    LLog.LIZIZ("WebSocketListener", "onMessage bytes", new Object[0]);
                }

                @Override // okhttp3.WebSocketListener
                public final void onOpen(WebSocket webSocket, Response response) {
                    LLog.LIZIZ("WebSocketListener", "onOpen", new Object[0]);
                }

                @Override // okhttp3.WebSocketListener
                public final void onMessage(WebSocket webSocket, String str) throws InterruptedException {
                    CmdManager.LJJI.getClass();
                    CmdManager.LJII(str, true, false);
                }

                @Override // okhttp3.WebSocketListener
                public final void onClosed(WebSocket webSocket, int i, String str) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onClosed reason:");
                    sb3.append(str);
                    LLog.LIZIZ("WebSocketListener", StringBuilderCache.release(sb3), new Object[0]);
                }

                @Override // okhttp3.WebSocketListener
                public final void onClosing(WebSocket webSocket, int i, String str) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onClosing reason:");
                    sb3.append(str);
                    LLog.LIZIZ("WebSocketListener", StringBuilderCache.release(sb3), new Object[0]);
                    webSocket.close(i, null);
                }

                @Override // okhttp3.WebSocketListener
                public final void onFailure(WebSocket webSocket, Throwable th, Response response) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("socket onFailure: ");
                    sb3.append(th.getMessage());
                    LLog.LIZJ("WebSocketListener", StringBuilderCache.release(sb3), new Object[0]);
                    CmdManager.LJJI.getClass();
                    CmdManager.LJI(CmdManager.LJIIJJI().LJJII(), CmdManager.LJIIJJI().LJJIIJZLJL());
                }
            });
            Intrinsics.checkNotNullExpressionValue(webSocketNewWebSocket, "newWebSocket(...)");
            return webSocketNewWebSocket;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.os.upl35", "csoc", "java/lang/Exception", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("Upload2CaseaiApi", e, "", new Object[0]);
            throw e;
        }
    }

    @Override // X.InterfaceC857830XeE
    public final String LJ(String caseId, String caseVersion) {
        Intrinsics.checkNotNullParameter(caseId, "caseId");
        Intrinsics.checkNotNullParameter(caseVersion, "caseVersion");
        IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
        C1258160ijj.LIZIZ.getClass();
        SsResponse<CaseInfoModel> ssResponseExecute = ((Upload2CaseaiApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1258160ijj.LIZ).useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class)).getCaseInfo(caseId, caseVersion).execute();
        String anywhereNodeId = null;
        if (ssResponseExecute.isSuccessful()) {
            CaseInfoModel caseInfoModelBody = ssResponseExecute.body();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCaseInfo response success:");
            sb.append(caseInfoModelBody);
            LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
            CaseInfoModel.Data data = caseInfoModelBody.getData();
            if (data != null) {
                anywhereNodeId = data.getAnywhereNodeId();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("anywhereNodeId=");
            sb2.append(anywhereNodeId);
            LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb2), new Object[0]);
            return anywhereNodeId;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("getCaseInfo Error Code:");
        sb3.append(ssResponseExecute.code());
        sb3.append(", Message:");
        sb3.append(ssResponseExecute.message());
        LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb3), new Object[0]);
        return null;
    }

    @Override // X.InterfaceC857830XeE
    public final void LJIL(String str, String str2) {
        Set<String> abkeys = C449401iD.LIZ;
        Intrinsics.checkNotNullExpressionValue(abkeys, "abkeys");
        if (!abkeys.isEmpty()) {
            Upload2CaseaiApi upload2CaseaiApi = (Upload2CaseaiApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://rig.bytedance.net").useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class);
            HashMap map = new HashMap();
            map.put("aid", 1128);
            map.put("aos", "Android");
            map.put("flight_config", C857760Xe7.LIZIZ(abkeys));
            map.put("case_id", str);
            map.put("case_version", str2);
            map.put("version_name", versionName());
            MediaType mediaType = MediaType.parse("application/json; charset=utf-8");
            String strLIZIZ = C857760Xe7.LIZIZ(map);
            Intrinsics.checkNotNull(strLIZIZ);
            SsResponse<OscarInitLauncher.TosUrl> ssResponseExecute = upload2CaseaiApi.uploadAbKeys2CoCo(RequestBody.create(mediaType, strLIZIZ)).execute();
            if (ssResponseExecute.isSuccessful()) {
                OscarInitLauncher.TosUrl tosUrlBody = ssResponseExecute.body();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadAbKeys2CoCo response success:");
                sb.append(tosUrlBody);
                LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb), new Object[0]);
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getCaseInfo Error Code:");
            sb2.append(ssResponseExecute.code());
            sb2.append(", Message:");
            sb2.append(ssResponseExecute.message());
            LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb2), new Object[0]);
            return;
        }
        LLog.LIZIZ("OSCAR_OscarInitLauncher", "abkeys is empty", new Object[0]);
    }

    @Override // X.InterfaceC857830XeE
    public final boolean requestLoginInfo(String caseId, String version) {
        ServerCmdData data;
        ServerCmdData data2;
        ServerCmdData data3;
        Intrinsics.checkNotNullParameter(caseId, "caseId");
        Intrinsics.checkNotNullParameter(version, "version");
        try {
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            C1258160ijj.LIZIZ.getClass();
            SsResponse<GetAccountResponse> ssResponseExecute = ((Upload2CaseaiApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1258160ijj.LIZ).useOkHttp(true).retry(5).build().create(Upload2CaseaiApi.class)).requestLoginInfo(caseId, version).execute();
            LLog.LIZIZ("OSCAR_OscarInitLauncher", "requestLoginInfo response:" + ssResponseExecute.body(), new Object[0]);
            GetAccountData data4 = ssResponseExecute.body().getData();
            if (data4 != null) {
                String phone = data4.getPhone();
                String code = data4.getCode();
                String password = data4.getPassword();
                LLog.LIZIZ("OSCAR_OscarInitLauncher", "response phone:" + phone, new Object[0]);
                LLog.LIZIZ("OSCAR_OscarInitLauncher", "response code:" + code, new Object[0]);
                LLog.LIZIZ("OSCAR_OscarInitLauncher", "response password:" + password, new Object[0]);
                CmdManager cmdManager = CmdManager.LJJI;
                cmdManager.getClass();
                ServerCmd serverCmd = CmdManager.LIZIZ;
                if (serverCmd != null && (data3 = serverCmd.getData()) != null) {
                    data3.setPhone(phone);
                }
                cmdManager.getClass();
                ServerCmd serverCmd2 = CmdManager.LIZIZ;
                if (serverCmd2 != null && (data2 = serverCmd2.getData()) != null) {
                    data2.setCode(code);
                }
                cmdManager.getClass();
                ServerCmd serverCmd3 = CmdManager.LIZIZ;
                if (serverCmd3 != null && (data = serverCmd3.getData()) != null) {
                    data.setPassword(password);
                }
                return ssResponseExecute.isSuccessful();
            }
            LLog.LIZIZ("OSCAR_OscarInitLauncher", "requestLoginInfo data is null", new Object[0]);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.os.OscarInitLauncher$doRealStart$2", "requestLoginInfo", "java/lang/Exception", ProfileManager.VERSION);
            LLog.LIZJ("OSCAR_OscarInitLauncher", "requestLoginInfo failed:" + e, new Object[0]);
            return false;
        }
    }

    @Override // X.InterfaceC857830XeE
    public final void LJIIIZ(final String phone, final String phoneCode, final String password) {
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(phoneCode, "phoneCode");
        Intrinsics.checkNotNullParameter(password, "password");
        if (!TextUtils.isEmpty(password)) {
            LoginTasks.loginPassword(phone, password, new InterfaceC798620VEj() { // from class: X.0iyZ
                @Override // X.InterfaceC798620VEj
                public final void loginSuccess() {
                    LLog.LIZJ("DebugCrashLog", "quickLogin success", new Object[0]);
                    OscarInitLauncher.LJFF = 0;
                    OscarInitLauncher.LIZ().post(new Runnable() { // from class: X.0iyv
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C823920WDr.LIZ("登录成功");
                        }
                    });
                }

                @Override // X.InterfaceC798620VEj
                public final void loginFailed(int i, String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("quickLogin failed: code:");
                    sb.append(i);
                    sb.append(", msg:");
                    sb.append(str);
                    LLog.LIZJ("DebugCrashLog", StringBuilderCache.release(sb), new Object[0]);
                    int i2 = OscarInitLauncher.LJFF + 1;
                    OscarInitLauncher.LJFF = i2;
                    if (i2 == 10) {
                        return;
                    }
                    SystemClock.sleep(2000L);
                    this.LIZ.LJIIIZ(phone, phoneCode, password);
                }
            });
        } else {
            if (TextUtils.isEmpty(phoneCode)) {
                return;
            }
            LoginTasks.INSTANCE.quickLogin(phone, phoneCode, new InterfaceC798620VEj() { // from class: X.0iya
                @Override // X.InterfaceC798620VEj
                public final void loginSuccess() {
                    LLog.LIZJ("DebugCrashLog", "quickLogin success", new Object[0]);
                    OscarInitLauncher.LJFF = 0;
                    OscarInitLauncher.LIZ().post(new Runnable() { // from class: X.0iyw
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C823920WDr.LIZ("登录成功");
                        }
                    });
                }

                @Override // X.InterfaceC798620VEj
                public final void loginFailed(int i, String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("quickLogin failed: code:");
                    sb.append(i);
                    sb.append(", msg:");
                    sb.append(str);
                    LLog.LIZJ("DebugCrashLog", StringBuilderCache.release(sb), new Object[0]);
                    int i2 = OscarInitLauncher.LJFF + 1;
                    OscarInitLauncher.LJFF = i2;
                    if (i2 == 10) {
                        return;
                    }
                    SystemClock.sleep(2000L);
                    this.LIZ.LJIIIZ(phone, phoneCode, password);
                }
            });
        }
    }

    @Override // X.InterfaceC857830XeE
    public final boolean LJIJ(String json, String caseId, String caseVersion) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(caseId, "caseId");
        Intrinsics.checkNotNullParameter(caseVersion, "caseVersion");
        try {
            LLog.LIZIZ("OSCAR_OscarInitLauncher", "start upload gestureJson", new Object[0]);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("/api/case/case/");
            sb.append(caseId);
            sb.append('/');
            sb.append(caseVersion);
            sb.append("/op/uploadGestures");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("uploadGesture url:");
            sb2.append(strRelease);
            LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb2), new Object[0]);
            RequestBody requestBodyCreate = RequestBody.create(MediaType.parse("application/json; charset=utf-8"), json);
            RequestContext requestContext = new RequestContext();
            requestContext.timeout_connect = 30000L;
            requestContext.timeout_read = 30000L;
            requestContext.timeout_write = 30000L;
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            C1258160ijj.LIZIZ.getClass();
            SsResponse<Object> ssResponseExecute = ((Upload2CaseaiApi) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(C1258160ijj.LIZ).useOkHttp(true).retry(3).build().create(Upload2CaseaiApi.class)).uploadGestures(caseId, caseVersion, requestBodyCreate, requestContext).execute();
            LLog.LIZIZ("OSCAR_OscarInitLauncher", "finish upload gestureJson", new Object[0]);
            if (ssResponseExecute.isSuccessful()) {
                String string = ssResponseExecute.body().toString();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("response success:");
                sb3.append(string);
                LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb3), new Object[0]);
                return true;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Error Code:");
            sb4.append(ssResponseExecute.code());
            LLog.LIZIZ("OSCAR_OscarInitLauncher", StringBuilderCache.release(sb4), new Object[0]);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.os.OscarInitLauncher$doRealStart$2", "uploadGestureJson", "java/lang/Exception", ProfileManager.VERSION);
            LLog.LJIIIZ.getClass();
            LLog.LJFF("OSCAR_OscarInitLauncher", e, "", new Object[0]);
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC857830XeE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean saveAccountInfo(java.lang.String r12, java.lang.String r13, java.lang.String r14, java.lang.String r15, int r16) throws java.util.concurrent.ExecutionException, java.lang.InterruptedException {
        /*
            r11 = this;
            java.lang.String r10 = "phone"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r10)
            java.lang.String r1 = "password"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r1)
            java.lang.String r9 = "owner"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r9)
            java.lang.String r8 = "name"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r8)
            r4 = 0
            com.bytedance.ies.ugc.aweme.network.IRetrofitFactory r2 = com.bytedance.ies.ugc.aweme.network.RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(r4)
            X.0ijl r0 = X.C1258160ijj.LIZIZ
            r0.getClass()
            java.lang.String r0 = X.C1258160ijj.LIZ
            com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r2.createBuilder(r0)
            r6 = 1
            com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r0.useOkHttp(r6)
            r7 = 3
            com.bytedance.ies.ugc.aweme.network.IBuilder r0 = r0.retry(r7)
            com.bytedance.ies.ugc.aweme.network.IRetrofit r2 = r0.build()
            java.lang.Class<com.ss.android.ugc.aweme.oscar.Upload2CaseaiApi> r0 = com.ss.android.ugc.aweme.oscar.Upload2CaseaiApi.class
            java.lang.Object r2 = r2.create(r0)
            com.ss.android.ugc.aweme.oscar.Upload2CaseaiApi r2 = (com.ss.android.ugc.aweme.oscar.Upload2CaseaiApi) r2
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r5 = "op"
            java.lang.String r0 = "create"
            r3.put(r5, r0)
            r0 = 5
            kotlin.Pair[] r5 = new kotlin.Pair[r0]
            kotlin.Pair r0 = kotlin.TuplesKt.to(r10, r12)
            r5[r4] = r0
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r13)
            r5[r6] = r0
            r1 = 2
            kotlin.Pair r0 = kotlin.TuplesKt.to(r9, r14)
            r5[r1] = r0
            kotlin.Pair r0 = kotlin.TuplesKt.to(r8, r15)
            r5[r7] = r0
            java.lang.String r1 = "is_public"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r16)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r0)
            r0 = 4
            r5[r0] = r1
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r5)
            java.lang.String r0 = "data"
            r3.put(r0, r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "saveAccountInfo params:"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            java.lang.String r5 = "OSCAR_OscarInitLauncher"
            com.bytedance.oscar.logger.LLog.LIZIZ(r5, r1, r0)
            java.lang.String r0 = "application/json; charset=utf-8"
            okhttp3.MediaType r1 = okhttp3.MediaType.parse(r0)
            java.lang.String r0 = X.C857760Xe7.LIZIZ(r3)
            okhttp3.RequestBody r0 = okhttp3.RequestBody.create(r1, r0)
            com.google.common.util.concurrent.ListenableFuture r0 = r2.saveAccountInfo(r0)
            r3 = 0
            if (r0 == 0) goto Lc0
            java.lang.Object r2 = r0.get()
            com.bytedance.oscar.api.director.SaveAccountResponse r2 = (com.bytedance.oscar.api.director.SaveAccountResponse) r2
            if (r2 == 0) goto Lc1
            boolean r0 = r2.getSuccess()
            if (r0 != r6) goto Lc1
            java.lang.String r1 = "saveAccountInfo response success"
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.bytedance.oscar.logger.LLog.LIZIZ(r5, r1, r0)
        Lb9:
            if (r2 == 0) goto Lbf
            boolean r4 = r2.getSuccess()
        Lbf:
            return r4
        Lc0:
            r2 = r3
        Lc1:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "saveAccountInfo response failed:"
            r1.append(r0)
            if (r2 == 0) goto Ld0
            java.lang.String r3 = r2.getError()
        Ld0:
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object[] r0 = new java.lang.Object[r4]
            com.bytedance.oscar.logger.LLog.LIZJ(r5, r1, r0)
            X.0WNU r1 = com.ss.android.ugc.aweme.oscar.OscarInitLauncher.LIZ()
            X.0izd r0 = new X.0izd
            r0.<init>()
            r1.post(r0)
            goto Lb9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1268010izc.saveAccountInfo(java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):boolean");
    }
}
