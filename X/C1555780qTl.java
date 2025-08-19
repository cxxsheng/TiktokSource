package X;

import android.content.Context;
import android.view.MotionEvent;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.views.popupwebpage.AdPopUpWebBottomSheetContainer;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555780qTl {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final Context LIZ;
    public final AdPopUpWebBottomSheetContainer LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public boolean LJII;
    public int LJIIIIZZ;

    public final boolean LIZIZ(AwemeRawAd awemeRawAd) {
        boolean z;
        boolean z2;
        if (awemeRawAd != null && (awemeRawAd.getProfileWithWebview() == 1 || (awemeRawAd != null && awemeRawAd.getProfileWithWebview() == 2))) {
            z = true;
        } else {
            z = false;
        }
        int i = this.LJIIIIZZ;
        if (i != 7 && i != 8 && i != 55) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    public final void LIZ(int i) {
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJII = false;
        this.LIZJ = i;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.LIZLLL = (int) (ScreenUtils.getScreenHeight(this.LIZ) * 0.75d);
                    this.LJ = ScreenUtils.getScreenHeight(this.LIZ) - ScreenUtils.getStatusBarHeight();
                    return;
                }
                return;
            }
            this.LIZLLL = ScreenUtils.getScreenHeight(this.LIZ) - ScreenUtils.getStatusBarHeight();
            return;
        }
        this.LIZLLL = (int) (ScreenUtils.getScreenHeight(this.LIZ) * 0.75d);
    }

    public final void LIZJ(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LIZJ;
        if (i != 2) {
            if (i == 3 && !this.LJII) {
                int action = event.getAction();
                if (action != 0) {
                    if (action == 1 && Math.abs(event.getX() - this.LJFF) < 100.0f && Math.abs(event.getY() - this.LJI) < 100.0f) {
                        this.LIZIZ.a.setState(3);
                        this.LJII = true;
                        return;
                    }
                    return;
                }
                this.LJFF = (int) event.getX();
                this.LJI = (int) event.getY();
                return;
            }
            return;
        }
        this.LIZLLL = ScreenUtils.getScreenHeight(this.LIZ) - ScreenUtils.getStatusBarHeight();
    }

    public C1555780qTl(Context context, AdPopUpWebBottomSheetContainer bottomSheetContainer) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bottomSheetContainer, "bottomSheetContainer");
        this.LIZ = context;
        this.LIZIZ = bottomSheetContainer;
        this.LIZJ = 2;
        LIZ(2);
    }
}
