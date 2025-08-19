package X;

import com.bytedance.android.live.matchroom.MatchRoomLandScapeAnimUtil;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06TM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06TM<T> implements Observer {
    public static final C06TM<T> a = new C06TM<>();

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            MatchRoomLandScapeAnimUtil.LJII.onNext(new Object());
        } else {
            MatchRoomLandScapeAnimUtil.LJIIIIZZ.onNext(new Object());
        }
    }
}
