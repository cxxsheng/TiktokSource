package X;

import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06aw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1678306aw {
    public final DataCenter LIZ;
    public final HashSet<String> LIZIZ;

    public C1678306aw(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = new HashSet<>();
    }

    public final void LIZ(String eventName, Map<String, String> map) {
        String str;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (DataCenterExtensionsKt.LIZLLL(this.LIZ, true)) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(eventName);
        sb.append('_');
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        if (!this.LIZIZ.contains(strRelease)) {
            this.LIZIZ.add(strRelease);
            C1721806hx.LIZ(this.LIZ).LIZLLL(eventName, map, new Object[0]);
        }
    }
}
