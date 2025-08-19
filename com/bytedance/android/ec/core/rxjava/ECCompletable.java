package com.bytedance.android.ec.core.rxjava;

import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.annotations.SchedulerSupport;
import io.reactivex.internal.functions.ObjectHelper;

/* loaded from: classes27.dex */
public class ECCompletable {
    @SchedulerSupport("none")
    @CheckReturnValue
    public static Completable mergeArray(CompletableSource... completableSourceArr) {
        ObjectHelper.requireNonNull(completableSourceArr, "sources is null");
        if (completableSourceArr.length == 0) {
            return Completable.complete();
        }
        if (completableSourceArr.length == 1) {
            return Completable.wrap(completableSourceArr[0]);
        }
        return new ECCompletableMergeArray(completableSourceArr);
    }
}
