package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.GroupManageSettingsInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C399500Fej extends AbstractC399520Fel {
    public static final C399500Fej LIZIZ = new C399500Fej();

    public final void LIZ(long j, int i, String value, IRequestListener<Object> listener) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C20433614qh.LJIIL().updateGroup(j, i, value, listener);
    }

    public final void LIZJ(long j, int i, String groupFeatureValue, IRequestListener listener) {
        Intrinsics.checkNotNullParameter(groupFeatureValue, "groupFeatureValue");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C20433614qh.LJIIL().updateGroup(j, 14, "", i, groupFeatureValue, listener);
    }

    public final void LIZIZ(long j, int i, String value, GroupManageSettingsInfo info, IRequestListener<Object> listener) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C20433614qh.LJIIL().updateGroup(j, i, value, info, listener);
    }
}
