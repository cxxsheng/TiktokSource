package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1896007Nz extends PaidRoomInteractAbility {
    public final int e;
    public final String f;

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public final boolean LJIIIIZZ() {
        return false;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public final String LIZJ() {
        return this.f;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
    public Map<String, String> r21() {
        Map<String, String> mapR21 = super.r21();
        HashMap map = (HashMap) mapR21;
        map.put("paid_live_type", String.valueOf(this.e));
        map.put("from_content_type", "live");
        map.put("entrance_form", "paidlive_live_tryend_card");
        map.put("ticket_entrance", "paidlive_live_tryend_card");
        return mapR21;
    }

    public C2556109tE LJIILL() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        Room value;
        PaidLiveData paidLiveData;
        Map<String, C2556109tE> privilegeInfo;
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ2;
        Room value2;
        PaidLiveData paidLiveData2;
        Map<String, C2556109tE> privilegeInfo2;
        C2556109tE c2556109tE;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext == null || (interfaceC1162204ZtLIZIZ2 = C1915807Vp.LIZIZ(roomContext)) == null || (value2 = interfaceC1162204ZtLIZIZ2.getValue()) == null || (paidLiveData2 = value2.paidLiveData) == null || (privilegeInfo2 = paidLiveData2.getPrivilegeInfo()) == null || (c2556109tE = privilegeInfo2.get(String.valueOf(this.e))) == null) {
            C07OB roomContext2 = this.a.getPaidScopeDataProvider().getRoomContext();
            if (roomContext2 != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext2)) != null && (value = interfaceC1162204ZtLIZIZ.getValue()) != null && (paidLiveData = value.paidLiveData) != null && (privilegeInfo = paidLiveData.getPrivilegeInfo()) != null) {
                return privilegeInfo.get("0");
            }
            return null;
        }
        return c2556109tE;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public void LJIIJJI(String str) {
        ToastUtil.centerToast(R.string.__res_0x7f11b06f);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    public void LJIILIIL(String str) {
        ToastUtil.centerToast(R.string.__res_0x7f11b06f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1896007Nz(IPaidSceneScope attachScene) {
        super(attachScene);
        Intrinsics.checkNotNullParameter(attachScene, "attachScene");
        this.e = 101;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubscribeRoomInteractAbility[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(attachScene.getSceneEnum());
        sb.append("][");
        sb.append(attachScene.getPaidSceneViewEntry());
        sb.append(']');
        this.f = StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x006f A[PHI: r0
      0x006f: PHI (r0v8 java.lang.String) = 
      (r0v7 java.lang.String)
      (r0v12 java.lang.String)
      (r0v16 java.lang.String)
      (r0v20 java.lang.String)
      (r0v24 java.lang.String)
     binds: [B:45:0x006c, B:38:0x005d, B:31:0x004e, B:24:0x003f, B:17:0x0030] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJFF(java.util.Map<java.lang.String, java.lang.String> r4) {
        /*
            r3 = this;
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope r0 = r3.a
            com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry r0 = r0.getPaidSceneViewEntry()
            int[] r1 = X.C07O0.LIZ
            int r0 = r0.ordinal()
            r2 = r1[r0]
            r0 = 1
            java.lang.String r1 = ""
            if (r2 == r0) goto L60
            r0 = 2
            if (r2 == r0) goto L51
            r0 = 3
            if (r2 == r0) goto L42
            r0 = 4
            if (r2 == r0) goto L33
            r0 = 5
            if (r2 == r0) goto L33
            X.09tE r0 = r3.LJIILL()
            if (r0 == 0) goto L32
            X.09tG r0 = r0.g
            if (r0 == 0) goto L32
            java.lang.String r0 = r0.r
            if (r0 != 0) goto L6f
        L32:
            return r1
        L33:
            X.09tE r0 = r3.LJIILL()
            if (r0 == 0) goto L32
            X.09tG r0 = r0.g
            if (r0 == 0) goto L32
            java.lang.String r0 = r0.s
            if (r0 != 0) goto L6f
            return r1
        L42:
            X.09tE r0 = r3.LJIILL()
            if (r0 == 0) goto L32
            X.09tG r0 = r0.g
            if (r0 == 0) goto L32
            java.lang.String r0 = r0.q
            if (r0 != 0) goto L6f
            return r1
        L51:
            X.09tE r0 = r3.LJIILL()
            if (r0 == 0) goto L32
            X.09tG r0 = r0.g
            if (r0 == 0) goto L32
            java.lang.String r0 = r0.p
            if (r0 != 0) goto L6f
            return r1
        L60:
            X.09tE r0 = r3.LJIILL()
            if (r0 == 0) goto L32
            X.09tG r0 = r0.g
            if (r0 == 0) goto L32
            java.lang.String r0 = r0.r
            if (r0 != 0) goto L6f
            return r1
        L6f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1896007Nz.LJFF(java.util.Map):java.lang.String");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility, X.InterfaceC1910607Tp
    public Boolean hg(PaidInteractEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        switch (C07O0.LIZIZ[entry.ordinal()]) {
            case 1:
                return LIZ(null, true, false, false, true, true);
            case 2:
                return LIZ(null, false, false, false, true, true);
            case 3:
                return LIZ(null, false, false, false, false, false);
            case 4:
                return Boolean.TRUE;
            case 5:
                return Boolean.TRUE;
            case 6:
                return Boolean.TRUE;
            default:
                return super.hg(entry);
        }
    }
}
