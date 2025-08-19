package X;

import android.view.View;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.exit.v2.ExitActionDescriptorType;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS107S0400000_29;
import kotlin.jvm.internal.ALambdaS303S0300000_29;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0m3a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1385790m3a implements Function1<C1385760m3X, C1385760m3X>, InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] c;
    public final ObjectContainer a;
    public final C680150QfK b;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final CreationData LIZ() {
        return (CreationData) this.b.getValue(this, c[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1385790m3a.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl);
        c = new KProperty[]{propertyReference1Impl};
    }

    public C1385790m3a(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // kotlin.jvm.functions.Function1
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final C1385760m3X invoke(C1385760m3X originExitActionDescriptor) {
        C1385820m3d c1385820m3d;
        Intrinsics.checkNotNullParameter(originExitActionDescriptor, "originExitActionDescriptor");
        CreativeMonitorExperiment.LJII("close_video_edit_page", new ALambdaS489S0200000_16(LIZ(), this.a, 360));
        ExitActionDescriptorType exitActionDescriptorType = originExitActionDescriptor.LIZ;
        if (exitActionDescriptorType == ExitActionDescriptorType.DoAction && (c1385820m3d = originExitActionDescriptor.LIZJ) != null) {
            ALambdaS303S0300000_29 aLambdaS303S0300000_29 = new ALambdaS303S0300000_29((Function0) c1385820m3d.LIZ, (Function0<Unit>) this, (C1385790m3a) originExitActionDescriptor, (C1385760m3X) 27);
            String actionKey = originExitActionDescriptor.LIZJ.LIZIZ;
            Intrinsics.checkNotNullParameter(actionKey, "actionKey");
            return C1385760m3X.LIZ(originExitActionDescriptor, null, new C1385820m3d(aLambdaS303S0300000_29, actionKey), null, 11);
        }
        if (exitActionDescriptorType != ExitActionDescriptorType.ShowExitDialog || originExitActionDescriptor.LIZLLL == null) {
            return originExitActionDescriptor;
        }
        CreationData creationDataLIZ = LIZ();
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        C1385810m3c c1385810m3cLIZJ = C1385800m3b.LIZJ(originExitActionDescriptor);
        if (c1385810m3cLIZJ != null) {
            Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
            C1385800m3b.LIZIZ(c1385810m3cLIZJ, eventJsonBuilderNewBuilder);
            C1385800m3b.LIZ(creationDataLIZ, eventJsonBuilderNewBuilder);
            CreativeMonitorExperiment.LJII("infini_return_sheet_show", new ALambdaS893S0100000_9(eventJsonBuilderNewBuilder.build(), 927));
        }
        C1385750m3W c1385750m3W = originExitActionDescriptor.LIZLLL;
        C0S0W c0s0w = c1385750m3W.LIZ;
        List<C0S0Y> list = c0s0w.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (C0S0Y c0s0yLIZ : list) {
            Function1<View, Unit> function1 = c0s0yLIZ.LJ;
            if (function1 != null) {
                c0s0yLIZ = C0S0Y.LIZ(c0s0yLIZ, null, new ALambdaS107S0400000_29((Function1) function1, (Function1<? super View, Unit>) this, (C1385790m3a) originExitActionDescriptor, (C1385760m3X) c0s0yLIZ, (C0S0Y) 16), 15);
            }
            arrayList.add(c0s0yLIZ);
        }
        return C1385760m3X.LIZ(originExitActionDescriptor, null, null, C1385750m3W.LIZ(c1385750m3W, new C0S0W(arrayList, c0s0w.LIZIZ), null, null, 6), 7);
    }
}
