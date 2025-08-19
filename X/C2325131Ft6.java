package X;

import X.C2325231FtG;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.SendMsgUIDelegate$2;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* renamed from: X.1Ft6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325131Ft6 implements InterfaceC2324841Fsd {
    public C504560Jjn LIZ;

    @Override // X.InterfaceC2324841Fsd
    public final List<String> getBackgroundColor() {
        C504560Jjn c504560Jjn = this.LIZ;
        if (c504560Jjn != null) {
            return c504560Jjn.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC2324841Fsd
    public final String getTextColor() {
        C504560Jjn c504560Jjn = this.LIZ;
        if (c504560Jjn != null) {
            return c504560Jjn.LIZIZ;
        }
        return null;
    }

    public C2325131Ft6(LifecycleOwner lifecycleOwner, ShoppingGuideViewModel vm, C2324421Frx listOperator) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(vm, "vm");
        Intrinsics.checkNotNullParameter(listOperator, "listOperator");
        C374220Ef3.LIZJ(vm, lifecycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.delegate.SendMsgUIDelegate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C2325231FtG) obj).LIZLLL;
            }
        }, new SendMsgUIDelegate$2(this, listOperator, null));
    }
}
