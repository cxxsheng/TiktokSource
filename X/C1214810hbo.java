package X;

import Y.AObjectS159S0100000_21;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.topone.FoldCardManager;
import com.ss.ugc.android.cachalot.api.ICachalotCard;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hbo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214810hbo extends BaseModule implements InterfaceC1208950hSM {
    public final C1214890hbw d;
    public final Map<String, FoldCardManager> e = new LinkedHashMap();

    @Override // X.InterfaceC1208950hSM
    public final void C(InterfaceC1200810hFE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1208950hSM
    public final void LJJIJIL(boolean z) {
    }

    @Override // X.InterfaceC1208950hSM
    public final void LJJLL(C1207650hQG listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // X.InterfaceC1208950hSM
    public final boolean LLLLJ() {
        return false;
    }

    @Override // X.InterfaceC1208950hSM
    public final boolean LLLLLLZ() {
        return false;
    }

    public C1214810hbo(C1214890hbw c1214890hbw) {
        this.d = c1214890hbw;
    }

    @Override // X.InterfaceC1208950hSM
    public final JsonObject LLJJI(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        FoldCardManager foldCardManagerI0 = I0(searchId);
        if (foldCardManagerI0 != null) {
            return foldCardManagerI0.c;
        }
        return null;
    }

    public final FoldCardManager I0(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        if (searchId.length() == 0) {
            return null;
        }
        FoldCardManager foldCardManager = (FoldCardManager) ((LinkedHashMap) this.e).get(searchId);
        if (foldCardManager == null) {
            FoldCardManager foldCardManager2 = new FoldCardManager(searchId, this.d);
            this.e.put(searchId, foldCardManager2);
            return foldCardManager2;
        }
        return foldCardManager;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(final C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z4H) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0Z4H)) {
            next = null;
        }
        C0Z4H c0z4h = (C0Z4H) next;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new Observer() { // from class: X.0hbl
                /* JADX WARN: Removed duplicated region for block: B:115:0x014f  */
                /* JADX WARN: Removed duplicated region for block: B:128:0x017a  */
                /* JADX WARN: Removed duplicated region for block: B:131:0x0188  */
                /* JADX WARN: Removed duplicated region for block: B:294:0x03b6  */
                /* JADX WARN: Removed duplicated region for block: B:296:0x03bc  */
                /* JADX WARN: Removed duplicated region for block: B:409:0x0511  */
                @Override // androidx.lifecycle.Observer
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChanged(java.lang.Object r13) throws java.lang.Throwable {
                    /*
                        Method dump skipped, instructions count: 1314
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1214780hbl.onChanged(java.lang.Object):void");
                }
            });
        }
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z4H) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0Z4H) {
            obj = next2;
        }
        C0Z4H c0z4h2 = (C0Z4H) obj;
        if (c0z4h2 != null) {
            c0z4h2.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 303));
        }
    }

    @Override // X.InterfaceC1208950hSM
    public final void LJLLI(String searchId, InterfaceC1215020hc9 addCardListener) {
        ArrayList<InterfaceC1215020hc9> arrayList;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(addCardListener, "addCardListener");
        FoldCardManager foldCardManagerI0 = I0(searchId);
        if (foldCardManagerI0 != null && (arrayList = foldCardManagerI0.d.get(searchId)) != null && arrayList.contains(addCardListener)) {
            arrayList.remove(addCardListener);
        }
    }

    @Override // X.InterfaceC1208950hSM
    public final void LLILZ(String searchId, InterfaceC1215020hc9 addCardListener) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(addCardListener, "addCardListener");
        FoldCardManager foldCardManagerI0 = I0(searchId);
        if (foldCardManagerI0 != null) {
            ArrayList<InterfaceC1215020hc9> arrayList = foldCardManagerI0.d.get(searchId);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                foldCardManagerI0.d.put(searchId, arrayList);
            }
            if (!arrayList.contains(addCardListener)) {
                arrayList.add(addCardListener);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        InterfaceC1297170jke interfaceC1297170jke = new InterfaceC1297170jke() { // from class: X.0hbt
            @Override // X.InterfaceC1297170jke
            public final void onChange(C1I11 windowSizeUpdate) {
                Float fValueOf;
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                for (FoldCardManager foldCardManager : ((LinkedHashMap) this.LIZ.e).values()) {
                    foldCardManager.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onWindowSizeChanged!!! ");
                    AvailableWindowSize availableWindowSize = windowSizeUpdate.LIZIZ;
                    if (availableWindowSize != null) {
                        fValueOf = Float.valueOf(availableWindowSize.getHeight());
                    } else {
                        fValueOf = null;
                    }
                    sb.append(fValueOf);
                    StringBuilderCache.release(sb);
                    if (C1211300hW9.LIZLLL()) {
                        Iterator<View> it = foldCardManager.h.iterator();
                        while (it.hasNext()) {
                            View next = it.next();
                            if (next instanceof ViewGroup) {
                                C1214800hbn.LIZ.getClass();
                                C1214800hbn.LJIIJ((ViewGroup) next);
                            }
                        }
                    }
                }
            }
        };
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LIZLLL(view, 3, false, interfaceC1297170jke);
    }

    @Override // X.InterfaceC1208950hSM
    public final void LLILIL(Boolean bool, String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        FoldCardManager foldCardManagerI0 = I0(searchId);
        if (foldCardManagerI0 != null) {
            foldCardManagerI0.z = false;
            foldCardManagerI0.A = false;
            foldCardManagerI0.I = false;
            foldCardManagerI0.K = false;
            foldCardManagerI0.u = false;
            foldCardManagerI0.e.clear();
            foldCardManagerI0.LJIILL();
            foldCardManagerI0.LJIJ();
            View view = foldCardManagerI0.C;
            if (view != null) {
                view.setVisibility(8);
            }
            View view2 = foldCardManagerI0.D;
            if (view2 != null) {
                view2.setVisibility(8);
            }
            View view3 = foldCardManagerI0.E;
            if (view3 != null) {
                view3.setVisibility(0);
            }
            LottieAnimationView lottieAnimationView = foldCardManagerI0.F;
            if (lottieAnimationView != null) {
                lottieAnimationView.setVisibility(8);
            }
            foldCardManagerI0.f9530J = bool;
        }
    }

    @Override // X.InterfaceC1208950hSM
    public final void LJLL(String searchId, FeedStructModel lastCardStruct, boolean z) {
        CachalotCard cachalotCard;
        View view;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(lastCardStruct, "lastCardStruct");
        FoldCardManager foldCardManagerI0 = I0(searchId);
        if (foldCardManagerI0 != null) {
            InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = foldCardManagerI0.f;
            ICachalotCard iCachalotCardLJJIII = null;
            if (interfaceC891850Ys0 != null) {
                iCachalotCardLJJIII = interfaceC891850Ys0.LJJIII(lastCardStruct);
            }
            if ((iCachalotCardLJJIII instanceof CachalotCard) && (cachalotCard = (CachalotCard) iCachalotCardLJJIII) != null && (view = cachalotCard.getView()) != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = 0;
                }
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            }
            foldCardManagerI0.z = true;
            foldCardManagerI0.LJIILL();
            foldCardManagerI0.LJIJ();
        }
    }
}
