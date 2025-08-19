package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mxn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420640mxn {
    public static final ILive LIZ = LiveOuterService.LLLLLLIL().getLive();

    public static Observable LIZ(long j, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str3)) {
            Observable<Room> observableFetchRoomInfo = LIZ.fetchRoomInfo(j, str, str2);
            Intrinsics.checkNotNull(observableFetchRoomInfo);
            return observableFetchRoomInfo;
        }
        Observable<Room> observableFetchRoomInfoWithScene = LIZ.fetchRoomInfoWithScene(j, str, str2, str3);
        Intrinsics.checkNotNull(observableFetchRoomInfoWithScene);
        return observableFetchRoomInfoWithScene;
    }
}
