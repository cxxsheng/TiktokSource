package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2261431DWo implements C1DY5 {
    public Context LIZ;
    public C1DYI LIZIZ;

    @Override // X.C1DY5
    public void LJJLIIIJJI() {
    }

    @Override // X.C1DY5
    public boolean LJJLIIIJJIZ() {
        return false;
    }

    @Override // X.C1DY5
    public boolean LJJLIIIJL() {
        return false;
    }

    @Override // X.C1DY5
    public String LJJL() {
        String strLJJLIIIIJ = LJJLIIIIJ();
        if (strLJJLIIIIJ == null) {
            return "";
        }
        return strLJJLIIIIJ;
    }

    public final boolean LIZIZ() {
        C1DXT c1dxtLIZ;
        C1DYI c1dyi = this.LIZIZ;
        if (c1dyi == null || (c1dxtLIZ = C1DXD.LIZ(c1dyi)) == null || !c1dxtLIZ.LJJIFFI()) {
            return false;
        }
        return true;
    }

    @Override // X.C1DY5
    public void LIZ(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView.getContext();
    }

    @Override // X.C1DY5
    public final void LJJLI(View itemView, C1DYI leftTopComponent) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(leftTopComponent, "leftTopComponent");
        this.LIZIZ = leftTopComponent;
        LIZ(itemView);
    }

    public final void LIZJ(int i, AppCompatTextView appCompatTextView) {
        if (isVisible()) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            if (ProfileLargeFontModeUtil.LJIJI() > 1.0f && appCompatTextView != null) {
                appCompatTextView.setTextSize(0, UtilityKotlinExtentionsKt.getDp(i));
                if (appCompatTextView != null) {
                    ViewGroup.LayoutParams layoutParams = appCompatTextView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = -2;
                    }
                    ViewGroup.LayoutParams layoutParams2 = appCompatTextView.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.height = -2;
                    }
                }
            }
        }
    }
}
