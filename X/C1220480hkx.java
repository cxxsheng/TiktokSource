package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.caijing.sdk.infra.base.api.ui.ICJHostUIService;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1220480hkx implements ICJHostUIService {
    @Override // com.bytedance.caijing.sdk.infra.base.api.ui.ICJHostUIService
    public final void showToast(Context context, String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        DuxToast.showText(context, text);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.ui.ICJHostUIService
    public final void showToast(Activity context, String text) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        DuxToastV2.INSTANCE.LJFF(context, new DuxToastContent.DuxToastTextContent(text), null, new DuxToastCenterLocation(0, 0), 3000, false, false, false);
    }
}
