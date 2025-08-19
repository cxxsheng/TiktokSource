package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.business;

import X.AbstractC1462460o3F;
import X.AbstractC1462930o40;
import X.C06RT;
import X.C078V;
import X.C078W;
import X.C079D;
import X.C1461020o0v;
import X.C1462070o2c;
import X.C1462100o2f;
import X.C1462380o37;
import X.C1462430o3C;
import X.C1462440o3D;
import X.C1462500o3J;
import X.C1462550o3O;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1566205xx;
import X.C1654106Sy;
import X.C1673506aA;
import X.C2359291HGy;
import X.InterfaceC1425010n4q;
import X.InterfaceC1462480o3H;
import X.InterfaceC1462520o3L;
import X.InterfaceC1485280oe3;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.opengame.utils.KtExtensionKt;
import com.bytedance.android.live.broadcastgame.openplatform.behavior.OpenPlatformFeatureIconBehavior;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.base.OpenFeatureIconCallbackFrom;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.LiveOpenFeaturePanelViewModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveOpenFeatureIconBehaviorController extends AbstractC1462930o40<LiveOpenFeaturePanelViewModel> {
    public final LiveOpenFeaturePanelViewModel LIZIZ;
    public final C06RT LIZJ;
    public final C1462440o3D LIZLLL;
    public final Lazy LJ;

    @Override // X.InterfaceC1463240o4V
    public final void onDestroy() {
        C1462440o3D c1462440o3D = this.LIZLLL;
        if (c1462440o3D != null) {
            ((LinkedHashMap) c1462440o3D.LIZIZ).clear();
        }
        AbstractC1462460o3F abstractC1462460o3F = (AbstractC1462460o3F) this.LJ.getValue();
        for (Map.Entry entry : ((LinkedHashMap) abstractC1462460o3F.LIZ).entrySet()) {
            ExtendedToolbarButton icon = (ExtendedToolbarButton) ((Pair) entry.getValue()).getFirst();
            C078W behavior = (C078W) ((Pair) entry.getValue()).getSecond();
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(behavior, "behavior");
            C1673506aA.LIZJ().LJJIIJZLJL(icon, behavior);
        }
        ((LinkedHashMap) abstractC1462460o3F.LIZ).clear();
    }

    public LiveOpenFeatureIconBehaviorController(LiveOpenFeaturePanelViewModel viewModel) {
        Function2<InteractEntranceCell, C1462380o37, C078W> function2LIZLLL;
        Context contextLIZIZ;
        InterfaceC1462480o3H interfaceC1462480o3H;
        DataCenter dataCenterLIZ;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZIZ = viewModel;
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        Intrinsics.checkNotNull(c06rtLIZJ, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarManager");
        this.LIZJ = c06rtLIZJ;
        InterfaceC1462480o3H interfaceC1462480o3H2 = viewModel.B;
        if (interfaceC1462480o3H2 != null && (function2LIZLLL = interfaceC1462480o3H2.LIZLLL()) != null) {
            C1462440o3D c1462440o3D = new C1462440o3D(function2LIZLLL);
            InterfaceC1462480o3H interfaceC1462480o3H3 = viewModel.B;
            if (interfaceC1462480o3H3 != null && (contextLIZIZ = interfaceC1462480o3H3.LIZIZ()) != null && (interfaceC1462480o3H = viewModel.B) != null && (dataCenterLIZ = interfaceC1462480o3H.LIZ()) != null) {
                c1462440o3D.LIZJ = new C1462380o37(contextLIZIZ, dataCenterLIZ, c06rtLIZJ);
            }
            this.LIZLLL = c1462440o3D;
        }
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 424));
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0080  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI(com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell r10) {
        /*
            X.0o6B r0 = r10.LJ()
            r9 = 0
            if (r0 == 0) goto Le5
            X.0o2w r0 = r0.LJFF()
        Lb:
            r7 = -1
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            if (r0 == 0) goto L44
            long r3 = X.AbstractC1462930o40.LIZLLL()
            X.0o6B r0 = r10.LJ()
            if (r0 == 0) goto Lde
            X.0o2w r0 = r0.LJFF()
            if (r0 == 0) goto Lde
            long r1 = r0.LIZJ()
        L28:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L44
            long r3 = X.AbstractC1462930o40.LIZLLL()
            X.0o6B r0 = r10.LJ()
            if (r0 == 0) goto Lda
            X.0o2w r0 = r0.LJFF()
            if (r0 == 0) goto Lda
            long r1 = r0.LIZ()
        L40:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lcf
        L44:
            X.0o6B r0 = r10.LJ()
            if (r0 == 0) goto L80
            X.0o2x r0 = r0.LJ()
            if (r0 == 0) goto L80
            long r3 = X.AbstractC1462930o40.LIZLLL()
            X.0o6B r0 = r10.LJ()
            if (r0 == 0) goto Ld4
            X.0o2x r0 = r0.LJ()
            if (r0 == 0) goto Ld4
            long r1 = r0.LIZIZ()
        L64:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L80
            long r3 = X.AbstractC1462930o40.LIZLLL()
            X.0o6B r0 = r10.LJ()
            if (r0 == 0) goto Ld1
            X.0o2x r0 = r0.LJ()
            if (r0 == 0) goto Ld1
            long r1 = r0.LIZ()
        L7c:
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto Lcf
        L80:
            X.0o6B r0 = r10.LJ()
            if (r0 == 0) goto L8a
            X.0o2y r9 = r0.LJJ()
        L8a:
            r3 = 0
            if (r9 == 0) goto Ld0
            X.0o6B r0 = r10.LJ()
            if (r0 == 0) goto Ld0
            X.0o2y r0 = r0.LJJ()
            if (r0 == 0) goto Ld0
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto Ld0
            long r1 = X.AbstractC1462930o40.LIZLLL()
            X.0o6B r0 = r10.LJ()
            if (r0 == 0) goto Lb3
            X.0o2y r0 = r0.LJJ()
            if (r0 == 0) goto Lb3
            long r5 = r0.LIZIZ()
        Lb3:
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto Ld0
            long r1 = X.AbstractC1462930o40.LIZLLL()
            X.0o6B r0 = r10.LJ()
            if (r0 == 0) goto Lcb
            X.0o2y r0 = r0.LJJ()
            if (r0 == 0) goto Lcb
            long r7 = r0.LIZ()
        Lcb:
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 >= 0) goto Ld0
        Lcf:
            r3 = 1
        Ld0:
            return r3
        Ld1:
            r1 = -1
            goto L7c
        Ld4:
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L64
        Lda:
            r1 = -1
            goto L40
        Lde:
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            goto L28
        Le5:
            r0 = r9
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.openplatform.feature_panel.business.LiveOpenFeatureIconBehaviorController.LJI(com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell):boolean");
    }

    @Override // X.InterfaceC1462830o3q
    public final void LIZJ(View view, C1462500o3J icon, int i) {
        String strOptString;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(icon, "icon");
        C06RT c06rtLIZJ = C1673506aA.LIZJ();
        if ((c06rtLIZJ instanceof C078V) && c06rtLIZJ != null) {
            Map<ExtendedToolbarButton, View> map = c06rtLIZJ.LIZJ;
            Intrinsics.checkNotNullExpressionValue(map, "getViewMap(...)");
            ((HashMap) map).put(icon, view);
            c06rtLIZJ.LJJII(view, icon);
            if (icon.u.a == InteractID.OpenMicroApp.getValue()) {
                String str = icon.u.g;
                if (str == null || !(!StringsKt__StringsKt.isBlank(str)) || (strOptString = new JSONObject(str).optString(Constants.APP_ID)) == null) {
                    strOptString = "";
                }
                InteractEntranceCell interactEntranceCell = icon.u;
                C1462070o2c.LJI(strOptString, C1462070o2c.LJIIJJI(interactEntranceCell.e, interactEntranceCell.f5711t, false), true, Integer.valueOf(i), icon.u.getRecommendReason());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1462930o40
    public final C1462500o3J LJFF(InteractEntranceCell data, boolean z, int i) {
        Intrinsics.checkNotNullParameter(data, "data");
        AbstractC1462460o3F abstractC1462460o3F = (AbstractC1462460o3F) this.LJ.getValue();
        abstractC1462460o3F.getClass();
        final String strLJI = data.LJI();
        final long j = data.e;
        Object obj = new Object(strLJI, j) { // from class: X.0o3G
            public final String LIZ;
            public final long LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
            }

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (obj2 instanceof C1462470o3G) {
                    return CheckNpe.checkEqual(((C1462470o3G) obj2).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("NetworkIconToolbarLoader$Key:%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(strLJI, "uniqueId");
                this.LIZ = strLJI;
                this.LIZIZ = j;
            }
        };
        if (abstractC1462460o3F.LIZ.containsKey(obj)) {
            abstractC1462460o3F.LIZJ(data);
            Object obj2 = ((LinkedHashMap) abstractC1462460o3F.LIZ).get(obj);
            Intrinsics.checkNotNull(obj2);
            return abstractC1462460o3F.LIZLLL(data, (ExtendedToolbarButton.NetworkIcon) ((Pair) obj2).getFirst());
        }
        C1462500o3J icon = abstractC1462460o3F.LIZ(data);
        C078W c078wLIZIZ = abstractC1462460o3F.LIZIZ(data);
        if (c078wLIZIZ == null) {
            return icon;
        }
        Intrinsics.checkNotNullParameter(icon, "icon");
        C1673506aA.LIZJ().LIZIZ(icon, c078wLIZIZ);
        abstractC1462460o3F.LIZ.put(obj, new Pair(icon, c078wLIZIZ));
        return icon;
    }

    @Override // X.AbstractC1462930o40
    public final void LJ(View view, C1462500o3J icon, int i, C1462100o2f c1462100o2f) throws JSONException {
        String value;
        int iLJI;
        IInteractService iInteractService;
        InterfaceC1462520o3L linkMicGameLogUtils;
        String strLIZIZ;
        String strLJIILLIIL;
        InteractEntranceCell interactEntranceCell;
        String strLIZIZ2;
        String currentUserIdStr;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        OpenFeatureIconCallbackFrom openFeatureIconCallbackFrom;
        OpenPlatformFeatureIconBehavior openPlatformFeatureIconBehavior;
        InterfaceC1425010n4q interfaceC1425010n4q;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(icon, "icon");
        C079D.LIZIZ(icon.LJFF());
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (icon.k && !C079D.LIZ(icon.LJFF())) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i2);
        }
        if (this.LIZJ.LJIJ(icon)) {
            String strLJIILJJIL = this.LIZJ.LJIILJJIL(icon);
            if (!TextUtils.isEmpty(strLJIILJJIL)) {
                ToastUtil.centerToast(strLJIILJJIL);
                return;
            }
            return;
        }
        String strLJII = icon.LJII();
        if (strLJII != null) {
            ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).getBroadcastDotManager().LJ(strLJII);
        }
        C078W c078wLJIIL = this.LIZJ.LJIIL(icon);
        String strLJ = null;
        if ((c078wLJIIL instanceof InterfaceC1425010n4q) && (interfaceC1425010n4q = (InterfaceC1425010n4q) c078wLJIIL) != null) {
            interfaceC1425010n4q.m7(icon.u.LJII());
        }
        boolean z = c078wLJIIL instanceof OpenPlatformFeatureIconBehavior;
        if (z) {
            OpenPlatformFeatureIconBehavior openPlatformFeatureIconBehavior2 = (OpenPlatformFeatureIconBehavior) c078wLJIIL;
            if (openPlatformFeatureIconBehavior2 != null) {
                String recommendReason = icon.u.getRecommendReason();
                Integer numValueOf = Integer.valueOf(i);
                openPlatformFeatureIconBehavior2.d = recommendReason;
                openPlatformFeatureIconBehavior2.e = numValueOf;
            }
            if (z && (openPlatformFeatureIconBehavior = (OpenPlatformFeatureIconBehavior) c078wLJIIL) != null) {
                openPlatformFeatureIconBehavior.g = c1462100o2f;
            }
        }
        if (c078wLJIIL != null) {
            C1463530o4y c1463530o4yLJII = icon.u.LJII();
            if (c1462100o2f != null && (openFeatureIconCallbackFrom = c1462100o2f.LIZ) != null) {
                value = openFeatureIconCallbackFrom.getValue();
            } else {
                value = null;
            }
            C1462550o3O.LIZ(c1463530o4yLJII, value);
            C1463530o4y item = icon.u.LJII();
            Intrinsics.checkNotNullParameter(item, "item");
            int i3 = item.a;
            String str = "";
            if (i3 == InteractID.Adventure.getValue()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C1462430o3C.LIZIZ(linkedHashMap);
                linkedHashMap.put("request_page", "interact_panel");
                IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
                if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                    currentUserIdStr = "0";
                }
                linkedHashMap.put("user_id", currentUserIdStr);
                linkedHashMap.put("user_type", "anchor");
                C2359291HGy.LIZLLL().sendLog("livesdk_room_meetgame_icon_click", linkedHashMap, Room.class);
            } else if (i3 == InteractID.SonicMiniGame.getValue()) {
                C1464280o6B c1464280o6BLIZ = item.LIZ();
                if (c1464280o6BLIZ != null) {
                    iLJI = c1464280o6BLIZ.LJI();
                } else {
                    iLJI = 0;
                }
                if (C1462430o3C.LIZ(iLJI) && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameLogUtils = iInteractService.getLinkMicGameLogUtils()) != null) {
                    C1464280o6B c1464280o6BLIZ2 = item.LIZ();
                    if (c1464280o6BLIZ2 == null || (strLIZIZ = c1464280o6BLIZ2.LIZIZ()) == null) {
                        strLIZIZ = "";
                    }
                    C1464280o6B c1464280o6BLIZ3 = item.LIZ();
                    if (c1464280o6BLIZ3 == null || (strLJIILLIIL = c1464280o6BLIZ3.LJIILLIIL()) == null) {
                        strLJIILLIIL = "";
                    }
                    linkMicGameLogUtils.LIZ(strLIZIZ, strLJIILLIIL, C1462070o2c.LJIIJJI(item.e, item.j, false));
                }
            }
            if (c078wLJIIL instanceof OpenPlatformFeatureIconBehavior) {
                String str2 = icon.A;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                ((OpenPlatformFeatureIconBehavior) c078wLJIIL).f = str2;
            }
            c078wLJIIL.onClick(view);
            if (C1654106Sy.LIZ.getValue().booleanValue() && (interactEntranceCell = icon.u) != null) {
                C1464280o6B c1464280o6BLJ = interactEntranceCell.LJ();
                if (c1464280o6BLJ != null && (strLIZIZ2 = c1464280o6BLJ.LIZIZ()) != null) {
                    str = strLIZIZ2;
                }
                InteractEntranceCell interactEntranceCell2 = icon.u;
                String str3 = interactEntranceCell2.b;
                C1461020o0v c1461020o0v = InteractID.Companion;
                int i4 = interactEntranceCell2.a;
                c1461020o0v.getClass();
                InteractID interactIDLIZIZ = C1461020o0v.LIZIZ(i4);
                InteractEntranceCell interactEntranceCell3 = icon.u;
                C1462070o2c.LIZLLL(true, str, str3, interactIDLIZIZ, interactEntranceCell3.e, interactEntranceCell3.f5711t, interactEntranceCell3.getRecommendReason(), Integer.valueOf(i), icon.A, null, 0);
            }
            C1461020o0v c1461020o0v2 = InteractID.Companion;
            int interactId = icon.getInteractId();
            c1461020o0v2.getClass();
            InteractID interactIDLIZIZ2 = C1461020o0v.LIZIZ(interactId);
            Intrinsics.checkNotNullParameter(interactIDLIZIZ2, "<this>");
            if (!SetsKt__SetsKt.setOf((Object[]) new InteractID[]{InteractID.EffectGame, InteractID.DrawSth, InteractID.OpenGame, InteractID.OpenMicroApp, InteractID.SonicMiniGame, InteractID.InteractLoki, InteractID.InteractGamePlus, InteractID.InteractMiniApp, InteractID.OpenMicroGame}).contains(interactIDLIZIZ2)) {
                this.LIZIZ.i.setValue(Boolean.TRUE);
                return;
            }
            C1463530o4y currentPlayingGame = ((IInteractGameService) ServiceManager.LJIIJ(IInteractGameService.class)).getCurrentPlayingGame();
            if (currentPlayingGame != null) {
                strLJ = currentPlayingGame.LJ();
            }
            if (Intrinsics.areEqual(strLJ, icon.l)) {
                this.LIZIZ.i.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        KtExtensionKt.LIZJ("behavior 为 null，无法点击");
    }
}
