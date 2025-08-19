package com.bytedance.android.livesdk.interactivity.comment.newinput.provider;

import X.AbstractC1581920r9v;
import X.AbstractC1582200rAN;
import X.C1575360qzL;
import X.C1575450qzU;
import X.C1576050r0S;
import X.C1581730r9c;
import X.C1582030rA6;
import X.C1582040rA7;
import X.C1610470rty;
import X.C1635900sYz;
import X.C1963307fo;
import X.C274780Aj3;
import X.C289910BHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1581720r9b;
import X.InterfaceC1582060rA9;
import X.InterfaceC1582320rAZ;
import X.InterfaceC1582650rB6;
import X.InterfaceC1584170rDY;
import X.InterfaceC1591810rPs;
import X.InterfaceC1635730sYi;
import Y.AConsumerS119S0100000_32;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.privilege.model.danmu.DanmakuTabList;
import com.bytedance.android.live.profit.privilege.model.danmu.ITabItem;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputPanelSectionContainer;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputSectionType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DanmakuSectionProvider implements InterfaceC1582650rB6<C1582030rA6, InterfaceC1582320rAZ> {
    public AbstractC1582200rAN LIZIZ;
    public C1582030rA6 LIZJ;
    public View LJ;
    public float LJIIIZ;
    public ManyAnimator.Controller LJIIJ;
    public ManyAnimator.Controller LJIIJJI;
    public final InputSectionType LIZ = InputSectionType.DANMAKU;
    public final CompositeDisposable LIZLLL = new CompositeDisposable();
    public final InterfaceC1635730sYi LJFF = C1635900sYz.LJIIIIZZ();
    public final CopyOnWriteArrayList<InterfaceC1582060rA9> LJI = new CopyOnWriteArrayList<>();
    public final C1582040rA7 LJII = new C1582040rA7(this);
    public final float LJIIIIZZ = UtilityKotlinExtentionsKt.LJIIIZ(49);

    @Override // X.InterfaceC1582650rB6
    public final void LIZ() {
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJFF() {
    }

    @Override // X.InterfaceC1582650rB6
    public final InputSectionType LIZIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1582650rB6
    public final AbstractC1581920r9v LIZJ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1582650rB6
    public final void LIZLLL() {
        this.LIZLLL.clear();
        ManyAnimator.Controller controller = this.LJIIJ;
        if (controller != null) {
            controller.LIZ();
        }
        ManyAnimator.Controller controller2 = this.LJIIJJI;
        if (controller2 != null) {
            controller2.LIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032 A[PHI: r2
      0x0032: PHI (r2v2 int) = (r2v0 int), (r2v3 int) binds: [B:20:0x0046, B:14:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LJIIIZ() {
        /*
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            r1 = 0
            if (r0 == 0) goto L45
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto L45
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r0.getCurrentUser()
            if (r1 == 0) goto L45
            com.bytedance.android.live.api.IBaseUseHonor r0 = r1.getUserHonor()
            if (r0 == 0) goto L45
            com.bytedance.android.live.api.IBaseUseHonor r0 = r1.getUserHonor()
            if (r0 == 0) goto L43
            int r2 = r0.getLevel()
        L2c:
            java.lang.String r1 = r1.getIdString()
            if (r1 != 0) goto L34
        L32:
            java.lang.String r1 = "0"
        L34:
            java.lang.String r0 = "user_id"
            r3.put(r0, r1)
            java.lang.String r1 = "privilege_level"
            java.lang.String r0 = java.lang.String.valueOf(r2)
            r3.put(r1, r0)
            return r3
        L43:
            r2 = 0
            goto L2c
        L45:
            r2 = -1
            if (r1 == 0) goto L32
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider.LJIIIZ():java.util.Map");
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJ() {
        FrameLayout frameLayout;
        AbstractC1582200rAN abstractC1582200rAN = this.LIZIZ;
        if (abstractC1582200rAN == null) {
            return;
        }
        if (abstractC1582200rAN.LJJLI()) {
            View view = this.LJ;
            if (view != null) {
                LayoutParamExtensionsKt.LJIIJ(view, (int) this.LJIIIIZZ);
            }
        } else {
            int iLJJJIL = InputPanelSectionContainer.f6609m;
            if (abstractC1582200rAN.LJJJIL() != 0) {
                iLJJJIL = abstractC1582200rAN.LJJJIL();
            }
            View view2 = this.LJ;
            if (view2 != null) {
                LayoutParamExtensionsKt.LJIIJ(view2, iLJJJIL);
            }
        }
        LJIIJ(abstractC1582200rAN);
        C1582030rA6 c1582030rA6 = this.LIZJ;
        if (c1582030rA6 != null && (frameLayout = c1582030rA6.h) != null) {
            ManyAnimator.Controller controller = this.LJIIJ;
            if (controller != null) {
                controller.LIZ();
            }
            ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(frameLayout, this, 203);
            ManyAnimator.Companion.getClass();
            ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS505S0200000_32, C1610470rty.LIZ());
            controllerLIZIZ.LIZ.start();
            this.LJIIJ = controllerLIZIZ;
        }
    }

    public static void LJIIJ(AbstractC1582200rAN abstractC1582200rAN) {
        String str;
        Map<String, String> mapLJIIIZ = LJIIIZ();
        if (abstractC1582200rAN.LJJLI()) {
            str = "portrait";
        } else {
            str = "landscape";
        }
        ((HashMap) mapLJIIIZ).put("screen_layout", str);
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.buildVsRoomLog(null, mapLJIIIZ);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_danmu_tab_show", mapLJIIIZ, C274780Aj3.class, IRoom.class);
    }

    public final void LJIIIIZZ(Function0<Unit> doOnEnd) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(doOnEnd, "doOnEnd");
        C1582030rA6 c1582030rA6 = this.LIZJ;
        if (c1582030rA6 != null && (frameLayout = c1582030rA6.h) != null) {
            ManyAnimator.Controller controller = this.LJIIJJI;
            if (controller != null) {
                controller.LIZ();
            }
            ALambdaS255S0300000_32 aLambdaS255S0300000_32 = new ALambdaS255S0300000_32(frameLayout, (FrameLayout) this, (DanmakuSectionProvider) doOnEnd, (Function0<Unit>) 29);
            ManyAnimator.Companion.getClass();
            ManyAnimator.Controller controllerLIZIZ = C1963307fo.LIZIZ(aLambdaS255S0300000_32, C1610470rty.LIZ());
            controllerLIZIZ.LIZ.start();
            this.LJIIJJI = controllerLIZIZ;
        }
    }

    @Override // X.InterfaceC1582650rB6
    public final void LJI(boolean z) {
        C1575450qzU c1575450qzULJJJI;
        C1575360qzL c1575360qzL;
        int iLJJJIL = 0;
        if (!z) {
            AbstractC1582200rAN abstractC1582200rAN = this.LIZIZ;
            if (abstractC1582200rAN != null && (c1575450qzULJJJI = abstractC1582200rAN.LJJJI()) != null && (c1575360qzL = c1575450qzULJJJI.LJI) != null) {
                c1575360qzL.LIZIZ = false;
                return;
            }
            return;
        }
        AbstractC1582200rAN abstractC1582200rAN2 = this.LIZIZ;
        if (abstractC1582200rAN2 != null && abstractC1582200rAN2.LJJLI()) {
            View view = this.LJ;
            if (view != null) {
                LayoutParamExtensionsKt.LJIIJ(view, (int) this.LJIIIIZZ);
            }
        } else {
            View view2 = this.LJ;
            if (view2 != null) {
                AbstractC1582200rAN abstractC1582200rAN3 = this.LIZIZ;
                if (abstractC1582200rAN3 != null && abstractC1582200rAN3.LJJJIL() == 0) {
                    iLJJJIL = InputPanelSectionContainer.f6609m;
                } else {
                    AbstractC1582200rAN abstractC1582200rAN4 = this.LIZIZ;
                    if (abstractC1582200rAN4 != null) {
                        iLJJJIL = abstractC1582200rAN4.LJJJIL();
                    }
                }
                LayoutParamExtensionsKt.LJIIJ(view2, iLJJJIL);
            }
        }
        AbstractC1582200rAN abstractC1582200rAN5 = this.LIZIZ;
        if (abstractC1582200rAN5 == null) {
            return;
        }
        LJIIJ(abstractC1582200rAN5);
    }

    public static void LJIIJJI(ITabItem iTabItem) {
        String idString;
        long id;
        String jSONString;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        IBaseUser currentUser;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
            idString = currentUser.getIdString();
        } else {
            idString = null;
        }
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (room = roomDataContext.getRoom()) != null && (value = room.getValue()) != null) {
            id = value.getId();
        } else {
            id = -1;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(idString);
        sb.append(id);
        String strRelease = StringBuilderCache.release(sb);
        PluginProperty<Map<String, String>> pluginProperty = InterfaceC1584170rDY.LJII;
        Map<String, String> mapLIZ = pluginProperty.LIZ();
        if (mapLIZ == null) {
            mapLIZ = new HashMap<>();
        }
        String str = new SimpleDateFormat("yyyyMMdd").format(new Date(System.currentTimeMillis()));
        if (iTabItem != null) {
            Intrinsics.checkNotNull(str);
            jSONString = JsonUtil.toJSONString(new C1576050r0S(iTabItem, str, 2));
        } else {
            jSONString = "";
        }
        mapLIZ.put(strRelease, jSONString);
        C289910BHu.LJ(pluginProperty, mapLIZ);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider$DanmakuSectionController$init$1] */
    @Override // X.InterfaceC1582650rB6
    public final View LJII(AbstractC1582200rAN panelBridge) {
        int i;
        boolean z;
        InterfaceC1162204Zt<? extends DanmakuTabList> interfaceC1162204ZtIu;
        DanmakuTabList value;
        List<ITabItem> list;
        C1581730r9c c1581730r9c;
        ITabItem iTabItem;
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        FragmentActivity fragmentActivityLJJIJIIJIL = panelBridge.LJJIJIIJIL();
        final FragmentActivity fragmentActivityLJJIJIIJIL2 = null;
        if (fragmentActivityLJJIJIIJIL == null) {
            return null;
        }
        this.LIZIZ = panelBridge;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(fragmentActivityLJJIJIIJIL);
        if (!panelBridge.LJJLI()) {
            i = R.layout.__res_0x7f0d425e;
        } else {
            i = R.layout.__res_0x7f0d425d;
        }
        View viewInflate = layoutInflaterFrom.inflate(i, (ViewGroup) null);
        this.LJ = viewInflate;
        Intrinsics.checkNotNull(viewInflate);
        final C1582030rA6 c1582030rA6 = new C1582030rA6(this, viewInflate, panelBridge);
        c1582030rA6.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1582030rA6.a, R.id.wx5);
        final DanmakuSectionProvider danmakuSectionProvider = c1582030rA6.i;
        ?? r4 = new InterfaceC1581720r9b() { // from class: com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider$DanmakuSectionController$init$1
            @Override // X.InterfaceC1581720r9b
            public final void LIZ(ITabItem tabItem) {
                Intrinsics.checkNotNullParameter(tabItem, "tabItem");
                C1581730r9c c1581730r9c2 = c1582030rA6.d;
                if (c1581730r9c2 != null) {
                    c1581730r9c2.notifyDataSetChanged();
                }
                CompositeDisposable compositeDisposable = danmakuSectionProvider.LIZLLL;
                Observable<Long> observableTimer = Observable.timer(150L, TimeUnit.MILLISECONDS);
                Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                compositeDisposable.add(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(danmakuSectionProvider, tabItem, CameraPositionSearchWaitTime.DEFAULT), 309)));
            }
        };
        boolean z2 = c1582030rA6.e;
        C1575360qzL c1575360qzL = c1582030rA6.g;
        if (c1575360qzL != null && c1575360qzL.LIZ) {
            z = true;
        } else {
            z = false;
        }
        c1582030rA6.d = new C1581730r9c(r4, z2, z);
        InterfaceC1635730sYi interfaceC1635730sYi = c1582030rA6.i.LJFF;
        if (interfaceC1635730sYi != null && (interfaceC1162204ZtIu = interfaceC1635730sYi.iu()) != null && (value = interfaceC1162204ZtIu.getValue()) != null && (list = value.getList()) != null && (!list.isEmpty()) && (c1581730r9c = c1582030rA6.d) != null) {
            c1581730r9c.LLLLL(c1582030rA6.i.LJFF.iu().getValue());
            C1575360qzL c1575360qzL2 = c1582030rA6.g;
            if (c1575360qzL2 != null) {
                iTabItem = c1575360qzL2.LIZJ;
            } else {
                iTabItem = null;
            }
            c1581730r9c.LLLLIL(iTabItem);
        }
        RecyclerView recyclerView = c1582030rA6.c;
        if (recyclerView != null) {
            AbstractC1582200rAN abstractC1582200rAN = c1582030rA6.i.LIZIZ;
            if (abstractC1582200rAN != null) {
                fragmentActivityLJJIJIIJIL2 = abstractC1582200rAN.LJJIJIIJIL();
            }
            recyclerView.setLayoutManager(new LinearLayoutManager(fragmentActivityLJJIJIIJIL2) { // from class: com.bytedance.android.livesdk.interactivity.comment.newinput.provider.DanmakuSectionProvider$DanmakuSectionController$init$3$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final boolean canScrollHorizontally() {
                    return true;
                }
            });
            recyclerView.setAdapter(c1582030rA6.d);
            recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0rCp
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int itemCount = state.getItemCount() - 1;
                    float f = 12.0f;
                    if (parent.getChildAdapterPosition(view) == 0) {
                        if (!c1582030rA6.e) {
                            f = 68.0f;
                        }
                        outRect.left = C1621630sBy.LIZJ(f);
                    } else if (parent.getChildAdapterPosition(view) == itemCount) {
                        outRect.left = C1621630sBy.LIZJ(10.0f);
                        outRect.right = C1621630sBy.LIZJ(12.0f);
                    } else {
                        outRect.left = C1621630sBy.LIZJ(10.0f);
                    }
                }
            });
        }
        DanmakuSectionProvider danmakuSectionProvider2 = c1582030rA6.i;
        AbstractC1582200rAN abstractC1582200rAN2 = danmakuSectionProvider2.LIZIZ;
        InterfaceC1635730sYi interfaceC1635730sYi2 = danmakuSectionProvider2.LJFF;
        if (interfaceC1635730sYi2 != null) {
            danmakuSectionProvider2.LIZLLL.add(interfaceC1635730sYi2.iu().onValueChanged().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(abstractC1582200rAN2, c1582030rA6, 201), 309)));
        }
        this.LIZJ = c1582030rA6;
        return viewInflate;
    }
}
