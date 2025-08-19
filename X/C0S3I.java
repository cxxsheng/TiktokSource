package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.aweme.shortvideo.subtitle.EditSubtitleScene;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleWorker;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.subtitle.EditSubtitleViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0S3I, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S3I extends UiComponent<EditSubtitleViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] o;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final C680150QfK k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final SubtitleWorker f2133m;
    public final Function1<Lifecycle, EditSubtitleViewModel> n;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditSubtitleViewModel> x0() {
        return this.n;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        ((EditSubtitleScene) this.l.getValue()).LLLLLZL(false);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S3I.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        o = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        if (this.j.getValue() != null) {
            ((EditSubtitleScene) this.l.getValue()).LLLLLZL(true);
        }
    }

    public C0S3I(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ojy;
        AVPerformance.a.step("av_video_edit_first_frame", "EditSubtitleComponent#init");
        this.j = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.k = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1031));
        this.f2133m = new SubtitleWorker(diContainer);
        this.n = new ALambdaS901S0100000_17(this, 858);
    }
}
