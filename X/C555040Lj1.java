package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lj1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555040Lj1 extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int c = 0;
    public String a;
    public String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C555040Lj1(DuxTextView view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Lj0
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("compilation_id", this.a.b);
                eventMapBuilder.appendParam("enter_from", this.a.a);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("mix_latest_num_text_show", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.mix.profile.CompilationTabVideoFooter", "com.ss.android.ugc.aweme.mix.profile.CompilationTabVideoFooter$1", "onViewAttachedToWindow", "(Landroid/view/View;)V", "0");
            }
        });
    }
}
