package X;

import Y.AOSubscribeS54S1200000_30;
import com.GlobalProxyLancet;
import com.bef.effectsdk.EffectSDKUtils;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceResponseV2;
import com.bytedance.android.live.broadcastgame.api.model.RoomInteractPanelData;
import com.bytedance.android.live.broadcastgame.api.model.SearchEntranceResponse;
import com.bytedance.android.live.broadcastgame.api.stampavailable.OpenPlatformApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import io.reactivex.Observable;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0o4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463490o4u implements InterfaceC1463480o4t {
    public final SharedPrefHelper LIZ;
    public final LinkedList<String> LIZIZ;
    public final String LIZJ;

    @Override // X.InterfaceC1463480o4t
    public final LinkedList<String> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1463480o4t
    public final void LIZLLL() {
        this.LIZ.LJIIJ(GsonProtectorUtils.toJson(C0E5W.LIZJ, this.LIZIZ), this.LIZJ);
    }

    public C1463490o4u() {
        LinkedList<String> linkedList;
        SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(C1621630sBy.LJI());
        Intrinsics.checkNotNullExpressionValue(sharedPrefHelperLIZIZ, "from(...)");
        this.LIZ = sharedPrefHelperLIZIZ;
        this.LIZIZ = new LinkedList<>();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("opensearch:");
        sb.append(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        String strRelease = StringBuilderCache.release(sb);
        this.LIZJ = strRelease;
        try {
            linkedList = (LinkedList) C0E5W.LIZJ.fromJson(sharedPrefHelperLIZIZ.LJII(strRelease, ""), new TypeToken<LinkedList<String>>() { // from class: X.0899
            }.getType());
            if (linkedList == null) {
                linkedList = new LinkedList<>();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.mo.ope2", "<i", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            linkedList = new LinkedList<>();
        }
        this.LIZIZ = linkedList;
    }

    @Override // X.InterfaceC1463480o4t
    public final void LIZIZ(String keyWord) {
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        if (this.LIZIZ.contains(keyWord)) {
            this.LIZIZ.remove(keyWord);
        }
        this.LIZIZ.add(keyWord);
        if (this.LIZIZ.size() > 6) {
            LinkedList<String> linkedList = this.LIZIZ;
            if ((linkedList instanceof Queue) && linkedList != null) {
                linkedList.poll();
            }
        }
    }

    @Override // X.InterfaceC1463480o4t
    public final Observable<C12M5<RoomInteractPanelData>> LIZJ(long j, String effectSdkVersion) {
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        Observable<C12M5<RoomInteractPanelData>> observableObserveOn = ((OpenPlatformApi) LiveOpenGameClient.LJ.getValue().LIZ(OpenPlatformApi.class)).fetchFeatureAllItemList(j, effectSdkVersion).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // X.InterfaceC1463480o4t
    public final Observable<InteractEntranceResponseV2> LJ(long j, final String cacheFileName) {
        Intrinsics.checkNotNullParameter(cacheFileName, "cacheFileName");
        if (j == 1) {
            return null;
        }
        if (Intrinsics.areEqual(C634340Ond.LIZ.getValue(), Boolean.FALSE)) {
            C1465310o7q.LJI("不加载缓存的本地列表数据", "OpenFeaturePanelModel");
            return null;
        }
        return Observable.create(new ObservableOnSubscribe() { // from class: X.0o4v
            /* JADX WARN: Code restructure failed: missing block: B:29:0x00b2, code lost:
            
                if (r15 == null) goto L33;
             */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00d0  */
            /* JADX WARN: Removed duplicated region for block: B:42:0x00ee  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00b9 -> B:51:0x00c1). Please report as a decompilation issue!!! */
            @Override // io.reactivex.ObservableOnSubscribe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void subscribe(io.reactivex.ObservableEmitter<com.bytedance.android.live.broadcastgame.api.model.InteractEntranceResponseV2> r17) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 267
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1463500o4v.subscribe(io.reactivex.ObservableEmitter):void");
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }

    @Override // X.InterfaceC1463480o4t
    public final Observable<Unit> LJFF(InteractEntranceResponseV2 resp, String fileName) {
        Intrinsics.checkNotNullParameter(resp, "resp");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (Intrinsics.areEqual(C634340Ond.LIZ.getValue(), Boolean.FALSE)) {
            C1465310o7q.LJI("Don't save data to local.", "OpenFeaturePanelModel");
            return null;
        }
        return Observable.create(new AOSubscribeS54S1200000_30(resp, this, fileName, 0)).subscribeOn(Schedulers.io());
    }

    public static void LJIIJ(String str, String str2) {
        FileOutputStream fileOutputStream;
        C1465310o7q.LJI(str2, "OpenFeaturePanelModel");
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                File file = new File(str2);
                if (!file.exists()) {
                    file.getParentFile().mkdirs();
                    file.createNewFile();
                }
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = null;
                if (0 != 0) {
                }
                throw th;
            }
        } catch (FileNotFoundException e) {
            e = e;
        } catch (IOException e2) {
            e = e2;
        }
        try {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            fileOutputStream.write(bytes);
            try {
                fileOutputStream.close();
            } catch (IOException e3) {
                e = e3;
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.mo.ope2", "wrtfi", "java/io/IOException", ProfileManager.VERSION);
                C1465310o7q.LJIIIIZZ("OpenFeaturePanelModel", "", e);
            }
        } catch (FileNotFoundException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.mo.ope2", "wrtfi", "java/io/FileNotFoundException", ProfileManager.VERSION);
            C1465310o7q.LJIIIIZZ("OpenFeaturePanelModel", "", e);
            if (fileOutputStream2 == null) {
                return;
            }
            try {
                fileOutputStream2.close();
            } catch (IOException e5) {
                e = e5;
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.mo.ope2", "wrtfi", "java/io/IOException", ProfileManager.VERSION);
                C1465310o7q.LJIIIIZZ("OpenFeaturePanelModel", "", e);
            }
        } catch (IOException e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.fea1.mo.ope2", "wrtfi", "java/io/IOException", ProfileManager.VERSION);
            C1465310o7q.LJIIIIZZ("OpenFeaturePanelModel", "", e);
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            try {
                fileOutputStream.close();
                throw th;
            } catch (IOException e7) {
                CatcherTrace.reportThrowable(e7, "c.b.a.l.bro2.o.fea1.mo.ope2", "wrtfi", "java/io/IOException", ProfileManager.VERSION);
                C1465310o7q.LJIIIIZZ("OpenFeaturePanelModel", "", e7);
                throw th;
            }
        }
    }

    @Override // X.InterfaceC1463480o4t
    public final Observable LJI(int i, long j, Long l, String keyWord) {
        String sdkVersion;
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        OpenPlatformApi openPlatformApi = (OpenPlatformApi) LiveOpenGameClient.LJ.getValue().LIZ(OpenPlatformApi.class);
        if (j == 2) {
            sdkVersion = EffectSDKUtils.getSdkVersion();
        } else {
            sdkVersion = "";
        }
        Intrinsics.checkNotNull(sdkVersion);
        Observable<C12M5<SearchEntranceResponse>> observableObserveOn = openPlatformApi.searchEntrance(j, l, keyWord, i, sdkVersion).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // X.InterfaceC1463480o4t
    public final Observable LJIIIIZZ(int i, long j, Long l, String keyWord) {
        String sdkVersion;
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        OpenPlatformApi openPlatformApi = (OpenPlatformApi) LiveOpenGameClient.LJ.getValue().LIZ(OpenPlatformApi.class);
        if (j == 2) {
            sdkVersion = EffectSDKUtils.getSdkVersion();
        } else {
            sdkVersion = "";
        }
        Intrinsics.checkNotNull(sdkVersion);
        Observable<C12M5<SearchEntranceResponse>> observableObserveOn = openPlatformApi.searchEntranceV3(j, l, keyWord, sdkVersion, i, 2L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // X.InterfaceC1463480o4t
    public final Observable LJIIIZ(int i, String effectSdkVersion, String cacheHash, long j, long j2, int i2) {
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        Intrinsics.checkNotNullParameter(cacheHash, "cacheHash");
        Observable<C12M5<InteractEntranceResponseV2>> observableObserveOn = ((OpenPlatformApi) LiveOpenGameClient.LJ.getValue().LIZ(OpenPlatformApi.class)).fetchFeatureList(j, j2, i, effectSdkVersion, i2, cacheHash).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // X.InterfaceC1463480o4t
    public final Observable LJII(int i, String effectSdkVersion, long j, String cacheHash, long j2, int i2, String clickSource) {
        Intrinsics.checkNotNullParameter(effectSdkVersion, "effectSdkVersion");
        Intrinsics.checkNotNullParameter(cacheHash, "cacheHash");
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        Observable<C12M5<InteractEntranceResponseV2>> observableObserveOn = ((OpenPlatformApi) LiveOpenGameClient.LJ.getValue().LIZ(OpenPlatformApi.class)).fetchFeatureListV3(j, j2, i, effectSdkVersion, cacheHash, clickSource, i2, 2L).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }
}
