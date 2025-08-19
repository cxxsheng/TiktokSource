package com.bytedance.alligator.tools.now.camera.shoot.album;

import X.C08G9;
import X.C1771790w6A;
import X.C1772870w7u;
import X.C1795780wir;
import X.C505950Jm2;
import X.InterfaceC1771780w69;
import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.shoot.album.NowCameraAlbumComponent;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.Postprocessor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.MomentTabState;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes30.dex */
public final class NowCameraAlbumComponent implements InterfaceC1771780w69 {
    public final NowShootViewModel LIZ;
    public final String LIZIZ;
    public CircleDraweeView LIZJ;
    public Context LIZLLL;
    public NowCameraStageViewModel LJ;
    public String LJFF;
    public CircleDraweeView LJI;
    public C505950Jm2 LJII;
    public boolean LJIIIIZZ;

    @Override // X.InterfaceC1771780w69
    public final void onPause() {
        this.LJIIIIZZ = false;
    }

    @Override // X.InterfaceC1771780w69
    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC1771780w69
    public final CircleDraweeView getActiveAlbumIcon() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1771780w69
    public final void onResume() {
        MomentPageStage momentPageStage;
        C1795780wir.LIZ().getMonitorService().i("NowCameraAlbumComponent", "resume");
        NowCameraStageViewModel nowCameraStageViewModel = this.LJ;
        if (nowCameraStageViewModel != null) {
            momentPageStage = nowCameraStageViewModel.d;
        } else {
            momentPageStage = null;
        }
        if (momentPageStage == MomentPageStage.SHOOT) {
            LIZIZ();
        }
        this.LIZ.C = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (r2 != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x007c, code lost:
    
        if (r0 == false) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x007f, code lost:
    
        LJ(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0082, code lost:
    
        return;
     */
    @Override // X.InterfaceC1771780w69
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r7 = this;
            android.content.Context r4 = r7.LIZLLL
            if (r4 != 0) goto L5
            return
        L5:
            com.ss.android.ugc.aweme.views.CircleDraweeView r6 = r7.LIZJ
            if (r6 != 0) goto La
            return
        La:
            X.0w6N r0 = X.C1795780wir.LIZ()
            X.0w6K r2 = r0.getMonitorService()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "set btn icon return:"
            r1.append(r0)
            boolean r0 = r7.LJIIIIZZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r5 = "NowCameraAlbumComponent"
            r2.i(r5, r0)
            boolean r0 = r7.LJIIIIZZ
            if (r0 == 0) goto L2e
            return
        L2e:
            boolean r2 = com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils.LJ(r4)
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 34
            r3 = 1
            if (r1 >= r0) goto L6c
            if (r2 == 0) goto L7f
        L3b:
            r7.LJIIIIZZ = r3
            X.0w6N r0 = X.C1795780wir.LIZ()
            X.0w6K r2 = r0.getMonitorService()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "set btn image icon return2:"
            r1.append(r0)
            boolean r0 = r7.LJIIIIZZ
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r5, r0)
            X.0w6N r0 = X.C1795780wir.LIZ()
            X.0w5s r2 = r0.LIZJ()
            kotlin.jvm.internal.ALambdaS611S0200000_35 r1 = new kotlin.jvm.internal.ALambdaS611S0200000_35
            r0 = 1
            r1.<init>(r7, r4, r0)
            r2.LIZ(r3, r1)
            return
        L6c:
            X.0w6N r0 = X.C1795780wir.LIZ()
            com.ss.android.ugc.aweme.closefriends.api.IMomentPrivacyPermissionService r1 = r0.LJII()
            java.lang.String r0 = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"
            boolean r0 = r1.LJI(r4, r0)
            if (r2 != 0) goto L3b
            if (r0 == 0) goto L7f
            goto L3b
        L7f:
            r7.LJ(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.alligator.tools.now.camera.shoot.album.NowCameraAlbumComponent.LIZIZ():void");
    }

    @Override // X.InterfaceC1771780w69
    public final void setViewVisibility(int i) {
        CircleDraweeView circleDraweeView = this.LIZJ;
        if (circleDraweeView != null) {
            circleDraweeView.setVisibility(i);
        }
    }

    public final void LJ(CircleDraweeView circleDraweeView) {
        Context context;
        if (circleDraweeView == null || (context = this.LIZLLL) == null) {
            return;
        }
        C1772870w7u.LJIIIZ(circleDraweeView, MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 50.0f)));
        C1772870w7u.LJIIJJI(circleDraweeView, MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 50.0f)));
        circleDraweeView.setImageResource(R.drawable.__res_0x7f081ddd);
        circleDraweeView.setBackground(C08G9.LIZ(R.color.__res_0x7f060158, context));
    }

    public NowCameraAlbumComponent(NowShootViewModel shootViewModel, String str) {
        Intrinsics.checkNotNullParameter(shootViewModel, "shootViewModel");
        this.LIZ = shootViewModel;
        this.LIZIZ = str;
    }

    public final void LJFF(Context context, String str) {
        if (Intrinsics.areEqual(str, this.LJFF) && Intrinsics.areEqual(this.LJI, this.LIZJ)) {
            return;
        }
        this.LJFF = str;
        CircleDraweeView circleDraweeView = this.LIZJ;
        this.LJI = circleDraweeView;
        if (circleDraweeView != null) {
            circleDraweeView.setBackground(null);
        }
        if (str != null && str.length() != 0) {
            CircleDraweeView circleDraweeView2 = this.LIZJ;
            if (circleDraweeView2 != null) {
                C1772870w7u.LJIIIZ(circleDraweeView2, MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 50.0f)));
                C1772870w7u.LJIIJJI(circleDraweeView2, MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 50.0f)));
                RoundingParams roundingParams = circleDraweeView2.getHierarchy().getRoundingParams();
                if (roundingParams != null) {
                    roundingParams.setCornersRadius(UIUtils.dip2Px(context, 12.0f));
                }
                AVFrescoHelper.bindImage(circleDraweeView2, FileAdapterUtils.LJII(str), MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 50.0f)), MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(context, 50.0f)), (Postprocessor) null, Bitmap.Config.ARGB_8888, new BaseControllerListener<ImageInfo>() { // from class: X.0w6O
                    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
                    public final void onFailure(String str2, Throwable th) {
                        NowCameraAlbumComponent nowCameraAlbumComponent = this.LIZ;
                        nowCameraAlbumComponent.LJ(nowCameraAlbumComponent.LIZJ);
                    }
                });
                return;
            }
            return;
        }
        LJ(this.LIZJ);
    }

    @Override // X.InterfaceC1771780w69
    public final void LIZJ(Context context, Fragment fragment, boolean z) {
        MomentTabState curTab;
        MutableLiveData<TabIndexChangeEvent> mutableLiveData;
        TabIndexChangeEvent value;
        if (context != null && fragment != null) {
            NowCameraStageViewModel nowCameraStageViewModel = this.LJ;
            if (nowCameraStageViewModel != null && (mutableLiveData = nowCameraStageViewModel.i) != null && (value = mutableLiveData.getValue()) != null) {
                curTab = value.getCurTab();
            } else {
                curTab = null;
            }
            if (curTab != MomentTabState.NOTES_MOMENT) {
                NowCameraStageViewModel nowCameraStageViewModel2 = this.LJ;
                if (nowCameraStageViewModel2 != null) {
                    nowCameraStageViewModel2.onStageChange(MomentPageStage.ALBUM);
                }
                C505950Jm2 c505950Jm2 = this.LJII;
                if (c505950Jm2 != null) {
                    c505950Jm2.a.setValue(Boolean.TRUE);
                }
                C1795780wir.LIZ().LIZJ().LIZLLL(fragment, C1795780wir.LIZ().LIZJ().LIZIZ(-1L, context, z, this.LIZ.c.isMainCameraModeInNowTab()));
            }
        }
    }

    public final void LIZLLL(ImageView imageView, Context context, Fragment fragment) {
        CircleDraweeView circleDraweeView;
        if (context == null || fragment == null) {
            return;
        }
        if (this.LJII == null) {
            FragmentActivity fragmentActivityRequireActivity = fragment.requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            this.LJII = (C505950Jm2) ViewModelProviders.of(fragmentActivityRequireActivity).get(C505950Jm2.class);
        }
        this.LJ = C1771790w6A.LIZ(fragment.getActivity());
        if (imageView instanceof CircleDraweeView) {
            circleDraweeView = (CircleDraweeView) imageView;
        } else {
            circleDraweeView = null;
        }
        this.LIZJ = circleDraweeView;
        if (circleDraweeView != null) {
            RoundingParams roundingParams = new RoundingParams();
            Context context2 = circleDraweeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            roundingParams.setCornersRadius(UIUtils.dip2Px(context2, 12.0f));
            circleDraweeView.getHierarchy().setRoundingParams(roundingParams);
            circleDraweeView.getHierarchy().setPlaceholderImage(R.color.__res_0x7f060040);
            circleDraweeView.setContentDescription(context.getString(R.string.__res_0x7f112e26));
            C1772870w7u.LJI(circleDraweeView, new ALambdaS508S0200000_35(this, fragment, 10));
        }
        this.LIZLLL = context;
        C1795780wir.LIZ().getMonitorService().i("NowCameraAlbumComponent", "attach");
    }
}
