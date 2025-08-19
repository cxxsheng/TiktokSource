package com.bytedance.android.livesdk.dislike.preload.loader;

import X.AbstractC1891307Me;
import X.C07MS;
import X.C1781606rb;
import X.InterfaceC1892007Ml;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.room.api.follow.FollowUtil;
import com.bytedance.android.livesdk.utils.LivePanelsOptUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LPPanelOriginDataLoader extends AbstractC1891307Me {
    public final String LIZLLL;
    public boolean LJ;
    public Boolean LJFF;
    public List<C07MS> LJI;

    @Override // X.AbstractC1891307Me
    public final List<C07MS> LIZLLL() {
        LJFF();
        return this.LJI;
    }

    public final void LJFF() {
        IBaseUser owner = null;
        if (C1781606rb.LIZ.getValue().booleanValue()) {
            IRoom iRoom = this.LIZJ;
            if (iRoom != null) {
                owner = iRoom.getOwner();
            }
            FollowUtil.LIZJ(owner, "DislikeOptionsBottomDialog-onViewCreated-2", this.LIZJ, true, new ALambdaS887S0100000_3(this, 760));
            return;
        }
        LJI(LJ(this.LJ, null));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LPPanelOriginDataLoader(InterfaceC1892007Ml session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZLLL = "LPPanelOriginDataLoader";
        this.LJI = new ArrayList();
    }

    public final void LJI(List<C07MS> list) {
        if (list.size() == this.LJI.size()) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (this.LJI.get(i).LIZ((C07MS) obj)) {
                    i = i2;
                }
            }
            return;
        }
        this.LJI = list;
        LivePanelsOptUtil.LIZJ("更新长按面板数据");
        this.LIZ.LJJJIL();
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r3 == null) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C07MS> LJ(boolean r7, java.lang.Boolean r8) {
        /*
            r6 = this;
            boolean r0 = X.C1892407Mp.LIZIZ()
            r3 = 0
            if (r0 == 0) goto L4a
            java.lang.String r1 = r6.LIZLLL
            java.lang.String r0 = "button area has two lines"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            X.07Ml r0 = r6.LIZ
            com.bytedance.android.livesdk.dislike.ActionsManager r0 = r0.LIZIZ()
            if (r0 == 0) goto L1a
            java.util.List r3 = r0.LJJ(r8)
        L1a:
            X.04YG r5 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            com.bytedance.ies.sdk.widgets.DataCenter r4 = r6.LIZIZ
            r1 = 0
            r0 = 2
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r5, r4, r1, r0)
            if (r0 == 0) goto L42
            X.04Zy r0 = r0.Il1()
            if (r0 == 0) goto L42
            java.lang.Object r2 = r0.getValue()
            X.078C r2 = (X.C078C) r2
            if (r2 == 0) goto L42
            if (r3 == 0) goto L44
            kotlin.jvm.internal.ALambdaS887S0100000_3 r1 = new kotlin.jvm.internal.ALambdaS887S0100000_3
            r0 = 759(0x2f7, float:1.064E-42)
            r1.<init>(r2, r0)
            kotlin.collections.CollectionsKt.removeAll(r3, r1)
        L41:
            return r3
        L42:
            if (r3 != 0) goto L41
        L44:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            return r3
        L4a:
            boolean r0 = X.C1892407Mp.LIZJ()
            if (r0 == 0) goto L64
            java.lang.String r1 = r6.LIZLLL
            java.lang.String r0 = "one line with patch"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            X.07Ml r0 = r6.LIZ
            com.bytedance.android.livesdk.dislike.ActionsManager r0 = r0.LIZIZ()
            if (r0 == 0) goto L1a
            java.util.List r3 = r0.LJIL(r8)
            goto L1a
        L64:
            java.lang.String r1 = r6.LIZLLL
            java.lang.String r0 = "keep current state"
            com.bytedance.android.live.core.log.ALogger.i(r1, r0)
            X.07Ml r0 = r6.LIZ
            com.bytedance.android.livesdk.dislike.ActionsManager r0 = r0.LIZIZ()
            if (r0 == 0) goto L1a
            java.util.List r3 = r0.LJIILIIL(r8, r7)
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.dislike.preload.loader.LPPanelOriginDataLoader.LJ(boolean, java.lang.Boolean):java.util.List");
    }
}
