package X;

import android.content.Context;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS84S0201000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0xtu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841070xtu extends HorizontalScrollView {
    public int a;
    public boolean b;
    public final Set<Integer> c;
    public LinearLayout d;
    public AbstractC1840760xtP<?> e;
    public InterfaceC1840990xtm f;
    public boolean g;
    public TransmitHandler h;
    public C1841090xtw i;
    public boolean j;

    public final void setOnSelectListener(InterfaceC1757660vjN interfaceC1757660vjN) {
    }

    public final List<View> getAllChildView() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
        ArrayList arrayList = new ArrayList();
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerLayout");
            linearLayout = null;
        }
        int childCount = linearLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            try {
                LinearLayout linearLayout2 = this.d;
                if (linearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("innerLayout");
                    linearLayout2 = null;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout2, i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.tag.FilterScrollGroup", "gchi1v", "java/lang/Exception", ProfileManager.VERSION);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            }
        }
        return arrayList;
    }

    public final void setAutoScrollToCenter(boolean z) {
        this.j = z;
    }

    public final void setCanReverseSelect(boolean z) {
        this.b = z;
    }

    public final void setOnTagClickListener(InterfaceC1840990xtm interfaceC1840990xtm) {
        this.f = interfaceC1840990xtm;
    }

    public final void setClientShowCallBack(InterfaceC1841110xty callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        this.i = new C1841090xtw();
    }

    public final void setMaxSelectCount(int i) {
        if (((HashSet) this.c).size() > i) {
            ((HashSet) this.c).clear();
        }
        this.a = i;
    }

    public final void setOnScrollStateIdleListener(InterfaceC1757650vjM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0vjJ
            public int a = Integer.MIN_VALUE;

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    boolean z = true;
                    if (msg.what == 1) {
                        int scrollX = this.b.getScrollX();
                        C1841070xtu c1841070xtu = this.b;
                        if (!c1841070xtu.g && this.a == scrollX) {
                            this.a = Integer.MIN_VALUE;
                        } else {
                            this.a = scrollX;
                            TransmitHandler transmitHandler2 = c1841070xtu.h;
                            if (transmitHandler2 != null) {
                                QmiHandler.removeMessages2(transmitHandler2, 1);
                                transmitHandler2.sendEmptyMessageDelayed(1, 80L);
                            }
                        }
                    } else {
                        z = false;
                    }
                    return z;
                } finally {
                    StackCarrier.restore();
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "FilterScrollGroup_setOnScrollStateIdleListener_handler");
        this.h = transmitHandler;
    }

    public C1841070xtu(Context context) {
        super(context, null, 0);
        this.a = 1;
        this.c = new HashSet();
        setClipToPadding(false);
        setHorizontalScrollBarEnabled(false);
        setVerticalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(0);
        linearLayout.setVerticalScrollBarEnabled(false);
        this.d = linearLayout;
        addView(linearLayout);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        ViewParent parent = this;
        while (true) {
            if (parent.getParent() == null) {
                break;
            }
            parent = parent.getParent();
            Intrinsics.checkNotNullExpressionValue(parent, "getParent(...)");
            if (parent instanceof ViewPager) {
                ((ViewGroup) parent).requestDisallowInterceptTouchEvent(true);
                break;
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final boolean onTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        super.onTouchEvent(ev);
        getParent().requestDisallowInterceptTouchEvent(true);
        int action = ev.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.g = false;
            }
        } else {
            this.g = true;
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, ev, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.tag.FilterScrollGroup", "com_ss_android_ugc_aweme_im_sdk_group_view_tag_FilterScrollGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAdapter(AbstractC1840760xtP<?> abstractC1840760xtP) {
        Object obj;
        final AppCompatTextView appCompatTextViewLIZ;
        this.e = abstractC1840760xtP;
        LinearLayout linearLayout = this.d;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("innerLayout");
            linearLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        AbstractC1840760xtP<?> abstractC1840760xtP2 = this.e;
        if (abstractC1840760xtP2 != null) {
            int size = abstractC1840760xtP2.LIZ.size();
            for (final int i = 0; i < size; i++) {
                AbstractC1840760xtP<?> abstractC1840760xtP3 = this.e;
                if (abstractC1840760xtP3 != null && (obj = abstractC1840760xtP3.LIZ.get(i)) != null && (appCompatTextViewLIZ = abstractC1840760xtP3.LIZ(this, i, obj)) != null) {
                    LinearLayout linearLayout2 = this.d;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("innerLayout");
                        linearLayout2 = null;
                    }
                    linearLayout2.addView(appCompatTextViewLIZ);
                    ViewExtensionFunctionsKt.onDebounceClick(500L, appCompatTextViewLIZ, new ALambdaS84S0201000_36(this, appCompatTextViewLIZ, i, 1));
                    if (this.i != null) {
                        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0xtv
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1841090xtw c1841090xtw = this.a.i;
                                if (c1841090xtw != null) {
                                    View view = appCompatTextViewLIZ;
                                    int i2 = i;
                                    if (view != null) {
                                        C1841100xtx c1841100xtx = new C1841100xtx(i2, view);
                                        c1841090xtw.LIZ.put(view, c1841100xtx);
                                        if (!c1841100xtx.LIZIZ && c1841100xtx.LIZ.getLocalVisibleRect(new Rect())) {
                                            c1841100xtx.LIZIZ = true;
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            }
        }
    }

    public final void LIZ(int i, View view) {
        if (this.j) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            smoothScrollTo((view.getLeft() + (view.getWidth() / 2)) - (UIUtils.getScreenWidth(getContext()) / 2), 0);
        }
        if (!view.isSelected()) {
            if (this.a == 1 && ((HashSet) this.c).size() == 1) {
                int iIntValue = ((Number) ((HashSet) this.c).iterator().next()).intValue();
                LinearLayout linearLayout = this.d;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("innerLayout");
                    linearLayout = null;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, iIntValue);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setSelected(false);
                    AbstractC1840760xtP<?> abstractC1840760xtP = this.e;
                    if (abstractC1840760xtP != null) {
                        abstractC1840760xtP.LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                    }
                }
                view.setSelected(true);
                requestChildFocus(view, view);
                AbstractC1840760xtP<?> abstractC1840760xtP2 = this.e;
                if (abstractC1840760xtP2 != null) {
                    abstractC1840760xtP2.LIZIZ(view);
                }
                ((HashSet) this.c).remove(Integer.valueOf(iIntValue));
                ((HashSet) this.c).add(Integer.valueOf(i));
                return;
            }
            if (this.a > 0 && ((HashSet) this.c).size() >= this.a) {
                return;
            }
            view.setSelected(true);
            requestChildFocus(view, view);
            AbstractC1840760xtP<?> abstractC1840760xtP3 = this.e;
            if (abstractC1840760xtP3 != null) {
                abstractC1840760xtP3.LIZIZ(view);
            }
            ((HashSet) this.c).add(Integer.valueOf(i));
            return;
        }
        if (!this.b) {
            return;
        }
        view.setSelected(false);
        AbstractC1840760xtP<?> abstractC1840760xtP4 = this.e;
        if (abstractC1840760xtP4 != null) {
            abstractC1840760xtP4.LIZJ(view);
        }
        ((HashSet) this.c).remove(Integer.valueOf(i));
    }

    @Override // android.view.View
    public final void onScrollChanged(int i, int i2, int i3, int i4) {
        Collection<C1841100xtx> collectionValues;
        super.onScrollChanged(i, i2, i3, i4);
        C1841090xtw c1841090xtw = this.i;
        if (c1841090xtw != null) {
            ConcurrentHashMap<View, C1841100xtx> concurrentHashMap = c1841090xtw.LIZ;
            if ((!concurrentHashMap.isEmpty()) && (collectionValues = concurrentHashMap.values()) != null) {
                for (C1841100xtx c1841100xtx : collectionValues) {
                    if (!c1841100xtx.LIZIZ && c1841100xtx.LIZ.getLocalVisibleRect(new Rect())) {
                        c1841100xtx.LIZIZ = true;
                    }
                }
            }
        }
    }
}
