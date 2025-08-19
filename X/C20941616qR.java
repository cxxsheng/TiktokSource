package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.IRoomLinkerContent;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20941616qR implements InterfaceC20944516qu {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final IMultiChannelInfo LJFF;
    public final String LJI;
    public final IRoom LJII;
    public final int LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final int LJIIL;
    public final IBaseUser LJIILIIL;
    public final IRoom LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final IUserVersionInfo LJIIZILJ;
    public final String LJIJ;
    public final boolean LJIJI;
    public final String LJIJJ;
    public final boolean LJIJJLI;
    public final Map<Long, IRoomLinkerContent> LJIL;
    public final boolean LJJ;
    public final boolean LJJI;
    public final boolean LJJIFFI;
    public final int LJJII;
    public final String LJJIII;
    public final List<String> LJJIIJ;
    public final int LJJIIJZLJL;
    public final IVoteSetting LJJIIZ;
    public final String LJJIIZI;
    public final boolean LJJIJ;
    public final ArrayList<IBattleRivalTag> LJJIJIIJI;
    public final boolean LJJIJIIJIL;
    public final C20916416mN LJJIJIL;
    public final boolean LJJIJL;
    public final boolean LJJIJLIJ;
    public final IBattleConfigSetting LJJIL;
    public final String LJJIZ;
    public final String LJJJ;

    public C20941616qR() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20941616qR)) {
            return false;
        }
        C20941616qR c20941616qR = (C20941616qR) obj;
        return this.LIZ == c20941616qR.LIZ && this.LIZIZ == c20941616qR.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20941616qR.LIZJ) && this.LIZLLL == c20941616qR.LIZLLL && Intrinsics.areEqual(this.LJ, c20941616qR.LJ) && Intrinsics.areEqual(this.LJFF, c20941616qR.LJFF) && Intrinsics.areEqual(this.LJI, c20941616qR.LJI) && Intrinsics.areEqual(this.LJII, c20941616qR.LJII) && this.LJIIIIZZ == c20941616qR.LJIIIIZZ && this.LJIIIZ == c20941616qR.LJIIIZ && this.LJIIJ == c20941616qR.LJIIJ && this.LJIIJJI == c20941616qR.LJIIJJI && this.LJIIL == c20941616qR.LJIIL && Intrinsics.areEqual(this.LJIILIIL, c20941616qR.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c20941616qR.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c20941616qR.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c20941616qR.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c20941616qR.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c20941616qR.LJIJ) && this.LJIJI == c20941616qR.LJIJI && Intrinsics.areEqual(this.LJIJJ, c20941616qR.LJIJJ) && this.LJIJJLI == c20941616qR.LJIJJLI && Intrinsics.areEqual(this.LJIL, c20941616qR.LJIL) && this.LJJ == c20941616qR.LJJ && this.LJJI == c20941616qR.LJJI && this.LJJIFFI == c20941616qR.LJJIFFI && this.LJJII == c20941616qR.LJJII && Intrinsics.areEqual(this.LJJIII, c20941616qR.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, c20941616qR.LJJIIJ) && this.LJJIIJZLJL == c20941616qR.LJJIIJZLJL && Intrinsics.areEqual(this.LJJIIZ, c20941616qR.LJJIIZ) && Intrinsics.areEqual(this.LJJIIZI, c20941616qR.LJJIIZI) && this.LJJIJ == c20941616qR.LJJIJ && Intrinsics.areEqual(this.LJJIJIIJI, c20941616qR.LJJIJIIJI) && this.LJJIJIIJIL == c20941616qR.LJJIJIIJIL && Intrinsics.areEqual(this.LJJIJIL, c20941616qR.LJJIJIL) && this.LJJIJL == c20941616qR.LJJIJL && this.LJJIJLIJ == c20941616qR.LJJIJLIJ && Intrinsics.areEqual(this.LJJIL, c20941616qR.LJJIL) && Intrinsics.areEqual(this.LJJIZ, c20941616qR.LJJIZ) && Intrinsics.areEqual(this.LJJJ, c20941616qR.LJJJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int iHashCode = ((((((((((int) (j ^ (j >>> 32))) * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ.hashCode()) * 31;
        IMultiChannelInfo iMultiChannelInfo = this.LJFF;
        int iHashCode2 = (iHashCode + (iMultiChannelInfo == null ? 0 : iMultiChannelInfo.hashCode())) * 31;
        String str = this.LJI;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        IRoom iRoom = this.LJII;
        int iHashCode4 = (((((((((((iHashCode3 + (iRoom == null ? 0 : iRoom.hashCode())) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + this.LJIIL) * 31;
        IBaseUser iBaseUser = this.LJIILIIL;
        int iHashCode5 = (iHashCode4 + (iBaseUser == null ? 0 : iBaseUser.hashCode())) * 31;
        IRoom iRoom2 = this.LJIILJJIL;
        int iHashCode6 = (iHashCode5 + (iRoom2 == null ? 0 : iRoom2.hashCode())) * 31;
        String str2 = this.LJIILL;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILLIIL;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        IUserVersionInfo iUserVersionInfo = this.LJIIZILJ;
        int iHashCode9 = (iHashCode8 + (iUserVersionInfo == null ? 0 : iUserVersionInfo.hashCode())) * 31;
        String str4 = this.LJIJ;
        int iHashCode10 = (((((((iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + this.LJIJJ.hashCode()) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31;
        Map<Long, IRoomLinkerContent> map = this.LJIL;
        int iHashCode11 = (((((((((((iHashCode10 + (map == null ? 0 : map.hashCode())) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + (this.LJJI ? 1231 : 1237)) * 31) + (this.LJJIFFI ? 1231 : 1237)) * 31) + this.LJJII) * 31) + this.LJJIII.hashCode()) * 31;
        List<String> list = this.LJJIIJ;
        int iHashCode12 = (((iHashCode11 + (list == null ? 0 : list.hashCode())) * 31) + this.LJJIIJZLJL) * 31;
        IVoteSetting iVoteSetting = this.LJJIIZ;
        int iHashCode13 = (iHashCode12 + (iVoteSetting == null ? 0 : iVoteSetting.hashCode())) * 31;
        String str5 = this.LJJIIZI;
        int iHashCode14 = (((((((iHashCode13 + (str5 == null ? 0 : str5.hashCode())) * 31) + (this.LJJIJ ? 1231 : 1237)) * 31) + this.LJJIJIIJI.hashCode()) * 31) + (this.LJJIJIIJIL ? 1231 : 1237)) * 31;
        C20916416mN c20916416mN = this.LJJIJIL;
        int iHashCode15 = (((((iHashCode14 + (c20916416mN == null ? 0 : c20916416mN.hashCode())) * 31) + (this.LJJIJL ? 1231 : 1237)) * 31) + (this.LJJIJLIJ ? 1231 : 1237)) * 31;
        IBattleConfigSetting iBattleConfigSetting = this.LJJIL;
        int iHashCode16 = (((iHashCode15 + (iBattleConfigSetting == null ? 0 : iBattleConfigSetting.hashCode())) * 31) + this.LJJIZ.hashCode()) * 31;
        String str6 = this.LJJJ;
        return iHashCode16 + (str6 != null ? str6.hashCode() : 0);
    }

    @Override // X.InterfaceC20944516qu
    public final IVoteSetting Cb() {
        return this.LJJIIZ;
    }

    @Override // X.InterfaceC20944516qu
    public final IRoom K9() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC20944516qu
    public final String LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC20944516qu
    public final String LJJJJZ() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC20944516qu
    public final String LLLFF() {
        return this.LJIJ;
    }

    @Override // X.InterfaceC20944516qu
    public final IBaseUser R3() {
        return this.LJIILIIL;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean S3() {
        return this.LJIJJLI;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean T3() {
        return this.LJJIJIIJIL;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean U3() {
        return this.LJJIJL;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean V3() {
        return this.LJIIJ;
    }

    @Override // X.InterfaceC20944516qu
    public final String W3() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean X3() {
        return this.LJJ;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean Y3() {
        return this.LJJIJLIJ;
    }

    @Override // X.InterfaceC20944516qu
    public final int Z2() {
        return this.LJJIIJZLJL;
    }

    @Override // X.InterfaceC20944516qu
    public final IUserVersionInfo Z3() {
        return this.LJIIZILJ;
    }

    @Override // X.InterfaceC20944516qu
    public final C20916416mN a4() {
        return this.LJJIJIL;
    }

    @Override // X.InterfaceC20944516qu
    public final ArrayList<IBattleRivalTag> b4() {
        return this.LJJIJIIJI;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean c4() {
        return this.LJJIJ;
    }

    @Override // X.InterfaceC20944516qu
    public final IBattleConfigSetting getBattleConfigSetting() {
        return this.LJJIL;
    }

    @Override // X.InterfaceC20944516qu
    public final List<String> getCannotPkAnchorIds() {
        return this.LJJIIJ;
    }

    @Override // X.InterfaceC20944516qu
    public final long getChannelID() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20944516qu
    public final int getDuration() {
        return this.LJJII;
    }

    @Override // X.InterfaceC20944516qu
    public final String getGameAppId() {
        return this.LJJIIZI;
    }

    @Override // X.InterfaceC20944516qu
    public final int getInviteType() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean getInviteeWithAudience() {
        return this.LJJIFFI;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean getInviterWithAudience() {
        return this.LJJI;
    }

    @Override // X.InterfaceC20944516qu
    public final Map<Long, IRoomLinkerContent> getLinkerContentMap() {
        return this.LJIL;
    }

    @Override // X.InterfaceC20944516qu
    public final int getMatchType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC20944516qu
    public final String getRtcInfo() {
        return this.LJI;
    }

    @Override // X.InterfaceC20944516qu
    public final String getTheme() {
        return this.LJJIII;
    }

    public final int LIZIZ() {
        if (!C20864816e3.LIZ()) {
            return 7;
        }
        if (this.LJIIIIZZ != BizType.PK.ordinal() && this.LJIIIIZZ != BizType.OpenGame.ordinal()) {
            return 7;
        }
        return 1;
    }

    public final String toString() {
        return "MultiLinkLaunchParameters(channelID=" + this.LIZ + ", matchType=" + this.LIZIZ + ", linkerID='" + this.LIZJ + "', inviteType=" + this.LIZLLL + ", inviteeList='" + this.LJ + "', multiChannelInfo=" + this.LJFF + ", rtcInfo=" + this.LJI + ", room=" + this.LJII + ", toBizType=" + this.LJIIIIZZ + ", supportMultiInvite=" + this.LJIIIZ + ", linkFromPkMultiInvite=" + this.LJIIJ + ", isFirstInvite=" + this.LJIIJJI + ", inviteMaxNum=" + this.LJIIL + ", guestUser=" + this.LJIILIIL + ", guestRoom=" + this.LJIILJJIL + ", guestUserId=" + this.LJIILL + ", guestLinkerID=" + this.LJIILLIIL + ", guestUserVersion=" + this.LJIIZILJ + ", inviteeID=" + this.LJIJ + ", isActivityPk=" + this.LJIJI + ", activityName='" + this.LJIJJ + "', isStarter=" + this.LJIJJLI + ", linkerContentMap=" + this.LJIL + ", mySelfHasAudience=" + this.LJJ + ", inviterWithAudience=" + this.LJJI + ", inviteeWithAudience=" + this.LJJIFFI + ", duration=" + this.LJJII + ", theme='" + this.LJJIII + "', cannotPkAnchorIds=" + this.LJJIIJ + ", peakSwitchPlayMode=" + this.LJJIIJZLJL + ", peakVoteSetting=" + this.LJJIIZ + ", gameAppId=" + this.LJJIIZI + ", isRandomReMatch=" + this.LJJIJ + ", pkBattleRivalTags=" + this.LJJIJIIJI + ", isInviteVote=" + this.LJJIJIIJIL + ", voteOpenData=" + this.LJJIJIL + ", isBreakThrough=" + this.LJJIJL + ", isRealOrganizer=" + this.LJJIJLIJ + ", battleConfigSetting=" + this.LJJIL + ", battleAttachedInfo='" + this.LJJIZ + "', classicScene=" + LIZIZ() + ')';
    }

    public C20941616qR(C20943216qh c20943216qh) {
        long j = c20943216qh.LIZIZ;
        int i = c20943216qh.LIZJ;
        String linkerID = c20943216qh.LJIIIIZZ;
        int i2 = c20943216qh.LJI;
        String inviteeList = c20943216qh.LJII;
        IMultiChannelInfo iMultiChannelInfo = c20943216qh.LJ;
        String str = c20943216qh.LJIIIZ;
        IRoom iRoom = c20943216qh.LJIIJ;
        int i3 = c20943216qh.LJJJ;
        boolean z = c20943216qh.LJIIJJI;
        boolean z2 = c20943216qh.LJIIL;
        int i4 = c20943216qh.LJIILIIL;
        IBaseUser iBaseUser = c20943216qh.LJIILJJIL;
        IRoom iRoom2 = c20943216qh.LJIILL;
        String str2 = c20943216qh.LJIILLIIL;
        String str3 = c20943216qh.LIZ;
        IUserVersionInfo iUserVersionInfo = c20943216qh.LJIIZILJ;
        String str4 = c20943216qh.LJFF;
        boolean z3 = c20943216qh.LJIJ;
        String activityName = c20943216qh.LJIJI;
        boolean z4 = c20943216qh.LJIJJ;
        Map map = c20943216qh.LJIL;
        boolean z5 = c20943216qh.LJIJJLI;
        boolean z6 = c20943216qh.LJJ;
        boolean z7 = c20943216qh.LJJI;
        int i5 = c20943216qh.LJJIFFI;
        String theme = c20943216qh.LJJII;
        List<String> list = c20943216qh.LJJIII;
        int i6 = c20943216qh.LJJIIJ;
        IVoteSetting iVoteSetting = c20943216qh.LJJIIJZLJL;
        String str5 = c20943216qh.LJJIIZ;
        boolean z8 = c20943216qh.LJJIJ;
        ArrayList<IBattleRivalTag> pkBattleRivalTags = c20943216qh.LJJIJIIJI;
        boolean z9 = c20943216qh.LJJIJIIJIL;
        C20916416mN c20916416mN = c20943216qh.LJJIJIL;
        boolean z10 = c20943216qh.LJJIJL;
        boolean z11 = c20943216qh.LJJIJLIJ;
        IBattleConfigSetting iBattleConfigSetting = c20943216qh.LJJIL;
        String battleAttachedInfo = c20943216qh.LJJIZ;
        String str6 = c20943216qh.LJJJI;
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(pkBattleRivalTags, "pkBattleRivalTags");
        Intrinsics.checkNotNullParameter(battleAttachedInfo, "battleAttachedInfo");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = linkerID;
        this.LIZLLL = i2;
        this.LJ = inviteeList;
        this.LJFF = iMultiChannelInfo;
        this.LJI = str;
        this.LJII = iRoom;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = z;
        this.LJIIJ = false;
        this.LJIIJJI = z2;
        this.LJIIL = i4;
        this.LJIILIIL = iBaseUser;
        this.LJIILJJIL = iRoom2;
        this.LJIILL = str2;
        this.LJIILLIIL = str3;
        this.LJIIZILJ = iUserVersionInfo;
        this.LJIJ = str4;
        this.LJIJI = z3;
        this.LJIJJ = activityName;
        this.LJIJJLI = z4;
        this.LJIL = map;
        this.LJJ = z5;
        this.LJJI = z6;
        this.LJJIFFI = z7;
        this.LJJII = i5;
        this.LJJIII = theme;
        this.LJJIIJ = list;
        this.LJJIIJZLJL = i6;
        this.LJJIIZ = iVoteSetting;
        this.LJJIIZI = str5;
        this.LJJIJ = z8;
        this.LJJIJIIJI = pkBattleRivalTags;
        this.LJJIJIIJIL = z9;
        this.LJJIJIL = c20916416mN;
        this.LJJIJL = z10;
        this.LJJIJLIJ = z11;
        this.LJJIL = iBattleConfigSetting;
        this.LJJIZ = battleAttachedInfo;
        this.LJJJ = str6;
    }
}
