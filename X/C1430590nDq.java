package X;

import X.C0WW3;
import X.C1430590nDq;
import X.C21244117y8;
import X.InterfaceC1774330wAG;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.view.View;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.dialog.HighlightPermissionDialog;
import com.bytedance.android.live.browser.jsbridge.newmethods.LiveSaveHighlightVideoResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.loading.UIProgressDialog;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.DigestUtil;
import com.google.gson.annotations.SerializedName;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS31S2100000_6;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nDq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430590nDq extends AbstractC1411440mix<C1430600nDr, LiveSaveHighlightVideoResultModel> {
    public final TokenCert a = TokenCert.Companion.with("bpea-live_saveHighlightVideoMethod_jsb_storage_permission");

    public static String LJIIL(Uri uri) {
        String string = uri.toString();
        Intrinsics.checkNotNull(string);
        String strSubstring = string.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) string, '/', 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, final CallContext context) throws Throwable {
        final boolean z;
        final String strRelease;
        final Activity activity;
        C1430600nDr params = (C1430600nDr) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final String strLIZJ = params.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        final String strLIZLLL = params.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        final String strLIZIZ = params.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        Integer numLIZ = params.LIZ();
        if (numLIZ != null && numLIZ.intValue() == 0) {
            z = false;
        } else {
            z = true;
        }
        if (Intrinsics.areEqual(strLIZJ, "")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check params fail, with url ");
            sb.append(strLIZJ);
            sb.append(", with vid ");
            sb.append(strLIZLLL);
            LJIIJJI(this, null, "OtherError", StringBuilderCache.release(sb), null, 8);
            return;
        }
        if (Intrinsics.areEqual(strLIZLLL, "")) {
            StringBuilder sb2 = StringBuilderCache.get();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("highlight");
            sb3.append(strLIZJ);
            byte[] bytes = StringBuilderCache.release(sb3).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            sb2.append(DigestUtil.md5Hex(bytes));
            sb2.append(".mp4");
            strRelease = StringBuilderCache.release(sb2);
            ALogger.w("JSB_SaveHighlightVideo", "vid is null, use url as filename");
        } else {
            StringBuilder sb4 = StringBuilderCache.get();
            byte[] bytes2 = strLIZLLL.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            sb4.append(DigestUtil.md5Hex(bytes2));
            sb4.append(".mp4");
            strRelease = StringBuilderCache.release(sb4);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Context context2 = context.getContext();
            if ((context2 instanceof Activity) && (activity = (Activity) context2) != null) {
                final List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"});
                if (!C197309121o.LIZLLL(activity, listListOf)) {
                    final Function1<List<? extends String>, Unit> function1 = new Function1<List<? extends String>, Unit>() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.SaveHighlightVideoMethod$invoke$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) throws Throwable {
                            List<? extends String> it = list;
                            Intrinsics.checkNotNullParameter(it, "it");
                            C1430590nDq c1430590nDq = this.this$0;
                            String str = strRelease;
                            Context context3 = context.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                            c1430590nDq.LJIIIIZZ(context3, str, strLIZJ, strLIZIZ, strLIZLLL, z);
                            ALogger.i("JSB_SaveHighlightVideo", "user granted permission");
                            return Unit.INSTANCE;
                        }
                    };
                    final ALambdaS31S2100000_6 aLambdaS31S2100000_6 = new ALambdaS31S2100000_6(this, strLIZIZ, strLIZLLL, 0);
                    ALogger.i("JSB_SaveHighlightVideo", "show permission dialog");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new HighlightPermissionDialog(activity, new Function0<Unit>() { // from class: com.bytedance.android.live.browser.jsbridge.newmethods.SaveHighlightVideoMethod$showPermissionDialog$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            Activity activity2 = activity;
                            SettingKey<Boolean> settingKey = C0WW3.LIZ;
                            C21244117y8 c21244117y8 = new C21244117y8(activity2);
                            final Function1<List<String>, Unit> function12 = function1;
                            final Function1<List<String>, Unit> function13 = aLambdaS31S2100000_6;
                            c21244117y8.LIZ(new InterfaceC1774330wAG() { // from class: X.0704
                                @Override // X.InterfaceC1774330wAG
                                public final void LIZ(String... permissions) {
                                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                                    function13.invoke(ArraysKt___ArraysKt.toList(permissions));
                                }

                                @Override // X.InterfaceC1774330wAG
                                public final void LIZJ(String... permissions) {
                                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                                    function12.invoke(ArraysKt___ArraysKt.toList(permissions));
                                }
                            }, this.a, listListOf);
                            return Unit.INSTANCE;
                        }
                    }, new ALambdaS832S0100000_1(aLambdaS31S2100000_6, (Function1<? super Boolean, Unit>) 12)));
                    return;
                }
            } else {
                LJIIJJI(this, null, "OtherError", "check permission fail, activity is null", null, 8);
                return;
            }
        }
        Context context3 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        LJIIIIZZ(context3, strRelease, strLIZJ, strLIZIZ, strLIZLLL, z);
        ALogger.i("JSB_SaveHighlightVideo", "no need to request permission");
    }

    public static void LJIIJ(Integer num, String str, String str2, String str3) {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", str), TuplesKt.to("item_id", str2), TuplesKt.to("download_status", str3));
        if (num != null) {
            mapMutableMapOf.put("error_code", num.toString());
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_material_download_status", mapMutableMapOf, new Object[0]);
    }

    public final void LJIIIZ(final Context context, final String str, final String str2, final String str3, final String str4) {
        final UIProgressDialog uIProgressDialogShow = UIProgressDialog.show(context, "导入中");
        uIProgressDialogShow.setCloseViewVisible(true);
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C1621630sBy.LJI());
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null) {
            LJIIJJI(this, null, "OtherError", "download fail, savePath is null", null, 8);
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
        downloadTaskWith.url(str2);
        downloadTaskWith.monitorScene("live_jsb_save_highlight_video");
        downloadTaskWith.name(str);
        downloadTaskWith.savePath(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath());
        downloadTaskWith.retryCount(3);
        downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0nRQ
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onProgress(DownloadInfo downloadInfo) {
                int curBytes;
                super.onProgress(downloadInfo);
                if (downloadInfo == null) {
                    return;
                }
                if (downloadInfo.getTotalBytes() <= 0) {
                    curBytes = 0;
                } else {
                    curBytes = (int) ((downloadInfo.getCurBytes() / downloadInfo.getTotalBytes()) * 100);
                }
                uIProgressDialogShow.setProgress(curBytes);
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(final DownloadInfo entity) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                super.onSuccessed(entity);
                booleanRef.element = true;
                final String targetFilePath = entity.getTargetFilePath();
                try {
                    C1430590nDq c1430590nDq = this;
                    String str5 = str;
                    c1430590nDq.getClass();
                    final Uri uriLIZJ = BdMediaFileSystem.LIZJ(C1621630sBy.LJI(), str5);
                    if (uriLIZJ == null) {
                        C1430590nDq.LJIIJJI(this, null, "OtherError", "download fail, createMediaUri get null", null, 8);
                        return;
                    }
                    final ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uriLIZJ, "w");
                    if (parcelFileDescriptorOpenFileDescriptor == null) {
                        C1430590nDq.LJIIJJI(this, null, "OtherError", "download fail, file descriptor is null", null, 8);
                        return;
                    }
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final C1430590nDq c1430590nDq2 = this;
                    final UIProgressDialog uIProgressDialog = uIProgressDialogShow;
                    final String str6 = str2;
                    final String str7 = str3;
                    final String str8 = str4;
                    normalExecutor.submit(new Runnable() { // from class: X.0nRR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(targetFilePath);
                                FileOutputStream fileOutputStream = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("copy from ");
                                sb.append(fileInputStream);
                                sb.append(" to ");
                                sb.append(fileOutputStream);
                                ALogger.i("JSB_SaveHighlightVideo", StringBuilderCache.release(sb));
                                FileUtils.fileChannelCopy(fileInputStream, fileOutputStream);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(entity.getTargetFilePath()));
                                C1430590nDq c1430590nDq3 = c1430590nDq2;
                                UIProgressDialog uIProgressDialog2 = uIProgressDialog;
                                c1430590nDq3.getClass();
                                MainThreadPostUtils.LJ(new RunnableC1439040nRT(uIProgressDialog2));
                                C1430590nDq c1430590nDq4 = c1430590nDq2;
                                Uri uri = uriLIZJ;
                                c1430590nDq4.getClass();
                                String strLJIIL = C1430590nDq.LJIIL(uri);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("copy complete, with url ");
                                sb2.append(str6);
                                C1430590nDq.LJIIJJI(c1430590nDq4, strLJIIL, "Success", null, StringBuilderCache.release(sb2), 4);
                                C1430590nDq c1430590nDq5 = c1430590nDq2;
                                String str9 = str7;
                                String str10 = str8;
                                c1430590nDq5.getClass();
                                C1430590nDq.LJIIJ(null, str9, str10, "success");
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.SaveHighlightVideoMethod$realDownloadVideo$taskId$1$onSuccessed$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                C1430590nDq c1430590nDq6 = c1430590nDq2;
                                UIProgressDialog uIProgressDialog3 = uIProgressDialog;
                                c1430590nDq6.getClass();
                                MainThreadPostUtils.LJ(new RunnableC1439040nRT(uIProgressDialog3));
                                C1430590nDq c1430590nDq7 = c1430590nDq2;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("inner catch, copy fail, exception:");
                                sb3.append(th.getMessage());
                                C1430590nDq.LJIIJJI(c1430590nDq7, null, "DownLoadFail", StringBuilderCache.release(sb3), null, 8);
                            }
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.SaveHighlightVideoMethod$realDownloadVideo$taskId$1", "osuc3", "java/lang/Throwable", ProfileManager.VERSION);
                    C1430590nDq c1430590nDq3 = this;
                    UIProgressDialog uIProgressDialog2 = uIProgressDialogShow;
                    c1430590nDq3.getClass();
                    MainThreadPostUtils.LJ(new RunnableC1439040nRT(uIProgressDialog2));
                    C1430590nDq c1430590nDq4 = this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("outer catch, copy fail, exception:");
                    sb.append(th.getMessage());
                    C1430590nDq.LJIIJJI(c1430590nDq4, null, "DownLoadFail", StringBuilderCache.release(sb), null, 8);
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo entity, BaseException e) {
                Intrinsics.checkNotNullParameter(entity, "entity");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onFailed(entity, e);
                C1430590nDq c1430590nDq = this;
                UIProgressDialog uIProgressDialog = uIProgressDialogShow;
                c1430590nDq.getClass();
                MainThreadPostUtils.LJ(new RunnableC1439040nRT(uIProgressDialog));
                C1430590nDq c1430590nDq2 = this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("download failed, with url ");
                sb.append(str2);
                C1430590nDq.LJIIJJI(c1430590nDq2, null, "DownLoadFail", StringBuilderCache.release(sb), null, 8);
                C1430590nDq c1430590nDq3 = this;
                String str5 = str3;
                String str6 = str4;
                c1430590nDq3.getClass();
                C1430590nDq.LJIIJ(1, str5, str6, "fail");
            }
        });
        final int iDownload = downloadTaskWith.download();
        uIProgressDialogShow.setCloseViewClickListener(new View.OnClickListener() { // from class: X.0BN0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0BN0.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0BN0 c0bn0, View view) {
                String simpleName;
                if (!booleanRef.element) {
                    Downloader.getInstance(context).cancel(iDownload, true);
                    C1430590nDq c1430590nDq = this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("user cancel download, with url ");
                    sb.append(str2);
                    C1430590nDq.LJIIJJI(c1430590nDq, null, "CancelDownload", null, StringBuilderCache.release(sb), 4);
                    C1430590nDq c1430590nDq2 = this;
                    String str5 = str3;
                    String str6 = str4;
                    c1430590nDq2.getClass();
                    C1430590nDq.LJIIJ(2, str5, str6, "fail");
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(c0bn0.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.j.new.SaveHighlightVideoMethod$realDownloadVideo$1", "com_bytedance_android_live_browser_jsbridge_newmethods_SaveHighlightVideoMethod$realDownloadVideo$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0nDs] */
    public static void LJIIJJI(C1430590nDq c1430590nDq, String str, String str2, String str3, String str4, int i) {
        LiveSaveHighlightVideoResultModel.Code code;
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        c1430590nDq.getClass();
        LiveSaveHighlightVideoResultModel liveSaveHighlightVideoResultModel = new LiveSaveHighlightVideoResultModel();
        boolean z = false;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            code = LiveSaveHighlightVideoResultModel.Code.Success;
        } else {
            code = LiveSaveHighlightVideoResultModel.Code.Failed;
        }
        liveSaveHighlightVideoResultModel.LIZ(code);
        liveSaveHighlightVideoResultModel.LIZJ(str2);
        ?? r1 = new Object() { // from class: X.0nDs

            @SerializedName("success")
            public Boolean LIZ;

            @SerializedName("localVideoId")
            public String LIZIZ;

            public final void LIZ(String str5) {
                this.LIZIZ = str5;
            }

            public final void LIZIZ(Boolean bool) {
                this.LIZ = bool;
            }
        };
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            z = true;
        }
        r1.LIZIZ(Boolean.valueOf(!z));
        r1.LIZ(str);
        liveSaveHighlightVideoResultModel.LIZIZ(r1);
        c1430590nDq.finishWithResult(liveSaveHighlightVideoResultModel);
        if (str3 != null) {
            ALogger.w("JSB_SaveHighlightVideo", str3);
        }
        if (str4 != null) {
            ALogger.i("JSB_SaveHighlightVideo", str4);
        }
    }

    public final void LJIIIIZZ(Context context, String str, String str2, String str3, String str4, boolean z) throws Throwable {
        if (z) {
            Uri uriLJIIIIZZ = BdMediaFileSystem.LJIIIIZZ(C1621630sBy.LJI(), str);
            if (uriLJIIIIZZ != null) {
                String strLJIIL = LJIIL(uriLJIIIIZZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("file already downloaded(at ");
                sb.append(str);
                sb.append("), callback success");
                LJIIJJI(this, strLJIIL, "Success", null, StringBuilderCache.release(sb), 4);
                LJIIJ(null, str3, str4, "success");
                return;
            }
            LJIIIZ(context, str, str2, str3, str4);
            return;
        }
        LJIIIZ(context, str, str2, str3, str4);
    }
}
