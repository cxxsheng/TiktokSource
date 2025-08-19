package X;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20733415xx implements InterfaceC20726015wl {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public InterfaceC20725615wh LJII;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final PthreadHandlerThreadV2 LJIIL;
    public final TransmitHandler LJIILIIL;
    public final HandlerC20733715y0 LJIILL;
    public final C20733515xy LJIILLIIL;
    public final LinkedBlockingDeque<AbstractC20734715yA> LIZ = new LinkedBlockingDeque<>();
    public final LinkedList<AbstractC20734715yA> LIZIZ = new LinkedList<>();
    public final LinkedList<AbstractC20734715yA> LIZJ = new LinkedList<>();
    public final LinkedList<AbstractC20734715yA> LIZLLL = new LinkedList<>();
    public final LinkedList<AbstractC20734715yA> LJ = new LinkedList<>();
    public int LJFF = 10;
    public int LJI = 0;
    public boolean LJIIIIZZ = true;
    public int LJIIJJI = 3000;
    public final HashMap<String, Integer> LJIILJJIL = new HashMap<>();

    @Override // X.InterfaceC20726015wl
    public final void finish() {
        this.LJIIL.quit();
    }

    public final void LIZIZ() {
        int size = this.LIZJ.size() + this.LIZLLL.size() + this.LJ.size();
        if (QmiHandler.hasMessages2(this.LJIILL, 1)) {
            QmiHandler.removeMessages2(this.LJIILL, 1);
        }
        HandlerC20733715y0 handlerC20733715y0 = this.LJIILL;
        handlerC20733715y0.sendMessageDelayed(handlerC20733715y0.obtainMessage(1, Integer.valueOf(size)), this.LJIIJJI);
    }

    public final void LJ() {
        if (this.LJIIIIZZ && !this.LJIIIZ) {
            int size = this.LIZJ.size() + this.LIZLLL.size() + this.LJ.size();
            InterfaceC20725615wh interfaceC20725615wh = this.LJII;
            if (interfaceC20725615wh != null) {
                interfaceC20725615wh.onProgress(size / this.LJI);
            }
            LIZIZ();
            this.LJIILIIL.post(new RunnableC20733615xz(this));
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.15xy] */
    public C20733415xx() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.15y0
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 1) {
                    int size = this.r.LIZJ.size() + this.r.LIZLLL.size() + this.r.LJ.size();
                    C20733415xx c20733415xx = this.r;
                    if (!c20733415xx.LJIIIZ && size != c20733415xx.LJI && size == msg.arg1) {
                        c20733415xx.LJIIIIZZ = false;
                        c20733415xx.stopTask();
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "SerialScheduler_<init>_mHandler");
        this.LJIILL = (HandlerC20733715y0) transmitHandler;
        this.LJIILLIIL = new InterfaceC20737315ya() { // from class: X.15xy
            @Override // X.InterfaceC20737315ya
            public final void LIZ() {
            }

            @Override // X.InterfaceC20737315ya
            public final void LIZLLL(AbstractC20734715yA abstractC20734715yA) {
                InterfaceC20725615wh interfaceC20725615wh;
                C20733415xx c20733415xx = this.LIZ;
                if (c20733415xx.LJIIIIZZ && !c20733415xx.LJIIIZ) {
                    if (((abstractC20734715yA instanceof C20734415y7) || (abstractC20734715yA instanceof C20734115y4)) && (interfaceC20725615wh = c20733415xx.LJII) != null) {
                        abstractC20734715yA.LIZLLL();
                        interfaceC20725615wh.onStart();
                    }
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LIZJ(AbstractC20734715yA abstractC20734715yA) {
                C20733415xx c20733415xx = this.LIZ;
                synchronized (c20733415xx) {
                    if (abstractC20734715yA != null) {
                        if (c20733415xx.LIZIZ.remove(abstractC20734715yA)) {
                            c20733415xx.LIZJ.add(abstractC20734715yA);
                            if (c20733415xx.LIZJ.size() + c20733415xx.LIZLLL.size() + c20733415xx.LJ.size() == c20733415xx.LJI) {
                                c20733415xx.LIZJ();
                            } else {
                                c20733415xx.LJ();
                            }
                        }
                    }
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LIZIZ(AbstractC20734715yA abstractC20734715yA) {
                C20733415xx c20733415xx = this.LIZ;
                synchronized (c20733415xx) {
                    c20733415xx.LIZLLL(abstractC20734715yA);
                    if (abstractC20734715yA != null && (c20733415xx.LIZIZ.remove(abstractC20734715yA) || c20733415xx.LIZ.remove(abstractC20734715yA))) {
                        c20733415xx.LJ.add(abstractC20734715yA);
                        if (c20733415xx.LIZJ.size() + c20733415xx.LIZLLL.size() + c20733415xx.LJ.size() == c20733415xx.LJI) {
                            c20733415xx.LIZJ();
                        } else {
                            c20733415xx.LJ();
                        }
                    }
                }
            }

            @Override // X.InterfaceC20737315ya
            public final void LJ(int i, AbstractC20734715yA abstractC20734715yA) {
                C20733415xx c20733415xx = this.LIZ;
                if (c20733415xx.LJIIIIZZ && !c20733415xx.LJIIIZ && !c20733415xx.LJIIJ) {
                    if (!(abstractC20734715yA instanceof C20734415y7) && !(abstractC20734715yA instanceof C20734115y4)) {
                        InterfaceC20725615wh interfaceC20725615wh = c20733415xx.LJII;
                        if (interfaceC20725615wh != null) {
                            interfaceC20725615wh.LIZ(i, null);
                        }
                    } else {
                        InterfaceC20725615wh interfaceC20725615wh2 = c20733415xx.LJII;
                        if (interfaceC20725615wh2 != null) {
                            interfaceC20725615wh2.LIZ(i, abstractC20734715yA.LIZLLL());
                        }
                    }
                }
                C20733415xx c20733415xx2 = this.LIZ;
                synchronized (c20733415xx2) {
                    if (abstractC20734715yA != null) {
                        if (c20733415xx2.LIZIZ.remove(abstractC20734715yA) || c20733415xx2.LIZ.remove(abstractC20734715yA)) {
                            c20733415xx2.LIZLLL.add(abstractC20734715yA);
                            if (c20733415xx2.LIZJ.size() + c20733415xx2.LIZLLL.size() + c20733415xx2.LJ.size() == c20733415xx2.LJI) {
                                c20733415xx2.LIZJ();
                            } else {
                                c20733415xx2.LJ();
                            }
                        }
                    }
                }
            }
        };
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("DownLoadTaskThread");
        this.LJIIL = pthreadHandlerThreadV2;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        Looper looper = pthreadHandlerThreadV2.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        TransmitHandler transmitHandler2 = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler2, "SerialScheduler_getHandler");
        this.LJIILIIL = transmitHandler2;
    }

    @Override // X.InterfaceC20726015wl
    public final void stopTask() {
        if (this.LJIIIZ) {
            return;
        }
        this.LJIIIZ = true;
        Iterator it = new LinkedList(this.LIZ).iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC20734715yA abstractC20734715yA = (AbstractC20734715yA) it.next();
            if (abstractC20734715yA != null) {
                abstractC20734715yA.LIZLLL = false;
                abstractC20734715yA.LJIIIIZZ.LIZ(C20737015yX.LIZ);
            }
        }
        Iterator it2 = new LinkedList(this.LIZIZ).iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            AbstractC20734715yA abstractC20734715yA2 = (AbstractC20734715yA) it2.next();
            if (abstractC20734715yA2 != null) {
                abstractC20734715yA2.LIZLLL = false;
                abstractC20734715yA2.LJIIIIZZ.LIZ(C20737015yX.LIZ);
            }
        }
    }

    public final void LIZJ() {
        int iIntValue;
        if (this.LJIIJ) {
            return;
        }
        this.LJIIJ = true;
        if (!this.LJIIIIZZ) {
            if (QmiHandler.hasMessages2(this.LJIILL, 1)) {
                QmiHandler.removeMessages2(this.LJIILL, 1);
            }
            InterfaceC20725615wh interfaceC20725615wh = this.LJII;
            if (interfaceC20725615wh != null) {
                interfaceC20725615wh.onError(6);
                return;
            }
            return;
        }
        if (this.LJIIIZ) {
            if (QmiHandler.hasMessages2(this.LJIILL, 1)) {
                QmiHandler.removeMessages2(this.LJIILL, 1);
            }
            InterfaceC20725615wh interfaceC20725615wh2 = this.LJII;
            if (interfaceC20725615wh2 != null) {
                interfaceC20725615wh2.onCancel();
                return;
            }
            return;
        }
        if (this.LIZJ.size() == 0) {
            InterfaceC20725615wh interfaceC20725615wh3 = this.LJII;
            if (interfaceC20725615wh3 != null) {
                interfaceC20725615wh3.onError(1);
                return;
            }
            return;
        }
        if (QmiHandler.hasMessages2(this.LJIILL, 1)) {
            QmiHandler.removeMessages2(this.LJIILL, 1);
        }
        int size = this.LJIILJJIL.size();
        List[] listArr = new List[size];
        for (int i = 0; i < size; i++) {
            listArr[i] = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<AbstractC20734715yA> it = this.LIZJ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            AbstractC20734715yA next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            AbstractC20734715yA abstractC20734715yA = next;
            Integer num = this.LJIILJJIL.get(abstractC20734715yA.LIZLLL());
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue < size) {
                listArr[iIntValue] = abstractC20734715yA.LIZIZ();
            }
            if (!abstractC20734715yA.LIZ()) {
                InterfaceC20725615wh interfaceC20725615wh4 = this.LJII;
                if (interfaceC20725615wh4 != null) {
                    interfaceC20725615wh4.onError(9);
                    return;
                }
                return;
            }
        }
        InterfaceC20725615wh interfaceC20725615wh5 = this.LJII;
        if (interfaceC20725615wh5 != null) {
            interfaceC20725615wh5.onProgress(1.0f);
        }
        InterfaceC20725615wh interfaceC20725615wh6 = this.LJII;
        if (interfaceC20725615wh6 != null) {
            interfaceC20725615wh6.LIZIZ(ArraysKt___ArraysKt.toList(listArr));
        }
    }

    public final void LIZLLL(AbstractC20734715yA abstractC20734715yA) {
        String json;
        List<String> list;
        if (abstractC20734715yA == null || !this.LIZIZ.contains(abstractC20734715yA) || abstractC20734715yA.LIZ == -1) {
            return;
        }
        try {
            Gson gson = GsonProvider.CC.get().getGson();
            ImageUrlStruct imageUrlStructLIZJ = abstractC20734715yA.LIZJ();
            if (imageUrlStructLIZJ != null) {
                list = imageUrlStructLIZJ.downloadUrlList;
            } else {
                list = null;
            }
            json = gson.toJson(list);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.sha.ta.sch5.ser42", "mmulpiccan1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception in convert urlModel to json, exception is ");
            sb.append(e.getMessage());
            CrashlyticsWrapper.log("SerialScheduler", StringBuilderCache.release(sb));
            json = "";
        }
        long jCurrentTimeMillis = (System.currentTimeMillis() - abstractC20734715yA.LIZ) / 1000;
        CrashlyticsWrapper.log("SerialScheduler", "the running multi pic task is canceled, cur duration is " + jCurrentTimeMillis + " second");
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("errorDesc", json);
        eventJsonBuilder.addValuePair("errorCode", (Integer) 8);
        eventJsonBuilder.addValuePair("duration", Long.valueOf(jCurrentTimeMillis));
        TerminalMonitor.monitorStatusRate("download_multi_pic_video_cancel", 0, eventJsonBuilder.build());
    }

    @Override // X.InterfaceC20726015wl
    public final void LIZ(Context context, List urlModels, final C20726215wn taskConfig, C20725215wd c20725215wd, Aweme aweme) {
        AbstractC20734715yA c20734415y7;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(urlModels, "urlModels");
        Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LJI = urlModels.size();
        if (this.LJI == 0) {
            c20725215wd.LIZIZ(new ArrayList());
        }
        int i = taskConfig.LIZLLL;
        if (i > 0) {
            this.LJIIJJI = i;
        }
        this.LJII = c20725215wd;
        int i2 = taskConfig.LJ;
        if (i2 > 0) {
            this.LJFF = i2;
        }
        Iterator it = urlModels.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            int i4 = i3 + 1;
            final ImageUrlStruct imageUrlStruct = (ImageUrlStruct) it.next();
            final TransmitHandler handler = this.LJIILIIL;
            final C20733515xy listener = this.LJIILLIIL;
            Intrinsics.checkNotNullParameter(imageUrlStruct, "imageUrlStruct");
            Intrinsics.checkNotNullParameter(handler, "handler");
            Intrinsics.checkNotNullParameter(listener, "listener");
            int i5 = taskConfig.LIZIZ;
            if (i5 != 0) {
                if (i5 != 1) {
                    c20734415y7 = new C20734415y7(taskConfig, imageUrlStruct, handler, listener);
                } else if (C1660490tCe.LJIIIZ(Integer.valueOf(imageUrlStruct.clipType)) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().getCanSaveLivePhotoAsVideo()) {
                    c20734415y7 = new C20733915y2(taskConfig, imageUrlStruct, false, handler, listener, aweme);
                } else {
                    c20734415y7 = new AbstractC20734715yA(taskConfig, imageUrlStruct, handler, listener) { // from class: X.15y3
                        public final String LJIIIZ;
                        public final VideoUrlModel LJIIJ;
                        public final ImageUrlStruct LJIIJJI;
                        public final Handler LJIIL;

                        @Override // X.AbstractC20734715yA
                        public final boolean LIZ() {
                            return true;
                        }

                        @Override // X.AbstractC20734715yA
                        public final ImageUrlStruct LIZJ() {
                            return this.LJIIJJI;
                        }

                        @Override // X.AbstractC20734715yA
                        public final String LIZLLL() {
                            return this.LJIIIZ;
                        }

                        @Override // X.AbstractC20734715yA
                        public final UrlModel LJ() {
                            return this.LJIIJ;
                        }

                        @Override // X.AbstractC20734715yA
                        public final void LJFF(Runnable runnable) {
                            Intrinsics.checkNotNullParameter(runnable, "runnable");
                            this.LJIIL.post(runnable);
                        }

                        {
                            String str;
                            VideoUrlModel playAddrH264;
                            Intrinsics.checkNotNullParameter(taskConfig, "config");
                            Intrinsics.checkNotNullParameter(handler, "handler");
                            Intrinsics.checkNotNullParameter(listener, "listener");
                            this.LJIIIZ = "";
                            this.LJIIIIZZ = new C20736015yN(this);
                            this.LJIIL = handler;
                            C20734315y6 c20734315y6 = C20734315y6.LIZ;
                            Intrinsics.checkNotNullParameter(c20734315y6, "<set-?>");
                            this.LJII = c20734315y6;
                            int i6 = taskConfig.LIZJ;
                            if (i6 > 0) {
                                this.LIZIZ = i6;
                            }
                            this.LJ = 0;
                            if (PhotosService.LIZIZ.LJJJ().isDynamicClip(Integer.valueOf(imageUrlStruct.clipType), taskConfig.LJFF)) {
                                Video video = imageUrlStruct.video;
                                if (video != null && (playAddrH264 = video.getPlayAddrH264()) != null && !CollectionUtils.isEmpty(playAddrH264.getUrlList())) {
                                    this.LJIIJ = playAddrH264;
                                }
                                VideoUrlModel videoUrlModel = this.LJIIJ;
                                if (videoUrlModel != null && !CollectionUtils.isEmpty(videoUrlModel.getUrlList())) {
                                    List<String> urlList = videoUrlModel.getUrlList();
                                    this.LJIIIZ = (urlList == null || (str = urlList.get(0)) == null) ? "" : str;
                                }
                                String strLIZIZ = C20737715ye.LIZIZ(C20050113Qi.LIZJ(this.LJIIIZ), video);
                                this.LJIIIZ = strLIZIZ != null ? strLIZIZ : "";
                            } else {
                                List<String> list = imageUrlStruct.urlList;
                                if (list != null) {
                                    Intrinsics.checkNotNull(list);
                                    if (list.size() > 0) {
                                        List<String> list2 = imageUrlStruct.urlList;
                                        Intrinsics.checkNotNull(list2);
                                        String str2 = list2.get(0);
                                        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
                                        this.LJIIIZ = str2;
                                    }
                                }
                            }
                            this.LJIIJJI = imageUrlStruct;
                            this.LJFF = listener;
                        }
                    };
                }
            } else if (C1660490tCe.LJIIIZ(Integer.valueOf(imageUrlStruct.clipType)) && IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).abTestService().getCanSaveLivePhotoToLocal()) {
                c20734415y7 = new C20733915y2(taskConfig, imageUrlStruct, true, handler, listener, aweme);
            } else if (PhotosService.LIZIZ.LJJJ().isDynamicClip(Integer.valueOf(imageUrlStruct.clipType), taskConfig.LJFF)) {
                c20734415y7 = new C20734115y4(taskConfig, imageUrlStruct, handler, listener);
            } else {
                c20734415y7 = new C20734415y7(taskConfig, imageUrlStruct, handler, listener);
            }
            synchronized (this) {
                this.LIZ.add(c20734415y7);
            }
            this.LJIILJJIL.put(c20734415y7.LIZLLL(), Integer.valueOf(i3));
            i3 = i4;
        }
        this.LJIILIIL.post(new RunnableC20733615xz(this));
        LIZIZ();
    }
}
