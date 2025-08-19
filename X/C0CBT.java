package X;

import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.livesdk.chatroom.model.ILeaveChannelResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceLinkReplyResult;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerKickOutContent;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerSysKickOutContent;

/* renamed from: X.0CBT, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CBT implements InterfaceC313370CAa {
    public final String LIZ;
    public final InterfaceC306970Bts LIZIZ;
    public final InterfaceC310410BzQ LIZJ;
    public final LinkApplyType LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final String LJI;
    public final Boolean LJII;
    public final Boolean LJIIIIZZ;
    public final Boolean LJIIIZ;
    public final IMicPosTagInfo LJIIJ;
    public final Boolean LJIIJJI;
    public final Long LJIIL;
    public final Long LJIILIIL;
    public final Long LJIILJJIL;
    public final Long LJIILL;
    public final Long LJIILLIIL;
    public final Long LJIIZILJ;
    public final Long LJIJ;
    public final String LJIJI;
    public final Integer LJIJJ;
    public final Integer LJIJJLI;
    public final Boolean LJIL;
    public final Boolean LJJ;
    public final Integer LJJI;
    public final String LJJIFFI;
    public final String LJJII;
    public ILinkMicMessageBridge LJJIII = null;
    public Long LJJIIJ = null;
    public Boolean LJJIIJZLJL = null;
    public final IAudienceLinkReplyResult LJJIIZ = null;
    public C313200C9j LJJIIZI = null;
    public ILinkerKickOutContent LJJIJ = null;
    public LinkerSysKickOutContent LJJIJIIJI = null;
    public ILeaveChannelResponse LJJIJIIJIL = null;

    @Override // X.InterfaceC313370CAa
    public final Integer LIZ() {
        return this.LJ;
    }

    @Override // X.InterfaceC313370CAa
    public final Boolean LIZIZ() {
        return this.LJIL;
    }

    @Override // X.InterfaceC313370CAa
    public final InterfaceC306970Bts LIZJ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC313370CAa
    public final Long LIZLLL() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC313370CAa
    public final Integer LJ() {
        return this.LJIJJ;
    }

    @Override // X.InterfaceC313370CAa
    public final Long LJFF() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC313370CAa
    public final Long LJI() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC313370CAa
    public final Long LJII() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC313370CAa
    public final InterfaceC310410BzQ LJIIIIZZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC313370CAa
    public final Boolean LJIIIZ() {
        return this.LJIIJJI;
    }

    @Override // X.InterfaceC313370CAa
    public final Long LJIIJ() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC313370CAa
    public final String LJJII() {
        return this.LIZ;
    }

    @Override // X.InterfaceC313370CAa
    public final Long LJJIJ() {
        return this.LJIIL;
    }

    @Override // X.InterfaceC313370CAa
    public final String getApplyReason() {
        return this.LJJII;
    }

    @Override // X.InterfaceC313370CAa
    public final Integer getApplySource() {
        return this.LJFF;
    }

    @Override // X.InterfaceC313370CAa
    public final LinkApplyType getApplyType() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC313370CAa
    public final String getInteractIdStr() {
        return this.LJIJI;
    }

    @Override // X.InterfaceC313370CAa
    public final Integer getLinkMode() {
        return this.LJIJJLI;
    }

    @Override // X.InterfaceC313370CAa
    public final IMicPosTagInfo getMicPosTagInfo() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC313370CAa
    public final Integer getTeamId() {
        return this.LJJI;
    }

    @Override // X.InterfaceC313370CAa
    public final Long getWatchDuration() {
        return this.LJIJ;
    }

    @Override // X.InterfaceC313370CAa
    public final Boolean isAnonymous() {
        return this.LJJ;
    }

    public C0CBT(String str, C306950Btq c306950Btq, C310360BzL c310360BzL, LinkApplyType linkApplyType, Integer num, Integer num2, String str2, Boolean bool, Boolean bool2, Boolean bool3, IMicPosTagInfo iMicPosTagInfo, Boolean bool4, Long l, Long l2, Long l3, Long l4, Long l5, Long l6, Long l7, String str3, Integer num3, Integer num4, Boolean bool5, Boolean bool6, Integer num5, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = c306950Btq;
        this.LIZJ = c310360BzL;
        this.LIZLLL = linkApplyType;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = str2;
        this.LJII = bool;
        this.LJIIIIZZ = bool2;
        this.LJIIIZ = bool3;
        this.LJIIJ = iMicPosTagInfo;
        this.LJIIJJI = bool4;
        this.LJIIL = l;
        this.LJIILIIL = l2;
        this.LJIILJJIL = l3;
        this.LJIILL = l4;
        this.LJIILLIIL = l5;
        this.LJIIZILJ = l6;
        this.LJIJ = l7;
        this.LJIJI = str3;
        this.LJIJJ = num3;
        this.LJIJJLI = num4;
        this.LJIL = bool5;
        this.LJJ = bool6;
        this.LJJI = num5;
        this.LJJIFFI = str4;
        this.LJJII = str5;
    }
}
