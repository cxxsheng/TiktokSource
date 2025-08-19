package X;

import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.ButtonViewHolder;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.style.ButtonStyle;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.196e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215265196e {
    public static final List<ButtonStyle> LIZ = CollectionsKt__CollectionsKt.mutableListOf(ButtonStyle.BRAND_NEW_STYLE, ButtonStyle.SPLASH_STYLE, ButtonStyle.COMMON_BUTTON_STYLE, ButtonStyle.WHITE_BUTTON_STYLE);

    public static InterfaceC215268196h LIZ(C146D provider, C196U buttonData, ButtonViewHolder buttonViewHolder) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(buttonViewHolder, "buttonViewHolder");
        for (ButtonStyle buttonStyle : LIZ) {
            if (buttonStyle.shouldLoad(provider)) {
                return buttonStyle.getNativeButtonView(buttonData, buttonViewHolder);
            }
        }
        return ButtonStyle.WHITE_BUTTON_STYLE.getNativeButtonView(buttonData, buttonViewHolder);
    }
}
