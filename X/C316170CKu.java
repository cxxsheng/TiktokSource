package X;

import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.livelink.api.multilink.config.MultiLinkConfig;
import com.bytedance.android.live.livelink.api.multilink.monitor.LinkMonitor;
import com.bytedance.android.live.livelink.multilink.pipeline.LinkPipelineManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0CKu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316170CKu implements InterfaceC313320C9v {
    public final /* synthetic */ String a;
    public final /* synthetic */ MultiLinkConfig b;
    public final /* synthetic */ LinkPipelineManager c;

    @Override // X.InterfaceC313320C9v
    public final InterfaceC316240CLb Xa(String liveCoreSetting) {
        Intrinsics.checkNotNullParameter(liveCoreSetting, "liveCoreSetting");
        Iterator<C0CLU> it = this.b.LJIILIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC316240CLb interfaceC316240CLbXa = it.next().LIZ.Xa(liveCoreSetting);
            if (interfaceC316240CLbXa != null) {
                return interfaceC316240CLbXa;
            }
        }
        return null;
    }

    @Override // X.InterfaceC313320C9v
    public final void Fb(long j, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnLiveClientInitFailed ");
        sb.append(throwable);
        LinkMonitor.LIZ("PipeLineM", "startInitLiveClient", StringBuilderCache.release(sb), null, null, true, 56);
        Iterator<C0CLU> it = this.b.LJIILIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ.Fb(j, throwable);
        }
        LinkPipelineManager linkPipelineManager = this.c;
        C316410CLs c316410CLs = C316410CLs.LIZJ;
        String message = throwable.getMessage();
        if (message != null && (!StringsKt__StringsKt.isBlank(message))) {
            c316410CLs.LIZIZ = message;
        }
        linkPipelineManager.LJJIZ(c316410CLs);
    }

    @Override // X.InterfaceC313320C9v
    public final void cb(long j, InterfaceC316240CLb client) throws JSONException {
        MultiTraceData$TraceEvent multiTraceData$TraceEvent;
        Intrinsics.checkNotNullParameter(client, "client");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[source] ");
        sb.append(this.a);
        sb.append(" [duration] OnLiveClientInitSuccess ");
        sb.append(j);
        LinkMonitor.LIZ("PipeLineM", "startInitLiveClient", StringBuilderCache.release(sb), null, null, true, 56);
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
                C0CKT.LJIJJ(LinkMonitorData.InitLiveClient, jSONObject, 0, null, false, 28);
            }
            if (multiTraceData$TraceEvent != null) {
                C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.MultiLink, multiTraceData$TraceEvent, "init_live_core", 0, null, jSONObject, 88);
            }
            C0CKT.LJIJJ(LinkMonitorData.InitLiveClient, jSONObject, 0, null, false, 28);
        }
        Iterator<C0CLU> it = this.b.LJIILIIL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().LIZ.cb(j, client);
        }
    }

    public C316170CKu(String str, MultiLinkConfig multiLinkConfig, LinkPipelineManager linkPipelineManager) {
        this.a = str;
        this.b = multiLinkConfig;
        this.c = linkPipelineManager;
    }
}
