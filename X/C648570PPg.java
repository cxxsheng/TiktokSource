package X;

import O.O;
import com.bytedance.android.live.ktv.common.util.KtvCommonConfigParams;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648570PPg extends AbstractC648660PPp {
    @Override // X.AbstractC648660PPp
    public final String LIZ(KtvMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        return "";
    }

    @Override // X.AbstractC648660PPp
    public final String LIZJ() {
        return "mv";
    }

    @Override // X.AbstractC648660PPp
    public final String LIZLLL(KtvMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        return "";
    }

    @Override // X.AbstractC648660PPp
    public final String LIZIZ(KtvMusic music) {
        Intrinsics.checkNotNullParameter(music, "music");
        String strLIZ = KtvCommonConfigParams.LIZ();
        String str = File.separator;
        String strC = O.C(strLIZ, str, "musicPack", str, Long.valueOf(music.LJIILIIL()), str, UGCMonitor.TYPE_VIDEO, str);
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }
}
