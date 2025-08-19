package X;

import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.videoscaling.VideoScalingWhenDestroyConfig;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IlE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public abstract class AbstractC2396691IlE implements C1IUO, DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    public boolean a = true;
    public boolean b;
    public float c;
    public int d;
    public int e;
    public float f;
    public boolean g;
    public int h;
    public int i;
    public boolean j;
    public boolean k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public final float f5040m;
    public float n;
    public int o;
    public View p;
    public int q;
    public VideoItemParams r;
    public Pair<Integer, Float> s;

    /* renamed from: t, reason: collision with root package name */
    public VideoScalingParams f5041t;

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    public void onResume() {
        View view = this.p;
        if (view != null && view.getVisibility() == 0) {
            return;
        }
        this.a = true;
    }

    public AbstractC2396691IlE() {
        UIUtils.getScreenHeight(ApplicationHolder.getApplication());
        UIUtils.getScreenWidth(ApplicationHolder.getApplication());
        this.f5040m = 1.0f;
        this.n = 2.14748365E9f;
        this.o = UserPublishActiveness.INVALID_VALUE;
        this.q = -1;
        this.s = new Pair<>(0, Float.valueOf(0.0f));
    }

    public static float LJFF() {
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

    public void LJI() {
        this.b = false;
        this.c = 0.0f;
        this.f = 0.0f;
        this.g = false;
        this.h = 0;
        this.i = 0;
        this.j = false;
        this.k = false;
        this.q = -1;
        this.l = UnitUtils.dp2px(539.0d);
        this.n = 2.14748365E9f;
        this.o = UserPublishActiveness.INVALID_VALUE;
        this.p = null;
        this.a = true;
    }

    public void LJIIIIZZ() {
        Fragment fragment;
        Lifecycle lifecycle;
        LJI();
        if (((Boolean) VideoScalingWhenDestroyConfig.LIZ.getValue()).booleanValue()) {
            View view = this.p;
            if (view != null) {
                view.clearAnimation();
            }
            VideoItemParams videoItemParams = this.r;
            if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && (lifecycle = fragment.getLifecycle()) != null) {
                lifecycle.removeObserver(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(boolean r7) {
        /*
            r6 = this;
            r5 = 0
            if (r7 == 0) goto L31
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.r
            if (r0 == 0) goto L2f
            java.lang.String r1 = r0.getEventType()
        Lb:
            java.lang.String r0 = "watch_later_play"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L31
            r4 = 1
        L14:
            com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService r3 = com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService.INSTANCE
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.r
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
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2396691IlE.LJ(boolean):void");
    }

    public final void LJII(VideoItemParams videoItemParams) {
        Lifecycle lifecycle;
        Lifecycle lifecycle2;
        LJI();
        this.r = videoItemParams;
        if (((Boolean) VideoScalingWhenDestroyConfig.LIZ.getValue()).booleanValue() && videoItemParams != null) {
            Fragment fragment = videoItemParams.fragment;
            if (fragment != null && (lifecycle2 = fragment.getLifecycle()) != null) {
                lifecycle2.removeObserver(this);
            }
            Fragment fragment2 = videoItemParams.fragment;
            if (fragment2 != null && (lifecycle = fragment2.getLifecycle()) != null) {
                lifecycle.addObserver(this);
            }
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (((Boolean) VideoScalingWhenDestroyConfig.LIZ.getValue()).booleanValue()) {
            View view = this.p;
            if (view != null) {
                view.clearAnimation();
            }
            owner.getLifecycle().removeObserver(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(float r6) {
        /*
            r5 = this;
            r0 = 120(0x78, float:1.68E-43)
            float r4 = (float) r0
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            r3 = 1
            r2 = 0
            if (r0 <= 0) goto L3e
            boolean r0 = r5.a
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate.INSTANCE
            boolean r0 = r0.isFoldDevice()
            if (r0 == 0) goto L37
            X.1IlR r1 = X.C2396821IlR.LIZIZ
            boolean r0 = r1.LJIIIZ()
            if (r0 == 0) goto L37
            boolean r0 = r1.LJIJI()
            if (r0 != 0) goto L29
            boolean r0 = r1.LJIILJJIL()
            if (r0 != 0) goto L37
        L29:
            X.1CrX r0 = X.C2247721CrX.LIZIZ
            boolean r0 = r0.LIZJ()
        L2f:
            if (r0 != 0) goto L3e
            r5.LJ(r3)
            r5.a = r2
        L36:
            return
        L37:
            com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate r0 = com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate.INSTANCE
            boolean r0 = r0.LIZIZ()
            goto L2f
        L3e:
            int r0 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r0 > 0) goto L36
            boolean r0 = r5.a
            if (r0 != 0) goto L36
            r5.LJ(r2)
            r5.a = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2396691IlE.LIZLLL(float):void");
    }
}
