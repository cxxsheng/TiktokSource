package X;

import android.view.View;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dvt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C359180Dvt extends C0DU6 {
    public static final /* synthetic */ int b = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C359180Dvt(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.C0DU6
    public final void h2(C0DU5 vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        super.h2(vo);
        String str = C359160Dvr.LIZ;
        ECSPService.INSTANCE.setLong(C359160Dvr.LIZ, System.currentTimeMillis() + C359170Dvs.LIZIZ());
    }
}
