package Y;

import X.C1433630nIk;
import X.C653730Pdo;
import X.C656710Pic;
import X.C672720QKd;
import X.C672760QKh;
import X.InterfaceC655600Pgp;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.effect.gesture.EffectGestureDetectorV2;
import com.bytedance.android.live.ktv.common.ordersong.feedback.KtvMusicFeedbackDialog;
import com.bytedance.android.live.ktv.common.search.view.CommonSearchEnterView;
import com.bytedance.android.live.ktv.common.view.PreviewProgressView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.DragLinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class ATListenerS622S0100000_15 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS622S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS622S0100000_15 aTListenerS622S0100000_15, View view, MotionEvent motionEvent) {
        ((C672720QKd) aTListenerS622S0100000_15.l0).j.onTouchEvent(motionEvent);
        return false;
    }

    public static final boolean onTouch$7(ATListenerS622S0100000_15 aTListenerS622S0100000_15, View view, MotionEvent motionEvent) {
        DragLinearLayout dragLinearLayout = (DragLinearLayout) aTListenerS622S0100000_15.l0;
        Intrinsics.checkNotNull(view);
        dragLinearLayout.LIZIZ(motionEvent, view);
        return true;
    }

    public static final boolean onTouch$1(ATListenerS622S0100000_15 aTListenerS622S0100000_15, View view, MotionEvent motionEvent) {
        C672760QKh c672760QKh = (C672760QKh) aTListenerS622S0100000_15.l0;
        motionEvent.getAction();
        c672760QKh.getClass();
        C1433630nIk c1433630nIk = ((C672760QKh) aTListenerS622S0100000_15.l0).s;
        c1433630nIk.getClass();
        EffectGestureDetectorV2 effectGestureDetectorV2 = c1433630nIk.d;
        if (effectGestureDetectorV2 == null || !effectGestureDetectorV2.onTouchEvent(motionEvent)) {
            ((C672760QKh) aTListenerS622S0100000_15.l0).l.onTouchEvent(motionEvent);
        }
        return false;
    }

    public static final boolean onTouch$2(ATListenerS622S0100000_15 aTListenerS622S0100000_15, View view, MotionEvent motionEvent) {
        if (!((TextView) ((KtvMusicFeedbackDialog) aTListenerS622S0100000_15.l0)._$_findCachedViewById(R.id.rtd)).isCursorVisible()) {
            ((TextView) ((KtvMusicFeedbackDialog) aTListenerS622S0100000_15.l0)._$_findCachedViewById(R.id.rtd)).setCursorVisible(true);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS622S0100000_15 aTListenerS622S0100000_15, View view, MotionEvent motionEvent) {
        if (!((TextView) ((KtvMusicFeedbackDialog) aTListenerS622S0100000_15.l0)._$_findCachedViewById(R.id.ruf)).isCursorVisible()) {
            ((TextView) ((KtvMusicFeedbackDialog) aTListenerS622S0100000_15.l0)._$_findCachedViewById(R.id.ruf)).setCursorVisible(true);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS622S0100000_15 aTListenerS622S0100000_15, View view, MotionEvent motionEvent) {
        EditText etSearch;
        if (motionEvent != null) {
            if (motionEvent.getAction() == 1) {
                CommonSearchEnterView commonSearchEnterView = (CommonSearchEnterView) aTListenerS622S0100000_15.l0;
                if (commonSearchEnterView.c != 1) {
                    commonSearchEnterView.LJ(1);
                }
                InterfaceC655600Pgp interfaceC655600Pgp = commonSearchEnterView.q;
                if (interfaceC655600Pgp != null) {
                    interfaceC655600Pgp.eQ0();
                }
                InterfaceC655600Pgp interfaceC655600Pgp2 = commonSearchEnterView.q;
                if (interfaceC655600Pgp2 != null) {
                    interfaceC655600Pgp2.KQ0();
                }
            } else if (motionEvent.getAction() == 0 && (etSearch = ((CommonSearchEnterView) aTListenerS622S0100000_15.l0).getEtSearch()) != null) {
                etSearch.setCursorVisible(true);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS622S0100000_15 aTListenerS622S0100000_15, View view, MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    ((C656710Pic) aTListenerS622S0100000_15.l0).LIZJ(true);
                    return false;
                }
            } else {
                C656710Pic c656710Pic = (C656710Pic) aTListenerS622S0100000_15.l0;
                c656710Pic.LJI = true;
                c656710Pic.LIZ(false);
                ((C656710Pic) aTListenerS622S0100000_15.l0).getClass();
                return false;
            }
        } else {
            ((C656710Pic) aTListenerS622S0100000_15.l0).LJI = false;
            motionEvent.getY();
            C656710Pic c656710Pic2 = (C656710Pic) aTListenerS622S0100000_15.l0;
            c656710Pic2.LJIIJ = 0;
            RecyclerView.LayoutManager layoutManager = c656710Pic2.LIZ.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            c656710Pic2.LJIIJJI = iFindFirstVisibleItemPosition;
            c656710Pic2.LJIIL = iFindFirstVisibleItemPosition;
            c656710Pic2.LJIIJ = 0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setlastScrollLine---");
            sb.append(((C656710Pic) aTListenerS622S0100000_15.l0).LJIIJJI);
            ALogger.i("onScrollStateChanged", StringBuilderCache.release(sb));
            C656710Pic c656710Pic3 = (C656710Pic) aTListenerS622S0100000_15.l0;
            QmiHandler.removeCallbacks2(c656710Pic3.LIZLLL, c656710Pic3.LJIILL);
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS622S0100000_15 aTListenerS622S0100000_15, View view, MotionEvent motionEvent) {
        ViewGroup viewGroup;
        GradientDrawable gradientDrawable;
        int action = motionEvent.getAction();
        boolean z = false;
        View view2 = null;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action == 4) {
                            View view3 = ((PreviewProgressView) aTListenerS622S0100000_15.l0).a;
                            if (view3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("progressView");
                                view3 = null;
                            }
                            PreviewProgressView previewProgressView = (PreviewProgressView) aTListenerS622S0100000_15.l0;
                            float f = previewProgressView.d;
                            View view4 = previewProgressView.b;
                            if (view4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("progressViewParent");
                            } else {
                                view2 = view4;
                            }
                            C653730Pdo.LIZ(view3, (int) (f * view2.getWidth()));
                            ((PreviewProgressView) aTListenerS622S0100000_15.l0).D1();
                        }
                    } else {
                        ((PreviewProgressView) aTListenerS622S0100000_15.l0).D1();
                        return true;
                    }
                } else {
                    float x = motionEvent.getX();
                    PreviewProgressView previewProgressView2 = (PreviewProgressView) aTListenerS622S0100000_15.l0;
                    float f2 = previewProgressView2.g;
                    float f3 = f2 + (x - f2);
                    View view5 = previewProgressView2.b;
                    if (view5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressViewParent");
                        view5 = null;
                    }
                    float width = f3 / view5.getWidth();
                    if (width > 1.0f) {
                        previewProgressView2.d = 1.0f;
                    } else if (width < 0.0f) {
                        previewProgressView2.d = 0.0f;
                    } else {
                        previewProgressView2.d = width;
                    }
                    View view6 = ((PreviewProgressView) aTListenerS622S0100000_15.l0).a;
                    if (view6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressView");
                        view6 = null;
                    }
                    PreviewProgressView previewProgressView3 = (PreviewProgressView) aTListenerS622S0100000_15.l0;
                    float f4 = previewProgressView3.d;
                    View view7 = previewProgressView3.b;
                    if (view7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressViewParent");
                        view7 = null;
                    }
                    C653730Pdo.LIZ(view6, (int) (f4 * view7.getWidth()));
                    PreviewProgressView previewProgressView4 = (PreviewProgressView) aTListenerS622S0100000_15.l0;
                    View view8 = previewProgressView4.j;
                    if (view8 != null) {
                        float f5 = previewProgressView4.d;
                        View view9 = previewProgressView4.b;
                        if (view9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("progressViewParent");
                        } else {
                            view2 = view9;
                        }
                        view8.setX((f5 * view2.getWidth()) - (((PreviewProgressView) aTListenerS622S0100000_15.l0).k / 2.0f));
                    }
                    ((PreviewProgressView) aTListenerS622S0100000_15.l0).h = true;
                    return true;
                }
            } else {
                PreviewProgressView previewProgressView5 = (PreviewProgressView) aTListenerS622S0100000_15.l0;
                previewProgressView5.h = false;
                if (motionEvent.getX() >= ((PreviewProgressView) aTListenerS622S0100000_15.l0).g) {
                    z = true;
                }
                previewProgressView5.i = Boolean.valueOf(z);
                Function1<Float, Unit> dragProgressListener = ((PreviewProgressView) aTListenerS622S0100000_15.l0).getDragProgressListener();
                if (dragProgressListener != null) {
                    dragProgressListener.invoke(Float.valueOf(((PreviewProgressView) aTListenerS622S0100000_15.l0).d));
                }
                ((PreviewProgressView) aTListenerS622S0100000_15.l0).D1();
                ViewPager2 viewPager2 = ((PreviewProgressView) aTListenerS622S0100000_15.l0).l;
                if (viewPager2 != null) {
                    viewPager2.setUserInputEnabled(true);
                    return true;
                }
            }
        } else {
            ((PreviewProgressView) aTListenerS622S0100000_15.l0).g = motionEvent.getX();
            PreviewProgressView previewProgressView6 = (PreviewProgressView) aTListenerS622S0100000_15.l0;
            previewProgressView6.e = Float.valueOf(previewProgressView6.d);
            PreviewProgressView previewProgressView7 = (PreviewProgressView) aTListenerS622S0100000_15.l0;
            View view10 = previewProgressView7.a;
            if (view10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressView");
                view10 = null;
            }
            Drawable background = view10.getBackground();
            if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                gradientDrawable.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(24));
            }
            View view11 = previewProgressView7.a;
            if (view11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressView");
                view11 = null;
            }
            View view12 = previewProgressView7.a;
            if (view12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressView");
                view12 = null;
            }
            view11.setPivotY(view12.getHeight() / 2.0f);
            View view13 = previewProgressView7.a;
            if (view13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressView");
                view13 = null;
            }
            view13.animate().scaleY(2.0f).setDuration(300L).start();
            View view14 = previewProgressView7.j;
            if (view14 == null) {
                View view15 = new View(previewProgressView7.getContext());
                previewProgressView7.j = view15;
                view15.setBackgroundResource(R.drawable.__res_0x7f0871ce);
                int i = previewProgressView7.k;
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
                View view16 = previewProgressView7.j;
                if (view16 != null) {
                    View view17 = previewProgressView7.a;
                    if (view17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("progressView");
                        view17 = null;
                    }
                    view16.setY((-view17.getHeight()) / 2.0f);
                }
                View view18 = previewProgressView7.j;
                if (view18 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view18, layoutParams);
                }
                View view19 = previewProgressView7.b;
                if (view19 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("progressViewParent");
                    view19 = null;
                }
                if ((view19 instanceof FrameLayout) && (viewGroup = (ViewGroup) view19) != null) {
                    viewGroup.addView(previewProgressView7.j, layoutParams);
                }
            } else {
                view14.setVisibility(0);
            }
            ViewPager2 viewPager22 = ((PreviewProgressView) aTListenerS622S0100000_15.l0).l;
            if (viewPager22 != null) {
                viewPager22.setUserInputEnabled(false);
                return true;
            }
        }
        return true;
    }
}
