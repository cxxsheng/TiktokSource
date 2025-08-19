package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04nx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1249404nx {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Boolean> LIZJ;
    public final Function0<Unit> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1249404nx) {
            return CheckNpe.checkEqual(((C1249404nx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GenericTemplateEntranceAction:%s,%s,%s,%s", LIZ());
    }

    public C1249404nx(Function0<Unit> onClickEntrance, Function0<Unit> onClickClose, Function0<Boolean> isOneClickPanelShow, Function0<Unit> onClickCancelMusicBeat) {
        Intrinsics.checkNotNullParameter(onClickEntrance, "onClickEntrance");
        Intrinsics.checkNotNullParameter(onClickClose, "onClickClose");
        Intrinsics.checkNotNullParameter(isOneClickPanelShow, "isOneClickPanelShow");
        Intrinsics.checkNotNullParameter(onClickCancelMusicBeat, "onClickCancelMusicBeat");
        this.LIZ = onClickEntrance;
        this.LIZIZ = onClickClose;
        this.LIZJ = isOneClickPanelShow;
        this.LIZLLL = onClickCancelMusicBeat;
    }
}
