package Y;

import X.C1389750m9y;
import X.InterfaceC1389740m9x;
import android.graphics.Bitmap;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.aweme.smart_client_api.SmartClientLog;
import com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.main.smartclient.SmartClientPluginInitHelper;
import com.ss.android.ugc.aweme.photo.PhotoContext;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AContinuationS266S0000000_12 implements Continuation {
    public final int $t;

    /* JADX WARN: Type inference failed for: r0v3, types: [TContinuationResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v6, types: [TContinuationResult, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v9, types: [TContinuationResult, java.lang.Object] */
    @Override // bolts.Continuation
    public final TContinuationResult then(Task<Unit> task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            default:
                return null;
        }
    }

    public AContinuationS266S0000000_12(int i) {
        this.$t = i;
    }

    public static final Object then$0(AContinuationS266S0000000_12 aContinuationS266S0000000_12, Task task) {
        Intrinsics.checkNotNull(task);
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS266S0000000_12 aContinuationS266S0000000_12, Task task) {
        Intrinsics.checkNotNull(task);
        return Task.callInBackground(new Callable() { // from class: X.0jfY
            @Override // java.util.concurrent.Callable
            public final Object call() {
                SmartClientLog.INSTANCE.i("SmartClientTask", "run : isOpenSmartClient = true");
                return Boolean.valueOf(SmartClientPluginInitHelper.INSTANCE.loadPlugin(null, false, new SmartClientPluginInitListener() { // from class: X.0jfb
                    @Override // com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener
                    public final void onFailed() {
                    }

                    @Override // com.bytedance.aweme.smart_client_api.SmartClientPluginInitListener
                    public final void onSuccess() {
                    }
                }));
            }
        });
    }

    public static final Object then$2(AContinuationS266S0000000_12 aContinuationS266S0000000_12, Task task) {
        Iterator it = ((List) task.getResult()).iterator();
        while (it.hasNext()) {
            C1389750m9y.LIZJ((PhotoContext) it.next(), new InterfaceC1389740m9x() { // from class: X.0KoB
                @Override // X.InterfaceC1389740m9x
                public final void onFinish(Bitmap bitmap) {
                    if (bitmap != null) {
                        try {
                            try {
                                C1893040zFj.LIZIZ(5, FileUtils.LJIIL(), bitmap);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mv.ut.MvThemeUtils", "lambda$saveMvThemePhoto$1", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        } finally {
                            bitmap.recycle();
                        }
                    }
                }
            });
        }
        return null;
    }
}
