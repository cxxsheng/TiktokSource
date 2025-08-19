package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2380809El {
    public String LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public Integer LIZLLL;
    public String LJ;
    public Integer LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;

    public final void LIZ() {
        String string;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, this.LIZ);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("success", this.LIZIZ ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("duration", this.LIZJ);
        Integer num = this.LIZLLL;
        String string2 = null;
        if (num != null) {
            string = num.toString();
        } else {
            string = null;
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("feed_count", string);
        eventMapBuilderNewBuilder.appendParamIfNotNull("aweme_type_list", this.LJ);
        Integer num2 = this.LJFF;
        if (num2 != null) {
            string2 = num2.toString();
        }
        eventMapBuilderNewBuilder.appendParamIfNotNull("error_code", string2);
        eventMapBuilderNewBuilder.appendParamIfNotNull("error_msg", this.LJI);
        eventMapBuilderNewBuilder.appendParamIfNotNull("request_id", this.LJII);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C08HL.LIZ("landscape_net_monitor", mapBuilder);
    }
}
