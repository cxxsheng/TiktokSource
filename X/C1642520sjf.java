package X;

import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0sjf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642520sjf extends BaseMVIDataStore<C1642520sjf> implements C07VH {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ReadOnlyProperty e = LJFF(C21248617yr.LIZLLL(DIYGiftCardInfo.class)).LIZ().LIZ(f[0]);

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1642520sjf.class, "currentSelectedCard", "getCurrentSelectedCard()Lcom/bytedance/android/anya/MVIExternalDataProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }
}
