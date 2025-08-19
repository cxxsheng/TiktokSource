package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.ktv.common.view.adapter.SoloMvListVh;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pnm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659910Pnm extends SoloMvListVh {
    public static final int j = C1621630sBy.LIZJ(82.0f);
    public static final int k = C1621630sBy.LIZJ(110.0f);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C659910Pnm(View itemView, InterfaceC660020Pnx adapterClickCb) {
        super(itemView, adapterClickCb);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(adapterClickCb, "adapterClickCb");
        ((ViewGroup) itemView).addView(this.e, new ViewGroup.LayoutParams(-1, -1));
    }
}
