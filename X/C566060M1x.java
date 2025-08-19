package X;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C566060M1x extends View.AccessibilityDelegate {
    public final Comment LIZ;
    public final Context LIZIZ;

    public C566060M1x(Context context, Comment comment) {
        this.LIZ = comment;
        this.LIZIZ = context;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
        String cid;
        Context context;
        int i;
        int diggCount;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        super.onPopulateAccessibilityEvent(host, event);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPopulateAccessibilityEvent with type(");
        sb.append(Integer.valueOf(event.getEventType()));
        sb.append(")  with id(");
        Comment comment = this.LIZ;
        if (comment != null) {
            cid = comment.getCid();
        } else {
            cid = null;
        }
        sb.append(cid);
        sb.append(')');
        StringBuilderCache.release(sb);
        if (event.getEventType() == 32768 && (context = this.LIZIZ) != null) {
            List<CharSequence> text = event.getText();
            Comment comment2 = this.LIZ;
            if (comment2 != null && comment2.isUserDigged()) {
                i = R.string.__res_0x7f110955;
            } else {
                i = R.string.__res_0x7f110aa2;
            }
            Object[] objArr = new Object[1];
            Comment comment3 = this.LIZ;
            if (comment3 != null) {
                diggCount = comment3.getDiggCount();
            } else {
                diggCount = 0;
            }
            objArr[0] = Integer.valueOf(diggCount);
            text.add(context.getString(i, objArr));
        }
    }
}
