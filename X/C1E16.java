package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.format.live.rips.interaction.cleanscreen.message.FormatLiveBaseMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E16, reason: invalid class name */
/* loaded from: classes46.dex */
public abstract class C1E16 extends RecyclerView.ViewHolder {
    public abstract void h2(FormatLiveBaseMessage formatLiveBaseMessage);

    public void onViewAttachedToWindow() {
    }

    public void onViewDetachedFromWindow() {
    }

    public abstract void unbind();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1E16(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
