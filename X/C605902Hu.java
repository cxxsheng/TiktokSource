package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.02Hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C605902Hu<T> implements ObservableOnSubscribe {
    public final /* synthetic */ String LIZ;

    public C605902Hu(String str) {
        this.LIZ = str;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Integer> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            if (StringsKt__StringsJVMKt.endsWith$default(this.LIZ, ".zip", false, 2, null)) {
                String strSubstring = this.LIZ.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) this.LIZ, ".zip", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                C0HQ2.LIZLLL(new File(this.LIZ), new File(strSubstring));
                it.onNext(1);
                return;
            }
            it.onError(new Throwable("file Path not ended with .zip!"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lot.LottieFileManager$unzipFileObservable$1", "sub1", "java/lang/Exception", ProfileManager.VERSION);
            it.onError(e);
        }
    }
}
