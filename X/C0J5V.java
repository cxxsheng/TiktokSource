package X;

import android.graphics.drawable.ColorDrawable;
import android.view.Surface;
import android.widget.LinearLayout;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J5V, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J5V extends LinearLayout {
    public final BdpAppContext a;
    public final Function1<Surface, Unit> b;
    public float c;
    public float d;
    public float e;
    public float f;
    public Surface g;

    public final BdpAppContext getAppContext() {
        return this.a;
    }

    public final Function1<Surface, Unit> getOnCallback() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r10) {
        /*
            Method dump skipped, instructions count: 363
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0J5V.onTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C0J5V(BdpAppContext appContext, Function1<? super Surface, Unit> onCallback) {
        super(appContext.getApplicationContext());
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(onCallback, "onCallback");
        this.a = appContext;
        this.b = onCallback;
        setBackground(new ColorDrawable(0));
    }
}
