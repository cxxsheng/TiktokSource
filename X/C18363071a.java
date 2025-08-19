package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.model.ReplayRoomState;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.dialog.ReplayDialog;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.android.livesdk.room.data.RoomError;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeMod;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.wrsc.WRDSManager;
import com.ss.ugc.live.sdk.msg.stream.MessageStreamManager;
import java.util.ArrayList;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.071a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18363071a implements C072H {
    public final /* synthetic */ C071R LIZ;

    public C18363071a(C071R c071r) {
        this.LIZ = c071r;
    }

    @Override // X.C072H
    public final void LIZIZ(final C072G result) {
        Intrinsics.checkNotNullParameter(result, "result");
        final C071R c071r = this.LIZ;
        Runnable runnable = new Runnable() { // from class: X.071Z
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                IMessageManager iMessageManagerLIZIZ;
                boolean z;
                String strRelease;
                InterfaceC1702506eq interfaceC1702506eq;
                InterfaceC1702506eq interfaceC1702506eq2;
                IBaseUser owner;
                IBaseUser owner2;
                Long l;
                if (c071r.LIZ().isDestroyed()) {
                    return;
                }
                if (result.LIZ == null) {
                    C18419073e c18419073eLIZ = C1706706fW.LIZ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enterroom error, room null ");
                    sb.append(c071r.LIZIZ.LIZIZ);
                    c18419073eLIZ.e("ttlive_room", StringBuilderCache.release(sb));
                }
                Episode episode = result.LIZ;
                if (episode == null) {
                    return;
                }
                episode.getId();
                DataCenter dataCenter = c071r.LIZIZ.LIZLLL;
                EpisodeMod episodeMod = episode.episodeMod;
                String idString = null;
                if (episodeMod != null) {
                    numValueOf = Integer.valueOf(episodeMod.episodeStage);
                } else {
                    numValueOf = null;
                }
                boolean z2 = false;
                if (!Intrinsics.areEqual((Object) numValueOf, (Object) 4)) {
                    if (dataCenter != null) {
                        C1721806hx.LIZ(dataCenter).LJ("livesdk_replay_episode_type_error", null, new Object[0]);
                    } else {
                        C1721806hx.LIZIZ.LJ("livesdk_replay_episode_type_error", AnonymousClass0758.LIZ(episode).LIZ(), new Object[0]);
                    }
                }
                if (dataCenter != null && (l = (Long) dataCenter.get("replay_enter_api_start_time", (String) (-1L))) != null) {
                    long jLongValue = l.longValue();
                    if (jLongValue > 0 && dataCenter != null) {
                        dataCenter.lambda$put$1("replay_enter_api_duration", Long.valueOf(System.currentTimeMillis() - jLongValue));
                        dataCenter.lambda$put$1("replay_enter_api_start_time", -1L);
                    }
                }
                episode.moreSpectacular = result.LIZIZ;
                c071r.LIZIZ.LIZIZ(episode);
                C1819006xd c1819006xdLIZ = C06JH.LIZ();
                if (c1819006xdLIZ != null) {
                    c1819006xdLIZ.a = episode;
                }
                c071r.LIZIZ.LJIIIZ.LJIIZILJ.setValue(episode);
                Boolean value = c071r.LIZIZ.LJIIIZ.LJII.getValue();
                Boolean bool = Boolean.TRUE;
                if (!Intrinsics.areEqual(value, bool)) {
                    c071r.LIZIZ.LJIIIZ.LJII.setValue(bool);
                }
                C18419073e c18419073eLIZ2 = C1706706fW.LIZ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enterroom succeed ");
                sb2.append(c071r.LIZIZ.LIZIZ);
                c18419073eLIZ2.d("ttlive_room", StringBuilderCache.release(sb2));
                ReplayDialog replayDialog = c071r.LIZIZ.LJJII;
                if (replayDialog != null && replayDialog.isShowing()) {
                    replayDialog.dismiss();
                }
                IBaseUser owner3 = episode.getOwner();
                if (owner3 != null) {
                    idString = owner3.getIdString();
                }
                if (!StringUtils.equal(idString, C1696306dq.LIZ().getCurrentUserId()) && (owner = episode.getOwner()) != null && owner.getSecret() == 1 && (owner2 = episode.getOwner()) != null && !owner2.isFollowing()) {
                    C071X c071xLIZ = c071r.LIZ();
                    RoomError roomError = new RoomError(NitaOptAB.OPEN_ALL);
                    roomError.LIZIZ = 205;
                    roomError.LIZJ = "The anchor is secret user and user not followed.";
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11ada6);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    roomError.LIZ(strLJJIII);
                    c071xLIZ.LIZ(C071V.class, MapsKt__MapsKt.mapOf(TuplesKt.to("key_error", roomError), TuplesKt.to("key_end_reason", EndReason.ENTER_FAILED.INSTANCE)));
                    return;
                }
                C071I c071i = c071r.LIZIZ;
                ReplayRoomState replayRoomState = c071i.LJII;
                WRDSManager wRDSManagerLIZ = C1712206gP.LIZIZ().LIZ(episode.roomId);
                if (C284470Ayg.LIZIZ() && replayRoomState == ReplayRoomState.PREPARING_WITH_PRE_SHOW) {
                    iMessageManagerLIZIZ = (IMessageManager) c071i.LIZLLL.get("data_message_manager");
                } else {
                    iMessageManagerLIZIZ = C1712206gP.LIZIZ().LIZIZ(c071i.LIZ, episode.roomId, "live-replay", wRDSManagerLIZ, C1708206fl.LIZ(episode));
                }
                if (iMessageManagerLIZIZ != null) {
                    c071i.LIZLLL.lambda$put$1("data_message_manager", iMessageManagerLIZIZ);
                    C1704406f9 c1704406f9 = ReplayDataContext.Q;
                    DataCenter dataCenter2 = c071i.LIZLLL;
                    c1704406f9.getClass();
                    ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
                    if (replayDataContextLIZIZ != null && (interfaceC1702506eq2 = (InterfaceC1702506eq) replayDataContextLIZIZ.k.LIZ(replayDataContextLIZIZ, ReplayDataContext.R[9])) != null) {
                        interfaceC1702506eq2.LIZLLL(iMessageManagerLIZIZ);
                    }
                    ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(c071i.LIZLLL);
                    if (replayDataContextLIZIZ2 != null && (interfaceC1702506eq = (InterfaceC1702506eq) replayDataContextLIZIZ2.f6399m.LIZ(replayDataContextLIZIZ2, ReplayDataContext.R[11])) != null) {
                        interfaceC1702506eq.LIZLLL(wRDSManagerLIZ);
                    }
                    c071i.LIZLLL.lambda$put$1("data_stream_message_manager", new MessageStreamManager(iMessageManagerLIZIZ));
                }
                c071r.LIZJ.MR(episode);
                if (UtilityKotlinExtentionsKt.LJ(c071r.LIZIZ.LJII, ReplayRoomState.PREPARING, ReplayRoomState.PREPARING_WITH_PRE_SHOW)) {
                    c071r.LIZIZ.LIZ(ReplayRoomState.PREPARED);
                }
                C071R c071r2 = c071r;
                C071I c071i2 = c071r2.LIZIZ;
                DataCenter dataCenter3 = c071i2.LIZLLL;
                C071J c071j = c071i2.LJIIIIZZ;
                String str = c071j.LIZJ;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    String str2 = c071j.LJ;
                    if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(c071j.LIZJ);
                        sb3.append('-');
                        sb3.append(c071j.LJ);
                        strRelease = StringBuilderCache.release(sb3);
                    } else {
                        strRelease = c071j.LIZJ;
                    }
                } else {
                    ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZIZ.LIZJ(C18354070r.class);
                    if (iLiveLogFilterLIZJ instanceof C1721706hw) {
                        Map<String, String> map = ((AbstractC1815806x7) iLiveLogFilterLIZJ).LIZ;
                        String str3 = map.get("enter_from_merge");
                        String str4 = map.get("enter_method");
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(str3);
                        sb4.append('-');
                        sb4.append(str4);
                        strRelease = StringBuilderCache.release(sb4);
                    } else {
                        strRelease = "";
                    }
                }
                dataCenter3.lambda$put$1("data_live_room_enter_source", strRelease);
                c071r2.LIZ().LIZ(C071G.class, MapsKt__MapsKt.emptyMap());
                PluginProperty<Boolean> pluginProperty = AnonymousClass0731.LJII;
                IRoomAuthStatus roomAuthStatus = episode.getRoomAuthStatus();
                if (roomAuthStatus != null && roomAuthStatus.getDanmakuDefault() == 2) {
                    z2 = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z2);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, boolValueOf);
                ((ArrayList) C071W.LIZ).add(episode);
            }
        };
        DataCenter dataCenter = c071r.LIZIZ.LIZLLL;
        ReplayDataContext.Q.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && replayDataContextLIZIZ.hl1().getValue() != null) {
            InterfaceC1705406fJ value = replayDataContextLIZIZ.hl1().getValue();
            if (value != null) {
                value.LIZIZ();
                return;
            }
            return;
        }
        runnable.run();
    }

    @Override // X.C072H
    public final void LIZ(final C072G result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.LIZ.LIZ().isDestroyed()) {
            return;
        }
        this.LIZ.LIZIZ.LJIIIZ.LJIJ.setValue(Boolean.TRUE);
        ArrayList arrayList = new ArrayList();
        C1263404qD c1263404qD = new C1263404qD();
        c1263404qD.LIZIZ = "否";
        final C071R c071r = this.LIZ;
        c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.071d
            @Override // X.InterfaceC1818706xa
            public final void LIZ(CommonAlertDialog commonAlertDialog) {
                C071X c071xLIZ = c071r.LIZ();
                RoomError roomError = new RoomError(208);
                roomError.LIZIZ = -1;
                roomError.LIZJ = "cache expired and user choose to quit";
                roomError.LIZLLL = "";
                roomError.LJ = EndReason.USER_CLOSE.INSTANCE;
                c071xLIZ.LIZ(C071V.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("key_error", roomError)));
            }
        };
        arrayList.add(c1263404qD);
        C1263404qD c1263404qD2 = new C1263404qD();
        c1263404qD2.LIZIZ = "是";
        c1263404qD2.LIZJ = new InterfaceC1818706xa() { // from class: X.071f
            @Override // X.InterfaceC1818706xa
            public final void LIZ(CommonAlertDialog commonAlertDialog) {
                this.LIZIZ.LIZIZ(result);
            }
        };
        arrayList.add(c1263404qD2);
        C1872707Fa c1872707Fa = new C1872707Fa(this.LIZ.LIZIZ.LIZ);
        c1872707Fa.LIZJ = C1621630sBy.LJJIII(R.string.__res_0x7f11ada5);
        c1872707Fa.LJFF = arrayList;
        c1872707Fa.LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0061  */
    @Override // X.C072H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onEnterFailed(int r7, java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18363071a.onEnterFailed(int, java.lang.String, java.lang.String, java.lang.String):void");
    }
}
