package com.bytedance.android.livesdk.chatroom.widget;

import X.BinderC280170Ark;
import X.C04QM;
import X.C04QN;
import X.C04QO;
import X.C1503405np;
import X.C1621630sBy;
import X.C17M1;
import X.C21028317Ao;
import X.C670810QCu;
import Y.AConsumerS90S0100000_2;
import Y.AObjectS142S0100000_2;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class RevFeedViewHandleWidget {
    public final DataCenter LIZ;
    public final FrameLayout LIZIZ;
    public final ImageView LIZJ;
    public final CompositeDisposable LIZLLL = new CompositeDisposable();
    public View LJ;
    public ViewGroup LJFF;
    public ViewGroup.LayoutParams LJI;

    public final boolean LIZ(String source) {
        C04QO c04qo;
        Function0<Unit> function0LIZ;
        Intrinsics.checkNotNullParameter(source, "source");
        if (Intrinsics.areEqual(source, "leave")) {
            DataCenter dataCenter = this.LIZ;
            if (dataCenter != null && (c04qo = (C04QO) dataCenter.get("data_rev_enter_room_feed_view_data", (String) null)) != null && (function0LIZ = c04qo.LIZ()) != null) {
                function0LIZ.invoke();
            }
            DataCenter dataCenter2 = this.LIZ;
            if (dataCenter2 != null) {
                dataCenter2.lambda$put$1("data_rev_enter_room_feed_view_data", null);
            }
        }
        View view = this.LJ;
        if (view == null || this.LJFF == null || view.getParent() != this.LIZIZ) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rev_smoothEnterRoom: remove & back to feed from ");
        sb.append(source);
        ALogger.d("RevFeedViewHandleWidget", StringBuilderCache.release(sb));
        FrameLayout frameLayout = this.LIZIZ;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(frameLayout, this.LJ);
        }
        if (!Intrinsics.areEqual(source, "event")) {
            ViewGroup viewGroup = this.LJFF;
            if (viewGroup != null) {
                viewGroup.addView(this.LJ, this.LJI);
            }
            DataCenter dataCenter3 = this.LIZ;
            if (dataCenter3 != null) {
                dataCenter3.lambda$put$1("data_rev_enter_room_feed_view_data", null);
            }
        }
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.updateEnterRoomViewMock(false);
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZIZ(Bundle args, String str) {
        C17M1 c17m1;
        C04QN iPkFeedView;
        C21028317Ao c21028317AoLIZLLL;
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(args, "args");
        View view = (View) BinderC280170Ark.LIZ(args, "feed_live_rev_view_stub");
        if ((view instanceof C17M1) && Intrinsics.areEqual("type_no_feed", str)) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                this.LJ = view;
                ViewGroup viewGroup = (ViewGroup) parent;
                this.LJFF = viewGroup;
                this.LJI = view.getLayoutParams();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                FrameLayout frameLayout = this.LIZIZ;
                if (frameLayout != null) {
                    frameLayout.addView(view);
                }
                C04QM c04qm = new SSettingKey<C670810QCu>() { // from class: X.04QM
                    {
                        new C670810QCu();
                        new C670810QCu();
                    }
                };
                if (c04qm.getValue() != null) {
                    this.LIZLLL.add(Observable.timer(c04qm.getValue().LIZ(), TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS886S0100000_2(this, 111), 63)));
                }
                ViewGroup.LayoutParams layoutParams = null;
                if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
                    FrameLayout frameLayout2 = this.LIZIZ;
                    if (frameLayout2 != null) {
                        layoutParams = frameLayout2.getLayoutParams();
                    }
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = C1621630sBy.LJJII();
                        FrameLayout frameLayout3 = this.LIZIZ;
                        if (frameLayout3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams);
                        }
                    }
                }
                if ((view instanceof C17M1) && (c17m1 = (C17M1) view) != null && (iPkFeedView = c17m1.getIPkFeedView()) != null && (c21028317AoLIZLLL = iPkFeedView.LIZLLL()) != null && (dataCenter = this.LIZ) != null) {
                    dataCenter.lambda$put$1("data_rev_enter_room_feed_view_data", c21028317AoLIZLLL);
                }
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null) {
                    iLinkServiceExternal.updateEnterRoomViewMock(true);
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public RevFeedViewHandleWidget(DataCenter dataCenter, FrameLayout frameLayout, ImageView imageView) {
        this.LIZ = dataCenter;
        this.LIZIZ = frameLayout;
        this.LIZJ = imageView;
        if (dataCenter != null) {
            dataCenter.observe("cmd_rev_leave_room_show_view_mock", new AObjectS142S0100000_2(this, 39));
            dataCenter.observe("data_link_state", new AObjectS142S0100000_2(this, 40));
        }
    }
}
