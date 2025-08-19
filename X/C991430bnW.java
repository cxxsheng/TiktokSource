package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.GuessLikeFeedPlayStrategy;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.vm.LifeMallTempoEngineMemoryLeakExp;
import com.bytedance.locallife.aweme.groupon.guesslike.vm.TempoContextVM;
import com.bytedance.locallife.tempo2.engine.TempoEngine;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.basic.utils.NearbyUtils;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991430bnW implements ByteXGenericLifecycleObserver {
    public final InterfaceC991600bnn a;
    public final C991440bnX b;
    public GuessLikePageViewModel c;
    public final GuessLikeFeedPlayStrategy d;
    public C991020bmr e;
    public C995960bup f;
    public C991710bny g;
    public InterfaceC985750beM h;
    public C991130bn2 i;
    public final TempoContextVM j;
    public final C972520bJ1 k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f2771m;
    public String n;
    public String o;
    public Map<String, ? extends Object> p;
    public Map<String, ? extends Object> q;
    public Map<String, ? extends Object> r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public final ArrayList<InterfaceC991310bnK> f2772t;
    public C977190bQY u;
    public C977360bQp v;
    public final C991450bnY w;
    public int x;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final int LIZ() {
        return (int) Math.ceil(this.a.getBodyWidth() / this.x);
    }

    public final boolean LIZLLL() {
        C975330bNY c975330bNYLJFF;
        C975400bNf c975400bNfLJFF;
        GuessLikePageViewModel guessLikePageViewModel = this.c;
        if (guessLikePageViewModel == null || (c975330bNYLJFF = guessLikePageViewModel.LJFF()) == null || (c975400bNfLJFF = c975330bNYLJFF.LJFF()) == null || !c975400bNfLJFF.LIZIZ()) {
            return false;
        }
        return true;
    }

    public final int LIZIZ() {
        int i = 2;
        if (!this.e.LJII) {
            this.x = 2;
            return 2;
        }
        if (NearbyUtils.LIZIZ()) {
            int iLIZ = DuxUnitExtensionKt.LIZ(Integer.valueOf(C1007360cDD.LIZLLL()));
            if (iLIZ >= 600) {
                if (iLIZ < 959) {
                    i = 3;
                } else if (iLIZ < 1365) {
                    i = 4;
                } else {
                    i = 5;
                }
            }
            this.x = i;
            return i;
        }
        IFoldCommonServiceDelegate iFoldCommonServiceDelegate = IFoldCommonServiceDelegate.INSTANCE;
        if (iFoldCommonServiceDelegate.getFoldStatusV2() == 1) {
            this.x = 2;
            return 2;
        }
        if (iFoldCommonServiceDelegate.isFoldDevice()) {
            int iLIZ2 = DuxUnitExtensionKt.LIZ(Integer.valueOf(C1007360cDD.LIZ()[1]));
            if (iLIZ2 >= 600) {
                if (iLIZ2 < 959) {
                    i = 3;
                } else if (iLIZ2 < 1365) {
                    i = 4;
                } else {
                    i = 5;
                }
            }
            this.x = i;
            return i;
        }
        this.x = 2;
        return 2;
    }

    public final void onDestroy() {
        this.w.LIZLLL.LIZIZ();
        TempoContextVM tempoContextVM = this.j;
        tempoContextVM.getClass();
        if (((Boolean) LifeMallTempoEngineMemoryLeakExp.LIZ.getValue()).booleanValue()) {
            if (C991480bnb.LIZIZ(tempoContextVM.LIZ) != null) {
                ((TempoEngine) tempoContextVM.LIZIZ.getValue()).LJ();
                C991480bnb.LIZJ(tempoContextVM.LIZ);
                return;
            }
            return;
        }
        Context context = tempoContextVM.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        WeakHashMap<Context, C1870200yet> weakHashMap = TempoContextVM.LIZJ;
        synchronized (weakHashMap) {
            weakHashMap.remove(context);
        }
        ((TempoEngine) tempoContextVM.LIZIZ.getValue()).LJ();
    }

    public C991430bnW(InterfaceC991600bnn contain) {
        Intrinsics.checkNotNullParameter(contain, "contain");
        this.a = contain;
        this.b = new C991440bnX(this);
        this.d = new GuessLikeFeedPlayStrategy();
        this.e = new C991020bmr(false, false, 255);
        this.j = new TempoContextVM(contain.getContext());
        this.k = new C972520bJ1();
        this.l = "";
        this.f2771m = "";
        this.n = "";
        this.o = "";
        this.s = 1;
        this.f2772t = new ArrayList<>();
        C1001050c32 c1001050c32 = new C1001050c32(null);
        c1001050c32.LIZ(new InterfaceC1002360c59() { // from class: X.0br9
            @Override // X.InterfaceC1002360c59
            public final void LIZ(Context context, C1002320c55 trackModel) {
                Intrinsics.checkNotNullParameter(trackModel, "trackModel");
                Params params = trackModel.LIZIZ;
                C991430bnW c991430bnW = this.LIZ;
                params.put("type", "saas");
                params.put(Scene.SCENE_SERVICE, c991430bnW.f2771m);
            }
        });
        this.w = new C991450bnY(c1001050c32.LIZIZ());
        this.x = 2;
    }

    public final Map<String, String> LIZJ(C992170boi c992170boi) {
        C975330bNY c975330bNYLJFF;
        Map<String, Object> mapLJIIJ;
        Map<String, Object> trackParams;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, ? extends Object> map = this.r;
        if (map != null) {
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue().toString());
            }
        }
        InterfaceC985750beM interfaceC985750beM = this.h;
        if (interfaceC985750beM != null && (trackParams = interfaceC985750beM.getTrackParams()) != null) {
            for (Map.Entry<String, Object> entry2 : trackParams.entrySet()) {
                linkedHashMap.put(entry2.getKey(), entry2.getValue().toString());
            }
        }
        GuessLikePageViewModel guessLikePageViewModel = this.c;
        if (guessLikePageViewModel != null && (c975330bNYLJFF = guessLikePageViewModel.LJFF()) != null && (mapLJIIJ = c975330bNYLJFF.LJIIJ()) != null) {
            for (Map.Entry<String, Object> entry3 : mapLJIIJ.entrySet()) {
                String key = entry3.getKey();
                Object value = entry3.getValue();
                if (value != null) {
                    linkedHashMap.put(key, value.toString());
                }
            }
        }
        if (c992170boi != null) {
            for (Map.Entry entry4 : ((LinkedHashMap) c992170boi.LJJIJ()).entrySet()) {
                Object key2 = entry4.getKey();
                Object value2 = entry4.getValue();
                if (value2 != null) {
                    linkedHashMap.put(key2, value2);
                }
            }
        }
        return linkedHashMap;
    }

    public final void LJ(String eventName, Map<String, String> map, C992170boi c992170boi) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(LIZJ(c992170boi));
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        C1002310c54.LIZJ(eventName, MapsKt__MapsKt.toMap(linkedHashMap));
    }
}
