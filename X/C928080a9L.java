package X;

import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0a9L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C928080a9L {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str) {
        if (str != null && str.length() > 0) {
            String str2 = null;
            if (1 != 0) {
                LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
                LiveChannelLogger.LIZLLL = str;
                LiveChannelLogger liveChannelLogger2 = LiveChannelLogger.LIZ;
                C384480Evb c384480Evb = (C384480Evb) LiveChannelLogger.LIZJ().getValue();
                if (c384480Evb != null) {
                    str2 = c384480Evb.LIZ;
                }
                if ((!Intrinsics.areEqual(str, str2)) && liveChannelLogger2 != null) {
                    LiveChannelLogger.LIZJ().onNext(new C384480Evb(LiveChannelLogger.LIZLLL, LiveChannelLogger.LJ, "", LiveChannelLogger.LIZIZ, LiveChannelLogger.LIZJ));
                }
                String str3 = C932210aG0.LIZ;
                C932210aG0.LIZ = str;
                if (true ^ StringsKt__StringsKt.isBlank(str)) {
                    C932210aG0.LJ = str;
                }
                C933550aIA c933550aIA = C933550aIA.LIZ;
                C933550aIA.LJJIIJ = str;
                if (!Intrinsics.areEqual(str, "more_live")) {
                    LiveChannelLogger.LIZIZ = "";
                    LiveChannelLogger.LIZJ = "";
                }
            }
        }
    }
}
