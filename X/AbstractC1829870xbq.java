package X;

import android.view.ViewGroup;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import java.util.LinkedHashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xbq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1829870xbq<CONTAINER extends ViewGroup> {
    public YaTaInstance LIZ;
    public InterfaceC1829970xc0 LIZIZ;
    public CONTAINER LIZJ;
    public final String LIZLLL;

    public abstract void LIZLLL(YataStoreData yataStoreData, LinkedHashSet linkedHashSet, Function0 function0);

    public final YaTaInstance LIZ() {
        YaTaInstance yaTaInstance = this.LIZ;
        if (yaTaInstance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instance");
        }
        return yaTaInstance;
    }

    public final CONTAINER LIZIZ() {
        CONTAINER container = this.LIZJ;
        if (container == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContainer");
        }
        return container;
    }

    public AbstractC1829870xbq(String str) {
        this.LIZLLL = str;
    }

    public void LIZJ(CONTAINER container, InterfaceC1829970xc0 interfaceC1829970xc0, YaTaInstance yaTaInstance) {
        this.LIZ = yaTaInstance;
        this.LIZJ = container;
        this.LIZIZ = interfaceC1829970xc0;
        if (interfaceC1829970xc0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mViewManager");
        }
        interfaceC1829970xc0.LJ().LIZ(this.LIZLLL, this);
    }
}
