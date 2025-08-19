package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.closefriends.relation.sk2.CloseFriendsRelationService;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.im.service.vh.model.SkylightVHModelType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852930yD2 extends SkylightVHComponent<C1853070yDG> implements InterfaceC1406130maO {
    @Override // X.InterfaceC1406130maO
    public final String LJIIJ(int i) {
        return i != 1 ? "unread" : "read";
    }

    @Override // X.InterfaceC1406130maO
    public final void LJJIL(C1852870yCw model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC1406130maO
    public final void LJJIZ(C1852870yCw model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC1406130maO
    public final String LJJJJJL(int i) {
        switch (i) {
            case 0:
            case 4:
            case 6:
                return UGCMonitor.TYPE_PHOTO;
            case 1:
            case 5:
                return UGCMonitor.TYPE_VIDEO;
            case 2:
                return "Graffiti";
            case 3:
                return "text";
            case 7:
                return "notes";
            default:
                return "";
        }
    }

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        return true;
    }

    @Override // X.InterfaceC1406130maO
    public final void getPreviousPage() {
    }

    @Override // X.InterfaceC1406130maO
    public final boolean LJIILL() {
        return C1407050mbs.LIZIZ.LJI();
    }

    public final InterfaceC1852980yD7 LJL() {
        return (InterfaceC1852980yD7) LJJJZ(InterfaceC1852980yD7.class);
    }

    @Override // X.InterfaceC1406130maO
    public final LifecycleOwner getLifeCycleOwner() {
        InterfaceC1852980yD7 interfaceC1852980yD7LJL = LJL();
        if (interfaceC1852980yD7LJL != null) {
            return interfaceC1852980yD7LJL.getLifeCycleOwner();
        }
        return null;
    }

    public static boolean LJLI() {
        String str;
        Object next;
        List<C1760210vnU> list;
        Iterator<T> it = C1853500yDx.LIZIZ.LJIILLIIL().iterator();
        while (true) {
            str = null;
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C1788930wXo) next).LIZ, AccountProxyService.userService().getCurUserId())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C1788930wXo c1788930wXo = (C1788930wXo) next;
        if (c1788930wXo != null) {
            list = c1788930wXo.LIZIZ;
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            return false;
        }
        C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
        String curUserId = AccountProxyService.userService().getCurUserId();
        Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
        C1760210vnU c1760210vnULJIILIIL = c1853500yDx.LJIILIIL(curUserId);
        if (c1760210vnULJIILIIL != null) {
            str = c1760210vnULJIILIIL.LIZ;
        }
        if (!c1853500yDx.LJFF(str)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1406130maO
    public final boolean LJJJJLI(Integer num) {
        if (num != null && num.intValue() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1406130maO
    public final Long LJIL(C1852870yCw model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LIZIZ == SkylightVHModelType.TYPE_BUSINESS.getValue()) {
            return Long.valueOf(System.currentTimeMillis());
        }
        return null;
    }

    @Override // X.InterfaceC1406130maO
    public final String LJJI(C1852870yCw model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C1760210vnU c1760210vnULJIILL = C1853500yDx.LIZIZ.LJIILL(model.LIZ);
        if (c1760210vnULJIILL != null) {
            return c1760210vnULJIILL.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1406130maO
    public final Integer LJJIIZ(Integer num) {
        if (num != null && num.intValue() == 2) {
            return 1;
        }
        return null;
    }

    @Override // X.AbstractC1852350yC6
    public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        if (!(c0bii instanceof C1852870yCw) || (c1852870yCw = (C1852870yCw) c0bii) == null) {
            return null;
        }
        SkylightColorRingInfo skylightColorRingInfoLJJIIZI = LJJIIZI(c1852870yCw);
        C1853070yDG c1853070yDG = new C1853070yDG(0);
        c1853070yDG.LIZ = skylightColorRingInfoLJJIIZI;
        return c1853070yDG;
    }

    @Override // X.InterfaceC1406130maO
    public final Integer LJJIFFI(C1852870yCw model) {
        User userLJIJ;
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LIZIZ == SkylightVHModelType.TYPE_RECOMMEND.getValue()) {
            InterfaceC1852980yD7 interfaceC1852980yD7 = (InterfaceC1852980yD7) LJJJZ(InterfaceC1852980yD7.class);
            if (interfaceC1852980yD7 != null && (userLJIJ = interfaceC1852980yD7.LJIJ(model)) != null) {
                return Integer.valueOf(userLJIJ.getFollowStatus());
            }
            return null;
        }
        return 0;
    }

    @Override // X.InterfaceC1406130maO
    public final boolean LJJJ(C1852870yCw model) {
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1851900yBN interfaceC1851900yBN = (InterfaceC1851900yBN) LJJJZ(InterfaceC1851900yBN.class);
        if (interfaceC1851900yBN != null && interfaceC1851900yBN.LJJIJIIJIL(model)) {
            z = true;
        } else {
            z = false;
        }
        if (model.LIZIZ == SkylightVHModelType.TYPE_RECOMMEND.getValue() && z) {
            return true;
        }
        return false;
    }

    public final boolean LJLIIL(C1852870yCw model) {
        Integer numLJJJJIZL;
        Intrinsics.checkNotNullParameter(model, "model");
        if (C8284035j.LIZ() && !CloseFriendsRelationService.LIZIZ.LIZ()) {
            InterfaceC1852980yD7 interfaceC1852980yD7LJL = LJL();
            if (interfaceC1852980yD7LJL != null) {
                numLJJJJIZL = interfaceC1852980yD7LJL.LJJJJIZL(model);
            } else {
                numLJJJJIZL = null;
            }
            InterfaceC1852060yBd interfaceC1852060yBd = (InterfaceC1852060yBd) LJJJZ(InterfaceC1852060yBd.class);
            if (interfaceC1852060yBd == null || !interfaceC1852060yBd.LJIIJJI(SkylightColorRingInfo.TopWindowType.CloseFriend.getType(), String.valueOf(numLJJJJIZL))) {
                return true;
            }
        }
        return false;
    }

    public final boolean LJLIIIL(C1852870yCw model) {
        int iIntValue;
        Integer numLJJJJIZL;
        InterfaceC1852060yBd interfaceC1852060yBd;
        Integer numLJJIIJZLJL;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC1852980yD7 interfaceC1852980yD7LJL = LJL();
        if (interfaceC1852980yD7LJL != null && (numLJJIIJZLJL = interfaceC1852980yD7LJL.LJJIIJZLJL(model)) != null) {
            iIntValue = numLJJIIJZLJL.intValue();
        } else {
            iIntValue = 0;
        }
        InterfaceC1852980yD7 interfaceC1852980yD7LJL2 = LJL();
        if (interfaceC1852980yD7LJL2 != null) {
            numLJJJJIZL = interfaceC1852980yD7LJL2.LJJJJIZL(model);
        } else {
            numLJJJJIZL = null;
        }
        String strValueOf = String.valueOf(numLJJJJIZL);
        if (!C8284035j.LIZ() || CloseFriendsRelationService.LIZIZ.LIZ() || ((interfaceC1852060yBd = (InterfaceC1852060yBd) LJJJZ(InterfaceC1852060yBd.class)) != null && interfaceC1852060yBd.LJIIJJI(iIntValue, strValueOf))) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1406130maO
    public final SkylightColorRingInfo LJJIIZI(C1852870yCw model) {
        boolean z;
        InterfaceC1852980yD7 interfaceC1852980yD7LJL;
        Integer numLJJJJIZL;
        String strRelease;
        Boolean boolLJJJJZ;
        Integer numLJJIIJZLJL;
        Intrinsics.checkNotNullParameter(model, "model");
        int i = model.LIZIZ;
        int iIntValue = 0;
        Boolean boolValueOf = null;
        if (i == SkylightVHModelType.TYPE_BUSINESS.getValue()) {
            InterfaceC1852980yD7 interfaceC1852980yD7LJL2 = LJL();
            if (interfaceC1852980yD7LJL2 != null && (numLJJIIJZLJL = interfaceC1852980yD7LJL2.LJJIIJZLJL(model)) != null) {
                iIntValue = numLJJIIJZLJL.intValue();
            }
            InterfaceC1852980yD7 interfaceC1852980yD7LJL3 = LJL();
            if (interfaceC1852980yD7LJL3 != null) {
                numLJJJJIZL = interfaceC1852980yD7LJL3.LJJJJIZL(model);
            } else {
                numLJJJJIZL = null;
            }
            String strValueOf = String.valueOf(numLJJJJIZL);
            if (iIntValue == SkylightColorRingInfo.TopWindowType.CloseFriend.getType()) {
                strRelease = AccountProxyService.userService().getCurUserId();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iIntValue);
                sb.append('_');
                sb.append(AccountProxyService.userService().getCurUserId());
                strRelease = StringBuilderCache.release(sb);
            }
            InterfaceC1852980yD7 interfaceC1852980yD7LJL4 = LJL();
            if (interfaceC1852980yD7LJL4 != null) {
                boolLJJJJZ = interfaceC1852980yD7LJL4.LJJJJZ(model);
            } else {
                boolLJJJJZ = null;
            }
            InterfaceC1852060yBd interfaceC1852060yBd = (InterfaceC1852060yBd) LJJJZ(InterfaceC1852060yBd.class);
            if (interfaceC1852060yBd != null) {
                boolValueOf = Boolean.valueOf(interfaceC1852060yBd.LJIIJJI(iIntValue, strValueOf));
            }
            return new SkylightColorRingInfo(null, Integer.valueOf(iIntValue), boolLJJJJZ, boolValueOf, Boolean.valueOf(LJLIIIL(model)), strRelease, false, 64);
        }
        if (i != SkylightVHModelType.TYPE_RECOMMEND.getValue()) {
            return null;
        }
        String str = model.LIZ;
        InterfaceC1852980yD7 interfaceC1852980yD7LJL5 = LJL();
        if (interfaceC1852980yD7LJL5 != null && interfaceC1852980yD7LJL5.LJIJI(model) != null && (interfaceC1852980yD7LJL = LJL()) != null && interfaceC1852980yD7LJL.LJJIJL()) {
            z = true;
        } else {
            z = false;
        }
        return new SkylightColorRingInfo(null, null, null, null, null, str, z, 31);
    }

    @Override // X.InterfaceC1406130maO
    public final boolean LJJJJL(C1852870yCw model, Integer num) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LIZIZ == SkylightVHModelType.TYPE_BUSINESS.getValue() && num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1406130maO
    public final String LJIJJ(C1852870yCw model, Integer num) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (num == null || num.intValue() != 0) {
            int i = model.LIZIZ;
            if (i == SkylightVHModelType.TYPE_BUSINESS.getValue()) {
                if (LJLIIL(model) || LJLI()) {
                    return "camera";
                }
                return "feed";
            }
            if (i != SkylightVHModelType.TYPE_RECOMMEND.getValue()) {
                return "camera";
            }
            return "feed";
        }
        return "camera";
    }

    @Override // X.InterfaceC1406130maO
    public final String LJJIJ(C1852870yCw model, Integer num) {
        Intrinsics.checkNotNullParameter(model, "model");
        String str = model.LIZ;
        if (num != null && num.intValue() == 0) {
            if (model.LIZIZ != SkylightVHModelType.TYPE_BUSINESS.getValue()) {
                return str;
            }
        } else if (model.LIZIZ == SkylightVHModelType.TYPE_BUSINESS.getValue()) {
            if (!LJLIIL(model) && !LJLI()) {
                return str;
            }
        } else {
            return str;
        }
        return null;
    }

    @Override // X.InterfaceC1406130maO
    public final String LJJJIL(C1852870yCw model, Integer num) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (num != null && num.intValue() == 0) {
            if (model.LIZIZ != SkylightVHModelType.TYPE_BUSINESS.getValue()) {
                return null;
            }
            return "online_board";
        }
        if (C8284035j.LIZ()) {
            return "message_circle";
        }
        return "online_board";
    }

    @Override // X.InterfaceC1406130maO
    public final String LJJIII(C1852870yCw c1852870yCw, Integer num) {
        int type;
        Integer num2;
        Integer numLJJIIJZLJL;
        if (c1852870yCw == null) {
            return null;
        }
        if (num != null && num.intValue() == 0) {
            return null;
        }
        InterfaceC1852980yD7 interfaceC1852980yD7LJL = LJL();
        if (interfaceC1852980yD7LJL != null && (numLJJIIJZLJL = interfaceC1852980yD7LJL.LJJIIJZLJL(c1852870yCw)) != null) {
            type = numLJJIIJZLJL.intValue();
        } else {
            type = SkylightColorRingInfo.TopWindowType.DEFAULT.getType();
        }
        if (C8284035j.LIZ()) {
            int i = c1852870yCw.LIZIZ;
            SkylightVHModelType skylightVHModelType = SkylightVHModelType.TYPE_BUSINESS;
            if (i == skylightVHModelType.getValue() && type == SkylightColorRingInfo.TopWindowType.PastMemory.getType()) {
                return "flash_back";
            }
            if (c1852870yCw.LIZIZ == skylightVHModelType.getValue() && LJLIIIL(c1852870yCw)) {
                return "moment_onboarding";
            }
            C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
            String str = c1852870yCw.LIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            C1760210vnU c1760210vnULJIILIIL = c1853500yDx.LJIILIIL(str);
            if (c1760210vnULJIILIIL != null && (num2 = c1760210vnULJIILIIL.LJI) != null && num2.intValue() == 2) {
                return "story";
            }
            String str3 = c1852870yCw.LIZ;
            if (str3 == null) {
                str3 = "";
            }
            C1760210vnU c1760210vnULJIILIIL2 = c1853500yDx.LJIILIIL(str3);
            if (c1760210vnULJIILIIL2 != null && c1760210vnULJIILIIL2.LIZLLL == 2) {
                return "friend_moment";
            }
            String str4 = c1852870yCw.LIZ;
            if (str4 != null) {
                str2 = str4;
            }
            c1853500yDx.LJIILIIL(str2);
            return "moment";
        }
        return "story";
    }
}
