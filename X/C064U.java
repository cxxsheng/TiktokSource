package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.utils.VSMediaUIConfigHelper;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;

/* renamed from: X.064U, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C064U {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(DataCenter dataCenter) {
        if (dataCenter != null && DataCenterExtensionsKt.room(dataCenter) != null && VSMediaUIConfigHelper.LIZJ(dataCenter)) {
            return true;
        }
        return false;
    }
}
