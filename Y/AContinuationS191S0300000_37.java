package Y;

import X.C1382910lyw;
import X.C1776250wDM;
import X.C1894850zIe;
import X.C1894860zIf;
import X.C1G59;
import X.C2268221DjV;
import X.C676810QZw;
import X.C719950S5u;
import X.InterfaceC1881990yxu;
import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import bolts.TaskCompletionSource;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.facebook.cache.common.CacheKey;
import com.facebook.imagepipeline.cache.BufferedDiskCache;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.image.extract.ConcurrentImageGroupUploader;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.bduploader.BDImageInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AContinuationS191S0300000_37 implements Continuation {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // bolts.Continuation
    public /* bridge */ /* synthetic */ Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(task);
            case 1:
                return then$1(this, task);
            default:
                return null;
        }
    }

    public Task<Boolean> then$0(Task<Boolean> task) {
        BufferedDiskCache bufferedDiskCache;
        if (!task.isCancelled() && !task.isFaulted() && task.getResult().booleanValue()) {
            return Task.forResult(Boolean.TRUE);
        }
        if (!((ImagePipeline) this.l2).isCustomCacheMapNullOrEmpty() && (bufferedDiskCache = ((ImagePipeline) this.l2).mCustomImageBufferedDiskCacheMap.get(((ImageRequest) this.l0).getCustomCacheName())) != null) {
            return bufferedDiskCache.contains((CacheKey) this.l1);
        }
        return Task.forResult(Boolean.FALSE);
    }

    public static final Object then$1(AContinuationS191S0300000_37 aContinuationS191S0300000_37, Task task) {
        if (task.isFaulted()) {
            ((C1894850zIe) aContinuationS191S0300000_37.l0).cancel();
            ((Function0) aContinuationS191S0300000_37.l1).invoke();
            return null;
        }
        C1894860zIf c1894860zIf = (C1894860zIf) aContinuationS191S0300000_37.l2;
        final Function0 function0 = (Function0) aContinuationS191S0300000_37.l1;
        c1894860zIf.LIZIZ(new Runnable() { // from class: X.0Jbh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function0.invoke();
            }
        });
        String sdkV4AuthKey = C2268221DjV.LIZ().LJIJJLI().getSdkV4AuthKey("");
        if (TextUtils.isEmpty(sdkV4AuthKey)) {
            sdkV4AuthKey = C1382910lyw.LIZ();
        }
        UploadAuthKeyConfig config = (UploadAuthKeyConfig) GsonProtectorUtils.fromJson(CukaieManifest.LJ(), sdkV4AuthKey, UploadAuthKeyConfig.class);
        if (config != null && config.d != null) {
            Object result = task.getResult();
            Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
            final List<C719950S5u> imageGroup = (List) result;
            Intrinsics.checkNotNullParameter(imageGroup, "imageGroup");
            Intrinsics.checkNotNullParameter(config, "config");
            if (C676810QZw.LIZ(imageGroup)) {
                Task taskForError = Task.forError(new IllegalStateException("the upload list is empty"));
                Intrinsics.checkNotNullExpressionValue(taskForError, "forError(...)");
                return taskForError;
            }
            for (C719950S5u c719950S5u : imageGroup) {
                if (c719950S5u.LIZLLL.length() == 0) {
                    Task taskForError2 = Task.forError(new IllegalStateException("SOURCE PATH IS EMPTY"));
                    Intrinsics.checkNotNullExpressionValue(taskForError2, "forError(...)");
                    return taskForError2;
                }
                if (!new File(c719950S5u.LIZLLL).exists()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SOURCE PATH IS NOT EXIST：");
                    sb.append(c719950S5u.LIZLLL);
                    Task taskForError3 = Task.forError(new IllegalStateException(StringBuilderCache.release(sb)));
                    Intrinsics.checkNotNullExpressionValue(taskForError3, "forError(...)");
                    return taskForError3;
                }
            }
            final TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageGroup, 10));
            Iterator it = imageGroup.iterator();
            while (it.hasNext()) {
                arrayList.add(((C719950S5u) it.next()).LIZLLL);
            }
            UploadImageConfig frameUploadConfig = config.d;
            Intrinsics.checkNotNullExpressionValue(frameUploadConfig, "frameUploadConfig");
            UploadSettingConfig uploadSettingConfig = config.b;
            Intrinsics.checkNotNullExpressionValue(uploadSettingConfig, "uploadSettingConfig");
            new ConcurrentImageGroupUploader(arrayList, frameUploadConfig, uploadSettingConfig, "EditPageImageExtractor", new InterfaceC1881990yxu() { // from class: X.0yxr
                public final /* synthetic */ String LIZJ = "EditPageImageExtractor";

                @Override // X.InterfaceC1881990yxu
                public final void LIZ() {
                }

                @Override // X.InterfaceC1881990yxu
                public final void LIZIZ(AbstractC1881930yxo result2) {
                    Intrinsics.checkNotNullParameter(result2, "result");
                    if (result2 instanceof C1881940yxp) {
                        for (C719950S5u c719950S5u2 : imageGroup) {
                            C1881940yxp c1881940yxp = (C1881940yxp) result2;
                            if (c1881940yxp.LIZ.get(c719950S5u2.LIZLLL) != null) {
                                BDImageInfo bDImageInfo = c1881940yxp.LIZ.get(c719950S5u2.LIZLLL);
                                Intrinsics.checkNotNull(bDImageInfo);
                                if (!TextUtils.isEmpty(bDImageInfo.mImageTosKey)) {
                                    BDImageInfo bDImageInfo2 = c1881940yxp.LIZ.get(c719950S5u2.LIZLLL);
                                    Intrinsics.checkNotNull(bDImageInfo2);
                                    String mImageTosKey = bDImageInfo2.mImageTosKey;
                                    Intrinsics.checkNotNullExpressionValue(mImageTosKey, "mImageTosKey");
                                    c719950S5u2.LIZ = mImageTosKey;
                                }
                            }
                        }
                        taskCompletionSource.LIZJ(imageGroup);
                        return;
                    }
                    if (result2 instanceof C1881950yxq) {
                        C530450KkS c530450KkS = C530450KkS.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append('[');
                        sb2.append(this.LIZJ);
                        sb2.append("] msg: ");
                        C1881950yxq c1881950yxq = (C1881950yxq) result2;
                        sb2.append(c1881950yxq.LIZ.getMessage());
                        C1G59.LJI(c530450KkS, StringBuilderCache.release(sb2));
                        taskCompletionSource.LIZIZ(c1881950yxq.LIZ);
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }).LIZ();
            Task task2 = taskCompletionSource.getTask();
            Intrinsics.checkNotNullExpressionValue(task2, "getTask(...)");
            return task2;
        }
        C1G59.LJI(C1776250wDM.LIZIZ, "frame upload config not existed");
        ((C1894850zIe) aContinuationS191S0300000_37.l0).cancel();
        return null;
    }

    public AContinuationS191S0300000_37(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l0 = obj2;
        this.l1 = obj3;
    }
}
