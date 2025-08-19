package X;

import bolts.Task;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewCloseIconStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewIconStyle;
import com.ss.android.ugc.aweme.popview.pizza.PopViewClickType;
import com.ss.android.ugc.aweme.popview.pizza.PopViewCloseType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2243161CkB implements InterfaceC2243341CkT {
    public String LIZIZ;
    public Integer LIZJ;
    public boolean LJFF;
    public int LJII;
    public InterfaceC677120QaR LJIIIIZZ;
    public PopViewClickType LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public InterfaceC677120QaR LJIILIIL;
    public PopViewClickType LJIILJJIL;
    public InterfaceC677120QaR LJIILL;
    public DynamicPopViewCloseIconStyle LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public InterfaceC2243171CkC LJIJI;
    public Function0<Unit> LJIJJ;
    public String LIZ = "";
    public DynamicPopViewIconStyle LIZLLL = DynamicPopViewIconStyle.NO_ICON;
    public String LJ = "";
    public String LJI = "";

    public AbstractC2243161CkB() {
        PopViewClickType popViewClickType = PopViewClickType.HOLD;
        this.LJIIIZ = popViewClickType;
        this.LJIIJJI = "";
        this.LJIILJJIL = popViewClickType;
        this.LJIILLIIL = DynamicPopViewCloseIconStyle.DARK;
        this.LJIJ = true;
    }

    public final LightenImageRequestBuilder LJIIIZ() {
        String str = this.LIZIZ;
        if (str != null) {
            return Lighten.load(str);
        }
        Integer num = this.LIZJ;
        if (num != null) {
            return Lighten.load(num.intValue());
        }
        return null;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB LIZ(boolean z) {
        this.LJIIZILJ = z;
        return this;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB LJI(boolean z) {
        this.LJIJ = z;
        return this;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB LIZJ(Function0 imageLoadFailListener) {
        Intrinsics.checkNotNullParameter(imageLoadFailListener, "imageLoadFailListener");
        this.LJIJJ = imageLoadFailListener;
        return this;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB LIZLLL(C2243461Ckf clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.LJIILL = clickListener;
        return this;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB LJFF(C2243441Ckd closeListener) {
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        this.LJIJI = closeListener;
        return this;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB LJIIIIZZ(DynamicPopViewCloseIconStyle iconStyle) {
        Intrinsics.checkNotNullParameter(iconStyle, "iconStyle");
        this.LJIILLIIL = iconStyle;
        return this;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB setContent(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LJ = content;
        return this;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
        return this;
    }

    public final void LJIIJ(PopViewCloseType closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeType: ");
        sb.append(closeType);
        String str = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(str, "str");
        Task.callInBackground(new CallableC618870O9a(true, "AbsDynamicPopView", str));
        InterfaceC2243171CkC interfaceC2243171CkC = this.LJIJI;
        if (interfaceC2243171CkC != null) {
            interfaceC2243171CkC.LIZ(closeType);
        }
        this.LJIJI = null;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB LJ(int i, DynamicPopViewIconStyle type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZJ = Integer.valueOf(i);
        this.LIZLLL = type;
        return this;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB LJII(String src, DynamicPopViewIconStyle type) {
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZIZ = src;
        this.LIZLLL = type;
        return this;
    }

    @Override // X.InterfaceC2243341CkT
    public final AbstractC2243161CkB LIZIZ(DynamicPopViewDialogStyle buttonStyle, int i, String title, PopViewClickType clickType, C2243411Cka c2243411Cka) {
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        int i2 = C1255230if0.LIZ[buttonStyle.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                this.LJIIJ = true;
                this.LJIIJJI = title;
                this.LJIIL = i;
                this.LJIILIIL = c2243411Cka;
                this.LJIILJJIL = clickType;
                return this;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.LJFF = true;
        this.LJI = title;
        this.LJII = i;
        this.LJIIIIZZ = c2243411Cka;
        this.LJIIIZ = clickType;
        return this;
    }
}
