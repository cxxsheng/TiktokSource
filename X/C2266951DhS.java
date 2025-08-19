package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import com.bytedance.android.live.core.view.LiveFrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DhS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2266951DhS implements InterfaceC1301930jsK {
    @Override // X.InterfaceC1301930jsK
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        if (Intrinsics.areEqual(str, "FrameLayout")) {
            return new LiveFrameLayout(context, attributeSet);
        }
        return null;
    }
}
