package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388430m7q {
    public final String LIZ;
    public final Activity LIZIZ;
    public final List<String> LIZJ;
    public final List<C1388420m7p> LIZLLL;
    public final Map<String, String> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1388430m7q) {
            return CheckNpe.checkEqual(((C1388430m7q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SynthesizeParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C1388430m7q(String templateId, FragmentActivity activity, List videoList, List infoStickerList, Map textReplaceMap) {
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        Intrinsics.checkNotNullParameter(infoStickerList, "infoStickerList");
        Intrinsics.checkNotNullParameter(textReplaceMap, "textReplaceMap");
        this.LIZ = templateId;
        this.LIZIZ = activity;
        this.LIZJ = videoList;
        this.LIZLLL = infoStickerList;
        this.LJ = textReplaceMap;
    }
}
