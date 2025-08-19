package X;

import Y.AConsumerS125S0100000_38;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.optimize.AbsPartRequest;
import com.bytedance.ies.ugc.aweme.book.book.optimize.BookRequestPreload;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.Disposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;

/* renamed from: X.103h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192258103h implements InterfaceC192265103o<AnonymousClass1040, BookDetailParams> {
    public static final RenamedLruCache<Integer, BookRequestPreload> LIZJ = new RenamedLruCache<>(10);
    public Disposable LIZ;
    public boolean LIZIZ;

    @Override // X.InterfaceC192265103o
    public final void LIZ(BookDetailParams bookDetailParams) {
        BookRequestPreload bookRequestPreloadRemove;
        Disposable disposable = this.LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        if (bookDetailParams != null && (bookRequestPreloadRemove = LIZJ.remove(Integer.valueOf(C192257103g.LIZ(bookDetailParams)))) != null) {
            try {
                CoroutineScopeKt.cancel$default(bookRequestPreloadRemove.LIZIZ, null, 1, null);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.boo.boo.opt.boo15", "ocle", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }

    @Override // X.InterfaceC192265103o
    public final boolean LIZIZ(BookDetailParams bookDetailParams, C192263103m response) {
        BookRequestPreload bookRequestPreload;
        Intrinsics.checkNotNullParameter(response, "response");
        if (bookDetailParams != null && (bookRequestPreload = LIZJ.get(Integer.valueOf(C192257103g.LIZ(bookDetailParams)))) != null) {
            if (bookDetailParams.isRetry() && this.LIZIZ) {
                bookRequestPreload.LIZ(bookRequestPreload.LIZ);
                return true;
            }
            this.LIZIZ = true;
            this.LIZ = ((AbsPartRequest) bookRequestPreload.LIZJ.getValue()).LIZ().subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(response, (InterfaceC192256103f<AnonymousClass1040>) 28), 11), new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(response, (InterfaceC192256103f<AnonymousClass1040>) 29), 11));
            return true;
        }
        return false;
    }
}
