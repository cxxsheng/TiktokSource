package X;

import android.text.Spanned;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.larus.business.markdown.api.depend.ICustomDataHandler;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.custome.DecisionHorizontalWidget;
import io.noties.markwon.html.customdata.ICustomDataSpan;
import io.noties.markwon.html.customdata.ICustomDataWidget;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850680XIp implements ICustomDataHandler {
    public static final C1209400hT5 LIZ = new C1209400hT5();

    @Override // com.larus.business.markdown.api.depend.ICustomDataHandler
    public final boolean accept(String dataType) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        return Intrinsics.areEqual(dataType, "decision-rich_medias");
    }

    @Override // com.larus.business.markdown.api.depend.ICustomDataHandler
    public final ICustomDataWidget getWidget(FrameLayout container, TextView textView, Spanned text, ICustomDataSpan span, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(span, "span");
        return new DecisionHorizontalWidget(container);
    }
}
