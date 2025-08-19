package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.13lx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20149413lx {
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public int LIZLLL = -1;
    public int LJII = -1;
    public int LJIIIIZZ = -1;
    public String LJIIIZ = "";

    public final void LIZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("host", this.LIZ);
        eventMapBuilderNewBuilder.appendParam("input_cname", this.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("target_cname", this.LIZJ);
        eventMapBuilderNewBuilder.appendParam("last_network_type", this.LJI);
        eventMapBuilderNewBuilder.appendParam("network_type", this.LJFF);
        eventMapBuilderNewBuilder.appendParam("isp", this.LJII);
        eventMapBuilderNewBuilder.appendParam("last_isp", this.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("relay_flag", this.LIZLLL);
        eventMapBuilderNewBuilder.appendParam("query_count", this.LJ);
        eventMapBuilderNewBuilder.appendParam("message", this.LJIIIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("eupf_detect_process", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.net.EUPFRequestEvent", "com.ss.android.ugc.aweme.net.EUPFRequestEvent", "postEvent", "()V", "0");
    }
}
