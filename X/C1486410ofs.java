package X;

import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ofs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486410ofs implements InterfaceC1644960snb, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1644960snb
    public final String getCreativeID() {
        String creativeId = LiveAdLog.inst().getCreativeId();
        Intrinsics.checkNotNullExpressionValue(creativeId, "getCreativeId(...)");
        return creativeId;
    }

    @Override // X.InterfaceC1644960snb
    public final void s60(Context context, long j, JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        ((C1EP5) ServiceManager.LJIIJ(C1EP5.class)).LJLLL();
    }
}
