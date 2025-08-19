package X;

import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.ILikeMessage;
import com.bytedance.android.live.base.model.message.ISocialMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rNN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1590260rNN extends AbstractC1590530rNo {
    public final String LJIILLIIL = "low";
    public boolean LJIIZILJ;
    public IRoom LJIJ;
    public InterfaceC1578220r3x LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;

    @Override // X.AbstractC1590530rNo
    public final void LIZLLL() {
        this.LJIJ = null;
        this.LJIJI = null;
    }

    @Override // X.AbstractC1590530rNo
    public final void LJ() {
        super.LJ();
        this.LJIJJ = 0;
        this.LJIJJLI = 0;
        this.LJIL = 0;
    }

    public final boolean LJFF() {
        IRoom iRoom;
        IRoomAuthStatus roomAuthStatus;
        if (!this.LJIIZILJ || (iRoom = this.LJIJ) == null || (roomAuthStatus = iRoom.getRoomAuthStatus()) == null || !roomAuthStatus.isAnchorColdMessageTiled()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1590530rNo
    public final void LIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        T t2;
        ICommonMessageData baseMessage;
        super.LIZ(abstractC1587520rIx);
        if (!LJFF()) {
            return;
        }
        InterfaceC1578220r3x interfaceC1578220r3x = this.LJIJI;
        if ((interfaceC1578220r3x == null || ((C1589830rMg) interfaceC1578220r3x).LIZ()) && abstractC1587520rIx != null && (t2 = abstractC1587520rIx.LIZIZ) != 0 && (baseMessage = t2.getBaseMessage()) != null && baseMessage.getAnchorFoldTypeV2() == 3) {
            if (t2 instanceof ILikeMessage) {
                this.LJIJJ++;
                return;
            }
            if (!(t2 instanceof ISocialMessage)) {
                return;
            }
            ISocialMessage iSocialMessage = (ISocialMessage) t2;
            if (iSocialMessage.getAction() != 1 && iSocialMessage.getAction() != 2 && iSocialMessage.getAction() != 4 && iSocialMessage.getAction() != 5) {
                if (iSocialMessage.getAction() != 3) {
                    return;
                }
                this.LJIL++;
                return;
            }
            this.LJIJJLI++;
        }
    }

    @Override // X.AbstractC1590530rNo
    public final void LIZIZ(Map<String, String> statMap) {
        Intrinsics.checkNotNullParameter(statMap, "statMap");
        if (!LJFF()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJIILLIIL);
        sb.append("_like");
        statMap.put(StringBuilderCache.release(sb), String.valueOf(this.LJIJJ));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJIILLIIL);
        sb2.append("_follow");
        statMap.put(StringBuilderCache.release(sb2), String.valueOf(this.LJIJJLI));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.LJIILLIIL);
        sb3.append("_share");
        statMap.put(StringBuilderCache.release(sb3), String.valueOf(this.LJIL));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.LJIILLIIL);
        sb4.append("_all");
        statMap.put(StringBuilderCache.release(sb4), String.valueOf(this.LJIJJ + this.LJIJJLI + this.LJIL));
    }
}
