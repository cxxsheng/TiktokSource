package X;

import Y.AConsumerS94S0100000_6;
import Y.AOSubscribeS757S0100000_2;
import android.os.Message;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.PreConnectConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S1100000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AwJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C283000AwJ extends AbstractC283030AwM {
    public int LIZIZ = -1;
    public final PreConnectConfig LIZJ = C275690AkW.LIZ.getValue();
    public final HandlerC282990AwI LIZLLL;

    public C283000AwJ() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.0AwI
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Room room;
                ActivityResultCaller parentFragment;
                int currentPosition;
                String strLIZ;
                Room value;
                InterfaceC1162204Zt<Room> room2;
                WeakReference<IRoom> weakRoom;
                InterfaceC282640Avj interfaceC282640Avj;
                InterfaceC282640Avj realAction;
                InterfaceC275220Ajl fragment;
                Fragment fragment2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 2) {
                    C283000AwJ c283000AwJ = this.r;
                    int i = msg.arg1;
                    Object obj = msg.obj;
                    if (obj instanceof Room) {
                        room = (Room) obj;
                    } else {
                        room = null;
                    }
                    if (c283000AwJ.LIZJ.LIZIZ() && c283000AwJ.LIZIZ != i) {
                        if (room == null) {
                            ALogger.i("InnerDrawPreConnectHandler", "invalid given room");
                            return;
                        }
                        InterfaceC283010AwK interfaceC283010AwK = c283000AwJ.LIZ;
                        if (interfaceC283010AwK != null && interfaceC283010AwK.LIZIZ(i)) {
                            InterfaceC283010AwK interfaceC283010AwK2 = c283000AwJ.LIZ;
                            if (interfaceC283010AwK2 != null && (fragment = interfaceC283010AwK2.getFragment(i)) != null && (fragment2 = fragment.getFragment()) != null) {
                                parentFragment = fragment2.getParentFragment();
                            } else {
                                parentFragment = null;
                            }
                            if ((parentFragment instanceof InterfaceC282640Avj) && (interfaceC282640Avj = (InterfaceC282640Avj) parentFragment) != null && (realAction = interfaceC282640Avj.getRealAction()) != null) {
                                currentPosition = realAction.getCurrentPosition();
                            } else {
                                currentPosition = -1;
                            }
                            if (i != currentPosition && Math.abs(i - currentPosition) <= 2) {
                                InterfaceC283010AwK interfaceC283010AwK3 = c283000AwJ.LIZ;
                                if (interfaceC283010AwK3 != null && (strLIZ = interfaceC283010AwK3.LIZ(i)) != null) {
                                    c283000AwJ.LIZIZ = i;
                                    IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                                    if (iFeatureService == null || (weakRoom = iFeatureService.getWeakRoom()) == null || (value = weakRoom.get()) == null) {
                                        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                                        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null) {
                                            value = room2.getValue();
                                        } else {
                                            value = null;
                                        }
                                    }
                                    C283000AwJ.LIZIZ(new ALambdaS132S1100000_6(room, strLIZ, 18), room);
                                    if (value == null) {
                                        return;
                                    }
                                    C283000AwJ.LIZIZ(null, value);
                                    return;
                                }
                                ALogger.i("InnerDrawPreConnectHandler", "invalid streamData: null");
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("invalid given pos2: ");
                            sb.append(i);
                            sb.append(' ');
                            sb.append(currentPosition);
                            ALogger.i("InnerDrawPreConnectHandler", StringBuilderCache.release(sb));
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("invalid given pos: ");
                        sb2.append(i);
                        ALogger.i("InnerDrawPreConnectHandler", StringBuilderCache.release(sb2));
                    }
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "InnerDrawPreConnectHandler_<init>_handler");
        this.LIZLLL = (HandlerC282990AwI) transmitHandler;
    }

    public static void LIZIZ(Function1 function1, IRoom iRoom) {
        Observable.create(new AOSubscribeS757S0100000_2(iRoom, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(function1, (Function1<? super String, Unit>) iRoom, (IRoom) 58), 290));
    }

    public final void LIZ(Room room, int i) {
        QmiHandler.removeMessages2(this.LIZLLL, 2);
        Message messageObtainMessage = obtainMessage(2);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.arg1 = i;
        messageObtainMessage.obj = room;
        sendMessageDelayed(messageObtainMessage, this.LIZJ.LIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post ");
        sb.append(i);
        sb.append(" room pre connect operation! delay");
        sb.append(this.LIZJ.LIZ());
        ALogger.i("InnerDrawPreConnectHandler", StringBuilderCache.release(sb));
    }
}
