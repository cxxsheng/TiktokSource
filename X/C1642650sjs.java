package X;

import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.gift.tray.DialogStatus;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0sjs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642650sjs extends MVIState<C1642650sjs> {
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public final ReadOnlyProperty LIZ = new C21116717da(new C21117417dh(TuplesKt.to(DialogStatus.DIALOG_CLOSE, Integer.valueOf((int) C1621630sBy.LJI().getResources().getDimension(R.dimen.__res_0x7f070ba8))), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(LIZIZ[0]);

    public final InterfaceC21118517ds<C1642650sjs, Pair<DialogStatus, Integer>> LIZ() {
        return (InterfaceC21118517ds) this.LIZ.getValue(this, LIZIZ[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1642650sjs.class, "containerPosition", "getContainerPosition()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        LIZIZ = new KProperty[]{propertyReference1Impl};
    }
}
