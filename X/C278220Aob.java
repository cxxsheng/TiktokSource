package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278220Aob {
    public final Bundle LIZ;
    public final Bundle LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final C277130Amq LJ;
    public final boolean LJFF;
    public final InterfaceC274890AjE LJI;
    public final C275840Akl LJII;
    public final Room LJIIIIZZ;
    public final C279290AqK LJIIIZ;
    public final boolean LJIIJ;

    public final String toString() {
        int iHashCode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomArgs= ");
        sb.append(this.LIZ.hashCode());
        sb.append(", enterExtra= ");
        Bundle bundle = this.LIZIZ;
        if (bundle != null) {
            iHashCode = bundle.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(", enterFromMerge= ");
        sb.append(this.LIZJ);
        sb.append(", enterMethod= ");
        sb.append(this.LIZLLL);
        sb.append(", preload = ");
        sb.append(this.LJFF);
        sb.append(", isSingleRoomDrawFeed = ");
        sb.append(this.LJIIJ);
        sb.append(", innerDrawData = ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C278220Aob(Bundle roomArgs, Bundle bundle, String str, String str2, C277130Amq c277130Amq, boolean z, InterfaceC274890AjE interfaceC274890AjE, C275840Akl c275840Akl, Room room, C279290AqK c279290AqK, boolean z2) {
        Intrinsics.checkNotNullParameter(roomArgs, "roomArgs");
        this.LIZ = roomArgs;
        this.LIZIZ = bundle;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = c277130Amq;
        this.LJFF = z;
        this.LJI = interfaceC274890AjE;
        this.LJII = c275840Akl;
        this.LJIIIIZZ = room;
        this.LJIIIZ = c279290AqK;
        this.LJIIJ = z2;
    }
}
