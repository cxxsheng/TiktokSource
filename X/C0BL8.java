package X;

import com.bytedance.bdp.app.interactgame.biz.control.InteractControlViewManager;
import com.bytedance.bdp.app.interactgame.biz.control.dialog.CertificateGuideDialog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BL8, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BL8 extends C0BL6<CertificateGuideDialog> {
    public final InteractControlViewManager.CertificateGuideDialogType LIZLLL;
    public final boolean LJ;
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0BL8(InteractControlViewManager.CertificateGuideDialogType type, boolean z, String marketingImgUrl) {
        super(InteractControlViewManager.DialogType.CERTIFICATE_GUIDE);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(marketingImgUrl, "marketingImgUrl");
        this.LIZLLL = type;
        this.LJ = z;
        this.LJFF = marketingImgUrl;
    }
}
