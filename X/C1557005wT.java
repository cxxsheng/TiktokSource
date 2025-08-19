package X;

import android.content.DialogInterface;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05wT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1557005wT extends C1556405wN {
    public C061U LJIIZILJ;
    public InterfaceC639450Ovs LJIJ;
    public InterfaceC316240CLb LJIJI;
    public C061O LJIJJ;
    public final List<View.OnTouchListener> LJIJJLI;
    public final List<DialogInterface.OnKeyListener> LJIL;
    public boolean LJJ;
    public final PropertyOwner<Boolean> LJJI;
    public final PropertyOwner<Boolean> LJJIFFI;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1557005wT(Fragment fragment) {
        super(fragment, false);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LJIJJLI = new ArrayList();
        this.LJIL = new ArrayList();
        Boolean bool = Boolean.FALSE;
        this.LJJI = new PropertyOwner<>(bool);
        this.LJJIFFI = new PropertyOwner<>(bool);
    }
}
