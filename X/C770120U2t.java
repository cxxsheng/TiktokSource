package X;

import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C770120U2t {
    public final Function1<AVChallenge, Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;
    public final Function0<Unit> LIZLLL;

    public C770120U2t(Function0 onAddHashClick, Function0 onAtFriendClick, Function0 onToggleExpandStateClick, Function1 onHashTagClick) {
        Intrinsics.checkNotNullParameter(onHashTagClick, "onHashTagClick");
        Intrinsics.checkNotNullParameter(onAddHashClick, "onAddHashClick");
        Intrinsics.checkNotNullParameter(onAtFriendClick, "onAtFriendClick");
        Intrinsics.checkNotNullParameter(onToggleExpandStateClick, "onToggleExpandStateClick");
        this.LIZ = onHashTagClick;
        this.LIZIZ = onAddHashClick;
        this.LIZJ = onAtFriendClick;
        this.LIZLLL = onToggleExpandStateClick;
    }
}
