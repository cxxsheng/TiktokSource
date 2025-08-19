package X;

import android.view.View;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DAI, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DAI extends C1DAJ {
    public DuxImageView LJI;
    public DuxImageView LJII;
    public AutoRTLImageView LJIIIIZZ;
    public Function1<? super View, Unit> LJIIIZ;

    public String LJFF() {
        throw null;
    }

    public int LJI() {
        return 0;
    }

    public boolean LJIIIIZZ() {
        return false;
    }

    public boolean LJIIIZ() {
        return this instanceof C1DAG;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x008a  */
    @Override // X.C1DAJ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1DAI.LJ():void");
    }

    public void LJII(String title) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(title, "title");
        this.LJ = title;
        View view = this.LIZJ;
        if (view != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LJ);
            if (!LIZIZ() || (strLIZJ = LIZJ(R.string.__res_0x7f116c14)) == null) {
                strLIZJ = "";
            }
            sb.append(strLIZJ);
            sb.append(LIZJ(R.string.__res_0x7f116bd5));
            view.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C1DAJ
    public final void LIZLLL(boolean z) {
        int i = 0;
        if (z) {
            AutoRTLImageView autoRTLImageView = this.LJIIIIZZ;
            if (autoRTLImageView != null) {
                autoRTLImageView.setVisibility(0);
            }
            DuxImageView duxImageView = this.LJI;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            View view = this.LIZJ;
            if (view != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LJ);
                sb.append(LIZJ(R.string.__res_0x7f116c14));
                sb.append(LIZJ(R.string.__res_0x7f116bd5));
                view.setContentDescription(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        AutoRTLImageView autoRTLImageView2 = this.LJIIIIZZ;
        if (autoRTLImageView2 != null) {
            autoRTLImageView2.setVisibility(8);
        }
        DuxImageView duxImageView2 = this.LJI;
        if (duxImageView2 != null) {
            if (!LJIIIZ()) {
                i = 8;
            }
            duxImageView2.setVisibility(i);
        }
        View view2 = this.LIZJ;
        if (view2 == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.LJ);
        sb2.append(LIZJ(R.string.__res_0x7f116bd5));
        view2.setContentDescription(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1DAI(C1DAR permissionItemParams, PermissionPanelParams params) {
        super(permissionItemParams, params);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permissionItemParams, "permissionItemParams");
    }
}
