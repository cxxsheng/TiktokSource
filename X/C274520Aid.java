package X;

import Y.AConsumerS272S0200000_6;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.PermissionGrantStatus;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.room.data.LiveContext;
import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import t.TimonTransmit;

/* renamed from: X.0Aid, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C274520Aid extends C04Q7<LiveContext> {
    public boolean b;
    public final RunnableC274510Aic c = new Runnable() { // from class: X.0Aic
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (!this.a.b && ((IRoomService) ServiceManager.getService(IRoomService.class)).obtainPermissionGrantStatus() == PermissionGrantStatus.GRANT_SUCCESS) {
                ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(false);
            }
        }
    };

    @Override // X.C04Q5
    public final LiveContext LIZIZ() {
        return null;
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJFF(C1161304Zk c1161304Zk) {
        ((C04JT) c1161304Zk.LIZ(C04JT.class)).registerRxBus(C274530Aie.class, new AConsumerS272S0200000_6(c1161304Zk, this, 16));
        return null;
    }

    public void onFirstLinkUserUpdateEvent(C1161304Zk c1161304Zk, C274530Aie c274530Aie) {
        String uidStrFromBundle = UserIdCompat.CC.readUidStrFromBundle(c1161304Zk.LJIILJJIL, "im_enter_linker_uid", GeckoXAdapter.INVALID_BUCKET_ID);
        Bundle bundle = c1161304Zk.LJIILJJIL;
        String string = "";
        if (bundle != null) {
            string = bundle.getString("im_enter_linker_nickName", "");
        }
        if (!UserIdCompat.CC.isValidUid(uidStrFromBundle)) {
            return;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.getLinkUserInfoCenter() != null && iInteractService.getLinkUserInfoCenter().getOnlineUserList() != null) {
            for (T t2 : iInteractService.getLinkUserInfoCenter().getOnlineUserList()) {
                if (t2.getUser() != null && String.valueOf(uidStrFromBundle).equals(t2.getUser().getIdString())) {
                    return;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append("连线已结束");
        ToastUtil.centerToast(StringBuilderCache.release(sb));
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null) {
            iHostBusiness.onIMLiveRoomStatusChange(uidStrFromBundle, 1);
        }
    }

    @Override // X.C04Q7
    public final List<C0BC0<C1161304Zk, ?>> LJ(C1161304Zk c1161304Zk, ContainerLifecycle containerLifecycle, C1128804Mx c1128804Mx) {
        ILinkServiceExternal iLinkServiceExternal;
        C0BUY perfManagerExternal;
        ArrayList arrayList = new ArrayList();
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY && (iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)) != null && (perfManagerExternal = iLinkServiceExternal.getPerfManagerExternal()) != null) {
            perfManagerExternal.release();
        }
        if (containerLifecycle == ContainerLifecycle.ON_RESUME) {
            this.b = false;
            if (((IRoomService) ServiceManager.getService(IRoomService.class)).obtainPermissionGrantStatus() != PermissionGrantStatus.GRANT_DONE) {
                try {
                    TimonTransmit.android_view_View_postDelayed(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(c1161304Zk.LJIIJJI.getWindow()), this.c, 1000L);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.new2.bu.lin.ses.LiveSessionLinkBusiness", "con4sta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(false);
            }
        }
        if (containerLifecycle == ContainerLifecycle.ON_PAUSE) {
            this.b = true;
        }
        return arrayList;
    }
}
