package X;

import com.bytedance.android.livesdkapi.depend.message.MidiSkinDressPageItem;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659090PmS {
    public final MidiSkinDressPageItem LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C659090PmS) {
            return CheckNpe.checkEqual(((C659090PmS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvMidiSkinViewBinder$KtvMidiSkinData:%s,%s", LIZ());
    }

    public C659090PmS(MidiSkinDressPageItem midiSkinPageItem, int i) {
        Intrinsics.checkNotNullParameter(midiSkinPageItem, "midiSkinPageItem");
        this.LIZ = midiSkinPageItem;
        this.LIZIZ = i;
    }
}
