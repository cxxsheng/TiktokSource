package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07UO, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07UO implements InterfaceC929650aBs {
    public final Function0<Boolean> LIZ;
    public final Function0<Boolean> LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;

    @Override // X.InterfaceC929650aBs
    public final void getEpisodeId() {
    }

    @Override // X.InterfaceC929650aBs
    public final String H() {
        return this.LJI;
    }

    @Override // X.InterfaceC929650aBs
    public final String LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC929650aBs
    public final String LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC929650aBs
    public final String getRoomId() {
        return this.LJFF;
    }

    @Override // X.InterfaceC929650aBs
    public final long getTicketId() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC929650aBs
    public final String LIZIZ() {
        if (this.LIZ.invoke().booleanValue()) {
            return "regular";
        }
        if (this.LIZIZ.invoke().booleanValue()) {
            return "try_end";
        }
        return "try";
    }

    @Override // X.InterfaceC929650aBs
    public final String getUserId() {
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        try {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null) {
                String currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr();
                if (currentUserIdStr != null) {
                    return currentUserIdStr;
                }
            }
            return "0";
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pai.pai20", "gusid", "java/lang/NullPointerException", ProfileManager.VERSION);
            return "0";
        }
    }

    public C07UO(Function0<Boolean> hasRight, Function0<Boolean> tempWatchEnd) {
        Intrinsics.checkNotNullParameter(hasRight, "hasRight");
        Intrinsics.checkNotNullParameter(tempWatchEnd, "tempWatchEnd");
        this.LIZ = hasRight;
        this.LIZIZ = tempWatchEnd;
        this.LIZJ = ProfileManager.VERSION;
        this.LJ = "false";
        this.LJFF = GeckoXAdapter.INVALID_BUCKET_ID;
        this.LJI = "";
    }
}
