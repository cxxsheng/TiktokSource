package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.platform.business.pkTray.TrayActionType;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0sjr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642640sjr extends MVIState<C1642640sjr> {
    public static final /* synthetic */ KProperty<Object>[] LJ;
    public final ReadOnlyProperty LIZ;
    public final ReadOnlyProperty LIZIZ;
    public final ReadOnlyProperty LIZJ;
    public final ReadOnlyProperty LIZLLL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1642640sjr.class, "comboCount", "getComboCount()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C1642640sjr.class, "icon", "getIcon()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C1642640sjr.class, "action", "getAction()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C1642640sjr.class, "marginTop", "getMarginTop()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl4);
        LJ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    public C1642640sjr() {
        C21116717da c21116717da = new C21116717da(new C21117417dh("", this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = LJ;
        this.LIZ = c21116717da.LIZ(kPropertyArr[0]);
        this.LIZIZ = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IImageModel.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.LIZJ = new C21116717da(new C21117417dh(new C1642610sjo(TrayActionType.DEFAULT, 0L), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
        this.LIZLLL = new C21116717da(new C21117417dh(0, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[3]);
    }
}
