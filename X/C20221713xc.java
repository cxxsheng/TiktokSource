package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.live.RoomFeedCellStruct;
import com.ss.android.ugc.aweme.follow.gson.GsonGetter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.13xc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20221713xc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Context context, final Aweme aweme) {
        RoomFeedCellStruct roomFeedCellStruct;
        IRoom iRoom;
        Room room;
        ILiveService liveService;
        if (C3103012c.LIZ) {
            if (aweme != null && (roomFeedCellStruct = aweme.getRoomFeedCellStruct()) != null && (iRoom = roomFeedCellStruct.rawRoom) != null && (room = AwemeUtilsKt.toRoom(iRoom)) != null && context != null && (liveService = TTLiveService.getLiveService()) != null) {
                liveService.processPicoRoom(room, context);
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.13xd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C20221713xc.LIZIZ(context, aweme);
                }
            });
            return;
        }
        LIZIZ(context, aweme);
    }

    public static void LIZIZ(Context context, Aweme aweme) {
        User author;
        String str;
        ILiveService liveService;
        if (aweme != null && (author = aweme.getAuthor()) != null && (str = author.roomData) != null) {
            Object objCreateFailure = null;
            if (StringUtilKt.isNotNullOrEmpty(str)) {
                try {
                    Room room = (Room) GsonGetter.LIZ().fromJson(str, Room.class);
                    if (room != null && context != null && (liveService = TTLiveService.getLiveService()) != null) {
                        liveService.processPicoRoom(room, context);
                        objCreateFailure = Unit.INSTANCE;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fo.pre1.pic15", "prpic4rofawwaut2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
    }
}
