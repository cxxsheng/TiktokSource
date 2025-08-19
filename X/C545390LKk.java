package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.ComposerType;
import com.ss.android.ugc.aweme.services.composer.draft.IComposerDaftModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545390LKk<D extends IComposerDaftModel, C extends Serializable> {
    public final String LIZ;
    public final Class<D> LIZIZ;
    public final ComposerType<D, C> LIZJ;
    public final Function2<CreationData, C, Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C545390LKk)) {
            return false;
        }
        C545390LKk c545390LKk = (C545390LKk) obj;
        return Intrinsics.areEqual(this.LIZ, c545390LKk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c545390LKk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c545390LKk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c545390LKk.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ComposerConfigItem(draftString=");
        sb.append(this.LIZ);
        sb.append(", draftClass=");
        sb.append(this.LIZIZ);
        sb.append(", composerType=");
        sb.append(this.LIZJ);
        sb.append(", setter=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C545390LKk(String str, Class<D> draftClass, ComposerType<D, C> composerType, Function2<? super CreationData, ? super C, Unit> setter) {
        Intrinsics.checkNotNullParameter(draftClass, "draftClass");
        Intrinsics.checkNotNullParameter(composerType, "composerType");
        Intrinsics.checkNotNullParameter(setter, "setter");
        this.LIZ = str;
        this.LIZIZ = draftClass;
        this.LIZJ = composerType;
        this.LIZLLL = setter;
    }
}
