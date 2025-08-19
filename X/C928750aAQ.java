package X;

import Y.AConsumerS109S0100000_22;
import Y.AOSubscribeS762S0100000_9;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.BaseEpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IBaseEpisodeMod;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.settings.LiveFeedAvatarJsonOptV2;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS113S1300000_22;
import kotlin.jvm.internal.ALambdaS9S2400000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0aAQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928750aAQ {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(User user) {
        String str;
        IRoom room;
        boolean z;
        IEpisodeExtraInfo episodeExtra;
        BaseEpisodeMod episodeMod;
        IBaseEpisodeMod mod;
        if (user != null && (str = user.roomData) != null) {
            try {
                if (!LiveFeedAvatarJsonOptV2.LIZ() || (room = user.getRoom()) == null) {
                    room = (IRoom) GsonUtil.fromJson(str, Room.class);
                }
                if (room == null) {
                    return false;
                }
                if (room.isMergeVSRoom()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    IEpisodeExtraInfo episodeExtra2 = room.getEpisodeExtra();
                    if (episodeExtra2 == null || (mod = episodeExtra2.getMod()) == null || mod.getEpisodeStage() != 2) {
                        return false;
                    }
                } else if (room == null || (episodeExtra = room.getEpisodeExtra()) == null || (episodeMod = episodeExtra.getEpisodeMod()) == null || episodeMod.episodeStage != 2) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.ut.wat19", "isvsfirs", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return false;
    }

    public static void LIZ(Bundle bundle, List list) {
        if (list != null && (!list.isEmpty())) {
            bundle.putLongArray("live.intent.extra.ENTER_ROOM_IDS", CollectionsKt___CollectionsKt.toLongArray(list));
        }
    }

    public static void LJ(final Context context, final User user, final LogPbBean logPbBean) {
        String imprId;
        Scheduler schedulerMainThread;
        final String str = "homepage_follow_special";
        final String str2 = "special_follow";
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        final Bundle bundle = new Bundle();
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        bundle.putString("live.intent.extra.LOG_PB", c882420Ycn.LJFF(imprId));
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (user.roomData != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS762S0100000_9(user, 2));
            if (C01EG.LIZ) {
                schedulerMainThread = Schedulers.io();
            } else {
                schedulerMainThread = AndroidSchedulers.mainThread();
            }
            observableCreate.subscribeOn(schedulerMainThread).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new Function1<Room, Unit>() { // from class: com.ss.android.ugc.aweme.following.utils.WatchLiveUtils$watchEnterFromLive$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0039  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.android.livesdkapi.depend.model.live.Room r7) {
                    /*
                        r6 = this;
                        com.bytedance.android.livesdkapi.depend.model.live.Room r7 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r7
                        kotlin.jvm.internal.Ref$BooleanRef r2 = r2
                        com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo r0 = r7.sceneTypeInfo
                        if (r0 == 0) goto L39
                        boolean r1 = r0.isUnionLiveRoom()
                        r0 = 1
                        if (r1 != r0) goto L39
                    Lf:
                        r2.element = r0
                        boolean r0 = r7.isMergeVSRoom()
                        if (r0 == 0) goto L27
                        android.os.Bundle r2 = r3
                        X.0aDq r0 = com.bytedance.android.livesdk.log.model.LiveVSLog.p
                        r0.getClass()
                        com.bytedance.android.livesdk.log.model.LiveVSLog r1 = X.C930870aDq.LIZIZ(r7)
                        java.lang.String r0 = "live.intent.extra.VS_LOG_EXTRA"
                        r2.putParcelable(r0, r1)
                    L27:
                        android.content.Context r0 = r4
                        com.ss.android.ugc.aweme.profile.model.User r1 = r5
                        android.os.Bundle r2 = r3
                        com.ss.android.ugc.aweme.feed.model.LogPbBean r3 = r6
                        java.lang.String r4 = r7
                        java.lang.String r5 = r8
                        X.C928750aAQ.LIZLLL(r0, r1, r2, r3, r4, r5)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L39:
                        r0 = 0
                        goto Lf
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.utils.WatchLiveUtils$watchEnterFromLive$1$2.invoke(java.lang.Object):java.lang.Object");
                }
            }, 218), new AConsumerS109S0100000_22((Function1) new ALambdaS9S2400000_22(context, user, bundle, logPbBean, "homepage_follow_special", "special_follow", 1), 218));
        }
    }

    @JvmStatic
    public static final void LIZIZ(User user, LogPbBean logPbBean, List list, final Function2 function2) {
        String imprId;
        boolean z;
        Scheduler schedulerMainThread;
        final Bundle bundle = new Bundle();
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Boolean boolValueOf = null;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        bundle.putString("live.intent.extra.LOG_PB", c882420Ycn.LJFF(imprId));
        LIZ(bundle, list);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LiveOuterService.LLLLLLIL().LJJLIL();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enter live ");
        boolean z2 = false;
        if (user.roomData == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append("   ");
        String str = user.roomData;
        if (str != null) {
            if (str.length() == 0) {
                z2 = true;
            }
            boolValueOf = Boolean.valueOf(z2);
        }
        sb.append(boolValueOf);
        StringBuilderCache.release(sb);
        if (user.roomData != null) {
            Observable observableCreate = Observable.create(new AOSubscribeS762S0100000_9(user, 3));
            if (C01EG.LIZ) {
                schedulerMainThread = Schedulers.io();
            } else {
                schedulerMainThread = AndroidSchedulers.mainThread();
            }
            final String str2 = "personal_homepage";
            observableCreate.subscribeOn(schedulerMainThread).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new Function1<Room, Unit>() { // from class: com.ss.android.ugc.aweme.following.utils.WatchLiveUtils$internalWatchLive$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x0033  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.bytedance.android.livesdkapi.depend.model.live.Room r4) {
                    /*
                        r3 = this;
                        com.bytedance.android.livesdkapi.depend.model.live.Room r4 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r4
                        kotlin.jvm.internal.Ref$BooleanRef r2 = r2
                        com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo r0 = r4.sceneTypeInfo
                        if (r0 == 0) goto L33
                        boolean r1 = r0.isUnionLiveRoom()
                        r0 = 1
                        if (r1 != r0) goto L33
                    Lf:
                        r2.element = r0
                        boolean r0 = r4.isMergeVSRoom()
                        if (r0 == 0) goto L27
                        android.os.Bundle r2 = r3
                        X.0aDq r0 = com.bytedance.android.livesdk.log.model.LiveVSLog.p
                        r0.getClass()
                        com.bytedance.android.livesdk.log.model.LiveVSLog r1 = X.C930870aDq.LIZIZ(r4)
                        java.lang.String r0 = "live.intent.extra.VS_LOG_EXTRA"
                        r2.putParcelable(r0, r1)
                    L27:
                        kotlin.jvm.functions.Function2<android.os.Bundle, java.lang.String, kotlin.Unit> r2 = r4
                        android.os.Bundle r1 = r3
                        java.lang.String r0 = r5
                        r2.invoke(r1, r0)
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    L33:
                        r0 = 0
                        goto Lf
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.utils.WatchLiveUtils$internalWatchLive$1$2.invoke(java.lang.Object):java.lang.Object");
                }
            }, 218), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.following.utils.WatchLiveUtils$internalWatchLive$1$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    String message = th.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    CrashlyticsWrapper.log("FollowingWatchLive", message);
                    function2.invoke(bundle, str2);
                    return Unit.INSTANCE;
                }
            }, 218), new Action() { // from class: X.0aAS
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }, new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(207), 218));
        }
    }

    @JvmStatic
    public static final void LJFF(Context context, User user, LogPbBean logPbBean, String str, List list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        LIZIZ(user, logPbBean, list, new ALambdaS113S1300000_22(context, user, logPbBean, str, 1));
    }

    public static void LJI(Context context, User user, LogPbBean logPbBean, String str, List list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        LIZIZ(user, logPbBean, list, new ALambdaS113S1300000_22(context, user, str, logPbBean, 2));
    }

    public static void LIZLLL(Context context, User user, Bundle bundle, LogPbBean logPbBean, String str, String str2) {
        String imprId;
        LiveOuterService.LLLLLLIL().LJJLIL();
        C937470aOU c937470aOU = C620150ODy.LIZ;
        C923160a1P c923160a1P = new C923160a1P(context, user);
        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
        abstractC922680a0d.LJ = str;
        abstractC922680a0d.LJFF = str2;
        if (logPbBean != null) {
            imprId = logPbBean.getImprId();
        } else {
            imprId = null;
        }
        AbstractC922680a0d abstractC922680a0d2 = c923160a1P.LIZIZ;
        abstractC922680a0d2.LJI = imprId;
        abstractC922680a0d2.LJII = bundle;
        c923160a1P.LIZ(EntranceTag.TAG_PROFILE_RELATION_HEADER);
        c937470aOU.LIZJ(c923160a1P);
    }
}
