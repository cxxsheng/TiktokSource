package X;

import android.app.Activity;
import android.graphics.Rect;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.story.detailfeed.component.StoryPublishComponent;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0mYn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1405140mYn {
    public final InterfaceC1405160mYp LIZ;
    public boolean LIZIZ;
    public int LIZJ;
    public DuxPopupNotice LIZLLL;
    public IMomentPublishModel LJ;

    public final void LIZ() {
        DuxPopupNotice duxPopupNotice;
        this.LIZJ = -1;
        boolean z = false;
        this.LIZIZ = false;
        DuxPopupNotice duxPopupNotice2 = this.LIZLLL;
        if (duxPopupNotice2 != null && duxPopupNotice2.isShowing()) {
            z = true;
        }
        if (z && (duxPopupNotice = this.LIZLLL) != null) {
            duxPopupNotice.hide(DuxPopupNotice.HideReason.HIDE_MANUAL);
        }
        this.LIZLLL = null;
    }

    public C1405140mYn(StoryPublishComponent handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZ = handler;
        this.LIZJ = -1;
    }

    public final void LIZIZ(IMomentPublishModel iMomentPublishModel) {
        Activity validTopActivity;
        Display defaultDisplay;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        this.LJ = iMomentPublishModel;
        if (iMomentPublishModel != null && iMomentPublishModel.isIdleOrFailed() && (validTopActivity = ActivityStack.getValidTopActivity()) != null) {
            DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
            DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(validTopActivity, C19DQ.LIZIZ);
            ImageView imageView = new ImageView(validTopActivity);
            imageView.setImageResource(R.drawable.__res_0x7f081db8);
            builder.setLeftView(imageView);
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            builder.setLeftTitle(brandService.getString(R.string.__res_0x7f112d73, BrandService.LIZIZ));
            builder.setLeftTextAttrs(AFLambdaS356S0000000_4.get$arr$(175));
            builder.setRightTitle(validTopActivity.getString(R.string.__res_0x7f112d78));
            builder.setRightTextAttrs(new ALambdaS886S0100000_2(validTopActivity, 171));
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            Rect rect = new Rect();
            Window window = validTopActivity.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, rect);
            }
            DisplayMetrics displayMetrics = new DisplayMetrics();
            if (Build.VERSION.SDK_INT >= 30) {
                Display display = validTopActivity.getDisplay();
                if (display != null) {
                    display.getRealMetrics(displayMetrics);
                }
            } else {
                WindowManager windowManager = validTopActivity.getWindowManager();
                if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                    defaultDisplay.getRealMetrics(displayMetrics);
                }
            }
            builder.setYOffset(iRoundToInt + (displayMetrics.heightPixels - (rect.top + rect.height())) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.setRightAction(new ALambdaS913S0100000_29(this, 80));
            builder.setCallback(new InterfaceC2285111EPq() { // from class: X.0mYo
                @Override // X.InterfaceC2285111EPq
                public final void LIZLLL(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZIZ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                }

                @Override // X.InterfaceC2285111EPq
                public final void LIZJ(DuxPopupNotice obj) {
                    Intrinsics.checkNotNullParameter(obj, "obj");
                    this.LIZ.LIZ();
                    this.LIZ.LIZ.onHide();
                }
            });
            builder.setFocusable(false);
            builder.setOutsideTouchable(false);
            builder.setUseDefaultAnchorView(false);
            builder.setDuration(8000L);
            DuxPopupNotice duxPopupNoticeBuild = builder.build();
            if (duxPopupNoticeBuild != null) {
                if (!this.LIZIZ || this.LIZJ != 1) {
                    LIZ();
                    this.LIZJ = 1;
                    this.LIZIZ = true;
                    this.LIZLLL = duxPopupNoticeBuild;
                    duxPopupNoticeBuild.show();
                    return;
                }
                return;
            }
        }
        LIZ();
    }
}
