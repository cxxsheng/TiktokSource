package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.property.EnableLargeTransaction;
import com.ss.android.ugc.aweme.property.EnableLargeTransactionNotReplaceIntent;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718120RzT {
    public final Function0<Intent> LIZ;
    public final Intent LIZIZ;

    public final Intent LIZJ() {
        if (EnableLargeTransaction.LIZ() && EnableLargeTransactionNotReplaceIntent.LIZ() && this.LIZIZ.getExtras() != null) {
            return this.LIZIZ;
        }
        return this.LIZ.invoke();
    }

    public final <T extends Parcelable> T LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (T) LIZJ().getParcelableExtra(key);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C718120RzT(Function0<? extends Intent> realIntentGetter) {
        Intrinsics.checkNotNullParameter(realIntentGetter, "realIntentGetter");
        this.LIZ = realIntentGetter;
        this.LIZIZ = new Intent();
    }

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction.LIZ.getClass();
            LargeTransaction.LIZ(context);
        }
    }

    public final void LIZLLL(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            Intent intentInvoke = this.LIZ.invoke();
            Intent intent = this.LIZIZ;
            largeTransaction.getClass();
            LargeTransaction.LIZLLL(context, intentInvoke, intent, bundle, true);
        }
    }

    public final void LJ(Context context, Bundle outState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (EnableLargeTransaction.LIZ()) {
            LargeTransaction largeTransaction = LargeTransaction.LIZ;
            LIZJ();
            largeTransaction.getClass();
            LargeTransaction.LJIIL(context, outState);
        }
    }
}
