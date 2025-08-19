package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.ModuleName;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadTriggerType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bMG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974530bMG extends AbstractC974560bMJ {
    public RunnableC974660bMT LJ;

    @Override // X.AbstractC974560bMJ
    public final boolean LIZ() {
        if (!this.LIZLLL) {
            Lazy lazy = UtilsKt.LIZ;
            return false;
        }
        if (this.LIZJ) {
            Lazy lazy2 = UtilsKt.LIZ;
            return false;
        }
        if (this.LIZIZ.LIZ(PreloadTriggerType.ENTER_PAGE)) {
            Lazy lazy3 = UtilsKt.LIZ;
            return false;
        }
        if (!((Boolean) UtilsKt.LIZIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC974560bMJ
    public final void LIZIZ() {
        final Activity activity;
        long jLJJIJIL;
        Lifecycle lifecycle;
        ArrayList arrayList;
        ArrayList arrayList2;
        List<C968040bBn> listLJJIIZ;
        ArrayList arrayList3;
        Lazy lazy = UtilsKt.LIZ;
        Object mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        List<C968040bBn> listLJJIIZI = null;
        if ((mainActivityLifecycleOwner instanceof Activity) && (activity = (Activity) mainActivityLifecycleOwner) != null && !activity.isDestroyed() && !activity.isFinishing()) {
            NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
            ArrayList arrayList4 = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (nearbyPageType != NearbyPageType.TAB_NEARBY) {
                Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
                if (!UtilsKt.LIZJ()) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList();
                    if (!UtilsKt.LIZJ()) {
                        arrayList2 = new ArrayList();
                    } else {
                        arrayList2 = new ArrayList();
                        C974340bLx c974340bLx = C974340bLx.LIZ;
                        C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
                        if (c974760bMdLIZ != null) {
                            listLJJIIZ = c974760bMdLIZ.LJJIIZ();
                        } else {
                            listLJJIIZ = null;
                        }
                        Iterator it = ((ArrayList) C974340bLx.LIZLLL(nearbyPageType, listLJJIIZ)).iterator();
                        while (it.hasNext()) {
                            arrayList2.addAll(UtilsKt.LIZIZ(linkedHashMap, ModuleName.DIAMOND, (C968030bBm) it.next()));
                        }
                    }
                    arrayList.addAll(arrayList2);
                    if (!UtilsKt.LIZJ()) {
                        arrayList3 = new ArrayList();
                    } else {
                        arrayList3 = new ArrayList();
                        C974340bLx c974340bLx2 = C974340bLx.LIZ;
                        C974760bMd c974760bMdLIZ2 = NearbyC2LynxPreloadExp.LIZ();
                        if (c974760bMdLIZ2 != null) {
                            listLJJIIZI = c974760bMdLIZ2.LJJIIZI();
                        }
                        Iterator it2 = ((ArrayList) C974340bLx.LIZLLL(nearbyPageType, listLJJIIZI)).iterator();
                        while (it2.hasNext()) {
                            arrayList3.addAll(UtilsKt.LIZIZ(linkedHashMap, ModuleName.FEEDS, (C968030bBm) it2.next()));
                        }
                    }
                    arrayList.addAll(arrayList3);
                }
                arrayList4.addAll(arrayList);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("冷启预创建的配置：");
                sb.append(arrayList4);
                UtilsKt.LJFF(StringBuilderCache.release(sb));
            }
            TriggerAction triggerAction = TriggerAction.APPIDLE;
            C974760bMd c974760bMdLIZ3 = NearbyC2LynxPreloadExp.LIZ();
            if (c974760bMdLIZ3 != null) {
                jLJJIJIL = c974760bMdLIZ3.LJJIJIL();
            } else {
                jLJJIJIL = 0;
            }
            RunnableC974660bMT runnableC974660bMT = new RunnableC974660bMT(activity, nearbyPageType, arrayList4, triggerAction, jLJJIJIL, true, false, C974340bLx.LJ);
            this.LJ = runnableC974660bMT;
            runnableC974660bMT.LIZIZ();
            this.LIZJ = true;
            LifecycleOwner mainActivityLifecycleOwner2 = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner2 != null && (lifecycle = mainActivityLifecycleOwner2.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0bMD
                    @OnLifecycleEvent(Lifecycle.Event.ON_START)
                    public final void onStart() {
                    }

                    @Override // androidx.lifecycle.LifecycleEventObserver
                    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                        if (event == Lifecycle.Event.ON_START) {
                            onStart();
                        } else if (event == Lifecycle.Event.ON_DESTROY) {
                            onDestroy();
                        }
                    }

                    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                    public final void onDestroy() {
                        Lazy lazy2 = UtilsKt.LIZ;
                        RunnableC974660bMT runnableC974660bMT2 = this.a.LJ;
                        if (runnableC974660bMT2 != null) {
                            runnableC974660bMT2.LIZ();
                        }
                        this.a.LJ = null;
                        C974340bLx c974340bLx3 = C974340bLx.LIZ;
                        C974340bLx.LJ.LJ(activity, NearbyPageType.TAB_GROUP_BUY);
                    }
                });
            }
        }
    }

    public C974530bMG(C781840Uex c781840Uex) {
        super(c781840Uex);
    }
}
