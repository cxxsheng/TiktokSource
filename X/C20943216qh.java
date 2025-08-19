package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.IRoomLinkerContent;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdk.link.model.bridge.IUserVersionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20943216qh implements InterfaceC20944516qu {
    public long LIZIZ;
    public int LIZJ;
    public String LIZLLL;
    public IMultiChannelInfo LJ;
    public String LJFF;
    public int LJI;
    public String LJIIIZ;
    public IRoom LJIIJ;
    public boolean LJIIJJI;
    public int LJIILIIL;
    public IBaseUser LJIILJJIL;
    public IRoom LJIILL;
    public String LJIILLIIL;
    public IUserVersionInfo LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public Map<Long, ? extends IRoomLinkerContent> LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public int LJJIFFI;
    public List<String> LJJIII;
    public int LJJIIJ;
    public IVoteSetting LJJIIJZLJL;
    public String LJJIIZ;
    public boolean LJJIIZI;
    public boolean LJJIJ;
    public boolean LJJIJIIJIL;
    public C20916416mN LJJIJIL;
    public boolean LJJIJL;
    public IBattleConfigSetting LJJIL;
    public String LIZ = "";
    public String LJII = "";
    public String LJIIIIZZ = "";
    public boolean LJIIL = true;
    public String LJIJI = "";
    public String LJJII = "";
    public final ArrayList<IBattleRivalTag> LJJIJIIJI = new ArrayList<>();
    public boolean LJJIJLIJ = true;
    public String LJJIZ = "";
    public int LJJJ = BizType.None.ordinal();
    public String LJJJI = "";

    @Override // X.InterfaceC20944516qu
    public final boolean V3() {
        return false;
    }

    @Override // X.InterfaceC20944516qu
    public final IVoteSetting Cb() {
        return this.LJJIIJZLJL;
    }

    @Override // X.InterfaceC20944516qu
    public final IRoom K9() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC20944516qu
    public final String LIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC20944516qu
    public final String LJJJJZ() {
        return this.LJIILLIIL;
    }

    @Override // X.InterfaceC20944516qu
    public final String LLLFF() {
        return this.LJFF;
    }

    @Override // X.InterfaceC20944516qu
    public final IBaseUser R3() {
        return this.LJIILJJIL;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean S3() {
        return this.LJIJJ;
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
    public final String W3() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean X3() {
        return this.LJIJJLI;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean Y3() {
        return this.LJJIJLIJ;
    }

    @Override // X.InterfaceC20944516qu
    public final int Z2() {
        return this.LJJIIJ;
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
        return this.LJJIII;
    }

    @Override // X.InterfaceC20944516qu
    public final long getChannelID() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC20944516qu
    public final int getDuration() {
        return this.LJJIFFI;
    }

    @Override // X.InterfaceC20944516qu
    public final String getGameAppId() {
        return this.LJJIIZ;
    }

    @Override // X.InterfaceC20944516qu
    public final int getInviteType() {
        return this.LJI;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean getInviteeWithAudience() {
        return this.LJJI;
    }

    @Override // X.InterfaceC20944516qu
    public final boolean getInviterWithAudience() {
        return this.LJJ;
    }

    @Override // X.InterfaceC20944516qu
    public final Map<Long, IRoomLinkerContent> getLinkerContentMap() {
        return this.LJIL;
    }

    @Override // X.InterfaceC20944516qu
    public final int getMatchType() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC20944516qu
    public final String getRtcInfo() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC20944516qu
    public final String getTheme() {
        return this.LJJII;
    }

    public final C20941616qR LJ() {
        C20941616qR c20941616qR = new C20941616qR(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snapshot: ");
        sb.append(c20941616qR);
        C21223317um.LIZJ(4, "MultiLinkLaunchParameters", StringBuilderCache.release(sb), null);
        return c20941616qR;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r3) {
        /*
            r2 = this;
            r2.LJI = r3
            r0 = 1
            if (r3 == r0) goto L20
            r0 = 2
            if (r3 == r0) goto L1d
            r0 = 101(0x65, float:1.42E-43)
            if (r3 == r0) goto L20
            r0 = 102(0x66, float:1.43E-43)
            if (r3 == r0) goto L1d
            r0 = 0
            java.lang.String r1 = com.bytedance.android.live.link.constants.UserListInviteType.LIZ(r3, r0)
        L15:
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LJII = r1
            return
        L1d:
            java.lang.String r1 = "recommend"
            goto L15
        L20:
            java.lang.String r1 = "mutual_follow"
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20943216qh.LIZLLL(int):void");
    }

    public final void LIZJ(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZIZ = 0L;
        this.LIZJ = 0;
        this.LIZLLL = null;
        this.LJ = null;
        LIZLLL(0);
        this.LJII = "";
        this.LJFF = null;
        this.LJIIIIZZ = "";
        this.LJIIIZ = null;
        this.LJJIL = null;
        this.LJJIZ = "";
        this.LIZJ = 0;
        LIZLLL(0);
        this.LJJIFFI = 0;
        this.LJJII = "";
        this.LJIJ = false;
        this.LJIJI = "";
        this.LJIILLIIL = null;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJJIJIL = null;
        this.LJJIJL = false;
        this.LJJIIZI = false;
        this.LJJIIZ = null;
        this.LJJI = false;
        this.LJJ = false;
        this.LJIL = null;
        this.LJJIJIIJI.clear();
        this.LJJIJ = false;
        this.LJJIJIIJIL = false;
        this.LJJIJLIJ = true;
        this.LJJIII = null;
        this.LJJIIJ = 0;
        this.LJJIIJZLJL = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiLinkLaunchParameters.Record reset from ");
        sb.append(source);
        C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
    }

    public final void LIZIZ(ILinkReplyResult replyResult, C20941516qQ replyParams) {
        String strValueOf;
        Map<Long, String> channelMap;
        Map map;
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        Intrinsics.checkNotNullParameter(replyParams, "replyParams");
        String linkMicIdStr = replyResult.getLinkMicIdStr();
        if (linkMicIdStr != null && linkMicIdStr.length() != 0) {
            strValueOf = replyResult.getLinkMicIdStr();
            strValueOf.toString();
        } else {
            strValueOf = String.valueOf(replyResult.getLinkMicId());
        }
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        this.LJIIIIZZ = strValueOf;
        this.LJIIIZ = replyResult.getRtcExtInfo();
        this.LJJJI = replyResult.getEventTrackingInfo();
        IMultiChannelInfo iMultiChannelInfoLIZJ = C267520ATr.LIZJ(replyResult);
        Map<Long, ? extends IRoomLinkerContent> map2 = null;
        if (iMultiChannelInfoLIZJ != null) {
            if (iMultiChannelInfoLIZJ.getUseMultiChannel() && (channelMap = iMultiChannelInfoLIZJ.getChannelMap()) != null && (map = MapsKt__MapsKt.toMap(channelMap)) != null && (!map.isEmpty())) {
                this.LJ = C267520ATr.LIZJ(replyResult);
            }
            if (Intrinsics.areEqual(replyParams.LJIIIZ, this.LIZLLL)) {
                this.LIZLLL = null;
            }
        }
        this.LJIIZILJ = replyResult.getInviterVersionInfo();
        Map<Long, IRoomLinkerContent> mapLIZ = C267520ATr.LIZ(replyResult);
        if (mapLIZ != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ.size()));
            Iterator<T> it = mapLIZ.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                linkedHashMap.put(Long.valueOf(((Number) entry.getKey()).longValue()), entry.getValue());
            }
            map2 = MapsKt__MapsKt.toMap(linkedHashMap);
        }
        this.LJIL = map2;
        this.LJJIJLIJ = false;
    }
}
