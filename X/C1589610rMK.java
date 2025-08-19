package X;

import com.bytedance.android.live.base.model.message.IAIAutoReplyMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.IWidget;
import com.bytedance.android.livesdk.interactivity.api.monitor.InteractivityMonitor;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.bytedance.android.livesdk.interactivity.utils.PublicScreenMessageMonitor;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdk.utils.condition.base.ConditionConstant$ConditionType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rMK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589610rMK implements InterfaceC1589690rMS {
    public static final C1589610rMK LIZ = new C1589610rMK();
    public static final List<InterfaceC1589690rMS> LIZIZ;

    @Override // X.InterfaceC1589690rMS
    public final void LJFF() {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJFF();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "ovholcfin1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIL() {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIIL();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "ovholc", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    static {
        Boolean value = C1589880rMl.LIZ.getValue();
        ArrayList arrayList = new ArrayList();
        LIZIZ = arrayList;
        arrayList.add(TextMessageTracer.LIZ);
        arrayList.add(C1590570rNs.LIZ);
        arrayList.add(new InterfaceC1589690rMS() { // from class: X.0r45
            @Override // X.InterfaceC1589690rMS
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LIZJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LIZLLL(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJFF() {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJII(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIIIZZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIIZ(IMessage iMessage) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIJJI(IMessage iMessage) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIL() {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIILIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIILL(IMessage iMessage) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIILLIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
                RxBus.LIZJ().LIZ(new C1683206bj(ConditionConstant$ConditionType.SHOW_COMMENT));
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIZILJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
                RxBus.LIZJ().LIZ(new C1683206bj(ConditionConstant$ConditionType.SHOW_COMMENT));
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJI(IWidget iWidget, String str) {
                C1578290r44.LIZIZ(iWidget, str);
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIILJJIL(IWidget widget, IRoom room, C1578230r3y c1578230r3y) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intrinsics.checkNotNullParameter(room, "room");
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIJI(TextMessageWidget textMessageWidget, IRoom iRoom, boolean z, boolean z2, InterfaceC1578220r3x interfaceC1578220r3x) {
                C1578290r44.LIZ(textMessageWidget, iRoom, interfaceC1578220r3x);
            }
        });
        if (new SettingKey<Boolean>() { // from class: X.081V
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue()) {
            arrayList.add(PublicScreenMessageMonitor.LIZ);
        }
        arrayList.add(C1591350rP8.LIZ);
        if (value.booleanValue()) {
            arrayList.add(C1578280r43.LIZ);
        }
        arrayList.add(new InterfaceC1589690rMS() { // from class: X.0r46
            @Override // X.InterfaceC1589690rMS
            public final void LIZ(int i) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LIZLLL(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJFF() {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJII(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIIZ(IMessage iMessage) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIJJI(IMessage iMessage) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIL() {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIILIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIILL(IMessage iMessage) {
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIZILJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
            }

            public static boolean LJIJJ(AbstractC1587520rIx abstractC1587520rIx) {
                if ((abstractC1587520rIx instanceof C1588430rKQ) && ((C1588430rKQ) abstractC1587520rIx).LJJIJIIJI.LJFF() == PublicScreenConfig$MessageModelType.AI_AUTO_REPLY) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC1589690rMS
            public final void LIZJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
                if (LJIJJ(abstractC1587520rIx)) {
                    C944880aaR.LIZ(InteractivityMonitor.Event.AIAutoReplyMessageShowStatus, null, 3);
                }
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIIIIZZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
                if (LJIJJ(abstractC1587520rIx)) {
                    C944880aaR.LIZ(InteractivityMonitor.Event.AIAutoReplyMessageShowStatus, null, 0);
                }
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
                if (LJIJJ(abstractC1587520rIx)) {
                    C944880aaR.LIZ(InteractivityMonitor.Event.AIAutoReplyMessageShowStatus, null, 2);
                }
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIILLIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
                Map<String, String> tag;
                IMiddlewareUserCenter iMiddlewareUserCenterUser;
                String currentUserIdStr;
                AbstractC1586720rHf abstractC1586720rHf;
                IAIAutoReplyMessage iAIAutoReplyMessage;
                if (LJIJJ(abstractC1587520rIx)) {
                    if (abstractC1587520rIx != null) {
                        AbstractC1588420rKP abstractC1588420rKPLJIJJ = abstractC1587520rIx.LJIJJ();
                        if ((abstractC1588420rKPLJIJJ instanceof AbstractC1586720rHf) && (abstractC1586720rHf = (AbstractC1586720rHf) abstractC1588420rKPLJIJJ) != null && (iAIAutoReplyMessage = abstractC1586720rHf.LJIIJJI) != null) {
                            tag = iAIAutoReplyMessage.getTag();
                        } else {
                            tag = null;
                        }
                        HashMap map = new HashMap();
                        String str = "";
                        if (tag != null) {
                            for (Map.Entry<String, String> entry : tag.entrySet()) {
                                String key = entry.getKey();
                                if (key != null) {
                                    String value2 = entry.getValue();
                                    if (value2 == null) {
                                        value2 = "";
                                    }
                                    map.put(key, value2);
                                }
                            }
                        }
                        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
                            str = currentUserIdStr;
                        }
                        map.put("user_id", str);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_ai_qa_screen_message_show", map, IRoom.class, C274780Aj3.class);
                        C1577640r31.LIZIZ("live_screen_message");
                        C944880aaR.LIZ(InteractivityMonitor.Event.AIAutoReplyTrackReport, null, 0);
                        RxBus.LIZJ().LIZ(new Object() { // from class: X.0Urn
                        });
                    }
                    C944880aaR.LIZ(InteractivityMonitor.Event.AIAutoReplyMessageShowStatus, null, 1);
                }
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJI(IWidget iWidget, String str) {
                C1578290r44.LIZIZ(iWidget, str);
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIILJJIL(IWidget widget, IRoom room, C1578230r3y c1578230r3y) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                Intrinsics.checkNotNullParameter(room, "room");
            }

            @Override // X.InterfaceC1589690rMS
            public final void LJIJI(TextMessageWidget textMessageWidget, IRoom iRoom, boolean z, boolean z2, InterfaceC1578220r3x interfaceC1578220r3x) {
                C1578290r44.LIZ(textMessageWidget, iRoom, interfaceC1578220r3x);
            }
        });
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZ(int i) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZ(i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omevtyer", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZIZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1589690rMS) it.next()).LIZIZ(abstractC1587520rIx);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omedis9bint5", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZJ(abstractC1587520rIx);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omedis9boveti", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LIZLLL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZLLL(abstractC1587520rIx);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omebifin1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJ(abstractC1587520rIx);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omedis9bsco", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJII(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJII(abstractC1587520rIx);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omebi", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIIZZ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1589690rMS) it.next()).LJIIIIZZ(abstractC1587520rIx);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omeatpub1scr", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIIZ(IMessage iMessage) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIIIZ(iMessage);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "olivmedis9bpri5fil", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIIJ(abstractC1587520rIx);
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omeadd4tbuf", "java/lang/RuntimeException", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIJJI(IMessage iMessage) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIIJJI(iMessage);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "olivmedis9bcon35", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIILIIL(abstractC1587520rIx);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omedis9bfol1str3", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILL(IMessage iMessage) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIILL(iMessage);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "olivmerec3", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILLIIL(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIILLIIL(abstractC1587520rIx);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omesho10inli", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIIZILJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1589690rMS) it.next()).LJIIZILJ(abstractC1587520rIx);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omesinfol1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJ(AbstractC1587520rIx<?> abstractC1587520rIx) {
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIJ(abstractC1587520rIx);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "omedis9bbuflim", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJI(IWidget widget, String cause) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(cause, "cause");
        Iterator<InterfaceC1589690rMS> it = LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJI(widget, cause);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "ocom2vvissta1cha1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIILJJIL(IWidget widget, IRoom room, C1578230r3y c1578230r3y) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1589690rMS) it.next()).LJIILJJIL(widget, room, c1578230r3y);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "ocom2unl6", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }

    @Override // X.InterfaceC1589690rMS
    public final void LJIJI(TextMessageWidget widget, IRoom room, boolean z, boolean z2, InterfaceC1578220r3x publicScreenData) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(publicScreenData, "publicScreenData");
        Iterator it = ((ArrayList) LIZIZ).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC1589690rMS) it.next()).LJIJI(widget, room, z, z2, publicScreenData);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.ut.tex1", "ocom2loa2", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("TextMessageMonitor", e);
            }
        }
    }
}
