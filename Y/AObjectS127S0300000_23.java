package Y;

import X.C1025390cgI;
import X.C963560b4Z;
import X.C980070bVC;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.sky.FullScreenSkyLightManager;
import com.ss.android.ugc.campaign.coin.sidebar.DefaultRedOpeningEntranceComponent;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class AObjectS127S0300000_23 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObjectS127S0300000_23 aObjectS127S0300000_23, Object obj) {
        String str;
        C1025390cgI c1025390cgI = (C1025390cgI) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChanged() called with: t = ");
        sb.append(c1025390cgI);
        sb.append(", isFirstBackFeed = ");
        sb.append(((DefaultRedOpeningEntranceComponent) aObjectS127S0300000_23.l0).g.get());
        campaignLogger.i("DefaultRedOpeningEnterComponent", StringBuilderCache.release(sb));
        if (c1025390cgI != null) {
            str = c1025390cgI.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "recommend") && ((DefaultRedOpeningEntranceComponent) aObjectS127S0300000_23.l0).g.get()) {
            campaignLogger.i("DefaultRedOpeningEnterComponent", "enter homepage.recommend");
            QmiHandler.removeCallbacks2((Handler) aObjectS127S0300000_23.l1, (Runnable) aObjectS127S0300000_23.l2);
            ((Handler) aObjectS127S0300000_23.l1).postDelayed((Runnable) aObjectS127S0300000_23.l2, 1000L);
            ((DefaultRedOpeningEntranceComponent) aObjectS127S0300000_23.l0).g.compareAndSet(true, false);
        }
    }

    public static final void onChanged$2(AObjectS127S0300000_23 aObjectS127S0300000_23, Object obj) {
        String str;
        C1025390cgI c1025390cgI = (C1025390cgI) obj;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChanged() called with: t = ");
        sb.append(c1025390cgI);
        sb.append(", isFirstBackFeed = ");
        sb.append(((C980070bVC) aObjectS127S0300000_23.l0).i.get());
        campaignLogger.i("BlessingsRedOpenEntranceComponent", StringBuilderCache.release(sb));
        if (c1025390cgI != null) {
            str = c1025390cgI.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "recommend") && ((C980070bVC) aObjectS127S0300000_23.l0).i.get()) {
            campaignLogger.i("BlessingsRedOpenEntranceComponent", "enter homepage.recommend");
            QmiHandler.removeCallbacks2((Handler) aObjectS127S0300000_23.l1, (Runnable) aObjectS127S0300000_23.l2);
            ((Handler) aObjectS127S0300000_23.l1).postDelayed((Runnable) aObjectS127S0300000_23.l2, 1000L);
            ((C980070bVC) aObjectS127S0300000_23.l0).i.compareAndSet(true, false);
        }
    }

    public static final void onChanged$0(AObjectS127S0300000_23 aObjectS127S0300000_23, Object obj) {
        int i = ((C963560b4Z) obj).LIZ;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        FullScreenSkyLightManager fullScreenSkyLightManager = (FullScreenSkyLightManager) aObjectS127S0300000_23.l0;
                        if (fullScreenSkyLightManager.LIZ.a) {
                            fullScreenSkyLightManager.LIZ(false);
                            MutableLiveData mutableLiveData = (MutableLiveData) aObjectS127S0300000_23.l1;
                            if (mutableLiveData != null) {
                                mutableLiveData.setValue(Boolean.FALSE);
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    FullScreenSkyLightManager fullScreenSkyLightManager2 = (FullScreenSkyLightManager) aObjectS127S0300000_23.l0;
                    if (!fullScreenSkyLightManager2.LIZ.a) {
                        return;
                    }
                    fullScreenSkyLightManager2.LIZ(true);
                    MutableLiveData mutableLiveData2 = (MutableLiveData) aObjectS127S0300000_23.l1;
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.setValue(Boolean.FALSE);
                    }
                }
            } else {
                FullScreenSkyLightManager fullScreenSkyLightManager3 = (FullScreenSkyLightManager) aObjectS127S0300000_23.l0;
                if (fullScreenSkyLightManager3.LIZ.a) {
                    return;
                }
                fullScreenSkyLightManager3.LIZLLL(false);
                MutableLiveData mutableLiveData3 = (MutableLiveData) aObjectS127S0300000_23.l1;
                if (mutableLiveData3 != null) {
                    mutableLiveData3.setValue(Boolean.TRUE);
                }
                ((FullScreenSkyLightManager) aObjectS127S0300000_23.l0).LIZJ();
            }
        } else {
            FullScreenSkyLightManager fullScreenSkyLightManager4 = (FullScreenSkyLightManager) aObjectS127S0300000_23.l0;
            if (fullScreenSkyLightManager4.LIZ.a) {
                return;
            }
            fullScreenSkyLightManager4.LIZLLL(true);
            MutableLiveData mutableLiveData4 = (MutableLiveData) aObjectS127S0300000_23.l1;
            if (mutableLiveData4 != null) {
                mutableLiveData4.setValue(Boolean.TRUE);
            }
            ((FullScreenSkyLightManager) aObjectS127S0300000_23.l0).LIZJ();
        }
        FullScreenSkyLightManager fullScreenSkyLightManager5 = (FullScreenSkyLightManager) aObjectS127S0300000_23.l0;
        fullScreenSkyLightManager5.LIZ.k.observe((Fragment) aObjectS127S0300000_23.l2, new AObjectS161S0100000_23(fullScreenSkyLightManager5, 72));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AObjectS127S0300000_23(Object obj, FullScreenSkyLightManager fullScreenSkyLightManager, MutableLiveData<Boolean> mutableLiveData, Fragment fragment) {
        this.$t = fragment;
        this.l0 = obj;
        this.l1 = fullScreenSkyLightManager;
        this.l2 = mutableLiveData;
    }
}
