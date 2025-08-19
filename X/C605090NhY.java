package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605090NhY extends AbstractC605140Nhd<StoreV2ProductItemVO> {
    public LinearLayout h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C605090NhY(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC605140Nhd
    public final void LLJL(final StoreV2ProductItemVO storeV2ProductItemVO) {
        boolean zAreEqual;
        List<C605560NiJ> listLIZIZ;
        LinearLayout linearLayout;
        if (this.a.LJ() == LayoutTypes.RECYCLER_VIEW_ITEM_SINGLE) {
            LinearLayout linearLayout2 = this.h;
            if (linearLayout2 != null) {
                ExtensionsKt.gone(linearLayout2);
                return;
            }
            return;
        }
        LinearLayout linearLayout3 = (LinearLayout) getQuery().find(R.id.y8e).view();
        this.h = linearLayout3;
        if (storeV2ProductItemVO != null) {
            C2062907vs c2062907vs = storeV2ProductItemVO.K;
            if (c2062907vs != null) {
                zAreEqual = Intrinsics.areEqual(c2062907vs.LIZ(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            LinearLayout linearLayout4 = this.h;
            if (linearLayout4 != null) {
                linearLayout4.setVisibility(0);
            }
            LinearLayout linearLayout5 = this.h;
            if (linearLayout5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout5);
            }
            C2062907vs c2062907vs2 = storeV2ProductItemVO.K;
            if (c2062907vs2 != null && (listLIZIZ = c2062907vs2.LIZIZ()) != null) {
                final int i = 0;
                for (final C605560NiJ c605560NiJ : listLIZIZ) {
                    int i2 = i + 1;
                    String strLIZJ = c605560NiJ.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = c605560NiJ.LIZ();
                    }
                    if (strLIZJ != null && (linearLayout = this.h) != null) {
                        ECDraweeView eCDraweeView = new ECDraweeView(getQContext().context(), null, 0);
                        eCDraweeView.setAdjustMode(1);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(eCDraweeView, new ViewGroup.MarginLayoutParams(-2, eCDraweeView.getDp(36)));
                        ImageHelper.LJ(eCDraweeView, strLIZJ, this.a.LJIIJJI(Integer.valueOf(storeV2ProductItemVO.w)), null, null, 120);
                        eCDraweeView.setCornerRadius(DimensUtilKt.getDpFloat(8));
                        eCDraweeView.setBorderWidth(1.0f);
                        eCDraweeView.setBorderColor(83886080);
                        C0DU9.LJ(eCDraweeView, false, 0, 0, eCDraweeView.getDp(5), 0);
                        if (zAreEqual) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(eCDraweeView, new View.OnClickListener() { // from class: X.0NhZ
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ViewEventTracker.onViewClick(view);
                                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                        LIZ(this, view);
                                    } else {
                                        OperateMonitor.onClick(view, ViewOnClickListenerC605100NhZ.class.getName());
                                        LIZ(this, view);
                                    }
                                }

                                public static void LIZ(ViewOnClickListenerC605100NhZ viewOnClickListenerC605100NhZ, View view) {
                                    View view2 = viewOnClickListenerC605100NhZ.a.getQuery().find(R.id.x9x).view();
                                    View view3 = viewOnClickListenerC605100NhZ.a.getQuery().find(R.id.y7g).view();
                                    View view4 = viewOnClickListenerC605100NhZ.a.getQuery().find(R.id.y73).view();
                                    GenericDraweeView genericDraweeView = (GenericDraweeView) viewOnClickListenerC605100NhZ.a.getQuery().find(R.id.y7e).view();
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(genericDraweeView, new FrameLayout.LayoutParams(view3.getWidth(), view3.getWidth(), 16));
                                    ExtensionsKt.gone(view2);
                                    ExtensionsKt.gone(view4);
                                    genericDraweeView.setVisibility(0);
                                    String strLIZJ2 = c605560NiJ.LIZJ();
                                    if (strLIZJ2 == null) {
                                        strLIZJ2 = c605560NiJ.LIZ();
                                    }
                                    String simpleName = null;
                                    ImageHelper.LJ(genericDraweeView, strLIZJ2, viewOnClickListenerC605100NhZ.a.a.LJIILJJIL(null), null, null, 120);
                                    viewOnClickListenerC605100NhZ.a.b.LJI(storeV2ProductItemVO, i);
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            String strLIZ = v2.LIZ();
                                            StringBuilder sb = new StringBuilder();
                                            sb.append(System.currentTimeMillis());
                                            sb.append(",2,");
                                            sb.append(viewOnClickListenerC605100NhZ.toString());
                                            sb.append(',');
                                            if (view != null) {
                                                simpleName = view.getClass().getSimpleName();
                                            }
                                            sb.append(simpleName);
                                            sb.append(',');
                                            sb.append(strLIZ);
                                            C0XNL.LIZJ.LIZ(sb.toString());
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.e.sto.pro14.pre.el.mainimage.ECProductCardSkuImagePresenter$bindSkuImages$1$1$1$1", "com_bytedance_android_ec_store_product_presenter_element_mainimage_ECProductCardSkuImagePresenter$bindSkuImages$1$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            });
                        }
                        linearLayout.addView(eCDraweeView);
                    }
                    i = i2;
                }
                return;
            }
            return;
        }
        if (linearLayout3 != null) {
            ExtensionsKt.gone(linearLayout3);
        }
    }
}
