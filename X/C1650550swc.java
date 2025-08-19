package X;

import android.content.res.Configuration;
import com.bytedance.android.live.room.api.screenrotation.api.IScreenRotateService;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0swc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650550swc implements InterfaceC1650920sxD {
    public boolean a;
    public final PublishSubject<Configuration> b;
    public final C1650560swd c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        IScreenRotateService iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class);
        if (iScreenRotateService != null) {
            iScreenRotateService.unregisterOnGlobalConfigChanged(this.c);
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0swd] */
    public C1650550swc() {
        PublishSubject<Configuration> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        this.c = new C07N6() { // from class: X.0swd
            @Override // X.C07N6
            public final void LIZIZ(int i) {
            }

            @Override // X.C07N6
            public final void LIZ(Configuration newConfig) {
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                this.LIZ.b.onNext(newConfig);
            }
        };
    }

    @Override // X.InterfaceC1650920sxD
    public final PublishSubject MX0() {
        if (!this.a) {
            this.a = true;
            IScreenRotateService iScreenRotateService = (IScreenRotateService) ServiceManager.getService(IScreenRotateService.class);
            if (iScreenRotateService != null) {
                iScreenRotateService.registerGlobalOnConfigChanged(this.c);
            }
        }
        return this.b;
    }
}
