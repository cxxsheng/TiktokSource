package X;

import android.content.Context;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.livesdk.interactivity.like.DigAccessibilityWidget;
import io.reactivex.functions.Consumer;

/* renamed from: X.04a4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1163304a4 implements C04YE<Throwable>, Consumer<Throwable> {
    public final /* synthetic */ DigAccessibilityWidget a;

    public C1163304a4(DigAccessibilityWidget digAccessibilityWidget) {
        this.a = digAccessibilityWidget;
    }

    @Override // X.C04YE, io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        Throwable th = (Throwable) obj;
        Context context = this.a.context;
        if (context != null) {
            ExceptionUtils.handleException(context, th);
        }
    }
}
