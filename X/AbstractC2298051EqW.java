package X;

import android.text.style.ClickableSpan;
import com.ss.android.ugc.aweme.tools.draftui.draftbox.widget.mention.ExpandableMentionTextView;

/* renamed from: X.1EqW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2298051EqW extends ClickableSpan {
    public boolean a;
    public final /* synthetic */ C2298021EqT b;

    public AbstractC2298051EqW(ExpandableMentionTextView expandableMentionTextView) {
        this.b = expandableMentionTextView;
    }

    public void LIZ(boolean z) {
        this.a = z;
        this.b.invalidate();
    }
}
