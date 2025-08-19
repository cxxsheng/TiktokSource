package X;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.performance.PerfStepMonitor;
import com.ss.android.ugc.aweme.sticker.mob.IStickerMob;
import com.ss.android.ugc.aweme.sticker.presenter.IStickerModule;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697270RGo implements InterfaceC697190RGg, InterfaceC680210QfQ {
    public final ObjectContainer a;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public C697270RGo(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
    }

    @Override // X.InterfaceC697190RGg
    public final C1825270xUQ LIZ(AppCompatActivity activity, FrameLayout rootContainer, LifecycleOwner lifecycleOwner, FragmentManager fragmentManager) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(rootContainer, "rootContainer");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        PerfStepMonitor.LIZ.path("creative_tools_pref_path_effect_record_first_frame", AFLambdaS371S0000000_16.get$arr$(372));
        IStickerModule iStickerModule = (IStickerModule) this.a.LJII(null, C0RHL.class);
        return C0RRL.LJ((C1826370xWC) this.a.LJII(null, C1826370xWC.class), iStickerModule.B(), iStickerModule.z(), (C0GDR) this.a.LJII(null, C0GDR.class), (IStickerMob) this.a.LJII(null, IStickerMob.class), this.a).LIZ(activity, rootContainer, lifecycleOwner, fragmentManager);
    }
}
