package X;

import com.bytedance.android.anniex.lite.flow.base.model.AnnieXModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pl3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528060pl3 implements InterfaceC1528020pkz {
    public static C1528060pl3 LIZ;

    @Override // X.InterfaceC1528020pkz
    public final <T extends AnnieXModel> T create(Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        try {
            return modelClass.newInstance();
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.lit.flo.ba.mo.def25", "c", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException("Cannot create an instance of " + modelClass, e);
        } catch (InstantiationException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.ann1.lit.flo.ba.mo.def25", "c", "java/lang/InstantiationException", ProfileManager.VERSION);
            throw new RuntimeException("Cannot create an instance of " + modelClass, e2);
        }
    }
}
