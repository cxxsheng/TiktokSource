package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new;

import X.AbstractC1649950sve;
import X.AbstractC1650750sww;
import X.InterfaceC1650740swv;
import android.net.Uri;
import bytekn.foundation.logger.Log;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPreloadSettingsKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.p010new.GiftPreloadResType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftPreloadManager {
    public static final HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> LIZ;
    public static final CompositeDisposable LIZIZ;
    public static final boolean LIZJ;

    static {
        HashMap<GiftPreloadResType, InterfaceC1650740swv<?>> map = new HashMap<>();
        LIZ = map;
        LIZIZ = new CompositeDisposable();
        LIZJ = ((Boolean) GiftPreloadSettingsKt.LJFF.getValue()).booleanValue();
        map.put(GiftPreloadResType.ITEM_LIST_DATA, new InterfaceC1650740swv<ItemListData>() { // from class: X.0sws
            public final LinkedList<ItemListData> LIZ = new LinkedList<>();

            @Override // X.InterfaceC1650740swv
            public final GiftPreloadResType resourceType() {
                return GiftPreloadResType.ITEM_LIST_DATA;
            }

            @Override // X.InterfaceC1650740swv
            public final void clear() {
                this.LIZ.clear();
            }

            @Override // X.InterfaceC1650740swv
            public final ItemListData LIZJ(AbstractC1650750sww cacheKey) {
                Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                return this.LIZ.poll();
            }

            @Override // X.InterfaceC1650740swv
            public final void LIZ(AbstractC1649950sve trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                for (int size = this.LIZ.size(); size < 500; size++) {
                    this.LIZ.add(new ItemListData());
                }
            }

            @Override // X.InterfaceC1650740swv
            public final boolean LIZIZ(AbstractC1649950sve trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                if (this.LIZ.size() > 500) {
                    return false;
                }
                if (!(trigger instanceof C1643980sm1) && !(trigger instanceof C1647800ssB)) {
                    return false;
                }
                return true;
            }
        });
        map.put(GiftPreloadResType.ICON_ANIMATOR_URI, new InterfaceC1650740swv<Uri>() { // from class: X.0swt
            public Uri LIZ;

            @Override // X.InterfaceC1650740swv
            public final void clear() {
                this.LIZ = null;
            }

            @Override // X.InterfaceC1650740swv
            public final GiftPreloadResType resourceType() {
                return GiftPreloadResType.ICON_ANIMATOR_URI;
            }

            @Override // X.InterfaceC1650740swv
            public final Uri LIZJ(AbstractC1650750sww cacheKey) {
                Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                return this.LIZ;
            }

            @Override // X.InterfaceC1650740swv
            public final void LIZ(AbstractC1649950sve trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                this.LIZ = ((C17AI) C1486800ogV.LIZ(C17AI.class)).hb("/gift/ttlive_gift_icon_rare_effect.webp");
            }

            @Override // X.InterfaceC1650740swv
            public final boolean LIZIZ(AbstractC1649950sve trigger) {
                Intrinsics.checkNotNullParameter(trigger, "trigger");
                if ((trigger instanceof C1643830slm) || this.LIZ != null) {
                    return false;
                }
                return true;
            }
        });
    }

    public static void LIZJ(InterfaceC1650740swv preloader) {
        Intrinsics.checkNotNullParameter(preloader, "preloader");
        LIZ.put(preloader.resourceType(), preloader);
    }

    public static void LIZLLL(InterfaceC1650740swv preloader) {
        Intrinsics.checkNotNullParameter(preloader, "preloader");
        LIZ.remove(preloader.resourceType());
    }

    public static Object LIZ(AbstractC1650750sww cacheKey) {
        InterfaceC1650740swv<?> interfaceC1650740swv;
        Object objLIZJ;
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        if (!LIZJ || (interfaceC1650740swv = LIZ.get(cacheKey.LIZIZ)) == null || (objLIZJ = interfaceC1650740swv.LIZJ(cacheKey)) == null) {
            return null;
        }
        return objLIZJ;
    }

    public static void LIZIZ(AbstractC1649950sve trigger) {
        InterfaceC1650740swv<?> interfaceC1650740swv;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (!LIZJ) {
            if (GiftPreloadSettingsKt.LIZIZ().LJ() && (interfaceC1650740swv = LIZ.get(GiftPreloadResType.GIFT_ICON)) != null && interfaceC1650740swv.LIZIZ(trigger)) {
                final ALambdaS557S0200000_32 aLambdaS557S0200000_32 = new ALambdaS557S0200000_32((InterfaceC1650740swv) interfaceC1650740swv, (InterfaceC1650740swv<?>) trigger, (AbstractC1649950sve) 26);
                RxUtilKt.LIZIZ(Single.fromCallable(new Callable() { // from class: X.01kq
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        aLambdaS557S0200000_32.invoke();
                        return Unit.INSTANCE;
                    }
                }).subscribeOn(Schedulers.computation()).subscribe(), LIZIZ);
                return;
            }
            return;
        }
        Collection<InterfaceC1650740swv<?>> collectionValues = LIZ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((InterfaceC1650740swv) obj).LIZIZ(trigger)) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            final ALambdaS557S0200000_32 aLambdaS557S0200000_322 = new ALambdaS557S0200000_32((InterfaceC1650740swv) it.next(), (InterfaceC1650740swv<?>) trigger, (AbstractC1649950sve) 27);
            RxUtilKt.LIZIZ(Single.fromCallable(new Callable() { // from class: X.01kq
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    aLambdaS557S0200000_322.invoke();
                    return Unit.INSTANCE;
                }
            }).subscribeOn(Schedulers.computation()).subscribe(), LIZIZ);
        }
        Log.INSTANCE.d("ttlive_gift_preload_new", "start preload, trigger=" + trigger);
    }
}
