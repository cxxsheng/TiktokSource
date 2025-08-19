package X;

import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.channel.monitor.EffectHttpUseMonitorConfig;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.net.URLDecoder;
import kotlin.jvm.internal.ALambdaS4S2101000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0KpI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C533450KpI {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Effect effect, String str, String scene, int i) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (!((Boolean) EffectHttpUseMonitorConfig.LIZ.getValue()).booleanValue()) {
            return;
        }
        if (str != null && str.length() == 0) {
            return;
        }
        String strDecode = URLDecoder.decode(str, Charsets.UTF_8.name());
        Intrinsics.checkNotNull(strDecode);
        if (StringsKt__StringsJVMKt.startsWith(strDecode, "http:", true)) {
            CreativeMonitorExperiment.LJII("tools_effect_http_use", new ALambdaS4S2101000_9(effect, str, scene, i, 2));
        }
    }
}
