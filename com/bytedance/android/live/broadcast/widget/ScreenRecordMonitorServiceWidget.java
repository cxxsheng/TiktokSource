package com.bytedance.android.live.broadcast.widget;

import O.O;
import X.C07KH;
import X.C0HGU;
import X.C0HGV;
import X.C441670HDm;
import X.C441690HDo;
import X.C944720aaB;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.widget.LiveAlertDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* loaded from: classes3.dex */
public final class ScreenRecordMonitorServiceWidget extends RoomRecyclableWidget {
    public final CompositeDisposable a = new CompositeDisposable();
    public final C07KH b = new C07KH();
    public LiveAlertDialog c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Context context;
        ContentResolver contentResolver;
        C07KH c07kh = this.b;
        C0HGV c0hgv = c07kh.LIZ;
        if (c0hgv != null && Build.VERSION.SDK_INT >= 30) {
            try {
                C0HGU c0hgu = c0hgv.LIZIZ;
                if (c0hgu != null) {
                    c0hgv.LIZ.unregisterDisplayListener(c0hgu);
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.w.screenmonitor.DisplayManagerMonitor", "unr1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        C441670HDm c441670HDm = c07kh.LIZIZ;
        if (c441670HDm != null) {
            try {
                TransmitHandler transmitHandler = c441670HDm.LIZLLL;
                if (transmitHandler != null) {
                    QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                }
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c441670HDm.LIZJ;
                if (pthreadHandlerThreadV2 != null) {
                    pthreadHandlerThreadV2.quit();
                }
                C441690HDo c441690HDo = c441670HDm.LIZIZ;
                if (c441690HDo != null && (context = c441670HDm.LIZ.get()) != null && (contentResolver = context.getContentResolver()) != null) {
                    C441670HDm.LIZIZ(contentResolver, c441690HDo);
                }
                ALogger.d("ScreenRecordMonitorService", "ContentObserver unregistered");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.w.screenmonitor.ContentResolverScreenRecordMonitor", "unr1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ScreenRecordMonitorService", O.C("Failed to unregister ContentObserver: ", e.getMessage()));
            }
        }
        LiveAlertDialog liveAlertDialog = this.c;
        if (liveAlertDialog != null) {
            liveAlertDialog.dismiss();
        }
        this.a.clear();
    }

    public final void Ig(String str) {
        C944720aaB c944720aaB = new C944720aaB("ttlive_anchor_high_light_metadata_monitor", LiveTracingMonitor.EventModule.OPEN_LIVE);
        c944720aaB.LJIILIIL(0);
        c944720aaB.LJ("type", str);
        c944720aaB.LJFF = true;
        c944720aaB.LIZ().LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea  */
    /* JADX WARN: Type inference failed for: r0v37, types: [X.0HDo] */
    /* JADX WARN: Type inference failed for: r1v10, types: [X.0HGU, android.hardware.display.DisplayManager$DisplayListener] */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r13) {
        /*
            Method dump skipped, instructions count: 355
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.widget.ScreenRecordMonitorServiceWidget.onLoad(java.lang.Object[]):void");
    }
}
