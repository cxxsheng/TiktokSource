package Y;

import X.C1874860ymP;
import X.C1875090ymm;
import X.C1875110ymo;
import X.C1875330ynA;
import X.C1884600z27;
import X.C1886090z4W;
import X.C1891460zDB;
import X.InterfaceC1875050ymi;
import X.WindowCallbackC1907300zcj;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.widget.fresco.SlcPipelineDraweeController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.RecommendImpl;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.ies.xelement.bytedlottie.LynxBytedLottieView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.xelement.markdown.MarkdownShadowNode;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.interfaces.SettableDraweeHierarchy;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;

/* loaded from: classes32.dex */
public class ARunnableS373S0100000_37 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$16(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        LynxBytedLottieView.m491destroy$lambda26((LynxBytedLottieView) aRunnableS373S0100000_37.l0);
    }

    public static final void run$6(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        ALambdaS868S0100000_37.m3194lambda$semisugar$invoke$lambda0$0$0((Function0) aRunnableS373S0100000_37.l0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$13(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        try {
            ((Runnable) aRunnableS373S0100000_37.l0).run();
        } catch (Throwable unused) {
        }
    }

    public static final void run$10(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        ((C1886090z4W) aRunnableS373S0100000_37.l0).b.LIZ.c.setVisibility(8);
    }

    public static final void run$11(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        Function0 tmp0 = (Function0) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static final void run$12(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        ((C1891460zDB) aRunnableS373S0100000_37.l0).LJ.cancel();
    }

    public static final void run$17(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        MarkdownShadowNode markdownShadowNode = (MarkdownShadowNode) aRunnableS373S0100000_37.l0;
        markdownShadowNode.f8149O = true;
        markdownShadowNode.markDirty();
    }

    public static final void run$18(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        WindowCallbackC1907300zcj this$0 = (WindowCallbackC1907300zcj) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
    }

    public static final void run$2(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        C1875110ymo this$0 = (C1875110ymo) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZJ.LIZIZ();
    }

    public static final void run$3(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        C1875110ymo this$0 = (C1875110ymo) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZJ.onCancel();
    }

    public static final void run$5(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        C1875110ymo this$0 = (C1875110ymo) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZJ.LIZJ();
    }

    public static final void run$7(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        Function0 runnable = (Function0) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        runnable.invoke();
    }

    public static final void run$8(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        Function0 runnable = (Function0) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        runnable.invoke();
    }

    public static final void run$9(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        Function0 runnable = (Function0) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(runnable, "$runnable");
        runnable.invoke();
    }

    public static final void run$0(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        RecommendImpl this$0 = (RecommendImpl) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((C1875330ynA) this$0.LIZIZ.getValue()).LIZIZ();
    }

    public static final void run$15(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        C1884600z27 c1884600z27 = (C1884600z27) aRunnableS373S0100000_37.l0;
        if (c1884600z27.LIZ()) {
            SlcPipelineDraweeController slcPipelineDraweeController = c1884600z27.LIZLLL;
            slcPipelineDraweeController.g = false;
            slcPipelineDraweeController.a.scheduleDeferredRelease(slcPipelineDraweeController);
        }
    }

    public static final void run$14(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        boolean z;
        C1884600z27 c1884600z27 = (C1884600z27) aRunnableS373S0100000_37.l0;
        if (c1884600z27.LIZ()) {
            final SlcPipelineDraweeController slcPipelineDraweeController = c1884600z27.LIZLLL;
            slcPipelineDraweeController.getClass();
            if (slcPipelineDraweeController.d != null) {
                z = true;
            } else {
                z = false;
            }
            SlcDebug.LIZ(z, null, null);
            slcPipelineDraweeController.a.cancelDeferredRelease(slcPipelineDraweeController);
            slcPipelineDraweeController.g = true;
            if (!slcPipelineDraweeController.h) {
                slcPipelineDraweeController.LIZIZ().onSubmit(slcPipelineDraweeController.e, slcPipelineDraweeController.f);
                SettableDraweeHierarchy settableDraweeHierarchy = slcPipelineDraweeController.d;
                if (settableDraweeHierarchy != null) {
                    settableDraweeHierarchy.setProgress(0.0f, true);
                }
                slcPipelineDraweeController.h = true;
                DataSource<CloseableReference<CloseableImage>> dataSource = slcPipelineDraweeController.p.get();
                slcPipelineDraweeController.i = dataSource;
                final String str = slcPipelineDraweeController.e;
                final boolean zHasResult = dataSource.hasResult();
                dataSource.subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0z1x
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                        slcPipelineDraweeController.LJ(str, dataSource2, dataSource2.getFailureCause(), true);
                    }

                    @Override // com.facebook.datasource.BaseDataSubscriber, com.facebook.datasource.DataSubscriber
                    public final void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                        SettableDraweeHierarchy settableDraweeHierarchy2;
                        boolean zIsFinished = dataSource2.isFinished();
                        float progress = dataSource2.getProgress();
                        SlcPipelineDraweeController slcPipelineDraweeController2 = slcPipelineDraweeController;
                        if (!slcPipelineDraweeController2.LIZLLL(str, dataSource2)) {
                            dataSource2.close();
                        } else {
                            if (zIsFinished || (settableDraweeHierarchy2 = slcPipelineDraweeController2.d) == null) {
                                return;
                            }
                            settableDraweeHierarchy2.setProgress(progress, false);
                        }
                    }

                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onNewResultImpl(DataSource<CloseableReference<CloseableImage>> dataSource2) {
                        Animatable animatable;
                        boolean zIsFinished = dataSource2.isFinished();
                        boolean zHasMultipleResults = dataSource2.hasMultipleResults();
                        float progress = dataSource2.getProgress();
                        CloseableReference<CloseableImage> result = dataSource2.getResult();
                        if (result != null) {
                            SlcPipelineDraweeController slcPipelineDraweeController2 = slcPipelineDraweeController;
                            String str2 = str;
                            boolean z2 = zHasResult;
                            if (!slcPipelineDraweeController2.LIZLLL(str2, dataSource2)) {
                                CloseableReference.closeSafely(result);
                                dataSource2.close();
                                return;
                            }
                            try {
                                Drawable drawableLIZ = C1884750z2M.LIZ(result, slcPipelineDraweeController2.o, slcPipelineDraweeController2.k);
                                if (drawableLIZ != null) {
                                    CloseableReference<CloseableImage> closeableReference = slcPipelineDraweeController2.j;
                                    Object obj = slcPipelineDraweeController2.k;
                                    slcPipelineDraweeController2.j = result;
                                    slcPipelineDraweeController2.k = drawableLIZ;
                                    Animatable animatable2 = null;
                                    try {
                                        if (zIsFinished) {
                                            slcPipelineDraweeController2.i = null;
                                            SettableDraweeHierarchy settableDraweeHierarchy2 = slcPipelineDraweeController2.d;
                                            if (settableDraweeHierarchy2 != null) {
                                                settableDraweeHierarchy2.setImage(drawableLIZ, 1.0f, z2);
                                            }
                                            HashMap map = new HashMap();
                                            map.put("image", result.cloneOrNull());
                                            BaseControllerListener<ImageInfo> baseControllerListenerLIZIZ = slcPipelineDraweeController2.LIZIZ();
                                            CloseableImage closeableImageLIZLLL = C1884750z2M.LIZLLL(result);
                                            Object obj2 = slcPipelineDraweeController2.k;
                                            if (obj2 instanceof Animatable) {
                                                animatable = (Animatable) obj2;
                                            } else {
                                                animatable = null;
                                            }
                                            baseControllerListenerLIZIZ.onFinalImageSet(str2, closeableImageLIZLLL, animatable, slcPipelineDraweeController2.f5353m, map);
                                        } else if (zHasMultipleResults) {
                                            SettableDraweeHierarchy settableDraweeHierarchy3 = slcPipelineDraweeController2.d;
                                            if (settableDraweeHierarchy3 != null) {
                                                settableDraweeHierarchy3.setImage(drawableLIZ, 1.0f, z2);
                                            }
                                            BaseControllerListener<ImageInfo> baseControllerListenerLIZIZ2 = slcPipelineDraweeController2.LIZIZ();
                                            CloseableImage closeableImageLIZLLL2 = C1884750z2M.LIZLLL(result);
                                            Object obj3 = slcPipelineDraweeController2.k;
                                            if (obj3 instanceof Animatable) {
                                                animatable2 = (Animatable) obj3;
                                            }
                                            baseControllerListenerLIZIZ2.onFinalImageSet(str2, closeableImageLIZLLL2, animatable2);
                                        } else {
                                            SettableDraweeHierarchy settableDraweeHierarchy4 = slcPipelineDraweeController2.d;
                                            if (settableDraweeHierarchy4 != null) {
                                                settableDraweeHierarchy4.setImage(drawableLIZ, progress, z2);
                                            }
                                            BaseControllerListener<ImageInfo> baseControllerListenerLIZIZ3 = slcPipelineDraweeController2.LIZIZ();
                                            CloseableImage closeableImageLIZLLL3 = C1884750z2M.LIZLLL(result);
                                            Object obj4 = slcPipelineDraweeController2.k;
                                            if (obj4 instanceof Animatable) {
                                                animatable2 = (Animatable) obj4;
                                            }
                                            baseControllerListenerLIZIZ3.onIntermediateImageSet(str2, closeableImageLIZLLL3, animatable2);
                                        }
                                        if (closeableReference == null || closeableReference == result) {
                                            return;
                                        } else {
                                            return;
                                        }
                                    } finally {
                                        if (obj != null && obj != drawableLIZ && (obj instanceof InterfaceC1331420kdt)) {
                                            ((InterfaceC1331420kdt) obj).dropCaches();
                                        }
                                        if (closeableReference != null && closeableReference != result) {
                                            CloseableReference.closeSafely(closeableReference);
                                        }
                                    }
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Unrecognized image class: ");
                                sb.append(result.get());
                                throw new UnsupportedOperationException(StringBuilderCache.release(sb));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.fre.slc6", "oneresint1", "java/lang/Exception", ProfileManager.VERSION);
                                CloseableReference.closeSafely(result);
                                slcPipelineDraweeController2.LJ(str2, dataSource2, e, zIsFinished);
                                return;
                            }
                        }
                        if (!zIsFinished) {
                            return;
                        }
                        slcPipelineDraweeController.LJ(str, dataSource2, new NullPointerException(), true);
                    }
                }, slcPipelineDraweeController.b);
            }
        }
    }

    public static final void run$4(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        C1875110ymo this$0 = (C1875110ymo) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        List<Asset> list = this$0.LIZ;
        ArrayList arrayList = new ArrayList();
        for (Asset asset : list) {
            Iterator it = ((CopyOnWriteArrayList) this$0.LJII).iterator();
            while (true) {
                if (it.hasNext()) {
                    Object next = it.next();
                    if (Intrinsics.areEqual(((MaterialFeatureBean) next).getAsset().getLocalId(), asset.getLocalId())) {
                        if (next != null) {
                            arrayList.add(next);
                        }
                    }
                }
            }
        }
        this$0.LIZJ.LIZLLL(arrayList);
    }

    public static final void run$1(ARunnableS373S0100000_37 aRunnableS373S0100000_37) {
        C1875090ymm this$0 = (C1875090ymm) aRunnableS373S0100000_37.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        synchronized (this$0.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cancelAll[] recommendTemplateTasks size: ");
            sb.append(((CopyOnWriteArrayList) this$0.LIZIZ).size());
            sb.append(", bimTasks size: ");
            sb.append(((ConcurrentHashMap) this$0.LIZJ).size());
            sb.append(", bimExtractCreator size: ");
            sb.append(((ConcurrentHashMap) this$0.LIZLLL).size());
            C1874860ymP.LIZIZ("recommend_scheduler ", StringBuilderCache.release(sb));
            Iterator it = ((CopyOnWriteArrayList) this$0.LIZIZ).iterator();
            while (it.hasNext()) {
                ((C1875110ymo) it.next()).LIZ();
            }
            for (Map.Entry entry : ((ConcurrentHashMap) this$0.LIZJ).entrySet()) {
                String str = (String) entry.getKey();
                Job job = (Job) entry.getValue();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cancel:");
                sb2.append(str);
                sb2.append(' ');
                C1874860ymP.LIZ("recommend_scheduler ", StringBuilderCache.release(sb2));
                if (job.isActive()) {
                    Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                }
            }
            for (Map.Entry entry2 : ((ConcurrentHashMap) this$0.LIZLLL).entrySet()) {
                ((InterfaceC1875050ymi) entry2.getValue()).release();
            }
            ((ConcurrentHashMap) this$0.LIZJ).clear();
            ((ConcurrentHashMap) this$0.LIZLLL).clear();
            ((CopyOnWriteArrayList) this$0.LIZIZ).clear();
            ((ConcurrentHashMap) this$0.LJ).clear();
        }
    }

    public ARunnableS373S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ARunnableS373S0100000_37(WindowCallbackC1907300zcj windowCallbackC1907300zcj, int i, long j, long j2, long j3, int i2) {
        this.$t = i2;
        this.l0 = windowCallbackC1907300zcj;
    }
}
