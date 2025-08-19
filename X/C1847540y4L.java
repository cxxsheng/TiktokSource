package X;

import android.content.Context;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.ss.android.ugc.aweme.im.business.tickle.setting.vm.TickleSettingVM;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y4L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1847540y4L {
    public final Context LIZ;
    public final TickleSettingVM LIZIZ;
    public final FragmentManager LIZJ;
    public final LifecycleOwner LIZLLL;
    public SwitchCompat LJ;
    public View LJFF;
    public DuxBasicPanel LJI;

    public final void LIZ(boolean z) {
        SwitchCompat switchCompat = this.LJ;
        if (switchCompat != null) {
            switchCompat.setChecked(z);
        }
        View view = this.LJFF;
        if (view != null) {
            ViewExtentionKt.LIZIZ(view, !z);
        }
    }

    public C1847540y4L(Context context, TickleSettingVM tickleSettingVM, FragmentManager fragmentManager, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = context;
        this.LIZIZ = tickleSettingVM;
        this.LIZJ = fragmentManager;
        this.LIZLLL = lifecycleOwner;
    }
}
