package X;

import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.vesdk.VESize;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Siw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C733350Siw {
    public final Function2<String, Integer, Unit> LIZ;
    public final Function1<String, VESize> LIZIZ;
    public final Function1<Integer, LiveData<String>> LIZJ;
    public final Function0<String> LIZLLL;
    public final Function1<String, InfoStickerModel> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C733350Siw) {
            return CheckNpe.checkEqual(((C733350Siw) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TextStickerRestoreConfig:%s,%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C733350Siw(Function2<? super String, ? super Integer, Unit> play, Function1<? super String, ? extends VESize> videoResolution, Function1<? super Integer, ? extends LiveData<String>> getEffectCallbackData, Function0<String> autoAddText, Function1<? super String, ? extends InfoStickerModel> infoStickerModel) {
        Intrinsics.checkNotNullParameter(play, "play");
        Intrinsics.checkNotNullParameter(videoResolution, "videoResolution");
        Intrinsics.checkNotNullParameter(getEffectCallbackData, "getEffectCallbackData");
        Intrinsics.checkNotNullParameter(autoAddText, "autoAddText");
        Intrinsics.checkNotNullParameter(infoStickerModel, "infoStickerModel");
        this.LIZ = play;
        this.LIZIZ = videoResolution;
        this.LIZJ = getEffectCallbackData;
        this.LIZLLL = autoAddText;
        this.LJ = infoStickerModel;
    }
}
