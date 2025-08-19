package X;

import Y.AConsumerS94S0100000_6;
import android.text.SpannableString;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.ILinkRoomFightUpdateContent;
import com.bytedance.android.live.base.model.message.ILinkMicTeamFightFinishContent;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.dialog.TalkRoomFeedbackDialog;
import com.bytedance.android.live.liveinteract.multiscene.ILinkMicTeamFightInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.dynamic.DynamicLinkRoomFightWidget$initDataContext$pair$1;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicGuideMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IRoomLinkerContentBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.IPlayModeGuideBubbleContent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.FinishReason;
import com.bytedance.android.livesdkapi.depend.model.live.linker.FinishType;
import com.bytedance.android.livesdkapi.depend.model.live.linker.StartType;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0BwN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308520BwN extends AbstractC307930BvQ implements InterfaceC308280Bvz, OnMessageListener {
    public final String a = "[LinkRoomFight]DynamicLinkRoomFightWidget";
    public ILinkMicTeamFightInfo b;
    public ILinkMicTeamFightFinishContent c;
    public IMessageManager d;
    public LinkRoomFightContext e;
    public final CompositeDisposable f;
    public C308570BwS g;

    public final boolean Jg(int i) {
        return i == 2 || i == 3 || i == 5;
    }

    @Override // X.InterfaceC307520Bul
    public final ArrayList<C307490Bui> getIncompatibleSourceList() {
        return null;
    }

    @Override // X.AbstractC307930BvQ, X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStartPlayMode(HashMap<String, Object> map) {
    }

    @Override // X.InterfaceC308280Bvz
    public final ILinkMicTeamFightInfo LLIIL() {
        return this.b;
    }

    @Override // X.InterfaceC308280Bvz
    public final C308570BwS p8() {
        return this.g;
    }

    @Override // X.InterfaceC307520Bul
    public final boolean isOpen() {
        return LLLLIL();
    }

    public final LinkRoomFightContext Ig() {
        LinkRoomFightContext linkRoomFightContext = this.e;
        if (linkRoomFightContext != null) {
            return linkRoomFightContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("linkRoomFightContext");
        return null;
    }

    public C308520BwN() {
        C2131508Go c2131508Go = StartType.Companion;
        this.f = new CompositeDisposable();
    }

    @Override // X.InterfaceC308280Bvz
    public final boolean LLLZI() {
        Object[] objArr = (Object[]) C0Q6W.j0.getValue(null, C0Q6W.LIZ[293]);
        if (objArr != null) {
            return ArraysKt___ArraysKt.contains((Integer[]) objArr, Integer.valueOf(C309430Bxq.LJ()));
        }
        return false;
    }

    @Override // X.InterfaceC307520Bul
    public final C307420Bub getPlayModeInfo() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1194c5);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return new C307420Bub(16, strLJJIII);
    }

    @Override // X.InterfaceC308280Bvz
    public final boolean LLLLIL() {
        IInteractService iInteractService;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        if (C309430Bxq.LJ() == 16 || ((iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null && interfaceC314510CEkDynamicService.n5("room_battle"))) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC308280Bvz
    public final boolean n() {
        boolean z;
        boolean z2;
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        if (C309430Bxq.LJ() == 16) {
            z = true;
        } else {
            z = false;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null && interfaceC314510CEkDynamicService.n5("room_battle")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z && !z2) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        super.onDestroy();
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC314510CEkDynamicService.i2("room_battle");
        }
        C308570BwS c308570BwS = this.g;
        if (c308570BwS != null) {
            c308570BwS.Zk1("onDestroy");
        }
        if (LLLLIL()) {
            if (!C307660Buz.LIZLLL()) {
                if (C0C7H.LJIIJ().LJIIL()) {
                    C308540BwP.LJFF(this.b);
                }
                C308540BwP.LJI(this.b);
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LJJJLZIJ();
            } else {
                C308540BwP.LIZJ(this.c);
            }
        }
        this.f.dispose();
        IMessageManager iMessageManager = this.d;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // X.AbstractC307930BvQ, X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC314510CEk interfaceC314510CEkDynamicService;
        super.onCreate();
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager");
        this.d = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.LINKER.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.d;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.LINK_MIC_PROFIT.getIntType(), this);
        }
        IMessageManager iMessageManager3 = this.d;
        if (iMessageManager3 != null) {
            iMessageManager3.addMessageListener(MessageType.LINK_MIC_GUIDE_MESSAGE.getIntType(), this);
        }
        Pair pairLIZ = C183P.LIZ(DynamicLinkRoomFightWidget$initDataContext$pair$1.INSTANCE);
        LinkRoomFightContext linkRoomFightContext = (LinkRoomFightContext) pairLIZ.getFirst();
        ((InterfaceC1702506eq) linkRoomFightContext.c.LIZ(linkRoomFightContext, LinkRoomFightContext.j[0])).LIZLLL(this);
        linkRoomFightContext.b = true;
        C183Q.LIZ(InterfaceC308700Bwf.class, linkRoomFightContext);
        this.f.add((Disposable) pairLIZ.getSecond());
        this.e = linkRoomFightContext;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
            interfaceC314510CEkDynamicService.Z0("room_battle", new InterfaceC668180Q2r() { // from class: X.0BwO
                /* JADX WARN: Removed duplicated region for block: B:77:0x01c8 A[PHI: r0
                  0x01c8: PHI (r0v76 X.0BzE) = (r0v75 X.0BzE), (r0v77 X.0BzE) binds: [B:76:0x01c6, B:72:0x01b5] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // X.InterfaceC668180Q2r
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(com.google.gson.JsonObject r16) {
                    /*
                        Method dump skipped, instructions count: 699
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C308530BwO.LIZ(com.google.gson.JsonObject):void");
                }
            });
        }
        AbstractC307990BvW abstractC307990BvWLJLLLL = getStore().LJLLLL(C306860Bth.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bto
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                InterfaceC307540Bun store2 = this.LIZ.getStore();
                if (store2 != null) {
                    store2.onDestory();
                }
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C308670Bwc.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Ben
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Map map;
                String str;
                String str2;
                String str3;
                String str4;
                String str5;
                Intrinsics.checkNotNullParameter(store, "store");
                if (obj == null) {
                    return;
                }
                String str6 = null;
                if (obj instanceof Map) {
                    map = (Map) obj;
                } else {
                    map = null;
                }
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("type", "open_icon_click");
                JsonObject jsonObject2 = new JsonObject();
                if (map != null) {
                    str = (String) map.get("request_page");
                } else {
                    str = null;
                }
                jsonObject2.addProperty("request_page", str);
                if (map != null) {
                    str2 = (String) map.get("request_source");
                } else {
                    str2 = null;
                }
                jsonObject2.addProperty("request_source", str2);
                if (map != null) {
                    str3 = (String) map.get("match_type");
                } else {
                    str3 = null;
                }
                jsonObject2.addProperty("match_type", str3);
                JsonObject jsonObject3 = new JsonObject();
                if (map != null) {
                    str4 = (String) map.get("request_page");
                } else {
                    str4 = null;
                }
                jsonObject3.addProperty("request_page", str4);
                if (map != null) {
                    str5 = (String) map.get("request_source");
                } else {
                    str5 = null;
                }
                jsonObject3.addProperty("request_source", str5);
                if (map != null) {
                    str6 = (String) map.get("match_type");
                }
                jsonObject3.addProperty("match_type", str6);
                jsonObject2.add("params", jsonObject3);
                jsonObject.add(MiPushMessage.KEY_EXTRA, jsonObject2);
                this.LIZ.Kg(jsonObject, "playmode_action");
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(C297470BeY.LIZIZ, new InterfaceC308020BvZ() { // from class: X.0Bem
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                if (obj == null) {
                    return;
                }
                C297430BeU c297430BeU = (C297430BeU) obj;
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("type", "open_icon_click");
                JsonObject jsonObject2 = new JsonObject();
                jsonObject2.addProperty("request_page", c297430BeU.LIZ);
                jsonObject2.addProperty("source", c297430BeU.LIZIZ);
                jsonObject.add(MiPushMessage.KEY_EXTRA, jsonObject2);
                this.LIZ.Kg(jsonObject, "playmode_action");
            }
        });
        abstractC307990BvWLJLLLL.LJLLLL(new C0CAT() { // from class: X.0Bwd
        }, new InterfaceC308020BvZ() { // from class: X.0BwV
            @Override // X.InterfaceC308020BvZ
            public final void LIZ(AbstractC307990BvW store, Object obj) {
                Intrinsics.checkNotNullParameter(store, "store");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livelinksdk.model.Region");
                LinkRoomFightContext.i.getClass();
                C308710Bwg.LIZJ((C641740OzZ) obj, false);
            }
        });
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C308370Bw8.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 340), 163));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.f.add(disposableSubscribe);
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        this.g = new C308570BwS(DataCenterMiddlewareExKt.middlewareRoom(dataCenter), dataCenter);
    }

    @Override // X.InterfaceC307520Bul
    public final void tryStopPlayMode(HashMap<String, Object> map) {
        FinishType finishType = (FinishType) map.get("finishType");
        FinishReason finishReason = (FinishReason) map.get("finishReason");
        if (finishType != null && finishReason != null) {
            JsonObject jsonObject = new JsonObject();
            jsonObject.addProperty("finish_type", Integer.valueOf(finishType.getValue()));
            jsonObject.addProperty(MiPushCommandMessage.KEY_REASON, Integer.valueOf(finishReason.getValue()));
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            jsonObject.addProperty("room_id", Long.valueOf(DataCenterMiddlewareExKt.middlewareRoom(dataCenter).getId()));
            Kg(jsonObject, "playmode_request_api_end");
            ALogger.i(this.a, "LinkRoomFight.Request.Finish.Send");
        }
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [T, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand] */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IPlayModeGuideBubbleContent playModeGuideBubbleContent;
        final IPlayModeGuideBubbleContent playModeGuideBubbleContent2;
        boolean z;
        Map<Long, IRoomLinkerContentBridge> linkerContentMap = null;
        if (iMessage instanceof ILinkerMessageBridge) {
            ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) iMessage;
            if (iLinkerMessageBridge.getType() == 41) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("静音消息更新 linkermap ");
                ILinkRoomFightUpdateContent linkerCrossRoomUpdateContentExt = iLinkerMessageBridge.getLinkerCrossRoomUpdateContentExt();
                if (linkerCrossRoomUpdateContentExt != null) {
                    linkerContentMap = linkerCrossRoomUpdateContentExt.getLinkerContentMap();
                }
                sb.append(linkerContentMap);
                ALogger.d("link_room_fight", StringBuilderCache.release(sb));
                ILinkRoomFightUpdateContent linkerCrossRoomUpdateContentExt2 = iLinkerMessageBridge.getLinkerCrossRoomUpdateContentExt();
                if (linkerCrossRoomUpdateContentExt2 != null) {
                    C0C58.LJIIL().LJIILLIIL(linkerCrossRoomUpdateContentExt2.getLinkerContentMap());
                    LinkRoomFightContext linkRoomFightContextIg = Ig();
                    ((InterfaceC1162304Zu) linkRoomFightContextIg.f.LIZ(linkRoomFightContextIg, LinkRoomFightContext.j[3])).setValue(linkerCrossRoomUpdateContentExt2);
                    return;
                }
                return;
            }
            return;
        }
        if (!(iMessage instanceof ILinkMicGuideMessageBridge)) {
            return;
        }
        ILinkMicGuideMessageBridge iLinkMicGuideMessageBridge = (ILinkMicGuideMessageBridge) iMessage;
        if (iLinkMicGuideMessageBridge.getGuidelineType() != 13 || (playModeGuideBubbleContent = iLinkMicGuideMessageBridge.getPlayModeGuideBubbleContent()) == null || playModeGuideBubbleContent.getPlayMode() != 16 || (playModeGuideBubbleContent2 = iLinkMicGuideMessageBridge.getPlayModeGuideBubbleContent()) == null) {
            return;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (playModeGuideBubbleContent2.getEnhanceType() == ILinkMicGuideMessageBridge.BubbleEnhanceType.TEXT_AND_SCHEMA.getValue()) {
            Map<String, String> extra = playModeGuideBubbleContent2.getExtra();
            if (extra != null) {
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LLIFFJFJJ(extra);
                C306480Bt5.h.getClass();
                InterfaceC306640BtL interfaceC306640BtLLJI = C306470Bt4.LJI();
                if (interfaceC306640BtLLJI != null && interfaceC306640BtLLJI.isTeamFightShowing()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    extra.put("play_mode", "grouppk");
                } else {
                    InterfaceC306190Bsc interfaceC306190BscLIZ = C306470Bt4.LIZ();
                    if (interfaceC306190BscLIZ != null && interfaceC306190BscLIZ.k3()) {
                        extra.put("play_mode", "bomb");
                    } else {
                        InterfaceC309410Bxo interfaceC309410BxoLJIIL = C1635900sYz.LJIIL();
                        if (interfaceC309410BxoLJIIL != null && interfaceC309410BxoLJIIL.Q31()) {
                            extra.put("play_mode", "gift_vote");
                        }
                    }
                }
                extra.put("location_from", "bottom");
            }
            if (playModeGuideBubbleContent2.getRichText() == null) {
                return;
            }
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            IText richText = playModeGuideBubbleContent2.getRichText();
            Intrinsics.checkNotNull(richText);
            c1596210rWy.LJ(richText, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.0BwR
                @Override // X.InterfaceC1596470rXO
                public final void LIZ(IImageModel model) {
                    Intrinsics.checkNotNullParameter(model, "model");
                }

                /* JADX WARN: Type inference failed for: r5v0, types: [T, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand] */
                @Override // X.InterfaceC1596470rXO
                public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                    Intrinsics.checkNotNullParameter(spannable, "spannable");
                    Intrinsics.checkNotNullParameter(info, "info");
                    if (this.LIZ.isDestroyed) {
                        return;
                    }
                    objectRef.element = new IconBubbleCommand(null, playModeGuideBubbleContent2.getRichText(), playModeGuideBubbleContent2.getSchema(), 10, null, null, 1, 0, playModeGuideBubbleContent2.getExtra(), 1, null, null, null);
                    IconBubbleCommand iconBubbleCommand = objectRef.element;
                    if (iconBubbleCommand != null) {
                        iconBubbleCommand.LJIILIIL = spannable;
                    }
                    if (C307660Buz.LIZLLL()) {
                        if (C309360Bxj.LIZLLL()) {
                            this.LIZ.dataCenter.lambda$put$1("cmd_show_self_bubble_on_room_link", objectRef.element);
                            return;
                        } else if (playModeGuideBubbleContent2.getAnchorShowPosition() == 1) {
                            this.LIZ.dataCenter.lambda$put$1("cmd_show_self_bubble_on_scene_game", objectRef.element);
                            return;
                        } else {
                            this.LIZ.dataCenter.lambda$put$1("cmd_show_self_bubble_on_openplatform_behavior", objectRef.element);
                            return;
                        }
                    }
                    if (!((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                        return;
                    }
                    C1673506aA.LJFF().LIZLLL(ToolbarButton.MORE, objectRef.element);
                }
            });
            return;
        }
        if (!LLLZI()) {
            return;
        }
        objectRef.element = new IconBubbleCommand(playModeGuideBubbleContent2.getToast(), null, null, 5, null, null, 1001, 0, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, "room_grouppk")), 1, null, null, null);
        if (playModeGuideBubbleContent2.getAnchorShowPosition() == 2) {
            this.dataCenter.lambda$put$1("cmd_show_self_bubble_on_room_link", objectRef.element);
        } else {
            this.dataCenter.lambda$put$1("cmd_show_self_bubble_on_openplatform_behavior", objectRef.element);
        }
    }

    public final void Kg(JsonObject jsonObject, String str) {
        InterfaceC314510CEk interfaceC314510CEkDynamicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicService();
        if (interfaceC314510CEkDynamicService != null) {
            interfaceC314510CEkDynamicService.X3("room_battle", jsonObject, str, false);
        }
    }

    @Override // X.InterfaceC308280Bvz
    public final void qa(String type, JsonObject extra, C0Q39 c0q39) {
        String asString;
        String asString2;
        String asString3;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (Intrinsics.areEqual(type, "show_feedback_reply_room_battle")) {
            ILinkMicTeamFightInfo iLinkMicTeamFightInfo = this.b;
            C0C7K c0c7k = TalkRoomFeedbackDialog.Companion;
            boolean zLIZLLL = C307660Buz.LIZLLL();
            DataCenter dataCenter = this.dataCenter;
            C308890Bwy c308890Bwy = new C308890Bwy("您提前结束本场跨房玩法的原因是？", "感谢您的反馈，我们将致力于提升您的体验", "本次跨房玩法中，你是否遇到了以下问题：");
            C308580BwT c308580BwT = new C308580BwT(iLinkMicTeamFightInfo, Ig().al1().getValue());
            c0c7k.getClass();
            C1408090mdY.LIZ(this.context, C0C7K.LIZ(16, zLIZLLL, "finish", null, null, dataCenter, true, c308890Bwy, 16, c308580BwT));
        } else if (Intrinsics.areEqual(type, "lifecycle")) {
            String str = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleLynxCmd.");
            sb.append(type);
            sb.append(",extra:");
            sb.append(extra);
            ALogger.i(str, StringBuilderCache.release(sb));
            JsonElement jsonElement = extra.get("kind");
            if (jsonElement != null) {
                asString = jsonElement.getAsString();
            } else {
                asString = null;
            }
            JsonElement jsonElement2 = extra.get("lifecycle");
            if (jsonElement2 != null) {
                asString2 = jsonElement2.getAsString();
            } else {
                asString2 = null;
            }
            JsonElement jsonElement3 = extra.get("is_link_room");
            if (jsonElement3 != null) {
                asString3 = jsonElement3.getAsString();
            } else {
                asString3 = null;
            }
            String str2 = this.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleLynxCmd.isLinkRoomOpen:");
            sb2.append(asString3);
            ALogger.i(str2, StringBuilderCache.release(sb2));
            if (asString3 != null) {
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LJIILLIIL = asString3;
            }
            if (Intrinsics.areEqual(asString, "link")) {
                if (Intrinsics.areEqual(asString2, "onStart")) {
                    if (C307660Buz.LIZLLL()) {
                        TalkRoomLogUtils talkRoomLogUtils2 = TalkRoomLogUtils.LIZ;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
                        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
                        TalkRoomLogUtils.LLFF(linkedHashMap);
                        linkedHashMap.put("play_mode", "link_room");
                        linkedHashMap.put("source", "link_setting_panel");
                        linkedHashMap.put("is_link_room", TalkRoomLogUtils.LJIILLIIL);
                        C308540BwP.LIZIZ(linkedHashMap, false);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_open_success", linkedHashMap, IRoom.class);
                    } else {
                        TalkRoomLogUtils talkRoomLogUtils3 = TalkRoomLogUtils.LIZ;
                        TalkRoomLogUtils.LJIJ = System.currentTimeMillis();
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap2);
                        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap2);
                        TalkRoomLogUtils.LLFF(linkedHashMap2);
                        linkedHashMap2.put("play_mode", "link_room");
                        linkedHashMap2.put("is_link_room", TalkRoomLogUtils.LJIILLIIL);
                        TalkRoomLogUtils.LLIFFJFJJ(linkedHashMap2);
                        C308540BwP.LIZIZ(linkedHashMap2, false);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_playmode_room_watch", linkedHashMap2, IRoom.class);
                    }
                } else if (Intrinsics.areEqual(asString2, "onEnd")) {
                    if (C307660Buz.LIZLLL()) {
                        TalkRoomLogUtils talkRoomLogUtils4 = TalkRoomLogUtils.LIZ;
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap3);
                        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap3);
                        TalkRoomLogUtils.LLFF(linkedHashMap3);
                        linkedHashMap3.put("play_mode", "link_room");
                        linkedHashMap3.put("source", "link_setting_panel");
                        linkedHashMap3.put("is_link_room", TalkRoomLogUtils.LJIILLIIL);
                        C308540BwP.LIZIZ(linkedHashMap3, true);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_over", linkedHashMap3, IRoom.class);
                    } else {
                        TalkRoomLogUtils talkRoomLogUtils5 = TalkRoomLogUtils.LIZ;
                        TalkRoomLogUtils.LJJJLZIJ();
                    }
                }
            } else if (Intrinsics.areEqual(asString, "pk") && Intrinsics.areEqual(asString2, "onStart") && asString3 != null) {
                TalkRoomLogUtils talkRoomLogUtils6 = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LJIILLIIL = asString3;
            }
        }
        c0q39.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "use dynamic", null);
    }
}
