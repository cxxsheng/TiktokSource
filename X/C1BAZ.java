package X;

import androidx.appcompat.widget.AppCompatImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BAZ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BAZ extends AbstractC2204631BAc {
    public final int b = R.layout.__res_0x7f0d111e;

    @Override // X.AbstractC2204631BAc
    public final int LIZ() {
        return this.b;
    }

    @Override // X.AbstractC2204631BAc
    public final boolean LIZIZ() {
        if (!getCardContext().LJ().LIZJ.LIZIZ) {
            if (getCardContext().LJ().LIZJ.LIZJ && getCardContext().LJ().LIZJ.LIZ) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        int i;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        AppCompatImageView appCompatImageView = (AppCompatImageView) findViewById(R.id.cys);
        if (!getCardContext().LJ().LIZJ.LIZIZ && appCompatImageView != null) {
            appCompatImageView.setVisibility(8);
        }
        if (C21629519e6.LJJJLL(aweme) && !C1079290e5E.LIZIZ.LIZIZ(aweme)) {
            if (appCompatImageView != null) {
                if (getCardContext().LJ().LIZJ.LIZJ) {
                    if (getCardContext().LJ().LIZJ.LIZ) {
                        appCompatImageView.setVisibility(0);
                        if (getCardContext().LJ().LIZJ.LIZLLL) {
                            i = R.drawable.__res_0x7f081ed0;
                        } else {
                            i = R.drawable.__res_0x7f081ecf;
                        }
                        appCompatImageView.setImageResource(i);
                    } else {
                        appCompatImageView.setVisibility(8);
                    }
                } else {
                    appCompatImageView.setImageResource(R.drawable.__res_0x7f081eb1);
                }
            }
        } else if (getCardContext().LJ().LIZJ.LIZIZ) {
            if (appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f081eb1);
                appCompatImageView.setVisibility(0);
            }
        } else if (appCompatImageView != null) {
            appCompatImageView.setVisibility(8);
        }
        C2204621BAb c2204621BAb = getCardContext().LJ().LIZJ;
        if (c2204621BAb.LJ && c2204621BAb.LIZIZ) {
            if ((AwemeUtilKt.LJIIL(aweme) || aweme.isOriginText) && appCompatImageView != null) {
                appCompatImageView.setImageResource(R.drawable.__res_0x7f085bf9);
                ViewExtensionsKt.LJIIIIZZ(appCompatImageView);
            }
        }
    }
}
