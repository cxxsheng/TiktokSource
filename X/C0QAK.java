package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.utils.ImagePrefetchHelper;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.radio.VideoThemeDownloadManager;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveThemeKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0QAK, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QAK extends AbstractC670090QAa implements C0Q7G {
    public static final C0QAK LJ = new C0QAK();
    public int LIZJ;
    public final C0C4A LIZLLL;

    @Override // X.C0Q7B
    public final void LIZ(int i, LifecycleOwner lifecycleOwner, Observer observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.C0Q7G
    public final void LIZLLL(Observer<ArrayList<IVoiceLiveTheme>> observer, int i) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.C0Q7B
    public final void LJIIIIZZ(long j, IVoiceLiveTheme theme, int i) {
        Intrinsics.checkNotNullParameter(theme, "theme");
    }

    @Override // X.C0Q7G
    public final void LJIIJ(long j, String imageUri, String fileFormat, IThemeShowArea iThemeShowArea, int i) {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        Intrinsics.checkNotNullParameter(fileFormat, "fileFormat");
    }

    @Override // X.C0Q7B
    public final String[] LJIIJJI() {
        return new String[0];
    }

    @Override // X.C0Q7G
    public final void LJIIL(FragmentActivity fragmentActivity, long j, String path, IThemeShowArea iThemeShowArea, int i, C0QAJ c0qaj) {
        Intrinsics.checkNotNullParameter(path, "path");
    }

    @Override // X.C0Q7B
    public final void LJIILJJIL(int i, Function2<? super List<? extends IVoiceLiveTheme>, ? super Boolean, Unit> function2) {
    }

    @Override // X.C0Q7B
    public final void LJIILL(int i) {
    }

    @Override // X.C0Q7B
    public final String[] LJIILLIIL() {
        return new String[0];
    }

    @Override // X.C0Q7B
    public final void LJIIZILJ(int i, Function2 function2) {
    }

    @Override // X.C0Q7B
    public final int LJ() {
        return this.LIZJ;
    }

    public C0QAK() {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OlR
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (value.booleanValue()) {
            Single.create(new SingleOnSubscribe() { // from class: X.0QAQ
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Void> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    this.LIZ.getClass();
                    C0QAK.LJIJ();
                }
            }).subscribeOn(Schedulers.newThread()).subscribe();
        } else {
            LJIJ();
        }
        this.LIZJ = 5;
        this.LIZLLL = new C0C4A();
    }

    public static void LJIJ() {
        IVoiceLiveTheme iVoiceLiveThemeLIZLLL = C666940Pz7.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(iVoiceLiveThemeLIZLLL, "videoTalkRoomDefaultTheme(...)");
        LJIJI(iVoiceLiveThemeLIZLLL);
        IVoiceLiveTheme iVoiceLiveTheme = (IVoiceLiveTheme) C21248617yr.LIZLLL(IVoiceLiveTheme.class);
        iVoiceLiveTheme.setBgType(0);
        iVoiceLiveTheme.setImageUri("webcast/guest_battle_default.png");
        iVoiceLiveTheme.setStaticBackground(C666940Pz7.LIZ("webcast/guest_battle_default.png", Collections.singletonList(C1812906we.LIZ("obj/live-android/guest_battle_videotalk_background.png"))));
        iVoiceLiveTheme.setSingleStaticBackground(C666940Pz7.LIZ("webcast/guest_battle_default.png", Collections.singletonList(C1812906we.LIZ("obj/live-android/guest_battle_videotalk_background.png"))));
        iVoiceLiveTheme.setFormatType(1);
        LJIJI(iVoiceLiveTheme);
    }

    @Override // X.C0Q7G
    public final void LIZIZ() {
        Iterator it = ((LinkedHashMap) this.LIZLLL.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            ((C0C4E) ((Map.Entry) it.next()).getValue()).LIZ().setValue(null);
        }
        String strSubstring = VideoThemeDownloadManager.LIZIZ().substring(0, r2.length() - 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        File file = new File(strSubstring);
        if (file.exists() && file.canWrite()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public static void LJIJI(IVoiceLiveTheme iVoiceLiveTheme) {
        ImagePrefetchHelper imagePrefetchHelper = ImagePrefetchHelper.INSTANCE;
        imagePrefetchHelper.tryDownloadImage(iVoiceLiveTheme.getStaticBackground());
        imagePrefetchHelper.tryDownloadImage(iVoiceLiveTheme.getSingleStaticBackground());
    }

    @Override // X.C0Q7G
    public final IVoiceLiveTheme LJI(int i) {
        return this.LIZLLL.LIZ(i).LIZIZ().getValue();
    }

    @Override // X.C0Q7B
    public final IVoiceLiveTheme LJIIIZ(int i) {
        return this.LIZLLL.LIZ(i).LIZ().getValue();
    }

    @Override // X.C0Q7B
    public final void LJFF(Observer<IVoiceLiveTheme> observer, int i) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.LIZ(i).LIZ().removeObserver(observer);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v37 */
    /* JADX WARN: Type inference failed for: r0v38, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v71 */
    @Override // X.C0Q7B
    public final void LIZJ(IVoiceLiveTheme theme, int i) throws NoSuchMethodException, SecurityException {
        IAnimatedBgInfo animatedBgInfo;
        IImageModel animatedBg;
        String uri;
        String str;
        String id;
        IImageModel animatedBg2;
        String uri2;
        T uri3;
        ?? r0;
        IImageModel animatedBg3;
        List<String> urls;
        IImageModel animatedBg4;
        IImageModel animatedBg5;
        IImageModel animatedBg6;
        List<String> urls2;
        Intrinsics.checkNotNullParameter(theme, "theme");
        if (theme.getBgType() != i) {
            return;
        }
        this.LIZJ = i;
        if (IVoiceLiveThemeKt.isUgcVideoTheme(theme)) {
            IAnimatedBgInfo animatedBgInfo2 = theme.getAnimatedBgInfo();
            if (animatedBgInfo2 != null && (animatedBg6 = animatedBgInfo2.getAnimatedBg()) != null && (urls2 = animatedBg6.getUrls()) != null) {
                str = urls2.get(0);
            } else {
                str = null;
            }
            IAnimatedBgInfo animatedBgInfo3 = theme.getAnimatedBgInfo();
            if (animatedBgInfo3 != null && (animatedBg5 = animatedBgInfo3.getAnimatedBg()) != null) {
                id = animatedBg5.getUri();
            } else {
                id = null;
            }
            if (str != null && str.length() != 0 && id != null && id.length() != 0 && !VideoThemeDownloadManager.LIZLLL(id)) {
                Intrinsics.checkNotNullParameter(id, "id");
                if (!VideoThemeDownloadManager.LIZIZ.containsKey(id)) {
                    Lazy lazy = VideoThemeDownloadManager.LIZ;
                    IAnimatedBgInfo animatedBgInfo4 = theme.getAnimatedBgInfo();
                    if (animatedBgInfo4 != null && (animatedBg2 = animatedBgInfo4.getAnimatedBg()) != null && (uri2 = animatedBg2.getUri()) != null && uri2.length() != 0) {
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        IAnimatedBgInfo animatedBgInfo5 = theme.getAnimatedBgInfo();
                        if (animatedBgInfo5 != null && (animatedBg4 = animatedBgInfo5.getAnimatedBg()) != null) {
                            uri3 = animatedBg4.getUri();
                        } else {
                            uri3 = 0;
                        }
                        Intrinsics.checkNotNull(uri3);
                        objectRef.element = uri3;
                        HashMap<String, C0QAP> map = VideoThemeDownloadManager.LIZIZ;
                        if (!map.containsKey(uri3) && !VideoThemeDownloadManager.LIZLLL((String) objectRef.element)) {
                            final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                            IAnimatedBgInfo animatedBgInfo6 = theme.getAnimatedBgInfo();
                            if (animatedBgInfo6 != null && (animatedBg3 = animatedBgInfo6.getAnimatedBg()) != null && (urls = animatedBg3.getUrls()) != null) {
                                r0 = urls.get(0);
                            } else {
                                r0 = 0;
                            }
                            objectRef2.element = r0;
                            if (r0 != 0 && r0.length() != 0) {
                                T t2 = objectRef.element;
                                map.put(t2, new C0QAP((String) objectRef2.element, (String) t2, CollectionsKt__CollectionsKt.arrayListOf(new WeakReference(null))));
                                DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
                                downloadTaskWith.url((String) objectRef2.element);
                                String str2 = (String) objectRef.element;
                                str2.toString();
                                downloadTaskWith.name(String.valueOf(str2.hashCode()));
                                downloadTaskWith.savePath(VideoThemeDownloadManager.LIZIZ());
                                downloadTaskWith.monitorScene("VideoTheme");
                                try {
                                    Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.android.socialbase.downloader.model.DownloadTask").getDeclaredMethod("setCacheLifeTimeMax", new Class[0]);
                                    Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
                                    declaredMethod.setAccessible(true);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, downloadTaskWith, new Object[]{1209600});
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.rad.vid137", "dowvithe", "java/lang/Exception", ProfileManager.VERSION);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("set cache life time max fail : ");
                                    sb.append(e.getMessage());
                                    ALogger.d("VoiceLiveTheme", StringBuilderCache.release(sb));
                                }
                                downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0QAL
                                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                    public final void onSuccessed(DownloadInfo downloadInfo) {
                                        super.onSuccessed(downloadInfo);
                                        if (downloadInfo != null && downloadInfo.getUrl() != null) {
                                            Ref.ObjectRef<String> objectRef3 = objectRef;
                                            HashMap<String, C0QAP> map2 = VideoThemeDownloadManager.LIZIZ;
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            for (Map.Entry<String, C0QAP> entry : map2.entrySet()) {
                                                if (Intrinsics.areEqual(entry.getKey(), objectRef3.element)) {
                                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                                }
                                            }
                                            VideoThemeDownloadManager.LIZIZ.remove(objectRef3.element);
                                            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                                Iterator<WeakReference<InterfaceC670120QAd>> it = ((C0QAP) entry2.getValue()).LIZIZ.iterator();
                                                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                                while (it.hasNext()) {
                                                    WeakReference<InterfaceC670120QAd> next = it.next();
                                                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                                    InterfaceC670120QAd interfaceC670120QAd = next.get();
                                                    if (interfaceC670120QAd != null) {
                                                        Lazy lazy2 = VideoThemeDownloadManager.LIZ;
                                                        interfaceC670120QAd.LIZIZ(VideoThemeDownloadManager.LIZJ(((C0QAP) entry2.getValue()).LIZ));
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                        super.onFailed(downloadInfo, baseException);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("download theme video error:");
                                        sb2.append(objectRef2.element);
                                        ALogger.e("VoiceLiveTheme", StringBuilderCache.release(sb2));
                                        if (downloadInfo != null && downloadInfo.getUrl() != null) {
                                            Ref.ObjectRef<String> objectRef3 = objectRef;
                                            HashMap<String, C0QAP> map2 = VideoThemeDownloadManager.LIZIZ;
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            for (Map.Entry<String, C0QAP> entry : map2.entrySet()) {
                                                if (Intrinsics.areEqual(entry.getKey(), objectRef3.element)) {
                                                    linkedHashMap.put(entry.getKey(), entry.getValue());
                                                }
                                            }
                                            VideoThemeDownloadManager.LIZIZ.remove(objectRef3.element);
                                            Iterator it = linkedHashMap.entrySet().iterator();
                                            while (it.hasNext()) {
                                                Iterator<WeakReference<InterfaceC670120QAd>> it2 = ((C0QAP) ((Map.Entry) it.next()).getValue()).LIZIZ.iterator();
                                                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                                                while (it2.hasNext()) {
                                                    WeakReference<InterfaceC670120QAd> next = it2.next();
                                                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                                    InterfaceC670120QAd interfaceC670120QAd = next.get();
                                                    if (interfaceC670120QAd != null) {
                                                        if (baseException != null) {
                                                            baseException.getErrorMessage();
                                                        }
                                                        interfaceC670120QAd.LIZ();
                                                    }
                                                }
                                            }
                                        }
                                    }
                                });
                                downloadTaskWith.download();
                            }
                        }
                    }
                }
            }
        }
        IVoiceLiveTheme iVoiceLiveThemeLJIIIZ = LJIIIZ(i);
        if (iVoiceLiveThemeLJIIIZ != null && (animatedBgInfo = iVoiceLiveThemeLJIIIZ.getAnimatedBgInfo()) != null && (animatedBg = animatedBgInfo.getAnimatedBg()) != null && (uri = animatedBg.getUri()) != null) {
            File file = new File(uri);
            if (!file.exists() || !file.canWrite() || !GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file)) {
                File file2 = new File(VideoThemeDownloadManager.LIZJ(uri));
                if (file2.exists() && file2.canWrite()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                }
            }
        }
        C0C4E c0c4eLIZ = this.LIZLLL.LIZ(i);
        c0c4eLIZ.LIZIZ().setValue(c0c4eLIZ.LIZ().getValue());
        LJIJI(theme);
        c0c4eLIZ.LIZ().setValue(theme);
    }

    @Override // X.C0Q7B
    public final void LJIILIIL(int i, LifecycleOwner lifecycleOwner, Observer observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.LIZ(i).LIZ().observe(lifecycleOwner, observer, true);
    }
}
