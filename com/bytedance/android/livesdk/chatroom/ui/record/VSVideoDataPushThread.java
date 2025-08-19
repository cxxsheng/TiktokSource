package com.bytedance.android.livesdk.chatroom.ui.record;

import X.AnonymousClass0701;
import X.C1792900weD;
import X.C1792910weE;
import X.C1792960weJ;
import X.C903740ZQr;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VSVideoDataPushThread extends TransmitThread {
    public CallbackRunnable _d_p;
    public final DataCenter u;
    public View v;
    public long w = 42;
    public volatile Bitmap x;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "VSVideoDataPushThread_com_bytedance_android_livesdk_chatroom_ui_record_VSVideoDataPushThread_fork_by_async_run_handler");
            final TransmitHandler transmitHandler2 = transmitHandler;
            final ILivePlayerClient iLivePlayerClientCurrentClient = AnonymousClass0701.LJIILL().currentClient();
            transmitHandler2.postDelayed(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.ui.record.VSVideoDataPushThread.run.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (C1792960weJ.LJFF.get()) {
                        C903740ZQr.LIZ(new ALambdaS508S0200000_35(this, iLivePlayerClientCurrentClient, 13));
                        transmitHandler2.postDelayed(this, this.w);
                        return;
                    }
                    ALogger.d("VSVideoDataPushThread", "停止录屏截图");
                    Looper looperMyLooper = Looper.myLooper();
                    if (looperMyLooper != null) {
                        ThreadMethodProxy.quit(looperMyLooper);
                    }
                    ALogger.i("QuickInsideRecordManager", "stopRecord");
                    C1792910weE c1792910weE = C1792900weD.LIZ;
                    if (c1792910weE == null) {
                        return;
                    }
                    c1792910weE.LIZ();
                }
            }, this.w);
            Looper.loop();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public VSVideoDataPushThread(DataCenter dataCenter) {
        this.u = dataCenter;
    }

    public final void LIZLLL(Bitmap bitmap) {
        Bitmap bitmap2;
        Bitmap bitmapCopy;
        View view;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        if (bitmap != null) {
            ALogger.d("VSVideoDataPushThread", "pushFrame");
            if (this.x == null && (view = this.v) != null) {
                Intrinsics.checkNotNull(view);
                Object tag = view.getTag();
                if (!(tag instanceof Bitmap) || (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = (Bitmap) tag) == null) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_4444);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                    view.draw(canvas);
                    view.setTag(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                }
                this.x = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
            if (this.x == null || ((bitmap2 = this.x) != null && bitmap2.isRecycled())) {
                C1792900weD.LIZ(bitmap);
            } else {
                Bitmap bitmap3 = this.x;
                if (bitmap3 != null && !bitmap.isRecycled() && !bitmap3.isRecycled() && bitmap3.getWidth() != 0 && bitmap3.getHeight() != 0 && (bitmapCopy = bitmap.copy(bitmap.getConfig(), true)) != null) {
                    try {
                        new Canvas(bitmapCopy).drawBitmap(bitmap3, 0.0f, bitmapCopy.getHeight() - bitmap3.getHeight(), new Paint());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.rec.rec1.VideoFrameUtil", "addWatermarkToBitmap", "java/lang/Exception", ProfileManager.VERSION);
                        ALogger.e("VideoFrameUtil", "add watermark failed", e);
                    }
                    C1792900weD.LIZ(bitmapCopy);
                }
            }
            ALogger.d("VSVideoDataPushThread", "pushVideoFrame");
        }
    }
}
