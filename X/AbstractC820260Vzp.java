package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC820260Vzp extends C0W06 {
    public final CommonItemView c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC820260Vzp(FragmentActivity fragmentActivity, CommonItemView commonItemView) {
        super(fragmentActivity);
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.c = commonItemView;
    }
}
