package com.bytedance.android.livesdk.gift.platform.business.effect.atmosphere;

import X.C07VH;
import X.C1644670sn8;
import X.C17Z2;
import X.C21103217bP;
import X.C21116817db;
import X.C21117317dg;
import X.InterfaceC1162304Zu;
import X.InterfaceC21118217dp;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.internal.MVIBindingImpl;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.message.model.IAtmosphereEffectMessage;
import com.bytedance.android.scope.ScopeManager;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS70S1300000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class AtmosphereDataStore extends BaseMVIDataStore<AtmosphereDataStore> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final GiftScope e;
    public final ReadOnlyProperty f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;
    public MVIBindingImpl j;
    public AtmosphereFacade k;
    public final InterfaceC21118217dp l;

    /* renamed from: m, reason: collision with root package name */
    public final InterfaceC21118217dp f6508m;

    @Override // X.C07VH
    public final void onStart() {
    }

    public final InterfaceC21118217dp<AtmosphereDataStore, Pair<Long, String>> LJIIIZ() {
        return (InterfaceC21118217dp) this.f.getValue(this, n[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Long, String> LJIIJ() {
        return (Pair) this.l.getValue(this, n[4]);
    }

    @Override // X.C07VH
    public final void onStop() {
        MVIBindingImpl mVIBindingImpl = this.j;
        if (mVIBindingImpl != null) {
            mVIBindingImpl.unbind();
        }
        this.j = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AtmosphereDataStore.class, "currentPlayEffect", "getCurrentPlayEffect()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AtmosphereDataStore.class, "activityInformation", "getActivityInformation()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AtmosphereDataStore.class, "playEndTime", "getPlayEndTime()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AtmosphereDataStore.class, "currentLogInformation", "getCurrentLogInformation()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(AtmosphereDataStore.class, "_currentPlayData", "get_currentPlayData()Lkotlin/Pair;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(AtmosphereDataStore.class, "_currentLogData", "get_currentLogData()Ljava/util/Map;", 0);
        Reflection.property1(propertyReference1Impl6);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    public AtmosphereDataStore(GiftScope giftScope) {
        Intrinsics.checkNotNullParameter(giftScope, "giftScope");
        this.e = giftScope;
        C21117317dg c21117317dgLIZ = LJFF(new Pair(-1L, "")).LIZ();
        KProperty<Object>[] kPropertyArr = n;
        this.f = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.g = LJFF("").LIZ().LIZ(kPropertyArr[1]);
        this.h = LJFF(0L).LIZ().LIZ(kPropertyArr[2]);
        C21116817db c21116817dbLIZ = LJFF(MapsKt__MapsKt.emptyMap()).LIZ().LIZ(kPropertyArr[3]);
        this.i = c21116817dbLIZ;
        this.l = LJIIIZ();
        this.f6508m = (InterfaceC21118217dp) c21116817dbLIZ.getValue(this, kPropertyArr[3]);
    }

    public final void LJIIIIZZ(long j, boolean z) {
        if (LJIIJ().getFirst().longValue() == j || z) {
            LIZLLL(null, new ALambdaS927S0100000_43(this, 342));
        }
    }

    public final void LJIIJJI(IAtmosphereEffectMessage msg, String path) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        ViewGroup viewGroup;
        MVIBindingImpl mVIBindingImplLIZIZ;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(path, "path");
        Pair<Long, String> pairLJIIJ = LJIIJ();
        if (msg.getAssetId() > 0 && this.j == null) {
            GiftScope giftScope = this.e;
            ScopeManager.LIZ.getClass();
            this.k = (AtmosphereFacade) ScopeManager.LJFF(giftScope, AtmosphereFacade.class);
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.x1.LIZ(giftContextLIZIZ, GiftContext.p2[69])) != null && (viewGroup = (ViewGroup) interfaceC1162304Zu.getValue()) != null) {
                Context context = viewGroup.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C17Z2 c17z2 = new C17Z2(context);
                viewGroup.addView(c17z2.LJIIIIZZ);
                AtmosphereFacade atmosphereFacade = this.k;
                if (atmosphereFacade != null) {
                    mVIBindingImplLIZIZ = atmosphereFacade.LIZIZ(c17z2, C21103217bP.class);
                } else {
                    mVIBindingImplLIZIZ = null;
                }
                this.j = mVIBindingImplLIZIZ;
                if (mVIBindingImplLIZIZ != null) {
                    mVIBindingImplLIZIZ.LJFF();
                }
            }
        }
        LIZLLL(null, new ALambdaS70S1300000_43((Pair) pairLJIIJ, (Pair<Long, String>) msg, (IAtmosphereEffectMessage) path, (String) this, (AtmosphereDataStore) 1));
    }
}
