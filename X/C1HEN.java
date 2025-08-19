package X;

import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HEN, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HEN {
    public void LIZ(C1HEQ iconModel, RemoteImageView iconView) {
        Intrinsics.checkNotNullParameter(iconModel, "iconModel");
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        if (iconModel.getIconId() == 0) {
            return;
        }
        iconView.setImageResource(iconModel.getIconId());
    }
}
