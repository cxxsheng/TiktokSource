package X;

import Y.ACallableS2S1000000_9;
import android.content.Context;
import bolts.Task;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.ALambdaS80S0110000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GUX, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GUX implements InterfaceC420490GUa {
    public final Context LIZ;
    public final BaseShortVideoContext LIZIZ;

    @Override // X.InterfaceC420490GUa
    public final void onResult(List<C420510GUc> photos) {
        Intrinsics.checkNotNullParameter(photos, "photos");
        if (!photos.isEmpty()) {
            String string = photos.get(0).LIZJ;
            if (string.length() == 0) {
                string = this.LIZ.getString(R.string.__res_0x7f112a7d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            Task.call(new ACallableS2S1000000_9(string, 2), Task.UI_THREAD_EXECUTOR);
            CreativeMonitorExperiment.LJII("prop_pic_toast_show", new ALambdaS80S0110000_9(this, true, 21));
            return;
        }
        Task.call(new Callable() { // from class: X.0GT9
            @Override // java.util.concurrent.Callable
            public final Object call() {
                CreativeStyleToastFactory.LJ(C2317371Fga.LIZ, R.string.__res_0x7f112a7e, CreativeStyleToastFactory.ToastScene.PUBLISH);
                return 0;
            }
        }, Task.UI_THREAD_EXECUTOR);
        CreativeMonitorExperiment.LJII("prop_pic_toast_show", new ALambdaS80S0110000_9(this, false, 21));
    }

    public C0GUX(Context context, BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ = context;
        this.LIZIZ = shortVideoContext;
    }
}
