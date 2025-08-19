package X;

import com.ss.android.ugc.aweme.services.camera.SingleCameraDeviceInfo;
import com.ss.android.vesdk.VECameraSettings;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w30, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769830w30 {
    public final SingleCameraDeviceInfo LIZ;
    public int LIZIZ;
    public int LIZJ;
    public List<Integer> LIZLLL;
    public float LJ;

    public C1769830w30(SingleCameraDeviceInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZ = info;
        this.LIZIZ = VECameraSettings.CAMERA_TYPE.TYPE1.ordinal();
        this.LIZLLL = CollectionsKt__CollectionsKt.emptyList();
        this.LJ = C1771140w57.LIZIZ();
    }
}
