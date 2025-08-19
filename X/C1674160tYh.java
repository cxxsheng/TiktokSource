package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagContainer;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.ugc.aweme.LabelContainer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS152S0400000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1674160tYh {
    public static final void LIZ(TemplateTagView templateTagView, LabelContainer data, Function1 block) {
        Intrinsics.checkNotNullParameter(templateTagView, "<this>");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(block, "block");
        Context context = templateTagView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ThreadUtilsKt.runOnMainThread(new ALambdaS152S0400000_33(new TemplateTagContainer(context), (TemplateTagContainer) data, (Object) block, (Function1<? super TemplateTagContainer, Unit>) templateTagView, (TemplateTagView) 0));
    }
}
