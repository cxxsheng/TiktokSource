package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.ReplayMessageTracer;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.SegmentFlowTime;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07SI, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07SI extends LiveRecyclableWidget {
    public final C07SJ a = new InterfaceC1744306la() { // from class: X.07SJ
        @Override // X.InterfaceC1744306la
        public final void LIZJ(long j) {
            this.LIZ.Ig(j);
            C2398391Iny c2398391Iny = this.LIZ.c;
            if (c2398391Iny != null) {
                c2398391Iny.LIZ();
            }
        }

        @Override // X.InterfaceC1744306la
        public final void LIZ(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video play resume, try start, time point: ");
            sb.append(j);
            ReplayMessageTracer.LIZJ(StringBuilderCache.release(sb));
            this.LIZ.Ig(j);
            C2398391Iny c2398391Iny = this.LIZ.c;
            if (c2398391Iny != null) {
                c2398391Iny.LIZ();
            }
        }

        @Override // X.InterfaceC1744306la
        public final void LIZIZ(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video play pause, try stop, time point: ");
            sb.append(j);
            ReplayMessageTracer.LIZJ(StringBuilderCache.release(sb));
            C2398391Iny c2398391Iny = this.LIZ.c;
            if (c2398391Iny != null) {
                c2398391Iny.LIZIZ.transition(new C2398461Io5(false), null);
            }
        }

        @Override // X.InterfaceC1744306la
        public final void LIZLLL(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video seek start, try stop, time point: ");
            sb.append(j);
            ReplayMessageTracer.LIZJ(StringBuilderCache.release(sb));
            C2398391Iny c2398391Iny = this.LIZ.c;
            if (c2398391Iny != null) {
                c2398391Iny.LIZIZ.transition(new C2398461Io5(true), null);
            }
        }

        @Override // X.InterfaceC1744306la
        public final void LJ(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video seek success, try start, time point: ");
            sb.append(j);
            ReplayMessageTracer.LIZJ(StringBuilderCache.release(sb));
            this.LIZ.Ig(j);
            C2398391Iny c2398391Iny = this.LIZ.c;
            if (c2398391Iny != null) {
                c2398391Iny.LIZ();
            }
        }
    };
    public List<? extends SegmentFlowTime> b;
    public C2398391Iny c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.b = null;
        this.c = null;
        ReplayMessageTracer.LIZJ("unregister video progress listener");
        C07SJ listener = this.a;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C07YZ.LIZLLL.remove(listener);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Ig(long r11) {
        /*
            r10 = this;
            java.util.List<? extends com.bytedance.android.livesdkapi.depend.model.live.episode.SegmentFlowTime> r0 = r10.b
            r9 = 1000(0x3e8, float:1.401E-42)
            if (r0 == 0) goto L6d
            java.util.Iterator r8 = r0.iterator()
        La:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L6b
            java.lang.Object r7 = r8.next()
            r0 = r7
            com.bytedance.android.livesdkapi.depend.model.live.episode.SegmentFlowTime r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.SegmentFlowTime) r0
            long r5 = r0.startOffset
            long r3 = r0.endOffset
            long r1 = (long) r9
            long r1 = r1 * r11
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto La
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto La
        L25:
            com.bytedance.android.livesdkapi.depend.model.live.episode.SegmentFlowTime r7 = (com.bytedance.android.livesdkapi.depend.model.live.episode.SegmentFlowTime) r7
            if (r7 == 0) goto L6d
            long r2 = r7.startOffsetFlowTime
        L2b:
            r6 = 1000(0x3e8, double:4.94E-321)
            long r4 = r11 * r6
            long r4 = r4 + r2
            r0 = 1
            long r11 = r11 + r0
            long r11 = r11 * r6
            long r2 = r2 + r11
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r0 = 95
            r1.append(r0)
            r1.append(r2)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.06f9 r1 = com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext.Q
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r10.dataCenter
            r1.getClass()
            com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext r0 = X.C1704406f9.LIZIZ(r0)
            if (r0 == 0) goto L6a
            X.04Zy r0 = r0.jl1()
            if (r0 == 0) goto L6a
            java.lang.Object r1 = r0.getValue()
            com.ss.ugc.live.sdk.message.interfaces.IMessageManager r1 = (com.ss.ugc.live.sdk.message.interfaces.IMessageManager) r1
            if (r1 == 0) goto L6a
            X.0755 r0 = X.C1712206gP.LIZIZ()
            r0.LJFF(r1, r2)
        L6a:
            return
        L6b:
            r7 = 0
            goto L25
        L6d:
            long r2 = (long) r9
            long r2 = r2 * r11
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C07SI.Ig(long):void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0754] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        List<SegmentFlowTime> list;
        EpisodeVideo episodeVideo;
        this.c = new C2398391Iny(new InterfaceC2398401Inz() { // from class: X.0754
            @Override // X.InterfaceC2398401Inz
            public final void start() {
                InterfaceC1162704Zy<IMessageManager> interfaceC1162704ZyJl1;
                IMessageManager value;
                C07SI c07si = this.LIZ;
                c07si.getClass();
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter = c07si.dataCenter;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                if (replayDataContextLIZIZ != null && (interfaceC1162704ZyJl1 = replayDataContextLIZIZ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
                    C1712206gP.LIZIZ().LJIIIIZZ(value);
                }
            }

            @Override // X.InterfaceC2398401Inz
            public final void stop(boolean z) {
                InterfaceC1162704Zy<IMessageManager> interfaceC1162704ZyJl1;
                IMessageManager value;
                C07SI c07si = this.LIZ;
                c07si.getClass();
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter = c07si.dataCenter;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                if (replayDataContextLIZIZ != null && (interfaceC1162704ZyJl1 = replayDataContextLIZIZ.jl1()) != null && (value = interfaceC1162704ZyJl1.getValue()) != null) {
                    ReplayMessageTracer.LIZJ("stop message manager");
                    value.stopMessage(z);
                }
            }
        });
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ == null) {
            return;
        }
        Episode value = replayDataContextLIZIZ.getEpisode().getValue();
        if (value != null && (episodeVideo = value.video) != null) {
            list = episodeVideo.segmentFlowTimeList;
        } else {
            list = null;
        }
        this.b = list;
        ReplayMessageTracer.LIZJ("register video progress listener");
        C07SJ listener = this.a;
        Intrinsics.checkNotNullParameter(listener, "listener");
        C07YZ.LIZLLL.add(listener);
    }
}
