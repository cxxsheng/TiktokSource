package X;

import android.content.Context;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.permission.RecordPermissionConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RFX, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RFX extends AbstractC697010RFo {
    public final ShortVideoContext LIZ;
    public final Context LIZIZ;
    public final Lazy LIZJ;

    @Override // X.AbstractC697010RFo
    public final AbstractC696990RFm LIZ() {
        CameraShootMode cameraShootMode;
        ShortVideoContext shortVideoContext = this.LIZ;
        int i = shortVideoContext.P5;
        String shootWay = shortVideoContext.getEditReportModel().getShootWay();
        boolean z = true;
        if (!Intrinsics.areEqual(shootWay, "single_song") && !Intrinsics.areEqual(shootWay, "prop_page") && !Intrinsics.areEqual(shootWay, "flash_mob_detail") && !Intrinsics.areEqual(shootWay, "flash_mob_page") && !Intrinsics.areEqual(shootWay, "flash_mob_sticker")) {
            RecordPermissionConfig recordPermissionConfigLIZJ = C683750Ql8.LIZJ(this.LIZIZ);
            ShortVideoContext shortVideoContext2 = this.LIZ;
            if (shortVideoContext2 != null && C701330RWe.LJJL(shortVideoContext2) && Intrinsics.areEqual(recordPermissionConfigLIZJ.a, Boolean.TRUE) && (i == -1 || i == 3 || i == 17 || i == 8)) {
                Keva keva = C0R1T.LIZ;
                if (!C701330RWe.LJJIIZI(this.LIZ) && !((Boolean) this.LIZJ.getValue()).booleanValue()) {
                    z = false;
                }
                String strLIZ = C0R1T.LIZ(z);
                FamiliarRecordPageUtil.LIZJ.getClass();
                if (Intrinsics.areEqual(strLIZ, FamiliarRecordPageUtil.LIZLLL)) {
                    cameraShootMode = CameraShootMode.SHOOT_MODE_PHOTO;
                } else if (Intrinsics.areEqual(strLIZ, FamiliarRecordPageUtil.LJIIZILJ)) {
                    cameraShootMode = CameraShootMode.SHOOT_MODE_PHOTO_M;
                } else {
                    cameraShootMode = CameraShootMode.SHOOT_MODE_QUICK;
                }
                return new C697000RFn(cameraShootMode, false);
            }
            return C697020RFp.LIZLLL;
        }
        return new C697000RFn(CameraShootMode.SHOOT_MODE_QUICK, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0RFX(Context context, ShortVideoContext shortVideoContext) {
        super(shortVideoContext);
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = shortVideoContext;
        this.LIZIZ = context;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 723));
    }
}
