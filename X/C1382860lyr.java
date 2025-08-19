package X;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCheck;
import com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameCommonHelper;
import com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadFileManager$fetchZipFilePath$2$1;
import com.ss.android.ugc.aweme.shortvideo.recommend.RecommendFrameUploadServiceImpl;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderListener;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0lyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1382860lyr {
    public String LIZ;
    public boolean LIZIZ;
    public UploadSettingConfig LIZJ;
    public final Keva LIZLLL = Keva.getRepo("RECOMMEND_FRAME_UPLOAD_KEVA");
    public volatile UploadAuthKeyConfig LJ;

    public final void LIZIZ() {
        String uid;
        Object objFromJson;
        if (this.LJ == null) {
            Keva keva = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RECOMMEND_FRAME_UPLOAD_AUTH_KEY_CONFIG");
            User curUser = AccountProxyService.userService().getCurUser();
            if (curUser == null || (uid = curUser.getUid()) == null) {
                uid = "";
            }
            sb.append(uid);
            String string = keva.getString(StringBuilderCache.release(sb), "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Gson gson = C2268221DjV.LIZ().LJJLIIIJLJLI().getGson();
            if (string.length() != 0) {
                try {
                    objFromJson = gson.fromJson(string, UploadAuthKeyConfig.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rec2.rec46", "res7", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                objFromJson = null;
            }
            this.LJ = (UploadAuthKeyConfig) objFromJson;
        }
    }

    public final void LJ(UploadAuthKeyConfig uploadAuthKeyConfig) {
        String uid;
        this.LJ = uploadAuthKeyConfig;
        String json = GsonProtectorUtils.toJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), uploadAuthKeyConfig);
        Keva keva = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RECOMMEND_FRAME_UPLOAD_AUTH_KEY_CONFIG");
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser == null || (uid = curUser.getUid()) == null) {
            uid = "";
        }
        sb.append(uid);
        keva.storeString(StringBuilderCache.release(sb), json);
    }

    public final C0LS5 LIZJ(UploadAuthKeyConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        UploadSettingConfig uploadSettingConfig = new UploadSettingConfig();
        UploadSettingConfig uploadSettingConfig2 = config.b;
        uploadSettingConfig.h = uploadSettingConfig2.h;
        uploadSettingConfig.i = uploadSettingConfig2.i;
        uploadSettingConfig.j = uploadSettingConfig2.j;
        uploadSettingConfig.l = uploadSettingConfig2.l;
        uploadSettingConfig.g = uploadSettingConfig2.g;
        uploadSettingConfig.k = uploadSettingConfig2.k;
        uploadSettingConfig.f = uploadSettingConfig2.f;
        uploadSettingConfig.b = uploadSettingConfig2.b;
        uploadSettingConfig.e = uploadSettingConfig2.e;
        uploadSettingConfig.f12361m = uploadSettingConfig2.f12361m;
        uploadSettingConfig.o = uploadSettingConfig2.o;
        uploadSettingConfig.c = uploadSettingConfig2.c;
        uploadSettingConfig.a = uploadSettingConfig2.a;
        uploadSettingConfig.d = uploadSettingConfig2.d;
        uploadSettingConfig.p = uploadSettingConfig2.p;
        uploadSettingConfig.n = uploadSettingConfig2.n;
        this.LIZJ = uploadSettingConfig;
        return new C0LS5(GsonProtectorUtils.toJson(new Gson(), config), null, 2);
    }

    public final Object LIZLLL(Continuation<? super C0LS5> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>(0);
        linkedHashMap.put("purpose", "AI");
        Futures.addCallback(((RecommendFrameUploadServiceImpl.UploadService) CreativeNetworkFactory.LIZ(CreativeNetworkFactory.LIZJ(), RecommendFrameUploadServiceImpl.UploadService.class, 1310, null)).getUploadAuthKeyConfig(linkedHashMap), new FutureCallback<UploadAuthKeyConfig>() { // from class: X.0lyq
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(UploadAuthKeyConfig uploadAuthKeyConfig) {
                UploadAuthKeyConfig uploadAuthKeyConfig2 = uploadAuthKeyConfig;
                this.LIZ.getClass();
                if (uploadAuthKeyConfig2 != null) {
                    uploadAuthKeyConfig2.g = System.currentTimeMillis();
                    this.LIZ.LJ(uploadAuthKeyConfig2);
                    CancellableContinuation<C0LS5> cancellableContinuation = cancellableContinuationImpl;
                    C0LS5 c0ls5LIZJ = this.LIZ.LIZJ(uploadAuthKeyConfig2);
                    Result.m1866constructorimpl(c0ls5LIZJ);
                    cancellableContinuation.resumeWith(c0ls5LIZJ);
                    return;
                }
                CancellableContinuation<C0LS5> cancellableContinuation2 = cancellableContinuationImpl;
                C0LS5 c0ls5 = new C0LS5(null, "not is upload authkey config", 1);
                Result.m1866constructorimpl(c0ls5);
                cancellableContinuation2.resumeWith(c0ls5);
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                C1382860lyr c1382860lyr = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("realRequestAuthKey onError ");
                sb.append(t2.getMessage());
                StringBuilderCache.release(sb);
                c1382860lyr.getClass();
                this.LIZ.LIZIZ();
                UploadAuthKeyConfig uploadAuthKeyConfig = this.LIZ.LJ;
                if (uploadAuthKeyConfig != null) {
                    this.LIZ.LJ(uploadAuthKeyConfig);
                    CancellableContinuation<C0LS5> cancellableContinuation = cancellableContinuationImpl;
                    C0LS5 c0ls5LIZJ = this.LIZ.LIZJ(uploadAuthKeyConfig);
                    Result.m1866constructorimpl(c0ls5LIZJ);
                    cancellableContinuation.resumeWith(c0ls5LIZJ);
                    return;
                }
                CancellableContinuation<C0LS5> cancellableContinuation2 = cancellableContinuationImpl;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error msg:");
                sb2.append(Log.getStackTraceString(t2));
                C0LS5 c0ls5 = new C0LS5(null, StringBuilderCache.release(sb2), 1);
                Result.m1866constructorimpl(c0ls5);
                cancellableContinuation2.resumeWith(c0ls5);
            }
        }, MoreExecutors.directExecutor());
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object LJFF(Continuation<? super C0LS5> continuation) {
        Long lBoxLong;
        Integer numLIZ = C231200o7.LIZ();
        if (numLIZ == null) {
            return LIZLLL(continuation);
        }
        LIZIZ();
        long jCurrentTimeMillis = System.currentTimeMillis();
        UploadAuthKeyConfig uploadAuthKeyConfig = this.LJ;
        if (uploadAuthKeyConfig != null && jCurrentTimeMillis - uploadAuthKeyConfig.g <= numLIZ.intValue() * 1000) {
            return LIZJ(uploadAuthKeyConfig);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("realRequestAuthKey currentTime:");
        sb.append(jCurrentTimeMillis);
        sb.append(" localConfigCache.saveTime:");
        if (uploadAuthKeyConfig != null) {
            lBoxLong = Boxing.boxLong(uploadAuthKeyConfig.g);
        } else {
            lBoxLong = null;
        }
        sb.append(lBoxLong);
        sb.append(" authKeyCacheTimeoutS:");
        sb.append(numLIZ);
        StringBuilderCache.release(sb);
        return LIZLLL(continuation);
    }

    public static Object LIZ(String str, List list, Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        if (list.isEmpty()) {
            C0LS5 c0ls5 = new C0LS5(null, "list is empty", 1);
            Result.m1866constructorimpl(c0ls5);
            cancellableContinuationImpl.resumeWith(c0ls5);
        } else {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (Intrinsics.areEqual(str, "bach")) {
                ToolsLogUtil.LIZ("hasSubscribed: false, wait editPrepareDone");
                BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new RecommendFrameUploadFileManager$fetchZipFilePath$2$1(objectRef, list, cancellableContinuationImpl, null), 3, null);
            } else {
                String strLIZ = C0HQ2.LIZ(RecommendFrameCommonHelper.LIZIZ, list);
                if (strLIZ == null) {
                    strLIZ = "";
                }
                C0LS5 c0ls52 = new C0LS5(strLIZ, null, 2);
                Result.m1866constructorimpl(c0ls52);
                cancellableContinuationImpl.resumeWith(c0ls52);
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final Object LJI(String str, String str2, ContinuationImpl continuationImpl) {
        UploadImageConfig uploadImageConfig;
        int i = 1;
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuationImpl), 1);
        cancellableContinuationImpl.initCancellability();
        UploadAuthKeyConfig uploadAuthKeyConfig = (UploadAuthKeyConfig) GsonProtectorUtils.fromJson(new GsonBuilder().create(), str, UploadAuthKeyConfig.class);
        if (uploadAuthKeyConfig != null) {
            uploadImageConfig = uploadAuthKeyConfig.d;
        } else {
            uploadImageConfig = null;
        }
        if (uploadImageConfig == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("frame upload config = null, key=");
            sb.append(str);
            C0LS5 c0ls5 = new C0LS5(null, StringBuilderCache.release(sb), 1);
            Result.m1866constructorimpl(c0ls5);
            cancellableContinuationImpl.resumeWith(c0ls5);
        } else {
            UploadImageConfig uploadImageConfig2 = uploadAuthKeyConfig.d;
            final BDImageUploader bDImageUploader = new BDImageUploader();
            bDImageUploader.setListener(new BDImageUploaderListener() { // from class: X.0lyk
                @Override // com.ss.bduploader.BDImageUploaderListener
                public final void onLog(int i2, int i3, String str3) {
                }

                @Override // com.ss.bduploader.BDImageUploaderListener
                public final int imageUploadCheckNetState(int i2, int i3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("imageUploadCheckNetState ");
                    sb2.append(i2);
                    PublishCheck.LJII(StringBuilderCache.release(sb2));
                    this.getClass();
                    return DownloadUtils.isNetworkConnected(C765500Tth.LIZIZ()) ? 1 : 0;
                }

                @Override // com.ss.bduploader.BDImageUploaderListener
                public final void onNotify(int i2, long j, BDImageInfo bDImageInfo) {
                    String str3;
                    Long lValueOf;
                    String str4;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onNotify ");
                    sb2.append(i2);
                    sb2.append(' ');
                    PublishCheck.LJII(StringBuilderCache.release(sb2));
                    if (i2 != 6) {
                        if (i2 == 7) {
                            this.getClass();
                            bDImageUploader.setListener(null);
                            bDImageUploader.close();
                            CancellableContinuation<C0LS5> cancellableContinuation = cancellableContinuationImpl;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("error code:");
                            if (bDImageInfo != null) {
                                lValueOf = Long.valueOf(bDImageInfo.mErrorCode);
                            } else {
                                lValueOf = null;
                            }
                            sb3.append(lValueOf);
                            sb3.append(", msg:");
                            if (bDImageInfo != null) {
                                str4 = bDImageInfo.mErrorMsg;
                            } else {
                                str4 = null;
                            }
                            sb3.append(str4);
                            C0LS5 c0ls52 = new C0LS5(null, StringBuilderCache.release(sb3), 1);
                            Result.m1866constructorimpl(c0ls52);
                            cancellableContinuation.resumeWith(c0ls52);
                            return;
                        }
                        return;
                    }
                    CancellableContinuation<C0LS5> cancellableContinuation2 = cancellableContinuationImpl;
                    if (bDImageInfo != null) {
                        str3 = bDImageInfo.mImageTosKey;
                    } else {
                        str3 = null;
                    }
                    C0LS5 c0ls53 = new C0LS5(str3, null, 2);
                    Result.m1866constructorimpl(c0ls53);
                    cancellableContinuation2.resumeWith(c0ls53);
                    this.getClass();
                    bDImageUploader.setListener(null);
                    bDImageUploader.close();
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onNotify resume finish ");
                    sb4.append(i2);
                    sb4.append(' ');
                    PublishCheck.LJII(StringBuilderCache.release(sb4));
                }
            });
            bDImageUploader.setSliceSize(uploadImageConfig2.f);
            bDImageUploader.setUploadDomain(uploadImageConfig2.c);
            bDImageUploader.setRWTimeout(uploadImageConfig2.g);
            bDImageUploader.setSliceRetryCount(uploadImageConfig2.h);
            bDImageUploader.setFilePath(1, new String[]{str2});
            int i2 = uploadImageConfig2.d;
            if (i2 > 0) {
                i = i2;
            }
            bDImageUploader.setFileRetryCount(i);
            bDImageUploader.setEnableHttps(uploadImageConfig2.k);
            bDImageUploader.setTopAccessKey(uploadImageConfig2.j.getAccessKeyId());
            bDImageUploader.setTopSecretKey(uploadImageConfig2.j.getSecretAccessKey());
            bDImageUploader.setTopSessionToken(uploadImageConfig2.j.getSessionToken());
            bDImageUploader.setSpaceName(uploadImageConfig2.j.getSpaceName());
            try {
                bDImageUploader.start();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rec2.rec46", "upzfi", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("uploadZipFile ");
                sb2.append(e);
                PublishCheck.LJII(StringBuilderCache.release(sb2));
                bDImageUploader.close();
                bDImageUploader.setListener(null);
            }
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuationImpl);
        }
        return result;
    }
}
