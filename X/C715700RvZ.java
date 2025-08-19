package X;

import androidx.lifecycle.Lifecycle;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.gamora.editor.cutmusic.EditMusicCutViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0RvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715700RvZ extends UiComponent<EditMusicCutViewModel> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] s;
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final C680150QfK f2099m;
    public InterfaceC715670RvW n;
    public final int o;
    public final Lazy p;
    public final C714540Rth q;
    public final Function1<Lifecycle, EditMusicCutViewModel> r;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditMusicCutViewModel> x0() {
        return this.r;
    }

    public final InterfaceC716520Rwt D0() {
        return (InterfaceC716520Rwt) this.j.getValue();
    }

    public final VideoPublishEditModel E0() {
        return (VideoPublishEditModel) this.f2099m.getValue(this, s[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C715700RvZ.class, "mModel", "getMModel()Lcom/ss/android/ugc/aweme/shortvideo/edit/VideoPublishEditModel;", 0);
        Reflection.property1(propertyReference1Impl);
        s = new KProperty[]{propertyReference1Impl};
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x016a  */
    @Override // com.bytedance.ui_component.UiComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void B0() {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C715700RvZ.B0():void");
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0Rth] */
    public C715700RvZ(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ojy;
        this.j = GamoraAlsExtKt.LIZ(this, InterfaceC716520Rwt.class);
        this.k = GamoraAlsExtKt.LIZ(this, InterfaceC716750RxG.class);
        this.l = GamoraAlsExtKt.LIZIZ(this, InterfaceC730710Seg.class);
        this.f2099m = C680170QfM.LIZ(diContainer, VideoPublishEditModel.class);
        this.o = 60000;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 891));
        this.q = new InterfaceC730860Sev() { // from class: X.0Rth
            @Override // X.InterfaceC730860Sev
            public final void LIZ(int i) {
                C0S1H c0s1h;
                if (i == 0 && (c0s1h = (C0S1H) this.LIZ.D0().Ll().getValue()) != null) {
                    c0s1h.play();
                }
            }
        };
        this.r = new ALambdaS901S0100000_17(this, 791);
    }
}
