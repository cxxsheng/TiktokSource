package X;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.ugc.aweme.ChapterInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lXf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1366000lXf extends RecyclerView.ViewHolder {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366000lXf(View root) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
    }

    public void h2(ChapterInfo chapter) {
        TextView textView;
        Intrinsics.checkNotNullParameter(chapter, "chapter");
        View view = this.itemView;
        if ((view instanceof AppCompatTextView) && (textView = (TextView) view) != null) {
            textView.setText(chapter.desc);
        }
    }
}
