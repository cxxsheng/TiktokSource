package X;

import Y.AConsumerS131S0100000_44;
import Y.AFunctionS476S0100000_44;
import Y.AOSubscribeS90S0101000_12;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.comment.helper.ImageCompressUtil$compressImages$1;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.model.UploadAuthResponse;
import com.ss.android.ugc.aweme.comment.model.UploadAuthResponseLiveVideo;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.bduploader.BDImageXUploaderListener;
import com.ss.bduploader.BDVideoUploader;
import com.ss.bduploader.BDVideoUploaderListener;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Ru, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21327918Ru {
    public static UploadAuthResponse LIZ;
    public static boolean LIZIZ;

    public static String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("comment_image");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(AppContextManager.INSTANCE.getApplicationContext()).getAbsolutePath());
        String str = File.separator;
        sb.append(str);
        sb.append("comment_live_photo");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static void LIZ(File dir) {
        Intrinsics.checkNotNullParameter(dir, "dir");
        C1052230dNa.LIZJ("deleteFileDir : " + dir.getPath());
        if (!dir.exists()) {
            return;
        }
        try {
            File[] fileArrListFiles = dir.listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    if (file.isDirectory()) {
                        Intrinsics.checkNotNull(file);
                        LIZ(file);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(dir);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.h.ima66", "delfidir", "java/lang/Exception", ProfileManager.VERSION);
            C1052230dNa.LIZ("deleteFileDir ERROR: " + e);
        }
    }

    public static boolean LJFF(UploadAuthResponse uploadAuthResponse, boolean z) {
        long expiredTime;
        if (uploadAuthResponse == null) {
            return true;
        }
        if (z) {
            long j = 1000;
            if (System.currentTimeMillis() > uploadAuthResponse.getExpiredTime() * j) {
                return true;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            UploadAuthResponseLiveVideo liveVideoAuth = uploadAuthResponse.getLiveVideoAuth();
            if (liveVideoAuth != null) {
                expiredTime = liveVideoAuth.getExpiredTime();
            } else {
                expiredTime = 0;
            }
            if (jCurrentTimeMillis > expiredTime * j) {
                return true;
            }
            return false;
        }
        if (System.currentTimeMillis() > uploadAuthResponse.getExpiredTime() * 1000) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZJ(List list, BDVideoUploaderListener bDVideoUploaderListener) {
        String accessKey;
        String secretKey;
        UploadAuthResponseLiveVideo liveVideoAuth;
        UploadAuthResponseLiveVideo liveVideoAuth2;
        UploadAuthResponseLiveVideo liveVideoAuth3;
        if (list != null && !list.isEmpty() && list.size() <= 9) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doLiveUpload: filePathList=");
            sb.append(list);
            C1052230dNa.LIZJ(StringBuilderCache.release(sb));
            int size = list.size();
            String[] strArr = new String[size];
            for (int i = 0; i < size; i++) {
                strArr[i] = list.get(i);
            }
            BDVideoUploader bDVideoUploader = new BDVideoUploader();
            bDVideoUploader.setFilePath(list.size(), strArr);
            bDVideoUploader.setUploadDomain("vod.bytedanceapi.com");
            UploadAuthResponse uploadAuthResponse = LIZ;
            String sessionToken = null;
            if (uploadAuthResponse != null && (liveVideoAuth3 = uploadAuthResponse.getLiveVideoAuth()) != null) {
                accessKey = liveVideoAuth3.getAccessKey();
            } else {
                accessKey = null;
            }
            bDVideoUploader.setTopAccessKey(accessKey);
            UploadAuthResponse uploadAuthResponse2 = LIZ;
            if (uploadAuthResponse2 != null && (liveVideoAuth2 = uploadAuthResponse2.getLiveVideoAuth()) != null) {
                secretKey = liveVideoAuth2.getSecretKey();
            } else {
                secretKey = null;
            }
            bDVideoUploader.setTopSecretKey(secretKey);
            UploadAuthResponse uploadAuthResponse3 = LIZ;
            if (uploadAuthResponse3 != null && (liveVideoAuth = uploadAuthResponse3.getLiveVideoAuth()) != null) {
                sessionToken = liveVideoAuth.getSessionToken();
            }
            bDVideoUploader.setTopSessionToken(sessionToken);
            bDVideoUploader.setSpaceName("aweme_comment_live_photo");
            bDVideoUploader.setNetworkType(403, 0);
            bDVideoUploader.setNetworkType(404, 1);
            bDVideoUploader.setListener(bDVideoUploaderListener);
            bDVideoUploader.start();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("doLiveUpload: return, filePathList=");
        sb2.append(list);
        C1052230dNa.LIZJ(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:169:0x01b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:173:0x016a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x01a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01c1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0177 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x0216 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x01ce A[EXC_TOP_SPLITTER, PHI: r22
      0x01ce: PHI (r22v5 java.nio.channels.FileChannel) = (r22v4 java.nio.channels.FileChannel), (r22v6 java.nio.channels.FileChannel) binds: [B:88:0x018f, B:109:0x01cc] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0209 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0223 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:0x00ce A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:216:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(X.C1054260dQr r20, java.util.List r21, com.ss.bduploader.BDImageXUploaderListener r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 704
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21327918Ru.LIZIZ(X.0dQr, java.util.List, com.ss.bduploader.BDImageXUploaderListener):void");
    }

    public static void LJI(final C1054260dQr c1054260dQr, final List imageModelList, final C1054490dRE imageListener, final boolean z, final C1054480dRD c1054480dRD) {
        Intrinsics.checkNotNullParameter(imageModelList, "imageModelList");
        Intrinsics.checkNotNullParameter(imageListener, "imageListener");
        if (imageModelList.isEmpty()) {
            return;
        }
        if (c1054260dQr != null) {
            c1054260dQr.LJIJ = System.currentTimeMillis();
        }
        InterfaceC1094980eUX interfaceC1094980eUX = new InterfaceC1094980eUX() { // from class: X.0dcW
            @Override // X.InterfaceC1094980eUX
            public final void onError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uploadImage-compress: onError, t=");
                sb.append(t2);
                C1052230dNa.LIZJ(StringBuilderCache.release(sb));
                imageListener.onNotify(7, 7301L, null);
            }

            @Override // X.InterfaceC1094980eUX
            public final void LIZ(final List<String> compressPath) throws Throwable {
                int i;
                List<String> urlList;
                Intrinsics.checkNotNullParameter(compressPath, "compressPath");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onComplated: compressPath=");
                sb.append(compressPath);
                C1052230dNa.LIZJ(StringBuilderCache.release(sb));
                C1054260dQr c1054260dQr2 = c1054260dQr;
                if (c1054260dQr2 != null) {
                    c1054260dQr2.LJIJI = System.currentTimeMillis();
                }
                final ArrayList arrayList = new ArrayList();
                Iterator<ImageModel> it = imageModelList.iterator();
                while (true) {
                    i = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    UrlModel liveVideo = it.next().getLiveVideo();
                    if (liveVideo != null && (urlList = liveVideo.getUrlList()) != null && (true ^ urlList.isEmpty())) {
                        String str = urlList.get(0);
                        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
                        arrayList.add(str);
                    }
                }
                final C1054260dQr c1054260dQr3 = c1054260dQr;
                final BDImageXUploaderListener imageListener2 = imageListener;
                boolean z2 = z;
                final BDVideoUploaderListener bDVideoUploaderListener = c1054480dRD;
                Intrinsics.checkNotNullParameter(imageListener2, "imageListener");
                if (C21327918Ru.LJFF(C21327918Ru.LIZ, z2)) {
                    String string = C1061510dcY.LIZIZ.LIZ().LIZ.getString("comment_image_upload_auth_config", null);
                    if (StringUtilsKt.isNonNullOrEmpty(string)) {
                        UploadAuthResponse uploadAuthResponse = (UploadAuthResponse) GsonProtectorUtils.fromJson(GsonUtil.getGson(), string, UploadAuthResponse.class);
                        if (!C21327918Ru.LJFF(uploadAuthResponse, z2)) {
                            C21327918Ru.LIZ = uploadAuthResponse;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("use local authConfig config : ");
                            sb2.append(string);
                            C1052230dNa.LIZJ(StringBuilderCache.release(sb2));
                        }
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("uploadInner: fetch authKey, containsLive=");
                    sb3.append(z2);
                    C1052230dNa.LIZJ(StringBuilderCache.release(sb3));
                    if (c1054260dQr3 != null) {
                        c1054260dQr3.LJIILLIIL = System.currentTimeMillis();
                    }
                    IRetrofit iRetrofit = CommentApi.LIZ;
                    if (z2) {
                        i = 2;
                    }
                    ((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).fetchUploadAuth(i).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new Observer<UploadAuthResponse>() { // from class: X.0dcX
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("uploadInner: fetch authKey error=");
                            sb4.append(e.getMessage());
                            C1052230dNa.LIZJ(StringBuilderCache.release(sb4));
                            imageListener2.onNotify(7, 7302L, null);
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(UploadAuthResponse uploadAuthResponse2) throws Throwable {
                            UploadAuthResponse auth = uploadAuthResponse2;
                            Intrinsics.checkNotNullParameter(auth, "auth");
                            C1052230dNa.LIZJ("uploadInner: fetch authKey success");
                            C21327918Ru.LIZ = auth;
                            String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), auth);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("fetch authConfig config : ");
                            sb4.append(json);
                            C1052230dNa.LIZJ(StringBuilderCache.release(sb4));
                            C1061510dcY.LIZIZ.LIZ().LIZ.storeString("comment_image_upload_auth_config", json);
                            C1054260dQr c1054260dQr4 = c1054260dQr3;
                            if (c1054260dQr4 != null) {
                                c1054260dQr4.LJIIZILJ = System.currentTimeMillis();
                            }
                            C21327918Ru.LIZIZ(c1054260dQr3, compressPath, imageListener2);
                            C21327918Ru.LIZJ(arrayList, bDVideoUploaderListener);
                        }
                    });
                    return;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("uploadInner: valid authKey, containsLive=");
                sb4.append(z2);
                C1052230dNa.LIZJ(StringBuilderCache.release(sb4));
                C21327918Ru.LIZIZ(c1054260dQr3, compressPath, imageListener2);
                C21327918Ru.LIZJ(arrayList, bDVideoUploaderListener);
            }
        };
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageModelList, 10));
        Iterator it = imageModelList.iterator();
        while (it.hasNext()) {
            Observable observableCreate = Observable.create(new AOSubscribeS90S0101000_12((ImageModel) it.next(), 0));
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            arrayList.add(observableCreate);
        }
        Observable.zip(arrayList, new AFunctionS476S0100000_44((ImageCompressUtil$compressImages$1) new Function1<Object[], List<? extends String>>() { // from class: com.ss.android.ugc.aweme.comment.helper.ImageCompressUtil$compressImages$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ List<? extends String> invoke(Object[] objArr) {
                Object[] result = objArr;
                Intrinsics.checkNotNullParameter(result, "result");
                ArrayList arrayList2 = new ArrayList(result.length);
                for (Object obj : result) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    arrayList2.add(obj);
                }
                return arrayList2;
            }
        }, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS909S0100000_25(interfaceC1094980eUX, 60), 20), new AConsumerS131S0100000_44((Function1) new ALambdaS909S0100000_25(interfaceC1094980eUX, 61), 20));
    }
}
