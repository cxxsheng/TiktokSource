package X;

import com.bytedance.android.live.pushstream.LiveStream4;
import com.ss.avframework.livestreamv2.ILiveStream;

/* renamed from: X.0Ohh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C630660Ohh implements ILiveStream.ILiveStreamErrorListener {
    public final /* synthetic */ LiveStream4 a;

    public C630660Ohh(LiveStream4 liveStream4) {
        this.a = liveStream4;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0069 A[LOOP:0: B:8:0x0063->B:10:0x0069, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0058  */
    @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamErrorListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onError(final int r8, final int r9, final java.lang.Exception r10) {
        /*
            r7 = this;
            com.bytedance.android.live.pushstream.LiveStream4 r2 = r7.a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onError:code1:"
            r1.append(r0)
            r1.append(r8)
            java.lang.String r4 = ",code2:"
            r1.append(r4)
            r1.append(r9)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.getClass()
            com.bytedance.android.live.pushstream.LiveStream4 r2 = r7.a
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r2.LJIJJLI
            X.0Ohk r0 = new X.0Ohk
            r0.<init>()
            r1.post(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r9)
            java.lang.String r5 = r10.toString()
            switch(r8) {
                case 1: goto L88;
                case 2: goto L85;
                case 3: goto L82;
                case 4: goto L7f;
                case 5: goto L7c;
                case 6: goto L79;
                case 7: goto L76;
                case 8: goto L73;
                default: goto L33;
            }
        L33:
            com.bytedance.android.live.pushstream.LiveStream4 r0 = r7.a
            X.0Ohc r0 = r0.LIZ
            X.0OiB r2 = r0.LJIJJ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "code1:"
            r1.append(r0)
            r1.append(r8)
            r1.append(r4)
            r1.append(r9)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r0, r10)
            com.bytedance.android.live.pushstream.LiveStream4 r0 = r7.a
            com.ss.avframework.livestreamv2.ILiveStream$ILiveStreamErrorListener r0 = r0.LIZLLL
            if (r0 == 0) goto L5b
            r0.onError(r8, r9, r10)
        L5b:
            com.bytedance.android.live.pushstream.LiveStream4 r0 = r7.a
            java.util.concurrent.CopyOnWriteArrayList<com.ss.avframework.livestreamv2.ILiveStream$ILiveStreamErrorListener> r0 = r0.LJ
            java.util.Iterator r1 = r0.iterator()
        L63:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lba
            java.lang.Object r0 = r1.next()
            com.ss.avframework.livestreamv2.ILiveStream$ILiveStreamErrorListener r0 = (com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamErrorListener) r0
            r0.onError(r8, r9, r10)
            goto L63
        L73:
            java.lang.String r3 = "MSG_ERROR_ADM_PLAYER"
            goto L8a
        L76:
            java.lang.String r3 = "MSG_ERROR_ADM_RECORDING"
            goto L8a
        L79:
            java.lang.String r3 = "MSG_ERROR_AUDIO_ENCODER"
            goto L8a
        L7c:
            java.lang.String r3 = "MSG_ERROR_VIDEO_ENCODER"
            goto L8a
        L7f:
            java.lang.String r3 = "MSG_ERROR_RTMP"
            goto L8a
        L82:
            java.lang.String r3 = "MSG_ERROR_AUDIO_CAPTURE"
            goto L8a
        L85:
            java.lang.String r3 = "MSG_ERROR_VIDEO_CAPTURE"
            goto L8a
        L88:
            java.lang.String r3 = "MSG_STATUS_EXCEPTION"
        L8a:
            java.lang.String r2 = "room"
            java.lang.String r1 = "ttlive_push_stream_error"
            r0 = 0
            X.0aa5 r2 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZJ(r1, r0, r0, r2)
            r2.LJIILIIL(r8)
            java.lang.String r0 = "status_msg"
            r2.LJIIIIZZ(r3, r0)
            if (r6 == 0) goto Laa
            int r0 = r6.intValue()
            java.lang.String r1 = "code2"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2.LJIIIIZZ(r0, r1)
        Laa:
            if (r5 == 0) goto Lb1
            java.lang.String r0 = "err_msg"
            r2.LJIIIIZZ(r5, r0)
        Lb1:
            com.bytedance.android.live.core.monitor.LiveMonitor r0 = r2.LIZ()
            r0.LIZ()
            goto L33
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C630660Ohh.onError(int, int, java.lang.Exception):void");
    }
}
