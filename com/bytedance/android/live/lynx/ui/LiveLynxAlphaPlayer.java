package com.bytedance.android.live.lynx.ui;

import X.C1123250fE8;
import X.C1904600zYN;
import X.C1904970zYy;
import X.C1905100zZB;
import X.C1FRC;
import X.C2335601GNv;
import X.C2338671GZq;
import X.C2339031GaQ;
import X.C2354571GzU;
import X.InterfaceC1904630zYQ;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import X.InterfaceC21407218jL;
import X.InterfaceC2335471GNi;
import X.InterfaceC2335641GNz;
import Y.ACallableS13S2100000_51;
import Y.ACallableS28S1100000_51;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.lynx.ui.LiveLynxAlphaPlayer;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceFrom;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.CallerThreadExecutor;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.JsonSyntaxException;
import com.lynx.react.bridge.Callback;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.image.ImageUrlRedirectUtils;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS156S1100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes48.dex */
public final class LiveLynxAlphaPlayer extends UISimpleView<C1904970zYy> {
    public static final C2335601GNv Companion = new Object() { // from class: X.1GNv
    };
    public boolean mAutoPlay;
    public DataSource mDataSource;
    public boolean mIsLoop;
    public boolean mKeepLastFrame;
    public Bitmap mLastFrame;
    public InterfaceC21407218jL mPlayerController;
    public IXResourceLoader<XResourceLoadInfo> mResourceLoader;
    public String mResourceURL;
    public int mTotalMilliseconds;
    public final C1905100zZB monitor;
    public XResourceFrom resourceFrom;
    public Set<String> supportedEvents;
    public final List<Integer> trackedMSArray;
    public final List<Integer> trackedMSSentArray;
    public boolean useResourceImg;

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onDetach() {
        super.onDetach();
        InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
        if (interfaceC21407218jL != null) {
            interfaceC21407218jL.LIZJ((ViewGroup) this.mView);
        }
    }

    private final void clearAlphaVideoStatus() {
        InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
        if (interfaceC21407218jL != null) {
            interfaceC21407218jL.LIZJ((ViewGroup) this.mView);
        }
        this.mDataSource = null;
        this.mResourceURL = "";
    }

    private final JavaOnlyMap getCommonSuccessRes() {
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putBoolean("success", true);
        javaOnlyMap.putMap("data", new JavaOnlyMap());
        return javaOnlyMap;
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onAttach() {
        super.onAttach();
        InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
        if (interfaceC21407218jL != null && this.mAutoPlay) {
            interfaceC21407218jL.LIZ((ViewGroup) this.mView);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onLayoutUpdated() {
        View view;
        super.onLayoutUpdated();
        InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
        if (interfaceC21407218jL != null && (view = interfaceC21407218jL.getView()) != null) {
            view.layout(0, 0, getWidth(), getHeight());
        }
    }

    @Override // com.lynx.tasm.behavior.ui.UIGroup, com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void destroy() {
        super.destroy();
        InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
        if (interfaceC21407218jL != null) {
            interfaceC21407218jL.LIZJ((ViewGroup) this.mView);
        }
        InterfaceC21407218jL interfaceC21407218jL2 = this.mPlayerController;
        if (interfaceC21407218jL2 != null) {
            interfaceC21407218jL2.LJIIIIZZ(null);
        }
        InterfaceC21407218jL interfaceC21407218jL3 = this.mPlayerController;
        if (interfaceC21407218jL3 != null) {
            interfaceC21407218jL3.LIZIZ(null);
        }
        this.mPlayerController = null;
        ((C1904970zYy) this.mView).setMPoster(null);
        ((C1904970zYy) this.mView).setMLastFrame(null);
    }

    @LynxProp(defaultBoolean = true, name = "autoplay")
    public final void setAutoPlay(boolean z) {
        this.mAutoPlay = z;
        T t2 = this.mView;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.live.lynx.ui.LynxAlphaVideoViewCompat");
        ((C1904970zYy) t2).setMAutoPlay(z);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public void setEvents(Map<String, EventsListener> map) {
        Set<String> setKeySet;
        super.setEvents(map);
        if (map != null) {
            setKeySet = map.keySet();
        } else {
            setKeySet = null;
        }
        this.supportedEvents = setKeySet;
    }

    @LynxProp(defaultBoolean = false, name = "keep-last-frame")
    public final void setKeepLastFrame(boolean z) {
        if (this.mKeepLastFrame != z) {
            DataSource dataSource = this.mDataSource;
            if (dataSource != null) {
                dataSource.setAutoRelease(!z);
            }
            this.mKeepLastFrame = z;
        }
    }

    @LynxProp(defaultBoolean = false, name = "loop")
    public final void setLoop(boolean z) {
        this.mIsLoop = z;
        DataSource dataSource = this.mDataSource;
        if (dataSource != null) {
            dataSource.setLoop(z);
        }
    }

    @LynxProp(name = "last-frame")
    public final void setLastFrame(final String lastFrame) {
        Intrinsics.checkNotNullParameter(lastFrame, "lastFrame");
        C1904600zYN c1904600zYN = new C1904600zYN(new ACallableS28S1100000_51(this, lastFrame, 2));
        c1904600zYN.LIZIZ(new InterfaceC1904630zYQ() { // from class: X.1GNk
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.LIZ;
                if (bitmap != null) {
                    DataSource dataSource = liveLynxAlphaPlayer.mDataSource;
                    if (dataSource != null) {
                        dataSource.setAutoRelease(true);
                    }
                    liveLynxAlphaPlayer.mLastFrame = bitmap;
                    ((C1904970zYy) liveLynxAlphaPlayer.mView).setMLastFrame(bitmap);
                    ((C1904970zYy) liveLynxAlphaPlayer.mView).setMIsShowLastFrame(true);
                }
            }
        });
        c1904600zYN.LIZ(new InterfaceC1904630zYQ() { // from class: X.1GNf
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                DataSource dataSource = this.LIZ.mDataSource;
                if (dataSource != null) {
                    dataSource.setAutoRelease(true);
                }
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set video lastFrame failed, lastFrame is ");
                sb.append(lastFrame);
                sb.append(", error msg is ");
                sb.append(obj);
                liveLynxAlphaPlayer.handleErrorMsg(StringBuilderCache.release(sb), this.LIZ.mResourceURL, -16);
            }
        });
    }

    @LynxProp(name = "poster")
    public final void setPoster(final String poster) {
        Intrinsics.checkNotNullParameter(poster, "poster");
        C1904600zYN c1904600zYN = new C1904600zYN(new ACallableS28S1100000_51(this, poster, 3));
        c1904600zYN.LIZIZ(new InterfaceC1904630zYQ() { // from class: X.0zYz
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                Bitmap bitmap = (Bitmap) obj;
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.LIZ;
                if (bitmap != null) {
                    ((C1904970zYy) liveLynxAlphaPlayer.mView).setMPoster(bitmap);
                    ((C1904970zYy) liveLynxAlphaPlayer.mView).setMIsShowPoster(true);
                    liveLynxAlphaPlayer.mView.invalidate();
                }
            }
        });
        c1904600zYN.LIZ(new InterfaceC1904630zYQ() { // from class: X.1GNg
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set video poster failed, poster is ");
                sb.append(poster);
                sb.append(", error msg is ");
                sb.append(obj);
                liveLynxAlphaPlayer.handleErrorMsg(StringBuilderCache.release(sb), this.LIZ.mResourceURL, -15);
            }
        });
    }

    @LynxProp(name = "src")
    public final void setSrc(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        clearAlphaVideoStatus();
        final String strDecode = URLDecoder.decode(ImageUrlRedirectUtils.redirectUrl(getLynxContext(), str), "UTF-8");
        Intrinsics.checkNotNull(strDecode);
        this.mResourceURL = strDecode;
        IXResourceLoader<XResourceLoadInfo> iXResourceLoader = this.mResourceLoader;
        if (iXResourceLoader != null) {
            this.resourceFrom = null;
            iXResourceLoader.loadResource(strDecode, new ALambdaS156S1100000_31(this, strDecode, 3), new Function2<Throwable, Boolean, Unit>() { // from class: com.bytedance.android.live.lynx.ui.LiveLynxAlphaPlayer$setSrc$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th, Boolean bool) {
                    Throwable throwable = th;
                    boolean zBooleanValue = bool.booleanValue();
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("failed when use resource loader to load ");
                    sb.append(this.this$0.mResourceURL);
                    sb.append(", and error msg ");
                    sb.append(throwable.getMessage());
                    String strRelease = StringBuilderCache.release(sb);
                    if (zBooleanValue) {
                        LLog.i("x-alpha-video", strRelease);
                        this.this$0.legacySetSrc(strDecode);
                    } else {
                        LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.this$0;
                        liveLynxAlphaPlayer.handleErrorMsg(strRelease, liveLynxAlphaPlayer.mResourceURL, -11);
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            legacySetSrc(strDecode);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public C1904970zYy createView(Context context) {
        InterfaceC21407218jL c2354571GzU;
        C1904970zYy c1904970zYy = new C1904970zYy(context);
        C2339031GaQ c2339031GaQ = new C2339031GaQ();
        c2339031GaQ.LIZ = context;
        c2339031GaQ.LIZIZ = c1904970zYy;
        c2339031GaQ.LIZJ = 1;
        InterfaceC21407118jK interfaceC21407118jK = new InterfaceC21407118jK() { // from class: X.1GNr
            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start action, url is ");
                sb.append(this.LIZ.mResourceURL);
                LLog.i("x-alpha-video", StringBuilderCache.release(sb));
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.LIZ;
                liveLynxAlphaPlayer.sendEvent("start", liveLynxAlphaPlayer.getVideoEventParams(1, "start video", null));
                ((C1904970zYy) this.LIZ.mView).setMIsShowPoster(false);
                T t2 = this.LIZ.mView;
                ((C1904970zYy) t2).d = null;
                t2.invalidate();
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("endAction action, url is ");
                sb.append(this.LIZ.mResourceURL);
                LLog.i("x-alpha-video", StringBuilderCache.release(sb));
                ((C1904970zYy) this.LIZ.mView).setMIsShowLastFrame(true);
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.LIZ;
                ((C1904970zYy) liveLynxAlphaPlayer.mView).setMLastFrame(liveLynxAlphaPlayer.mLastFrame);
                ((C1904970zYy) this.LIZ.mView).setMPoster(null);
                ((C1904970zYy) this.LIZ.mView).setMIsShowPoster(false);
                T t2 = this.LIZ.mView;
                ((C1904970zYy) t2).c = null;
                t2.invalidate();
                LiveLynxAlphaPlayer liveLynxAlphaPlayer2 = this.LIZ;
                liveLynxAlphaPlayer2.sendEvent("completion", liveLynxAlphaPlayer2.getVideoEventParams(2, "play video success", null));
                InterfaceC21407218jL interfaceC21407218jL = this.LIZ.mPlayerController;
                if (interfaceC21407218jL != null) {
                    interfaceC21407218jL.stop();
                }
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                Intrinsics.checkNotNullParameter(scaleType, "scaleType");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoSizeChange: videoWidth = ");
                sb.append(i);
                sb.append(" videoHeight = ");
                sb.append(i2);
                sb.append(" scaleType = ");
                sb.append(scaleType.name());
                LLog.i("x-alpha-video", StringBuilderCache.release(sb));
            }
        };
        InterfaceC21406918jI interfaceC21406918jI = new InterfaceC21406918jI() { // from class: X.1GNw
            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception e, String player) {
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(e, "e");
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failed when init media player, and player is ");
                sb.append(player);
                sb.append(", error msg is ");
                sb.append(e);
                sb.append(' ');
                liveLynxAlphaPlayer.handleErrorMsg(StringBuilderCache.release(sb), this.LIZ.mResourceURL, -8);
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String playerType, String errorInfo, boolean z) {
                Intrinsics.checkNotNullParameter(playerType, "playerType");
                Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failed when monitor: state = ");
                sb.append(z);
                sb.append(", playerType = ");
                sb.append(playerType);
                sb.append(", what = ");
                sb.append(i);
                sb.append(", extra = ");
                sb.append(i2);
                sb.append(", errorInfo = ");
                sb.append(errorInfo);
                liveLynxAlphaPlayer.handleErrorMsg(StringBuilderCache.release(sb), this.LIZ.mResourceURL, -9);
            }
        };
        try {
            c2354571GzU = ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).getCommonPlayerControllerManager().LIZ(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "cv", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init CustomPlayerImpl failed and try to use DefaultSystemPlayer, the exception is ");
            sb.append(e);
            handleErrorMsg(StringBuilderCache.release(sb), this.mResourceURL, -10);
            c2354571GzU = new C2354571GzU(c2339031GaQ, new C1FRC());
        }
        this.mPlayerController = c2354571GzU;
        if (c2354571GzU != null) {
            c2354571GzU.LJIIIIZZ(interfaceC21407118jK);
        }
        InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
        if (interfaceC21407218jL != null) {
            interfaceC21407218jL.LIZIZ(interfaceC21406918jI);
        }
        InterfaceC21407218jL interfaceC21407218jL2 = this.mPlayerController;
        if (interfaceC21407218jL2 != null) {
            interfaceC21407218jL2.LJFF(new InterfaceC2335641GNz() { // from class: X.1GNt
                @Override // X.InterfaceC2335641GNz
                public final void onProgress(long j) {
                    int duration;
                    try {
                        LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.a;
                        InterfaceC21407218jL interfaceC21407218jL3 = liveLynxAlphaPlayer.mPlayerController;
                        if (interfaceC21407218jL3 != null) {
                            duration = interfaceC21407218jL3.getDuration();
                        } else {
                            duration = 0;
                        }
                        liveLynxAlphaPlayer.mTotalMilliseconds = duration;
                        int size = this.a.trackedMSSentArray.size();
                        if (size < this.a.trackedMSArray.size()) {
                            LiveLynxAlphaPlayer liveLynxAlphaPlayer2 = this.a;
                            int iIntValue = liveLynxAlphaPlayer2.trackedMSArray.get(liveLynxAlphaPlayer2.trackedMSSentArray.size()).intValue();
                            if (iIntValue <= j) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("send trackedMSCount is ");
                                sb2.append(size);
                                sb2.append(", trackedMS is ");
                                sb2.append(iIntValue);
                                sb2.append(", progress is ");
                                sb2.append(j);
                                LLog.i("x-alpha-video", StringBuilderCache.release(sb2));
                                JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
                                JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                                javaOnlyMap.putMap("detail", javaOnlyMap2);
                                javaOnlyMap2.putInt("subscribedMillisecond", iIntValue);
                                LiveLynxAlphaPlayer liveLynxAlphaPlayer3 = this.a;
                                liveLynxAlphaPlayer3.sendEvent("update", liveLynxAlphaPlayer3.getVideoEventParams(1, "", javaOnlyMap));
                                this.a.trackedMSSentArray.add(Integer.valueOf(iIntValue));
                            }
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.l.ly.ui.LiveLynxAlphaPlayer$createView$1", "onProgress", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        LLog.e("x-alpha-video", e2.toString());
                    }
                }
            }, 5L);
        }
        return c1904970zYy;
    }

    public final DataSource applyConfig(String str) throws Throwable {
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("config.json");
        BufferedReader bufferedReader = new BufferedReader(new FileReader(StringBuilderCache.release(sb2)));
        while (true) {
            Throwable th = null;
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append("\n");
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.b.a.l.ly.ui.liv27", "app1con", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th2;
                } catch (Throwable th4) {
                    th = th4;
                    th = th2;
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th;
                }
            }
        }
        CloseableKt.closeFinally(bufferedReader, null);
        try {
            C2338671GZq c2338671GZq = (C2338671GZq) GsonProtectorUtils.fromJson(C1123250fE8.LIZ, sb.toString(), C2338671GZq.class);
            if (c2338671GZq != null) {
                DataSource dataSource = new DataSource();
                if (c2338671GZq.LIZ != null) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(str);
                    sb3.append(c2338671GZq.LIZ.LIZ);
                    DataSource.DataInfo dataInfo = new DataSource.DataInfo(StringBuilderCache.release(sb3));
                    dataInfo.setScaleType(c2338671GZq.LIZ.LIZIZ);
                    dataInfo.setVersion(c2338671GZq.LIZ.LIZJ);
                    dataInfo.setTotalFrame(c2338671GZq.LIZ.LIZLLL);
                    dataInfo.setVideoWidth(c2338671GZq.LIZ.LJI);
                    dataInfo.setVideoHeight(c2338671GZq.LIZ.LJII);
                    dataInfo.setActualWidth(c2338671GZq.LIZ.LJ);
                    dataInfo.setActualHeight(c2338671GZq.LIZ.LJFF);
                    dataInfo.setAlphaArea(c2338671GZq.LIZ.LJIIIIZZ);
                    dataInfo.setRgbArea(c2338671GZq.LIZ.LJIIIZ);
                    dataInfo.setMasks(c2338671GZq.LIZ.LJIIJ);
                    dataSource.setPortraitDataInfo(dataInfo);
                }
                if (c2338671GZq.LIZIZ != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(str);
                    sb4.append(c2338671GZq.LIZIZ.LIZ);
                    DataSource.DataInfo dataInfo2 = new DataSource.DataInfo(StringBuilderCache.release(sb4));
                    dataInfo2.setScaleType(c2338671GZq.LIZIZ.LIZIZ);
                    dataInfo2.setVersion(c2338671GZq.LIZIZ.LIZJ);
                    dataInfo2.setTotalFrame(c2338671GZq.LIZIZ.LIZLLL);
                    dataInfo2.setVideoWidth(c2338671GZq.LIZIZ.LJI);
                    dataInfo2.setVideoHeight(c2338671GZq.LIZIZ.LJII);
                    dataInfo2.setActualWidth(c2338671GZq.LIZIZ.LJ);
                    dataInfo2.setActualHeight(c2338671GZq.LIZIZ.LJFF);
                    dataInfo2.setAlphaArea(c2338671GZq.LIZIZ.LJIIIIZZ);
                    dataInfo2.setRgbArea(c2338671GZq.LIZIZ.LJIIIZ);
                    dataInfo2.setMasks(c2338671GZq.LIZIZ.LJIIJ);
                    dataSource.setLandscapeDataInfo(dataInfo2);
                }
                Object obj = getProps().get("keep-last-frame");
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(obj, bool)) {
                    dataSource.setAutoRelease(false);
                }
                if (Intrinsics.areEqual(getProps().get("loop"), bool)) {
                    dataSource.setLoop(true);
                }
                return dataSource;
            }
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "app1con", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("parse config.json failed, error msg is ");
            sb5.append(e);
            handleErrorMsg(StringBuilderCache.release(sb5), this.mResourceURL, -3);
        }
        handleErrorMsg("fileModel is null", this.mResourceURL, -14);
        return null;
    }

    public final void legacySetSrc(final String str) {
        try {
            this.useResourceImg = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("legacySetSrc, directUrl is ");
            sb.append(str);
            LLog.i("x-alpha-video", StringBuilderCache.release(sb));
            if (str != null) {
                final Uri uri = Uri.parse(str);
                this.mDataSource = null;
                String scheme = uri.getScheme();
                if (scheme != null) {
                    int iHashCode = scheme.hashCode();
                    if (iHashCode != 3143036) {
                        if (iHashCode != 3213448) {
                            if (iHashCode != 99617003 || !scheme.equals("https")) {
                                return;
                            }
                        } else if (!scheme.equals("http")) {
                            return;
                        }
                        if (StringsKt__StringsJVMKt.endsWith$default(str, ".zip", false, 2, null)) {
                            DownloadTask downloadTaskWith = BaseDownloader.with(getLynxContext());
                            downloadTaskWith.url(str);
                            downloadTaskWith.name(uri.getLastPathSegment());
                            downloadTaskWith.savePath(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(getLynxContext().getApplicationContext()).getAbsolutePath());
                            downloadTaskWith.monitorScene("live_gift_lynx_alpha_player");
                            downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0qa5
                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onSuccessed(DownloadInfo downloadInfo) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("download resource success, and directUrl is ");
                                    sb2.append(str);
                                    LLog.i("x-alpha-video", StringBuilderCache.release(sb2));
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(this.getLynxContext().getApplicationContext()).getAbsolutePath());
                                    sb3.append('/');
                                    sb3.append(uri.getLastPathSegment());
                                    this.resolveResAndTryPlay(StringBuilderCache.release(sb3), str);
                                }

                                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                                public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("download resource failed and resource is ");
                                    sb2.append(str);
                                    sb2.append(", error msg is ");
                                    sb2.append(baseException);
                                    String strRelease = StringBuilderCache.release(sb2);
                                    LiveLynxAlphaPlayer liveLynxAlphaPlayer = this;
                                    liveLynxAlphaPlayer.handleErrorMsg(strRelease, liveLynxAlphaPlayer.mResourceURL, -12);
                                    this.getLynxContext().reportResourceError(strRelease);
                                }
                            });
                            downloadTaskWith.download();
                            return;
                        }
                        handleErrorMsg("resource type is not support", this.mResourceURL, -13);
                        return;
                    }
                    if (scheme.equals("file")) {
                        try {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(uri.getPath());
                            sb2.append('/');
                            this.mDataSource = applyConfig(StringBuilderCache.release(sb2));
                            sendEvent("ready", getVideoEventParams(1, "load resource success", null));
                            if (this.mDataSource != null && this.mAutoPlay) {
                                InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
                                if (interfaceC21407218jL != null) {
                                    interfaceC21407218jL.LIZ((ViewGroup) this.mView);
                                }
                                InterfaceC21407218jL interfaceC21407218jL2 = this.mPlayerController;
                                if (interfaceC21407218jL2 != null) {
                                    interfaceC21407218jL2.LJI(this.mDataSource);
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "lesesr", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("parse config.json failed, resource is ");
                            sb3.append(str);
                            sb3.append(", error msg is ");
                            sb3.append(e);
                            handleErrorMsg(StringBuilderCache.release(sb3), this.mResourceURL, -3);
                        }
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.ly.ui.liv27", "lesesr", "java/lang/Exception", ProfileManager.VERSION);
            LLog.e("x-alpha-video", e2.toString());
        }
    }

    public final void resolveResAndTryPlay(String str, String str2) {
        C1904600zYN c1904600zYN = new C1904600zYN(new ACallableS13S2100000_51(str, str2, this, 1));
        c1904600zYN.LIZIZ(new InterfaceC1904630zYQ() { // from class: X.1GNl
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                String str3 = (String) obj;
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.LIZ;
                if (str3 == "success") {
                    liveLynxAlphaPlayer.sendEvent("ready", liveLynxAlphaPlayer.getVideoEventParams(1, "load resource success", null));
                    if (liveLynxAlphaPlayer.mDataSource != null && liveLynxAlphaPlayer.mAutoPlay) {
                        InterfaceC21407218jL interfaceC21407218jL = liveLynxAlphaPlayer.mPlayerController;
                        if (interfaceC21407218jL != null) {
                            interfaceC21407218jL.LIZ((ViewGroup) liveLynxAlphaPlayer.mView);
                        }
                        InterfaceC21407218jL interfaceC21407218jL2 = liveLynxAlphaPlayer.mPlayerController;
                        if (interfaceC21407218jL2 != null) {
                            interfaceC21407218jL2.LJI(liveLynxAlphaPlayer.mDataSource);
                            return;
                        }
                        return;
                    }
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown exception, ");
                sb.append(str3);
                liveLynxAlphaPlayer.handleErrorMsg(StringBuilderCache.release(sb), liveLynxAlphaPlayer.mResourceURL, -6);
            }
        });
        c1904600zYN.LIZ(new InterfaceC1904630zYQ() { // from class: X.1GNh
            @Override // X.InterfaceC1904630zYQ
            public final void onResult(Object obj) {
                LiveLynxAlphaPlayer liveLynxAlphaPlayer = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown exception, ");
                sb.append(obj);
                liveLynxAlphaPlayer.handleErrorMsg(StringBuilderCache.release(sb), this.LIZ.mResourceURL, -6);
            }
        });
    }

    public final void sendEvent(final String str, final Map<String, Object> map) {
        LynxContext lynxContext;
        EventEmitter eventEmitter;
        Set<String> set = this.supportedEvents;
        if (set != null && set.contains(str) && (lynxContext = getLynxContext()) != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            final int sign = getSign();
            eventEmitter.sendCustomEvent(new LynxCustomEvent(str, sign) { // from class: X.0akX
                @Override // com.lynx.tasm.event.LynxCustomEvent
                public final Map<String, Object> eventParams() {
                    return map;
                }
            });
        }
    }

    @LynxUIMethod
    public final void getDuration(ReadableMap params, Callback callback) {
        int duration;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && this.mPlayerController != null) {
            try {
                javaOnlyMap.putBoolean("success", true);
                InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
                if (interfaceC21407218jL != null) {
                    duration = interfaceC21407218jL.getDuration();
                } else {
                    duration = 0;
                }
                JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                javaOnlyMap2.putInt("duration", duration);
                javaOnlyMap.putMap("data", javaOnlyMap2);
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "gdu", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void isPlaying(ReadableMap params, Callback callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && this.mPlayerController != null) {
            try {
                javaOnlyMap.putBoolean("success", true);
                InterfaceC21407218jL interfaceC21407218jL = this.mPlayerController;
                if (interfaceC21407218jL != null && interfaceC21407218jL.isPlaying()) {
                    z = true;
                } else {
                    z = false;
                }
                JavaOnlyMap javaOnlyMap2 = new JavaOnlyMap();
                javaOnlyMap2.putBoolean("isPlaying", z);
                javaOnlyMap.putMap("data", javaOnlyMap2);
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "ispla2", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void pause(ReadableMap params, Callback callback) {
        InterfaceC21407218jL interfaceC21407218jL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && (interfaceC21407218jL = this.mPlayerController) != null) {
            try {
                interfaceC21407218jL.pause();
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "pau", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void release(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap commonSuccessRes = getCommonSuccessRes();
        if (this.mView != 0 && this.mPlayerController != null) {
            try {
                callback.invoke(0, commonSuccessRes);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "rel", "java/lang/Exception", ProfileManager.VERSION);
                commonSuccessRes.putString("message:", e.getMessage());
                callback.invoke(1, commonSuccessRes);
                return;
            }
        }
        commonSuccessRes.putString("message", "view is not exist");
        callback.invoke(1, commonSuccessRes);
    }

    public final void requestBitmapSync(String url, final InterfaceC2335471GNi callback) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strRedirectUrl = ImageUrlRedirectUtils.redirectUrl(getLynxContext(), url);
        Intrinsics.checkNotNullExpressionValue(strRedirectUrl, "redirectUrl(...)");
        final com.facebook.datasource.DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.parse(strRedirectUrl)).build(), "x-alpha-video");
        if (dataSourceFetchDecodedImage == null) {
            callback.onFailed();
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        BaseBitmapDataSubscriber baseBitmapDataSubscriber = new BaseBitmapDataSubscriber() { // from class: X.1GZv
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(com.facebook.datasource.DataSource<CloseableReference<CloseableImage>> dataSource) {
                callback.onFailed();
                if (dataSource != null) {
                    dataSource.close();
                }
                countDownLatch.countDown();
            }

            @Override // com.facebook.imagepipeline.datasource.BaseBitmapDataSubscriber
            public final void onNewResultImpl(Bitmap bitmap) {
                if (dataSourceFetchDecodedImage.isFinished() && bitmap != null) {
                    callback.onSuccess(bitmap.copy(bitmap.getConfig(), true));
                    dataSourceFetchDecodedImage.close();
                }
                countDownLatch.countDown();
            }
        };
        dataSourceFetchDecodedImage.subscribe(baseBitmapDataSubscriber, CallerThreadExecutor.getInstance());
        try {
            if (!countDownLatch.await(3L, TimeUnit.SECONDS)) {
                baseBitmapDataSubscriber.onFailure(dataSourceFetchDecodedImage);
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "rebitsy", "java/lang/InterruptedException", ProfileManager.VERSION);
            baseBitmapDataSubscriber.onFailure(dataSourceFetchDecodedImage);
        }
    }

    @LynxUIMethod
    public final void resume(ReadableMap params, Callback callback) {
        InterfaceC21407218jL interfaceC21407218jL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap commonSuccessRes = getCommonSuccessRes();
        if (this.mView != 0 && (interfaceC21407218jL = this.mPlayerController) != null && !interfaceC21407218jL.isPlaying()) {
            try {
                InterfaceC21407218jL interfaceC21407218jL2 = this.mPlayerController;
                if (interfaceC21407218jL2 != null) {
                    interfaceC21407218jL2.LIZ((ViewGroup) this.mView);
                }
                InterfaceC21407218jL interfaceC21407218jL3 = this.mPlayerController;
                if (interfaceC21407218jL3 != null) {
                    interfaceC21407218jL3.resume();
                }
                callback.invoke(0, commonSuccessRes);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "res3", "java/lang/Exception", ProfileManager.VERSION);
                commonSuccessRes.putString("message:", e.getMessage());
                callback.invoke(1, commonSuccessRes);
                return;
            }
        }
        commonSuccessRes.putString("message", "view is not exist");
        callback.invoke(1, commonSuccessRes);
    }

    @LynxUIMethod
    public final void stop(ReadableMap params, Callback callback) {
        InterfaceC21407218jL interfaceC21407218jL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && (interfaceC21407218jL = this.mPlayerController) != null) {
            try {
                interfaceC21407218jL.stop();
                callback.invoke(0, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "sto", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    @LynxUIMethod
    public final void subscribeUpdateEvent(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.getInt("ms");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeUpdateEvent: ");
        sb.append(i);
        LLog.i("x-alpha-video", StringBuilderCache.release(sb));
        if (!this.trackedMSArray.contains(Integer.valueOf(i))) {
            this.trackedMSArray.add(Integer.valueOf(i));
            List<Integer> list = this.trackedMSArray;
            if (list.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new Comparator() { // from class: X.02BS
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t2, T t3) {
                        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((Number) t2).intValue()), Integer.valueOf(((Number) t3).intValue()));
                    }
                });
            }
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("already subscribeUpdateEvent with ");
        sb2.append(i);
        sb2.append(" milliseconds");
        callback.invoke(1, StringBuilderCache.release(sb2));
    }

    @LynxUIMethod
    public final void unsubscribeUpdateEvent(ReadableMap params, Callback callback) {
        Intrinsics.checkNotNullParameter(params, "params");
        int i = params.getInt("ms");
        if (this.trackedMSArray.contains(Integer.valueOf(i))) {
            this.trackedMSArray.remove(Integer.valueOf(i));
            if (callback != null) {
                callback.invoke(0);
                return;
            }
            return;
        }
        if (callback == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" milliseconds is not subscribed");
        callback.invoke(1, StringBuilderCache.release(sb));
    }

    @LynxUIMethod
    public final void play(ReadableMap params, Callback callback) {
        InterfaceC21407218jL interfaceC21407218jL;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        if (this.mView != 0 && (interfaceC21407218jL = this.mPlayerController) != null) {
            try {
                if (!interfaceC21407218jL.isPlaying() && this.mDataSource != null) {
                    InterfaceC21407218jL interfaceC21407218jL2 = this.mPlayerController;
                    if (interfaceC21407218jL2 != null) {
                        interfaceC21407218jL2.LIZ((ViewGroup) this.mView);
                    }
                    InterfaceC21407218jL interfaceC21407218jL3 = this.mPlayerController;
                    if (interfaceC21407218jL3 != null) {
                        interfaceC21407218jL3.LJI(this.mDataSource);
                    }
                    callback.invoke(0, javaOnlyMap);
                    return;
                }
                callback.invoke(1, javaOnlyMap);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ly.ui.liv27", "pl", "java/lang/Exception", ProfileManager.VERSION);
                javaOnlyMap.putString("message:", e.getMessage());
                callback.invoke(1, javaOnlyMap);
                return;
            }
        }
        javaOnlyMap.putString("message", "view is not exist");
        callback.invoke(1, javaOnlyMap);
    }

    public final Map<String, Object> getVideoEventParams(int i, String str, JavaOnlyMap javaOnlyMap) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("code", Integer.valueOf(i));
        linkedHashMap.put("msg", str);
        if (javaOnlyMap != null) {
            linkedHashMap.put("data", javaOnlyMap);
        }
        return linkedHashMap;
    }

    public final void handleErrorMsg(String str, String str2, int i) {
        sendEvent("error", getVideoEventParams(i, str, null));
        this.monitor.LIZ(i, str2, str);
        LLog.e("x-alpha-video", str);
    }
}
