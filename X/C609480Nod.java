package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.model.ECVideoFloatManagerListener;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.window.base.common.headlive.WindowV3LiveRoomVO;
import com.bytedance.android.ec.window.base.shopping.floatlive.FloatScene;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nod, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609480Nod {
    public static final /* synthetic */ int LJIILL = 0;
    public final Function0<Boolean> LIZ;
    public boolean LIZIZ;
    public FloatScene LIZJ;
    public IECLivePlayerClient LIZLLL;
    public WindowV3LiveRoomVO LJ;
    public C609540Noj LJFF;
    public Function0<? extends IECLivePlayerClient> LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public final QLiveData<Boolean> LJIIJ;
    public final Set<InterfaceC610680NqZ> LJIIJJI;
    public final QLiveData<Boolean> LJIIL;
    public final C609500Nof LJIILIIL;
    public final List<Runnable> LJIILJJIL;

    public final void LIZJ() {
        if (LJ()) {
            LIZIZ(false);
            LJII(true);
            this.LJIIIZ = true;
        }
    }

    public final boolean LJ() {
        Boolean value = this.LJIIJ.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final boolean LJFF() {
        Boolean value = this.LJIIL.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return true;
    }

    public final void LIZ() {
        IAdapterService iAdapterService;
        if (!LJ() && Intrinsics.areEqual(((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCurrentLivePlayerMute(), Boolean.TRUE) && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
            iAdapterService.cancelMuteLiveRoom();
        }
    }

    public final void LIZIZ(final boolean z) {
        if (ECAppInfoService.INSTANCE.isSaas()) {
            return;
        }
        if (!this.LIZIZ) {
            ((ArrayList) this.LJIILJJIL).add(new Runnable() { // from class: X.0Npj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(z);
                }
            });
        } else if (LJ() || z) {
            C609910NpK.LIZ();
            this.LJIIJ.setValue(Boolean.FALSE);
        }
    }

    public final void LJI(boolean z) {
        IAdapterService iAdapterService;
        if (((LJ() && !Intrinsics.areEqual(((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCurrentLivePlayerMute(), Boolean.TRUE)) || z) && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
            iAdapterService.muteLiveRoom();
        }
    }

    public final void LJII(boolean z) {
        IECLivePlayerClient iECLivePlayerClient = this.LIZLLL;
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.mute();
        }
        this.LJIIL.setValue(Boolean.TRUE);
        if (z) {
            Iterator<InterfaceC610680NqZ> it = this.LJIIJJI.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(true);
            }
        }
    }

    public final void LJIIIZ(boolean z) {
        IECLivePlayerClient iECLivePlayerClient = this.LIZLLL;
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.unmute();
        }
        this.LJIIL.setValue(Boolean.FALSE);
        if (z) {
            Iterator<InterfaceC610680NqZ> it = this.LJIIJJI.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(false);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Nof] */
    public C609480Nod(Function0<Boolean> couldLive) {
        Intrinsics.checkNotNullParameter(couldLive, "couldLive");
        this.LIZ = couldLive;
        QLiveData<Boolean> qLiveData = new QLiveData<>();
        Boolean bool = Boolean.FALSE;
        qLiveData.setValue(bool);
        this.LJIIJ = qLiveData;
        this.LJIIJJI = new LinkedHashSet();
        QLiveData<Boolean> qLiveData2 = new QLiveData<>();
        if (Intrinsics.areEqual(((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCurrentLivePlayerMute(), bool)) {
            qLiveData2.setValue(bool);
        } else {
            qLiveData2.setValue(Boolean.TRUE);
        }
        this.LJIIL = qLiveData2;
        this.LJIILIIL = new ECVideoFloatManagerListener() { // from class: X.0Nof
            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onReturnClick() {
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onShow() {
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onClick() {
                String str;
                String str2;
                JSONObject jSONObjectLIZJ;
                Context context;
                FragmentActivity fragmentActivityFindFragmentActivity;
                String str3;
                C609840NpD.LIZ(null);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C609540Noj c609540Noj = this.LIZ.LJFF;
                if (c609540Noj != null) {
                    str = c609540Noj.LJIIIIZZ;
                } else {
                    str = null;
                }
                String str4 = "";
                if (C337620D5h.LIZJ(str)) {
                    C609540Noj c609540Noj2 = this.LIZ.LJFF;
                    if (c609540Noj2 != null && (str3 = c609540Noj2.LJIIIIZZ) != null) {
                        str4 = str3;
                    }
                    linkedHashMap.put("shop_id", str4);
                } else {
                    C609540Noj c609540Noj3 = this.LIZ.LJFF;
                    if (c609540Noj3 != null && (str2 = c609540Noj3.LJIIIZ) != null) {
                        str4 = str2;
                    }
                    linkedHashMap.put("uid", str4);
                }
                C609540Noj c609540Noj4 = this.LIZ.LJFF;
                if (c609540Noj4 != null && (context = c609540Noj4.LIZ) != null && (fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(context)) != null) {
                    jSONObjectLIZJ = C608470Nn0.LIZJ(fragmentActivityFindFragmentActivity);
                } else {
                    jSONObjectLIZJ = null;
                }
                C0DTW.LJ("live_play", null, "shop_window_ad", linkedHashMap, jSONObjectLIZJ);
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onMuteButtonClick(boolean z) {
                C609480Nod c609480Nod = this.LIZ;
                c609480Nod.LJIIIZ = z;
                Iterator<InterfaceC610680NqZ> it = c609480Nod.LJIIJJI.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(z);
                }
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onClose(boolean z) {
                Context context;
                Lifecycle.State currentState;
                IECLivePlayerClient iECLivePlayerClientInvoke;
                Lifecycle lifecycle;
                C609540Noj c609540Noj = this.LIZ.LJFF;
                if (c609540Noj != null) {
                    context = c609540Noj.LIZ;
                } else {
                    context = null;
                }
                FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(context);
                if (fragmentActivityFindFragmentActivity != null && (lifecycle = fragmentActivityFindFragmentActivity.getLifecycle()) != null) {
                    currentState = lifecycle.getCurrentState();
                } else {
                    currentState = null;
                }
                if (currentState != Lifecycle.State.RESUMED) {
                    return;
                }
                C609840NpD.LIZ(null);
                this.LIZ.LJIIJ.setValue(Boolean.FALSE);
                Function0<? extends IECLivePlayerClient> function0 = this.LIZ.LJI;
                if (function0 != null && (iECLivePlayerClientInvoke = function0.invoke()) != null) {
                    this.LIZ.LIZLLL = iECLivePlayerClientInvoke;
                    iECLivePlayerClientInvoke.resumePlay();
                }
                if (z) {
                    C609480Nod c609480Nod = this.LIZ;
                    c609480Nod.LJIIIZ = true;
                    c609480Nod.LJII(true);
                    Set<String> set = C610120Npf.LIZ;
                    FloatScene floatScene = this.LIZ.LIZJ;
                    if (floatScene != null) {
                        C610120Npf.LIZ.add(floatScene.getValue());
                        return;
                    }
                    return;
                }
                C609480Nod c609480Nod2 = this.LIZ;
                if (!c609480Nod2.LJIIIZ) {
                    c609480Nod2.LJIIIZ(true);
                } else {
                    c609480Nod2.LJII(true);
                }
                this.LIZ.getClass();
            }
        };
        this.LJIILJJIL = new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIIZZ(final X.C609480Nod r16, boolean r17, int r18) {
        /*
            Method dump skipped, instructions count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C609480Nod.LJIIIIZZ(X.0Nod, boolean, int):void");
    }

    public static void LIZLLL(C609480Nod c609480Nod, FloatScene floatScene, boolean z, WindowV3LiveRoomVO windowV3LiveRoomVO, boolean z2, C609540Noj floatLiveContext, boolean z3, Function0 function0, int i) {
        if ((i & 32) != 0) {
            z3 = false;
        }
        if ((i & 128) != 0) {
            function0 = null;
        }
        c609480Nod.getClass();
        Intrinsics.checkNotNullParameter(floatLiveContext, "floatLiveContext");
        c609480Nod.LIZJ = floatScene;
        c609480Nod.LJIIIIZZ = z;
        c609480Nod.LJ = windowV3LiveRoomVO;
        c609480Nod.LJFF = floatLiveContext;
        c609480Nod.LJI = function0;
        c609480Nod.LJII = z3;
        c609480Nod.LJIIL.setValue(Boolean.valueOf(z2));
        c609480Nod.LIZIZ = true;
        while (!((ArrayList) c609480Nod.LJIILJJIL).isEmpty()) {
            ((Runnable) ((ArrayList) c609480Nod.LJIILJJIL).remove(0)).run();
        }
    }
}
