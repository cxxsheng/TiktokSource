package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782830UgY {
    public static final InterfaceC575390Mak LIZ(String anchorType) {
        Intrinsics.checkNotNullParameter(anchorType, "anchorType");
        if (Intrinsics.areEqual(anchorType, "2")) {
            return new InterfaceC575390Mak() { // from class: X.0UgW
                @Override // X.InterfaceC575390Mak
                public final Drawable LIZIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return ContextCompat.getDrawable(context, R.drawable.__res_0x7f0827b8);
                }

                @Override // X.InterfaceC575390Mak
                public final String LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    String string = context.getString(R.string.__res_0x7f113ed4);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
            };
        }
        if (Intrinsics.areEqual(anchorType, ProfileManager.VERSION)) {
            return new InterfaceC575390Mak() { // from class: X.0UgX
                @Override // X.InterfaceC575390Mak
                public final Drawable LIZIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    return ContextCompat.getDrawable(context, R.drawable.im_ic_iron_anchor_default);
                }

                @Override // X.InterfaceC575390Mak
                public final String LIZ(Context context) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    String string = context.getString(R.string.__res_0x7f113ec9);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
            };
        }
        return null;
    }
}
