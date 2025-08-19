package X;

import android.content.Context;
import android.os.Handler;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.live.api.commerce.smallwindow.model.EcomLiveBizWindowAbilityEnv;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.bytedance.android.livesdk.livecommerce.room.smallwindow.enums.LabelType;
import com.bytedance.android.livesdk.livecommerce.room.smallwindow.view.carouseview.CarouselView;
import com.bytedance.android.livesdk.livecommerce.room.smallwindow.viewmodel.LiveSmallWindowViewModel;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0zUi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902330zUi extends FrameLayout {
    public EcomLiveBizWindowAbilityEnv a;
    public final Lazy b;
    public final List<C1902320zUh> c;
    public final Lazy d;
    public final CarouselView e;
    public final View f;
    public InterfaceC1902450zUu g;
    public InterfaceC1902450zUu h;

    private final LiveSmallWindowViewModel getViewModel() {
        return (LiveSmallWindowViewModel) this.d.getValue();
    }

    public final Set<Long> getHasSeeId() {
        return (Set) this.b.getValue();
    }

    public final void LIZIZ() {
        LiveSmallWindowViewModel viewModel = getViewModel();
        viewModel.getClass();
        viewModel.LJFF = CoreRequests.LJIIIZ(viewModel.LIZ, viewModel.LIZIZ, new C1902370zUm(viewModel));
    }

    public final void LIZJ() {
        LiveSmallWindowViewModel viewModel = getViewModel();
        Disposable disposable = viewModel.LJFF;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = viewModel.LJFF;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            viewModel.LJFF = null;
        }
        QmiHandler.removeCallbacks2((Handler) viewModel.LIZJ.getValue(), viewModel.LIZLLL);
    }

    public final void LJ(boolean z) {
        C1902320zUh data;
        C1902310zUg c1902310zUg;
        C1902310zUg c1902310zUg2;
        InterfaceC1902450zUu interfaceC1902450zUu = this.g;
        C1902320zUh data2 = null;
        if ((interfaceC1902450zUu instanceof C1902310zUg) && (c1902310zUg2 = (C1902310zUg) interfaceC1902450zUu) != null) {
            data = c1902310zUg2.getData();
        } else {
            data = null;
        }
        InterfaceC1902450zUu interfaceC1902450zUu2 = this.h;
        if ((interfaceC1902450zUu2 instanceof C1902310zUg) && (c1902310zUg = (C1902310zUg) interfaceC1902450zUu2) != null) {
            data2 = c1902310zUg.getData();
        }
        if (!z ? data != null : data2 != null) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
                return;
            }
            return;
        }
        View view2 = this.f;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.sma16.v.liv700.LiveSmallWindowView", "com_bytedance_android_livesdk_livecommerce_room_smallwindow_view_livesmallwindowview_LiveSmallWindowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1902330zUi(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(21));
        this.c = new ArrayList();
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 39));
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0e10, this, true);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o2x);
        this.e = (CarouselView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.o2y);
    }

    public final boolean LIZ(List<C1902320zUh> list) {
        C1902320zUh c1902320zUh;
        Long lLIZJ;
        C1902310zUg c1902310zUg;
        C1902320zUh data;
        if (list.size() == 1 && (c1902320zUh = (C1902320zUh) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            Integer numLIZLLL = c1902320zUh.LIZLLL();
            int type = LabelType.EXPLAIN.getType();
            if (numLIZLLL != null && numLIZLLL.intValue() == type) {
                InterfaceC1902450zUu interfaceC1902450zUu = this.g;
                Long lLIZJ2 = null;
                if ((interfaceC1902450zUu instanceof C1902310zUg) && (c1902310zUg = (C1902310zUg) interfaceC1902450zUu) != null && (data = c1902310zUg.getData()) != null) {
                    lLIZJ = data.LIZJ();
                } else {
                    lLIZJ = null;
                }
                C1902320zUh c1902320zUh2 = (C1902320zUh) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                if (c1902320zUh2 != null) {
                    lLIZJ2 = c1902320zUh2.LIZJ();
                }
                if (Intrinsics.areEqual(lLIZJ, lLIZJ2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void LIZLLL(boolean z) {
        final C1902310zUg c1902310zUg;
        float fLongValue;
        String strLIZ;
        Long lLIZIZ;
        C1902320zUh c1902320zUh = null;
        if (!((ArrayList) this.c).isEmpty()) {
            c1902320zUh = (C1902320zUh) ((ArrayList) this.c).remove(0);
        }
        InterfaceC1902450zUu interfaceC1902450zUu = this.h;
        if ((interfaceC1902450zUu instanceof C1902310zUg) && (c1902310zUg = (C1902310zUg) interfaceC1902450zUu) != null) {
            EcomLiveBizWindowAbilityEnv ecomLiveBizWindowAbilityEnv = this.a;
            c1902310zUg.b = c1902320zUh;
            c1902310zUg.a = ecomLiveBizWindowAbilityEnv;
            if (c1902320zUh != null) {
                c1902310zUg.setVisibility(0);
                ECUrlModel eCUrlModelLIZIZ = c1902320zUh.LIZIZ();
                final C964460b61 c964460b61LJ = c1902320zUh.LJ();
                if (eCUrlModelLIZIZ == null) {
                    c1902310zUg.c.setVisibility(8);
                } else {
                    c1902310zUg.c.setVisibility(0);
                    c1902310zUg.c.setAutoPlayAnimation(true);
                    ViewGroup.LayoutParams layoutParams = c1902310zUg.c.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(eCUrlModelLIZIZ.getWidth()));
                        layoutParams.height = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(eCUrlModelLIZIZ.getHeight()));
                    }
                    c1902310zUg.c.requestLayout();
                    ImageHelper.LIZIZ(c1902310zUg.c, eCUrlModelLIZIZ, new C1886380z4z("ec_live", "ec_live_small_window_icon"), null, null, null, null);
                }
                TextView textView = c1902310zUg.d;
                if (c964460b61LJ != null && (lLIZIZ = c964460b61LJ.LIZIZ()) != null) {
                    fLongValue = lLIZIZ.longValue();
                } else {
                    fLongValue = 10.0f;
                }
                textView.setTextSize(1, fLongValue);
                if (c964460b61LJ != null && (strLIZ = c964460b61LJ.LIZ()) != null) {
                    ECColorUtils.INSTANCE.getClass();
                    Integer numLIZIZ = ECColorUtils.LIZIZ(strLIZ);
                    if (numLIZIZ != null) {
                        textView.setTextColor(numLIZIZ.intValue());
                    }
                }
                TimonTransmit.android_view_View_post(c1902310zUg, new Runnable() { // from class: X.0zUe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strLIZJ;
                        int width;
                        int iLIZJ;
                        ECUrlModel eCUrlModelLIZIZ2;
                        C1902310zUg c1902310zUg2 = c1902310zUg;
                        TextView textView2 = c1902310zUg2.d;
                        C964460b61 c964460b61 = c964460b61LJ;
                        String strSubstring = "";
                        if (c964460b61 == null || (strLIZJ = c964460b61.LIZJ()) == null) {
                            strLIZJ = "";
                        }
                        TextPaint paint = c1902310zUg.d.getPaint();
                        c1902310zUg2.getClass();
                        ECLogService.INSTANCE.tag("CarouseViewItem").d("content = " + strLIZJ + " width = " + c1902310zUg2.getMeasuredWidth());
                        if (strLIZJ.length() != 0 && paint != null) {
                            C1902320zUh c1902320zUh2 = c1902310zUg2.b;
                            if (c1902320zUh2 != null && (eCUrlModelLIZIZ2 = c1902320zUh2.LIZIZ()) != null) {
                                width = eCUrlModelLIZIZ2.getWidth();
                            } else {
                                width = 0;
                            }
                            int iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(Integer.valueOf(width)) + UtilityKotlinExtentionsKt.LIZJ(4);
                            if (c1902310zUg2.getMeasuredWidth() > 0) {
                                iLIZJ = c1902310zUg2.getMeasuredWidth();
                            } else {
                                iLIZJ = UtilityKotlinExtentionsKt.LIZJ(100) - UtilityKotlinExtentionsKt.LIZJ(2);
                            }
                            int i = iLIZJ - iLIZJ2;
                            for (int i2 = 0; i2 < strLIZJ.length(); i2++) {
                                try {
                                    strSubstring = strSubstring + strLIZJ.charAt(i2);
                                    if (paint.measureText(strSubstring) >= i) {
                                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                        break;
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.li.liv.r.sma16.v.liv700.car55", "grea1te", "java/lang/Throwable", ProfileManager.VERSION);
                                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                                }
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            strSubstring = strLIZJ;
                        }
                        textView2.setText(strSubstring);
                    }
                });
            } else {
                c1902310zUg.setVisibility(8);
            }
        }
        if (z) {
            CarouselView carouselView = this.e;
            if (carouselView != null) {
                carouselView.LJ();
            }
            CarouselView carouselView2 = this.e;
            if (carouselView2 != null) {
                carouselView2.LIZ();
                return;
            }
            return;
        }
        CarouselView carouselView3 = this.e;
        if (carouselView3 == null) {
            return;
        }
        carouselView3.LIZLLL();
    }
}
