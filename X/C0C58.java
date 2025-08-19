package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkMatchType;
import com.bytedance.android.live.liveinteract.plantform.model.IMCUContent;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.livesdk.link.model.ILinkerResumeAudienceContent;
import com.bytedance.android.livesdk.link.model.bridge.IMultiLiveCoreInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IMultiRtcInfoBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.message.linker.IAnchorLinkmicInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0C58, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C58 extends C07WK<Boolean> implements C0C9E {
    public static C0C58 LJJJJ;
    public int LIZLLL;
    public String LJ;
    public String LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public String LJIIJ;
    public C2566809ux LJIIJJI;
    public String LJIIL;
    public IMultiRtcInfoBridge LJIILIIL;
    public Map<Long, ? extends IRoomLinkerContentBridge> LJIILJJIL;
    public Map.Entry<Long, ? extends IRoomLinkerContentBridge> LJIILL;
    public IRoomLinkerContentBridge LJIILLIIL;
    public IMultiLiveCoreInfoBridge LJIIZILJ;
    public IMCUContent LJIJ;
    public final HashMap<String, Long> LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public IAnchorLinkmicInfo LJJII;
    public int LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIJZLJL;
    public boolean LJJIIZ;
    public String LJJIJ;
    public Boolean LJJIJIIJIL;
    public int LJJIJIL;
    public int LJJIJL;
    public LinkMatchType LJJIJLIJ;
    public String LJJIL;
    public boolean LJJIZ;
    public ILinkerResumeAudienceContent LJJJ;
    public IWaitingListUser LJJJI;
    public long LJJJIL;
    public String LJJIFFI = "";
    public String LJJIIZI = "";
    public String LJJIJIIJI = "";

    @Override // X.C0C9E
    public final String LIZ() {
        return this.LJ;
    }

    @Override // X.C0C9E
    public final String getInteractId() {
        return this.LJFF;
    }

    @Override // X.C0C9E
    public final String getRtcInfo() {
        return this.LJIIJ;
    }

    @Override // X.C0C9E
    public final int getScene() {
        return this.LJJIII;
    }

    public static C0C58 LJIIL() {
        if (LJJJJ == null) {
            LJJJJ = new C0C58();
        }
        return LJJJJ;
    }

    public final String LJIIJ() {
        IAnchorLinkmicInfo iAnchorLinkmicInfo = this.LJJII;
        if (iAnchorLinkmicInfo != null && iAnchorLinkmicInfo.isUseBackup()) {
            return this.LJJII.getLinkmicIdStr();
        }
        return this.LJ;
    }

    @Override // X.C0C9E
    public final long getChannelId() {
        Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
        if (currentRoom != null) {
            return currentRoom.getId();
        }
        return 0L;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Boolean] */
    public C0C58() {
        ?? r2 = Boolean.FALSE;
        this.LJJIJIIJIL = r2;
        this.LJJIJIL = 0;
        this.LJJIJLIJ = LinkMatchType.NONE;
        this.LJJIZ = false;
        this.LJJJI = null;
        this.LJJJIL = 0L;
        this.LIZIZ = r2;
        this.LJIJI = new HashMap<>();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    public final void LJIILJJIL() {
        this.LJII = 0;
        this.LJIIIIZZ = 0;
        this.LIZLLL = 0;
        this.LIZIZ = Boolean.FALSE;
        this.LJFF = null;
        this.LJIIIZ = 0;
        this.LJIJJLI = 0;
        this.LJIIJ = "";
        this.LJIIL = "";
        this.LJIILIIL = null;
        this.LJIIZILJ = null;
        this.LJJIFFI = "";
        this.LJJIJL = LinkApplyType.NORMAL.getValue();
        this.LJJIJLIJ = LinkMatchType.NONE;
        this.LJJIL = "";
        this.LJJIZ = false;
        this.LJJJI = null;
        this.LJJJIL = 0L;
        this.LJJIJIIJI = "";
        this.LJJJ = null;
        this.LJJIIJZLJL = false;
        ALogger.i("ttlive_link", "LinkInRoomDataHolder reset");
    }

    @Override // X.C0C9E
    public final void LIZIZ(IAnchorLinkmicInfo iAnchorLinkmicInfo) {
        this.LJJII = iAnchorLinkmicInfo;
    }

    @Override // X.C0C9E
    public final void LIZJ(String str) {
        this.LJIIJ = str;
    }

    @Override // X.C0C9E
    public final void LIZLLL(int i) {
        this.LJIIIZ = i;
    }

    @Override // X.C0C9E
    public final void LJ(int i) {
        this.LJIJJ = i;
    }

    @Override // X.C0C9E
    public final void LJFF(String str) {
        this.LJ = str;
    }

    public final void LJIILL(C2566809ux c2566809ux) {
        this.LJIIJJI = c2566809ux;
    }

    public final void LJIIZILJ(boolean z) {
        this.LJJIIZ = z;
    }

    @Override // X.C0C9E
    public final void setInteractId(String str) {
        this.LJFF = str;
    }

    @Override // X.C0C9E
    public final void setScene(int i) {
        this.LJJIII = i;
    }

    public final void LJIILIIL(Boolean bool) {
        LJIIIIZZ(bool);
        if (bool != null) {
            bool.booleanValue();
        }
    }

    public final void LJIILLIIL(Map<Long, ? extends IRoomLinkerContentBridge> map) {
        this.LJIILJJIL = map;
        if (map != null) {
            Map.Entry<Long, ? extends IRoomLinkerContentBridge> entryLIZIZ = KotlinUtilsKt.LIZIZ(map);
            this.LJIILL = entryLIZIZ;
            if (entryLIZIZ != null) {
                this.LJIILLIIL = entryLIZIZ.getValue();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x000f, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map.Entry<java.lang.Long, ? extends com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge> LJIIJJI(java.lang.String r7) {
        /*
            r6 = this;
            java.util.Map<java.lang.Long, ? extends com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge> r0 = r6.LJIILJJIL
            r5 = 0
            if (r0 == 0) goto L4f
            java.util.Set r0 = r0.entrySet()
            if (r0 == 0) goto L4f
            java.util.Iterator r4 = r0.iterator()
        Lf:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L4f
            java.lang.Object r3 = r4.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r0 = r3.getValue()
            com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge) r0
            if (r0 == 0) goto Lf
            java.util.List r0 = r0.getLinkedUsers()
            if (r0 == 0) goto Lf
            java.util.Iterator r2 = r0.iterator()
        L2d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lf
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge r0 = (com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.getUserId()
        L44:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r7)
            if (r0 == 0) goto L2d
            if (r1 == 0) goto Lf
            return r3
        L4d:
            r0 = r5
            goto L44
        L4f:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0C58.LJIIJJI(java.lang.String):java.util.Map$Entry");
    }
}
