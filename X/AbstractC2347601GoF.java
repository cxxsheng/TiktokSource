package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GoF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2347601GoF {
    public final String LIZ;
    public final View LIZIZ;
    public final int LIZJ;
    public final Function2<View, Function0<Unit>, Unit> LIZLLL;
    public int LJ;

    public abstract void LIZ();

    public abstract void LIZIZ();

    public abstract void LIZJ();

    public final int hashCode() {
        return (((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ;
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnimationRequest(card = ");
        sb.append(this.LIZIZ.getClass().getSimpleName());
        sb.append('@');
        sb.append(this.LIZIZ.hashCode());
        sb.append(", id=");
        sb.append(this.LIZ);
        sb.append(", animType=");
        if (this.LIZJ == 0) {
            str = "show";
        } else {
            str = "hide";
        }
        sb.append(str);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof AbstractC2347601GoF)) {
            return false;
        }
        AbstractC2347601GoF abstractC2347601GoF = (AbstractC2347601GoF) obj;
        if (!Intrinsics.areEqual(this.LIZ, abstractC2347601GoF.LIZ) || this.LIZJ != abstractC2347601GoF.LIZJ) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC2347601GoF(String id, View view, int i, Function2<? super View, ? super Function0<Unit>, Unit> animation) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(animation, "animation");
        this.LIZ = id;
        this.LIZIZ = view;
        this.LIZJ = i;
        this.LIZLLL = animation;
    }
}
