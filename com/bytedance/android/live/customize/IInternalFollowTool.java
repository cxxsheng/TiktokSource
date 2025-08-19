package com.bytedance.android.live.customize;

import X.C1485210odw;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.livesdk.user.FollowParams;
import com.bytedance.android.livesdk.user.UnFollowParams;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import java.util.Map;
import kotlin.jvm.functions.Function1;

/* loaded from: classes16.dex */
public interface IInternalFollowTool extends IService {
    Observable<String> getUnFollowDialogText(String str);

    Observable<C1485210odw> makeFollowByRoom(Context context, Room room, Function1<? super Boolean, ? extends FollowParams> function1);

    Observable<C1485210odw> makeUnFollowByRoom(Context context, Room room, Function1<? super Boolean, ? extends UnFollowParams> function1);

    boolean shouldTreatAsFollowed(Room room, C1485210odw c1485210odw);

    Observable<Boolean> showFollowSyncDialog(Context context, Map<String, String> map);

    void showToastWithFollowStateSyncCheck(Context context, Room room, C1485210odw c1485210odw);
}
