package X;

import X.C0Q6W;
import X.C12M5;
import X.C274780Aj3;
import X.C297540Bef;
import X.C309430Bxq;
import X.C312360C6d;
import X.C313830CBu;
import X.C664030PuQ;
import X.InterfaceC309820ByT;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import android.content.Context;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.component.MultiComponentManager;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import com.bytedance.android.livesdk.chatroom.model.interact.ISwitchSceneResponse;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.linker.ILinkmicInfoWithRtcInfoData;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerClientUIInfoChangeContent;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS1S1102100_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0CB5, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CB5 extends C0C8D implements C0C5W {
    public final FragmentManager a;
    public final InterfaceC639450Ovs b;
    public final RadioStateCallback c;
    public final CompositeDisposable d;
    public IRoom e;
    public int f;
    public int g;
    public int h;
    public Widget i;
    public Widget j;
    public Widget k;
    public ILinkmicInfoWithRtcInfoData l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1439m;

    @Override // X.C0C5W
    public final void LLILZIL(String str) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d4347;
    }

    @Override // X.C0C8F
    public int getScene() {
        return 0;
    }

    @Override // X.C0C8D, X.C0C8F, com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        InterfaceC312270C5u value;
        super.onCreate();
        Lazy<MultiComponentManager> lazy = MultiComponentManager.e;
        MultiComponentManager multiComponentManagerLIZ = C312660C7h.LIZ();
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        multiComponentManagerLIZ.LIZIZ(this, context, this.dataCenter, true);
        if (C668970Q5s.LJJJ()) {
            C0C8G c0c8g = (C0C8G) getScopeServiceInMultiLinkRoom(C0C8G.class);
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            c0c8g.init(context2);
        }
        enableSubWidgetManager();
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            this.d.add(value.LJJIIJ().subscribe(new AConsumerS94S0100000_6(this, 150)));
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C0CCX.class).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 309), 149)), this.d);
        this.e = (IRoom) this.dataCenter.get("data_room");
    }

    @Override // X.C0C8F, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        C0C8G c0c8g;
        C0C8G c0c8g2;
        C0CBI c0cbiLJLJLJ;
        InterfaceC312270C5u value;
        C0CDS c0cdsLJJIII;
        super.onDestroy();
        C0C8G c0c8g3 = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class);
        if (c0c8g3 != null) {
            C0CBI c0cbiLJLJLJ2 = c0c8g3.LJLJLJ();
            if (c0cbiLJLJLJ2 != null && (c0cdsLJJIII = c0cbiLJLJLJ2.LJJIII()) != null) {
                c0cdsLJJIII.LIZIZ();
            }
            C0CBI c0cbiLJLJLJ3 = c0c8g3.LJLJLJ();
            if (c0cbiLJLJLJ3 != null) {
                c0cbiLJLJLJ3.onDestroy();
            }
            InterfaceC313400CAd interfaceC313400CAdMw = c0c8g3.mw();
            if (interfaceC313400CAdMw != null) {
                interfaceC313400CAdMw.LJ(null);
            }
        }
        C0C7H.LJIIJ().LJIILL(0);
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJI(this).LJJ();
        if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null) {
            value.reset();
        }
        this.d.dispose();
        if (this.b.audioMute()) {
            if (this.b != null && (c0c8g2 = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g2.LJLJLJ()) != null) {
                c0cbiLJLJLJ.LL("onDestroy");
            }
            String strLJJJJZI = C309430Bxq.LJJJJZI();
            RadioStateCallback radioStateCallback = this.c;
            if (radioStateCallback != null) {
                radioStateCallback.onSilenceStateChanged(strLJJJJZI, false);
            }
        }
        C312360C6d.LIZIZ();
        Lazy<MultiComponentManager> lazy = MultiComponentManager.e;
        C312660C7h.LIZ().LIZLLL(this.context);
        if (C668970Q5s.LJJJ() && (c0c8g = (C0C8G) getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null) {
            c0c8g.release();
        }
    }

    @Override // X.C0C5W
    public final void r(ILinkerClientUIInfoChangeContent iLinkerClientUIInfoChangeContent) {
        InterfaceC309820ByT.LJJJJL.getClass();
        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
        if (interfaceC309820ByTLIZ != null) {
            interfaceC309820ByTLIZ.onClientUIInfoChangeMessage(iLinkerClientUIInfoChangeContent);
        }
    }

    @Override // X.C0C5W
    public final void l1(ILinkMicMessageBridge iLinkMicMessageBridge) {
        ILinkMicMessageBridge iLinkMicMessageBridge2;
        InterfaceC309820ByT.LJJJJL.getClass();
        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
        ILinkMicMessageBridge iLinkMicMessageBridge3 = null;
        if (interfaceC309820ByTLIZ != null) {
            if (iLinkMicMessageBridge != null) {
                iLinkMicMessageBridge2 = (ILinkMicMessageBridge) iLinkMicMessageBridge.castTo(ILinkMicMessage.class);
            } else {
                iLinkMicMessageBridge2 = null;
            }
            interfaceC309820ByTLIZ.onSwitchSceneMessage(iLinkMicMessageBridge2);
        }
        IKtvService iKtvService = (IKtvService) ServiceManager.LJIIJ(IKtvService.class);
        if (iLinkMicMessageBridge != null) {
            iLinkMicMessageBridge3 = (ILinkMicMessageBridge) iLinkMicMessageBridge.castTo(ILinkMicMessage.class);
        }
        iKtvService.onSwitchSceneMessage(iLinkMicMessageBridge3);
    }

    public static long Ig(int i, int i2) {
        if (i != 0) {
            if (i != 5) {
                if (i != 9) {
                    if (i != 16) {
                        return 0L;
                    }
                    return 4L;
                }
                if (i2 == 61) {
                    return 2L;
                }
                return 1L;
            }
            return 4L;
        }
        return 7L;
    }

    @Override // X.C0C5W
    public final void continueAnchorLinkMic(int i, ILinkmicInfoWithRtcInfoData iLinkmicInfoWithRtcInfoData) {
        InterfaceC309820ByT.LJJJJL.getClass();
        if (C313830CBu.LIZ() == null && !((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).continueAnchorLinkMic(i, iLinkmicInfoWithRtcInfoData)) {
            this.l = iLinkmicInfoWithRtcInfoData;
            return;
        }
        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
        if (interfaceC309820ByTLIZ != null) {
            interfaceC309820ByTLIZ.continueAnchorLinkMic(i, iLinkmicInfoWithRtcInfoData);
        }
        this.l = null;
    }

    public C0CB5(FragmentManager fragmentManager, InterfaceC639450Ovs liveStream, RadioStateCallback radioStateCallback) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.a = fragmentManager;
        this.b = liveStream;
        this.c = radioStateCallback;
        this.d = new CompositeDisposable();
    }

    @Override // X.C0C5W
    public final void Y3(final int i, final int i2, final int i3, final String str) {
        final int i4;
        final C664030PuQ c664030PuQ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        if (this.f1439m) {
            return;
        }
        this.f1439m = true;
        C0C62 c0c62LJI = C309360Bxj.LJI(this);
        if (c0c62LJI != null && this.e != null) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = c0c62LJI.LJJ();
            if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
                i4 = c312290C5wLJJIII.LIZIZ;
            } else {
                i4 = 0;
            }
            InterfaceC667920Q1r interfaceC667920Q1rLIZLLL = C309840ByV.LIZLLL();
            if (interfaceC667920Q1rLIZLLL instanceof C664030PuQ) {
                c664030PuQ = (C664030PuQ) interfaceC667920Q1rLIZLLL;
            } else {
                c664030PuQ = null;
            }
            if (c664030PuQ != null) {
                c664030PuQ.LIZ = false;
                c664030PuQ.LIZIZ = jCurrentTimeMillis;
            }
            LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
            IRoom iRoom = this.e;
            Intrinsics.checkNotNull(iRoom);
            long id = iRoom.getId();
            IRoom iRoom2 = this.e;
            Intrinsics.checkNotNull(iRoom2);
            Disposable disposableSubscribe = linkApi.switchScene(id, iRoom2.getId(), i, i2, i3, str).subscribeOn(Schedulers.io()).flatMap(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(106), 10)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<ISwitchSceneResponse>, Unit>() { // from class: com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceAnchorContainerWidget$switchScene$disposable$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C12M5<ISwitchSceneResponse> c12m5) throws JSONException {
                    Long lValueOf;
                    C12M5<ISwitchSceneResponse> c12m52 = c12m5;
                    C664030PuQ c664030PuQ2 = c664030PuQ;
                    if (c664030PuQ2 != null) {
                        c664030PuQ2.LIZJ = System.currentTimeMillis();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("switchLayoutResponse ");
                    C664030PuQ c664030PuQ3 = c664030PuQ;
                    if (c664030PuQ3 != null) {
                        lValueOf = Long.valueOf(c664030PuQ3.LIZJ);
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    StringBuilderCache.release(sb);
                    int i5 = i3;
                    if (i5 == 26 || i5 == 30) {
                        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                        TalkRoomLogUtils.LJIILJJIL = C309430Bxq.LIZ();
                    }
                    this.f1439m = false;
                    TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
                    int i6 = i;
                    int i7 = i2;
                    int i8 = i3;
                    long j = jCurrentTimeMillis;
                    Intrinsics.checkNotNull(c12m52);
                    talkRoomBusinessFullLinkMonitor.getClass();
                    TalkRoomBusinessFullLinkMonitor.LJLLL(i6, i7, i8, j, c12m52);
                    HashMap map = new HashMap();
                    int i9 = i;
                    if (i9 != 5) {
                        if (i9 == 9) {
                            if (i4 == 61) {
                                map.put("before_function", "chorus");
                            } else {
                                map.put("before_function", "sing_room");
                            }
                        }
                    } else {
                        map.put("before_function", "chat_room");
                    }
                    int i10 = i2;
                    if (i10 != 5) {
                        if (i10 == 9) {
                            if (i3 == 61) {
                                ToastUtil.centerToast(R.string.__res_0x7f11a1c1);
                                map.put("interact_function", "chorus");
                            } else {
                                ToastUtil.centerToast(R.string.__res_0x7f11a1c2);
                                map.put("interact_function", "sing_room");
                            }
                            MiddlewareLiveLogger.inst().sendLog("anchor_ktv_open_success", MapsKt__MapsKt.emptyMap(), IRoom.class, C274780Aj3.class);
                        }
                    } else {
                        if (i != i10) {
                            ToastUtil.centerToast(R.string.__res_0x7f11a1c0);
                        }
                        map.put("interact_function", "chat_room");
                    }
                    String str2 = TalkRoomLogUtils.LJ;
                    if (str2 != null) {
                        map.put("source", str2);
                    }
                    String strLJII = C297540Bef.LJII(Integer.valueOf(c12m52.LIZJ.getUiLayout()), Integer.valueOf(c12m52.LIZJ.getUiLayout()), null);
                    if (strLJII == null) {
                        strLJII = LiveAudienceAvatarConfig.DEFAULT;
                    }
                    map.put("layout_type", strLJII);
                    if (IsNotNullOrEmptyKt.isNotNullOrEmpty(TalkRoomLogUtils.LJFF)) {
                        String str3 = TalkRoomLogUtils.LJFF;
                        Intrinsics.checkNotNull(str3);
                        map.put("request_page", str3);
                    } else {
                        map.put("request_page", "link_setting_panel");
                    }
                    MiddlewareLiveLogger.inst().sendLog("anchor_switch_room_type", map, IRoom.class, C274780Aj3.class);
                    TalkRoomLogUtils.LJFF = null;
                    if (C0Q6W.LJLJLLL()) {
                        String strLJFF = TalkRoomLogUtils.LJFF();
                        Intrinsics.checkNotNullParameter(strLJFF, "<set-?>");
                        TalkRoomLogUtils.LJIIJ = strLJFF;
                        C312360C6d.LJ(c12m52.LIZJ, c12m52.logId);
                    }
                    int i11 = this.f;
                    int i12 = i2;
                    if (i11 == i12 && i12 == 5) {
                        InterfaceC309820ByT.LJJJJL.getClass();
                        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                        if (interfaceC309820ByTLIZ != null) {
                            interfaceC309820ByTLIZ.B4(c12m52.LIZJ, "switchSceneApi", "switch_scene response");
                        }
                    }
                    TalkRoomLogUtils.LJJJJL(i, c12m52.LIZJ.getTotalApply(), c12m52.LIZJ.getTotalLinked());
                    this.dataCenter.lambda$put$1("data_voice_chat_room_shoot_way", "switch_layout");
                    return Unit.INSTANCE;
                }
            }, 149), new AConsumerS94S0100000_6((Function1) new ALambdaS1S1102100_6(this, i, i2, str, jCurrentTimeMillis, 1), 149));
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            this.d.add(disposableSubscribe);
        }
    }
}
