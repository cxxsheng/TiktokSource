package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.barrage.viewholder.OfficialDanmakuViewHolder;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07SU, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07SU extends AbstractC1907807Sn<C07SS> {
    public final Context LIZ;

    public C07SU(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public final C1908407St LIZIZ(C07SS c07ss, C07SV c07sv, DataCenter dataCenter) {
        View viewInflate = LayoutInflater.from(this.LIZ).inflate(R.layout.__res_0x7f0d40e1, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return new OfficialDanmakuViewHolder(viewInflate, c07ss, c07sv, AbstractC1907807Sn.LIZ(c07sv.LIZLLL), dataCenter).LJI;
    }
}
