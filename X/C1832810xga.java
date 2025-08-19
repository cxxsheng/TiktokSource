package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.impl.business.create.publc.PublicGroupCreatePage;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0xga, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832810xga extends AbstractC1832310xfm<C1832810xga, FrameLayout.LayoutParams> {
    public boolean v;
    public boolean w;
    public int x;
    public final C1832830xgc u = new C1832830xgc();
    public final int y = 1;

    @Override // X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1832310xfm
    public final ViewGroup.MarginLayoutParams LJJIJL() {
        C1832800xgZ c1832800xgZ = new C1832800xgZ();
        c1832800xgZ.LIZ = PublicGroupCreatePage.AddPositionType.DEFAULT.getValue();
        return c1832800xgZ;
    }

    @Override // X.AbstractC1832310xfm, X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        this.u.LIZIZ();
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        Context context;
        Window window;
        boolean z;
        PublicGroupCreatePage publicGroupCreatePage;
        Activity activity;
        super.onCreate();
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C394640FSp c394640FSp = this.d;
        if (c394640FSp != null && (context = c394640FSp.LIZ) != null) {
            C1832830xgc c1832830xgc = this.u;
            c1832830xgc.getClass();
            c1832830xgc.LIZ = context;
            final ScrollView contentView = null;
            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                window = activity.getWindow();
            } else {
                window = null;
            }
            View viewLJIILJJIL = LJIILJJIL();
            if ((viewLJIILJJIL instanceof PublicGroupCreatePage) && (publicGroupCreatePage = (PublicGroupCreatePage) viewLJIILJJIL) != null) {
                contentView = publicGroupCreatePage.getContentView();
            }
            if (Build.VERSION.SDK_INT >= 30) {
                z = true;
            } else {
                z = false;
            }
            new ViewTreeObserverOnGlobalLayoutListenerC1216860hf7(context, LJIILJJIL(), window, Boolean.valueOf(z)).s = new InterfaceC1216830hf4() { // from class: X.0xgd
                @Override // X.InterfaceC1216830hf4
                public final void LIZ(long j) {
                }

                @Override // X.InterfaceC1216830hf4
                public final void LIZIZ(int i, int i2) {
                }

                @Override // X.InterfaceC1216830hf4
                public final long LIZJ(boolean z2) {
                    return 0L;
                }

                @Override // X.InterfaceC1216830hf4
                public final void LIZLLL(int i) {
                    PublicGroupCreatePage publicGroupCreatePage2;
                    ViewGroup bottomContent;
                    if (i == WindowInsetsCompat.Type.ime()) {
                        View viewLJIILJJIL2 = this.LIZ.LJIILJJIL();
                        if ((viewLJIILJJIL2 instanceof PublicGroupCreatePage) && (publicGroupCreatePage2 = (PublicGroupCreatePage) viewLJIILJJIL2) != null && (bottomContent = publicGroupCreatePage2.getBottomContent()) != null) {
                            bottomContent.setVisibility(8);
                        }
                    }
                }
            };
            this.u.LIZ(LJIILJJIL(), window, new InterfaceC1216840hf5() { // from class: X.0xgb
                @Override // X.InterfaceC1216840hf5
                public final void onClosed() {
                    PublicGroupCreatePage publicGroupCreatePage2;
                    ViewGroup bottomContent;
                    View viewLJIILJJIL2 = this.LIZ.LJIILJJIL();
                    if (viewLJIILJJIL2 instanceof PublicGroupCreatePage) {
                        publicGroupCreatePage2 = (PublicGroupCreatePage) viewLJIILJJIL2;
                    } else {
                        publicGroupCreatePage2 = null;
                    }
                    if (publicGroupCreatePage2 != null && (bottomContent = publicGroupCreatePage2.getBottomContent()) != null) {
                        bottomContent.setVisibility(0);
                    }
                    C1832810xga c1832810xga = this.LIZ;
                    c1832810xga.getClass();
                    c1832810xga.x = 0;
                    IMViewExtKt.setBottomMargin(contentView, 0);
                }

                @Override // X.InterfaceC1216840hf5
                public final void onOpened(int i) {
                    int measuredHeight;
                    int measuredHeight2;
                    int i2;
                    ViewTreeObserver viewTreeObserver;
                    PublicGroupCreatePage publicGroupCreatePage2;
                    LinearLayout innerContentView;
                    PublicGroupCreatePage publicGroupCreatePage3;
                    PublicGroupCreatePage publicGroupCreatePage4;
                    ViewGroup bottomContent;
                    View viewLJIILJJIL2 = this.LIZ.LJIILJJIL();
                    final ScrollView contentView2 = null;
                    if ((viewLJIILJJIL2 instanceof PublicGroupCreatePage) && (publicGroupCreatePage4 = (PublicGroupCreatePage) viewLJIILJJIL2) != null && (bottomContent = publicGroupCreatePage4.getBottomContent()) != null) {
                        bottomContent.setVisibility(8);
                    }
                    C1832810xga c1832810xga = this.LIZ;
                    c1832810xga.x = c1832810xga.y;
                    if (c1832810xga.v) {
                        View view = objectRef.element;
                        View viewLJIILJJIL3 = c1832810xga.LJIILJJIL();
                        if ((viewLJIILJJIL3 instanceof PublicGroupCreatePage) && (publicGroupCreatePage3 = (PublicGroupCreatePage) viewLJIILJJIL3) != null) {
                            contentView2 = publicGroupCreatePage3.getContentView();
                        }
                        int[] iArr = new int[2];
                        if (view != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                        }
                        int i3 = c1832810xga.LJIILJJIL().getResources().getDisplayMetrics().heightPixels - iArr[1];
                        int measuredHeight3 = 0;
                        if (view != null) {
                            measuredHeight = view.getMeasuredHeight();
                        } else {
                            measuredHeight = 0;
                        }
                        if ((i3 - measuredHeight) - i < 0) {
                            int[] iArr2 = new int[2];
                            if (contentView2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(contentView2, iArr2);
                            }
                            final int iDip2Px = (iArr[1] - iArr2[1]) - ((int) UIUtils.dip2Px(c1832810xga.LJIILJJIL().getContext(), 46.0f));
                            if (contentView2 != null) {
                                measuredHeight2 = contentView2.getMeasuredHeight();
                            } else {
                                measuredHeight2 = 0;
                            }
                            View viewLJIILJJIL4 = c1832810xga.LJIILJJIL();
                            if ((viewLJIILJJIL4 instanceof PublicGroupCreatePage) && (publicGroupCreatePage2 = (PublicGroupCreatePage) viewLJIILJJIL4) != null && (innerContentView = publicGroupCreatePage2.getInnerContentView()) != null) {
                                measuredHeight3 = innerContentView.getMeasuredHeight();
                            }
                            int i4 = measuredHeight2 - measuredHeight3;
                            if (i4 > 0) {
                                i2 = i4 + iDip2Px;
                            } else {
                                i2 = iDip2Px;
                            }
                            ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0hVj
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    ViewTreeObserver viewTreeObserver2;
                                    ScrollView scrollView = contentView2;
                                    if (scrollView != null) {
                                        scrollView.smoothScrollBy(0, iDip2Px);
                                    }
                                    ScrollView scrollView2 = contentView2;
                                    if (scrollView2 != null && (viewTreeObserver2 = scrollView2.getViewTreeObserver()) != null) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                                    }
                                }
                            };
                            if (contentView2 != null && (viewTreeObserver = contentView2.getViewTreeObserver()) != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, onGlobalLayoutListener);
                            }
                            IMViewExtKt.setBottomMargin(contentView2, i2);
                        }
                    }
                }
            });
        }
    }

    public final void LJJJIL(final Function0<Unit> actionCallback) {
        Map map;
        Map map2;
        Intrinsics.checkNotNullParameter(actionCallback, "actionCallback");
        if (this.x == this.y) {
            C394640FSp c394640FSp = this.d;
            Object obj = null;
            if (c394640FSp != null && (map2 = (Map) ((LinkedHashMap) c394640FSp.LJ).get(InterfaceC1832750xgU.class)) != null && !map2.values().isEmpty()) {
                Object objFirst = map2.get(-1);
                if (objFirst == null) {
                    objFirst = CollectionsKt___CollectionsKt.first(map2.values());
                }
                if (!(objFirst instanceof InterfaceC1832750xgU)) {
                    objFirst = null;
                }
                InterfaceC1832730xgS interfaceC1832730xgS = (InterfaceC1832730xgS) objFirst;
                if (interfaceC1832730xgS != null) {
                    interfaceC1832730xgS.LJI();
                }
            }
            C394640FSp c394640FSp2 = this.d;
            if (c394640FSp2 != null && (map = (Map) ((LinkedHashMap) c394640FSp2.LJ).get(InterfaceC1832760xgV.class)) != null && !map.values().isEmpty()) {
                Object objFirst2 = map.get(-1);
                if (objFirst2 == null) {
                    objFirst2 = CollectionsKt___CollectionsKt.first(map.values());
                }
                if (objFirst2 instanceof InterfaceC1832760xgV) {
                    obj = objFirst2;
                }
                InterfaceC1832730xgS interfaceC1832730xgS2 = (InterfaceC1832730xgS) obj;
                if (interfaceC1832730xgS2 != null) {
                    interfaceC1832730xgS2.LJI();
                }
            }
            Runnable runnable = new Runnable() { // from class: X.0Jbw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    actionCallback.invoke();
                }
            };
            if (this.o == null) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "Block_postDelayed_mainHandler");
                this.o = transmitHandler;
            }
            TransmitHandler transmitHandler2 = this.o;
            Intrinsics.checkNotNull(transmitHandler2);
            transmitHandler2.postDelayed(runnable, 400L);
            return;
        }
        actionCallback.invoke();
    }

    public static C1832810xga LJJJ(C1832810xga c1832810xga, AbstractC1832320xfn block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C1832800xgZ c1832800xgZ = new C1832800xgZ();
        c1832800xgZ.LIZ = PublicGroupCreatePage.AddPositionType.BOTTOM.getValue();
        c1832810xga.LJJIIJZLJL(block, c1832800xgZ, true);
        return c1832810xga;
    }

    public static void LJJJI(C1832810xga c1832810xga, AbstractC1832320xfn block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C1832800xgZ c1832800xgZ = new C1832800xgZ();
        c1832800xgZ.LIZ = PublicGroupCreatePage.AddPositionType.CONTENT.getValue();
        c1832810xga.LJJIIJZLJL(block, c1832800xgZ, true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        PublicGroupCreatePage publicGroupCreatePage = new PublicGroupCreatePage(context);
        if (this.v) {
            publicGroupCreatePage.setBackgroundColor(0);
            publicGroupCreatePage.setBackgroundResource(R.drawable.im_activity_self_fans_group_half_panel_bg);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(publicGroupCreatePage, new FrameLayout.LayoutParams(-1, -1));
        return publicGroupCreatePage;
    }
}
