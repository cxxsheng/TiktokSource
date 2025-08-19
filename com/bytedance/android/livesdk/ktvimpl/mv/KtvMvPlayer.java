package com.bytedance.android.livesdk.ktvimpl.mv;

import X.AbstractC658040Pkl;
import X.C0INW;
import X.C0QYN;
import X.C1631590sS2;
import X.C470220IPh;
import X.C652010Pb2;
import X.C656390Pi6;
import X.C657720PkF;
import X.C657910PkY;
import X.C657930Pka;
import X.C658010Pki;
import X.C668970Q5s;
import X.InterfaceC654430Pew;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvPlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.DataSource;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVidItemListener;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.utils.Error;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS289S0300000_15;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class KtvMvPlayer extends AbstractC658040Pkl<KtvMvPlayer> implements InterfaceC654430Pew {
    public static final /* synthetic */ int A = 0;
    public String g;
    public int h;
    public final int i;
    public final boolean j;
    public Function1<? super Integer, Unit> k;
    public Function2<? super Boolean, ? super Long, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public final String f6777m;
    public Long n;
    public final boolean o;
    public final Function1<? super Integer, Unit> p;
    public final ArrayList<Function1<Integer, Unit>> q;
    public final ArrayList<Function1<C656390Pi6, Unit>> r;
    public final C658010Pki s;

    /* renamed from: t, reason: collision with root package name */
    public final C657930Pka f6778t;
    public final CopyOnWriteArrayList<String> u;
    public final C470220IPh v;
    public final C0INW w;
    public final Lazy x;
    public Disposable y;
    public final boolean z;

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void LIZLLL() {
        LJIILLIIL();
    }

    @Override // X.AbstractC658040Pkl
    public final void LJIIIZ() {
        LJIJI();
    }

    @Override // X.InterfaceC654430Pew
    public final Function2<Boolean, Long, Unit> getOneDrawCallback() {
        return this.l;
    }

    @Override // X.InterfaceC654460Pez
    public final String getTypeName() {
        return this.f6777m;
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void stop() {
        LJIILLIIL().stop();
    }

    @Override // X.AbstractC658040Pkl
    public final int LJII() {
        return LJIILLIIL().getDuration();
    }

    public final String LJIILL() {
        return LJIILLIIL().getVideoID();
    }

    public final TTVideoEngine LJIILLIIL() {
        return (TTVideoEngine) this.x.getValue();
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final boolean isPlaying() {
        if (LJIILLIIL().getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void pause() {
        LJIILLIIL().pause();
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void start() {
        LJIILLIIL().play();
        LJIJJLI();
    }

    public final void LJIIL() {
        if (this.j) {
            ArrayList arrayList = new ArrayList(this.u);
            this.u.clear();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                TTVideoEngine.cancelPreloadTaskByVideoId((String) it.next());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI() {
        /*
            r2 = this;
            java.lang.String r0 = r2.LJIILL()
            if (r0 == 0) goto L20
            java.lang.String r1 = r2.LJIILL()
            java.lang.String r0 = "getCurrentVid(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length()
            if (r0 <= 0) goto L20
        L15:
            com.ss.ttvideoengine.TTVideoEngine r0 = r2.LJIILLIIL()
            r0.play()
            r2.LJIJJLI()
        L1f:
            return
        L20:
            com.ss.ttvideoengine.TTVideoEngine r0 = r2.LJIILLIIL()
            boolean r0 = r0.isPrepared()
            if (r0 == 0) goto L1f
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.mv.KtvMvPlayer.LJIJI():void");
    }

    public final void LJIJJLI() {
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        if (KtvSettingHelper.LJIJJLI() && this.q.isEmpty()) {
            return;
        }
        this.y = C1631590sS2.LIZIZ(0L, 500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 636), 294));
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void release() {
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        if (KtvSettingHelper.LJIILIIL().booleanValue()) {
            LJIILLIIL().setSurfaceHolder(null);
        }
        LJIILLIIL().setVideoEngineCallback(null);
        LJIILLIIL().setDataSource(new DataSource() { // from class: X.0INX
            @Override // com.ss.ttvideoengine.DataSource
            public final String apiForFetcher(Map<String, String> map, int i) {
                return "";
            }
        });
        LJIILLIIL().release();
        this.q.clear();
        this.r.clear();
        LJIIL();
    }

    @Override // X.InterfaceC654430Pew
    public final void setOneDrawCallback(Function2<? super Boolean, ? super Long, Unit> function2) {
        this.l = function2;
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setDataSource(String str) {
        LJIILLIIL().setDirectURL(str);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setLooping(boolean z) {
        LJIILLIIL().setLooping(z);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void setSurface(Surface surface) {
        LJIILLIIL().setSurface(surface);
    }

    @Override // X.AbstractC658040Pkl
    public final void LJIIIIZZ(Function1<? super Integer, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.q.remove(cb);
    }

    @Override // X.AbstractC658040Pkl
    public final void LJIIJ(Function1<? super Integer, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.q.add(cb);
    }

    @Override // X.AbstractC658040Pkl
    public final void LJIIJJI(Function1<? super C656390Pi6, Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.r.add(cb);
    }

    public final void LJIJJ(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        LJIILLIIL().setSurfaceHolder(holder);
    }

    @Override // X.C658060Pkn, X.InterfaceC2354601GzX
    public final void seekTo(int i) {
        LJIILLIIL().seekTo(i, this.s);
    }

    public static String LJIILJJIL(String str) {
        String str2 = String.format("https://open.bytedanceapi.com/?%s", str);
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        return str2;
    }

    public final void LJIILIIL(String vId) {
        Intrinsics.checkNotNullParameter(vId, "vId");
        if (this.u.contains(vId) && this.j) {
            C652010Pb2.LIZLLL("cancelPreload");
            TTVideoEngine.cancelPreloadTaskByVideoId(vId);
            this.u.remove(vId);
        }
    }

    public final void LJIL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateScaleType:");
        sb.append(i);
        sb.append("--");
        sb.append(this.h);
        C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
        if (this.h != i) {
            this.h = i;
            LJIILLIIL().setIntOption(4, i);
        }
    }

    public final void LJIJ(C657910PkY request) {
        Intrinsics.checkNotNullParameter(request, "request");
        C652010Pb2.LIZLLL("requestPlay：" + request);
        String str = request.LIZJ;
        if (TextUtils.isEmpty(str)) {
            LJIILLIIL().setDirectURL(request.LIZ);
        } else {
            File file = new File(str);
            if (!file.exists()) {
                try {
                    file.mkdirs();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.mv.ktv7", "repl", "java/lang/Exception", ProfileManager.VERSION);
                    C652010Pb2.LJ("mkdirs mv file fail");
                }
            }
            LJIILLIIL().setDirectUrlUseDataLoader(request.LIZ, request.LIZIZ);
        }
        this.g = request.LIZ;
        this.n = Long.valueOf(System.currentTimeMillis());
        LJIILLIIL().play();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0Pki] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.0Pka] */
    public KtvMvPlayer(Context context, HashMap<Integer, Integer> map) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = 2;
        ReadOnlyProperty readOnlyProperty = C668970Q5s.LLLJIL;
        KProperty<?>[] kPropertyArr = C668970Q5s.LIZ;
        this.i = ((Number) readOnlyProperty.getValue(null, kPropertyArr[176])).intValue();
        this.j = ((Boolean) C668970Q5s.G.getValue(null, kPropertyArr[265])).booleanValue();
        this.f6777m = "mv";
        this.o = ((Boolean) C668970Q5s.H.getValue(null, kPropertyArr[266])).booleanValue();
        this.p = new ALambdaS888S0100000_4(this, 52);
        this.q = new ArrayList<>();
        this.r = new ArrayList<>();
        this.s = new SeekCompletionListener() { // from class: X.0Pki
            @Override // com.ss.ttvideoengine.SeekCompletionListener
            public final void onCompletion(boolean z) {
            }
        };
        this.f6778t = new C0QYN() { // from class: X.0Pka
            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepare(TTVideoEngine tTVideoEngine) {
                C652010Pb2.LIZLLL("onPrepare");
            }

            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                C652010Pb2.LIZLLL("onPrepared");
                KtvMvPlayer ktvMvPlayer = this.a;
                InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = ktvMvPlayer.d;
                if (interfaceC657990Pkg != 0) {
                    interfaceC657990Pkg.LIZ(ktvMvPlayer);
                }
                if (tTVideoEngine != null) {
                    int duration = tTVideoEngine.getDuration();
                    Iterator<Function1<C656390Pi6, Unit>> it = this.a.r.iterator();
                    while (it.hasNext()) {
                        it.next().invoke(new C656390Pi6(duration));
                    }
                }
            }

            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoStatusException(int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoStatusException:");
                sb.append(i);
                C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
                Disposable disposable = this.a.y;
                if (disposable != null) {
                    disposable.dispose();
                }
                KtvMvPlayer ktvMvPlayer = this.a;
                ktvMvPlayer.g = null;
                InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = ktvMvPlayer.e;
                if (interfaceC657970Pke != 0) {
                    interfaceC657970Pke.LIZ(i, i, "onVideoStatusException", ktvMvPlayer);
                }
            }

            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onError(Error error) {
                int i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError:");
                sb.append(error);
                C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
                Disposable disposable = this.a.y;
                if (disposable != null) {
                    disposable.dispose();
                }
                KtvMvPlayer ktvMvPlayer = this.a;
                String str = null;
                ktvMvPlayer.g = null;
                InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = ktvMvPlayer.e;
                if (interfaceC657970Pke != 0) {
                    int i2 = 0;
                    if (error != null) {
                        i = error.code;
                        i2 = error.internalCode;
                    } else {
                        i = 0;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("play error:");
                    if (error != null) {
                        str = error.description;
                    }
                    sb2.append(str);
                    interfaceC657970Pke.LIZ(i, i2, StringBuilderCache.release(sb2), ktvMvPlayer);
                }
            }

            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onRenderStart(TTVideoEngine tTVideoEngine) {
                String videoID;
                Long l = this.a.n;
                if (l != null) {
                    long jLongValue = l.longValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("render duration:");
                    sb.append(System.currentTimeMillis() - jLongValue);
                    C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRenderStart, vid: ");
                if (tTVideoEngine != null) {
                    videoID = tTVideoEngine.getVideoID();
                } else {
                    videoID = null;
                }
                sb2.append(videoID);
                C652010Pb2.LIZLLL(StringBuilderCache.release(sb2));
                KtvMvPlayer ktvMvPlayer = this.a;
                InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf = ktvMvPlayer.f;
                if (interfaceC657980Pkf != 0) {
                    interfaceC657980Pkf.LIZ(ktvMvPlayer);
                }
                this.a.LJIJJLI();
            }

            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoURLRouteFailed(Error error, String str) {
                this.a.g = null;
            }

            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
                if (i == 100) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onBufferingUpdate");
                    sb.append(i);
                    C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
                }
            }

            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onFrameDraw(int i, Map<Object, Object> map2) {
                Function2<? super Boolean, ? super Long, Unit> function2 = this.a.l;
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
                    this.a.l = null;
                }
            }

            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                KtvMvPlayer ktvMvPlayer;
                InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlaybackStateChanged:");
                sb.append(i);
                C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
                if (i == 0 && (interfaceC657960Pkd = (ktvMvPlayer = this.a).c) != 0) {
                    interfaceC657960Pkd.LIZ(ktvMvPlayer);
                }
                Function1<? super Integer, Unit> function1 = this.a.k;
                if (function1 != null) {
                    function1.invoke(Integer.valueOf(i));
                }
            }

            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onBufferStart(int i, int i2, int i3) {
                C652010Pb2.LIZLLL("onBufferStart");
            }

            @Override // X.C0QYN, com.ss.ttvideoengine.VideoEngineCallback
            public final void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map<Integer, String> map2) {
                Function2<? super Boolean, ? super Long, Unit> function2 = this.a.l;
                if (function2 != null) {
                    function2.invoke(Boolean.FALSE, Long.valueOf(System.currentTimeMillis()));
                    this.a.l = null;
                }
            }
        };
        this.u = new CopyOnWriteArrayList<>();
        this.v = C470220IPh.a;
        this.w = C0INW.a;
        this.x = LazyKt__LazyJVMKt.lazy(new ALambdaS289S0300000_15(context, (Context) this, (KtvMvPlayer) map, (HashMap<Integer, Integer>) 19));
        this.z = ((Boolean) C668970Q5s.LLJLILLLLZIIL.getValue(null, kPropertyArr[152])).booleanValue();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Pkh] */
    public final PreloaderVidItem LJIIZILJ(final C657720PkF request, Long l, final IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(request, "request");
        if (!TTVideoEngine.dataLoaderIsRunning()) {
            try {
                TTVideoEngine.startDataLoader(this.b.getApplicationContext());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.mv.ktv7", "chmdllau", "java/lang/Exception", ProfileManager.VERSION);
                C652010Pb2.LJ("checkMDLLaunch fail");
            }
        }
        String str = request.LIZ;
        Resolution resolution = Resolution.High;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = this.i * 1024;
        }
        PreloaderVidItem preloaderVidItem = new PreloaderVidItem(str, resolution, jLongValue, false);
        preloaderVidItem.mApiVersion = 2;
        preloaderVidItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.0Pkb
            @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
            public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                Integer numValueOf;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preload callback key:id:");
                sb.append(request.LIZ);
                sb.append("--");
                Error error = null;
                String str2 = null;
                String str3 = null;
                if (preLoaderItemCallBackInfo != null) {
                    numValueOf = Integer.valueOf(preLoaderItemCallBackInfo.getKey());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
                IPreLoaderItemCallBackListener iPreLoaderItemCallBackListener2 = iPreLoaderItemCallBackListener;
                if (iPreLoaderItemCallBackListener2 != null) {
                    iPreLoaderItemCallBackListener2.preloadItemInfo(preLoaderItemCallBackInfo);
                }
                if (preLoaderItemCallBackInfo != null) {
                    if (preLoaderItemCallBackInfo.getKey() == 2) {
                        String str4 = request.LIZ;
                        DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = preLoaderItemCallBackInfo.preloadDataInfo;
                        if (dataLoaderTaskProgressInfo != null) {
                            str2 = dataLoaderTaskProgressInfo.mVideoId;
                        }
                        Intrinsics.areEqual(str4, str2);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("preload success:");
                        sb2.append(request.LIZLLL);
                        C652010Pb2.LIZLLL(StringBuilderCache.release(sb2));
                        this.u.remove(request.LIZ);
                        return;
                    }
                    if (preLoaderItemCallBackInfo.getKey() == 6) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("preload info:");
                        DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo2 = preLoaderItemCallBackInfo.preloadDataInfo;
                        if (dataLoaderTaskProgressInfo2 != null) {
                            str3 = dataLoaderTaskProgressInfo2.mLocalFilePath;
                        }
                        sb3.append(str3);
                        C652010Pb2.LIZLLL(StringBuilderCache.release(sb3));
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("preload info,size:");
                        sb4.append(preLoaderItemCallBackInfo.videoPreloadSize);
                        C652010Pb2.LIZLLL(StringBuilderCache.release(sb4));
                        return;
                    }
                    if (preLoaderItemCallBackInfo.getKey() != 3) {
                        return;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("preload error ");
                    if (preLoaderItemCallBackInfo != null) {
                        error = preLoaderItemCallBackInfo.preloadError;
                    }
                    sb5.append(error);
                    C652010Pb2.LIZLLL(StringBuilderCache.release(sb5));
                    this.u.remove(request.LIZ);
                }
            }
        });
        preloaderVidItem.mListener = new PreloaderVidItemListener() { // from class: X.0Pkc
            @Override // com.ss.ttvideoengine.PreloaderVidItemListener
            public final void onUsingUrlInfos(List<VideoInfo> list) {
                if (list != null && list.isEmpty()) {
                    return;
                }
                C652010Pb2.LJ("onUsingUrlInfos url is null");
            }

            @Override // com.ss.ttvideoengine.PreloaderVidItemListener
            public final String authString(String str2, int i) {
                String str3 = request.LIZIZ;
                if (str3 == null) {
                    return "";
                }
                return str3;
            }

            @Override // com.ss.ttvideoengine.PreloaderVidItemListener
            public final String apiString(Map<String, String> map, String str2, int i) {
                KtvMvPlayer ktvMvPlayer = this.LIZ;
                String str3 = request.LIZIZ;
                ktvMvPlayer.getClass();
                return KtvMvPlayer.LJIILJJIL(str3);
            }
        };
        if (request.LIZLLL == null) {
            final String str2 = request.LIZ;
            request.LIZLLL = new Object(str2) { // from class: X.0Pkh
                {
                    Intrinsics.checkNotNullParameter(str2, "vId");
                }
            };
        }
        this.u.add(request.LIZ);
        TTVideoEngine.addTask(preloaderVidItem);
        return preloaderVidItem;
    }
}
