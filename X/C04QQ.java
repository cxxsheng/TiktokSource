package X;

import Y.AObjectS142S0100000_2;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.livesdk.chatroom.room.LiveZygoteEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04QQ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04QQ {
    public DataCenter LIZ;
    public View LIZIZ;
    public WidgetManager LIZJ;
    public LifecycleOwner LIZLLL;
    public C078C LJ;
    public final String LJFF;
    public final LiveZygoteEventHub LJI;
    public final Map<String, C1620306Fy> LJII;
    public final FrameLayout LJIIIIZZ;
    public final FrameLayout LJIIIZ;

    public final void LIZ() {
        MutableLiveData<Boolean> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        C078C c078c;
        Map<String, C04QR> mapDc;
        if (this.LJII.isEmpty() && (c078c = this.LJ) != null && (mapDc = c078c.dc(this.LJFF)) != null) {
            Iterator<Map.Entry<String, C04QR>> it = mapDc.entrySet().iterator();
            while (it.hasNext()) {
                C778470UYw injectComponent = it.next().getValue().create();
                C1620306Fy c1620306Fy = new C1620306Fy();
                Intrinsics.checkNotNullParameter(injectComponent, "injectComponent");
                c1620306Fy.a = injectComponent;
                injectComponent.getClass();
                injectComponent.getClass();
                this.LJII.put(injectComponent.LIZLLL(), c1620306Fy);
            }
        }
        LifecycleOwner lifecycleOwner = this.LIZLLL;
        if (lifecycleOwner != null) {
            LiveZygoteEventHub liveZygoteEventHub = this.LJI;
            if (liveZygoteEventHub != null && (mutableLiveData2 = liveZygoteEventHub.LIZJ) != null) {
                mutableLiveData2.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 19));
            }
            LiveZygoteEventHub liveZygoteEventHub2 = this.LJI;
            if (liveZygoteEventHub2 != null && (mutableLiveData = liveZygoteEventHub2.LJIILIIL) != null) {
                mutableLiveData.observe(lifecycleOwner, new AObjectS142S0100000_2(this, 20));
            }
        }
    }

    public final void LIZIZ() {
        try {
            for (Map.Entry entry : ((LinkedHashMap) this.LJII).entrySet()) {
                WidgetManager widgetManager = this.LIZJ;
                if (widgetManager != null) {
                    widgetManager.unload((Widget) entry.getValue());
                }
            }
            ((LinkedHashMap) this.LJII).clear();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.dis10.ext18", "unloalwid", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public C04QQ(DataCenter dataCenter, View view, RecyclableWidgetManager recyclableWidgetManager, LifecycleOwner lifecycleOwner, C078C c078c, String str) {
        LiveZygoteEventHub liveZygoteEventHub;
        FrameLayout frameLayout;
        this.LIZ = dataCenter;
        this.LIZIZ = view;
        this.LIZJ = recyclableWidgetManager;
        this.LIZLLL = lifecycleOwner;
        this.LJ = c078c;
        this.LJFF = str;
        if (dataCenter != null) {
            liveZygoteEventHub = (LiveZygoteEventHub) dataCenter.get("zygote_event_hub", (String) null);
        } else {
            liveZygoteEventHub = null;
        }
        this.LJI = liveZygoteEventHub;
        this.LJII = new LinkedHashMap();
        View view2 = this.LIZIZ;
        if (view2 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.l3y);
        } else {
            frameLayout = null;
        }
        this.LJIIIIZZ = frameLayout;
        View view3 = this.LIZIZ;
        this.LJIIIZ = view3 != null ? (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.hkp) : null;
    }
}
