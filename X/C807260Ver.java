package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.utils.UiSizeChangeExtKt;
import com.ss.android.ugc.aweme.feed.settings.AvatarUISizeRootViewSettings;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ver, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807260Ver {
    @JvmStatic
    public static View LIZ(View root) {
        View viewLJIIZILJ;
        Intrinsics.checkNotNullParameter(root, "root");
        if (!((Boolean) AvatarUISizeRootViewSettings.LIZ.getValue()).booleanValue() || ((viewLJIIZILJ = UiSizeChangeExtKt.LJIIZILJ(R.id.ihc, root)) == null && FeedLargeScreenAdaption.LIZ())) {
            return root;
        }
        return viewLJIIZILJ;
    }
}
