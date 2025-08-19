package com.bytedance.android.livesdk.interactivity.publicscreen.plugin;

import X.AbstractC1586720rHf;
import X.AbstractC1588240rK7;
import X.AnonymousClass0671;
import X.C04Y5;
import X.C1303410jui;
import X.C1586890rHw;
import X.C1586980rI5;
import X.C1586990rI6;
import X.C1587530rIy;
import X.C1587540rIz;
import X.C1588730rKu;
import X.C1590890rOO;
import X.C1596190rWw;
import X.C1596210rWy;
import X.C944880aaR;
import X.InterfaceC1162204Zt;
import X.InterfaceC1585630rFu;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.live.base.model.message.IAIAutoReplyMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessageKt;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.SchemaInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.entity.PublicScreenRichTextUtilsKt;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.AIAutoReplyPublicScreenPlugin;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class AIAutoReplyPublicScreenPlugin extends AbstractC1588240rK7 implements OnMessageListener {
    public static final /* synthetic */ int e = 0;
    public final DataCenter b;
    public final InterfaceC1591810rPs c;
    public final C1588730rKu d;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL = this.c.LJIIL();
        if (interfaceC1702406epLJIIL != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS889S0100000_5(this, 117));
        }
        C1588730rKu c1588730rKu = this.d;
        LJIILIIL(c1588730rKu.LIZ, c1588730rKu);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(final IMessage iMessage) {
        IRoom value;
        if (iMessage instanceof IAIAutoReplyMessage) {
            InteractivityMonitor.Event event = InteractivityMonitor.Event.AIAutoReplyMessageReceive;
            InterfaceC1162204Zt<IRoom> room = this.c.getRoom();
            if (room != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            C944880aaR.LIZ(event, value, 0);
            IText displayText = ((IAIAutoReplyMessage) iMessage).getDisplayText();
            if (displayText == null) {
                return;
            }
            C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
            C1586990rI6 c1586990rI6 = new C1586990rI6(0);
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            final C1586890rHw c1586890rHwLIZIZ = C1596210rWy.LIZIZ(displayText, c1587540rIzLIZ);
            C1586980rI5.LIZ(c1586890rHwLIZIZ, c1586990rI6);
            c1586890rHwLIZIZ.LIZIZ = new C1587530rIy(C1303410jui.LIZJ(), C1303410jui.LIZ());
            if (Intrinsics.areEqual(C04Y5.LIZ, Boolean.TRUE)) {
                c1586890rHwLIZIZ.LIZLLL(C1596190rWw.LJFF("\u200e"));
            }
            C1587540rIz c1587540rIzLIZ2 = C1590890rOO.LIZ();
            IPublicAreaCommon publicAreaCommon = IPublicScreenMessageKt.getPublicAreaCommon(iMessage);
            Intrinsics.checkNotNull(c1587540rIzLIZ2);
            c1586890rHwLIZIZ.LIZ(PublicScreenRichTextUtilsKt.LIZJ(publicAreaCommon, c1587540rIzLIZ2));
            AbstractC1586720rHf abstractC1586720rHf = new AbstractC1586720rHf(c1586890rHwLIZIZ, iMessage, this) { // from class: X.0rHk
                public final C1586730rHg LJIIL;
                public final PublicScreenConfig$MessageModelType LJIILIIL;
                public final IPublicAreaCommon LJIILJJIL;
                public final IBaseUser LJIILL;
                public PSMessageAction LJIILLIIL;
                public final C1588730rKu LJIIZILJ;
                public final boolean LJIJ;
                public final /* synthetic */ IMessage LJIJI;
                public final /* synthetic */ AIAutoReplyPublicScreenPlugin LJIJJ;

                @Override // X.AbstractC1588420rKP
                public final PSMessageAction LIZ() {
                    return this.LJIILLIIL;
                }

                @Override // X.AbstractC1586930rI0, X.AbstractC1588420rKP
                public final InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa> LIZIZ() {
                    return this.LJIIZILJ;
                }

                @Override // X.AbstractC1588420rKP
                public final IPublicAreaCommon LIZJ() {
                    return this.LJIILJJIL;
                }

                @Override // X.AbstractC1588420rKP
                public final boolean LJ() {
                    return this.LJIJ;
                }

                @Override // X.AbstractC1588420rKP
                public final PublicScreenConfig$MessageModelType LJFF() {
                    return this.LJIILIIL;
                }

                @Override // X.AbstractC1588420rKP
                public final IBaseUser LJI() {
                    return this.LJIILL;
                }

                @Override // X.AbstractC1586930rI0
                public final C1586730rHg LJIIJJI() {
                    return this.LJIIL;
                }

                @Override // X.AbstractC1586930rI0
                public final boolean LJIILIIL(View view) {
                    InterfaceC1702406ep<InterfaceC1577120r2B> interfaceC1702406epZW0;
                    InterfaceC1577120r2B value2;
                    InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
                    Intrinsics.checkNotNullParameter(view, "view");
                    C04YF c04yf = MiddlewareRoomContext.y8;
                    DataCenter dataCenter = this.LJIJJ.b;
                    c04yf.getClass();
                    MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
                    if (middlewareRoomContextLIZ != null && (interfaceC1702306eoIsAnchor = middlewareRoomContextLIZ.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                        return true;
                    }
                    AIAutoReplyPublicScreenPlugin aIAutoReplyPublicScreenPlugin = this.LJIJJ;
                    String schema = ((IAIAutoReplyMessage) this.LJIJI).getSchema();
                    aIAutoReplyPublicScreenPlugin.getClass();
                    InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
                    if (interfaceC1583400rCJLJ != null && (interfaceC1702406epZW0 = interfaceC1583400rCJLJ.ZW0()) != null && (value2 = interfaceC1702406epZW0.getValue()) != null) {
                        value2.LIZJ(schema, "live_screen_message");
                    }
                    C1577640r31.LIZ("long_click", "other", ((IAIAutoReplyMessage) this.LJIJI).getTag());
                    return true;
                }

                @Override // X.AbstractC1586930rI0
                public final boolean LJIILJJIL(View view, InterfaceC1581150r8g interfaceC1581150r8g) {
                    String strGenerateSession;
                    IRoom value2;
                    String requestId;
                    IRoom value3;
                    String requestId2;
                    Intrinsics.checkNotNullParameter(view, "view");
                    if (!(interfaceC1581150r8g instanceof InterfaceC1586860rHt)) {
                        return false;
                    }
                    InterfaceC1586860rHt interfaceC1586860rHt = (InterfaceC1586860rHt) interfaceC1581150r8g;
                    SchemaInfo schemaInfoLIZIZ = interfaceC1586860rHt.LIZIZ();
                    AIAutoReplyPublicScreenPlugin aIAutoReplyPublicScreenPlugin = this.LJIJJ;
                    IMessage iMessage2 = this.LJIJI;
                    String str = schemaInfoLIZIZ.a;
                    aIAutoReplyPublicScreenPlugin.getClass();
                    if (Intrinsics.areEqual("ai_reply_goods_link", str) && schemaInfoLIZIZ.getSchemaUrl() != null) {
                        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(IBaseLiveActionHandler.class);
                        if (iBaseLiveActionHandler != null) {
                            Context context = view.getContext();
                            String schemaUrl = schemaInfoLIZIZ.getSchemaUrl();
                            String string = "";
                            if (schemaUrl != null) {
                                HashMap<String, String> map = new HashMap<>();
                                ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(Room.class);
                                ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
                                if (filter != null) {
                                    if (filter.getMap().containsKey("room_id")) {
                                        String str2 = filter.getMap().get("room_id");
                                        if (str2 == null) {
                                            str2 = "";
                                        }
                                        map.put("room_id", str2);
                                    }
                                    if (filter.getMap().containsKey("anchor_id")) {
                                        String str3 = filter.getMap().get("anchor_id");
                                        if (str3 == null) {
                                            str3 = "";
                                        }
                                        map.put("anchor_id", str3);
                                    }
                                }
                                if (filter2 != null) {
                                    if (filter2.getMap().containsKey("enter_from_merge")) {
                                        String str4 = filter2.getMap().get("enter_from_merge");
                                        if (str4 == null) {
                                            str4 = "";
                                        }
                                        map.put("enter_from_merge", str4);
                                    }
                                    if (filter2.getMap().containsKey("enter_method")) {
                                        String str5 = filter2.getMap().get("enter_method");
                                        if (str5 == null) {
                                            str5 = "";
                                        }
                                        map.put("enter_method", str5);
                                    }
                                    if (filter2.getMap().containsKey("action_type")) {
                                        String str6 = filter2.getMap().get("action_type");
                                        if (str6 == null) {
                                            str6 = "";
                                        }
                                        map.put("action_type", str6);
                                    }
                                    if (filter2.getMap().containsKey("video_id")) {
                                        String str7 = filter2.getMap().get("video_id");
                                        if (str7 == null) {
                                            str7 = "";
                                        }
                                        map.put("video_id", str7);
                                    }
                                }
                                InterfaceC1162204Zt<IRoom> room2 = aIAutoReplyPublicScreenPlugin.c.getRoom();
                                if (room2 != null && (value2 = room2.getValue()) != null && (requestId = value2.getRequestId()) != null && requestId.length() > 0) {
                                    InterfaceC1162204Zt<IRoom> room3 = aIAutoReplyPublicScreenPlugin.c.getRoom();
                                    if (room3 != null && (value3 = room3.getValue()) != null && (requestId2 = value3.getRequestId()) != null) {
                                        string = requestId2;
                                    }
                                    map.put("request_id", string);
                                }
                                String creativeId = LiveAdLog.inst().getCreativeId();
                                if (creativeId != null) {
                                    map.put("cid", creativeId);
                                }
                                Uri.Builder builderBuildUpon = Uri.parse(schemaUrl).buildUpon();
                                IMiddlewareHostAction iMiddlewareHostAction = (IMiddlewareHostAction) ServiceManager.getService(IMiddlewareHostAction.class);
                                if (iMiddlewareHostAction != null) {
                                    strGenerateSession = iMiddlewareHostAction.generateSession(map);
                                } else {
                                    strGenerateSession = null;
                                }
                                string = builderBuildUpon.appendQueryParameter("trace_session_id", strGenerateSession).build().toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                            }
                            iBaseLiveActionHandler.handle(context, string);
                        }
                        C1577640r31.LIZ("click", "card", ((IAIAutoReplyMessage) iMessage2).getTag());
                        return true;
                    }
                    if (Intrinsics.areEqual("ai_reply_pic", schemaInfoLIZIZ.a)) {
                        C1577640r31.LIZ("click", "pic", ((IAIAutoReplyMessage) iMessage2).getTag());
                    } else {
                        C1577640r31.LIZ("click", "other", ((IAIAutoReplyMessage) iMessage2).getTag());
                    }
                    C1590930rOS.LIZ(interfaceC1586860rHt);
                    return true;
                }

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    this.LJIJI = iMessage;
                    this.LJIJJ = this;
                    IAIAutoReplyMessage iAIAutoReplyMessage = (IAIAutoReplyMessage) iMessage;
                    super(iAIAutoReplyMessage);
                    this.LJIIL = new C1586730rHg(c1586890rHwLIZIZ, false, false);
                    this.LJIILIIL = PublicScreenConfig$MessageModelType.AI_AUTO_REPLY;
                    this.LJIILJJIL = IPublicScreenMessageKt.getPublicAreaCommon(iMessage);
                    this.LJIILL = iAIAutoReplyMessage.getUserInMessage();
                    this.LJIILLIIL = PSMessageAction.CHAT;
                    this.LJIIZILJ = this.d;
                    Boolean value2 = new SSettingKey<Boolean>() { // from class: X.0OoF
                        {
                            Boolean bool = Boolean.FALSE;
                        }
                    }.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    this.LJIJ = value2.booleanValue();
                }

                @Override // X.AbstractC1586930rI0
                public final void LJIIL(View view, InterfaceC1586920rHz interfaceC1586920rHz, InterfaceC1385405Np interfaceC1385405Np) {
                    InterfaceC1702406ep<InterfaceC1577120r2B> interfaceC1702406epZW0;
                    InterfaceC1577120r2B value2;
                    InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
                    Intrinsics.checkNotNullParameter(view, "view");
                    C04YF c04yf = MiddlewareRoomContext.y8;
                    DataCenter dataCenter = this.LJIJJ.b;
                    c04yf.getClass();
                    MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(0L, dataCenter);
                    if (middlewareRoomContextLIZ != null && (interfaceC1702306eoIsAnchor = middlewareRoomContextLIZ.isAnchor()) != null && interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
                        return;
                    }
                    AIAutoReplyPublicScreenPlugin aIAutoReplyPublicScreenPlugin = this.LJIJJ;
                    String schema = ((IAIAutoReplyMessage) this.LJIJI).getSchema();
                    aIAutoReplyPublicScreenPlugin.getClass();
                    InterfaceC1583400rCJ interfaceC1583400rCJLJ = C1578090r3k.LJ();
                    if (interfaceC1583400rCJLJ != null && (interfaceC1702406epZW0 = interfaceC1583400rCJLJ.ZW0()) != null && (value2 = interfaceC1702406epZW0.getValue()) != null) {
                        value2.LIZJ(schema, "live_screen_message");
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C1587060rID.LIZ(linkedHashMap, this.LJIJI);
                    C1587060rID.LIZIZ(this.LJIJI.getMessageMethod(), "business", linkedHashMap);
                    C1577640r31.LIZ("click", "other", ((IAIAutoReplyMessage) this.LJIJI).getTag());
                }
            };
            InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL = LJIILJJIL();
            if (interfaceC1585630rFuLJIILJJIL != null) {
                interfaceC1585630rFuLJIILJJIL.Y8(abstractC1586720rHf);
            }
        }
    }

    public AIAutoReplyPublicScreenPlugin(InterfaceC1591810rPs roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = dataCenter;
        this.c = roomContext;
        this.d = new C1588730rKu();
    }
}
