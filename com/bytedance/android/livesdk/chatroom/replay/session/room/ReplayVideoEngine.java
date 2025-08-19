package com.bytedance.android.livesdk.chatroom.replay.session.room;

import X.AnonymousClass0718;
import X.C071I;
import X.C071N;
import X.C071O;
import X.C071P;
import X.C071Q;
import X.C071R;
import X.C071S;
import X.C071V;
import X.C1704406f9;
import X.C1721806hx;
import X.C18364071b;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1759606o3;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.replay.floatwindow.ReplayFloatWindowManager;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.model.ReplayRoomState;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdkapi.depend.model.live.MatchData;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.matchroom.EpisodeBasicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayVideoEngine implements AnonymousClass0718, InterfaceC1759606o3 {
    public boolean hasReportFail;
    public final C071O lifecycleObserver;
    public final List<C071S> observers;
    public final C071I session;
    public final C071N taskGraph;

    public final C071I getSession() {
        return this.session;
    }

    @Override // X.AnonymousClass0718
    public void destroy() {
        this.taskGraph.LIZIZ = true;
    }

    @Override // X.InterfaceC1759606o3
    public void exit() {
        endVideo(EndReason.USER_CLOSE.INSTANCE);
    }

    @Override // X.AnonymousClass0718
    public void enterVideo() {
        this.session.LJIIIZ.LJIIIIZZ.setValue(Boolean.TRUE);
        this.taskGraph.LIZ(C071Q.class, MapsKt__MapsKt.emptyMap());
    }

    @Override // X.AnonymousClass0718
    public void addLifecycleObserver(C071S observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.observers.add(observer);
    }

    @Override // X.AnonymousClass0718
    public void addTask(C071P task) {
        Intrinsics.checkNotNullParameter(task, "task");
        this.taskGraph.LIZIZ(task);
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.071O] */
    public ReplayVideoEngine(final C071I session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.session = session;
        C071N c071n = new C071N();
        this.taskGraph = c071n;
        this.observers = new ArrayList();
        final ?? r3 = new C071S() { // from class: X.071O
            @Override // X.C071S
            public final void MR(Episode episode) {
                Intrinsics.checkNotNullParameter(episode, "episode");
                Iterator<T> it = this.a.observers.iterator();
                while (it.hasNext()) {
                    ((C071S) it.next()).MR(episode);
                }
            }

            @Override // X.C071S
            public final void tS(long j, String userId, boolean z, Episode episode, RoomError endError) {
                Intrinsics.checkNotNullParameter(userId, "userId");
                Intrinsics.checkNotNullParameter(endError, "endError");
                Iterator<T> it = this.a.observers.iterator();
                while (it.hasNext()) {
                    ((C071S) it.next()).tS(j, userId, z, episode, endError);
                }
            }
        };
        this.lifecycleObserver = r3;
        c071n.LIZIZ(new C071P(session) { // from class: X.071Q
            public final C071I LIZIZ;
            public Bundle LIZJ;

            {
                Intrinsics.checkNotNullParameter(session, "session");
                this.LIZIZ = session;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
            @Override // X.C071P
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r11) {
                /*
                    Method dump skipped, instructions count: 401
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C071Q.LIZIZ(java.util.Map):void");
            }
        }, new C071R(session, r3), new C071P(session, r3) { // from class: X.071V
            public final C071I LIZIZ;
            public final C071S LIZJ;
            public Context LIZLLL;
            public boolean LJ;

            public final void LIZJ() {
                IMessageManager iMessageManager;
                ReplayRoomState replayRoomState = this.LIZIZ.LJII;
                ReplayRoomState replayRoomState2 = ReplayRoomState.INITIALIZED;
                if (UtilityKotlinExtentionsKt.LJ(replayRoomState, ReplayRoomState.IDLE, replayRoomState2)) {
                    return;
                }
                Map<String, C073T> map = ReplayFloatWindowManager.LJIIIZ;
                ReplayFloatWindowManager replayFloatWindowManagerLIZ = C1707706fg.LIZ();
                replayFloatWindowManagerLIZ.LJ = null;
                replayFloatWindowManagerLIZ.LIZJ = null;
                C071I c071i = this.LIZIZ;
                if (c071i.LJII == ReplayRoomState.VIDEO_FINISHED) {
                    return;
                }
                c071i.LJIIIZ.LJII.setValue(Boolean.FALSE);
                ReplayRoomState replayRoomState3 = this.LIZIZ.LJII;
                ReplayRoomState replayRoomState4 = ReplayRoomState.PREPARING_WITH_PRE_SHOW;
                if (UtilityKotlinExtentionsKt.LJ(replayRoomState3, replayRoomState4, ReplayRoomState.VIDEO_STARTED)) {
                    LIZ().LIZ(C071H.class, MapsKt__MapsKt.emptyMap());
                }
                ReplayRoomState replayRoomState5 = this.LIZIZ.LJII;
                ReplayRoomState replayRoomState6 = ReplayRoomState.PREPARED;
                ReplayRoomState replayRoomState7 = ReplayRoomState.PREPARING;
                if (UtilityKotlinExtentionsKt.LJ(replayRoomState5, replayRoomState6, replayRoomState7, replayRoomState4)) {
                    this.LIZIZ.LJIIIZ.LJJ.setValue(Boolean.TRUE);
                    if (UtilityKotlinExtentionsKt.LJ(this.LIZIZ.LJII, replayRoomState7, replayRoomState4, replayRoomState6)) {
                        C071U c071u = this.LIZIZ.LJJIFFI;
                        if (c071u != null) {
                            c071u.stop();
                        }
                        C071I c071i2 = this.LIZIZ;
                        c071i2.LJJIFFI = null;
                        C071U c071u2 = c071i2.LJJI;
                        if (c071u2 != null) {
                            c071u2.stop();
                        }
                        C071I c071i3 = this.LIZIZ;
                        c071i3.LJJI = null;
                        c071i3.LIZ(replayRoomState2);
                        this.LIZIZ.getClass();
                    }
                }
                DataCenter dataCenter = this.LIZIZ.LIZLLL;
                if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
                    iMessageManager.stopMessage(true);
                }
            }

            @Override // X.C071P
            public final void LIZIZ(Map<String, ? extends Object> extra) throws Resources.NotFoundException {
                RoomError roomError;
                EndReason endReason;
                String string;
                Long lValueOf;
                IMessageManager iMessageManager;
                EpisodeBasicInfo episodeBasicInfo;
                MultiTab replaysTabs;
                List<MultiTab.TabItem> validTabs;
                EpisodeBasicInfo episodeBasicInfo2;
                MatchData matchData;
                Intrinsics.checkNotNullParameter(extra, "extra");
                this.LIZLLL = this.LIZIZ.LIZ;
                Object obj = extra.get("key_error");
                Context context = null;
                if (obj instanceof RoomError) {
                    roomError = (RoomError) obj;
                } else {
                    roomError = null;
                }
                Object obj2 = extra.get("key_end_reason");
                if ((!(obj2 instanceof EndReason) || (endReason = (EndReason) obj2) == null) && (roomError == null || (endReason = roomError.LJ) == null)) {
                    return;
                }
                C18419073e c18419073eLIZ = C1706706fW.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("end room task ");
                sb.append(this.LIZIZ.LIZIZ);
                sb.append(", end reason ");
                sb.append(endReason);
                c18419073eLIZ.d("ttlive_room", StringBuilderCache.release(sb));
                if (roomError == null || (string = roomError.LIZLLL) == null) {
                    Context context2 = this.LIZLLL;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    string = context2.getString(R.string.__res_0x7f11adb3);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
                this.LIZIZ.LJIIIZ.LJIIL.setValue(Boolean.TRUE);
                Episode episode = this.LIZIZ.LJIIJJI;
                if (episode != null && (episodeBasicInfo2 = episode.episodeBasicInfo) != null && (matchData = episodeBasicInfo2.getMatchData()) != null) {
                    Long.valueOf(matchData.getMatchId()).getClass();
                }
                Episode episode2 = this.LIZIZ.LJIIJJI;
                if (episode2 != null) {
                    lValueOf = Long.valueOf(episode2.roomId);
                } else {
                    lValueOf = null;
                }
                String strValueOf = String.valueOf(lValueOf);
                Episode episode3 = this.LIZIZ.LJIIJJI;
                if (episode3 != null && (episodeBasicInfo = episode3.episodeBasicInfo) != null && (replaysTabs = episodeBasicInfo.getReplaysTabs()) != null && (validTabs = replaysTabs.getValidTabs()) != null) {
                    Iterator<T> it = validTabs.iterator();
                    while (it.hasNext()) {
                        String schema = ((MultiTab.TabItem) it.next()).getSchema();
                        if (schema != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(schema);
                            sb2.append("&room_id=");
                            sb2.append(strValueOf);
                            C1508540pFZ.LIZLLL(C1508540pFZ.LIZ(StringBuilderCache.release(sb2)));
                        }
                        ALogger.d("ReplayEndTask", "回放房间anniecard释放");
                    }
                }
                Episode episode4 = this.LIZIZ.LJIIJJI;
                if (episode4 != null) {
                    ((ArrayList) C071W.LIZ).remove(episode4);
                }
                if (!Intrinsics.areEqual(endReason, EndReason.ENTER_FAILED.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.PLAYER_ERROR.INSTANCE)) {
                    if (Intrinsics.areEqual(endReason, EndReason.EMPTY_URL.INSTANCE)) {
                        if (C2308711FIk.LIZ) {
                            Context context3 = this.LIZLLL;
                            if (context3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                context3 = null;
                            }
                            Context context4 = this.LIZLLL;
                            if (context4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                            } else {
                                context = context4;
                            }
                            String string2 = context.getResources().getString(R.string.__res_0x7f11adb3);
                            if (context3 != null && !TextUtils.isEmpty(string2) && !AnonymousClass0701.LJJ().LIZ(context3, string2)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context3, string2, 0));
                            }
                        } else {
                            Context contextLJI = this.LIZLLL;
                            if (contextLJI == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                                contextLJI = C1621630sBy.LJI();
                            }
                            String string3 = contextLJI.getString(R.string.__res_0x7f11adb3);
                            if (!TextUtils.isEmpty(string3) && !AnonymousClass0701.LJJ().LIZJ(contextLJI, string3)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(contextLJI, string3, 0));
                            }
                        }
                        this.LIZIZ.LJIIIZ.LJIILIIL.setValue(Boolean.TRUE);
                    } else if (!Intrinsics.areEqual(endReason, EndReason.PING_LOST_FOCUS.INSTANCE) && !Intrinsics.areEqual(endReason, EndReason.BACKGROUND_TIMEOUT.INSTANCE)) {
                        if (Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER.INSTANCE) || Intrinsics.areEqual(endReason, EndReason.JUMP_TO_OTHER_MIX_ROOM.INSTANCE) || Intrinsics.areEqual(endReason, EndReason.STOP_WITHOUT_RELEASE_PLAYER.INSTANCE)) {
                            LIZJ();
                        } else if (Intrinsics.areEqual(endReason, EndReason.USER_CLOSE.INSTANCE)) {
                            LIZJ();
                            this.LIZIZ.LJIIIZ.LJIILIIL.setValue(Boolean.TRUE);
                        }
                    } else {
                        LIZ().LIZ(C071H.class, MapsKt__MapsKt.emptyMap());
                        DataCenter dataCenter = this.LIZIZ.LIZLLL;
                        if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null)) != null) {
                            iMessageManager.stopMessage(true);
                        }
                        this.LIZIZ.LJIIIZ.LJJ.setValue(Boolean.TRUE);
                        this.LIZIZ.getClass();
                    }
                } else {
                    C18419073e c18419073eLIZ2 = C1706706fW.LIZ();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("end room task ");
                    sb3.append(this.LIZIZ.LIZIZ);
                    sb3.append(", exit room");
                    c18419073eLIZ2.d("ttlive_room", StringBuilderCache.release(sb3));
                    if (this.LJ) {
                        if (C2308711FIk.LIZ) {
                            Context context5 = this.LIZLLL;
                            if (context5 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                            } else if (!TextUtils.isEmpty(string) && !AnonymousClass0701.LJJ().LIZ(context5, string)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context5, string, 0));
                            }
                        } else {
                            Context context6 = this.LIZLLL;
                            if (context6 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("context");
                            } else if (!TextUtils.isEmpty(string) && !AnonymousClass0701.LJJ().LIZJ(context6, string)) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context6, string, 0));
                            }
                        }
                    }
                    this.LJ = false;
                    this.LIZIZ.LJIIIZ.LJIILIIL.setValue(Boolean.TRUE);
                }
                C071S c071s = this.LIZJ;
                C071I c071i = this.LIZIZ;
                long j = c071i.LIZIZ;
                String str = c071i.LIZJ;
                boolean z = c071i.LJIIIIZZ.LJIIL;
                Episode episode5 = c071i.LJIIJJI;
                if (roomError == null) {
                    roomError = new RoomError(-1);
                    roomError.LJ = endReason;
                }
                c071s.tS(j, str, z, episode5, roomError);
            }

            {
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(r3, "lifecycleObserver");
                this.LIZIZ = session;
                this.LIZJ = r3;
                this.LJ = true;
            }
        }, new C18364071b(session));
        addLifecycleObserver(session.LJIIJ);
    }

    @Override // X.AnonymousClass0718
    public void endVideo(EndReason reason) {
        int iIntValue;
        int iIntValue2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtZk12;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C071N c071n = this.taskGraph;
        RoomError roomError = new RoomError(-1);
        roomError.LJ = reason;
        c071n.LIZ(C071V.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError)));
        this.session.LJIIIZ.LJIIIIZZ.setValue(Boolean.FALSE);
        if (!this.hasReportFail) {
            C071I c071i = this.session;
            long j = c071i.LIZIZ;
            DataCenter dataCenter = c071i.LIZLLL;
            ReplayDataContext.Q.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1162204ZtZk12 = replayDataContextLIZIZ.Zk1()) != null) {
                iIntValue = interfaceC1162204ZtZk12.getValue().intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue > 0) {
                if (replayDataContextLIZIZ != null && (interfaceC1162204ZtZk1 = replayDataContextLIZIZ.Zk1()) != null) {
                    iIntValue2 = interfaceC1162204ZtZk1.getValue().intValue();
                } else {
                    iIntValue2 = 0;
                }
            } else {
                if (replayDataContextLIZIZ != null && (interfaceC1162204ZtIl1 = replayDataContextLIZIZ.il1()) != null && interfaceC1162204ZtIl1.getValue().booleanValue()) {
                    InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) replayDataContextLIZIZ.E.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[32]);
                    if (interfaceC1162304Zu == null || !((Boolean) interfaceC1162304Zu.getValue()).booleanValue() || (interfaceC1162204ZtLl1 = replayDataContextLIZIZ.ll1()) == null || !interfaceC1162204ZtLl1.getValue().booleanValue()) {
                        iIntValue2 = 50003;
                    }
                    this.hasReportFail = true;
                }
                iIntValue2 = 50002;
            }
            Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("replay_episode_id", String.valueOf(j)), TuplesKt.to("error_code", String.valueOf(iIntValue2)));
            if (dataCenter != null) {
                C1721806hx.LIZ(dataCenter).LJ("livesdk_replay_enter_room_fail", mapMutableMapOf, new Object[0]);
            } else {
                C1721806hx.LIZIZ.LJ("livesdk_replay_enter_room_fail", mapMutableMapOf, new Object[0]);
            }
            this.hasReportFail = true;
        }
    }

    @Override // X.AnonymousClass0718
    public void addLifecycleObserver(C071S observer, int i) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (i >= 0 && i < this.observers.size()) {
            this.observers.add(i, observer);
        } else {
            this.observers.add(observer);
        }
    }
}
