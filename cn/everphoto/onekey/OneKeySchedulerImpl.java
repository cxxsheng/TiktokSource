package cn.everphoto.onekey;

import X.C1636240sZX;
import X.C1776100wD7;
import X.C1876390yos;
import X.C1876420yov;
import X.C1876530yp6;
import X.C1876550yp8;
import X.C1876640ypH;
import X.C757330TgW;
import X.InterfaceC1876590ypC;
import X.InterfaceC1876660ypJ;
import X.InterfaceC1876700ypN;
import X.InterfaceC1876750ypS;
import X.InterfaceC1876760ypT;
import X.InterfaceC1876770ypU;
import X.InterfaceC674380QQn;
import X.InterfaceC674390QQo;
import Y.ACallableS32S1200000_37;
import Y.AConsumerS124S0100000_37;
import cn.everphoto.core.cvinfo.cache.AssetCVInfoRepositoryImpl;
import cn.everphoto.core.localmedia.Asset;
import cn.everphoto.model.AssetCVBean;
import cn.everphoto.model.EpTemplate;
import cn.everphoto.model.MomentBean;
import cn.everphoto.model.MusicInfo;
import cn.everphoto.onekey.OneKeySchedulerImpl;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS114S0400000_37;
import kotlin.jvm.internal.ALambdaS162S1100000_37;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes32.dex */
public final class OneKeySchedulerImpl implements InterfaceC674380QQn {
    public final InterfaceC1876760ypT LIZ;
    public final InterfaceC1876750ypS LIZIZ;
    public final InterfaceC1876770ypU LIZJ;
    public final InterfaceC1876660ypJ LIZLLL;
    public final InterfaceC1876700ypN LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Scheduler LJII;
    public final List<OneKeyTemplateTaskImpl> LJIIIIZZ;
    public final Map<String, Disposable> LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;

    public final class OneKeyTemplateTaskImpl implements InterfaceC674390QQo {
        public final List<Asset> LIZ;
        public final MusicInfo LIZIZ;
        public final InterfaceC1876590ypC LIZJ;
        public final List<String> LIZLLL;
        public final List<String> LJ;
        public final long LJFF;
        public final /* synthetic */ OneKeySchedulerImpl LJI;

        @Override // X.InterfaceC674390QQo
        public final void cancel() {
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0ypP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZ();
                }
            });
        }

        public final void LIZ() {
            OneKeySchedulerImpl oneKeySchedulerImpl = this.LJI;
            synchronized (oneKeySchedulerImpl.LJIIIIZZ) {
                ((CopyOnWriteArrayList) oneKeySchedulerImpl.LJIIIIZZ).remove(this);
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0ypL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZJ.onCancel();
                    }
                });
            }
        }

        public final void LIZIZ() {
            OneKeySchedulerImpl oneKeySchedulerImpl = this.LJI;
            synchronized (oneKeySchedulerImpl.LJIIIIZZ) {
                ((CopyOnWriteArrayList) oneKeySchedulerImpl.LJIIIIZZ).add(this);
                Iterator<T> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    oneKeySchedulerImpl.LIZ((Asset) it.next(), null);
                }
            }
        }

        public final void LIZJ(Asset asset, final AssetCVBean assetCVBean) {
            Intrinsics.checkNotNullParameter(asset, "asset");
            Intrinsics.checkNotNullParameter(assetCVBean, "assetCVBean");
            final OneKeySchedulerImpl oneKeySchedulerImpl = this.LJI;
            synchronized (oneKeySchedulerImpl.LJIIIIZZ) {
                String resourcePath = asset.getResourcePath();
                if (((CopyOnWriteArrayList) this.LJ).contains(resourcePath)) {
                    ((CopyOnWriteArrayList) this.LJ).remove(resourcePath);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("finish ");
                    sb.append(resourcePath);
                    sb.append(" left: ");
                    sb.append(this.LJ);
                    C1876530yp6.LIZ("OneKey", StringBuilderCache.release(sb));
                    AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0ypE
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.LIZJ.LIZIZ(assetCVBean.getAsset(), oneKeySchedulerImpl.LJIIJJI);
                        }
                    });
                    if (((CopyOnWriteArrayList) this.LJ).isEmpty()) {
                        C1876390yos.LIZIZ("0", "0", String.valueOf(System.currentTimeMillis() - this.LJFF), null);
                        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        final Ref.IntRef intRef = new Ref.IntRef();
                        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = "";
                        Observable.create(new C1636240sZX(new Callable() { // from class: X.0ypB
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v15 */
                            /* JADX WARN: Type inference failed for: r0v16, types: [T] */
                            /* JADX WARN: Type inference failed for: r0v39 */
                            /* JADX WARN: Type inference failed for: r0v40, types: [T] */
                            /* JADX WARN: Type inference failed for: r0v57 */
                            /* JADX WARN: Type inference failed for: r0v58 */
                            /* JADX WARN: Type inference failed for: r4v3 */
                            /* JADX WARN: Type inference failed for: r4v4 */
                            /* JADX WARN: Type inference failed for: r4v8, types: [X.0you] */
                            /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
                            /* JADX WARN: Type inference failed for: r6v1, types: [T] */
                            /* JADX WARN: Type inference failed for: r6v2 */
                            /* JADX WARN: Type inference failed for: r6v3, types: [T] */
                            /* JADX WARN: Type inference failed for: r6v4 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() throws Throwable {
                                InterfaceC1876730ypQ interfaceC1876730ypQLIZIZ;
                                InterfaceC1876730ypQ interfaceC1876730ypQ;
                                ?? log;
                                InterfaceC1876730ypQ interfaceC1876730ypQ2;
                                InterfaceC1876730ypQ interfaceC1876730ypQ3;
                                ?? log2;
                                InterfaceC1876730ypQ interfaceC1876730ypQ4;
                                InterfaceC1876730ypQ interfaceC1876730ypQ5;
                                ?? r6 = "";
                                this.a.LIZJ.LIZ();
                                List<Asset> list = this.a.LIZ;
                                OneKeySchedulerImpl oneKeySchedulerImpl2 = oneKeySchedulerImpl;
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                Iterator it = list.iterator();
                                while (it.hasNext()) {
                                    AssetCVBean assetCVBeanLIZIZ = ((InterfaceC1876700ypN) oneKeySchedulerImpl2.LJI.getValue()).LIZIZ((Asset) it.next());
                                    Intrinsics.checkNotNull(assetCVBeanLIZIZ);
                                    arrayList.add(assetCVBeanLIZIZ);
                                }
                                InterfaceC1876560yp9 interfaceC1876560yp9LIZIZ = oneKeySchedulerImpl.LIZIZ.LIZIZ();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                try {
                                    List<MomentBean> listLIZ = interfaceC1876560yp9LIZIZ.LIZ(arrayList);
                                    Intrinsics.checkNotNull(listLIZ);
                                    String statusMsg = null;
                                    C1876390yos.LIZIZ("0", ProfileManager.VERSION, String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), null);
                                    interfaceC1876560yp9LIZIZ.release();
                                    this.a.LIZJ.LIZJ();
                                    int statusCode = 0;
                                    try {
                                        interfaceC1876730ypQLIZIZ = oneKeySchedulerImpl.LIZJ.LIZIZ();
                                        try {
                                            OneKeySchedulerImpl.OneKeyTemplateTaskImpl oneKeyTemplateTaskImpl = this.a;
                                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                                            try {
                                                oneKeyTemplateTaskImpl.LIZJ.LJFF();
                                                C1876490yp2 c1876490yp2 = new C1876490yp2(oneKeyTemplateTaskImpl.LIZIZ);
                                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
                                                for (MomentBean momentBean : listLIZ) {
                                                    arrayList2.add(TuplesKt.to(momentBean.getMomentInfo(), momentBean.getAssetCVBeans()));
                                                }
                                                List<EpTemplate> listLIZ2 = interfaceC1876730ypQLIZIZ.LIZ(c1876490yp2, arrayList2);
                                                interfaceC1876730ypQLIZIZ.release();
                                                C1876390yos.LIZIZ("0", "2", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), null);
                                                Ref.ObjectRef<String> objectRef3 = objectRef;
                                                boolean z = interfaceC1876730ypQLIZIZ instanceof InterfaceC1876730ypQ;
                                                if (z) {
                                                    interfaceC1876730ypQ3 = (InterfaceC1876730ypQ) interfaceC1876730ypQLIZIZ;
                                                } else {
                                                    interfaceC1876730ypQ3 = null;
                                                }
                                                if (interfaceC1876730ypQ3 != null) {
                                                    log2 = interfaceC1876730ypQ3.getLog();
                                                } else {
                                                    log2 = 0;
                                                }
                                                objectRef3.element = log2;
                                                Ref.IntRef intRef2 = intRef;
                                                if (z) {
                                                    interfaceC1876730ypQ4 = (InterfaceC1876730ypQ) interfaceC1876730ypQLIZIZ;
                                                } else {
                                                    interfaceC1876730ypQ4 = null;
                                                }
                                                if (interfaceC1876730ypQ4 != null) {
                                                    statusCode = interfaceC1876730ypQ4.getStatusCode();
                                                }
                                                intRef2.element = statusCode;
                                                Ref.ObjectRef<String> objectRef4 = objectRef2;
                                                if (z) {
                                                    interfaceC1876730ypQ5 = (InterfaceC1876730ypQ) interfaceC1876730ypQLIZIZ;
                                                } else {
                                                    interfaceC1876730ypQ5 = null;
                                                }
                                                if (interfaceC1876730ypQ5 != null) {
                                                    statusMsg = interfaceC1876730ypQ5.getStatusMsg();
                                                }
                                                if (statusMsg != null) {
                                                    r6 = statusMsg;
                                                }
                                                objectRef4.element = r6;
                                                return listLIZ2;
                                            } catch (Throwable th) {
                                                C1876390yos.LIZIZ(ProfileManager.VERSION, "2", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2), th.getMessage());
                                                throw th;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            Ref.ObjectRef<String> objectRef5 = objectRef;
                                            boolean z2 = interfaceC1876730ypQLIZIZ instanceof InterfaceC1876730ypQ;
                                            if (z2) {
                                                interfaceC1876730ypQ = interfaceC1876730ypQLIZIZ;
                                            } else {
                                                interfaceC1876730ypQ = null;
                                            }
                                            if (interfaceC1876730ypQ != null) {
                                                log = interfaceC1876730ypQ.getLog();
                                            } else {
                                                log = 0;
                                            }
                                            objectRef5.element = log;
                                            Ref.IntRef intRef3 = intRef;
                                            if (z2) {
                                                interfaceC1876730ypQ2 = interfaceC1876730ypQLIZIZ;
                                            } else {
                                                interfaceC1876730ypQ2 = null;
                                            }
                                            if (interfaceC1876730ypQ2 != null) {
                                                statusCode = interfaceC1876730ypQ2.getStatusCode();
                                            }
                                            intRef3.element = statusCode;
                                            Ref.ObjectRef<String> objectRef6 = objectRef2;
                                            InterfaceC1876730ypQ interfaceC1876730ypQ6 = z2 ? interfaceC1876730ypQLIZIZ : null;
                                            if (interfaceC1876730ypQ6 != null) {
                                                statusMsg = interfaceC1876730ypQ6.getStatusMsg();
                                            }
                                            if (statusMsg != null) {
                                                r6 = statusMsg;
                                            }
                                            objectRef6.element = r6;
                                            throw th;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        interfaceC1876730ypQLIZIZ = 0;
                                    }
                                } catch (Throwable th4) {
                                    C1876390yos.LIZIZ(ProfileManager.VERSION, ProfileManager.VERSION, String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), th4.getMessage());
                                    throw th4;
                                }
                            }
                        })).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS114S0400000_37(objectRef, (Ref.ObjectRef<String>) this, (OneKeyTemplateTaskImpl) intRef, (Ref.IntRef) objectRef2, (Ref.ObjectRef<String>) 0), 3), new AConsumerS124S0100000_37((Function1) new ALambdaS510S0200000_37(this, (OneKeyTemplateTaskImpl) objectRef, (Ref.ObjectRef<String>) 0), 3));
                    }
                }
            }
        }

        public OneKeyTemplateTaskImpl(OneKeySchedulerImpl oneKeySchedulerImpl, List assets, MusicInfo musicInfo, C757330TgW templateCallback) {
            Intrinsics.checkNotNullParameter(assets, "assets");
            Intrinsics.checkNotNullParameter(templateCallback, "templateCallback");
            this.LJI = oneKeySchedulerImpl;
            this.LIZ = assets;
            this.LIZIZ = musicInfo;
            this.LIZJ = templateCallback;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(assets, 10));
            Iterator it = assets.iterator();
            while (it.hasNext()) {
                arrayList.add(((Asset) it.next()).getResourcePath());
            }
            this.LIZLLL = arrayList;
            this.LJ = new CopyOnWriteArrayList(arrayList);
            this.LJFF = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC674380QQn
    public final void cancelAll() {
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0ypG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                OneKeySchedulerImpl oneKeySchedulerImpl = this.a;
                synchronized (oneKeySchedulerImpl.LJIIIIZZ) {
                    Iterator<OneKeySchedulerImpl.OneKeyTemplateTaskImpl> it = oneKeySchedulerImpl.LJIIIIZZ.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ();
                    }
                    for (Map.Entry entry : ((ConcurrentHashMap) oneKeySchedulerImpl.LJIIIZ).entrySet()) {
                        String str = (String) entry.getKey();
                        Disposable disposable = (Disposable) entry.getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("cancel:");
                        sb.append(str);
                        sb.append(' ');
                        C1876530yp6.LIZ("OneKey", StringBuilderCache.release(sb));
                        if (!disposable.isDisposed()) {
                            disposable.dispose();
                        }
                    }
                    ((ConcurrentHashMap) oneKeySchedulerImpl.LJIIIZ).clear();
                }
            }
        });
    }

    @Override // X.InterfaceC674380QQn
    public final void cancelPreload(final String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0ypF
            public CallbackRunnable _d_p;

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0051, code lost:
            
                r3 = (io.reactivex.disposables.Disposable) ((java.util.concurrent.ConcurrentHashMap) r6.LJIIIZ).get(r5);
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
            
                if (r3 == null) goto L22;
             */
            /* JADX WARN: Code restructure failed: missing block: B:18:0x005d, code lost:
            
                r1 = com.bytedance.memoryx.StringBuilderCache.get();
                r1.append("cancel:");
                r1.append(r5);
                r1.append(' ');
                X.C1876530yp6.LIZ("OneKey", com.bytedance.memoryx.StringBuilderCache.release(r1));
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x007b, code lost:
            
                if (r3.isDisposed() != false) goto L21;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x007d, code lost:
            
                r3.dispose();
             */
            /* JADX WARN: Code restructure failed: missing block: B:21:0x0080, code lost:
            
                ((java.util.concurrent.ConcurrentHashMap) r6.LJIIIZ).remove(r5);
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r8 = this;
                    cn.everphoto.onekey.OneKeySchedulerImpl r6 = r8.a
                    java.util.List<cn.everphoto.onekey.OneKeySchedulerImpl$OneKeyTemplateTaskImpl> r4 = r6.LJIIIIZZ
                    java.lang.String r5 = r2
                    monitor-enter(r4)
                    java.util.Map<java.lang.String, io.reactivex.disposables.Disposable> r0 = r6.LJIIIZ     // Catch: java.lang.Throwable -> L89
                    java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> L89
                    boolean r0 = r0.containsKey(r5)     // Catch: java.lang.Throwable -> L89
                    if (r0 == 0) goto L87
                    java.util.List<cn.everphoto.onekey.OneKeySchedulerImpl$OneKeyTemplateTaskImpl> r0 = r6.LJIIIIZZ     // Catch: java.lang.Throwable -> L89
                    java.util.Iterator r7 = r0.iterator()     // Catch: java.lang.Throwable -> L89
                L17:
                    boolean r0 = r7.hasNext()     // Catch: java.lang.Throwable -> L89
                    if (r0 == 0) goto L51
                    java.lang.Object r3 = r7.next()     // Catch: java.lang.Throwable -> L89
                    r0 = r3
                    cn.everphoto.onekey.OneKeySchedulerImpl$OneKeyTemplateTaskImpl r0 = (cn.everphoto.onekey.OneKeySchedulerImpl.OneKeyTemplateTaskImpl) r0     // Catch: java.lang.Throwable -> L89
                    java.util.List<cn.everphoto.core.localmedia.Asset> r1 = r0.LIZ     // Catch: java.lang.Throwable -> L89
                    java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L89
                    r0 = 10
                    int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)     // Catch: java.lang.Throwable -> L89
                    r2.<init>(r0)     // Catch: java.lang.Throwable -> L89
                    java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L89
                L35:
                    boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L89
                    if (r0 == 0) goto L49
                    java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L89
                    cn.everphoto.core.localmedia.Asset r0 = (cn.everphoto.core.localmedia.Asset) r0     // Catch: java.lang.Throwable -> L89
                    java.lang.String r0 = r0.getResourcePath()     // Catch: java.lang.Throwable -> L89
                    r2.add(r0)     // Catch: java.lang.Throwable -> L89
                    goto L35
                L49:
                    boolean r0 = r2.contains(r5)     // Catch: java.lang.Throwable -> L89
                    if (r0 == 0) goto L17
                    if (r3 != 0) goto L87
                L51:
                    java.util.Map<java.lang.String, io.reactivex.disposables.Disposable> r0 = r6.LJIIIZ     // Catch: java.lang.Throwable -> L89
                    java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> L89
                    java.lang.Object r3 = r0.get(r5)     // Catch: java.lang.Throwable -> L89
                    io.reactivex.disposables.Disposable r3 = (io.reactivex.disposables.Disposable) r3     // Catch: java.lang.Throwable -> L89
                    if (r3 == 0) goto L87
                    java.lang.String r2 = "OneKey"
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L89
                    java.lang.String r0 = "cancel:"
                    r1.append(r0)     // Catch: java.lang.Throwable -> L89
                    r1.append(r5)     // Catch: java.lang.Throwable -> L89
                    r0 = 32
                    r1.append(r0)     // Catch: java.lang.Throwable -> L89
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L89
                    X.C1876530yp6.LIZ(r2, r0)     // Catch: java.lang.Throwable -> L89
                    boolean r0 = r3.isDisposed()     // Catch: java.lang.Throwable -> L89
                    if (r0 != 0) goto L80
                    r3.dispose()     // Catch: java.lang.Throwable -> L89
                L80:
                    java.util.Map<java.lang.String, io.reactivex.disposables.Disposable> r0 = r6.LJIIIZ     // Catch: java.lang.Throwable -> L89
                    java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0     // Catch: java.lang.Throwable -> L89
                    r0.remove(r5)     // Catch: java.lang.Throwable -> L89
                L87:
                    monitor-exit(r4)
                    return
                L89:
                    r0 = move-exception
                    monitor-exit(r4)
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1876620ypF.run():void");
            }
        });
    }

    @Override // X.InterfaceC674380QQn
    public final void LIZ(final Asset asset, final Function0<? extends List<? extends Asset>> function0) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Schedulers.io().scheduleDirect(new Runnable() { // from class: cn.everphoto.onekey.OneKeySchedulerImpl$preload$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<Asset> listInvoke;
                OneKeySchedulerImpl oneKeySchedulerImpl = this.a;
                List<OneKeySchedulerImpl.OneKeyTemplateTaskImpl> list = oneKeySchedulerImpl.LJIIIIZZ;
                Asset asset2 = asset;
                Function0<List<Asset>> function02 = function0;
                synchronized (list) {
                    String resourcePath = asset2.getResourcePath();
                    AssetCVBean assetCVBeanLIZIZ = ((InterfaceC1876700ypN) oneKeySchedulerImpl.LJI.getValue()).LIZIZ(asset2);
                    oneKeySchedulerImpl.LJIIJJI = false;
                    if (assetCVBeanLIZIZ != null) {
                        oneKeySchedulerImpl.LJIIJJI = true;
                        Iterator it = ((CopyOnWriteArrayList) oneKeySchedulerImpl.LJIIIIZZ).iterator();
                        while (it.hasNext()) {
                            OneKeySchedulerImpl.OneKeyTemplateTaskImpl oneKeyTemplateTaskImpl = (OneKeySchedulerImpl.OneKeyTemplateTaskImpl) it.next();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("finish from cache ");
                            sb.append(resourcePath);
                            C1876530yp6.LIZ("OneKey", StringBuilderCache.release(sb));
                            oneKeyTemplateTaskImpl.LIZJ(asset2, assetCVBeanLIZIZ);
                        }
                    } else if (!((ConcurrentHashMap) oneKeySchedulerImpl.LJIIIZ).containsKey(resourcePath)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("submit ");
                        sb2.append(resourcePath);
                        C1876530yp6.LIZ("OneKey", StringBuilderCache.release(sb2));
                        ((ConcurrentHashMap) oneKeySchedulerImpl.LJIIIZ).put(resourcePath, Observable.create(new C1636240sZX(new ACallableS32S1200000_37(oneKeySchedulerImpl, asset2, resourcePath, 0))).subscribeOn(oneKeySchedulerImpl.LJII).subscribe(new AConsumerS124S0100000_37((Function1) new ALambdaS162S1100000_37(oneKeySchedulerImpl, resourcePath, 0), 3), new AConsumerS124S0100000_37((Function1) new ALambdaS162S1100000_37(oneKeySchedulerImpl, resourcePath, 1), 3)));
                    }
                    if (!oneKeySchedulerImpl.LJIIJ) {
                        if (function02 != null && (listInvoke = function02.invoke()) != null) {
                            oneKeySchedulerImpl.LIZLLL.LIZ(listInvoke);
                        }
                        oneKeySchedulerImpl.LJIIJ = true;
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC674380QQn
    public final OneKeyTemplateTaskImpl LIZIZ(List assets, MusicInfo musicInfo, C757330TgW templateCallback) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(templateCallback, "templateCallback");
        final OneKeyTemplateTaskImpl oneKeyTemplateTaskImpl = new OneKeyTemplateTaskImpl(this, assets, musicInfo, templateCallback);
        Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0ypM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<OneKeySchedulerImpl.OneKeyTemplateTaskImpl> list = this.a.LJIIIIZZ;
                OneKeySchedulerImpl.OneKeyTemplateTaskImpl oneKeyTemplateTaskImpl2 = oneKeyTemplateTaskImpl;
                synchronized (list) {
                    oneKeyTemplateTaskImpl2.LIZIZ();
                }
            }
        });
        return oneKeyTemplateTaskImpl;
    }

    public OneKeySchedulerImpl(C1776100wD7 extractionCreator, C1876550yp8 aggregationCreator, C1876420yov recommendCreator, C1876640ypH upgradeService, InterfaceC1876660ypJ __localMediaRepository, AssetCVInfoRepositoryImpl __assetCVInfoRepository) {
        Intrinsics.checkNotNullParameter(extractionCreator, "extractionCreator");
        Intrinsics.checkNotNullParameter(aggregationCreator, "aggregationCreator");
        Intrinsics.checkNotNullParameter(recommendCreator, "recommendCreator");
        Intrinsics.checkNotNullParameter(upgradeService, "upgradeService");
        Intrinsics.checkNotNullParameter(__localMediaRepository, "__localMediaRepository");
        Intrinsics.checkNotNullParameter(__assetCVInfoRepository, "__assetCVInfoRepository");
        this.LIZ = extractionCreator;
        this.LIZIZ = aggregationCreator;
        this.LIZJ = recommendCreator;
        this.LIZLLL = __localMediaRepository;
        this.LJ = __assetCVInfoRepository;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 2));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 1));
        Scheduler schedulerFrom = Schedulers.from(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(3));
        Intrinsics.checkNotNullExpressionValue(schedulerFrom, "from(...)");
        this.LJII = schedulerFrom;
        this.LJIIIIZZ = new CopyOnWriteArrayList();
        this.LJIIIZ = new ConcurrentHashMap();
    }
}
