package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;

/* renamed from: X.0CN4, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CN4 extends C316770CNc {
    public final LinkPkUserInfoCenter a;
    public final C0COO b;
    public final List<C0CNR> c = new ArrayList();
    public final List<AbstractC316820CNh> d = new ArrayList();

    public final C0CNR LJ(final String str) {
        final LinkPlayerInfo guestInfo = this.a.getGuestInfo("0", str);
        if (guestInfo == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("queryAllOnlineList get null userId = ");
            sb.append("0");
            sb.append(" interactId = ");
            sb.append(str);
            ALogger.i("ttlive_link", StringBuilderCache.release(sb));
            this.a.LJJIJIIJI(((ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId());
        }
        C0CNR c0cnrLJFF = LJFF("0", str);
        if (c0cnrLJFF == null) {
            C0CNR c0cnr = new C0CNR(str, guestInfo) { // from class: X.0CN5
                public String LIZIZ;
                public String LIZJ;
                public LinkPlayerInfo LIZLLL;
                public long LJ;

                @Override // X.C309550By2
                public final void LIZIZ() {
                    this.LIZ = null;
                }

                @Override // X.C0CNR
                public final String LIZJ() {
                    return this.LIZJ;
                }

                @Override // X.C0CNR
                public final LinkPlayerInfo LIZLLL() {
                    return this.LIZLLL;
                }

                @Override // X.C0CNR
                public final String LJFF() {
                    return this.LIZIZ;
                }

                @Override // X.C0CNR
                public final User LJ() {
                    LinkPlayerInfo linkPlayerInfo = this.LIZLLL;
                    if (linkPlayerInfo != null) {
                        return (User) ModelXCastToKt.toModel(linkPlayerInfo.getUser());
                    }
                    return null;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // X.C309550By2
                public final void LIZ(InterfaceC292790BSw interfaceC292790BSw) {
                    this.LIZ = interfaceC292790BSw;
                    LJIIIZ(true);
                }

                @Override // X.C0CNR
                public final void LJII(int i) {
                    boolean z;
                    LinkPlayerInfo linkPlayerInfo = this.LIZLLL;
                    if (linkPlayerInfo != null) {
                        linkPlayerInfo.setInteractingState(i);
                    }
                    T t2 = this.LIZ;
                    if (t2 != 0) {
                        InterfaceC316920CNr interfaceC316920CNr = (InterfaceC316920CNr) t2;
                        if (i == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        interfaceC316920CNr.LLLILZLLLI(z);
                    }
                }

                @Override // X.C0CNR
                public final void LJI(LinkPlayerInfo linkPlayerInfo) {
                    LinkPlayerInfo linkPlayerInfo2 = this.LIZLLL;
                    if (linkPlayerInfo2 != null) {
                        linkPlayerInfo2.update(linkPlayerInfo);
                    } else {
                        this.LIZLLL = linkPlayerInfo;
                    }
                    LinkPlayerInfo linkPlayerInfo3 = this.LIZLLL;
                    if (linkPlayerInfo3 != null) {
                        this.LIZJ = linkPlayerInfo3.getInteractId();
                        if (this.LIZLLL.getUser() != null) {
                            this.LIZIZ = this.LIZLLL.getUser().getIdString();
                        }
                    }
                    LJIIIZ(false);
                }

                public final void LJIIIZ(boolean z) {
                    T t2 = this.LIZ;
                    if (t2 == 0) {
                        return;
                    }
                    if (this.LIZLLL == null) {
                        ((InterfaceC316920CNr) t2).setVisibility(false);
                        return;
                    }
                    ((InterfaceC316920CNr) t2).setVisibility(true);
                    if (this.LIZLLL.getUser() != null) {
                        ((InterfaceC316920CNr) this.LIZ).Tv(this.LIZLLL);
                    }
                    LJIIIIZZ(this.LIZLLL.getFanTicket(), this.LIZLLL.mFanTicketDisplayStr);
                }

                {
                    this.LIZIZ = "0";
                    this.LIZJ = str;
                    LinkPlayerInfo linkPlayerInfo = this.LIZLLL;
                    if (linkPlayerInfo != null) {
                        linkPlayerInfo.update(guestInfo);
                    } else {
                        this.LIZLLL = guestInfo;
                    }
                    LinkPlayerInfo linkPlayerInfo2 = this.LIZLLL;
                    if (linkPlayerInfo2 != null) {
                        this.LIZJ = linkPlayerInfo2.getInteractId();
                        if (this.LIZLLL.getUser() != null) {
                            this.LIZIZ = this.LIZLLL.getUser().getIdString();
                        }
                    }
                }

                @Override // X.C0CNR
                public final void LJIIIIZZ(long j, String str2) throws JSONException {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("updateTicket interactId=");
                    sb2.append(this.LIZJ);
                    sb2.append(" ticket=");
                    sb2.append(j);
                    sb2.append(" ticketStr=");
                    sb2.append(str2);
                    sb2.append(" mTicketCount = ");
                    sb2.append(this.LJ);
                    sb2.append(" mView = ");
                    sb2.append(this.LIZ);
                    C316620CMn.LJJIJIIJIL("guest_score_update_pre", StringBuilderCache.release(sb2));
                    if (j < this.LJ) {
                        return;
                    }
                    this.LJ = j;
                    T t2 = this.LIZ;
                    if (t2 != 0) {
                        ((InterfaceC316920CNr) t2).c1(str2);
                    }
                    String str3 = this.LIZIZ;
                    if (str3 != null && UserIdCompat.CC.compareEqual(str3, ((IUserService) ServiceManager.getService(IUserService.class)).user().getCurrentUser().getIdString())) {
                        C0C7H c0c7hLJIIJ = C0C7H.LJIIJ();
                        long j2 = this.LJ;
                        if (j2 > c0c7hLJIIJ.LIZLLL) {
                            c0c7hLJIIJ.LIZLLL = j2;
                        }
                    }
                }
            };
            ((ArrayList) this.c).add(c0cnr);
            return c0cnr;
        }
        c0cnrLJFF.LJI(guestInfo);
        return c0cnrLJFF;
    }

    @Override // X.C316770CNc, X.C0AZ8
    public final void LJIIJ(List<? extends LinkPlayerInfo> list) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            C0CNR c0cnr = (C0CNR) it.next();
            LinkPlayerInfo guestInfo = this.a.getGuestInfo(c0cnr.LJFF(), c0cnr.LIZJ());
            if (guestInfo != null) {
                c0cnr.LJI(guestInfo);
            }
        }
        Iterator it2 = ((ArrayList) this.d).iterator();
        while (it2.hasNext()) {
            AbstractC316820CNh abstractC316820CNh = (AbstractC316820CNh) it2.next();
            if (this.a.getGuestInfo(abstractC316820CNh.LJ(), abstractC316820CNh.LIZJ()) != null) {
                abstractC316820CNh.LIZJ();
                abstractC316820CNh.LIZLLL();
                abstractC316820CNh.LJFF();
            }
        }
    }

    @Override // X.C316770CNc, X.C0AZ8
    public final void LIZJ(List list, WaitingListUser waitingListUser) {
        C0COO c0coo = this.b;
        ((CopyOnWriteArrayList) list).size();
        c0coo.LIZIZ();
    }

    public final C0CNR LJFF(String str, String str2) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            C0CNR c0cnr = (C0CNR) it.next();
            if ((UserIdCompat.CC.isValidUid(str) && UserIdCompat.CC.compareEqual(c0cnr.LJFF(), str)) || (!TextUtils.isEmpty(str2) && TextUtils.equals(c0cnr.LIZJ(), str2))) {
                return c0cnr;
            }
        }
        return null;
    }

    @Override // X.C316770CNc, X.C0AZ8
    public final void LJIIIIZZ(String str, String str2) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            C0CNR c0cnr = (C0CNR) it.next();
            if ((UserIdCompat.CC.isValidUid(str) && UserIdCompat.CC.compareEqual(c0cnr.LJFF(), str)) || (!TextUtils.isEmpty(str2) && TextUtils.equals(c0cnr.LIZJ(), str2))) {
                ((ArrayList) this.c).remove(c0cnr);
                break;
            }
        }
        Iterator it2 = ((ArrayList) this.d).iterator();
        while (it2.hasNext()) {
            AbstractC316820CNh abstractC316820CNh = (AbstractC316820CNh) it2.next();
            if ((UserIdCompat.CC.isValidUid(str) && UserIdCompat.CC.compareEqual(abstractC316820CNh.LJ(), str)) || (!TextUtils.isEmpty(str2) && TextUtils.equals(abstractC316820CNh.LIZJ(), str2))) {
                ((ArrayList) this.d).remove(abstractC316820CNh);
                return;
            }
        }
    }

    @Override // X.C316770CNc, X.C0AZ8
    public final void LJIIJJI(String str, String str2, boolean z) {
        C0CNR c0cnrLJFF = LJFF(str, str2);
        if (c0cnrLJFF != null) {
            c0cnrLJFF.LJII(!z ? 1 : 0);
        }
    }

    public C0CN4(Room room, LinkPkUserInfoCenter linkPkUserInfoCenter, C0COO c0coo) {
        this.a = linkPkUserInfoCenter;
        this.b = c0coo;
    }

    @Override // X.C316770CNc, X.C0AZ8
    public final void LIZLLL(String str, long j, String str2) {
        if (!UserIdCompat.CC.isValidUid(str)) {
            return;
        }
        Iterator it = ((ArrayList) this.c).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0CNR c0cnr = (C0CNR) it.next();
            if (UserIdCompat.CC.compareEqual(c0cnr.LJFF(), str)) {
                c0cnr.LJIIIIZZ(j, str2);
                break;
            }
        }
        Iterator it2 = ((ArrayList) this.d).iterator();
        while (it2.hasNext()) {
            AbstractC316820CNh abstractC316820CNh = (AbstractC316820CNh) it2.next();
            if (UserIdCompat.CC.compareEqual(abstractC316820CNh.LJ(), str)) {
                abstractC316820CNh.LJI(j, str2);
                return;
            }
        }
    }
}
