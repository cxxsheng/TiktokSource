package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07QY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07QY implements InterfaceC1622890sE0 {
    public final DataCenter LIZ;
    public final long LIZIZ;
    public final RoomContext LIZJ;
    public final InterfaceC1162204Zt<Boolean> LIZLLL;
    public final InterfaceC1702406ep<ViewModel> LJ;
    public final InterfaceC1702406ep<List<C1888507Lc>> LJFF;
    public final InterfaceC1702406ep<List<C1888507Lc>> LJI;

    @Override // X.InterfaceC1622890sE0
    public final InterfaceC1702406ep<List<C1888507Lc>> LIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1622890sE0
    public final InterfaceC1702406ep<List<C1888507Lc>> LIZJ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1622890sE0
    public final InterfaceC1162204Zt<Boolean> LIZLLL() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1622890sE0
    public final InterfaceC1702406ep<ViewModel> LJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC1622890sE0
    public final InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> LIZIZ() {
        RoomContext roomContextLIZ = this.LIZJ;
        if (roomContextLIZ == null) {
            C04YG c04yg = RoomContext.R9;
            DataCenter dataCenter = this.LIZ;
            long j = this.LIZIZ;
            c04yg.getClass();
            roomContextLIZ = C04YG.LIZ(j, dataCenter);
            if (roomContextLIZ == null) {
                return null;
            }
        }
        return roomContextLIZ.bn1();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C07QY(C1627510sLS dataContext) {
        this(0L, null);
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        this.LIZJ = (RoomContext) dataContext;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050 A[PHI: r0
      0x0050: PHI (r0v13 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v12 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v15 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:19:0x0043, B:21:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0057 A[PHI: r0
      0x0057: PHI (r0v9 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v8 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v17 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:14:0x0031, B:16:0x003c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[PHI: r0
      0x005c: PHI (r0v5 com.bytedance.android.livesdk.chatroom.RoomContext) = (r0v4 com.bytedance.android.livesdk.chatroom.RoomContext), (r0v20 com.bytedance.android.livesdk.chatroom.RoomContext) binds: [B:9:0x001f, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C07QY(long r3, com.bytedance.ies.sdk.widgets.DataCenter r5) {
        /*
            r2 = this;
            r2.<init>()
            r2.LIZ = r5
            r2.LIZIZ = r3
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r2.LIZJ
            if (r0 != 0) goto L14
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r3, r5)
        L14:
            r1 = 0
            if (r0 == 0) goto L61
            X.04Zt r0 = r0.Dl1()
        L1b:
            r2.LIZLLL = r0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r2.LIZJ
            if (r0 != 0) goto L5c
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r3, r5)
            if (r0 != 0) goto L5c
            r0 = r1
        L2d:
            r2.LJ = r0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r2.LIZJ
            if (r0 != 0) goto L57
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r3, r5)
            if (r0 != 0) goto L57
            r0 = r1
        L3f:
            r2.LJFF = r0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r2.LIZJ
            if (r0 != 0) goto L50
            X.04YG r0 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r0.getClass()
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZ(r3, r5)
            if (r0 == 0) goto L54
        L50:
            X.06ep r1 = r0.ql1()
        L54:
            r2.LJI = r1
            return
        L57:
            X.06ep r0 = r0.ul1()
            goto L3f
        L5c:
            X.06ep r0 = r0.cn1()
            goto L2d
        L61:
            r0 = r1
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07QY.<init>(long, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }
}
