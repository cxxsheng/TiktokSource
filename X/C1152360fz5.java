package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;

/* renamed from: X.0fz5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1152360fz5 implements JsEventSubscriber {
    public final /* synthetic */ C1152320fz1 a;

    public C1152360fz5(C1152320fz1 c1152320fz1) {
        this.a = c1152320fz1;
    }

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public void onReceiveJsEvent(Js2NativeEvent js2NativeEvent) {
        this.a.q.post(new Runnable() { // from class: X.0fz2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BulletContainerView bulletContainerView;
                try {
                    WeakReference<BulletContainerView> weakReference = this.a.a.c;
                    if (weakReference != null && (bulletContainerView = weakReference.get()) != null) {
                        int screenWidth = DeviceUtils.getScreenWidth(bulletContainerView.getContext());
                        Bitmap bitmapLIZ = this.a.a.LIZ(screenWidth, (int) (screenWidth * (r6.d / r6.e)), bulletContainerView);
                        if (bitmapLIZ != null) {
                            this.a.a.LJ(bitmapLIZ);
                        }
                    } else {
                        C1152320fz1 c1152320fz1 = this.a.a;
                        if (c1152320fz1.f2958m != null) {
                            c1152320fz1.LIZIZ(0, 0, "", "", false, false, "Exception when onReceiveJsEvent, the BulletView is unaccessable");
                        }
                    }
                    this.a.a.LIZLLL();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.con.js.xb.LuckyDogScreenshotFeViewXBridge$eventSubscriber$1$onReceiveJsEvent$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Exception when handle event : ");
                    sb.append(e);
                    StringBuilderCache.release(sb);
                    C1152320fz1 c1152320fz12 = this.a.a;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Exception when save bit map : ");
                    sb2.append(e);
                    c1152320fz12.LIZIZ(0, 0, "", "", false, false, StringBuilderCache.release(sb2));
                    C1152320fz1 c1152320fz13 = this.a.a;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C1152320fz1 c1152320fz14 = this.a.a;
                    c1152320fz13.LIZJ(0, (int) (jCurrentTimeMillis - c1152320fz14.f), c1152320fz14.g);
                }
            }
        });
    }
}
