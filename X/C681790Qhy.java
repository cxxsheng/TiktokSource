package X;

import android.app.Activity;
import bolts.Task;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.gamora.recorder.dockbar.utils.DockBarMobHelper;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qhy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681790Qhy {
    public static void LIZ(final Activity activity, ShortVideoContext shortVideoContext, final ObjectContainer diContainer, final boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        shortVideoContext.getEditReportModel().setEnterMethodAlbum("shoot_icon");
        C701360RWh c701360RWh = C701690RXo.LJ().LJFF;
        if (c701360RWh != null && !c701360RWh.LIZJ) {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f116158, activity);
            String str = c701360RWh.LIZ;
            Intrinsics.checkNotNullExpressionValue(str, "getTaskId(...)");
            DockBarMobHelper.LIZIZ(c701360RWh.LJIILJJIL, str);
        }
        Task.callInBackground(new Callable() { // from class: X.0Qhz
            @Override // java.util.concurrent.Callable
            public final Object call() {
                DockBarMobHelper.LIZJ(diContainer, activity, Boolean.valueOf(z));
                return Unit.INSTANCE;
            }
        });
    }
}
