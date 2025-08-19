package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelIMShareView;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070780drV {
    public final LongPressPanelParams LIZ;
    public final C1090680eNb LIZIZ;
    public final List<IMContact> LIZJ;

    public static void LIZ(int i, LongPressPanelIMShareView longPressPanelIMShareView) {
        Object parent;
        View view;
        View view2;
        Object parent2;
        View view3;
        View view4;
        if (longPressPanelIMShareView != null) {
            Object parent3 = null;
            if (i != 0) {
                if (i == 3) {
                    TextView titleView = longPressPanelIMShareView.getTitleView();
                    if (titleView != null) {
                        titleView.setVisibility(8);
                    }
                    TextView activeView = longPressPanelIMShareView.getActiveView();
                    if (activeView != null) {
                        activeView.setVisibility(8);
                    }
                    ImageView airplaneView = longPressPanelIMShareView.getAirplaneView();
                    if (airplaneView != null) {
                        airplaneView.setVisibility(8);
                    }
                    ImageView airplaneView2 = longPressPanelIMShareView.getAirplaneView();
                    if (airplaneView2 != null) {
                        parent2 = airplaneView2.getParent();
                    } else {
                        parent2 = null;
                    }
                    if ((parent2 instanceof ViewGroup) && (view4 = (View) parent2) != null) {
                        view4.setVisibility(8);
                    }
                    TextView sendMsgView = longPressPanelIMShareView.getSendMsgView();
                    if (sendMsgView != null) {
                        parent3 = sendMsgView.getParent();
                    }
                    if ((parent3 instanceof ViewGroup) && (view3 = (View) parent3) != null) {
                        view3.setVisibility(0);
                    }
                }
            } else {
                TextView titleView2 = longPressPanelIMShareView.getTitleView();
                if (titleView2 != null) {
                    titleView2.setVisibility(0);
                }
                ImageView airplaneView3 = longPressPanelIMShareView.getAirplaneView();
                if (airplaneView3 != null) {
                    parent = airplaneView3.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
                    view2.setVisibility(0);
                }
                ImageView airplaneView4 = longPressPanelIMShareView.getAirplaneView();
                if (airplaneView4 != null) {
                    airplaneView4.setVisibility(0);
                }
                ImageView userActiveStatusView = longPressPanelIMShareView.getUserActiveStatusView();
                if (userActiveStatusView != null) {
                    userActiveStatusView.setVisibility(8);
                }
                TextView activeView2 = longPressPanelIMShareView.getActiveView();
                if (activeView2 != null) {
                    activeView2.setVisibility(8);
                }
                TextView sendMsgView2 = longPressPanelIMShareView.getSendMsgView();
                if (sendMsgView2 != null) {
                    parent3 = sendMsgView2.getParent();
                }
                if ((parent3 instanceof ViewGroup) && (view = (View) parent3) != null) {
                    view.setVisibility(8);
                }
            }
            longPressPanelIMShareView.setShareState(i);
        }
    }

    public C1070780drV(LongPressPanelParams params, C1090680eNb pUIManager, List<IMContact> data) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(pUIManager, "pUIManager");
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = params;
        this.LIZIZ = pUIManager;
        this.LIZJ = data;
    }
}
