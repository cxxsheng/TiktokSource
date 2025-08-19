package X;

import android.content.Context;
import com.bytedance.android.live.room.api.messagewindow.builder.card.CardMountingsBuilder;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sHH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624920sHH {
    public final DataCenter LIZ;
    public final Object LIZIZ;
    public final int LIZJ;
    public final Context LIZLLL;
    public final MsgWindowPosition LJ;
    public final Function1<CardMountingsBuilder.ContainerBuilder, Unit> LJFF;
    public final Function1<C1624890sHE, Unit> LJI;
    public final Function1<C1624940sHJ, Unit> LJII;
    public final Function1<C1624950sHK, Unit> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1624920sHH)) {
            return false;
        }
        C1624920sHH c1624920sHH = (C1624920sHH) obj;
        return Intrinsics.areEqual(this.LIZ, c1624920sHH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1624920sHH.LIZIZ) && this.LIZJ == c1624920sHH.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1624920sHH.LIZLLL) && this.LJ == c1624920sHH.LJ && Intrinsics.areEqual(this.LJFF, c1624920sHH.LJFF) && Intrinsics.areEqual(this.LJI, c1624920sHH.LJI) && Intrinsics.areEqual(this.LJII, c1624920sHH.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1624920sHH.LJIIIIZZ);
    }

    public final int hashCode() {
        DataCenter dataCenter = this.LIZ;
        int iHashCode = (((((dataCenter == null ? 0 : dataCenter.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        Context context = this.LIZLLL;
        return ((((((((((iHashCode + (context != null ? context.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardMountings(dataCenter=");
        sb.append(this.LIZ);
        sb.append(", identity=");
        sb.append(this.LIZIZ);
        sb.append(", priority=");
        sb.append(this.LIZJ);
        sb.append(", context=");
        sb.append(this.LIZLLL);
        sb.append(", position=");
        sb.append(this.LJ);
        sb.append(", containerBuilderInit=");
        sb.append(this.LJFF);
        sb.append(", lifeCycleBuilderInit=");
        sb.append(this.LJI);
        sb.append(", strategyBuilderInit=");
        sb.append(this.LJII);
        sb.append(", argsBuilderInit=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1624920sHH(DataCenter dataCenter, Object identity, int i, Context context, MsgWindowPosition position, Function1<? super CardMountingsBuilder.ContainerBuilder, Unit> containerBuilderInit, Function1<? super C1624890sHE, Unit> lifeCycleBuilderInit, Function1<? super C1624940sHJ, Unit> strategyBuilderInit, Function1<? super C1624950sHK, Unit> argsBuilderInit) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(containerBuilderInit, "containerBuilderInit");
        Intrinsics.checkNotNullParameter(lifeCycleBuilderInit, "lifeCycleBuilderInit");
        Intrinsics.checkNotNullParameter(strategyBuilderInit, "strategyBuilderInit");
        Intrinsics.checkNotNullParameter(argsBuilderInit, "argsBuilderInit");
        this.LIZ = dataCenter;
        this.LIZIZ = identity;
        this.LIZJ = i;
        this.LIZLLL = context;
        this.LJ = position;
        this.LJFF = containerBuilderInit;
        this.LJI = lifeCycleBuilderInit;
        this.LJII = strategyBuilderInit;
        this.LJIIIIZZ = argsBuilderInit;
    }
}
