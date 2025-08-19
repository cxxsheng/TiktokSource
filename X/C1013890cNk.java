package X;

import com.bytedance.apm.util.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedGsonPreheatExp;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyDiamondLynxCard;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.data.NearbyLifeExp;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondCell;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

@Deprecated(message = "团购接口合一后不再用这一套")
/* renamed from: X.0cNk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013890cNk {
    public static final C1013890cNk LIZ = new C1013890cNk();
    public static volatile boolean LIZIZ;

    public final synchronized void LIZ() {
        if (LIZIZ) {
            return;
        }
        LIZIZ = true;
        try {
            GsonReflectExperiment.INSTANCE.forcePreloadAdapter(new Runnable() { // from class: X.0bQA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Gson gson = GsonHolder.LIZIZ().getGson();
                    gson.getAdapter(Aweme.class);
                    gson.getAdapter(C976630bPe.class);
                    gson.getAdapter(NearbyLifeExp.class);
                    gson.getAdapter(C976600bPb.class);
                    gson.getAdapter(NearbyDiamondCell.class);
                    gson.getAdapter(NearbyDiamondLynxCard.class);
                    gson.getAdapter(NearbySettingResponse.class);
                    C1002310c54.LIZJ("nearby_gson_preheat_cost", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cost", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis))));
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.c2.f.op.boo3.lif50", "int1pre26gs", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e);
        }
    }

    public final void LIZIZ() {
        Lazy lazy = NearbyC2FeedGsonPreheatExp.LIZ;
        if (!((Boolean) NearbyC2FeedGsonPreheatExp.LIZ.getValue()).booleanValue() || LIZIZ) {
            return;
        }
        if (ThreadUtils.isMainThread()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0cNl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1013890cNk.LIZ.LIZ();
                }
            });
        } else {
            LIZ();
        }
    }
}
