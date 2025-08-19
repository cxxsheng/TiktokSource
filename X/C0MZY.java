package X;

import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MZY, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MZY extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        DuxTextView duxTextView = (DuxTextView) findViewById(R.id.oa__res_0x7f0a5ff4);
        if (duxTextView != null) {
            duxTextView.setTextSize(12.0f);
        }
        for (View view : CollectionsKt__CollectionsJVMKt.listOf(findViewById(R.id.ory))) {
            if (view != null) {
                C1BG0.LIZIZ(view);
            }
        }
    }
}
