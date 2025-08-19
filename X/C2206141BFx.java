package X;

import Y.AObjectS96S0200000_46;
import Y.ARunnableS45S1200000_46;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import androidx.core.app.ComponentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206141BFx extends AbstractC2206101BFt {
    public static final Rect LJII = new Rect();
    public final SmartRefreshLayout LJFF;
    public final InterfaceC1163310gGk LJI;

    @Override // X.AbstractC2206101BFt
    public final void LIZJ(ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
    }

    public final boolean LJII() {
        InterfaceC1163310gGk interfaceC1163310gGk = this.LJI;
        if (interfaceC1163310gGk != null) {
            return interfaceC1163310gGk.isKeyboardShowing();
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2206141BFx(SmartRefreshLayout middlePageC2CardView) {
        super(middlePageC2CardView);
        Intrinsics.checkNotNullParameter(middlePageC2CardView, "middlePageC2CardView");
        this.LJFF = middlePageC2CardView;
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Context context = middlePageC2CardView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c788130Up6.getClass();
        this.LJI = (InterfaceC1163310gGk) C788130Up6.LJFF(InterfaceC1163310gGk.class, (ComponentActivity) context);
    }

    @Override // X.AbstractC2206101BFt
    public final void LIZLLL(ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (LJI(LIZIZ(), LJII()) > 0.8f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("当前键盘状态：");
            sb.append(LJII());
            sb.append(",当前漏出阈值：");
            sb.append(0.8f);
            sb.append(",可以展示");
            C1230240i0h.LJ(StringBuilderCache.release(sb));
            callback.run();
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("当前键盘状态：");
            sb2.append(LJII());
            sb2.append(",当前漏出阈值：");
            sb2.append(0.8f);
            sb2.append(",不可以展示");
            C1230240i0h.LJ(StringBuilderCache.release(sb2));
            LIZ().LJI();
        }
        if (LJII()) {
            LIZ().LJII();
        } else {
            C1BGL.LJIIJ(LIZ());
        }
        InterfaceC1163310gGk interfaceC1163310gGk = this.LJI;
        if (interfaceC1163310gGk != null) {
            Context context = this.LJFF.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            interfaceC1163310gGk.N41((ComponentActivity) context, new AObjectS96S0200000_46(this, callback, 10));
        }
    }

    public final float LJI(View view, boolean z) {
        int iIJ0;
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int height = view.getHeight();
        int i = iArr[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cardHeight:");
        sb.append(height);
        sb.append(", cardTop: ");
        sb.append(i);
        C1230240i0h.LJ(StringBuilderCache.release(sb));
        Rect rect = LJII;
        rect.setEmpty();
        if (z) {
            InterfaceC1163310gGk interfaceC1163310gGk = this.LJI;
            if (interfaceC1163310gGk != null) {
                iIJ0 = interfaceC1163310gGk.iJ0();
            } else {
                iIJ0 = 0;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("keyboardHeight:");
            sb2.append(iIJ0);
            C1230240i0h.LJ(StringBuilderCache.release(sb2));
            if (i <= iIJ0 && height != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("存在键盘当前漏出比例：");
                float f = (iIJ0 - i) / height;
                sb3.append(f);
                C1230240i0h.LJ(StringBuilderCache.release(sb3));
                return f;
            }
            return 0.0f;
        }
        view.getGlobalVisibleRect(rect);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("不存在键盘当前漏出比例：");
        sb4.append(rect.height() / view.getHeight());
        C1230240i0h.LJ(StringBuilderCache.release(sb4));
        return rect.height() / view.getHeight();
    }
}
