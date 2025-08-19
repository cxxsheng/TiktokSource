package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import dmt.av.video.SingleImageCoverBitmapData;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Tgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757440Tgh {
    public final Context LIZ;
    public final InterfaceC756950Tfu LIZIZ;
    public final CreationData LIZJ;
    public final Executor LIZLLL;
    public final boolean LJ;
    public final Function1<Boolean, Unit> LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v19, types: [T, java.util.concurrent.CountDownLatch] */
    public final void LIZ() {
        final String sourcePath;
        CountDownLatch countDownLatch;
        SingleImageCoverBitmapData fakePreviewData = this.LIZJ.getShootModel().getFakePreviewData();
        if (fakePreviewData != null && true == fakePreviewData.fromGLCache() && (sourcePath = fakePreviewData.getSourcePath()) != null) {
            if (FileUtils.LIZJ(sourcePath)) {
                SingleImageCoverBitmapData.Companion.getClass();
                C0RLD.LIZ(sourcePath, true, "", true, 0L, true);
                return;
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (this.LJ) {
                objectRef.element = new CountDownLatch(1);
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC741680SwN) CollectionsKt___CollectionsKt.first((List) this.LIZIZ.LJJIJLIJ())).getEditor().LJIIJ().LLIIII(this.LIZ, C766840Tvr.LIZ(10005, 1.0f, 2, null, PreviewFrameConfig.TaskFrom.ORIGIN_RESOURCE_EXPORT_TASK, false, 40)).subscribeOn(Schedulers.from(this.LIZLLL)).observeOn(Schedulers.from(this.LIZLLL)).subscribe(new Observer<C503050JhM>() { // from class: X.0Tgi
                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onComplete() {
                    CountDownLatch countDownLatch2 = objectRef.element;
                    if (countDownLatch2 != null) {
                        countDownLatch2.countDown();
                    }
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.LJFF.invoke(Boolean.FALSE);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C0RLD c0rld = SingleImageCoverBitmapData.Companion;
                    String str = sourcePath;
                    String strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(e);
                    c0rld.getClass();
                    C0RLD.LIZ(str, false, strStackTraceToString, false, jCurrentTimeMillis2, true);
                }

                @Override // io.reactivex.Observer
                public final void onNext(C503050JhM c503050JhM) throws Throwable {
                    C503050JhM frame = c503050JhM;
                    Intrinsics.checkNotNullParameter(frame, "frame");
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    VEUtils.saveBitmapToPath(frame.LIZ, sourcePath, Bitmap.CompressFormat.JPEG);
                    boolean zLIZJ = FileUtils.LIZJ(sourcePath);
                    C0RLD c0rld = SingleImageCoverBitmapData.Companion;
                    String str = sourcePath;
                    c0rld.getClass();
                    C0RLD.LIZ(str, false, "", zLIZJ, jCurrentTimeMillis2, true);
                    this.LJFF.invoke(Boolean.TRUE);
                }
            });
            if (this.LJ && (countDownLatch = (CountDownLatch) objectRef.element) != null) {
                countDownLatch.await();
            }
        }
    }

    public C757440Tgh(Context context, InterfaceC756950Tfu project, CreationData creationData, Executor executor) {
        AFLambdaS375S0000000_18 done = AFLambdaS375S0000000_18.get$arr$(263);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(project, "project");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(done, "done");
        this.LIZ = context;
        this.LIZIZ = project;
        this.LIZJ = creationData;
        this.LIZLLL = executor;
        this.LJ = true;
        this.LJFF = done;
    }
}
