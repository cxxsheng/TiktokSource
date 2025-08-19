package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.locallife.aweme.groupon.basic.utils.NearbyExtensionUtils;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.ModuleName;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.PreloadMediator;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadTriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.NearbyC2FeedData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardSubType;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2DynamicCard;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0bML, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974580bML extends AbstractC974570bMK {
    public RunnableC974630bMQ LJ;

    public C974580bML() {
        PreloadMediator preloadMediator = this.LIZIZ;
        InterfaceC974790bMg interfaceC974790bMg = new InterfaceC974790bMg() { // from class: X.0bMM
            @Override // X.InterfaceC974790bMg
            public final void LIZ(PreloadTriggerType triggerType) {
                Intrinsics.checkNotNullParameter(triggerType, "triggerType");
                this.LIZ.LIZLLL = false;
            }

            @Override // X.InterfaceC974790bMg
            public final void LIZIZ(PreloadTriggerType triggerType) {
                Intrinsics.checkNotNullParameter(triggerType, "triggerType");
                RunnableC974630bMQ runnableC974630bMQ = this.LIZ.LJ;
                if (runnableC974630bMQ != null) {
                    runnableC974630bMQ.LIZ();
                }
            }
        };
        preloadMediator.getClass();
        ((ArrayList) preloadMediator.LIZIZ).add(interfaceC974790bMg);
    }

    @Override // X.AbstractC974570bMK
    public final boolean LIZ() {
        C974760bMd c974760bMdLIZ;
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
        if (!UtilsKt.LJ() || (c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) == null || c974760bMdLIZ.LJIIL() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC974570bMK
    public final void LIZIZ() {
        final Activity activity;
        long jLJJIJIL;
        Lifecycle lifecycle;
        Collection cardList;
        C974760bMd c974760bMdLIZ;
        int iLJIJI;
        List<C968040bBn> listLJJIJIIJIL;
        Object next;
        String strLJ;
        String schema;
        List<C968040bBn> listLJJIJIIJI;
        Object next2;
        int iIntValue;
        String schema2;
        Integer numValueOf;
        NearbyC2DynamicCard nearbyC2DynamicCard;
        NearbyC2DynamicCard nearbyC2DynamicCard2;
        Lazy lazy = UtilsKt.LIZ;
        Object mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if ((mainActivityLifecycleOwner instanceof Activity) && (activity = (Activity) mainActivityLifecycleOwner) != null && !activity.isDestroyed() && !activity.isFinishing()) {
            NearbyPageType nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            NearbyExtensionUtils.LIZ.getClass();
            if (NearbyExtensionUtils.LJIILJJIL(nearbyPageType)) {
                C974830bMk c974830bMk = C974340bLx.LIZJ;
                NearbyC2FeedData<NearbyC2CardData> nearbyC2FeedDataLIZJ = c974830bMk.LIZJ(nearbyPageType);
                List<NearbyC2CardData> listLIZIZ = c974830bMk.LIZIZ(nearbyPageType);
                if (listLIZIZ != null) {
                    for (NearbyC2CardData nearbyC2CardData : listLIZIZ) {
                        C974340bLx c974340bLx = C974340bLx.LIZ;
                        C974760bMd c974760bMdLIZ2 = NearbyC2LynxPreloadExp.LIZ();
                        if (c974760bMdLIZ2 != null) {
                            listLJJIJIIJI = c974760bMdLIZ2.LJJIJIIJI();
                        } else {
                            listLJJIJIIJI = null;
                        }
                        Iterator it = ((ArrayList) C974340bLx.LIZLLL(nearbyPageType, listLJJIJIIJI)).iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next2 = it.next();
                                C968030bBm c968030bBm = (C968030bBm) next2;
                                if (nearbyC2CardData != null && (nearbyC2DynamicCard2 = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                                    schema2 = nearbyC2DynamicCard2.getSchema();
                                } else {
                                    schema2 = null;
                                }
                                if (Intrinsics.areEqual(schema2, c968030bBm.LJ())) {
                                    if (nearbyC2CardData != null && (nearbyC2DynamicCard = nearbyC2CardData.getNearbyC2DynamicCard()) != null) {
                                        numValueOf = Integer.valueOf(nearbyC2DynamicCard.getCardType());
                                    } else {
                                        numValueOf = null;
                                    }
                                    if (Intrinsics.areEqual(numValueOf, c968030bBm.LIZ())) {
                                        break;
                                    }
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        C968030bBm c968030bBm2 = (C968030bBm) next2;
                        if (c968030bBm2 != null) {
                            String strLJ2 = c968030bBm2.LJ();
                            Integer numLIZ = c968030bBm2.LIZ();
                            if (numLIZ != null) {
                                iIntValue = numLIZ.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (strLJ2 != null && strLJ2.length() != 0) {
                                ModuleName moduleName = ModuleName.DIAMOND;
                                Object obj = linkedHashMap.get(strLJ2);
                                if (obj == null) {
                                    obj = 0;
                                }
                                arrayList.add(new C974600bMN(moduleName, strLJ2, ((Number) obj).intValue(), iIntValue));
                                Object obj2 = linkedHashMap.get(strLJ2);
                                if (obj2 == null) {
                                    obj2 = 0;
                                }
                                linkedHashMap.put(strLJ2, Integer.valueOf(((Number) obj2).intValue() + 1));
                            }
                        }
                    }
                }
                if (nearbyC2FeedDataLIZJ != null && (cardList = nearbyC2FeedDataLIZJ.getCardList()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj3 : cardList) {
                        if (!Intrinsics.areEqual(((NearbyC2CardData) obj3).getCardSubType(), NearbyC2CardSubType.DiamondLynxCard.getSubType())) {
                            arrayList2.add(obj3);
                        }
                    }
                    if (arrayList2.size() > 0 && (c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ()) != null && c974760bMdLIZ.LJIJI() > 0 && arrayList2 != null) {
                        int size = arrayList2.size();
                        C974760bMd c974760bMdLIZ3 = NearbyC2LynxPreloadExp.LIZ();
                        if (c974760bMdLIZ3 != null) {
                            iLJIJI = c974760bMdLIZ3.LJIJI();
                        } else {
                            iLJIJI = 0;
                        }
                        List<NearbyC2CardData> listSubList = arrayList2.subList(0, RangesKt___RangesKt.coerceAtMost(size, iLJIJI));
                        if (listSubList != null) {
                            for (NearbyC2CardData nearbyC2CardData2 : listSubList) {
                                C974340bLx c974340bLx2 = C974340bLx.LIZ;
                                C974760bMd c974760bMdLIZ4 = NearbyC2LynxPreloadExp.LIZ();
                                if (c974760bMdLIZ4 != null) {
                                    listLJJIJIIJIL = c974760bMdLIZ4.LJJIJIIJIL();
                                } else {
                                    listLJJIJIIJIL = null;
                                }
                                Iterator it2 = ((ArrayList) C974340bLx.LIZLLL(nearbyPageType, listLJJIJIIJIL)).iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        C968030bBm c968030bBm3 = (C968030bBm) next;
                                        NearbyC2DynamicCard nearbyC2DynamicCard3 = nearbyC2CardData2.getNearbyC2DynamicCard();
                                        if (nearbyC2DynamicCard3 != null) {
                                            schema = nearbyC2DynamicCard3.getSchema();
                                        } else {
                                            schema = null;
                                        }
                                        if (Intrinsics.areEqual(schema, c968030bBm3.LJ())) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                C968030bBm c968030bBm4 = (C968030bBm) next;
                                if (c968030bBm4 != null && (strLJ = c968030bBm4.LJ()) != null) {
                                    ModuleName moduleName2 = ModuleName.FEEDS;
                                    Object obj4 = linkedHashMap.get(strLJ);
                                    if (obj4 == null) {
                                        obj4 = 0;
                                    }
                                    arrayList.add(new C974600bMN(moduleName2, strLJ, ((Number) obj4).intValue(), 0));
                                    Object obj5 = linkedHashMap.get(strLJ);
                                    if (obj5 == null) {
                                        obj5 = 0;
                                    }
                                    linkedHashMap.put(strLJ, Integer.valueOf(((Number) obj5).intValue() + 1));
                                }
                            }
                        }
                    }
                }
                arrayList.addAll(UtilsKt.LIZ(nearbyPageType, linkedHashMap));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("冷启预加载的配置：");
                sb.append(arrayList);
                UtilsKt.LJFF(StringBuilderCache.release(sb));
            }
            TriggerAction triggerAction = TriggerAction.APPIDLE;
            C974760bMd c974760bMdLIZ5 = NearbyC2LynxPreloadExp.LIZ();
            if (c974760bMdLIZ5 != null) {
                jLJJIJIL = c974760bMdLIZ5.LJJIJIL();
            } else {
                jLJJIJIL = 0;
            }
            RunnableC974630bMQ runnableC974630bMQ = new RunnableC974630bMQ(activity, nearbyPageType, arrayList, triggerAction, jLJJIJIL, true, true, true, C974340bLx.LIZLLL);
            this.LJ = runnableC974630bMQ;
            runnableC974630bMQ.LIZJ();
            this.LIZJ = true;
            LifecycleOwner mainActivityLifecycleOwner2 = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
            if (mainActivityLifecycleOwner2 != null && (lifecycle = mainActivityLifecycleOwner2.getLifecycle()) != null) {
                lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0bMC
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
                        RunnableC974630bMQ runnableC974630bMQ2 = this.a.LJ;
                        if (runnableC974630bMQ2 != null) {
                            runnableC974630bMQ2.LIZ();
                        }
                        this.a.LJ = null;
                        C974340bLx c974340bLx3 = C974340bLx.LIZ;
                        C974340bLx.LIZLLL.LIZJ(activity, NearbyPageType.TAB_GROUP_BUY);
                    }
                });
            }
        }
    }
}
