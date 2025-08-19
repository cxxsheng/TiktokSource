package X;

import com.bytedance.classroom.hostapi.dependency.filepicker.FilePickInfo;
import com.bytedance.ies.ugc.aweme.classroom.homework.model.UploadStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1831660xej {
    public static final /* synthetic */ int LJ = 0;
    public final FilePickInfo LIZ;
    public String LIZIZ;
    public AbstractC1831780xev<?> LIZJ;
    public UploadStatus LIZLLL;

    public C1831660xej(FilePickInfo pickInfo) {
        Intrinsics.checkNotNullParameter(pickInfo, "pickInfo");
        this.LIZ = pickInfo;
        this.LIZLLL = new C1828800xa7(UploadStatus.FailReason.INIT);
    }
}
