package X;

import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.profit.dress.config.IDressProfilePreviewConfig;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604850rku extends AbstractC955140aqz {
    public final C1604570rkS LIZJ;
    public final Map<String, ITextPiece> LIZLLL;
    public final String LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1604850rku(IDressProfilePreviewConfig previewConfig, C1604570rkS dress, Map<String, ? extends ITextPiece> pieceOverrides, String str) {
        super(previewConfig);
        Intrinsics.checkNotNullParameter(previewConfig, "previewConfig");
        Intrinsics.checkNotNullParameter(dress, "dress");
        Intrinsics.checkNotNullParameter(pieceOverrides, "pieceOverrides");
        this.LIZJ = dress;
        this.LIZLLL = pieceOverrides;
        this.LJ = str;
    }
}
