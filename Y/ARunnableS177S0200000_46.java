package Y;

import X.C0S20;
import X.C1AF4;
import X.C1AFH;
import X.C1AFP;
import X.C1BGL;
import X.C1BGN;
import X.C2180021ADl;
import X.C2180171AEa;
import X.C2180481AFf;
import X.C2182511ANa;
import X.C2182531ANc;
import X.InterfaceC2182621ANl;
import androidx.activity.result.ActivityResultCaller;
import androidx.core.app.ComponentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.fluent2.builder.LogConfig;
import com.bytedance.ies.fluent2.net.DataCallback;
import com.bytedance.ies.fluent2.net.FluentRepository;
import com.bytedance.ies.fluent2.net.RequestType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.VEEffectSeekBar;
import com.ss.android.ugc.aweme.effect.VEEffectSeekLayout;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class ARunnableS177S0200000_46 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$4(ARunnableS177S0200000_46 aRunnableS177S0200000_46) {
        ComponentActivity componentActivity = (ComponentActivity) aRunnableS177S0200000_46.l0;
        C1BGL this$0 = (C1BGL) aRunnableS177S0200000_46.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        componentActivity.getApplication().unregisterActivityLifecycleCallbacks(this$0.LJIILIIL);
    }

    public static final void run$5(ARunnableS177S0200000_46 aRunnableS177S0200000_46) {
        C1BGN attachStateChangeListener = (C1BGN) aRunnableS177S0200000_46.l0;
        C1BGL this$0 = (C1BGL) aRunnableS177S0200000_46.l1;
        Intrinsics.checkNotNullParameter(attachStateChangeListener, "$attachStateChangeListener");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        attachStateChangeListener.onViewDetachedFromWindow(this$0.LIZ);
        this$0.LIZ.removeOnAttachStateChangeListener(attachStateChangeListener);
    }

    public static final void run$6(ARunnableS177S0200000_46 aRunnableS177S0200000_46) {
        C1AFP this$0 = (C1AFP) aRunnableS177S0200000_46.l0;
        Object obj = aRunnableS177S0200000_46.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZ.update(obj);
    }

    public static final void run$7(ARunnableS177S0200000_46 aRunnableS177S0200000_46) {
        Runnable runnable = (Runnable) aRunnableS177S0200000_46.l0;
        C2180481AFf fluentManager = (C2180481AFf) aRunnableS177S0200000_46.l1;
        Intrinsics.checkNotNullParameter(fluentManager, "$fluentManager");
        runnable.run();
        fluentManager.LJIIIZ = false;
    }

    public static final void run$8(ARunnableS177S0200000_46 aRunnableS177S0200000_46) {
        RecyclerView.LayoutManager layoutManager = (RecyclerView.LayoutManager) aRunnableS177S0200000_46.l0;
        C2180171AEa this$0 = (C2180171AEa) aRunnableS177S0200000_46.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(0, 0);
        LogConfig<Item> logConfig = this$0.b;
        if (logConfig != 0) {
            logConfig.LIZ("FluentRecyclerAdapter", "修复数据刷新 —— linearLayoutManager，在 postOnAnimation 后");
        }
    }

    public static final void run$0(ARunnableS177S0200000_46 aRunnableS177S0200000_46) {
        C2180021ADl this$0 = (C2180021ADl) aRunnableS177S0200000_46.l0;
        FluentRepository.Preload it = (FluentRepository.Preload) aRunnableS177S0200000_46.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(it, "$it");
        this$0.getClass();
        final C2180021ADl.e eVar = new C2180021ADl.e(this$0);
        try {
            it.loadPreloadData(new DataCallback<Object>() { // from class: X.1ADh
                @Override // com.bytedance.ies.fluent2.net.BaseDataCallback
                public final void showLoading() {
                    eVar.showLoading();
                }

                @Override // com.bytedance.ies.fluent2.net.BaseDataCallback
                public final void onDataLoad(Object obj) {
                    eVar.onDataLoad(obj);
                }

                @Override // com.bytedance.ies.fluent2.net.DataCallback
                public final void onError(Throwable th, boolean z) {
                    eVar.onError(th, z);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.flu6.dat3.flu2", "init$lambda-9$lambda-8", "java/lang/Throwable", ProfileManager.VERSION);
            eVar.onError(th, false);
        }
    }

    public static final void run$1(ARunnableS177S0200000_46 aRunnableS177S0200000_46) {
        C2180021ADl this$0 = (C2180021ADl) aRunnableS177S0200000_46.l0;
        List list = (List) aRunnableS177S0200000_46.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.getClass();
        C1AF4 c1af4LJFF = this$0.LIZIZ.LJFF(new C1AFH(this$0, RequestType.REFRESH, 3));
        c1af4LJFF.LIZLLL(list);
        c1af4LJFF.LIZJ(null);
    }

    public static final void run$2(ARunnableS177S0200000_46 aRunnableS177S0200000_46) {
        C2180481AFf this$0 = (C2180481AFf) aRunnableS177S0200000_46.l0;
        Runnable task = (Runnable) aRunnableS177S0200000_46.l1;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(task, "$task");
        if (this$0.LJIIIZ) {
            ((ArrayList) this$0.LJIIIIZZ).add(task);
        } else {
            task.run();
        }
    }

    public static final void run$3(ARunnableS177S0200000_46 aRunnableS177S0200000_46) {
        C2182531ANc c2182531ANc = (C2182531ANc) aRunnableS177S0200000_46.l0;
        EffectChannelResponse effectChannelResponse = (EffectChannelResponse) aRunnableS177S0200000_46.l1;
        ActivityResultCaller activityResultCaller = c2182531ANc.LIZ.LJJIJIIJI.c;
        if (activityResultCaller != null && (activityResultCaller instanceof InterfaceC2182621ANl)) {
            List<EffectPointModel> currentEffect = ((InterfaceC2182621ANl) activityResultCaller).getCurrentEffect();
            C2182511ANa c2182511ANa = c2182531ANc.LIZ;
            VEEffectSeekLayout vEEffectSeekLayout = c2182511ANa.LJIIIIZZ;
            boolean z = c2182511ANa.LJJII.LIZ;
            vEEffectSeekLayout.f.clear();
            vEEffectSeekLayout.f.addAll(currentEffect);
            VEEffectSeekBar vEEffectSeekBar = vEEffectSeekLayout.a;
            vEEffectSeekBar.f = vEEffectSeekLayout.f;
            vEEffectSeekBar.g = z;
            vEEffectSeekBar.postInvalidate();
            if (C0S20.LIZ(effectChannelResponse.getCategoryResponseList().get(0).getKey())) {
                c2182531ANc.LIZ.LJIJJ(currentEffect, true, false);
            }
        }
    }

    public ARunnableS177S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
