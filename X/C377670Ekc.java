package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.service.integrate.database.LocalizeDbException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ekc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377670Ekc<V> {
    public static final /* synthetic */ int LJ = 0;
    public final V LIZ;
    public final LocalizeDbException LIZIZ;
    public String LIZJ;
    public long LIZLLL;

    public C377670Ekc() {
        throw null;
    }

    public final boolean LIZJ() {
        if (this.LIZIZ == null) {
            return true;
        }
        return false;
    }

    public final int LIZ() {
        LocalizeDbException localizeDbException = this.LIZIZ;
        if (localizeDbException != null) {
            return localizeDbException.getErrorCode();
        }
        return 0;
    }

    public final String LIZIZ() {
        String message;
        if (LIZJ()) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("inner_code:");
        sb.append(LIZ());
        sb.append(", msg:");
        LocalizeDbException localizeDbException = this.LIZIZ;
        if (localizeDbException != null) {
            message = localizeDbException.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (LIZJ()) {
            block.invoke(this.LIZ);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C377670Ekc(Object obj, LocalizeDbException localizeDbException) {
        this.LIZ = obj;
        this.LIZIZ = localizeDbException;
        this.LIZJ = "";
        this.LIZLLL = -1L;
    }
}
