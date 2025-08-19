package com.bytedance.android.live.broadcast.banner.view;

import X.C0XNL;
import android.content.Context;
import android.content.res.Resources;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.viewpager.widget.PagerAdapter;
import com.GlobalProxyLancet;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class AutoScrollViewPager extends SSViewPager implements WeakHandler.IHandler {
    public boolean a;
    public int b;
    public boolean c;
    public final WeakHandler d;

    public final boolean getMIsAutoScrolling() {
        return this.c;
    }

    public final void setAutoEnable(boolean z) {
        this.a = z;
    }

    public final void setAutoScrollInterval(int i) {
        this.b = i;
    }

    public final void setMIsAutoScrolling(boolean z) {
        this.c = z;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.a) {
            if (ev.getAction() == 0) {
                QmiHandler.removeCallbacksAndMessages2(this.d, null);
            } else if (ev.getAction() == 1 || ev.getAction() == 3) {
                this.d.sendEmptyMessageDelayed(1000, this.b);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) throws Resources.NotFoundException {
        PagerAdapter adapter;
        int count;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.a && (adapter = getAdapter()) != null && (count = adapter.getCount()) > 1 && msg.what == 1000 && getCurrentItem() + 1 < count) {
            setCurrentItem(getCurrentItem() + 1, true);
            this.d.sendEmptyMessageDelayed(1000, this.b);
        }
    }

    @Override // com.bytedance.android.live.uikit.viewpager.SSViewPager, androidx.viewpager.widget.ViewPager, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro.ban.v.AutoScrollViewPager", "com_bytedance_android_live_broadcast_banner_view_AutoScrollViewPager_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoScrollViewPager(Context context, AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.a = true;
        this.b = 3000;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "AutoScrollViewPager_<init>_mHandle");
        this.d = weakHandler;
    }
}
