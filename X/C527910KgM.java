package X;

import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KgM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527910KgM {
    public static void LIZ(PublishComposerDsl publishComposerDsl, CommerceModel commerceModel) {
        Intrinsics.checkNotNullParameter(publishComposerDsl, "<this>");
        Intrinsics.checkNotNullParameter(commerceModel, "commerceModel");
        Anchor anchor = commerceModel.getAnchor();
        if (anchor != null) {
            publishComposerDsl.anchor(new ALambdaS82S0110000_12(anchor, false, 17));
        }
    }
}
