package X;

import com.bytedance.android.live.core.privacy.av.api.AudioAndVideoException;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1450890nka {
    public static void LIZ(String sense, final Function2 function2) {
        Intrinsics.checkNotNullParameter(sense, "sense");
        C1450900nkb.LIZ("game", sense, new InterfaceC1448940nhR() { // from class: X.0nhb
            @Override // X.InterfaceC1448940nhR
            public final void LIZIZ(String biz, String sense2, String type, Map<String, String> params, C1451820nm5 config) {
                Intrinsics.checkNotNullParameter(biz, "biz");
                Intrinsics.checkNotNullParameter(sense2, "sense");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(config, "config");
            }

            @Override // X.InterfaceC1448940nhR
            public final void LIZJ(String biz, String sense2, String type, Map<String, String> params, C1451820nm5 config) {
                Intrinsics.checkNotNullParameter(biz, "biz");
                Intrinsics.checkNotNullParameter(sense2, "sense");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(config, "config");
            }

            @Override // X.InterfaceC1448940nhR
            public final void LIZLLL(String biz, String sense2, String type, Map<String, String> params, C1451820nm5 config) {
                Intrinsics.checkNotNullParameter(biz, "biz");
                Intrinsics.checkNotNullParameter(sense2, "sense");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(config, "config");
            }

            @Override // X.InterfaceC1448940nhR
            public final void LIZ(String biz, String sense2, String type, Map params, C1451820nm5 config, AudioAndVideoException exception) {
                Intrinsics.checkNotNullParameter(biz, "biz");
                Intrinsics.checkNotNullParameter(sense2, "sense");
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(config, "config");
                Intrinsics.checkNotNullParameter(exception, "exception");
                Function2<String, Exception, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(type, exception);
                }
            }
        }, null, 20);
    }
}
