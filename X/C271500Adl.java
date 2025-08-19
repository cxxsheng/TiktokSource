package X;

import android.os.Bundle;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.backroom.LiveBackRoomStackManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveMultiTabHandler;
import com.bytedance.android.livesdk.live.listprovider.DouyinXTabListProvider;
import com.bytedance.android.livesdkapi.depend.live.StackContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.eventbus.VSJumpCameraEventKt;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.feed.ILiveRoomPersonalizedBackup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;

/* renamed from: X.0Adl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C271500Adl implements InterfaceC272850Afw {
    public final C1161304Zk a;
    public final C271670Ae2 b;

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public C271500Adl(C271670Ae2 c271670Ae2, C1161304Zk c1161304Zk) {
        this.a = c1161304Zk;
        this.b = c271670Ae2;
    }

    @Override // X.InterfaceC272850Afw
    public final void SP(Bundle bundle, C285720B1r c285720B1r) {
        Bundle bundle2;
        Bundle bundle3 = bundle.getBundle("live.intent.extra.BACK_PRE_ROOM_EXTRA");
        if (!C278500Ap3.LIZ.getValue().LIZ()) {
            boolean z = false;
            if (bundle3 != null && (bundle2 = this.a.LJIILJJIL) != null) {
                bundle3.putBoolean("live.intent.extra.IS_MULTI", bundle2.getBoolean("live.intent.extra.IS_MULTI", false));
                bundle3.putInt("live.intent.extra.POSITION", this.b.LJ.getCurrentItem());
            }
            Bundle bundle4 = c285720B1r.LIZLLL;
            if (bundle4 != null) {
                z = bundle4.getBoolean("live.intent.extra.EXTRA_FLAG_FROM_NEW_AB_OF_BACK_PRE_ROOM");
            }
            if (!c285720B1r.LJ && this.b.LJ.getAdapter().getCount() > 1) {
                C278480Ap1.LIZ = this.b.LIZJ;
            } else {
                if (z) {
                    return;
                }
                C278480Ap1.LIZ = null;
            }
        }
    }

    @Override // X.InterfaceC272850Afw
    public final void G6(Bundle bundle, Bundle bundle2) {
        VSCameraInfo vSCameraInfoLJIILJJIL;
        int iLIZ;
        Episode episodeKr;
        Bundle bundle3 = this.a.LJIILJJIL;
        if (bundle3 != null) {
            C271670Ae2 c271670Ae2 = this.b;
            if (c271670Ae2.LJ != null && c271670Ae2.LIZJ != null) {
                if (bundle3.getLongArray("live.intent.extra.ENTER_ROOM_IDS") != null || (this.b.LIZJ instanceof DouyinXTabListProvider)) {
                    this.a.LJIILJJIL.putInt("live.intent.extra.POSITION", this.b.LJ.getCurrentItem());
                }
                InterfaceC275220Ajl currentFragment = ((InterfaceC272500AfN) this.a.LIZ(InterfaceC272500AfN.class)).getCurrentFragment();
                if (currentFragment != null && currentFragment.getFragment() != null && currentFragment.getFragment().getArguments() != null) {
                    if (this.b.LIZJ instanceof ILiveRoomPersonalizedBackup) {
                        bundle.putString("extra_content_category", currentFragment.getFragment().getArguments().getString("extra_content_category", "0"));
                    }
                    boolean z = true;
                    int i = currentFragment.getFragment().getArguments().getInt("live.intent.extra.ITEM_TYPE", 1);
                    boolean z2 = false;
                    if (i != 1 && i != 15 && i != 14) {
                        if (i == 16 && (currentFragment instanceof InterfaceC273720AhL) && (episodeKr = ((InterfaceC273720AhL) currentFragment).kr()) != null) {
                            StackContext stackContext = new StackContext();
                            stackContext.setRoom(null);
                            stackContext.setActivityHashCode(this.a.LJIIJJI.hashCode());
                            if (this.a.LJIILIIL.getResources().getConfiguration().orientation != 1) {
                                z = false;
                            }
                            stackContext.setPortrait(z);
                            Lazy lazy = LiveBackRoomStackManager.LIZ;
                            LiveBackRoomStackManager.LIZLLL(this.a.LJIIJJI).LIZJ(ArgumentsBuilder.LIZ(this.a.LJIILJJIL, episodeKr), bundle, stackContext);
                            return;
                        }
                        return;
                    }
                    Room room = (Room) currentFragment.getRealAction().getCurRoom();
                    if (room == null) {
                        return;
                    }
                    StackContext stackContext2 = new StackContext();
                    stackContext2.setRoom(room);
                    if (this.a.LJIILIIL.getResources().getConfiguration().orientation != 1) {
                        z = false;
                    }
                    stackContext2.setPortrait(z);
                    stackContext2.setActivityHashCode(this.a.LJIIJJI.hashCode());
                    Bundle bundleLIZIZ = ArgumentsBuilder.LIZIZ(this.a.LJIILJJIL, room);
                    RoomContext roomContextVo1 = RoomContext.vo1();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("SaveBackInfoService saveBackRoomInfo  roomId= ");
                    sb.append(room.getId());
                    ALogger.i("PreviewMergeEnterObserver_", StringBuilderCache.release(sb));
                    bundleLIZIZ.remove("MERGE_WIDGET_ENTER_BUNDLE");
                    bundleLIZIZ.remove("MERGE_WIDGET_ENTER_BUNDLE_BUSINESSKEY");
                    if (roomContextVo1 != null && C1756906nc.LJIIJJI() != null && C1884107Jk.LIZIZ(room) && (vSCameraInfoLJIILJJIL = C1756906nc.LJIIJJI().LJIILJJIL(roomContextVo1.getCameraId().getValue().longValue(), room)) != null) {
                        long j = vSCameraInfoLJIILJJIL.cameraId;
                        long matchId = vSCameraInfoLJIILJJIL.getMatchId();
                        if (roomContextVo1.Tn1()) {
                            iLIZ = C18470075d.LIZ(vSCameraInfoLJIILJJIL);
                        } else {
                            iLIZ = -1;
                        }
                        VSJumpCameraEventKt.applyCamera(bundleLIZIZ, j, matchId, iLIZ);
                    }
                    if (bundle2 != null) {
                        z2 = bundle2.getBoolean("is_click_more_live_to_live_tab_save", false);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("saveBackRoomInfo canExtraSave = ");
                        sb2.append(z2);
                        ALogger.i("SaveBackInfoService", StringBuilderCache.release(sb2));
                        if (C1756906nc.LJIIJJI() != null && C1884107Jk.LIZIZ(room)) {
                            bundleLIZIZ.putAll(bundle2);
                            long j2 = bundleLIZIZ.getLong("live.intent.extra.EXTRA_VS_CAMERA_ID", 0L);
                            VSCameraInfo vSCameraInfoLJIILJJIL2 = C1756906nc.LJIIJJI().LJIILJJIL(j2, room);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Save Camera Info, cameraId:");
                            sb3.append(j2);
                            ALogger.i("SaveBackInfoService", StringBuilderCache.release(sb3));
                            if (vSCameraInfoLJIILJJIL2 != null) {
                                IImageModel iImageModel = vSCameraInfoLJIILJJIL2.cover;
                                if (iImageModel instanceof ImageModel) {
                                    bundleLIZIZ.putParcelable("pre_room_user_avatar", (ImageModel) iImageModel);
                                }
                            }
                        }
                    }
                    Lazy lazy2 = LiveBackRoomStackManager.LIZ;
                    LiveBackRoomStackManager.LIZLLL(this.a.LJIIJJI).LIZJ(bundleLIZIZ, bundle, stackContext2);
                    if (!z2) {
                        return;
                    }
                    LiveMultiTabHandler liveMultiTabHandler = LiveMultiTabHandler.LIZ;
                    LiveMultiTabHandler.LJIILL(bundleLIZIZ, stackContext2, this.a.LJIIJJI);
                }
            }
        }
    }
}
