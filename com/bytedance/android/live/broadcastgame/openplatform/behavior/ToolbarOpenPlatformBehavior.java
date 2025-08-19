package com.bytedance.android.live.broadcastgame.openplatform.behavior;

import X.AbstractC1128204Mr;
import X.AnonymousClass0671;
import X.C04YG;
import X.C06BI;
import X.C078A;
import X.C078W;
import X.C079E;
import X.C07BA;
import X.C1430680nDz;
import X.C1438100nPx;
import X.C1447280nel;
import X.C1462270o2w;
import X.C1462300o2z;
import X.C1462310o30;
import X.C1462320o31;
import X.C1462360o35;
import X.C1462380o37;
import X.C1462550o3O;
import X.C1462970o44;
import X.C1463530o4y;
import X.C1464280o6B;
import X.C1566205xx;
import X.C15812060x;
import X.C1596210rWy;
import X.C1596560rXX;
import X.C1634230sWI;
import X.C1859907Ac;
import X.C1860307Ag;
import X.C1929407aL;
import X.C259920A0l;
import X.C259940A0n;
import X.C289910BHu;
import X.C309360Bxj;
import X.C968270bCA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1419010mvA;
import X.InterfaceC1462480o3H;
import X.InterfaceC1463120o4J;
import X.InterfaceC1464620o6j;
import X.InterfaceC1473450oKy;
import X.InterfaceC1596470rXO;
import X.InterfaceC1702406ep;
import X.InterfaceC18593079w;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS281S0200000_30;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.broadcast.api.BubblePosition;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameMonitorService;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.behavior.BaseToolbarInteractBehavior;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.view.in_live.LiveOpenFeatureChooseFragment;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.LiveOpenFeaturePanelViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.animator.AnimatorBuilder;
import com.bytedance.android.live.liveinteract.animator.LiveAnimator;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.config.InteractGameItemIntensifyConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.AnchorCommonBubbleMessage;
import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemBubbleInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS182S1100000_6;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class ToolbarOpenPlatformBehavior extends BaseToolbarInteractBehavior implements InterfaceC1462480o3H, OnMessageListener {
    public final Function2<InteractEntranceCell, C1462380o37, C078W> q;
    public LiveOpenFeatureChooseFragment r;
    public LiveOpenFeaturePanelViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public View f5727t;
    public LiveAnimator u;
    public Function0<Unit> v;
    public IMessageManager w;

    @Override // X.InterfaceC1462480o3H
    public final DataCenter LIZ() {
        return this.d;
    }

    @Override // X.InterfaceC1462480o3H
    public final Context LIZIZ() {
        return this.c;
    }

    @Override // X.InterfaceC1462480o3H
    public final Function2<InteractEntranceCell, C1462380o37, C078W> LIZLLL() {
        return this.q;
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final boolean showRedDot() {
        if (C06BI.LIZ.getValue().booleanValue()) {
            LIZJ();
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x012b  */
    @Override // X.InterfaceC1462480o3H
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.openplatform.behavior.ToolbarOpenPlatformBehavior.LIZJ():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII() {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.openplatform.behavior.ToolbarOpenPlatformBehavior.LJII():void");
    }

    @Override // com.bytedance.android.live.broadcastgame.behavior.BaseToolbarInteractBehavior, X.AbstractC1799506uU, X.C078W
    public final void qd(AbstractC1128204Mr command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.qd(command);
        if ((command instanceof C079E) && !((Boolean) this.d.get("cmd_hide_other_toolbar", (String) Boolean.FALSE)).booleanValue()) {
            LIZJ();
        }
        if ((command instanceof C07BA) && C06BI.LIZ.getValue().booleanValue()) {
            LIZJ();
        }
    }

    @Override // com.bytedance.android.live.broadcastgame.behavior.BaseToolbarInteractBehavior
    public final void LJFF(Object obj) throws JSONException {
        InterfaceC1463120o4J interfaceC1463120o4JBl1;
        LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel;
        InterfaceC1463120o4J interfaceC1463120o4JBl12;
        List<InteractEntranceCell> list;
        List arrayList;
        List<Long> list2;
        InterfaceC1162704Zy<String> interfaceC1162704ZySl1;
        if (obj instanceof C1430680nDz) {
            C1430680nDz c1430680nDz = (C1430680nDz) obj;
            View view = this.f;
            if (view != null) {
                view.performClick();
            }
            new ArrayList().addAll(c1430680nDz.LIZ);
            return;
        }
        if (obj instanceof C968270bCA) {
            C968270bCA c968270bCA = (C968270bCA) obj;
            ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(obj, 673);
            LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel2 = this.s;
            if (liveOpenFeaturePanelViewModel2 == null || (list = liveOpenFeaturePanelViewModel2.c) == null) {
                return;
            }
            for (InteractEntranceCell interactEntranceCell : list) {
                C1464280o6B c1464280o6BLJ = interactEntranceCell.LJ();
                if (c1464280o6BLJ != null && ((Boolean) aLambdaS914S0100000_30.invoke(c1464280o6BLJ)).booleanValue()) {
                    JSONObject jSONObject = new JSONObject();
                    BaseMonitor.LJIILJJIL(jSONObject, "source", "evoke_game");
                    int i = interactEntranceCell.a;
                    String str = interactEntranceCell.b;
                    String str2 = "";
                    if (str == null) {
                        str = "";
                    }
                    ImageModel imageModel = interactEntranceCell.d;
                    if (imageModel == null || (arrayList = imageModel.mUrls) == null) {
                        arrayList = new ArrayList();
                    }
                    long j = interactEntranceCell.e;
                    C1464280o6B c1464280o6BLJ2 = interactEntranceCell.LJ();
                    if (c1464280o6BLJ2 != null) {
                        list2 = c1464280o6BLJ2.LJLJL;
                    } else {
                        list2 = null;
                    }
                    String str3 = interactEntranceCell.g;
                    if (str3 != null) {
                        str2 = str3;
                    }
                    C1463530o4y c1463530o4y = new C1463530o4y(i, str, arrayList, 0L, j, list2, str2);
                    ((IInteractGameMonitorService) ServiceManager.LJIIJ(IInteractGameMonitorService.class)).logInteractGameItemClick(0, c1463530o4y, jSONObject);
                    C1462550o3O.LIZ(c1463530o4y, null);
                    String str4 = c968270bCA.LIZIZ;
                    if (str4 != null) {
                        InteractGameContext.o.getClass();
                        if (InteractGameContext.Companion.LJIIIZ(str4)) {
                            RxBus.LIZJ().LIZ(new C1859907Ac(0));
                            return;
                        }
                    }
                    C1462970o44.P.getClass();
                    C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
                    if (c1462970o44LIZ != null && (interfaceC1162704ZySl1 = c1462970o44LIZ.sl1()) != null) {
                        interfaceC1162704ZySl1.setValue(c968270bCA.LIZJ);
                    }
                    this.d.lambda$put$1("cmd_interact_game_startup", interactEntranceCell.LJII());
                    return;
                }
            }
            ToastUtil.centerToast(R.string.__res_0x7f11a835);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't find target game: ");
            sb.append(c968270bCA);
            ALogger.e("ToolbarOpenPlatformBehavior", StringBuilderCache.release(sb));
            return;
        }
        if (!(obj instanceof C1462300o2z)) {
            return;
        }
        C1462300o2z c1462300o2z = (C1462300o2z) obj;
        if (c1462300o2z.LIZ) {
            InteractEntranceCell interactEntranceCell2 = c1462300o2z.LIZIZ;
            if (interactEntranceCell2 == null || (liveOpenFeaturePanelViewModel = this.s) == null || (interfaceC1463120o4JBl12 = liveOpenFeaturePanelViewModel.bl1()) == null) {
                return;
            }
            interfaceC1463120o4JBl12.LJI(interactEntranceCell2);
            return;
        }
        LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel3 = this.s;
        if (liveOpenFeaturePanelViewModel3 == null || (interfaceC1463120o4JBl1 = liveOpenFeaturePanelViewModel3.bl1()) == null) {
            return;
        }
        interfaceC1463120o4JBl1.LJIIJ();
    }

    public final void LJIIIIZZ(Boolean bool) {
        LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel;
        List<InteractEntranceCell> list;
        long jLIZJ;
        long jLIZ;
        Long lValueOf;
        int alreadyShowCount;
        long jLIZJ2;
        C1462270o2w c1462270o2wLJFF;
        C1462270o2w c1462270o2wLJFF2;
        C1462270o2w c1462270o2wLJFF3;
        C1462270o2w c1462270o2wLJFF4;
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_INTERACT_ITEM_BUBBLE_RECORD;
        if (!Intrinsics.areEqual(pluginProperty.LIZ(), "") && (liveOpenFeaturePanelViewModel = this.s) != null && (list = liveOpenFeaturePanelViewModel.c) != null) {
            try {
                HashMap map = (HashMap) JsonUtil.parse(pluginProperty.LIZ(), this.n);
                if (map != null) {
                    for (InteractEntranceCell interactEntranceCell : list) {
                        C1464280o6B c1464280o6BLJ = interactEntranceCell.LJ();
                        if (c1464280o6BLJ != null && c1464280o6BLJ.LJFF() != null) {
                            long j = 1000;
                            long jCurrentTimeMillis = System.currentTimeMillis() / j;
                            C1464280o6B c1464280o6BLJ2 = interactEntranceCell.LJ();
                            if (c1464280o6BLJ2 != null && (c1462270o2wLJFF4 = c1464280o6BLJ2.LJFF()) != null) {
                                jLIZJ = c1462270o2wLJFF4.LIZJ();
                            } else {
                                jLIZJ = Long.MAX_VALUE;
                            }
                            if (jCurrentTimeMillis > jLIZJ) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis() / j;
                                C1464280o6B c1464280o6BLJ3 = interactEntranceCell.LJ();
                                if (c1464280o6BLJ3 != null && (c1462270o2wLJFF3 = c1464280o6BLJ3.LJFF()) != null) {
                                    jLIZ = c1462270o2wLJFF3.LIZ();
                                } else {
                                    jLIZ = -1;
                                }
                                if (jCurrentTimeMillis2 < jLIZ) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(this.j.name());
                                    C1464280o6B c1464280o6BLJ4 = interactEntranceCell.LJ();
                                    if (c1464280o6BLJ4 != null) {
                                        lValueOf = Long.valueOf(c1464280o6BLJ4.LJIILL());
                                    } else {
                                        lValueOf = null;
                                    }
                                    sb.append(lValueOf);
                                    String strRelease = StringBuilderCache.release(sb);
                                    InteractGameItemIntensifyConfig interactGameItemIntensifyConfig = (InteractGameItemIntensifyConfig) map.get(strRelease);
                                    boolean zBooleanValue = false;
                                    if (interactGameItemIntensifyConfig != null) {
                                        alreadyShowCount = interactGameItemIntensifyConfig.getAlreadyShowCount();
                                    } else {
                                        alreadyShowCount = 0;
                                    }
                                    if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                                        alreadyShowCount--;
                                    }
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    C1464280o6B c1464280o6BLJ5 = interactEntranceCell.LJ();
                                    long jLIZ2 = 0;
                                    if (c1464280o6BLJ5 != null && (c1462270o2wLJFF2 = c1464280o6BLJ5.LJFF()) != null) {
                                        jLIZJ2 = c1462270o2wLJFF2.LIZJ();
                                    } else {
                                        jLIZJ2 = 0;
                                    }
                                    sb2.append(jLIZJ2);
                                    C1464280o6B c1464280o6BLJ6 = interactEntranceCell.LJ();
                                    if (c1464280o6BLJ6 != null && (c1462270o2wLJFF = c1464280o6BLJ6.LJFF()) != null) {
                                        jLIZ2 = c1462270o2wLJFF.LIZ();
                                    }
                                    sb2.append(jLIZ2);
                                    String strRelease2 = StringBuilderCache.release(sb2);
                                    if (bool != null) {
                                        zBooleanValue = bool.booleanValue();
                                    }
                                    map.put(strRelease, new InteractGameItemIntensifyConfig(strRelease2, zBooleanValue, System.currentTimeMillis() / j, alreadyShowCount + 1));
                                }
                            }
                        }
                    }
                    PluginProperty<String> pluginProperty2 = LivePluginProperties.LIVE_INTERACT_ITEM_BUBBLE_RECORD;
                    String jSONString = JsonUtil.toJSONString(map);
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, jSONString);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.beh.too12", "ububcon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer numValueOf;
        Long l;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        IText iText;
        String str;
        InterfaceC1162204Zt<IRoom> room2;
        IRoom value2;
        AnchorCommonBubbleMessage anchorCommonBubbleMessage;
        ItemBubbleInfo itemBubbleInfo;
        IBroadcastService iBroadcastService;
        InterfaceC18593079w broadcastBubbleManager;
        Long l2 = null;
        if (iMessage != null) {
            numValueOf = Integer.valueOf(iMessage.getIntType());
        } else {
            numValueOf = null;
        }
        int intType = MessageType.LINKER.getIntType();
        if (numValueOf != null && numValueOf.intValue() == intType) {
            if ((iMessage instanceof LinkerMessage) && ((LinkerMessage) iMessage).mType == 2) {
                ALogger.e("ToolbarOpenPlatformBehavior", "cancelRingAnimation.小雪花结束等待动画");
                ImageView imageView = this.i;
                if (imageView != null) {
                    UtilityKotlinExtentionsKt.LJIJI(imageView);
                }
                LiveAnimator liveAnimator = this.u;
                if (liveAnimator != null) {
                    liveAnimator.cancel();
                }
                this.u = null;
                this.v = null;
                return;
            }
            return;
        }
        int intType2 = MessageType.ANCHOR_COMMON_BUBBLE_MESSAGE.getIntType();
        if (numValueOf != null && numValueOf.intValue() == intType2) {
            if (!(iMessage instanceof AnchorCommonBubbleMessage) || (anchorCommonBubbleMessage = (AnchorCommonBubbleMessage) iMessage) == null || (itemBubbleInfo = anchorCommonBubbleMessage.b) == null || this.f == null || !Intrinsics.areEqual(itemBubbleInfo.getShowItemId(), "39") || (iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)) == null || (broadcastBubbleManager = iBroadcastService.getBroadcastBubbleManager()) == null) {
                return;
            }
            Context context = this.c;
            View view = this.f;
            Intrinsics.checkNotNull(view);
            broadcastBubbleManager.LIZ(context, view, itemBubbleInfo, "room_toolbar_anchor", BubblePosition.Top);
            return;
        }
        if (!(iMessage instanceof LinkMicGuideMessage)) {
            return;
        }
        LinkMicGuideMessage linkMicGuideMessage = (LinkMicGuideMessage) iMessage;
        if (linkMicGuideMessage.guidelineType == 15) {
            if (!C309360Bxj.LIZLLL()) {
                return;
            }
            int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            if (currentScene != 8 && currentScene != 12 && (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() != 16 || (room2 = C309360Bxj.LJIIJ().getRoom()) == null || (value2 = room2.getValue()) == null || value2.isLiveTypeAudio())) {
                return;
            }
            C259940A0n c259940A0n = linkMicGuideMessage.crossLinkGuideBubbleContent;
            if (c259940A0n != null) {
                iText = c259940A0n.LIZ;
                str = c259940A0n.LIZIZ;
            } else {
                iText = null;
                str = null;
            }
            final IconBubbleCommand iconBubbleCommand = new IconBubbleCommand(null, iText, str, 10, null, null, 1, 0, MapsKt__MapsKt.emptyMap(), 1, null, null, null);
            final View view2 = this.f;
            if (view2 == null) {
                return;
            }
            if (iconBubbleCommand.LIZIZ != null) {
                AnonymousClass0671.LIZ.getClass();
                C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
                IText iText2 = iconBubbleCommand.LIZIZ;
                Intrinsics.checkNotNull(iText2);
                c1596210rWy.LJ(iText2, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: com.bytedance.android.live.broadcastgame.openplatform.behavior.ToolbarOpenPlatformBehavior$showBubble$1$1
                    @Override // X.InterfaceC1596470rXO
                    public final void LIZ(IImageModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    @Override // X.InterfaceC1596470rXO
                    public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                        InterfaceC1473450oKy<IconBubbleCommand> value3;
                        Intrinsics.checkNotNullParameter(spannable, "spannable");
                        Intrinsics.checkNotNullParameter(info, "info");
                        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epLIZIZ = C309360Bxj.LJIILLIIL(this.LIZ.d).LIZIZ();
                        if (interfaceC1702406epLIZIZ != null && (value3 = interfaceC1702406epLIZIZ.getValue()) != null) {
                            IconBubbleCommand iconBubbleCommand2 = iconBubbleCommand;
                            value3.ZN0(iconBubbleCommand2, iconBubbleCommand2.LJIIIZ, value3.M4(this.LIZ.c, view2), new ALambdaS528S0200000_3(iconBubbleCommand, view2, 3));
                        }
                    }
                });
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("request_page", "interact_panel");
            linkedHashMap.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_chatroom_switch_room_guide_show", linkedHashMap, IRoom.class);
            return;
        }
        LinkMicGuideMessage linkMicGuideMessage2 = (LinkMicGuideMessage) iMessage;
        if (linkMicGuideMessage2.guidelineType != 16) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("received guide audio bubble animation msg showTime is ");
        C259920A0l c259920A0l = linkMicGuideMessage2.crossLinkGuideAudioBubbleAnimationContent;
        if (c259920A0l != null) {
            l = c259920A0l.LIZ;
        } else {
            l = null;
        }
        sb.append(l);
        ALogger.i("ToolbarOpenPlatformBehavior", StringBuilderCache.release(sb));
        if (!C309360Bxj.LJ()) {
            return;
        }
        int currentScene2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
        if (currentScene2 != 5 && (currentScene2 != 16 || (room = C309360Bxj.LJIIJ().getRoom()) == null || (value = room.getValue()) == null || !value.isLiveTypeAudio())) {
            return;
        }
        ALogger.i("ToolbarOpenPlatformBehavior", "send cmd CMD_TRANS_INTERACT_TO_SCENE_BTN");
        DataCenter dataCenter = this.d;
        C259920A0l c259920A0l2 = linkMicGuideMessage2.crossLinkGuideAudioBubbleAnimationContent;
        if (c259920A0l2 != null) {
            l2 = c259920A0l2.LIZ;
        }
        dataCenter.lambda$put$1("cmd_trans_interact_to_scene_btn", l2);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        String key2;
        String key3;
        String key4;
        String key5;
        String key6;
        String key7;
        String key8;
        String key9;
        Object obj2;
        String str;
        boolean zBooleanValue;
        Object obj3;
        IconBubbleCommand iconBubbleCommand;
        View view;
        RoomContext roomContextLIZLLL;
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        InterfaceC1473450oKy<IconBubbleCommand> value;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_update_income_dot")) {
            LIZJ();
            return;
        }
        if (kVData != null) {
            key2 = kVData.getKey();
        } else {
            key2 = null;
        }
        if (Intrinsics.areEqual(key2, "cmd_hide_other_toolbar")) {
            Boolean bool = (Boolean) kVData.getData(Boolean.FALSE);
            if (bool != null && bool.booleanValue()) {
                ImageView imageView = this.h;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f08698c);
                }
                View view2 = this.g;
                if (view2 == null) {
                    return;
                }
                view2.setVisibility(4);
                return;
            }
            ImageView imageView2 = this.h;
            if (imageView2 != null) {
                imageView2.setImageResource(R.drawable.__res_0x7f086fc7);
            }
            LIZJ();
            return;
        }
        if (kVData != null) {
            key3 = kVData.getKey();
        } else {
            key3 = null;
        }
        if (Intrinsics.areEqual(key3, "cmd_broadcast_game_finish")) {
            this.d.lambda$put$1("cmd_hide_other_toolbar", Boolean.FALSE);
            return;
        }
        if (kVData != null) {
            key4 = kVData.getKey();
        } else {
            key4 = null;
        }
        if (Intrinsics.areEqual(key4, "cmd_income_more_pop")) {
            LJI((String) kVData.getData(null));
            return;
        }
        if (kVData != null) {
            key5 = kVData.getKey();
        } else {
            key5 = null;
        }
        if (Intrinsics.areEqual(key5, "data_broadcast_game_list")) {
            LIZJ();
            LJII();
            return;
        }
        if (kVData != null) {
            key6 = kVData.getKey();
        } else {
            key6 = null;
        }
        if (!Intrinsics.areEqual(key6, "data_link_state")) {
            if (kVData != null) {
                key7 = kVData.getKey();
            } else {
                key7 = null;
            }
            if (!Intrinsics.areEqual(key7, "data_join_channel_finished")) {
                if (kVData != null) {
                    if (TextUtils.equals(kVData.getKey(), "cmd_live_toolbarmore_dialog_dismiss")) {
                        LiveOpenFeatureChooseFragment liveOpenFeatureChooseFragment = this.r;
                        if (liveOpenFeatureChooseFragment == null) {
                            return;
                        }
                        liveOpenFeatureChooseFragment.dismissAllowingStateLoss();
                        return;
                    }
                    key8 = kVData.getKey();
                } else {
                    key8 = null;
                }
                if (Intrinsics.areEqual(key8, "cmd_show_self_bubble_on_openplatform_behavior")) {
                    if (kVData == null || (iconBubbleCommand = (IconBubbleCommand) kVData.getData()) == null || (view = this.f) == null || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.d, 0L, 2)) == null || (interfaceC1702406epBn1 = roomContextLIZLLL.bn1()) == null || (value = interfaceC1702406epBn1.getValue()) == null) {
                        return;
                    }
                    value.ZN0(iconBubbleCommand, iconBubbleCommand.LJIIIZ, new ToolbarBubble(this.c, view), new ALambdaS528S0200000_3(iconBubbleCommand, view, 4));
                    return;
                }
                if (kVData != null) {
                    key9 = kVData.getKey();
                } else {
                    key9 = null;
                }
                if (!Intrinsics.areEqual(key9, "cmd_show_self_waiting_behavior") || C309360Bxj.LIZLLL()) {
                    return;
                }
                Map map = (Map) kVData.getData();
                if (map != null) {
                    obj2 = map.get("play_mode");
                } else {
                    obj2 = null;
                }
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                Boolean bool2 = (Boolean) this.d.get("cmd_multi_scene_game_behavior_shown");
                if (bool2 != null) {
                    zBooleanValue = bool2.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                if (map != null) {
                    obj3 = map.get("ringing");
                } else {
                    obj3 = null;
                }
                if (!(obj3 instanceof Boolean)) {
                    obj3 = null;
                }
                if (Intrinsics.areEqual(obj3, Boolean.TRUE)) {
                    if (zBooleanValue || this.u != null) {
                        return;
                    }
                    ALogger.e("ToolbarOpenPlatformBehavior", "playRingAnimation.小雪花播放等待动画");
                    ImageView imageView3 = this.i;
                    if (imageView3 != null) {
                        UtilityKotlinExtentionsKt.LJIL(imageView3);
                    }
                    AnimatorBuilder animatorBuilderLIZ = LiveAnimator.LIZ(this.i);
                    animatorBuilderLIZ.LIZ.LIZIZ = 1000L;
                    animatorBuilderLIZ.rotation(0.0f, 360.0f);
                    animatorBuilderLIZ.repeatMode(1);
                    animatorBuilderLIZ.repeatCount(-1);
                    LiveAnimator liveAnimatorBuild = animatorBuilderLIZ.build();
                    this.u = liveAnimatorBuild;
                    if (liveAnimatorBuild != null) {
                        liveAnimatorBuild.interpolator(new PathInterpolator(0.53f, 0.15f, 0.48f, 0.81f));
                    }
                    LiveAnimator liveAnimator = this.u;
                    if (liveAnimator != null) {
                        liveAnimator.start();
                    }
                    this.v = new ALambdaS182S1100000_6(str, this, 3);
                    return;
                }
                if (zBooleanValue || this.u == null) {
                    return;
                }
                this.v = null;
                ALogger.e("ToolbarOpenPlatformBehavior", "cancelRingAnimation.小雪花结束等待动画");
                ImageView imageView4 = this.i;
                if (imageView4 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(imageView4);
                }
                LiveAnimator liveAnimator2 = this.u;
                if (liveAnimator2 != null) {
                    liveAnimator2.cancel();
                }
                this.u = null;
                this.v = null;
                return;
            }
        }
        LIZJ();
        LJII();
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
        dataCenter.removeObserver(this);
        this.b.LIZ.clear();
        Boolean bool = Boolean.FALSE;
        this.f5713m = bool;
        C1438100nPx c1438100nPx = this.e;
        if (c1438100nPx != null) {
            c1438100nPx.LIZLLL();
        }
        this.k.clear();
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        IMessageManager iMessageManager = this.w;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        LiveOpenFeatureChooseFragment liveOpenFeatureChooseFragment = this.r;
        if (liveOpenFeatureChooseFragment != null) {
            liveOpenFeatureChooseFragment.dismissAllowingStateLoss();
        }
        LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel = this.s;
        if (liveOpenFeaturePanelViewModel != null) {
            liveOpenFeaturePanelViewModel.onDestroy();
        }
        dataCenter.lambda$put$1("cmd_multi_interact_behavior_shown", bool);
        dataCenter.removeObserver("cmd_show_self_waiting_behavior", this);
        ALogger.e("ToolbarOpenPlatformBehavior", "onUnload.小雪花icon卸载");
    }

    @Override // com.bytedance.android.live.broadcastgame.behavior.BaseToolbarInteractBehavior, X.AbstractC1799506uU, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        InterfaceC1463120o4J interfaceC1463120o4JBl1;
        InterfaceC1463120o4J interfaceC1463120o4JBl12;
        FragmentActivity fragmentActivity;
        C1860307Ag c1860307Ag;
        DataCenter dataCenterLIZ;
        DataCenter dataCenterLIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        this.f5727t = view;
        Context context = this.c;
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel = (LiveOpenFeaturePanelViewModel) ViewModelProviders.of(fragmentActivity).get(LiveOpenFeaturePanelViewModel.class);
            liveOpenFeaturePanelViewModel.getClass();
            liveOpenFeaturePanelViewModel.B = this;
            DataCenter dataCenter2 = this.d;
            if (dataCenter2 != null) {
                dataCenter2.observe("data_link_state", liveOpenFeaturePanelViewModel);
            }
            InterfaceC1462480o3H interfaceC1462480o3H = liveOpenFeaturePanelViewModel.B;
            if (interfaceC1462480o3H != null && (dataCenterLIZ2 = interfaceC1462480o3H.LIZ()) != null) {
                dataCenterLIZ2.observe("data_join_channel_finished", liveOpenFeaturePanelViewModel);
            }
            InterfaceC1464620o6j<InteractEntranceCell, ?> interfaceC1464620o6jDl1 = liveOpenFeaturePanelViewModel.dl1();
            if ((interfaceC1464620o6jDl1 instanceof C1860307Ag) && (c1860307Ag = (C1860307Ag) interfaceC1464620o6jDl1) != null) {
                InterfaceC1462480o3H interfaceC1462480o3H2 = liveOpenFeaturePanelViewModel.B;
                if (interfaceC1462480o3H2 != null) {
                    dataCenterLIZ = interfaceC1462480o3H2.LIZ();
                } else {
                    dataCenterLIZ = null;
                }
                c1860307Ag.LIZ = dataCenterLIZ;
            }
            C1462320o31 c1462320o31 = (C1462320o31) liveOpenFeaturePanelViewModel.z.getValue();
            List<InteractEntranceCell> cellList = C1462310o30.LIZIZ;
            c1462320o31.getClass();
            Intrinsics.checkNotNullParameter(cellList, "cellList");
            ((ArrayList) c1462320o31.LIZ).addAll(cellList);
            ((ArrayList) C1462310o30.LIZ).clear();
            ((ArrayList) cellList).clear();
            this.s = liveOpenFeaturePanelViewModel;
        }
        dataCenter.observe("cmd_live_toolbarmore_dialog_dismiss", this);
        dataCenter.observe("cmd_show_self_bubble_on_openplatform_behavior", this);
        dataCenter.observe("data_broadcast_game_list", this);
        dataCenter.observe("cmd_show_self_waiting_behavior", this);
        dataCenter.lambda$put$1("cmd_multi_interact_behavior_shown", Boolean.TRUE);
        C1447280nel c1447280nel = C1447280nel.LIZ;
        if (!c1447280nel.getValue().LIZIZ() && !c1447280nel.getValue().LIZ()) {
            LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel2 = this.s;
            if (liveOpenFeaturePanelViewModel2 != null && (interfaceC1463120o4JBl12 = liveOpenFeaturePanelViewModel2.bl1()) != null) {
                interfaceC1463120o4JBl12.LJFF();
            }
        } else {
            try {
                LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel3 = this.s;
                if (liveOpenFeaturePanelViewModel3 != null && (interfaceC1463120o4JBl1 = liveOpenFeaturePanelViewModel3.bl1()) != null) {
                    interfaceC1463120o4JBl1.LJFF();
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.o.beh.too12", "olo", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            }
        }
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.w = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.w;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.ANCHOR_COMMON_BUBBLE_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManager3 = this.w;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
        }
        ALogger.e("ToolbarOpenPlatformBehavior", "onLoad.小雪花icon可见");
        this.k.add(((InterfaceC1419010mvA) Single.timer(5L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJ((FragmentActivity) this.c))).LIZ(new AConsumerS281S0200000_30(this, view, 3)));
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C1462360o35.class).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 674), 304)), this.k);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToolbarOpenPlatformBehavior(Context context, DataCenter dataCenter, Function2 behaviorFactory, C078A createFactory) {
        super(context, dataCenter, createFactory);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(createFactory, "createFactory");
        Intrinsics.checkNotNullParameter(behaviorFactory, "behaviorFactory");
        this.q = behaviorFactory;
    }
}
