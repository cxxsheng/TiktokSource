package com.bytedance.android.livesdk.ktvimpl.mv;

import X.C0AJX;
import X.C0PDH;
import X.C268820AYr;
import X.C268840AYt;
import X.C442650HHg;
import X.C652010Pb2;
import X.C653380PdF;
import X.C657660Pk9;
import X.C657670PkA;
import X.C657720PkF;
import X.C657820PkP;
import X.C657860PkT;
import X.C657870PkU;
import X.C657910PkY;
import X.C668970Q5s;
import X.InterfaceC653400PdH;
import X.InterfaceC657780PkL;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvPlayer;
import com.bytedance.android.livesdk.ktvimpl.mv.MvServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.utils.Error;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.ALambdaS1002S0100000_15;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes8.dex */
public final class MvServiceImpl implements InterfaceC653400PdH {
    public static final /* synthetic */ int LJIIJ = 0;
    public String LIZ;
    public final KtvMvPlayer LIZIZ;
    public final KtvMvModel LIZJ;
    public final C657820PkP LIZLLL;
    public final MvPlayController LJ;
    public final C657860PkT LJFF;
    public PreloaderVidItem LJI;
    public final boolean LJII;
    public Long LJIIIIZZ;
    public final CompositeDisposable LJIIIZ;

    @Override // X.InterfaceC653400PdH
    public final C657820PkP LJI() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC653400PdH
    public final void LIZ() {
        KtvMvModel ktvMvModel = this.LIZJ;
        if (ktvMvModel != null) {
            ktvMvModel.LJ();
        }
    }

    @Override // X.InterfaceC653400PdH
    public final int getPlayState() {
        return this.LJ.LJI;
    }

    @Override // X.InterfaceC653400PdH
    public final void release() {
        this.LIZJ.LJ();
        this.LJIIIZ.dispose();
        MvPlayController mvPlayController = this.LJ;
        mvPlayController.LIZ.release();
        mvPlayController.LJI = 0;
        mvPlayController.LJFF();
    }

    @Override // X.InterfaceC653400PdH
    public final void setDisplay(Surface surface) {
        this.LIZIZ.setSurface(surface);
    }

    @Override // X.InterfaceC653400PdH
    public final void LJ(TextureView textureView) {
        Intrinsics.checkNotNullParameter(textureView, "textureView");
        textureView.setSurfaceTextureListener(new TextureView.SurfaceTextureListener() { // from class: X.0PkK
            @Override // android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureUpdated(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.setDisplay(new Surface(surface));
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.setDisplay(new Surface(surface));
            }
        });
    }

    @Override // X.InterfaceC653400PdH
    public final void LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendPlayCmd:");
        sb.append(i);
        ALogger.i("MvServiceImpl", StringBuilderCache.release(sb));
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    MvPlayController mvPlayController = this.LJ;
                    mvPlayController.LIZ.stop();
                    mvPlayController.LJI = 0;
                    mvPlayController.LJFF();
                    return;
                }
                return;
            }
            MvPlayController mvPlayController2 = this.LJ;
            if (!mvPlayController2.LJFF) {
                return;
            }
            mvPlayController2.LIZ.LJIJI();
            mvPlayController2.LJI = 1;
            return;
        }
        this.LJ.LIZJ();
    }

    public final void LJII(String vId) {
        Intrinsics.checkNotNullParameter(vId, "vId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPlayByVid:");
        sb.append(vId);
        ALogger.i("MvServiceImpl", StringBuilderCache.release(sb));
        MvPlayController mvPlayController = this.LJ;
        mvPlayController.getClass();
        mvPlayController.LIZIZ.LJI(vId, new ALambdaS899S0100000_15(mvPlayController, 650));
    }

    @Override // X.InterfaceC653400PdH
    public final C653380PdF LJFF(C657670PkA param) {
        String strLIZ;
        long jIntValue;
        Intrinsics.checkNotNullParameter(param, "param");
        C268840AYt c268840AYtLIZIZ = this.LIZJ.LIZIZ(new C268820AYr(param.LIZ, param.LIZIZ, param.LIZJ, param.LIZLLL, Integer.valueOf(param.LJ)));
        if (c268840AYtLIZIZ == null) {
            return null;
        }
        String str = this.LIZ;
        if (str == null || (strLIZ = C657870PkU.LIZ(c268840AYtLIZIZ.LIZ, str)) == null) {
            strLIZ = c268840AYtLIZIZ.LJIIJJI;
        }
        String str2 = c268840AYtLIZIZ.LIZ;
        List<C0AJX> list = c268840AYtLIZIZ.LJ;
        Integer num = c268840AYtLIZIZ.LJIIJ;
        if (num != null) {
            jIntValue = num.intValue();
        } else {
            jIntValue = 0;
        }
        return new C653380PdF(jIntValue, list, str2, strLIZ);
    }

    @Override // X.InterfaceC653400PdH
    public final void LIZJ(C657670PkA param) {
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchPlay:");
        sb.append(param);
        ALogger.i("MvServiceImpl", StringBuilderCache.release(sb));
        C268840AYt c268840AYtLIZIZ = this.LIZJ.LIZIZ(new C268820AYr(param.LIZ, param.LIZIZ, param.LIZJ, param.LIZLLL, Integer.valueOf(param.LJ)));
        if (c268840AYtLIZIZ != null) {
            String url = c268840AYtLIZIZ.LJIIL;
            if (param.LJ == 2 && url != null && url.length() != 0) {
                MvPlayController mvPlayController = this.LJ;
                mvPlayController.getClass();
                Intrinsics.checkNotNullParameter(url, "url");
                mvPlayController.LIZ.LJIJ(new C657910PkY(url, null, null, 14));
                mvPlayController.LJI = 1;
                return;
            }
            MvPlayController mvPlayController2 = this.LJ;
            mvPlayController2.getClass();
            MvPlayController.LJ(mvPlayController2, c268840AYtLIZIZ, true, null, 2);
            return;
        }
        MvPlayController mvPlayController3 = this.LJ;
        C268820AYr c268820AYr = new C268820AYr(param.LIZ, param.LIZIZ, param.LIZJ, param.LIZLLL, Integer.valueOf(param.LJ));
        mvPlayController3.getClass();
        if (c268820AYr.LJ == null) {
            c268820AYr.LJ = mvPlayController3.LIZLLL;
        }
        mvPlayController3.LIZIZ.LIZJ(c268820AYr, new ALambdaS1002S0100000_15(mvPlayController3, 16));
    }

    public MvServiceImpl(Long l, int i) {
        Context contextLIZ = C442650HHg.LIZ();
        if (contextLIZ == null) {
            ActivityUtil.LIZ.getClass();
            contextLIZ = ActivityUtil.LIZLLL();
            if (contextLIZ == null) {
                contextLIZ = C442650HHg.LIZ();
            }
        }
        KtvMvPlayer ktvMvPlayer = new KtvMvPlayer(contextLIZ, null);
        this.LIZIZ = ktvMvPlayer;
        KtvMvModel ktvMvModel = new KtvMvModel(l, null);
        this.LIZJ = ktvMvModel;
        C657820PkP c657820PkP = new C657820PkP();
        this.LIZLLL = c657820PkP;
        this.LJ = new MvPlayController(ktvMvPlayer, ktvMvModel, new C657660Pk9(c657820PkP), Integer.valueOf(i), null);
        this.LJFF = new C657860PkT();
        this.LJII = ((Boolean) C668970Q5s.LLZ.getValue(null, C668970Q5s.LIZ[220])).booleanValue();
        this.LJIIIZ = new CompositeDisposable();
    }

    @Override // X.InterfaceC653400PdH
    public final void LIZLLL(final C657670PkA param, final Long l, final InterfaceC657780PkL interfaceC657780PkL) {
        String str;
        Intrinsics.checkNotNullParameter(param, "param");
        PreloaderVidItem preloaderVidItem = this.LJI;
        if (preloaderVidItem != null && (str = preloaderVidItem.mVideoId) != null) {
            this.LIZIZ.getClass();
            TTVideoEngine.cancelPreloadTaskByVideoId(str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefechMvInfo:");
        sb.append(param);
        C652010Pb2.LIZLLL(StringBuilderCache.release(sb));
        this.LIZJ.LIZJ(new C268820AYr(param.LIZ, param.LIZIZ, param.LIZJ, param.LIZLLL, Integer.valueOf(param.LJ)), new Function3<C268840AYt, Integer, String, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.mv.MvServiceImpl$prefechMvInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C268840AYt c268840AYt, Integer num, String str2) {
                final C268840AYt c268840AYt2 = c268840AYt;
                int iIntValue = num.intValue();
                String str3 = str2;
                if (c268840AYt2 == null) {
                    InterfaceC657780PkL interfaceC657780PkL2 = interfaceC657780PkL;
                    if (interfaceC657780PkL2 != null) {
                        interfaceC657780PkL2.LIZ(param, iIntValue, str3, "null", null);
                    }
                } else {
                    MvServiceImpl mvServiceImpl = this;
                    final String str4 = mvServiceImpl.LIZ;
                    final String str5 = c268840AYt2.LJIIL;
                    final String str6 = c268840AYt2.LIZ;
                    if (mvServiceImpl.LJII && !TextUtils.isEmpty(str5) && str4 != null && str6 != null) {
                        final MvServiceImpl mvServiceImpl2 = this;
                        final InterfaceC657780PkL interfaceC657780PkL3 = interfaceC657780PkL;
                        final C657670PkA c657670PkA = param;
                        UtilityKotlinExtentionsKt.LIZJ(mvServiceImpl2, new Function1<C0PDH<MvServiceImpl>, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.mv.MvServiceImpl$prefechMvInfo$1.1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(1);
                            }

                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(C0PDH<MvServiceImpl> c0pdh) {
                                C0PDH<MvServiceImpl> doAsync = c0pdh;
                                Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
                                C657860PkT c657860PkT = mvServiceImpl2.LJFF;
                                String str7 = str5;
                                String str8 = str6;
                                String str9 = str4;
                                ALambdaS488S0200000_15 aLambdaS488S0200000_15 = new ALambdaS488S0200000_15(interfaceC657780PkL3, c657670PkA, 113);
                                final String str10 = str4;
                                final C657670PkA c657670PkA2 = c657670PkA;
                                final String str11 = str6;
                                final InterfaceC657780PkL interfaceC657780PkL4 = interfaceC657780PkL3;
                                final String str12 = str5;
                                c657860PkT.LIZ(str7, str8, str9, 3, aLambdaS488S0200000_15, new Function1<String, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.mv.MvServiceImpl.prefechMvInfo.1.1.2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(1);
                                    }

                                    @Override // kotlin.jvm.functions.Function1
                                    public /* bridge */ /* synthetic */ Unit invoke(String str13) {
                                        String str14 = str13;
                                        File file = new File(str10);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("download result:");
                                        sb2.append(c657670PkA2.LIZ);
                                        sb2.append(";fileName:");
                                        sb2.append(str11);
                                        C652010Pb2.LIZLLL(StringBuilderCache.release(sb2));
                                        if (str14 != null && file.exists()) {
                                            InterfaceC657780PkL interfaceC657780PkL5 = interfaceC657780PkL4;
                                            if (interfaceC657780PkL5 != null) {
                                                interfaceC657780PkL5.LIZIZ(c657670PkA2, str14, "", str12);
                                            }
                                        } else {
                                            InterfaceC657780PkL interfaceC657780PkL6 = interfaceC657780PkL4;
                                            if (interfaceC657780PkL6 != null) {
                                                interfaceC657780PkL6.LIZ(c657670PkA2, 10001, "download file not exist", "", str12);
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                });
                                return Unit.INSTANCE;
                            }
                        });
                    } else {
                        c268840AYt2.LJII = "prefechMvInfo";
                        MvServiceImpl mvServiceImpl3 = this;
                        KtvMvPlayer ktvMvPlayer = mvServiceImpl3.LIZIZ;
                        C657720PkF c657720PkF = new C657720PkF(c268840AYt2.LIZ, c268840AYt2.LIZIZ, c268840AYt2.LJIIIZ);
                        Long l2 = l;
                        if (l2 == null) {
                            l2 = this.LJIIIIZZ;
                        }
                        final MvServiceImpl mvServiceImpl4 = this;
                        final C657670PkA c657670PkA2 = param;
                        final InterfaceC657780PkL interfaceC657780PkL4 = interfaceC657780PkL;
                        mvServiceImpl3.LJI = ktvMvPlayer.LJIIZILJ(c657720PkF, l2, new IPreLoaderItemCallBackListener() { // from class: X.0PkI
                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.String] */
                            /* JADX WARN: Type inference failed for: r0v19, types: [X.0IUJ] */
                            @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                            public final void preloadItemInfo(final PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) {
                                int i;
                                String str7;
                                String str8;
                                VideoInfo videoInfo;
                                final MvServiceImpl mvServiceImpl5 = mvServiceImpl4;
                                final C657670PkA c657670PkA3 = c657670PkA2;
                                final C268840AYt c268840AYt3 = c268840AYt2;
                                Intrinsics.checkNotNull(preLoaderItemCallBackInfo);
                                final InterfaceC657780PkL interfaceC657780PkL5 = interfaceC657780PkL4;
                                mvServiceImpl5.getClass();
                                String str9 = null;
                                numValueOf = null;
                                Integer numValueOf = null;
                                if (preLoaderItemCallBackInfo.getKey() == 2) {
                                    DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo = preLoaderItemCallBackInfo.preloadDataInfo;
                                    if (dataLoaderTaskProgressInfo != null) {
                                        str7 = dataLoaderTaskProgressInfo.mLocalFilePath;
                                        str8 = dataLoaderTaskProgressInfo.mKey;
                                    } else {
                                        str7 = null;
                                        str8 = null;
                                    }
                                    final String str10 = mvServiceImpl5.LIZ;
                                    if (str7 != null && !TextUtils.isEmpty(str7)) {
                                        if (TextUtils.isEmpty(str8)) {
                                            if (interfaceC657780PkL5 != null) {
                                                interfaceC657780PkL5.LIZ(c657670PkA3, BuildConfig.VERSION_CODE, "fileKey is null", c268840AYt3.LIZ, c268840AYt3.LJIIL);
                                                return;
                                            }
                                            return;
                                        }
                                        if (str10 != null && str10.length() != 0) {
                                            c268840AYt3.LJIIJJI = str7;
                                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                                            objectRef.element = C657870PkU.LIZ(c268840AYt3.LIZ, str10);
                                            if (!TextUtils.isEmpty(str10)) {
                                                File file = new File(str10);
                                                if (!file.exists()) {
                                                    file.mkdirs();
                                                }
                                                KtvMvPlayer ktvMvPlayer2 = mvServiceImpl5.LIZIZ;
                                                if (str8 == null) {
                                                    str8 = "";
                                                }
                                                String exportPath = (String) objectRef.element;
                                                final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.bytedance.android.livesdk.ktvimpl.mv.MvServiceImpl$handlePreLoadState$1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(1);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function1
                                                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                                        int i2;
                                                        String str11;
                                                        if (bool.booleanValue()) {
                                                            InterfaceC657780PkL interfaceC657780PkL6 = interfaceC657780PkL5;
                                                            if (interfaceC657780PkL6 != null) {
                                                                C657670PkA c657670PkA4 = c657670PkA3;
                                                                String str12 = objectRef.element;
                                                                if (str12 == null) {
                                                                    str12 = "";
                                                                }
                                                                C268840AYt c268840AYt4 = c268840AYt3;
                                                                interfaceC657780PkL6.LIZIZ(c657670PkA4, str12, c268840AYt4.LIZ, c268840AYt4.LJIIL);
                                                            }
                                                        } else {
                                                            Error error = preLoaderItemCallBackInfo.preloadError;
                                                            if (error != null) {
                                                                i2 = error.code;
                                                            } else {
                                                                i2 = 0;
                                                            }
                                                            InterfaceC657780PkL interfaceC657780PkL7 = interfaceC657780PkL5;
                                                            if (interfaceC657780PkL7 != null) {
                                                                C657670PkA c657670PkA5 = c657670PkA3;
                                                                if (error != null) {
                                                                    str11 = error.description;
                                                                } else {
                                                                    str11 = null;
                                                                }
                                                                C268840AYt c268840AYt5 = c268840AYt3;
                                                                interfaceC657780PkL7.LIZ(c657670PkA5, i2, str11, c268840AYt5.LIZ, c268840AYt5.LJIIL);
                                                            }
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                };
                                                ktvMvPlayer2.getClass();
                                                Intrinsics.checkNotNullParameter(exportPath, "exportPath");
                                                TTVideoEngine.copyDataLoaderCache(new C13T7(str8, exportPath, new C14LH() { // from class: X.0IUJ
                                                    @Override // X.C14LH
                                                    public final void LIZ(DataLoaderHelper.DataLoaderCacheInfo dataLoaderCacheInfo) {
                                                        C652010Pb2.LIZLLL("onFileInfo");
                                                    }

                                                    @Override // X.C14LH
                                                    public final void onCopyComplete(boolean z, int i2, String str11) {
                                                        function1.invoke(Boolean.valueOf(z));
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        sb2.append("exportVideo result：");
                                                        sb2.append(z);
                                                        sb2.append('-');
                                                        sb2.append(i2);
                                                        sb2.append("---");
                                                        sb2.append(str11);
                                                        C652010Pb2.LIZLLL(StringBuilderCache.release(sb2));
                                                    }
                                                }));
                                                mvServiceImpl5.LJIIIZ.add(Observable.fromCallable(new Callable() { // from class: X.02QZ
                                                    @Override // java.util.concurrent.Callable
                                                    public final Object call() {
                                                        File[] fileArrListFiles;
                                                        List list;
                                                        MvServiceImpl mvServiceImpl6 = mvServiceImpl5;
                                                        String dirPath = str10;
                                                        mvServiceImpl6.getClass();
                                                        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
                                                        File file2 = new File(dirPath);
                                                        if (file2.isDirectory() && (fileArrListFiles = file2.listFiles()) != null && (list = ArraysKt___ArraysKt.toList(fileArrListFiles)) != null && !list.isEmpty() && list.size() >= 8) {
                                                            List listTake = CollectionsKt___CollectionsKt.take(CollectionsKt___CollectionsKt.sortedWith(list, new Comparator() { // from class: X.02QK
                                                                /* JADX WARN: Multi-variable type inference failed */
                                                                @Override // java.util.Comparator
                                                                public final int compare(T t2, T t3) {
                                                                    return ComparisonsKt__ComparisonsKt.compareValues(Long.valueOf(((File) t3).lastModified()), Long.valueOf(((File) t2).lastModified()));
                                                                }
                                                            }), 5);
                                                            ArrayList arrayList = new ArrayList();
                                                            for (Object obj : list) {
                                                                if (!listTake.contains(obj)) {
                                                                    arrayList.add(obj);
                                                                }
                                                            }
                                                            Iterator it = arrayList.iterator();
                                                            while (it.hasNext()) {
                                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) it.next());
                                                            }
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                }).subscribeOn(Schedulers.io()).observeOn(Schedulers.single()).subscribe(new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(230), 295), new AConsumerS102S0100000_15((Function1) AFLambdaS369S0000000_15.get$arr$(231), 295)));
                                            }
                                            DataLoaderHelper.DataLoaderTaskProgressInfo dataLoaderTaskProgressInfo2 = preLoaderItemCallBackInfo.preloadDataInfo;
                                            if (dataLoaderTaskProgressInfo2 != null && (videoInfo = dataLoaderTaskProgressInfo2.LIZ) != null) {
                                                numValueOf = Integer.valueOf(videoInfo.mVideoDuration);
                                            }
                                            c268840AYt3.LJIIJ = numValueOf;
                                            return;
                                        }
                                        if (interfaceC657780PkL5 == null) {
                                            return;
                                        }
                                        interfaceC657780PkL5.LIZIZ(c657670PkA3, str7, c268840AYt3.LIZ, c268840AYt3.LJIIL);
                                        return;
                                    }
                                    if (interfaceC657780PkL5 == null) {
                                        return;
                                    }
                                    interfaceC657780PkL5.LIZ(c657670PkA3, 10001, "download file not exist", c268840AYt3.LIZ, c268840AYt3.LJIIL);
                                    return;
                                }
                                if (preLoaderItemCallBackInfo.getKey() != 3) {
                                    return;
                                }
                                Error error = preLoaderItemCallBackInfo.preloadError;
                                if (error != null) {
                                    i = error.code;
                                } else {
                                    i = 0;
                                }
                                if (interfaceC657780PkL5 == null) {
                                    return;
                                }
                                if (error != null) {
                                    str9 = error.description;
                                }
                                interfaceC657780PkL5.LIZ(c657670PkA3, i, str9, c268840AYt3.LIZ, c268840AYt3.LJIIL);
                            }
                        });
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
