package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesActivePlayMob;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tJN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664660tJN extends HorizonSlidesActivePlayMob {
    public boolean G;

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesActivePlayMob, com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob, X.InterfaceC1661570tEO
    public final void LJI() {
        LJIJJLI(true);
    }

    @Override // com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesActivePlayMob, com.bytedance.ies.ugc.aweme.photos.detail.slides.mob.horizon.HorizonSlidesAbsPlayMob, X.InterfaceC1661570tEO
    public final void unbind() {
        super.unbind();
        if (this.G) {
            this.G = false;
            LJIJJLI(false);
        }
    }

    public final void LJIJJLI(boolean z) {
        C1664690tJQ c1664690tJQLJIJI = LJIJI();
        if (c1664690tJQLJIJI != null && !c1664690tJQLJIJI.LIZJ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPhotoFinish: video: ");
            sb.append(this.G);
            sb.append(", timer: ");
            sb.append(c1664690tJQLJIJI.LIZ.LIZIZ());
            LJIIL(StringBuilderCache.release(sb));
            if (this.G && c1664690tJQLJIJI.LIZ.LIZIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPhotoFinish: byTimer = ");
                sb2.append(z);
                LJJIJIIJI(c1664690tJQLJIJI, StringBuilderCache.release(sb2));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1664660tJN(ViewGroup container, CommonHorizonParams params, ICommonHorizonView photosView, HorizonEnterFrom enterFrom) {
        super(container, params, photosView, enterFrom);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(photosView, "photosView");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
    }
}
