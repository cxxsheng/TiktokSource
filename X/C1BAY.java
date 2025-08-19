package X;

import androidx.appcompat.widget.AppCompatImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BAY, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BAY extends AbstractC2204631BAc {
    public final int b = R.layout.__res_0x7f0d1130;

    @Override // X.AbstractC2204631BAc
    public final int LIZ() {
        return this.b;
    }

    @Override // X.AbstractC2204631BAc
    public final boolean LIZIZ() {
        return getCardContext().LJ().LIZJ.LIZ;
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.cyy);
        if (!getCardContext().LJ().LIZJ.LIZ) {
            if (appCompatImageView != null) {
                appCompatImageView.setVisibility(8);
            }
        } else {
            if (appCompatImageView == null) {
                return;
            }
            appCompatImageView.setVisibility(0);
            if (getCardContext().LJ().LIZJ.LIZLLL) {
                i = R.drawable.__res_0x7f081ed0;
            } else {
                i = R.drawable.__res_0x7f081ecf;
            }
            appCompatImageView.setImageResource(i);
        }
    }
}
