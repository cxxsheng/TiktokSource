package X;

import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.view.RadiusFrameLayout;
import com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior;
import com.bytedance.ies.bullet.container.popup.ui.draggable.DraggableDialog;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupDialog;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0q4X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540140q4X extends AbstractC1540160q4Z {
    public BottomSheetBehavior<View> LIZIZ;
    public final List<BottomSheetBehavior.BottomSheetCallback> LIZJ;
    public final Boolean LIZLLL;
    public Integer LJ;
    public C1540180q4b LJFF;

    @Override // X.AbstractC1540160q4Z
    public final int LJFF() {
        return R.drawable.__res_0x7f08315e;
    }

    @Override // X.AbstractC1540160q4Z
    public final void LJI() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.LIZIZ;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.A = 5;
        }
    }

    @Override // X.AbstractC1540160q4Z
    public final void LJIIJ() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.LIZIZ;
        if (bottomSheetBehavior != null) {
            bottomSheetBehavior.A = 4;
        }
    }

    @Override // X.AbstractC1540160q4Z
    public final AbsPopupDialog LJIIIIZZ() {
        return new DraggableDialog(this.LIZ.requireContext());
    }

    @Override // X.AbstractC1540160q4Z
    public final void LIZIZ() {
        BottomSheetBehavior<View> bottomSheetBehavior = this.LIZIZ;
        if (bottomSheetBehavior != null) {
            if (bottomSheetBehavior.A == 5) {
                this.LIZ.dismiss();
            } else {
                bottomSheetBehavior.A = 5;
            }
        }
    }

    @Override // X.AbstractC1540160q4Z
    public final ObjectAnimator LIZJ() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ.getPopupContainerView(), "translationY", LJIIL(), 0.0f);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(fragment.popupCo…  getVisibleOffset(), 0f)");
        return objectAnimatorOfFloat;
    }

    @Override // X.AbstractC1540160q4Z
    public final ObjectAnimator LIZLLL() {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ.getPopupContainerView(), "translationY", 0.0f, LJIIL());
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat, "ofFloat(fragment.popupCo…  0f, getVisibleOffset())");
        return objectAnimatorOfFloat;
    }

    public final float LJIIL() {
        int iLIZIZ;
        int i;
        BottomSheetBehavior<View> bottomSheetBehavior = this.LIZIZ;
        if (bottomSheetBehavior != null) {
            int i2 = bottomSheetBehavior.A;
            if (i2 == 3) {
                iLIZIZ = bottomSheetBehavior.s;
            } else {
                if (i2 == 4) {
                    if (bottomSheetBehavior.e) {
                        i = -1;
                    } else {
                        i = bottomSheetBehavior.d;
                    }
                    return i;
                }
                iLIZIZ = UIUtils.LIZIZ(UIUtils.LIZJ(this.LIZ.getAct()).LIZIZ, this.LIZ.getAct());
            }
        } else {
            iLIZIZ = UIUtils.LIZIZ(UIUtils.LIZJ(this.LIZ.getAct()).LIZIZ, this.LIZ.getAct());
        }
        return iLIZIZ;
    }

    @Override // X.AbstractC1540160q4Z
    public final float[] LJ() {
        return new float[]{this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), this.LIZ.getConfig().getRadius(), 0.0f, 0.0f, 0.0f, 0.0f};
    }

    /* JADX WARN: Type inference failed for: r0v56, types: [X.0q4b, com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior$BottomSheetCallback] */
    @Override // X.AbstractC1540160q4Z
    public final void LIZ() {
        DraggableDialog draggableDialog;
        int iIntValue;
        Integer num;
        if (!this.LIZ.isContainerViewInitialized()) {
            return;
        }
        RadiusFrameLayout radiusFrameLayout = (RadiusFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getPopupContainerView(), R.id.csr);
        if (radiusFrameLayout != null) {
            radiusFrameLayout.setRadius(LJ());
        }
        Dialog dialog = this.LIZ.getDialog();
        if ((dialog instanceof DraggableDialog) && (draggableDialog = (DraggableDialog) dialog) != null) {
            draggableDialog.setCanceledOnTouchOutside(this.LIZ.getConfig().getCloseByMask());
            Function0<Boolean> callbackIfMaskCancel = draggableDialog.getCallbackIfMaskCancel();
            if (callbackIfMaskCancel != null) {
                draggableDialog.setCanceledOnTouchOutside(callbackIfMaskCancel.invoke().booleanValue());
            }
            View viewFindViewById = draggableDialog.findViewById(R.id.csk);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (this.LIZ.getConfig().getHeight() > 0 || this.LIZ.getConfig().getUniformStyleAdapter()) {
                layoutParams.height = this.LIZ.getConfig().getHeight();
            }
            if (this.LIZ.getConfig().getWidth() > 0 || this.LIZ.getConfig().getUniformStyleAdapter()) {
                layoutParams.width = this.LIZ.getConfig().getWidth();
            }
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                if (this.LJ == null) {
                    this.LJ = Integer.valueOf(((CoordinatorLayout.LayoutParams) layoutParams).gravity);
                }
                if (LJII()) {
                    num = 8388613;
                } else {
                    num = this.LJ;
                }
                if (num != null) {
                    ((CoordinatorLayout.LayoutParams) layoutParams).gravity = num.intValue();
                }
            }
            Integer dragUppingThreshold = this.LIZ.getConfig().getDragUppingThreshold();
            if (dragUppingThreshold != null && (iIntValue = dragUppingThreshold.intValue()) > 0) {
                ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getPopupContainerView(), R.id.csq).getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams.topMargin = -iIntValue;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getPopupContainerView(), R.id.csq), marginLayoutParams);
            }
            this.LIZIZ = BottomSheetBehavior.LJI(viewFindViewById);
        }
        final BottomSheetBehavior<View> bottomSheetBehavior = this.LIZIZ;
        if (bottomSheetBehavior != null) {
            Iterator it = ((ArrayList) this.LIZJ).iterator();
            while (it.hasNext()) {
                bottomSheetBehavior.LJFF((BottomSheetBehavior.BottomSheetCallback) it.next());
            }
            ((ArrayList) this.LIZJ).clear();
            boolean zBooleanValue = false;
            bottomSheetBehavior.setFitToContents(false);
            bottomSheetBehavior.q = this.LIZ.getConfig().getDragByGesture();
            bottomSheetBehavior.setHideable(this.LIZ.getConfig().getCloseByGesture());
            bottomSheetBehavior.S = this.LIZ.getAnimController$anniex_release();
            Boolean bool = this.LIZLLL;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            }
            bottomSheetBehavior.x = zBooleanValue;
            bottomSheetBehavior.P = this.LIZ.getConfig().getCompatCoordinateLayoutScollView();
            if (this.LIZ.getConfig().getHeight() < 0) {
                bottomSheetBehavior.s = this.LIZ.getConfig().getScreenHeight();
                bottomSheetBehavior.setPeekHeight(this.LIZ.getConfig().getScreenHeight() - 1);
                bottomSheetBehavior.p = true;
                bottomSheetBehavior.A = 3;
                return;
            }
            if (this.LIZ.getConfig().getDragHeight() > 0 && this.LIZ.getConfig().getHeight() >= this.LIZ.getConfig().getDragHeight()) {
                bottomSheetBehavior.s = this.LIZ.getConfig().getHeight();
                bottomSheetBehavior.setPeekHeight(this.LIZ.getConfig().getHeight() - 1);
                bottomSheetBehavior.p = true;
                bottomSheetBehavior.A = 3;
                return;
            }
            bottomSheetBehavior.setPeekHeight(this.LIZ.getConfig().getHeight());
            if (this.LIZ.getConfig().getDragHeight() > 0) {
                bottomSheetBehavior.s = this.LIZ.getConfig().getDragHeight();
            }
            bottomSheetBehavior.p = !this.LIZ.getConfig().getDragBack();
            bottomSheetBehavior.f7568t = this.LIZ.getConfig().getDragUpThreshold();
            bottomSheetBehavior.u = this.LIZ.getConfig().getDragDownThreshold();
            bottomSheetBehavior.v = this.LIZ.getConfig().getPeekDownCloseThreshold();
            bottomSheetBehavior.w = this.LIZ.getConfig().getDragDownCloseThreshold();
            Integer dragUppingThreshold2 = this.LIZ.getConfig().getDragUppingThreshold();
            if (dragUppingThreshold2 != null) {
                bottomSheetBehavior.y = dragUppingThreshold2.intValue();
            }
            bottomSheetBehavior.A = 4;
            if (this.LJFF != null) {
                return;
            }
            ?? r0 = new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0q4b
                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onBottomSheetSizeChanged(View bottomSheet) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) throws JSONException {
                    String str;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 1) {
                        if (i != 3) {
                            if (i == 4) {
                                str = "enterHalfScreen";
                            } else {
                                return;
                            }
                        } else {
                            str = "enterFullScreen";
                        }
                    } else {
                        BottomSheetBehavior<View> bottomSheetBehavior2 = this.a.LIZIZ;
                        if (bottomSheetBehavior2 != null && bottomSheetBehavior2.z == 3) {
                            str = "leaveFullScreen";
                        } else {
                            str = "leaveHalfScreen";
                        }
                    }
                    AbsPopupFragment absPopupFragment = this.a.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", str);
                    absPopupFragment.sendEventToFE("popupStatusChange", jSONObject);
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onBottomSheetChangeMarginTop(View bottomSheet, int i) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    BottomSheetBehavior<View> bottomSheetBehavior2 = bottomSheetBehavior;
                    int i2 = bottomSheetBehavior2.s - bottomSheetBehavior2.y;
                    ViewGroup.LayoutParams layoutParams3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ.getPopupContainerView(), R.id.csq).getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams3;
                    if (i > 0) {
                        int i3 = marginLayoutParams2.topMargin;
                        int i4 = bottomSheetBehavior.y;
                        if (i3 != (-i4)) {
                            marginLayoutParams2.topMargin = -i4;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ.getPopupContainerView(), R.id.csq), marginLayoutParams2);
                            return;
                        }
                        return;
                    }
                    if (bottomSheet.getHeight() - i == bottomSheetBehavior.s) {
                        marginLayoutParams2.topMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ.getPopupContainerView(), R.id.csq), marginLayoutParams2);
                    } else {
                        if (bottomSheet.getHeight() - i < i2) {
                            return;
                        }
                        marginLayoutParams2.topMargin = -(bottomSheetBehavior.s - (bottomSheet.getHeight() - i));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.LIZ.getPopupContainerView(), R.id.csq), marginLayoutParams2);
                    }
                }
            };
            this.LJFF = r0;
            bottomSheetBehavior.LJFF(r0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1540140q4X(AbsPopupFragment fragment) {
        Boolean boolLLIL;
        CommonConfig commonConfig;
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZJ = new ArrayList();
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null) {
            boolLLIL = commonConfig.LLIL();
        } else {
            boolLLIL = null;
        }
        this.LIZLLL = boolLLIL;
    }

    @Override // X.AbstractC1540160q4Z
    public final void LJIIIZ(int i, boolean z, Integer num) {
        Dialog dialog = this.LIZ.getDialog();
        View viewFindViewById = null;
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(android.R.id.content);
        }
        if ((viewFindViewById instanceof FrameLayout) && viewFindViewById != null) {
            viewFindViewById.setPadding(0, 0, 0, i);
            viewFindViewById.requestLayout();
        }
    }

    public final boolean LJIIJJI(int i, final boolean z, final Function1 function1) {
        final BottomSheetBehavior<View> bottomSheetBehavior;
        if ((this.LIZ.getDialog() instanceof DraggableDialog) && (bottomSheetBehavior = this.LIZIZ) != null) {
            final int i2 = bottomSheetBehavior.A;
            int iLIZIZ = UIUtils.LIZIZ((UIUtils.LIZJ(this.LIZ.getAct()).LIZIZ * i) / 100, this.LIZ.getAct());
            bottomSheetBehavior.LJFF(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0q4h
                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View bottomSheet, float f) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i3) {
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                }

                @Override // com.bytedance.ies.bullet.container.popup.ui.draggable.BottomSheetBehavior.BottomSheetCallback
                public final void onStateUpdate(View view, int i3) {
                    int expandedOffset;
                    if (i3 == i2) {
                        bottomSheetBehavior.f7565J.remove(this);
                        if (view != null) {
                            int i4 = i2;
                            BottomSheetBehavior<View> bottomSheetBehavior2 = bottomSheetBehavior;
                            if (i4 != 3) {
                                if (i4 != 4) {
                                    expandedOffset = bottomSheetBehavior2.getExpandedOffset();
                                } else {
                                    expandedOffset = bottomSheetBehavior2.n;
                                }
                            } else {
                                expandedOffset = bottomSheetBehavior2.G - bottomSheetBehavior2.s;
                            }
                            view.getLayoutParams().height = bottomSheetBehavior2.G - expandedOffset;
                            view.requestLayout();
                        }
                        bottomSheetBehavior.q = z;
                        Function1<Boolean, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(Boolean.TRUE);
                        }
                    }
                }
            });
            bottomSheetBehavior.q = true;
            if (i2 != 3) {
                if (i2 == 4) {
                    bottomSheetBehavior.setPeekHeight(iLIZIZ);
                }
            } else {
                bottomSheetBehavior.s = iLIZIZ;
            }
            bottomSheetBehavior.LJIIIIZZ(i2);
            return true;
        }
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
            return false;
        }
        return false;
    }
}
