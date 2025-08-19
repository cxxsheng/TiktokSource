package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0mK5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1396020mK5 {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ(List list, ArrayList arrayList, final float f, final float f2) {
        if (arrayList == null) {
            Observable observableError = Observable.error(new Throwable());
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
            return observableError;
        }
        if (list == null) {
            Observable observableError2 = Observable.error(new Throwable());
            Intrinsics.checkNotNullExpressionValue(observableError2, "error(...)");
            return observableError2;
        }
        if (list.size() <= arrayList.size()) {
            Observable observableEmpty = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
            return observableEmpty;
        }
        final ArrayList arrayList2 = new ArrayList();
        int size = list.size();
        for (int size2 = arrayList.size(); size2 < size; size2++) {
            String str = (String) list.get(size2);
            String separator = File.separator;
            Intrinsics.checkNotNullExpressionValue(separator, "separator");
            String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(str, separator, (String) null, 2, (Object) null);
            Context contextLJI = C1621630sBy.LJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strSubstringAfterLast$default);
            sb.append(size2);
            String strLIZJ = C1952607e5.LIZJ(contextLJI, StringBuilderCache.release(sb));
            if (strLIZJ == null) {
                Observable observableError3 = Observable.error(new Throwable());
                Intrinsics.checkNotNullExpressionValue(observableError3, "error(...)");
                return observableError3;
            }
            arrayList.add(strLIZJ);
            arrayList2.add(new Pair(list.get(size2), strLIZJ));
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.12Nv
            /* JADX WARN: Type inference failed for: r2v0, types: [X.0G30] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Float> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                final C19788612Nt c19788612Nt = new C19788612Nt(arrayList2, new InterfaceC19788912Nw() { // from class: X.0G30
                    @Override // X.InterfaceC19788912Nw
                    public final void onFinished() {
                        emitter.onComplete();
                    }

                    @Override // X.InterfaceC19788912Nw
                    public final void onFailed() {
                        emitter.onError(new Throwable());
                    }

                    @Override // X.InterfaceC19788912Nw
                    public final void onProgress(float f3) {
                        emitter.onNext(Float.valueOf(f3));
                    }
                }, f, f2);
                emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.12Nx
                    @Override // X.InterfaceC1630620sQT
                    public final void cancel() {
                        c19788612Nt.cancel();
                    }
                });
                c19788612Nt.LIZIZ();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "let(...)");
        return observableCreate;
    }
}
