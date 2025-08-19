package X;

import androidx.core.view.ViewCompat;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.VEWatermarkParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fiz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318861Fiz extends AbstractC2318891Fj2 {
    public final VEWatermarkParam LIZJ;
    public final VEVideoEncodeSettings LIZLLL;
    public C788470Upe LJ;
    public final VEEditor.VIDEO_RATIO LJFF;
    public int LJI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2318861Fiz(String inputMediaPath, String outputMediaPath, VEWatermarkParam vEWatermarkParam, VEVideoEncodeSettings encodeSettings, C2318811Fiu c2318811Fiu) {
        super(inputMediaPath, outputMediaPath);
        Intrinsics.checkNotNullParameter(inputMediaPath, "inputMediaPath");
        Intrinsics.checkNotNullParameter(outputMediaPath, "outputMediaPath");
        Intrinsics.checkNotNullParameter(encodeSettings, "encodeSettings");
        this.LIZJ = vEWatermarkParam;
        this.LIZLLL = encodeSettings;
        this.LJFF = VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL;
        this.LJI = ViewCompat.MEASURED_STATE_MASK;
    }
}
