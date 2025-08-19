package X;

import android.content.Context;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IHostUser;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.ktv.KTVRoomFeedModel;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pem, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654330Pem implements C0PV5 {
    public final KTVRoomFeedModel LIZIZ;
    public final InterfaceC654370Peq LIZJ;
    public final String LIZLLL;
    public final C654340Pen LJ;
    public final C654380Per LJFF;
    public final C654360Pep LJI;

    @Override // X.C0PV5
    public final boolean currentUserIsSinger() {
        return false;
    }

    @Override // X.C0PV5
    public final /* bridge */ /* synthetic */ DataCenter getDataCenter() {
        return null;
    }

    @Override // X.C0PV5
    public final boolean isInFeed() {
        return true;
    }

    @Override // X.C0PV5
    public final InterfaceC650460PWn getLinkEntity() {
        return this.LJI;
    }

    @Override // X.C0PV5
    public final C0PV6 getMusicEntity() {
        return this.LJFF;
    }

    @Override // X.C0PV5
    public final InterfaceC650010PUu getRoomEntity() {
        return this.LJ;
    }

    @Override // X.C0PV5
    public final Context currentContext() {
        return this.LIZJ.getFeedContext();
    }

    @Override // X.C0PV5
    public final String getOwerUid() {
        return ((C654340Pen) getRoomEntity()).LIZ();
    }

    @Override // X.C0PV5
    public final boolean isAnchor() {
        return ((C654340Pen) getRoomEntity()).isAnchor();
    }

    @Override // X.C0PV5
    public final String currentUidString() {
        C1486130ofQ c1486130ofQ;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        IHostUser iHostUserUser;
        String curUserId = this.LIZLLL;
        if (curUserId != null || ((c1486130ofQ = C1606010rmm.LIZIZ) != null && (iHostUserUser = c1486130ofQ.user()) != null && (curUserId = iHostUserUser.getCurUserId()) != null)) {
            return curUserId;
        }
        if (!C653540PdV.LIZ || (iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
            return "";
        }
        return currentUserIdStr;
    }

    public C654330Pem(KTVRoomFeedModel feedModelKTV, InterfaceC654370Peq feedViewData) {
        IHostUser iHostUserUser;
        String curUserId;
        Intrinsics.checkNotNullParameter(feedModelKTV, "feedModelKTV");
        Intrinsics.checkNotNullParameter(feedViewData, "feedViewData");
        this.LIZIZ = feedModelKTV;
        this.LIZJ = feedViewData;
        C1486130ofQ c1486130ofQ = C1606010rmm.LIZIZ;
        this.LIZLLL = (c1486130ofQ == null || (iHostUserUser = c1486130ofQ.user()) == null || (curUserId = iHostUserUser.getCurUserId()) == null) ? null : curUserId;
        this.LJ = new C654340Pen(this);
        this.LJFF = new C654380Per();
        this.LJI = new C654360Pep(this);
    }
}
