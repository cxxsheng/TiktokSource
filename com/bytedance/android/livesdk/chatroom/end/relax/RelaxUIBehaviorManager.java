package com.bytedance.android.livesdk.chatroom.end.relax;

import X.AbstractC922680a0d;
import X.C0ZP4;
import X.C620150ODy;
import X.C903530ZPw;
import X.C923160a1P;
import X.C943660aYT;
import X.InterfaceC943840aYl;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdk.chatroom.end.relax.DynamicComp;
import com.bytedance.android.livesdk.chatroom.end.relax.DynamicCompShadowNode;
import com.bytedance.android.livesdk.chatroom.end.relax.TabLiveGuide;
import com.bytedance.android.livesdk.chatroom.end.relax.TabLiveGuideShadowNode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.ies.xelement.live.ILynxLiveLight;
import com.bytedance.ies.xelement.live.ILynxLiveLightExitRoomListener;
import com.bytedance.ies.xelement.live.ILynxLiveLightPlayer;
import com.lynx.animax.UIAnimaX;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.BehaviorBundle;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.XElementBehavior;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.ui.image.LynxImage;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes16.dex */
public final class RelaxUIBehaviorManager implements BehaviorBundle {
    public final List<Behavior> LIZ;

    @Override // com.lynx.tasm.behavior.BehaviorBundle
    public final List<Behavior> create() {
        List<Behavior> list = this.LIZ;
        List<Behavior> listCreate = LynxImage.imageBehaviorBundle().create();
        Intrinsics.checkNotNullExpressionValue(listCreate, "create(...)");
        ((ArrayList) list).addAll(listCreate);
        List<Behavior> list2 = this.LIZ;
        List<Behavior> listCreate2 = new XElementBehavior().create();
        Intrinsics.checkNotNullExpressionValue(listCreate2, "create(...)");
        ((ArrayList) list2).addAll(listCreate2);
        ((ArrayList) this.LIZ).add(new Behavior() { // from class: X.0aem
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new UIAnimaX(context);
            }
        });
        ((ArrayList) this.LIZ).add(new Behavior() { // from class: X.0aec
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new TabLiveGuideShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new TabLiveGuide(context);
            }
        });
        ((ArrayList) this.LIZ).add(new Behavior() { // from class: X.0ae7
            @Override // com.lynx.tasm.behavior.Behavior
            public final ShadowNode createShadowNode() {
                return new DynamicCompShadowNode();
            }

            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new DynamicComp(context);
            }
        });
        ((ArrayList) this.LIZ).add(new Behavior() { // from class: com.bytedance.android.livesdk.chatroom.end.relax.RelaxUIBehaviorManager.create.4
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI<?> createUI(final LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                LynxLiveLightRadius lynxLiveLightRadius = new LynxLiveLightRadius(context);
                lynxLiveLightRadius.setMILynxLiveLight(new ILynxLiveLight() { // from class: com.bytedance.android.livesdk.chatroom.end.relax.RelaxUIBehaviorManager$create$4$createUI$1$1
                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final ILynxLiveLightPlayer customPlayer() {
                        return null;
                    }

                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final boolean isShared(InterfaceC943840aYl interfaceC943840aYl) {
                        ILivePlayerClient iLivePlayerClientLIZLLL;
                        C903530ZPw c903530ZPwContext;
                        if (interfaceC943840aYl == null || (iLivePlayerClientLIZLLL = interfaceC943840aYl.LIZLLL()) == null || (c903530ZPwContext = iLivePlayerClientLIZLLL.context()) == null || !c903530ZPwContext.LIZ()) {
                            return false;
                        }
                        return true;
                    }

                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final void resumePlay(InterfaceC943840aYl player) {
                        C903530ZPw c903530ZPwContext;
                        IRenderView renderView;
                        Intrinsics.checkNotNullParameter(player, "player");
                        ILivePlayerClient iLivePlayerClientLIZLLL = player.LIZLLL();
                        if (iLivePlayerClientLIZLLL != null && (c903530ZPwContext = iLivePlayerClientLIZLLL.context()) != null && c903530ZPwContext.LIZ()) {
                            player.LJIIIIZZ(null);
                            ILivePlayerClient iLivePlayerClientLIZLLL2 = player.LIZLLL();
                            if (iLivePlayerClientLIZLLL2 != null && (renderView = iLivePlayerClientLIZLLL2.getRenderView()) != null) {
                                renderView.setVisibility(0);
                            }
                        }
                    }

                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final void addSceneObserve(InterfaceC943840aYl player, Observer<C0ZP4> observer) {
                        IRoomEventHub eventHub;
                        MutableLiveData<C0ZP4> sceneChange;
                        Intrinsics.checkNotNullParameter(player, "player");
                        Intrinsics.checkNotNullParameter(observer, "observer");
                        ILivePlayerClient iLivePlayerClientLIZLLL = player.LIZLLL();
                        if (iLivePlayerClientLIZLLL != null && (eventHub = iLivePlayerClientLIZLLL.getEventHub()) != null && (sceneChange = eventHub.getSceneChange()) != null) {
                            sceneChange.observeForever(observer);
                        }
                    }

                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final void removeSceneObserve(InterfaceC943840aYl player, Observer<C0ZP4> observer) {
                        IRoomEventHub eventHub;
                        MutableLiveData<C0ZP4> sceneChange;
                        Intrinsics.checkNotNullParameter(player, "player");
                        Intrinsics.checkNotNullParameter(observer, "observer");
                        ILivePlayerClient iLivePlayerClientLIZLLL = player.LIZLLL();
                        if (iLivePlayerClientLIZLLL != null && (eventHub = iLivePlayerClientLIZLLL.getEventHub()) != null && (sceneChange = eventHub.getSceneChange()) != null) {
                            sceneChange.removeObserver(observer);
                        }
                    }

                    @Override // com.bytedance.ies.xelement.live.ILynxLiveLight
                    public final void xLiveEnterRoom(HashMap<String, Object> params, Object obj, ILynxLiveLightExitRoomListener iLynxLiveLightExitRoomListener) throws NumberFormatException {
                        String str;
                        String jSONString;
                        long j;
                        Intrinsics.checkNotNullParameter(params, "params");
                        Object obj2 = params.get("raw_live");
                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                        String str2 = (String) obj2;
                        Object obj3 = params.get("room_id");
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.String");
                        String str3 = (String) obj3;
                        Object obj4 = params.get("enter_from_merge");
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.String");
                        String str4 = (String) obj4;
                        Object obj5 = params.get("enter_method");
                        Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.String");
                        String str5 = (String) obj5;
                        String str6 = (String) params.get("camera_id");
                        String str7 = (String) params.get("match_id");
                        Object obj6 = params.get("btm");
                        Map<String, ? extends Object> map = null;
                        if (obj6 instanceof String) {
                            str = (String) obj6;
                        } else {
                            str = null;
                        }
                        String str8 = (String) params.get("exit_biz_tag");
                        if (!TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str8)) {
                            jSONString = FormatExtensionKtKt.toJSONString(MapsKt__MapsKt.mapOf(TuplesKt.to("enable_exit_room_share_player", Boolean.TRUE), TuplesKt.to("transparent_biz_tag", str8)));
                        } else {
                            jSONString = "";
                        }
                        Room room = new Room();
                        room.setId(Long.parseLong(str3));
                        Context context2 = context.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        C923160a1P c923160a1P = new C923160a1P(context2, room);
                        AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                        abstractC922680a0d.LJ = str4;
                        abstractC922680a0d.LJFF = str5;
                        Bundle bundle = new Bundle();
                        bundle.putString("live.intent.extra.ENTER_TYPE", "click");
                        bundle.putString("live.intent.extra.PULL_STREAM_DATA", str2);
                        long j2 = 0;
                        if (!TextUtils.isEmpty(str6) && str6 != null && Long.parseLong(str6) > 0) {
                            if (str6 != null) {
                                j = Long.parseLong(str6);
                            } else {
                                j = 0;
                            }
                            bundle.putLong("live.intent.extra.EXTRA_VS_CAMERA_ID", j);
                        }
                        if (!TextUtils.isEmpty(str7) && str7 != null && Long.parseLong(str7) > 0) {
                            if (str7 != null) {
                                j2 = Long.parseLong(str7);
                            }
                            bundle.putLong("live.intent.extra.EXTRA_VS_MATCH_ID", j2);
                        }
                        if (!TextUtils.isEmpty(jSONString)) {
                            bundle.putString("lynx_need_share_player_exit_room_config", jSONString);
                        }
                        if (str != null && str.length() != 0) {
                            Object obj7 = params.get("bcm");
                            if (obj7 instanceof Map) {
                                map = (Map) obj7;
                            }
                            BtmSDK btmSDK = BtmSDK.INSTANCE;
                            PageFinder pageFinderVia = PageFinder.via((View) context.getLynxView());
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                            c923160a1P.LIZIZ.LJIIZILJ = btmSDK.createJumpSourceBtmToken(str, pageFinderVia, BcmParams.Companion.fromMap(map));
                        }
                        c923160a1P.LIZIZ.LJII = bundle;
                        ServiceManager serviceManager = ServiceManager.get();
                        Intrinsics.checkNotNullExpressionValue(serviceManager, "get(...)");
                        ((ILiveService) ServiceManagerExt.getOrDowngrade(serviceManager, Reflection.getOrCreateKotlinClass(ILiveService.class))).prePullStream(room.getId(), bundle);
                        ServiceManager serviceManager2 = ServiceManager.get();
                        Intrinsics.checkNotNullExpressionValue(serviceManager2, "get(...)");
                        ILiveOuterService iLiveOuterService = (ILiveOuterService) ServiceManagerExt.getOrDowngrade(serviceManager2, Reflection.getOrCreateKotlinClass(ILiveOuterService.class));
                        if (iLiveOuterService != null) {
                            C943660aYT c943660aYT = new C943660aYT();
                            c943660aYT.LIZ = new ALambdaS906S0100000_22(iLynxLiveLightExitRoomListener, 154);
                            iLiveOuterService.LJJZ(c943660aYT);
                            iLiveOuterService.LJJLIL();
                            C620150ODy.LIZ.LIZJ(c923160a1P);
                        }
                    }
                });
                return lynxLiveLightRadius;
            }
        });
        return this.LIZ;
    }

    public RelaxUIBehaviorManager(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullExpressionValue(context.getApplicationContext(), "getApplicationContext(...)");
        this.LIZ = new ArrayList();
    }
}
