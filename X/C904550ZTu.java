package X;

import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.livesdk.preview.widgets.AbsPlayerWidget;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZTu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C904550ZTu implements InterfaceC904850ZUy {
    public final TransmitHandler LIZ;
    public AbsPlayerWidget LIZIZ;
    public boolean LIZJ;
    public Room LIZLLL;
    public final RunnableC904560ZTv LJ;

    @Override // X.InterfaceC904850ZUy
    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0ZTv] */
    public C904550ZTu() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PrePullPreview_<init>_handler");
        this.LIZ = transmitHandler;
        this.LJ = new Runnable() { // from class: X.0ZTv
            public CallbackRunnable _d_p;

            /* JADX WARN: Code restructure failed: missing block: B:13:0x0027, code lost:
            
                if (r0.isResumed() == true) goto L14;
             */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r8 = this;
                    X.0ZTu r1 = r8.a
                    java.lang.String r0 = "situationCheckTask run"
                    r1.log(r0)
                    X.0ZTu r4 = r8.a
                    boolean r0 = r4.LIZJ
                    if (r0 == 0) goto L46
                    com.bytedance.livesdk.preview.widgets.AbsPlayerWidget r7 = r4.LIZIZ
                    r2 = 1
                    if (r7 == 0) goto L9a
                    boolean r0 = r7.C
                    if (r0 == 0) goto L47
                    boolean r0 = r7.B
                    if (r0 == 0) goto L47
                    com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r0 = r7.Eh()
                    androidx.fragment.app.Fragment r0 = r0.z
                    r1 = 0
                    if (r0 == 0) goto L47
                    boolean r0 = r0.isResumed()
                    if (r0 != r2) goto L47
                L29:
                    r0 = r1 ^ 1
                    r4.LIZJ = r0
                    X.0ZTu r2 = r8.a
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "situationCheck exitPrePull "
                    r1.append(r0)
                    X.0ZTu r0 = r8.a
                    boolean r0 = r0.LIZJ
                    r1.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r2.log(r0)
                L46:
                    return
                L47:
                    android.content.Context r1 = r7.context
                    if (r1 == 0) goto L52
                    com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r0 = r7.f7909t
                    if (r0 == 0) goto L9e
                    r0.release()
                L52:
                    X.0ZUy r3 = r7.Qi()
                    r6 = 0
                    java.lang.String r5 = "exitPrePull：room_id:"
                    if (r3 == 0) goto L78
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    r2.append(r5)
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.o
                    if (r0 == 0) goto L9c
                    long r0 = r0.getId()
                    java.lang.Long r0 = java.lang.Long.valueOf(r0)
                L6e:
                    r2.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    r3.log(r0)
                L78:
                    java.lang.String r3 = com.ss.android.ugc.aweme.profile.FunctoolsKt.LIZIZ(r7)
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    r2.append(r5)
                    com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r7.o
                    if (r0 == 0) goto L8f
                    long r0 = r0.getId()
                    java.lang.Long r6 = java.lang.Long.valueOf(r0)
                L8f:
                    r2.append(r6)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    r0 = 3
                    X.C1EWF.LIZIZ(r0, r3, r1)
                L9a:
                    r1 = 1
                    goto L29
                L9c:
                    r0 = r6
                    goto L6e
                L9e:
                    com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r7.u
                    if (r0 == 0) goto L52
                    r0.stopAndRelease(r1)
                    goto L52
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC904560ZTv.run():void");
            }
        };
    }

    public static boolean LIZLLL() {
        Boolean bool;
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && (bool = (Boolean) liveService.getLiveSettingValue("live_non_same_stream_back_preview", Boolean.FALSE)) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC904850ZUy
    public final void LIZ() {
        if (LIZLLL()) {
            log("onEnterCurrentRoom");
            this.LIZIZ = null;
            this.LIZJ = false;
        }
    }

    @Override // X.InterfaceC904850ZUy
    public final void LIZJ() {
        if (LIZLLL()) {
            log("onExitCurrentRoom");
            this.LIZIZ = null;
            this.LIZJ = false;
        }
    }

    @Override // X.InterfaceC904850ZUy
    public final void onDestroy() {
        if (LIZLLL()) {
            log("onDestroy");
            this.LIZIZ = null;
            this.LIZJ = false;
        }
    }

    @Override // X.InterfaceC904850ZUy
    public final void log(String msg) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(",room_id:");
        Room room = this.LIZLLL;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C1EWD.LIZJ(4, "PrePullPreview", StringBuilderCache.release(sb));
    }
}
