package X;

import android.view.View;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.model.MultiLinkEnlargeTipsConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bz9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310240Bz9 extends C0C1L {
    public final boolean LJFF;
    public final String LJI;
    public final int LJII;
    public final int LJIIIIZZ;

    @Override // X.C0C1L
    public final boolean LJIIJJI() {
        return false;
    }

    @Override // X.C0C1L
    public final String LJFF() {
        return this.LJI;
    }

    @Override // X.C0C1L
    public final int LJI() {
        return this.LJII;
    }

    @Override // X.C0C1L
    public final int LJII() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0C1L
    public final int LIZLLL() {
        if (this.LJFF) {
            return R.drawable.__res_0x7f086b82;
        }
        return R.drawable.__res_0x7f086c00;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    @Override // X.C0C1L
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIIZ() {
        /*
            r7 = this;
            X.0Bxd r0 = X.C300510BjS.d
            r0.getClass()
            java.lang.String r0 = ""
            boolean r0 = X.C309300Bxd.LIZ(r0)
            if (r0 == 0) goto L44
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L70
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = (com.bytedance.android.livesdkapi.depend.model.live.IRoom) r0
            if (r0 == 0) goto L70
            boolean r1 = r0.isLiveTypeAudio()
            r0 = 1
            if (r1 != r0) goto L70
        L26:
            r5 = 0
            if (r0 == 0) goto L55
            com.bytedance.android.livesdk.sharedpref.PluginProperty<com.bytedance.android.livesdk.model.MultiLinkEnlargeTipsConfig> r4 = X.C0C07.LJ
            java.lang.Object r3 = r4.LIZ()
            com.bytedance.android.livesdk.model.MultiLinkEnlargeTipsConfig r3 = (com.bytedance.android.livesdk.model.MultiLinkEnlargeTipsConfig) r3
            long r1 = r3.getFirstShowTimestamp()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L44
            long r0 = java.lang.System.currentTimeMillis()
            r3.setFirstShowTimestamp(r0)
            X.C289910BHu.LJ(r4, r3)
        L44:
            boolean r0 = r7.LJFF
            java.lang.String r1 = "getString(...)"
            if (r0 == 0) goto L72
            r0 = 2131865801(0x7f11b0c9, float:1.9365598E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
        L55:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<com.bytedance.android.livesdk.model.MultiLinkEnlargeTipsConfig> r4 = X.C0C07.LIZLLL
            java.lang.Object r3 = r4.LIZ()
            com.bytedance.android.livesdk.model.MultiLinkEnlargeTipsConfig r3 = (com.bytedance.android.livesdk.model.MultiLinkEnlargeTipsConfig) r3
            long r1 = r3.getFirstShowTimestamp()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L44
            long r0 = java.lang.System.currentTimeMillis()
            r3.setFirstShowTimestamp(r0)
            X.C289910BHu.LJ(r4, r3)
            goto L44
        L70:
            r0 = 0
            goto L26
        L72:
            r0 = 2131865803(0x7f11b0cb, float:1.9365602E38)
            java.lang.String r0 = X.C1621630sBy.LJJIII(r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C310240Bz9.LJIIIZ():java.lang.String");
    }

    @Override // X.C0C1L
    public final void LJIIJ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (C294890BaO.LJIIJJI() && !C0BSG.LIZ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a10f);
            return;
        }
        C651630PaQ.f.getClass();
        if (C651620PaP.LJ()) {
            ToastUtil.centerToast(R.string.__res_0x7f11a10d);
        } else {
            this.LIZ.cPosition(this.LJFF);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C310240Bz9(InterfaceC310990C0w action, boolean z) {
        MultiLinkEnlargeTipsConfig multiLinkEnlargeTipsConfigLIZ;
        boolean z2;
        Integer numValueOf;
        boolean zLIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        IRoom value2;
        super(action);
        Intrinsics.checkNotNullParameter(action, "action");
        this.LJFF = z;
        C309300Bxd c309300Bxd = C300510BjS.d;
        c309300Bxd.getClass();
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null && value2.isLiveTypeAudio()) {
            multiLinkEnlargeTipsConfigLIZ = C0C07.LJ.LIZ();
        } else {
            multiLinkEnlargeTipsConfigLIZ = C0C07.LIZLLL.LIZ();
        }
        if (multiLinkEnlargeTipsConfigLIZ.getFirstShowTimestamp() != 0 && System.currentTimeMillis() - multiLinkEnlargeTipsConfigLIZ.getFirstShowTimestamp() > 86400000) {
            z2 = true;
        } else {
            z2 = false;
        }
        boolean hasClicked = multiLinkEnlargeTipsConfigLIZ.getHasClicked();
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJIIJ().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            numValueOf = Integer.valueOf(c0c5mLJJIII.LIZ);
        } else {
            numValueOf = null;
        }
        String strLJJIII = "";
        if (numValueOf != null && numValueOf.intValue() == 8) {
            zLIZ = c309300Bxd.LIZJ();
        } else {
            zLIZ = C309300Bxd.LIZ("");
        }
        if (zLIZ && !hasClicked && !z2) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b0c4);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        }
        this.LJI = strLJJIII;
        this.LJII = -1;
        this.LJIIIIZZ = R.drawable.__res_0x7f086047;
    }
}
