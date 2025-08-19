package X;

import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;

/* renamed from: X.16ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20893516ig {
    public final InterfaceC20901816k1 LIZ;

    public final InterfaceC20893416if LJ() {
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null) {
            return interfaceC20901816k1.LLLLLLZZ();
        }
        return null;
    }

    public final IMultiChannelInfo LJFF() {
        InterfaceC1162704Zy<IMultiChannelInfo> multiChannelInfo;
        InterfaceC20893416if interfaceC20893416ifLJ = LJ();
        if (interfaceC20893416ifLJ != null && (multiChannelInfo = interfaceC20893416ifLJ.getMultiChannelInfo()) != null) {
            return multiChannelInfo.getValue();
        }
        return null;
    }

    public final long LIZ() {
        C20903816kL c20903816kLN;
        InterfaceC1162204Zt<Long> channelId;
        if (C21000816zz.LIZ.LIZLLL()) {
            InterfaceC20893416if interfaceC20893416ifLJ = LJ();
            if (interfaceC20893416ifLJ != null && (channelId = interfaceC20893416ifLJ.getChannelId()) != null) {
                return channelId.getValue().longValue();
            }
            return 0L;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            return c20903816kLN.LIZJ();
        }
        return 0L;
    }

    public final int LIZIZ() {
        C20903816kL c20903816kLN;
        InterfaceC1162204Zt<Integer> inviteType;
        if (C21000816zz.LIZ.LIZLLL()) {
            InterfaceC20893416if interfaceC20893416ifLJ = LJ();
            if (interfaceC20893416ifLJ != null && (inviteType = interfaceC20893416ifLJ.getInviteType()) != null) {
                return inviteType.getValue().intValue();
            }
            return 0;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 != null && (c20903816kLN = interfaceC20901816k1.N()) != null) {
            return c20903816kLN.LJFF();
        }
        return 0;
    }

    public final String LIZJ() {
        C20903816kL c20903816kLN;
        InterfaceC1162204Zt<String> linkerId;
        if (C21000816zz.LIZ.LIZLLL()) {
            InterfaceC20893416if interfaceC20893416ifLJ = LJ();
            if (interfaceC20893416ifLJ == null || (linkerId = interfaceC20893416ifLJ.getLinkerId()) == null) {
                return null;
            }
            return linkerId.getValue();
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 == null || (c20903816kLN = interfaceC20901816k1.N()) == null) {
            return null;
        }
        return c20903816kLN.LJ();
    }

    public final int LIZLLL() {
        InterfaceC1162704Zy<? extends C20906116ki> interfaceC1162704ZyLJLLLL;
        C20906116ki value;
        Integer numValueOf;
        InterfaceC1162204Zt<Integer> matchType;
        if (C21000816zz.LIZ.LIZLLL()) {
            InterfaceC20893416if interfaceC20893416ifLJ = LJ();
            if (interfaceC20893416ifLJ != null && (matchType = interfaceC20893416ifLJ.getMatchType()) != null) {
                numValueOf = matchType.getValue();
            } else {
                return 0;
            }
        } else {
            InterfaceC20893416if interfaceC20893416ifLJ2 = LJ();
            if (interfaceC20893416ifLJ2 != null && (interfaceC1162704ZyLJLLLL = interfaceC20893416ifLJ2.LJLLLL()) != null && (value = interfaceC1162704ZyLJLLLL.getValue()) != null) {
                numValueOf = Integer.valueOf(value.LIZJ);
            } else {
                return 0;
            }
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    public C20893516ig(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }
}
