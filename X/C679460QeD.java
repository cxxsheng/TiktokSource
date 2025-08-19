package X;

import X.C01J2;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.als.ui.UISlotComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaPriority;
import com.ss.android.ugc.aweme.tools.infini.core.container.AreaType;
import com.ss.android.ugc.aweme.tools.infini.core.container.PermanentType;
import com.ss.android.ugc.aweme.tools.infini.core.container.UIAreaManagerReason;
import com.ss.android.ugc.aweme.tools.infini.moment.bottom.InfiniMomentEditBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.moment.title.InfiniMomentEditTitleBarComponent$defaultStates$1;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0QeD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679460QeD extends UISlotComponent<InterfaceC383470Ety, C679480QeF, C01J2, C1247104na> implements InterfaceC680210QfQ, InterfaceC762870TpS {
    public static final /* synthetic */ KProperty<Object>[] i;
    public final AbstractC2274651Dts a;
    public final ObjectContainer b;
    public final int c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final Function0<C01J2> f;
    public final Function0<C1247104na> g;
    public final C679470QeE h;

    @Override // X.InterfaceC762870TpS
    public final C679470QeE LLIFFJFJJ() {
        return this.h;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C01J2> getDefaultStates() {
        return this.f;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<C1247104na> getSceneActions() {
        return this.g;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C679460QeD.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C679460QeD.class, "textStickerApi", "getTextStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C679460QeD.class, "activity", "getActivity()Landroid/app/Activity;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C679460QeD.class, "bottomBarComponent", "getBottomBarComponent()Lcom/ss/android/ugc/aweme/tools/infini/moment/bottom/InfiniMomentEditBottomBarComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        i = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLLZIL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        hide();
        return true;
    }

    @Override // X.InterfaceC762870TpS
    public final boolean LLLLIILLL(AbstractC1373430lje action, UIAreaManagerReason reason) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == UIAreaManagerReason.FirstActive) {
            show();
            View viewFindViewById = this.a.findViewById(this.c);
            if (viewFindViewById != null) {
                layoutParams = viewFindViewById.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C706770RhA.LJIILIIL(C2274291DtI.LJFF(this));
            return true;
        }
        show();
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C679460QeD(ObjectContainer diContainer, AbstractC2274651Dts parentScene) {
        super(parentScene);
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = parentScene;
        this.b = diContainer;
        this.c = R.id.e2j;
        C680170QfM.LIZ(diContainer, CreationData.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.e = C680170QfM.LIZIZ(diContainer, Activity.class);
        C680170QfM.LIZ(diContainer, InfiniMomentEditBottomBarComponent.class);
        this.f = (InfiniMomentEditTitleBarComponent$defaultStates$1) new Function0<C01J2>() { // from class: com.ss.android.ugc.aweme.tools.infini.moment.title.InfiniMomentEditTitleBarComponent$defaultStates$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C01J2 invoke() {
                return new C01J2(0);
            }
        };
        this.g = new ALambdaS847S0100000_16(this, 1048);
        this.h = new C679470QeE(AreaType.UNKNOWN, PermanentType.ENABLE, AreaPriority.DEFAULT);
    }
}
