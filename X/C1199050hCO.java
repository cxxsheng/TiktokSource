package X;

import android.content.Context;
import android.graphics.RectF;
import android.view.MotionEvent;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hCO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1199050hCO extends ViewModel implements InterfaceC1195410h6W {
    public static final /* synthetic */ int g = 0;
    public int b;
    public int c;
    public RectF d;
    public int a = 3;
    public final MutableLiveData<C1199180hCb> e = new MutableLiveData<>();
    public final MutableLiveData<C0CX3> f = new MutableLiveData<>();

    @Override // X.InterfaceC1195410h6W
    public final void To0(int i) {
        this.a = i;
    }

    public final boolean Yk1(Context context, MotionEvent event) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(event, "event");
        C1199180hCb c1199180hCb = new C1199180hCb();
        this.e.setValue(c1199180hCb);
        int i = c1199180hCb.LIZ;
        RectF rectF = this.d;
        if (rectF == null) {
            rectF = new RectF(0.0f, i, ScreenUtils.getScreenWidth(context), i + this.b);
        }
        this.d = rectF;
        return rectF.contains(event.getRawX(), event.getRawY());
    }
}
