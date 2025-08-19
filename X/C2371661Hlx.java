package X;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ability.IAVProcessService;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloadService;
import com.ss.android.ugc.aweme.shortvideo.reaction.download.DuetReactVideoDownloader;
import com.ss.android.ugc.aweme.shortvideo.view.AwemeProgressDialog;
import com.ss.android.ugc.aweme.story.api.model.LifeStory;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Hlx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2371661Hlx extends AbstractC2371731Hm4 {
    public final String LJFF;
    public String LJI;
    public String LJII;
    public float LJIIIIZZ;
    public final RunnableC2371571Hlo LJIIIZ;

    @Override // X.AbstractC2371731Hm4
    public final long LJII() {
        return 5242880L;
    }

    public final String LJIIJ() {
        String str = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        String str2 = this.LJII;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mImageName");
            str2 = null;
        }
        sb.append(str2);
        sb.append(".png");
        String path = new File(str, StringBuilderCache.release(sb)).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }

    public final void LJIIJJI(final boolean z) {
        Worker.postWorker(new Runnable() { // from class: X.1Hlz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str = null;
                if (z) {
                    Hive.INSTANCE.getClass();
                    IExternalService iExternalService = (IExternalService) Hive.LIZIZ(IExternalService.class);
                    if (iExternalService == null) {
                        this.LJIIIIZZ();
                        return;
                    }
                    IAVProcessService iAVProcessServiceProcessService = iExternalService.abilityService().processService();
                    String str2 = this.LJ;
                    if (str2 != null) {
                        str = str2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("mTempPath");
                    }
                    String strLJIIJ = this.LJIIJ();
                    final C2371661Hlx c2371661Hlx = this;
                    iAVProcessServiceProcessService.savePhoto(str, strLJIIJ, true, new IAVProcessService.IProcessCallback<Boolean>() { // from class: X.1Hm1
                        @Override // com.ss.android.ugc.aweme.services.external.ability.IAVProcessService.IProcessCallback
                        public final void finish(Boolean bool) {
                            if (bool.booleanValue()) {
                                final C2371661Hlx c2371661Hlx2 = c2371661Hlx;
                                Worker.postMain(new Runnable() { // from class: X.1Hm6
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws FileNotFoundException {
                                        c2371661Hlx2.LIZJ();
                                        c2371661Hlx2.LJ().onSuccess();
                                        DmtToast.makePositiveToast(c2371661Hlx2.LIZ, "保存成功，请到系统相册查看").show();
                                        String path = c2371661Hlx2.LJIIJ();
                                        Intrinsics.checkNotNullParameter(path, "path");
                                        if (!TextUtils.isEmpty(path)) {
                                            AbstractC2371731Hm4.LJIIIZ(new File(path));
                                        }
                                        c2371661Hlx2.getClass();
                                        if (Build.VERSION.SDK_INT >= 29) {
                                            C2371661Hlx c2371661Hlx3 = c2371661Hlx2;
                                            Context context = AppContextManager.INSTANCE.getApplicationContext();
                                            String name = c2371661Hlx2.LJII;
                                            if (name == null) {
                                                Intrinsics.throwUninitializedPropertyAccessException("mImageName");
                                                name = null;
                                            }
                                            c2371661Hlx3.getClass();
                                            Intrinsics.checkNotNullParameter(context, "context");
                                            Intrinsics.checkNotNullParameter(name, "name");
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            ContentValues contentValues = new ContentValues();
                                            contentValues.put("_display_name", name);
                                            contentValues.put("datetaken", String.valueOf(jCurrentTimeMillis));
                                            contentValues.put("mime_type", "image/jpeg");
                                            contentValues.put("relative_path", Environment.DIRECTORY_DCIM);
                                            String strValueOf = String.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(context.getContentResolver(), MediaStore.Images.Media.getContentUri("external"), contentValues));
                                            C2371661Hlx c2371661Hlx4 = c2371661Hlx2;
                                            AbstractC2371731Hm4.LIZIZ(c2371661Hlx4.LIZ, c2371661Hlx4.LJIIJ(), strValueOf);
                                        }
                                    }
                                });
                            } else {
                                c2371661Hlx.LJIIIIZZ();
                            }
                            String str3 = c2371661Hlx.LJ;
                            if (str3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mTempPath");
                                str3 = null;
                            }
                            FileHelper.LJIJJ(str3);
                        }
                    });
                    return;
                }
                final C2371661Hlx c2371661Hlx2 = this;
                Worker.postMain(new Runnable() { // from class: X.1Hm8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c2371661Hlx2.LIZJ();
                        String path = c2371661Hlx2.LJIIJ();
                        Intrinsics.checkNotNullParameter(path, "path");
                        if (!TextUtils.isEmpty(path)) {
                            AbstractC2371731Hm4.LJIIIZ(new File(path));
                        }
                        c2371661Hlx2.LJ().onSuccess();
                        DmtToast.makePositiveToast(c2371661Hlx2.LIZ, "保存成功，请到系统相册查看").show();
                    }
                });
                String str3 = this.LJ;
                if (str3 != null) {
                    str = str3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("mTempPath");
                }
                FileHelper.LJIJJ(str);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Hlo] */
    public C2371661Hlx(Context context) {
        String absolutePath;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "StoryImageDownloadHelper_<init>_mHandler");
        this.LJIIIZ = new Runnable() { // from class: X.1Hlo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int i;
                try {
                    if (this.a.LJFF() != null) {
                        AwemeProgressDialog awemeProgressDialogLJFF = this.a.LJFF();
                        float f = this.a.LJIIIIZZ;
                        if (f >= 100.0f) {
                            i = 100;
                        } else {
                            i = (int) f;
                        }
                        awemeProgressDialogLJFF.setProgress(i);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.dow.StoryImageDownloadHelper$mProgressRunnable$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        };
        if (Build.VERSION.SDK_INT >= 29) {
            StringBuilder sb = StringBuilderCache.get();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, Environment.DIRECTORY_DCIM);
            sb.append((fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir == null || (absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getAbsolutePath()) == null) ? "" : absolutePath);
            sb.append(File.separator);
            this.LJFF = StringBuilderCache.release(sb);
            return;
        }
        String strLIZ = C483580Ir3.LIZ(context);
        Intrinsics.checkNotNullExpressionValue(strLIZ, "getSystemCameraDir(...)");
        this.LJFF = strLIZ;
    }

    @Override // X.AbstractC2371731Hm4
    public final void LIZLLL(LifeStory story, C085Q listener) {
        Intrinsics.checkNotNullParameter(story, "story");
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LIZLLL(story, listener);
        C2320431FlW c2320431FlWLIZ = Hive.INSTANCE.loadService(IExternalService.class).LIZ();
        c2320431FlWLIZ.addOnSuccess(new ServiceLoadSuccessCallback() { // from class: X.1Hm3
            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.ServiceLoadSuccessCallback
            public final void onSuccess(Object obj, String str) {
                IExternalService iExternalService = (IExternalService) obj;
                C2371661Hlx c2371661Hlx = this.LIZ;
                LifeStory story2 = c2371661Hlx.LJI();
                Intrinsics.checkNotNullParameter(story2, "story");
                if (story2.getImageInfo() != null && story2.getImageInfo().getLabelLarge() != null) {
                    if (!NetworkUtils.isNetworkAvailable(c2371661Hlx.LIZ)) {
                        DmtToast.makeNegativeToast(c2371661Hlx.LIZ, R.string.__res_0x7f118666, 1).show();
                    } else if (c2371661Hlx.LIZ()) {
                        String strShareDir = iExternalService.configService().cacheConfig().shareDir();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(strShareDir);
                        sb.append("image/");
                        String strRelease = StringBuilderCache.release(sb);
                        UrlModel labelLarge = this.LIZ.LJI().getImageInfo().getLabelLarge();
                        Intrinsics.checkNotNull(labelLarge);
                        if (labelLarge.getUrlList() != null) {
                            List<String> urlList = labelLarge.getUrlList();
                            Intrinsics.checkNotNull(urlList);
                            if (!urlList.isEmpty()) {
                                C2371661Hlx c2371661Hlx2 = this.LIZ;
                                List<String> urlList2 = labelLarge.getUrlList();
                                Intrinsics.checkNotNull(urlList2);
                                String str2 = urlList2.get(0);
                                Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                                String str3 = str2;
                                c2371661Hlx2.getClass();
                                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                                c2371661Hlx2.LJI = str3;
                                C2371661Hlx c2371661Hlx3 = this.LIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                String str4 = this.LIZ.LJI;
                                String str5 = null;
                                if (str4 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mUrl");
                                    str4 = null;
                                }
                                sb2.append(str4);
                                sb2.append(System.currentTimeMillis());
                                String strMd5Hex = DigestUtils.md5Hex(StringBuilderCache.release(sb2));
                                Intrinsics.checkNotNullExpressionValue(strMd5Hex, "md5Hex(...)");
                                c2371661Hlx3.getClass();
                                c2371661Hlx3.LJII = strMd5Hex;
                                String strLJIIJ = this.LIZ.LJIIJ();
                                C2371661Hlx c2371661Hlx4 = this.LIZ;
                                Context context = c2371661Hlx4.LIZ;
                                AwemeProgressDialog awemeProgressDialogShow = AwemeProgressDialog.show(context, context.getResources().getString(R.string.__res_0x7f118654));
                                Intrinsics.checkNotNullExpressionValue(awemeProgressDialogShow, "show(...)");
                                c2371661Hlx4.LIZLLL = awemeProgressDialogShow;
                                this.LIZ.LJFF().setIndeterminate(false);
                                this.LIZ.LJFF().setProgress(0);
                                C2371661Hlx c2371661Hlx5 = this.LIZ;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append(strRelease);
                                String str6 = this.LIZ.LJII;
                                if (str6 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mImageName");
                                    str6 = null;
                                }
                                sb3.append(str6);
                                sb3.append(".temp");
                                String strRelease2 = StringBuilderCache.release(sb3);
                                c2371661Hlx5.getClass();
                                Intrinsics.checkNotNullParameter(strRelease2, "<set-?>");
                                c2371661Hlx5.LJ = strRelease2;
                                if (FileHelper.LIZ(strLJIIJ)) {
                                    this.LIZ.LJIIJJI(false);
                                    return;
                                }
                                final C2371661Hlx c2371661Hlx6 = this.LIZ;
                                c2371661Hlx6.LJI();
                                StringBuilder sb4 = StringBuilderCache.get();
                                String str7 = this.LIZ.LJII;
                                if (str7 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("mImageName");
                                    str7 = null;
                                }
                                sb4.append(str7);
                                sb4.append(".temp");
                                String strRelease3 = StringBuilderCache.release(sb4);
                                DuetReactVideoDownloadService duetReactVideoDownloadServiceLJ = DuetReactVideoDownloader.LJ();
                                if (duetReactVideoDownloadServiceLJ == null) {
                                    return;
                                }
                                String str8 = c2371661Hlx6.LJI;
                                if (str8 != null) {
                                    str5 = str8;
                                } else {
                                    Intrinsics.throwUninitializedPropertyAccessException("mUrl");
                                }
                                duetReactVideoDownloadServiceLJ.LIZJ(str5, strRelease, strRelease3, new InterfaceC2259561DPj() { // from class: X.1Hlu
                                    @Override // X.InterfaceC2259561DPj
                                    public final String getFrom() {
                                        return "story";
                                    }

                                    @Override // X.InterfaceC2259561DPj
                                    public final void onStart() {
                                    }

                                    @Override // X.InterfaceC2259561DPj
                                    public final void LIZIZ(Exception exc, Integer num, String str9) {
                                        c2371661Hlx6.LJIIIIZZ();
                                    }

                                    @Override // X.InterfaceC2259561DPj
                                    public final void onProgress(int i, long j, long j2) {
                                        C2371661Hlx c2371661Hlx7 = c2371661Hlx6;
                                        if (c2371661Hlx7.LIZ != null) {
                                            c2371661Hlx7.LJIIIIZZ = i;
                                            Worker.postMain(c2371661Hlx7.LJIIIZ);
                                        }
                                    }

                                    @Override // X.InterfaceC2259561DPj
                                    public final void LIZJ(String url, int i, Aweme aweme, String fullFilePath) {
                                        Intrinsics.checkNotNullParameter(url, "url");
                                        Intrinsics.checkNotNullParameter(fullFilePath, "fullFilePath");
                                        C2371661Hlx c2371661Hlx7 = c2371661Hlx6;
                                        c2371661Hlx7.getClass();
                                        if (fullFilePath.length() <= 0) {
                                            c2371661Hlx7.LJIIIIZZ();
                                        } else {
                                            c2371661Hlx7.LJIIJJI(true);
                                        }
                                    }
                                }, null);
                                return;
                            }
                        }
                        this.LIZ.LJIIIIZZ();
                        return;
                    }
                }
                this.LIZ.LJ().onFail();
            }
        });
        c2320431FlWLIZ.requireByUser("StoryImageDownloadHelper.download");
    }
}
