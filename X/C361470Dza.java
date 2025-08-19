package X;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.behavior.LynxContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C361470Dza {
    public final String LIZ;
    public final Context LIZIZ;
    public final LifecycleOwner LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Map<String, Object> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C361470Dza)) {
            return false;
        }
        C361470Dza c361470Dza = (C361470Dza) obj;
        return Intrinsics.areEqual(this.LIZ, c361470Dza.LIZ) && Intrinsics.areEqual(this.LIZIZ, c361470Dza.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c361470Dza.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c361470Dza.LIZLLL) && Intrinsics.areEqual(this.LJ, c361470Dza.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        LifecycleOwner lifecycleOwner = this.LIZJ;
        return ((((iHashCode + (lifecycleOwner == null ? 0 : lifecycleOwner.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GulListViewConfig(pageName=");
        sb.append(this.LIZ);
        sb.append(", context=");
        sb.append(this.LIZIZ);
        sb.append(", lifecycleOwner=");
        sb.append(this.LIZJ);
        sb.append(", requestParams=");
        sb.append(this.LIZLLL);
        sb.append(", logExtra=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C361470Dza(String pageName, LynxContext context, AppCompatActivity appCompatActivity, Map requestParams, Map logExtra) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.LIZ = pageName;
        this.LIZIZ = context;
        this.LIZJ = appCompatActivity;
        this.LIZLLL = requestParams;
        this.LJ = logExtra;
    }
}
