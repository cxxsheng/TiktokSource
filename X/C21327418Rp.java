package X;

import com.ss.android.ugc.aweme.qrcode.scanner.MediaScanConfigure;
import com.ss.android.ugc.aweme.services.external.ability.qr.AVScanSettings;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Rp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21327418Rp {
    public final MediaScanConfigure LIZ;
    public final AVScanSettings LIZIZ;
    public C21327518Rq LIZJ;

    public C21327418Rp() {
        this(null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21327418Rp) {
            return CheckNpe.checkEqual(((C21327418Rp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaScanSettings:%s,%s,%s", LIZ());
    }

    public C21327418Rp(MediaScanConfigure mediaScanConfigure, int i) {
        AVScanSettings avScanSettings;
        mediaScanConfigure = (i & 1) != 0 ? new MediaScanConfigure(0) : mediaScanConfigure;
        if ((i & 2) != 0) {
            avScanSettings = new AVScanSettings();
            avScanSettings.width = OpenOptimizeTakePhotoMaxH.OPTION_H;
            avScanSettings.height = OpenOptimizeTakePhotoMaxW.OPTION_W;
            avScanSettings.detectModelDir = "";
        } else {
            avScanSettings = null;
        }
        C21327518Rq localMediaScanParam = (i & 4) != 0 ? new C21327518Rq() : null;
        Intrinsics.checkNotNullParameter(mediaScanConfigure, "mediaScanConfigure");
        Intrinsics.checkNotNullParameter(avScanSettings, "avScanSettings");
        Intrinsics.checkNotNullParameter(localMediaScanParam, "localMediaScanParam");
        this.LIZ = mediaScanConfigure;
        this.LIZIZ = avScanSettings;
        this.LIZJ = localMediaScanParam;
    }
}
