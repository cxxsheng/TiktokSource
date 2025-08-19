package Y;

import X.C1875260yn3;
import X.C1875430ynK;
import X.C1875690ynk;
import X.C1879630yu6;
import X.C1883930z12;
import X.C1900110zR8;
import X.C1900130zRA;
import X.C1900180zRF;
import X.C199L;
import X.C199N;
import X.C1CGQ;
import X.C545170LJo;
import X.InterfaceC1883950z14;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import cn.everphoto.core.cvinfo.cache.AssetCVInfoRepositoryImpl;
import cn.everphoto.core.cvinfo.cache.DbAssetCVInfo;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieResult;
import com.airbnb.lottie.network.FileExtension;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.servicimpl.pixelplastic.smart.AlbumAutoFilmChosenResultImpl;
import com.ss.android.ugc.aweme.tools.infini.effect.utils.FunExtKt;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class ACallableS424S0100000_37 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$0();
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            default:
                return null;
        }
    }

    public Void call$0() {
        ((BufferedDiskCache) this.l0).mStagingArea.clearAll();
        ((BufferedDiskCache) this.l0).mFileCache.clearAll();
        return null;
    }

    public static final Object call$1(ACallableS424S0100000_37 aCallableS424S0100000_37) {
        return new LottieResult((LottieComposition) aCallableS424S0100000_37.l0);
    }

    public static final Object call$2(ACallableS424S0100000_37 aCallableS424S0100000_37) {
        return new C1900180zRF((com.bytedance.lottie.LottieComposition) aCallableS424S0100000_37.l0);
    }

    public static final Object call$5(ACallableS424S0100000_37 aCallableS424S0100000_37) {
        return ((C1900130zRA) aCallableS424S0100000_37.l0).LIZIZ();
    }

    public static final Object call$9(ACallableS424S0100000_37 aCallableS424S0100000_37) {
        C1CGQ.LJIILL((Context) aCallableS424S0100000_37.l0);
        return null;
    }

    public static final Object call$0(ACallableS424S0100000_37 aCallableS424S0100000_37) {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        List<DbAssetCVInfo> all = ((AssetCVInfoRepositoryImpl) aCallableS424S0100000_37.l0).LIZ.LIZJ().getAll();
        Intrinsics.checkNotNullExpressionValue(all, "getAll(...)");
        for (DbAssetCVInfo dbAssetCVInfo : all) {
            concurrentHashMap.put(dbAssetCVInfo.assetId, dbAssetCVInfo);
        }
        ((AssetCVInfoRepositoryImpl) aCallableS424S0100000_37.l0).LIZLLL.onNext(concurrentHashMap);
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS424S0100000_37 aCallableS424S0100000_37) {
        C1875690ynk this$0 = (C1875690ynk) aCallableS424S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (FeatureInfo featureInfo : this$0.LIZ.LIZJ().getAll()) {
            String str = featureInfo.assetId;
            Intrinsics.checkNotNullExpressionValue(str, "it.assetId");
            concurrentHashMap.put(str, featureInfo);
        }
        this$0.LIZIZ.onNext(concurrentHashMap);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS424S0100000_37 aCallableS424S0100000_37) {
        List<C1879630yu6> listEmptyList;
        AlbumAutoFilmChosenResultImpl albumAutoFilmChosenResultImpl = (AlbumAutoFilmChosenResultImpl) aCallableS424S0100000_37.l0;
        Tarot tarot = albumAutoFilmChosenResultImpl.e;
        boolean z = true;
        if (tarot != null) {
            listEmptyList = Tarot.LJIIJ(tarot, 32);
        } else {
            TarotV2 tarotV2 = albumAutoFilmChosenResultImpl.f;
            if (tarotV2 != null) {
                listEmptyList = tarotV2.LJIIIIZZ(TarotProcessorScene.VideoExtractFeatureProcessorScene, TarotProcessorScene.ImageExtractFeatureProcessorScene);
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
        }
        C545170LJo.LIZ("SmartVideoDataRepo, tarot extracted feature done");
        ArrayList arrayList = new ArrayList();
        Iterator<C1879630yu6> it = listEmptyList.iterator();
        while (it.hasNext()) {
            MaterialFeatureBean materialFeatureBeanLIZIZ = it.next().LIZIZ();
            if (materialFeatureBeanLIZIZ != null) {
                arrayList.add(materialFeatureBeanLIZIZ);
            }
        }
        if (listEmptyList.size() != arrayList.size()) {
            z = false;
        }
        C1875430ynK c1875430ynKLIZIZ = FunExtKt.LIZIZ(new C1875430ynK(z, arrayList, ""), (C1875260yn3) ((AlbumAutoFilmChosenResultImpl) aCallableS424S0100000_37.l0).l.getValue());
        C545170LJo.LIZ("SmartVideoDataRepo, rebuild tarot feature done and start to fetch list");
        ((AlbumAutoFilmChosenResultImpl) aCallableS424S0100000_37.l0).getClass();
        return c1875430ynKLIZIZ;
    }

    public static final Object call$7(ACallableS424S0100000_37 aCallableS424S0100000_37) {
        if (TextUtils.isEmpty(((C199L) aCallableS424S0100000_37.l0).LIZ)) {
            ((C199L) aCallableS424S0100000_37.l0).LJIIJ.set(false);
            C199N.LIZ((C199L) aCallableS424S0100000_37.l0, false);
        } else if (C1883930z12.LIZIZ(Uri.parse(((C199L) aCallableS424S0100000_37.l0).LIZ))) {
            ((C199L) aCallableS424S0100000_37.l0).LJIIJ.set(true);
            C199N.LIZ((C199L) aCallableS424S0100000_37.l0, true);
        } else {
            final C199L c199l = (C199L) aCallableS424S0100000_37.l0;
            C1883930z12.LIZJ(c199l.LIZ, new InterfaceC1883950z14() { // from class: X.0zQR
                @Override // X.InterfaceC1883950z14
                public final void LIZ() {
                    c199l.LJIIJ.set(false);
                    C199N.LIZ(c199l, false);
                }

                @Override // X.InterfaceC1883950z14
                public final void LIZIZ() {
                    c199l.LJIIJ.set(true);
                    C199N.LIZ(c199l, true);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static final Object call$10(ACallableS424S0100000_37 aCallableS424S0100000_37) throws IOException {
        C1900110zR8 c1900110zR8 = (C1900110zR8) aCallableS424S0100000_37.l0;
        c1900110zR8.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(c1900110zR8.LIZIZ));
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpURLConnection) == null && GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection) == 200) {
            String contentType = httpURLConnection.getContentType();
            if (contentType.hashCode() == -43840953) {
                contentType.equals("application/json");
            }
            FileExtension fileExtension = FileExtension.Json;
            InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
            String str = c1900110zR8.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx_lottie_");
            sb.append(str.replaceAll("\\W+", ""));
            sb.append(fileExtension.extension);
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(c1900110zR8.LIZ), StringBuilderCache.release(sb));
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.read(bArr);
                        if (i != -1) {
                            fileOutputStream.write(bArr, 0, i);
                        } else {
                            fileOutputStream.flush();
                            inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                            return new LottieResult(file);
                        }
                    }
                } finally {
                    fileOutputStream.close();
                }
            } catch (Throwable th) {
                inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                throw th;
            }
        } else {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getErrorStream(httpURLConnection)));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Unable to fetch ");
                    sb3.append(c1900110zR8.LIZIZ);
                    sb3.append(". Failed with ");
                    sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getResponseCode(httpURLConnection));
                    sb3.append("\n");
                    sb3.append((Object) sb2);
                    return new LottieResult((Throwable) new IllegalArgumentException(StringBuilderCache.release(sb3)));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0042 A[EXC_TOP_SPLITTER, PHI: r6
      0x0042: PHI (r6v1 java.io.File) = (r6v0 java.io.File), (r6v2 java.io.File) binds: [B:4:0x0029, B:6:0x0040] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$8(Y.ACallableS424S0100000_37 r11) {
        /*
            java.lang.Object r3 = r11.l0
            X.0zRE r3 = (X.C1900170zRE) r3
            java.lang.String r4 = "1"
            X.0zRB r11 = r3.LIZJ
            r11.getClass()
            java.lang.String r9 = "java/io/FileNotFoundException"
            java.lang.String r8 = "fet"
            java.lang.String r7 = "c.b.lot.n.NetworkCache"
            java.lang.String r10 = r11.LIZIZ     // Catch: java.io.FileNotFoundException -> L88
            java.io.File r6 = new java.io.File     // Catch: java.io.FileNotFoundException -> L88
            android.content.Context r0 = r11.LIZ     // Catch: java.io.FileNotFoundException -> L88
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)     // Catch: java.io.FileNotFoundException -> L88
            com.bytedance.lottie.network.FileExtension r5 = com.bytedance.lottie.network.FileExtension.Json     // Catch: java.io.FileNotFoundException -> L88
            r2 = 0
            java.lang.String r0 = X.C1900140zRB.LIZ(r10, r5, r2)     // Catch: java.io.FileNotFoundException -> L88
            r6.<init>(r1, r0)     // Catch: java.io.FileNotFoundException -> L88
            boolean r0 = r6.exists()     // Catch: java.io.FileNotFoundException -> L88
            if (r0 != 0) goto L42
            java.io.File r6 = new java.io.File     // Catch: java.io.FileNotFoundException -> L88
            android.content.Context r0 = r11.LIZ     // Catch: java.io.FileNotFoundException -> L88
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(r0)     // Catch: java.io.FileNotFoundException -> L88
            com.bytedance.lottie.network.FileExtension r0 = com.bytedance.lottie.network.FileExtension.Zip     // Catch: java.io.FileNotFoundException -> L88
            java.lang.String r0 = X.C1900140zRB.LIZ(r10, r0, r2)     // Catch: java.io.FileNotFoundException -> L88
            r6.<init>(r1, r0)     // Catch: java.io.FileNotFoundException -> L88
            boolean r0 = r6.exists()     // Catch: java.io.FileNotFoundException -> L88
            if (r0 == 0) goto L91
        L42:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.io.FileNotFoundException -> L8d
            r2.<init>(r6)     // Catch: java.io.FileNotFoundException -> L8d
            java.lang.String r1 = r6.getAbsolutePath()
            java.lang.String r0 = ".zip"
            boolean r0 = r1.endsWith(r0)
            if (r0 == 0) goto L55
            com.bytedance.lottie.network.FileExtension r5 = com.bytedance.lottie.network.FileExtension.Zip
        L55:
            r6.getAbsolutePath()
            androidx.core.util.Pair r0 = new androidx.core.util.Pair
            r0.<init>(r5, r2)
            F r1 = r0.first
            S r2 = r0.second
            java.io.InputStream r2 = (java.io.InputStream) r2
            com.bytedance.lottie.network.FileExtension r0 = com.bytedance.lottie.network.FileExtension.Zip
            if (r1 != r0) goto L80
            java.util.zip.ZipInputStream r1 = new java.util.zip.ZipInputStream
            r1.<init>(r2)
            java.lang.String r0 = r3.LIZIZ
            X.0zRF r0 = X.C1900210zRI.LJ(r1, r0)
        L72:
            V r1 = r0.LIZ
            if (r1 == 0) goto L91
            com.bytedance.lottie.LottieComposition r1 = (com.bytedance.lottie.LottieComposition) r1
            if (r1 == 0) goto L91
            X.0zRF r0 = new X.0zRF
            r0.<init>(r1)
            return r0
        L80:
            java.lang.String r1 = r3.LIZIZ
            r0 = 1
            X.0zRF r0 = X.C1900210zRI.LIZJ(r2, r1, r0)
            goto L72
        L88:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r8, r9, r4)
            goto L91
        L8d:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r7, r8, r9, r4)
        L91:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Animation for "
            r1.append(r0)
            java.lang.String r0 = r3.LIZIZ
            r1.append(r0)
            java.lang.String r0 = " not found in cache. Fetching from network."
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.0zRF r0 = r3.LIZ()     // Catch: java.io.IOException -> Lac
            return r0
        Lac:
            r3 = move-exception
            java.lang.String r2 = "c.b.lot.n.NetworkFetcher"
            java.lang.String r1 = "fetchFromNetwork"
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r2, r1, r0, r4)
            X.0zRF r0 = new X.0zRF
            r0.<init>(r3)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS424S0100000_37.call$8(Y.ACallableS424S0100000_37):java.lang.Object");
    }

    public ACallableS424S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
