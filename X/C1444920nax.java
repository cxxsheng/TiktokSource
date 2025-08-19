package X;

import com.bytedance.android.live.broadcast.preview.StartLiveEventViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetConfigLoader;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444920nax {
    public final StartLiveViewModel LIZ;
    public final EffectLivePreviewActivityProxy LIZIZ;
    public final StartLiveEventViewModel LIZJ;
    public final C1441700nVl LIZLLL;
    public final PreviewWidgetConfigLoader LJ;

    public C1444920nax(StartLiveScene startLiveScene, PreviewToolbarDataContext dataContext, StartLiveViewModel startLiveViewModel, EffectLivePreviewActivityProxy effectLivePreviewActivityProxy, StartLiveEventViewModel startLiveEventViewModel, boolean z) {
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Intrinsics.checkNotNullParameter(startLiveViewModel, "startLiveViewModel");
        this.LIZ = startLiveViewModel;
        this.LIZIZ = effectLivePreviewActivityProxy;
        this.LIZJ = startLiveEventViewModel;
        C1441700nVl c1441700nVl = new C1441700nVl(startLiveScene, dataContext, startLiveViewModel, effectLivePreviewActivityProxy, z);
        this.LIZLLL = c1441700nVl;
        this.LJ = new PreviewWidgetConfigLoader(c1441700nVl, dataContext);
    }
}
