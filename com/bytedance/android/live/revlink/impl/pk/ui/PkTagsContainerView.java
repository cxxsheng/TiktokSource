package com.bytedance.android.live.revlink.impl.pk.ui;

import X.C0XNL;
import X.C1621630sBy;
import Y.ARunnableS147S0200000_6;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class PkTagsContainerView extends LinearLayout {
    public static final /* synthetic */ int e = 0;
    public IRoom a;
    public int b;
    public int c;
    public boolean d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PkTagsContainerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setOldTag(boolean z) {
        this.d = z;
    }

    public static int LIZJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (view.getWidth() == 0) {
            view.measure(0, 0);
            return view.getMeasuredWidth();
        }
        return view.getWidth();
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
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.l.rev.im.pk.ui.pkt1", "com_bytedance_android_live_revlink_impl_pk_ui_PkTagsContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List list, IRoom iRoom) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        this.a = iRoom;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                View viewLIZIZ = LIZIZ((IBattleRivalTag) it.next(), false, false);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.yui)).setTextSize(9);
                addView(viewLIZIZ);
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PkTagsContainerView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3d12, this);
        setGravity(8388627);
    }

    public final void LIZLLL(IBattleRivalTag iBattleRivalTag, int i, boolean z) throws Throwable {
        View viewLIZIZ = LIZIZ(iBattleRivalTag, false, z);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.yui)).setTextSize(i);
        if (LIZJ(viewLIZIZ) + C1621630sBy.LIZJ(4.0f) < this.b) {
            addView(viewLIZIZ);
            this.b -= LIZJ(viewLIZIZ) + C1621630sBy.LIZJ(4.0f);
        }
    }

    public final View LIZIZ(IBattleRivalTag iBattleRivalTag, boolean z, boolean z2) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (!z) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3cc3, this, false);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3cba, this, false);
        }
        if (LiveImageUtils.LJIIIZ(iBattleRivalTag.getIconImage())) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk)).setVisibility(0);
            ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk), iBattleRivalTag.getIconImage(), 0);
            if (this.d) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk).getLayoutParams().width = C1621630sBy.LIZJ(8.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk).getLayoutParams().height = C1621630sBy.LIZJ(10.0f);
            }
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk)).setVisibility(8);
        }
        if (iBattleRivalTag.getContent() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui)).setText(iBattleRivalTag.getContent());
        }
        try {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(iBattleRivalTag.getFontColor()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.pk.ui.pkt1", "gtagvbtagd", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (z2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setBackgroundResource(R.drawable.__res_0x7f087003);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setPadding(C1621630sBy.LIZJ(3.0f), 0, C1621630sBy.LIZJ(4.0f), 0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yui)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kyk)).setVisibility(8);
        } else if (LiveImageUtils.LJIIIZ(iBattleRivalTag.getBackgroundImage())) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z);
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ARunnableS147S0200000_6(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iBattleRivalTag.getBackgroundImage(), 14));
            if (LiveImageUtils.LJIIIZ(iBattleRivalTag.getIconImage())) {
                if (!z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setPadding(0, 0, C1621630sBy.LIZJ(4.0f), 0);
                }
                if (this.d && !z) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setPadding(C1621630sBy.LIZJ(4.0f), 0, C1621630sBy.LIZJ(4.0f), 0);
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setPadding(C1621630sBy.LIZJ(3.0f), 0, C1621630sBy.LIZJ(4.0f), 0);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.u6z).setPadding(0, 0, 0, 0);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJI(List list, List list2, IRoom iRoom, Function1 function1) {
        ViewGroup viewGroup;
        if (list == null && list2 == null) {
            return;
        }
        this.a = iRoom;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        int iLIZJ = 0;
        if (list != null) {
            Iterator it = list.iterator();
            int iLIZJ2 = 0;
            while (it.hasNext()) {
                View viewLIZIZ = LIZIZ((IBattleRivalTag) it.next(), false, false);
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.yui)).setTextSize(9);
                addView(viewLIZIZ);
                iLIZJ2 += LIZJ(viewLIZIZ) + C1621630sBy.LIZJ(4.0f);
            }
            iLIZJ = iLIZJ2;
        }
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                View view = (View) it2.next();
                ViewParent parent = view.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                }
                addView(view);
                int iLIZJ3 = view.getLayoutParams().width;
                if (iLIZJ3 <= 0) {
                    iLIZJ3 = LIZJ(view);
                }
                iLIZJ += iLIZJ3 + C1621630sBy.LIZJ(4.0f);
            }
        }
        function1.invoke(Integer.valueOf(iLIZJ));
    }

    public final void LJ(final List list, IRoom iRoom, final int i, String showFrom, final boolean z) {
        Intrinsics.checkNotNullParameter(showFrom, "showFrom");
        if (list == null) {
            return;
        }
        this.a = iRoom;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        int i2 = this.c;
        if (i2 == 0) {
            TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0BGw
                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    PkTagsContainerView pkTagsContainerView = this.a;
                    List list2 = list;
                    int i3 = i;
                    boolean z2 = z;
                    if (pkTagsContainerView.c <= 0) {
                        int iLIZJ = PkTagsContainerView.LIZJ(pkTagsContainerView);
                        pkTagsContainerView.c = iLIZJ;
                        pkTagsContainerView.b = iLIZJ;
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            pkTagsContainerView.LIZLLL((IBattleRivalTag) it.next(), i3, z2);
                        }
                    }
                }
            });
            return;
        }
        this.b = i2;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LIZLLL((IBattleRivalTag) it.next(), i, z);
        }
    }
}
