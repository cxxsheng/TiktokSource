package com.bytedance.android.livesdk.gift.platform.business.tray2.manager;

import X.C07VH;
import X.C1621630sBy;
import X.C21117317dg;
import X.C21223317um;
import X.InterfaceC1605870rmY;
import X.InterfaceC1639350seY;
import X.InterfaceC1642330sjM;
import X.InterfaceC21118217dp;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.gift.tray.DialogStatus;
import com.bytedance.android.live.gift.tray.RelativeEnterAnimPos;
import com.bytedance.android.live.gift.tray.TrayMode;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.ALambdaS47S0301000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS81S0201000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftTrayDataStore extends BaseMVIDataStore<GiftTrayDataStore> implements InterfaceC1639350seY, C07VH {
    public static final /* synthetic */ KProperty<Object>[] k;
    public final InterfaceC1642330sjM e;
    public final InterfaceC1605870rmY f;
    public final ReadOnlyProperty g;
    public final ReadOnlyProperty h;
    public final ReadOnlyProperty i;
    public final InterfaceC21118217dp j;

    @Override // X.C07VH
    public final void onStop() {
    }

    public final InterfaceC21118217dp<GiftTrayDataStore, Map<TrayMode, Pair<Integer, RelativeEnterAnimPos>>> LJIIIIZZ() {
        return (InterfaceC21118217dp) this.g.getValue(this, k[0]);
    }

    public final Map<TrayMode, Pair<Integer, RelativeEnterAnimPos>> LJIIIZ() {
        return (Map) this.j.getValue(this, k[3]);
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1605870rmY interfaceC1605870rmY = this.f;
        interfaceC1605870rmY.LIZJ(interfaceC1605870rmY.getScope(), InterfaceC1639350seY.class);
    }

    @Override // X.InterfaceC1639350seY
    public final Pair<Integer, RelativeEnterAnimPos> Mw() {
        Map.Entry entryLIZIZ = KotlinUtilsKt.LIZIZ(LJIIIZ());
        if (entryLIZIZ != null) {
            return (Pair) entryLIZIZ.getValue();
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftTrayDataStore.class, "currentTrayMode", "getCurrentTrayMode()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftTrayDataStore.class, "currentDialogStatus", "getCurrentDialogStatus()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftTrayDataStore.class, "defaultTrayMargin", "getDefaultTrayMargin()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(GiftTrayDataStore.class, "_trayMode", "get_trayMode()Ljava/util/Map;", 0);
        Reflection.property1(propertyReference1Impl4);
        k = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC1639350seY
    public final void tp(int i) {
        LIZLLL("changeMargin", new ALambdaS132S0101000_32(this, i, 8));
    }

    @Override // X.InterfaceC1639350seY
    public final void OH0(TrayMode trayMode) {
        Intrinsics.checkNotNullParameter(trayMode, "trayMode");
        LIZLLL("removeTrayMode", new ALambdaS505S0200000_32(this, trayMode, BuildConfig.VERSION_CODE));
    }

    @Override // X.InterfaceC1639350seY
    public final void W10(DialogStatus status, int i) {
        Intrinsics.checkNotNullParameter(status, "status");
        LIZLLL("changeDialogStatus", new ALambdaS81S0201000_32(this, status, i, 0));
    }

    public GiftTrayDataStore(InterfaceC1605870rmY inst, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.e = roomDataService;
        this.f = inst;
        C21117317dg c21117317dgLIZ = LJFF(MapsKt__MapsKt.emptyMap()).LIZ();
        KProperty<Object>[] kPropertyArr = k;
        this.g = c21117317dgLIZ.LIZ(kPropertyArr[0]);
        this.h = LJFF(TuplesKt.to(DialogStatus.DIALOG_CLOSE, 0)).LIZ().LIZ(kPropertyArr[1]);
        this.i = LJFF(Integer.valueOf((int) C1621630sBy.LJI().getResources().getDimension(R.dimen.__res_0x7f070ba8))).LIZ().LIZ(kPropertyArr[2]);
        this.j = LJIIIIZZ();
    }

    @Override // X.InterfaceC1639350seY
    public final boolean Wn(TrayMode trayMode, int i, RelativeEnterAnimPos relativeEnterAnimPos) {
        Intrinsics.checkNotNullParameter(trayMode, "trayMode");
        Intrinsics.checkNotNullParameter(relativeEnterAnimPos, "relativeEnterAnimPos");
        if (LJIIIZ().isEmpty() || (LJIIIZ().containsKey(trayMode) && LJIIIZ().size() == 1)) {
            LIZLLL("changeMode", new ALambdaS47S0301000_32(this, trayMode, i, relativeEnterAnimPos, 6));
            if (LJIIIZ().size() <= 1) {
                return true;
            }
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current GiftTray Mode is conflicted, currentTrayMode has ");
        sb.append(LJIIIZ().keySet());
        sb.append(", and try to addMode ");
        sb.append(trayMode);
        C21223317um.LIZJ(6, StringBuilderCache.release(sb), null, null);
        return false;
    }
}
