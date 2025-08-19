package X;

import android.content.res.Configuration;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.16zB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20995816zB extends AbstractC670800QCt {
    @Override // X.AbstractC670800QCt, X.C0QCL, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0QCL
    public final C0QFA Ig(Object obj) {
        if (obj == null || !(obj instanceof Configuration)) {
            return null;
        }
        return C21032317Cc.LIZ((Configuration) obj);
    }

    public final <T extends InterfaceC1458120nwF> T Kg(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        return (T) C20995916zC.LIZIZ(kClass);
    }

    public final <T extends InterfaceC1147730frc> T Lg(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        return (T) C20995916zC.LIZJ(kClass);
    }

    public final <T extends C07VH> T Jg(KClass<T> kClass) {
        C17G4 roomContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        Intrinsics.checkNotNullParameter(kClass, "kClass");
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            value.getRoomId();
        }
        return (T) C20995916zC.LIZ(kClass);
    }
}
