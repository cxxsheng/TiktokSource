package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase;
import com.bytedance.ies.ugc.aha.util.coroutines.ResultKt;
import com.ss.android.ugc.aweme.xtab.newtab.api.LiveTabFeedChannelApi;
import com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* renamed from: X.0aIC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933570aIC {
    public final C933870aIg LIZ = new FlowUseCase<C933880aIh, LiveTabFeedChannelResponse>() { // from class: X.0aIg
        {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        }

        @Override // com.bytedance.ies.ugc.aha.util.coroutines.FlowUseCase
        public final Flow<C09I5<LiveTabFeedChannelResponse>> LIZ(C933880aIh c933880aIh) {
            C933880aIh parameters = c933880aIh;
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            LiveTabFeedChannelApi.LIZ.getClass();
            LiveTabFeedChannelApi liveTabFeedChannelApi = C928810aAW.LIZIZ;
            long j = parameters.LIZ;
            int i = parameters.LIZIZ;
            long j2 = parameters.LIZJ;
            long j3 = parameters.LIZLLL;
            String str = parameters.LJ;
            int i2 = parameters.LJFF;
            String str2 = parameters.LJI;
            String str3 = parameters.LJII;
            int i3 = parameters.LJIIIIZZ;
            long j4 = parameters.LJIIIZ;
            long j5 = parameters.LJIIJ;
            int i4 = parameters.LJIIJJI;
            boolean z = parameters.LJIIL;
            int i5 = parameters.LJIILIIL;
            Map<String, String> linkedHashMap = parameters.LJIILJJIL;
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            Map<String, String> linkedHashMap2 = parameters.LJIILL;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap<>();
            }
            return ResultKt.LIZ(liveTabFeedChannelApi.getFullScreenFeed(j, i, j2, j3, str, i2, str2, str3, i3, j4, j5, i4, z, i5, linkedHashMap, linkedHashMap2, parameters.LJIILLIIL, parameters.LJIIZILJ));
        }
    };
    public final C933450aI0 LIZIZ = new C933450aI0();

    /* JADX WARN: Removed duplicated region for block: B:15:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlinx.coroutines.flow.Flow<X.C09I5<com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse>> LIZ(X.C933170aHY r5, X.C933520aI7 r6) {
        /*
            Method dump skipped, instructions count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C933570aIC.LIZ(X.0aHY, X.0aI7):kotlinx.coroutines.flow.Flow");
    }
}
