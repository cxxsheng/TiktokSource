package X;

import O.O;
import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PPj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648600PPj extends AbstractC648660PPp {
    public static final /* synthetic */ int LIZIZ = 0;

    @Override // X.AbstractC648660PPp
    public final String LIZJ() {
        return "midi";
    }

    @Override // X.AbstractC648660PPp
    public final String LIZLLL(KtvMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        String strLJIJJLI = music.LJIJJLI();
        if (strLJIJJLI == null) {
            return "";
        }
        return strLJIJJLI;
    }

    @Override // X.AbstractC648660PPp
    public final String LIZ(KtvMusic music) {
        Integer numValueOf;
        int iIntValue;
        Intrinsics.checkNotNullParameter(music, "music");
        String strLJIJJLI = music.LJIJJLI();
        if (strLJIJJLI != null && (iIntValue = (numValueOf = Integer.valueOf(StringsKt__StringsKt.lastIndexOf$default((CharSequence) strLJIJJLI, "/", 0, false, 6, (Object) null))).intValue()) > -1 && iIntValue < strLJIJJLI.length()) {
            String strSubstring = strLJIJJLI.substring(numValueOf.intValue() + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return "";
    }

    @Override // X.AbstractC648660PPp
    public final String LIZIZ(KtvMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        String strLIZ = KtvCommonConfigParams.LIZ();
        String str = File.separator;
        String strC = O.C(strLIZ, str, "musicPack", str, Long.valueOf(music.LJIILIIL()), str, "midi", str);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }
}
