package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.closefriends.colorring.SkylightColorRingInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent;
import com.ss.android.ugc.aweme.im.service.vh.model.SkylightVHModelType;
import com.ss.android.ugc.aweme.vh.UpdateStateFrom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yCx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1852880yCx extends SkylightVHComponent<C1852890yCy> implements InterfaceC1401760mTL {
    public final boolean LJIIJJI = true;

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLI() {
        return this.LJIIJJI;
    }

    public final InterfaceC1406130maO LJL() {
        return (InterfaceC1406130maO) LJJJZ(InterfaceC1406130maO.class);
    }

    @Override // X.InterfaceC1401760mTL
    public final void LJII() {
        Integer num;
        int iIntValue;
        String str;
        Integer num2;
        String strLJIIJ;
        String str2;
        Integer num3;
        SkylightColorRingInfo skylightColorRingInfo;
        C1852890yCy c1852890yCy = (C1852890yCy) this.LIZJ;
        int iIntValue2 = 0;
        if (c1852890yCy != null && (num = c1852890yCy.LJ) != null && (iIntValue = num.intValue()) != 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C1852890yCy c1852890yCy2 = (C1852890yCy) this.LIZJ;
            if (c1852890yCy2 == null || (skylightColorRingInfo = c1852890yCy2.LIZ) == null || (str = skylightColorRingInfo.LIZ) == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", "message");
            eventMapBuilderNewBuilder.appendParam("to_user_id", str);
            C1852890yCy c1852890yCy3 = (C1852890yCy) this.LIZJ;
            String strLJJJJJL = null;
            if (c1852890yCy3 != null) {
                num2 = c1852890yCy3.LIZLLL;
            } else {
                num2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("relation_tag", num2);
            InterfaceC1406130maO interfaceC1406130maOLJL = LJL();
            if (interfaceC1406130maOLJL != null) {
                strLJIIJ = interfaceC1406130maOLJL.LJIIJ(iIntValue);
            } else {
                strLJIIJ = null;
            }
            eventMapBuilderNewBuilder.appendParam("circle_type", strLJIIJ);
            C1852890yCy c1852890yCy4 = (C1852890yCy) this.LIZJ;
            if (c1852890yCy4 != null) {
                str2 = c1852890yCy4.LJFF;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("circle_source", str2);
            eventMapBuilderNewBuilder.appendParam("type", "circle");
            eventMapBuilderNewBuilder.appendParam("update_notice", C1407050mbs.LIZIZ.LJI() ? 1 : 0);
            C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
            eventMapBuilderNewBuilder.appendParam(c1853500yDx.getMobService().LIZ(str));
            InterfaceC1406130maO interfaceC1406130maOLJL2 = LJL();
            if (interfaceC1406130maOLJL2 != null) {
                C1760210vnU c1760210vnULJIILIIL = c1853500yDx.LJIILIIL(str);
                if (c1760210vnULJIILIIL != null && (num3 = c1760210vnULJIILIIL.LJ) != null) {
                    iIntValue2 = num3.intValue();
                }
                strLJJJJJL = interfaceC1406130maOLJL2.LJJJJJL(iIntValue2);
            }
            eventMapBuilderNewBuilder.appendParam("moment_type", strLJJJJJL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("story_circle_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.vh.component.SkylightColorRingBuryComponent", "com.ss.android.ugc.aweme.closefriends.vh.component.SkylightColorRingBuryComponent", "mobColorRingCellClick", "()V", "0");
        }
    }

    @Override // X.InterfaceC1401760mTL
    public final void LJFF(boolean z) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (z) {
            str = "click";
        } else {
            str = "show";
        }
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("online_board_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.vh.component.SkylightColorRingBuryComponent", "com.ss.android.ugc.aweme.closefriends.vh.component.SkylightColorRingBuryComponent", "mobOnlineBoardIcon", "(Z)V", "0");
    }

    @Override // X.AbstractC1852350yC6
    public final boolean LJJLL(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        InterfaceC1852030yBa interfaceC1852030yBa = (InterfaceC1852030yBa) LJJJZ(InterfaceC1852030yBa.class);
        boolean z = false;
        if (interfaceC1852030yBa != null) {
            Object obj = null;
            if ((c0bii instanceof C1852870yCw) && (c1852870yCw = (C1852870yCw) c0bii) != null) {
                obj = c1852870yCw.LIZJ;
            }
            if (interfaceC1852030yBa.LJJIJIL(obj)) {
                z = true;
            }
        }
        return !z;
    }

    @Override // X.InterfaceC1401760mTL
    public final void LIZJ(boolean z) {
        Integer num;
        C1852890yCy c1852890yCy;
        String str;
        C1852890yCy c1852890yCy2 = (C1852890yCy) this.LIZJ;
        if (c1852890yCy2 != null && (num = c1852890yCy2.LJ) != null && num.intValue() == 0 && (c1852890yCy = (C1852890yCy) this.LIZJ) != null) {
            Integer num2 = c1852890yCy.LIZIZ;
            int value = SkylightVHModelType.TYPE_BUSINESS.getValue();
            if (num2 != null && num2.intValue() == value) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "message");
                if (z) {
                    str = "click";
                } else {
                    str = "show";
                }
                eventMapBuilderNewBuilder.appendParam("action_type", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("online_board_moment_publish_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.vh.component.SkylightColorRingBuryComponent", "com.ss.android.ugc.aweme.closefriends.vh.component.SkylightColorRingBuryComponent", "mobMomentPublishNotice", "(Z)V", "0");
            }
        }
    }

    @Override // X.AbstractC1852350yC6
    public final InterfaceC1852290yC0 LJJZ(C0BII c0bii) {
        C1852870yCw c1852870yCw;
        SkylightColorRingInfo skylightColorRingInfoLJJIIZI;
        int iLJIIZILJ;
        String strLJJJJJ;
        Integer numLJJIFFI;
        String strLJJIII = null;
        if (!(c0bii instanceof C1852870yCw) || (c1852870yCw = (C1852870yCw) c0bii) == null) {
            return null;
        }
        InterfaceC1406130maO interfaceC1406130maOLJL = LJL();
        if (interfaceC1406130maOLJL != null) {
            skylightColorRingInfoLJJIIZI = interfaceC1406130maOLJL.LJJIIZI(c1852870yCw);
        } else {
            skylightColorRingInfoLJJIIZI = null;
        }
        InterfaceC1851900yBN interfaceC1851900yBN = (InterfaceC1851900yBN) LJJJZ(InterfaceC1851900yBN.class);
        if (interfaceC1851900yBN != null) {
            iLJIIZILJ = interfaceC1851900yBN.LJIIZILJ(c1852870yCw);
        } else {
            iLJIIZILJ = 0;
        }
        InterfaceC1852980yD7 interfaceC1852980yD7 = (InterfaceC1852980yD7) LJJJZ(InterfaceC1852980yD7.class);
        if (interfaceC1852980yD7 != null) {
            interfaceC1852980yD7.LJJIIJZLJL(c1852870yCw);
        }
        InterfaceC1852980yD7 interfaceC1852980yD72 = (InterfaceC1852980yD7) LJJJZ(InterfaceC1852980yD7.class);
        if (interfaceC1852980yD72 != null) {
            strLJJJJJ = interfaceC1852980yD72.LJJJJJ(c1852870yCw);
        } else {
            strLJJJJJ = null;
        }
        InterfaceC1406130maO interfaceC1406130maOLJL2 = LJL();
        if (interfaceC1406130maOLJL2 != null) {
            numLJJIFFI = interfaceC1406130maOLJL2.LJJIFFI(c1852870yCw);
        } else {
            numLJJIFFI = null;
        }
        InterfaceC1406130maO interfaceC1406130maOLJL3 = LJL();
        if (interfaceC1406130maOLJL3 != null) {
            strLJJIII = interfaceC1406130maOLJL3.LJJIII(c1852870yCw, Integer.valueOf(iLJIIZILJ));
        }
        C1852890yCy c1852890yCy = new C1852890yCy(0);
        c1852890yCy.LIZ = skylightColorRingInfoLJJIIZI;
        c1852890yCy.LIZIZ = Integer.valueOf(c1852870yCw.LIZIZ);
        c1852890yCy.LIZJ = strLJJJJJ;
        c1852890yCy.LJ = Integer.valueOf(iLJIIZILJ);
        c1852890yCy.LIZLLL = numLJJIFFI;
        c1852890yCy.LJFF = strLJJIII;
        return c1852890yCy;
    }

    public final void LJLIIIL(C1852890yCy c1852890yCy) {
        int iIntValue;
        String str;
        String strLJIIJ;
        String strLJJJJJL;
        Integer num;
        Integer num2 = c1852890yCy.LJ;
        int iIntValue2 = 0;
        if (num2 != null && (iIntValue = num2.intValue()) != 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            SkylightColorRingInfo skylightColorRingInfo = c1852890yCy.LIZ;
            if (skylightColorRingInfo == null || (str = skylightColorRingInfo.LIZ) == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", "message");
            eventMapBuilderNewBuilder.appendParam("to_user_id", str);
            eventMapBuilderNewBuilder.appendParam("relation_tag", c1852890yCy.LIZLLL);
            InterfaceC1406130maO interfaceC1406130maOLJL = LJL();
            if (interfaceC1406130maOLJL == null || (strLJIIJ = interfaceC1406130maOLJL.LJIIJ(iIntValue)) == null) {
                strLJIIJ = "unread";
            }
            eventMapBuilderNewBuilder.appendParam("circle_type", strLJIIJ);
            eventMapBuilderNewBuilder.appendParam("circle_source", c1852890yCy.LJFF);
            eventMapBuilderNewBuilder.appendParam("type", "circle");
            eventMapBuilderNewBuilder.appendParam("update_notice", C1407050mbs.LIZIZ.LJI() ? 1 : 0);
            C1853500yDx c1853500yDx = C1853500yDx.LIZIZ;
            eventMapBuilderNewBuilder.appendParam(c1853500yDx.getMobService().LIZ(str));
            InterfaceC1406130maO interfaceC1406130maOLJL2 = LJL();
            if (interfaceC1406130maOLJL2 != null) {
                C1760210vnU c1760210vnULJIILIIL = c1853500yDx.LJIILIIL(str);
                if (c1760210vnULJIILIIL != null && (num = c1760210vnULJIILIIL.LJ) != null) {
                    iIntValue2 = num.intValue();
                }
                strLJJJJJL = interfaceC1406130maOLJL2.LJJJJJL(iIntValue2);
            } else {
                strLJJJJJL = null;
            }
            eventMapBuilderNewBuilder.appendParam("moment_type", strLJJJJJL);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("story_circle_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.closefriends.vh.component.SkylightColorRingBuryComponent", "com.ss.android.ugc.aweme.closefriends.vh.component.SkylightColorRingBuryComponent", "mobColorRingCellShow", "(Lcom/ss/android/ugc/aweme/closefriends/vh/component/SkylightColorRingBuryState;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.service.vh.component.SkylightVHComponent
    /* renamed from: LJLI, reason: merged with bridge method [inline-methods] */
    public final void LJJZZIII(C1852890yCy state, UpdateStateFrom from) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(from, "from");
        super.LJJZZIII(state, from);
        if (!this.LJIIIIZZ || from != UpdateStateFrom.BIND) {
            return;
        }
        Integer num = state.LIZIZ;
        int value = SkylightVHModelType.TYPE_BUSINESS.getValue();
        if (num != null && num.intValue() == value) {
            if (!Intrinsics.areEqual(state.LIZJ, "fake_data_action")) {
                LJLIIIL(state);
                LIZJ(false);
                return;
            }
            return;
        }
        int value2 = SkylightVHModelType.TYPE_RECOMMEND.getValue();
        if (num == null || num.intValue() != value2) {
            return;
        }
        LJLIIIL(state);
    }
}
