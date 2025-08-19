package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C1646420spx;
import X.C971410bHE;
import X.InterfaceC21118217dp;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftMostlyUsedRepo;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftMostlyUsedDataStore extends BaseMVIDataStore<GiftMostlyUsedDataStore> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final GiftListPreLoadService e;
    public final GiftMostlyUsedRepo f;
    public final ReadOnlyProperty g;
    public final InterfaceC21118217dp h;
    public final Set<Long> i;
    public final Map<Long, Boolean> j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6552m;

    @Override // X.C07VH
    public final void onStart() {
    }

    public final InterfaceC21118217dp<GiftMostlyUsedDataStore, Boolean> LJIILIIL() {
        return (InterfaceC21118217dp) this.g.getValue(this, n[0]);
    }

    public final void LJIIIZ() {
        if (this.i.isEmpty() != LJIILJJIL()) {
            LIZLLL(null, new ALambdaS916S0100000_32(this, 423));
        }
    }

    public final boolean LJIIJJI() {
        if (C1646420spx.LJIIIIZZ().LIZIZ() && this.k) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJIILJJIL() {
        return ((Boolean) this.h.getValue(this, n[1])).booleanValue();
    }

    @Override // X.C07VH
    public final void onStop() {
        if (this.l != this.f6552m) {
            GiftListPreLoadService giftListPreLoadService = this.e;
            C971410bHE c971410bHE = GiftListPreLoadService.i;
            giftListPreLoadService.LIZIZ(18, null, null);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftMostlyUsedDataStore.class, "mostlyUsedEmpty", "getMostlyUsedEmpty()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftMostlyUsedDataStore.class, "_mostlyUsedEmpty", "get_mostlyUsedEmpty()Z", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final void LJIIZILJ(int i) {
        this.f6552m = i;
    }

    public final void LJIIIIZZ(long j) {
        this.i.add(Long.valueOf(j));
        LJIIIZ();
    }

    public final void LJIILLIIL(long j) {
        this.i.remove(Long.valueOf(j));
        LJIIIZ();
    }

    public final boolean LJIILL(long j) {
        Boolean bool = (Boolean) ((LinkedHashMap) this.j).get(Long.valueOf(j));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public GiftMostlyUsedDataStore(GiftListPreLoadService giftListPreloadService, GiftMostlyUsedRepo giftMostlyUsedRepo) {
        Intrinsics.checkNotNullParameter(giftListPreloadService, "giftListPreloadService");
        Intrinsics.checkNotNullParameter(giftMostlyUsedRepo, "giftMostlyUsedRepo");
        this.e = giftListPreloadService;
        this.f = giftMostlyUsedRepo;
        this.g = LJFF(Boolean.FALSE).LIZ().LIZ(n[0]);
        this.h = LJIILIIL();
        this.i = new LinkedHashSet();
        this.j = new LinkedHashMap();
    }

    public final void LJIIJ(int i, int i2, long j) {
        this.f.LIZIZ(i, i2, j);
    }
}
