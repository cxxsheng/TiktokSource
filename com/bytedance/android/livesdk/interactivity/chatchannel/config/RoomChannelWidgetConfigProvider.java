package com.bytedance.android.livesdk.interactivity.chatchannel.config;

import X.C1581680r9X;
import X.C1588480rKV;
import X.C1588990rLK;
import X.C1674706aM;
import X.InterfaceC1580850r8C;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1702406ep;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RoomChannelWidgetConfigProvider {
    public static final /* synthetic */ int LIZ = 0;

    public static final class PublicScreenSyncConfig implements InterfaceC1580850r8C {
        public C1588990rLK LIZ;
        public C1588480rKV LIZIZ;

        @Override // X.InterfaceC1580850r8C
        public final int LIZ() {
            C1588480rKV c1588480rKV = this.LIZIZ;
            if (c1588480rKV != null) {
                return c1588480rKV.LJIIIZ;
            }
            return C1581680r9X.LIZ.LIZ();
        }

        @Override // X.InterfaceC1580850r8C
        public final int LIZIZ() {
            C1588480rKV c1588480rKV = this.LIZIZ;
            if (c1588480rKV != null) {
                return c1588480rKV.LJIIJJI;
            }
            C1581680r9X c1581680r9X = C1581680r9X.LIZ;
            return R.drawable.__res_0x7f0864ee;
        }

        @Override // X.InterfaceC1580850r8C
        public final float LIZJ() {
            if (this.LIZIZ != null) {
                return r0.LJIIIIZZ;
            }
            return C1581680r9X.LIZ.LIZJ();
        }

        @Override // X.InterfaceC1580850r8C
        public final C1588990rLK LIZLLL() {
            C1588990rLK c1588990rLK = this.LIZ;
            if (c1588990rLK == null) {
                C1581680r9X c1581680r9X = C1581680r9X.LIZ;
                return C1581680r9X.LIZIZ;
            }
            return c1588990rLK;
        }

        @Override // X.InterfaceC1580850r8C
        public final int LJ() {
            C1588480rKV c1588480rKV = this.LIZIZ;
            if (c1588480rKV != null) {
                return c1588480rKV.LJIIJ;
            }
            return C1581680r9X.LIZ.LJ();
        }

        public PublicScreenSyncConfig(RoomContext roomContext) {
            InterfaceC1702406ep<InterfaceC1585630rFu> interfaceC1702406epQf;
            Intrinsics.checkNotNullParameter(roomContext, "roomContext");
            InterfaceC1583400rCJ interfaceC1583400rCJLIZJ = C1674706aM.LIZJ(roomContext);
            if (interfaceC1583400rCJLIZJ != null && (interfaceC1702406epQf = interfaceC1583400rCJLIZJ.Qf()) != null) {
                interfaceC1702406epQf.LIZ(new ALambdaS916S0100000_32(this, 539));
            }
        }
    }
}
