package X;

import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.preview.widgetloadstrategy.PreviewWidgetConfigLoaderNew;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444860nar {
    public final StartLiveScene LIZ;
    public WidgetManager LIZIZ;
    public PreviewToolbarDataContext LIZJ;
    public C1444920nax LIZLLL;
    public final HashMap<String, WeakReference<Widget>> LJ;
    public PreviewWidgetConfigLoaderNew LJFF;

    public final void LIZ() {
        long jLongValue;
        long jLongValue2;
        final long jLongValue3;
        final C1444920nax c1444920nax = this.LIZLLL;
        if (c1444920nax == null) {
            return;
        }
        C1441700nVl c1441700nVl = c1444920nax.LIZLLL;
        LiveMode liveModeLIZLLL = this.LIZ.LIZLLL();
        if (liveModeLIZLLL == null) {
            liveModeLIZLLL = LiveMode.VIDEO;
        }
        List<InterfaceC1444970nb2> listLIZ = c1441700nVl.LIZ(liveModeLIZLLL);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1444930nay((InterfaceC1444970nb2) it.next()));
        }
        ArrayList<C0QKV<? extends Widget>> arrayList2 = C1445200nbP.LIZJ;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator<C0QKV<? extends Widget>> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new C0QKU(it2.next()));
        }
        List<? extends C0QKM> listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList3);
        C1441700nVl c1441700nVl2 = c1444920nax.LIZLLL;
        LiveMode liveModeLIZLLL2 = this.LIZ.LIZLLL();
        if (liveModeLIZLLL2 == null) {
            liveModeLIZLLL2 = LiveMode.VIDEO;
        }
        List<InterfaceC1444970nb2> listLIZIZ = c1441700nVl2.LIZIZ(liveModeLIZLLL2);
        final ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator<T> it3 = listLIZIZ.iterator();
        while (it3.hasNext()) {
            arrayList4.add(new C1444930nay((InterfaceC1444970nb2) it3.next()));
        }
        C1441530nVU c1441530nVU = C1441530nVU.LIZ;
        Long lLJ = c1441530nVU.getValue().LJ();
        final long jLongValue4 = 500;
        if (lLJ != null) {
            jLongValue = lLJ.longValue();
        } else {
            jLongValue = 500;
        }
        Long lLIZ = c1441530nVU.getValue().LIZ();
        if (lLIZ != null) {
            jLongValue2 = lLIZ.longValue();
        } else {
            jLongValue2 = 300;
        }
        Long lLJI = c1441530nVU.getValue().LJI();
        if (lLJI != null) {
            jLongValue4 = lLJI.longValue();
        }
        Long lLIZIZ = c1441530nVU.getValue().LIZIZ();
        if (lLIZIZ != null) {
            jLongValue3 = lLIZIZ.longValue();
        } else {
            jLongValue3 = 0;
        }
        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew = this.LJFF;
        if (previewWidgetConfigLoaderNew == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
            previewWidgetConfigLoaderNew = null;
        }
        previewWidgetConfigLoaderNew.LIZIZ(listPlus, this.LIZ, jLongValue, jLongValue2, new Runnable() { // from class: X.0naw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALogger.i("PreviewWidgetConfigLoaderNew", "start load pOtherList");
                PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew2 = this.a.LJFF;
                if (previewWidgetConfigLoaderNew2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                    previewWidgetConfigLoaderNew2 = null;
                }
                List<C1444930nay> list = arrayList4;
                final C1444860nar c1444860nar = this.a;
                StartLiveScene startLiveScene = c1444860nar.LIZ;
                long j = jLongValue4;
                long j2 = jLongValue3;
                final C1444920nax c1444920nax2 = c1444920nax;
                previewWidgetConfigLoaderNew2.LIZIZ(list, startLiveScene, j, j2, new Runnable() { // from class: X.0nav
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        PreviewToolbarDataContext previewToolbarDataContext = c1444860nar.LIZJ;
                        if (previewToolbarDataContext != null) {
                            previewToolbarDataContext.LJIILLIIL();
                        }
                        ALogger.i("PreviewWidgetConfigLoaderNew", "start load end widget");
                        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew3 = c1444860nar.LJFF;
                        if (previewWidgetConfigLoaderNew3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                            previewWidgetConfigLoaderNew3 = null;
                        }
                        c1444920nax2.LIZLLL.getClass();
                        previewWidgetConfigLoaderNew3.LIZIZ(CollectionsKt__CollectionsKt.arrayListOf(new C1444930nay(new C1439260nRp())), c1444860nar.LIZ, 0L, 0L, null);
                    }
                });
            }
        });
    }

    public C1444860nar(StartLiveScene sceneContext) {
        Intrinsics.checkNotNullParameter(sceneContext, "sceneContext");
        this.LIZ = sceneContext;
        this.LJ = new HashMap<>();
    }

    public final void LIZIZ(final Function0<Unit> onFinishAction) {
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(onFinishAction, "onFinishAction");
        final C1444920nax c1444920nax = this.LIZLLL;
        if (c1444920nax == null) {
            return;
        }
        ArrayList<C0QKV<? extends Widget>> arrayList = C1445200nbP.LIZJ;
        ArrayList arrayList2 = new ArrayList();
        Iterator<C0QKV<? extends Widget>> it = arrayList.iterator();
        while (it.hasNext()) {
            C0QKV<? extends Widget> next = it.next();
            if (!Intrinsics.areEqual(next.LIZ, "PreviewPOIWidget")) {
                arrayList2.add(next);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(new C0QKU((C0QKV) it2.next()));
        }
        C1441700nVl c1441700nVl = c1444920nax.LIZLLL;
        LiveMode liveModeLIZLLL = this.LIZ.LIZLLL();
        if (liveModeLIZLLL == null) {
            liveModeLIZLLL = LiveMode.VIDEO;
        }
        List<InterfaceC1444970nb2> listLIZIZ = c1441700nVl.LIZIZ(liveModeLIZLLL);
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
        Iterator<T> it3 = listLIZIZ.iterator();
        while (it3.hasNext()) {
            arrayList4.add(new C1444930nay((InterfaceC1444970nb2) it3.next()));
        }
        List<? extends C0QKM> listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList4);
        C1441530nVU c1441530nVU = C1441530nVU.LIZ;
        Long lLJI = c1441530nVU.getValue().LJI();
        if (lLJI != null) {
            jLongValue = lLJI.longValue();
        } else {
            jLongValue = 500;
        }
        Long lLIZIZ = c1441530nVU.getValue().LIZIZ();
        if (lLIZIZ != null) {
            jLongValue2 = lLIZIZ.longValue();
        } else {
            jLongValue2 = 0;
        }
        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew = this.LJFF;
        if (previewWidgetConfigLoaderNew == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
            previewWidgetConfigLoaderNew = null;
        }
        previewWidgetConfigLoaderNew.LIZIZ(listPlus, this.LIZ, jLongValue, jLongValue2, new Runnable() { // from class: X.0nau
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PreviewToolbarDataContext previewToolbarDataContext = this.a.LIZJ;
                if (previewToolbarDataContext != null) {
                    previewToolbarDataContext.LJIILLIIL();
                }
                ALogger.i("PreviewWidgetConfigLoaderNew", "start load end widget");
                PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew2 = this.a.LJFF;
                if (previewWidgetConfigLoaderNew2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
                    previewWidgetConfigLoaderNew2 = null;
                }
                c1444920nax.LIZLLL.getClass();
                previewWidgetConfigLoaderNew2.LIZIZ(CollectionsKt__CollectionsKt.arrayListOf(new C1444930nay(new C1439260nRp())), this.a.LIZ, 0L, 0L, null);
                onFinishAction.invoke();
            }
        });
    }

    public final void LIZJ(final Function0<Unit> onFinishAction) {
        long jLongValue;
        long jLongValue2;
        Intrinsics.checkNotNullParameter(onFinishAction, "onFinishAction");
        C1444920nax c1444920nax = this.LIZLLL;
        if (c1444920nax == null) {
            return;
        }
        C1441700nVl c1441700nVl = c1444920nax.LIZLLL;
        LiveMode liveModeLIZLLL = this.LIZ.LIZLLL();
        if (liveModeLIZLLL == null) {
            liveModeLIZLLL = LiveMode.VIDEO;
        }
        List<InterfaceC1444970nb2> listLIZ = c1441700nVl.LIZ(liveModeLIZLLL);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZ, 10));
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1444930nay((InterfaceC1444970nb2) it.next()));
        }
        ArrayList<C0QKV<? extends Widget>> arrayList2 = C1445200nbP.LIZJ;
        ArrayList arrayList3 = new ArrayList();
        Iterator<C0QKV<? extends Widget>> it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            C0QKV<? extends Widget> next = it2.next();
            if (Intrinsics.areEqual(next.LIZ, "PreviewPOIWidget")) {
                arrayList3.add(next);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(new C0QKU((C0QKV) it3.next()));
        }
        List<? extends C0QKM> listPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList, (Iterable) arrayList4);
        C1441530nVU c1441530nVU = C1441530nVU.LIZ;
        Long lLJ = c1441530nVU.getValue().LJ();
        if (lLJ != null) {
            jLongValue = lLJ.longValue();
        } else {
            jLongValue = 500;
        }
        Long lLIZ = c1441530nVU.getValue().LIZ();
        if (lLIZ != null) {
            jLongValue2 = lLIZ.longValue();
        } else {
            jLongValue2 = 300;
        }
        PreviewWidgetConfigLoaderNew previewWidgetConfigLoaderNew = this.LJFF;
        if (previewWidgetConfigLoaderNew == null) {
            Intrinsics.throwUninitializedPropertyAccessException("componentLoader");
            previewWidgetConfigLoaderNew = null;
        }
        previewWidgetConfigLoaderNew.LIZIZ(listPlus, this.LIZ, jLongValue, jLongValue2, new Runnable() { // from class: X.0nb0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALogger.i("PreviewWidgetConfigLoaderNew", "new load p0 end");
                onFinishAction.invoke();
            }
        });
    }
}
