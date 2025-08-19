package X;

import android.content.Context;
import android.widget.FrameLayout;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC851770XMu {
    public final Context LIZ;
    public final FrameLayout LIZIZ;
    public final IMarkdownTextView LIZJ;
    public final Map<String, Object> LIZLLL;
    public final C1IMN LJ;

    public AbstractC851770XMu(Context context, FrameLayout parentView, IMarkdownTextView markdownTextview, Map<String, ? extends Object> map, C1IMN c1imn) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(markdownTextview, "markdownTextview");
        this.LIZ = context;
        this.LIZIZ = parentView;
        this.LIZJ = markdownTextview;
        this.LIZLLL = map;
        this.LJ = c1imn;
    }
}
