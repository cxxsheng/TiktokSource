package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS75S0101000_49;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.kickout.api.BannedApiV2;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import io.reactivex.Observable;

/* renamed from: X.1EJb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283401EJb implements WeakHandler.IHandler {
    public InterfaceC2283411EJc a;
    public final WeakHandler b;
    public boolean c;

    public C2283401EJb() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "BannedPresenter_<init>_mHandler");
        this.b = weakHandler;
        this.c = true;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    InterfaceC2283411EJc interfaceC2283411EJc = this.a;
                    if (interfaceC2283411EJc != null) {
                        interfaceC2283411EJc.hideLoading();
                    }
                    Object obj = message.obj;
                    if (obj instanceof Exception) {
                        Exception exc = (Exception) obj;
                        InterfaceC2283411EJc interfaceC2283411EJc2 = this.a;
                        if (interfaceC2283411EJc2 != null) {
                            interfaceC2283411EJc2.onBannedListResponse(null, exc);
                            return;
                        }
                        return;
                    }
                    C1EOK c1eok = (C1EOK) obj;
                    if (c1eok == null) {
                        return;
                    }
                    InterfaceC2283411EJc interfaceC2283411EJc3 = this.a;
                    if (interfaceC2283411EJc3 != null) {
                        interfaceC2283411EJc3.onBannedListResponse(c1eok, null);
                    }
                    this.c = c1eok.LIZJ.hasMore;
                    return;
                }
                return;
            }
            Object obj2 = message.obj;
            if (obj2 instanceof Exception) {
                this.a.onBannedFailed(false, (Exception) obj2);
                return;
            } else {
                this.a.onBannedSuccess(false);
                return;
            }
        }
        Object obj3 = message.obj;
        if (obj3 instanceof Exception) {
            this.a.onBannedFailed(true, (Exception) obj3);
        } else {
            this.a.onBannedSuccess(true);
        }
    }

    public final void LIZ(int i, long j, String str) {
        Observable<C1EOK> bannedTalkList;
        if (!this.c) {
            return;
        }
        InterfaceC2283411EJc interfaceC2283411EJc = this.a;
        if (interfaceC2283411EJc != null) {
            interfaceC2283411EJc.showLoading();
        }
        if (TextUtils.equals("activity_kick_out", str)) {
            C1713006gX.LIZLLL().getClass();
            bannedTalkList = ((BannedApiV2) LiveClient.get().getService(BannedApiV2.class)).getKickedOutList(j, 20, i, ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LIZ.getSecUid());
        } else {
            C1713006gX.LIZLLL().getClass();
            bannedTalkList = ((BannedApiV2) LiveClient.get().getService(BannedApiV2.class)).getBannedTalkList(j, 20, i, ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).LIZ.getSecUid());
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        bannedTalkList.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49(this, 94), new AConsumerS136S0100000_49(this, 95));
    }

    public final void LIZIZ(long j, String str, String str2, boolean z) {
        Observable<C941030aUE<Void>> observableUnKickOut;
        int i;
        if (z) {
            C1713006gX.LIZLLL().getClass();
            observableUnKickOut = ((BannedApiV2) LiveClient.get().getService(BannedApiV2.class)).kickOut(j, str, str2);
            i = 1;
        } else {
            C1713006gX.LIZLLL().getClass();
            observableUnKickOut = ((BannedApiV2) LiveClient.get().getService(BannedApiV2.class)).unKickOut(j, str, str2);
            i = 2;
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableUnKickOut.compose(new C945080aal()).subscribe(new AConsumerS75S0101000_49(this, i, 0), new AConsumerS75S0101000_49(this, i, 1));
    }
}
