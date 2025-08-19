package X;

import android.text.TextUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradePageWhitelistServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IPageWhitelistService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.ability.GoldPendantService;
import com.ss.android.ugc.pendant.safe_zone.ISafeZoneComponent;
import com.ss.android.ugc.pendant.safe_zone.SafeZoneArea;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0fbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final /* synthetic */ class C1137680fbP implements Function1 {
    public final /* synthetic */ C1175810gau a;
    public final /* synthetic */ int b;

    public /* synthetic */ C1137680fbP(C1175810gau c1175810gau, int i) {
        this.a = c1175810gau;
        this.b = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        final C1175810gau c1175810gau = this.a;
        final int i = this.b;
        CallScope callScope = (CallScope) obj;
        int i2 = C1175810gau.P0;
        c1175810gau.getClass();
        callScope.on(2, new Runnable() { // from class: X.0fbI
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
            	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
            	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
             */
            @Override // java.lang.Runnable
            public final void run() {
                String str;
                C1175810gau c1175810gau2 = c1175810gau;
                int i3 = i;
                int i4 = C1175810gau.P0;
                c1175810gau2.getClass();
                String strLJ = C1165780gKj.LJ(i3);
                String str2 = "";
                if (strLJ == null) {
                    strLJ = "";
                }
                switch (strLJ.hashCode()) {
                    case -80148248:
                        if (strLJ.equals("general")) {
                            str2 = "search_general";
                            break;
                        }
                        break;
                    case 111178:
                        if (strLJ.equals("poi")) {
                            str2 = "search_location";
                            break;
                        }
                        break;
                    case 3322092:
                        if (strLJ.equals("live")) {
                            str2 = "search_live";
                            break;
                        }
                        break;
                    case 3599307:
                        if (strLJ.equals("user")) {
                            str2 = "search_user";
                            break;
                        }
                        break;
                    case 98539350:
                        if (strLJ.equals("goods")) {
                            str2 = "search_goods";
                            break;
                        }
                        break;
                    case 104263205:
                        if (strLJ.equals("music")) {
                            str2 = "search_music";
                            break;
                        }
                        break;
                    case 112202875:
                        if (strLJ.equals(UGCMonitor.TYPE_VIDEO)) {
                            str2 = "search_video";
                            break;
                        }
                        break;
                    case 697547724:
                        if (strLJ.equals("hashtag")) {
                            str2 = "search_topic";
                            break;
                        }
                        break;
                }
                if (str2.isEmpty()) {
                    str = strLJ;
                } else {
                    str = str2;
                }
                LuckyBirdServiceImpl.LIZ().LJIILIIL(c1175810gau2.getActivity(), str);
                EventBusWrapper.post(new C1128280fMF(strLJ));
                List<String> list = C482301nW.LIZ;
                String enterSearchFrom = c1175810gau2.xV().getEnterSearchFrom();
                IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
                if (iVideoPendantLIZIZ != null) {
                    if (!TextUtils.isEmpty(str2)) {
                        iVideoPendantLIZIZ.updateShowScene(str2);
                    }
                    if (!TextUtils.isEmpty(enterSearchFrom)) {
                        iVideoPendantLIZIZ.updateFromPage(enterSearchFrom);
                    }
                    IPageWhitelistService iPageWhitelistServiceLIZ = DowngradePageWhitelistServiceImpl.LIZ();
                    if (list != null && !list.contains(enterSearchFrom) && iPageWhitelistServiceLIZ.shouldShowInPage(str2)) {
                        iVideoPendantLIZIZ.showPendant(false, false);
                        ISafeZoneComponent iSafeZoneComponent = (ISafeZoneComponent) GoldPendantService.INSTANCE.query(ISafeZoneComponent.class);
                        if (iSafeZoneComponent != null) {
                            float statusBarHeight = UIUtils.getStatusBarHeight(c1175810gau2.getContext()) + UIUtils.dip2Px(c1175810gau2.getContext(), 82.0f);
                            iSafeZoneComponent.updateSafeZone(c1175810gau2.getActivity(), true, true, false, new SafeZoneArea(Float.valueOf(statusBarHeight), Float.valueOf(statusBarHeight), null, null), new SafeZoneArea(null, null, null, null), 200L);
                        }
                        iVideoPendantLIZIZ.mobPendantVisible(true, str2, c1175810gau2.getActivity());
                        return;
                    }
                    iVideoPendantLIZIZ.hidePendant(false, false);
                    iVideoPendantLIZIZ.mobPendantVisible(false, str2, c1175810gau2.getActivity());
                }
            }
        });
        return callScope.onDefault(new Runnable() { // from class: X.0fbO
            @Override // java.lang.Runnable
            public final void run() {
                int i3 = i;
                int i4 = C1175810gau.P0;
                String strLJ = C1165780gKj.LJ(i3);
                if (strLJ == null) {
                    strLJ = "";
                }
                EventBusWrapper.post(new C1128280fMF(strLJ));
            }
        });
    }
}
