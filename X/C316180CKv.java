package X;

import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.livelink.api.multilink.config.MultiLinkConfig;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.android.live.livelink.multilink.pipeline.LinkPipelineManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CKv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316180CKv implements InterfaceC316290CLg {
    public final /* synthetic */ String a;
    public final /* synthetic */ MultiLinkConfig b;
    public final /* synthetic */ LinkPipelineManager c;

    @Override // X.InterfaceC316290CLg
    public final void p3(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnRtcClientInitFailed");
        sb.append(throwable);
        LinkMonitor.LIZ("PipeLineM", "startInitRtcClient", StringBuilderCache.release(sb), null, null, true, 56);
        Iterator<C0CLU> it = this.b.LJIILIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ.p3(j, throwable);
        }
        LinkPipelineManager linkPipelineManager = this.c;
        C316430CLu c316430CLu = C316430CLu.LIZJ;
        String message = throwable.getMessage();
        if (message != null && (!StringsKt__StringsKt.isBlank(message))) {
            c316430CLu.LIZIZ = message;
        }
        linkPipelineManager.LJJIZ(c316430CLu);
    }

    @Override // X.InterfaceC316290CLg
    public final void q1(long j, Client client) throws JSONException {
        MultiTraceData$TraceEvent multiTraceData$TraceEvent;
        Intrinsics.checkNotNullParameter(client, "client");
        Set<Long> set = InteractLinkFullLinkMonitor.LIZ;
        if (j > 0 && j <= 15000) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", j);
            InteractLinkFullLinkMonitor.LIZ(jSONObject);
            if (InteractLinkFullLinkMonitor.LJFF) {
                multiTraceData$TraceEvent = MultiTraceData$TraceEvent.AudienceApplyLink;
            } else {
                if (InteractLinkFullLinkMonitor.LJI) {
                    multiTraceData$TraceEvent = MultiTraceData$TraceEvent.InviteAudienceLink;
                }
                C0CKT.LJIJJ(LinkMonitorData.InitRtcClient, jSONObject, 0, null, false, 28);
            }
            if (multiTraceData$TraceEvent != null) {
                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, multiTraceData$TraceEvent, "init_rtc_client", 0, null, jSONObject, 88);
            }
            C0CKT.LJIJJ(LinkMonitorData.InitRtcClient, jSONObject, 0, null, false, 28);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[source] ");
        sb.append(this.a);
        sb.append(" [duration] OnRtcClientInitSuccess duration ");
        sb.append(j);
        LinkMonitor.LIZ("PipeLineM", "startInitRtcClient", StringBuilderCache.release(sb), null, null, true, 56);
        Iterator<C0CLU> it = this.b.LJIILIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ.q1(j, client);
        }
    }

    public C316180CKv(String str, MultiLinkConfig multiLinkConfig, LinkPipelineManager linkPipelineManager) {
        this.a = str;
        this.b = multiLinkConfig;
        this.c = linkPipelineManager;
    }
}
