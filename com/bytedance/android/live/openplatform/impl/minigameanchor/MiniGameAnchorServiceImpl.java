package com.bytedance.android.live.openplatform.impl.minigameanchor;

import X.AbstractC1465370o7w;
import X.C067E;
import X.C1441560nVX;
import X.C1461850o2G;
import X.C1461910o2M;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1467430oBG;
import X.C1467650oBc;
import X.C1467690oBg;
import X.C1467750oBm;
import X.C1467820oBt;
import X.C1567205y7;
import X.C15964066t;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1468110oCM;
import Y.AOSubscribeS37S1000000_22;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.layer.view.ElementConstraint;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.KtExtensionKt;
import com.bytedance.android.live.openplatform.impl.minigameanchor.applog.AnchorMiniGameAppLogContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.jsb.MiniGameCommonJsbContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.mount.LiveMgMountContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.panel.MiniGameFeaturePanelDialog;
import com.bytedance.android.live.openplatform.impl.minigameanchor.preview.PreviewMiniGameContextService;
import com.bytedance.android.live.openplatform.impl.minigameanchor.preview.PreviewMiniGameDialogFragment;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class MiniGameAnchorServiceImpl implements InterfaceC1468110oCM {
    public C1467650oBc LIZ;
    public OpenPlatformContext LIZIZ;

    @Override // X.InterfaceC1467700oBh
    public final OpenPlatformContext LIZ() {
        return this.LIZIZ;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.066t] */
    @Override // X.InterfaceC1468110oCM
    public final C15964066t getAnchorMiniGameWidgetDescriptor() {
        return new C067E<C1567205y7>() { // from class: X.066t
            @Override // X.C06LK
            public final boolean loadAsync() {
                return true;
            }

            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return C1457130nue.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final LayerIndex LJIIZILJ(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return LayerIndex.INDEX_6;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor
            public final ElementConstraint LJIJI(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return C15961066q.LIZ();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor, com.bytedance.android.live.core.tetris.layer.core.descriptor.DescriptorPriority
            public final double audiencePortraitPriority(LayerContext layerContext) {
                Intrinsics.checkNotNullParameter(layerContext, "layerContext");
                return 0.2d;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                layerContext2.getElementList().getClass();
                return MiddlewareBaseLayerContext.MiddlewareElements.h;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                Object obj;
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C06AF.LIZ(layerContext2)) {
                    DataCenter dataCenter = layerContext2.getDataCenter();
                    if (dataCenter != null) {
                        obj = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
                    } else {
                        obj = null;
                    }
                    if (obj == LiveMode.VIDEO || obj == LiveMode.AUDIO || obj == LiveMode.SCREEN_RECORD) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        };
    }

    @Override // X.InterfaceC1468110oCM
    public final boolean LIZLLL() {
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null) {
            return ((LiveMgMountContextService) openPlatformContext.LIZIZ(LiveMgMountContextService.class)).c;
        }
        return false;
    }

    @Override // X.InterfaceC1468110oCM
    public final Map<String, String> getMiniGameAppCommonLogMap() {
        Map<String, String> previewMgCommonLogMap;
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null && (previewMgCommonLogMap = ((AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class)).getPreviewMgCommonLogMap()) != null) {
            return previewMgCommonLogMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_param_for_special", "micro_game");
        return linkedHashMap;
    }

    @Override // X.InterfaceC1468110oCM
    public final void unmount() {
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null) {
            ((LiveMgMountContextService) openPlatformContext.LIZIZ(LiveMgMountContextService.class)).LJIJ(AFLambdaS388S0000000_30.get$arr$(231));
        }
    }

    @Override // X.InterfaceC1467700oBh
    public final void LIZIZ(OpenPlatformContext openPlatformContext) {
        this.LIZIZ = openPlatformContext;
    }

    @Override // X.InterfaceC1468110oCM
    public final void setMountStatus(boolean z) {
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null) {
            ((LiveMgMountContextService) openPlatformContext.LIZIZ(LiveMgMountContextService.class)).LJIIJ(z);
        }
    }

    @Override // X.InterfaceC1468110oCM
    public final void LIZJ(String str) {
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null) {
            ((C1467820oBt) openPlatformContext.LIZIZ(C1467820oBt.class)).LJIIJ(str, null);
        }
    }

    @Override // X.InterfaceC1468110oCM
    public final void previewItemClick(Context context) {
        InterfaceC1162704Zy<OpenPlatformMgInfoModel> interfaceC1162704ZyEl1;
        OpenPlatformMgInfoModel value;
        Intrinsics.checkNotNullParameter(context, "context");
        C1467650oBc c1467650oBc = this.LIZ;
        if (c1467650oBc != null) {
            if (C1441560nVX.LIZ.getValue().booleanValue()) {
                c1467650oBc.a.LIZIZ(PreviewMiniGameContextService.class);
                String strLIZ = C1467430oBG.LIZ.getValue().LIZ();
                if (strLIZ == null) {
                    strLIZ = "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Fwww.xingtu.cn%2Fmobile%2Fstar-vue3%2Fsup%2Fgame%2Flive-landing%3Futm_source3Dlive_entrance&hide_nav_bar=1&height_percent=100&mix_container_type=annie&hide_status_bar=1&should_full_screen=1&host=aweme&engine_type=new&status_bar_color=black&status_font_mode=dark";
                }
                IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
                if (iBaseLiveActionHandler != null) {
                    iBaseLiveActionHandler.handle(context, strLIZ);
                }
            } else {
                c1467650oBc.a.LIZIZ(PreviewMiniGameContextService.class);
                C1461850o2G.o.getClass();
                C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                if (c1461850o2GLIZ != null && (interfaceC1162704ZyEl1 = c1461850o2GLIZ.el1()) != null && (value = interfaceC1162704ZyEl1.getValue()) != null) {
                    PreviewMiniGameDialogFragment.Companion.getClass();
                    PreviewMiniGameDialogFragment previewMiniGameDialogFragment = new PreviewMiniGameDialogFragment();
                    previewMiniGameDialogFragment.entranceInfo = value;
                    FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                    previewMiniGameDialogFragment.showNow(supportFragmentManager, "PreviewMiniGameDialogFragment");
                }
            }
        }
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null) {
            ((AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class)).reportPreviewMgAppLog("livesdk_takepage_micro_game_click", null);
        }
    }

    @Override // X.InterfaceC1468110oCM
    public final void previewSwitchTask(String str, String str2) {
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null) {
            ((PreviewMiniGameContextService) openPlatformContext.LIZIZ(PreviewMiniGameContextService.class)).LJI(str, str2);
        }
    }

    @Override // X.InterfaceC1468110oCM
    public final void reportMiniGameAppLog(String event, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null && !openPlatformContext.LJ()) {
            OpenPlatformContext openPlatformContext2 = this.LIZIZ;
            if (openPlatformContext2 != null) {
                ((AnchorMiniGameAppLogContextService) openPlatformContext2.LIZIZ(AnchorMiniGameAppLogContextService.class)).reportPreviewMgAppLog(event, map);
                return;
            }
            return;
        }
        OpenPlatformContext openPlatformContext3 = this.LIZIZ;
        if (openPlatformContext3 == null) {
            return;
        }
        ((AnchorMiniGameAppLogContextService) openPlatformContext3.LIZIZ(AnchorMiniGameAppLogContextService.class)).reportLiveRoomMgAppLog(event, map);
    }

    @Override // X.InterfaceC1468110oCM
    public final void openBottomFeaturePanel(Context context, JSONObject jSONObject) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null) {
            AbstractC1465370o7w abstractC1465370o7wLIZIZ = openPlatformContext.LIZIZ(C1467690oBg.class);
            DataCenter dataCenter = abstractC1465370o7wLIZIZ.getOpenPlatformContext().c;
            if (dataCenter != null) {
                obj = dataCenter.get("data_live_mode", (String) LiveMode.VIDEO);
            } else {
                obj = null;
            }
            if (obj == LiveMode.VIDEO) {
                ((MiniGameCommonJsbContextService) abstractC1465370o7wLIZIZ.getOpenPlatformContext().LIZIZ(MiniGameCommonJsbContextService.class)).LJIIJ(context, jSONObject);
            } else {
                MiniGameFeaturePanelDialog miniGameFeaturePanelDialog = new MiniGameFeaturePanelDialog();
                FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                miniGameFeaturePanelDialog.showNow(supportFragmentManager, "MiniGameFeaturePanelDialog");
            }
        }
        OpenPlatformContext openPlatformContext2 = this.LIZIZ;
        if (openPlatformContext2 != null) {
            AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext2.LIZIZ(AnchorMiniGameAppLogContextService.class);
            HashMap<String, String> map = new HashMap<>();
            map.put("click_type", "icon");
            anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_micro_game_click", map);
        }
    }

    @Override // X.InterfaceC1468110oCM
    public final void mount(Context context, C1463530o4y item) {
        C1467750oBm c1467750oBmLJIJJLI;
        InterfaceC1162204Zt<String> interfaceC1162204ZtCl1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null) {
            LiveMgMountContextService liveMgMountContextService = (LiveMgMountContextService) openPlatformContext.LIZIZ(LiveMgMountContextService.class);
            C1464280o6B c1464280o6BLIZ = item.LIZ();
            if (c1464280o6BLIZ != null && (c1467750oBmLJIJJLI = c1464280o6BLIZ.LJIJJLI()) != null) {
                c1467750oBmLJIJJLI.LJIILL = item.k;
                c1467750oBmLJIJJLI.LJIILLIIL = item.l;
                if (liveMgMountContextService.c && Intrinsics.areEqual(c1467750oBmLJIJJLI.LIZ, liveMgMountContextService.b)) {
                    C1461850o2G.o.getClass();
                    C1461850o2G c1461850o2GLIZ = C1461910o2M.LIZ();
                    if (c1461850o2GLIZ != null && (interfaceC1162204ZtCl1 = c1461850o2GLIZ.cl1()) != null) {
                        interfaceC1162204ZtCl1.setValue(liveMgMountContextService.b);
                    }
                    if (item.l) {
                        liveMgMountContextService.LJIIL();
                        return;
                    } else {
                        ((MiniGameCommonJsbContextService) liveMgMountContextService.getOpenPlatformContext().LIZIZ(MiniGameCommonJsbContextService.class)).LJIIJ(context, null);
                        return;
                    }
                }
                liveMgMountContextService.f = c1467750oBmLJIJJLI;
                ((AnchorMiniGameAppLogContextService) liveMgMountContextService.getOpenPlatformContext().LIZIZ(AnchorMiniGameAppLogContextService.class)).setMicroGameInfo(liveMgMountContextService.f);
                String str = c1467750oBmLJIJJLI.LJII;
                if (str != null) {
                    Observable observableSubscribeOn = Observable.create(new AOSubscribeS37S1000000_22(str, 2)).subscribeOn(Schedulers.io());
                    Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
                    KtExtensionKt.LJFF(observableSubscribeOn, null);
                }
                if (!c1467750oBmLJIJJLI.LJIILLIIL) {
                    LiveMgMountContextService.LJIIJJI(liveMgMountContextService, liveMgMountContextService.getOpenPlatformContext().b, c1467750oBmLJIJJLI, null, null, 28);
                } else {
                    liveMgMountContextService.LJI(context, c1467750oBmLJIJJLI);
                }
            }
        }
    }

    @Override // X.InterfaceC1468110oCM
    public final C1467650oBc getPreviewMiniGameWidgetLifecycleObserver(Context context, ViewGroup viewGroup, PreviewSourceParam previewSourceParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        C1467650oBc c1467650oBc = new C1467650oBc(context, viewGroup, previewSourceParam);
        this.LIZ = c1467650oBc;
        return c1467650oBc;
    }

    @Override // X.InterfaceC1468110oCM
    public final void handleCommonJSBInvoke(String method, JsonObject param, Function1<? super JsonObject, Unit> function1) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(param, "param");
        OpenPlatformContext openPlatformContext = this.LIZIZ;
        if (openPlatformContext != null) {
            ((MiniGameCommonJsbContextService) openPlatformContext.LIZIZ(MiniGameCommonJsbContextService.class)).LJIIIZ(method, param, function1);
        }
    }
}
