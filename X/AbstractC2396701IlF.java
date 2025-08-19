package X;

import android.view.View;
import android.view.animation.AnimationSet;
import android.view.animation.Interpolator;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public abstract class AbstractC2396701IlF implements InterfaceC2396641Il9 {
    public boolean LIZ = true;
    public boolean LIZIZ;
    public float LIZJ;
    public int LIZLLL;
    public int LJ;
    public float LJFF;
    public boolean LJI;
    public int LJII;
    public float LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public float LJIIL;
    public final float LJIILIIL;
    public float LJIILJJIL;
    public int LJIILL;
    public View LJIILLIIL;
    public int LJIIZILJ;
    public VideoItemParams LJIJ;
    public Pair<Integer, Float> LJIJI;
    public C21588719Uc LJIJJ;

    public abstract void LJIIJ();

    public void LJIIIZ() {
        View view = this.LJIILLIIL;
        if (view != null && view.getVisibility() == 0) {
            return;
        }
        this.LIZ = true;
    }

    public AbstractC2396701IlF() {
        UIUtils.getScreenHeight(ApplicationHolder.getApplication());
        UIUtils.getScreenWidth(ApplicationHolder.getApplication());
        this.LJIILIIL = 1.0f;
        this.LJIILJJIL = 2.14748365E9f;
        this.LJIILL = UserPublishActiveness.INVALID_VALUE;
        this.LJIIZILJ = -1;
        this.LJIJI = new Pair<>(0, Float.valueOf(0.0f));
    }

    public static float LJI() {
        int iDp2px;
        CommentService.LIZ.getClass();
        CommentServiceImpl.LLLL().getExperimentService().getClass();
        if (C1058120dX5.LIZIZ()) {
            iDp2px = CommentServiceImpl.LLLL().LJIILLIIL(ApplicationHolder.getApplication());
        } else {
            iDp2px = UnitUtils.dp2px(539.0d);
        }
        return iDp2px;
    }

    public void LJII() {
        this.LIZIZ = false;
        this.LIZJ = 0.0f;
        this.LJFF = 0.0f;
        this.LJI = false;
        this.LJII = 0;
        this.LJIIIZ = 0;
        this.LJIIJ = false;
        this.LJIIJJI = false;
        this.LJIIZILJ = -1;
        this.LJIIL = 0.0f;
        this.LJIILJJIL = 2.14748365E9f;
        this.LJIILL = UserPublishActiveness.INVALID_VALUE;
        this.LJIILLIIL = null;
        this.LIZ = true;
        this.LJIIIIZZ = 0.0f;
    }

    public final void LJIIIIZZ(VideoItemParams videoItemParams) {
        LJII();
        this.LJIJ = videoItemParams;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(boolean r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L31
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.LJIJ
            if (r0 == 0) goto L2f
            java.lang.String r1 = r0.getEventType()
        Lb:
            java.lang.String r0 = "watch_later_play"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L31
            r4 = 1
        L14:
            com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService r3 = com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService.INSTANCE
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.LJIJ
            if (r0 == 0) goto L2d
            androidx.fragment.app.Fragment r2 = r0.fragment
            java.lang.String r5 = r0.getEventType()
        L20:
            com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand r1 = new com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand
            java.lang.String r0 = "VideoScaling"
            r1.<init>(r7, r0)
            r1.LJFF = r4
            r3.toggleCleanMode(r2, r5, r1)
            return
        L2d:
            r2 = r5
            goto L20
        L2f:
            r1 = r5
            goto Lb
        L31:
            r4 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2396701IlF.LJFF(boolean):void");
    }

    public static AnimationSet LIZLLL(boolean z, C21588719Uc videoScalingConfig) {
        long j;
        Interpolator interpolatorCreate;
        Intrinsics.checkNotNullParameter(videoScalingConfig, "videoScalingConfig");
        AnimationSet animationSet = new AnimationSet(true);
        if (z) {
            j = videoScalingConfig.LJIIJ;
        } else {
            j = videoScalingConfig.LJIIJJI;
        }
        animationSet.setDuration(j);
        animationSet.setFillAfter(true);
        if (z) {
            interpolatorCreate = videoScalingConfig.LJIIL;
            if (interpolatorCreate == null) {
                interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
            }
        } else {
            interpolatorCreate = videoScalingConfig.LJIILIIL;
            if (interpolatorCreate == null) {
                interpolatorCreate = PathInterpolatorCompat.create(0.42f, 0.0f, 0.58f, 1.0f);
                Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
            }
        }
        animationSet.setInterpolator(interpolatorCreate);
        return animationSet;
    }

    public final void LJ(float f, boolean z) {
        float f2 = 120;
        if (f > f2 && this.LIZ && !IPadCommonServiceDelegate.INSTANCE.LIZIZ()) {
            LJFF(true);
            this.LIZ = false;
        } else {
            if (f > f2 || this.LIZ) {
                return;
            }
            LJFF(false);
            this.LIZ = true;
        }
    }
}
