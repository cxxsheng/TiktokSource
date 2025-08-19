package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.utils.landscape.LandscapePublicScreenUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05hK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1463105hK extends LiveRecyclableWidget implements Observer<KVData> {
    public final View a;
    public Room b;
    public boolean c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a274";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    public C1463105hK(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null) {
            kVData.getKey();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0095  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r5) {
        /*
            r4 = this;
            X.C1633706Lc.LIZJ(r4)
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r4.dataCenter
            if (r1 == 0) goto L8f
            java.lang.String r0 = "data_room"
            java.lang.Object r0 = r1.get(r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            if (r0 == 0) goto L8f
            r4.b = r0
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r4.dataCenter
            r3 = 0
            if (r1 == 0) goto L97
            java.lang.String r0 = "data_is_anchor"
            java.lang.Object r0 = r1.get(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L97
            boolean r0 = r0.booleanValue()
        L26:
            r4.c = r0
            if (r0 != 0) goto L54
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r4.b
            r2 = 0
            java.lang.String r1 = "room"
            if (r0 != 0) goto L35
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r2
        L35:
            boolean r0 = r0.isMediaRoom()
            if (r0 != 0) goto L95
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r4.b
            if (r0 != 0) goto L93
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
        L42:
            boolean r0 = r2.isMergeVSRoom()
            if (r0 != 0) goto L95
            r0 = 0
        L49:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = com.bytedance.android.livesdk.utils.landscape.LandscapePhoneInfoShowUtils.isShowTopPhoneInfoStyle(r0)
            if (r0 == 0) goto L54
            r3 = 1
        L54:
            android.view.View r1 = r4.a
            r0 = 2131388367(0x7f0a67cf, float:1.8397247E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            if (r3 == 0) goto L90
            r0 = 65
        L61:
            int r1 = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(r0)
            r0 = -3
            com.bytedance.common.utility.UIUtils.updateLayoutMargin(r2, r0, r1, r0, r0)
            java.lang.Class<X.0obJ> r1 = X.C1483580obJ.class
            Y.AConsumerS90S0100000_2 r2 = new Y.AConsumerS90S0100000_2
            r0 = 64
            r2.<init>(r4, r0)
            com.bytedance.android.livesdk.rxbus.RxBus r0 = com.bytedance.android.livesdk.rxbus.RxBus.LIZJ()
            io.reactivex.Observable r1 = r0.LIZIZ(r1)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            X.0sRh r0 = X.C1634230sWI.LJFF(r4)
            java.lang.Object r0 = r1.as(r0)
            X.0Zue r0 = (X.InterfaceC918970Zue) r0
            r0.LIZ(r2)
        L8f:
            return
        L90:
            r0 = 53
            goto L61
        L93:
            r2 = r0
            goto L42
        L95:
            r0 = 1
            goto L49
        L97:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1463105hK.onLoad(java.lang.Object[]):void");
    }

    public final void onEvent(C1483580obJ c1483580obJ) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        boolean z = this.c;
        Room room = this.b;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (room == null) {
            Intrinsics.throwUninitializedPropertyAccessException("room");
            room = null;
        }
        if (LandscapePublicScreenUtils.isSpiltMode(z, room)) {
            if (!c1483580obJ.LIZIZ) {
                UIUtils.updateLayout(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ysi), C1621630sBy.LJIIIIZZ(R.dimen.__res_0x7f070c5f), -1);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ysh);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                }
                if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                    layoutParams2.height = 0;
                    layoutParams2.weight = 1.0f;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ysf);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    return;
                }
                return;
            }
            int iLJIL = C1621630sBy.LJIL() - (c1483580obJ.LIZ + C1621630sBy.LIZJ(48.0f));
            Pair pair = (Pair) this.dataCenter.get("data_video_size_pair", (String) new Pair(0, 0));
            if (((Number) pair.getFirst()).intValue() > 0 && ((Number) pair.getSecond()).intValue() > 0) {
                int iLJJI = C1621630sBy.LJJI() - ((int) (iLJIL * (((Number) pair.getFirst()).intValue() / ((Number) pair.getSecond()).intValue())));
                if (DigHoleScreenUtil.LIZIZ(this.context, false, false)) {
                    iLJJI -= C1621630sBy.LJJII();
                }
                UIUtils.updateLayout(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ysi), iLJJI, -1);
            } else {
                UIUtils.updateLayout(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ysi), C1621630sBy.LIZJ(498.0f), -1);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ysh);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
            }
            if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.height = iLJIL - UtilityKotlinExtentionsKt.LJIIJ(24);
                layoutParams.weight = 0.0f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, layoutParams);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ysf);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
    }
}
