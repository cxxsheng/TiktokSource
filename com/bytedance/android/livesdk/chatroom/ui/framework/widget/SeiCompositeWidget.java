package com.bytedance.android.livesdk.chatroom.ui.framework.widget;

import X.C061P;
import X.C069B;
import X.C06UT;
import X.C0C6V;
import X.C0ZL5;
import X.C1552605vl;
import X.C1557805wb;
import X.C1557905wc;
import X.C1567605yB;
import X.C1572805z1;
import X.C1573505z8;
import X.C1577905zq;
import X.C1578090r3k;
import X.C1587250rIW;
import X.C1599360rc3;
import X.C1630906Ka;
import X.C1631206Kd;
import X.C1633706Lc;
import X.C270020AbN;
import X.C903530ZPw;
import X.C920810Zxc;
import X.C936670aNC;
import X.InterfaceC1162204Zt;
import X.InterfaceC1538605tV;
import X.InterfaceC1540405tn;
import X.InterfaceC1554905w8;
import X.InterfaceC1558405wh;
import X.InterfaceC1558805wl;
import X.InterfaceC1561905xG;
import X.InterfaceC1562005xH;
import X.InterfaceC1572605yz;
import X.InterfaceC1572905z2;
import X.InterfaceC1573205z5;
import X.InterfaceC1573305z6;
import X.InterfaceC1573705zA;
import X.InterfaceC1573905zC;
import X.InterfaceC1599400rc7;
import X.InterfaceC909120Zel;
import X.InterfaceC909130Zem;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.interactgame.IInteractGameService;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.framework.IComponentAbilityKt;
import com.bytedance.android.livesdk.chatroom.ui.framework.LoadState;
import com.bytedance.android.livesdk.chatroom.ui.framework.widget.SeiCompositeWidget;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.MiddlewareChatChannelUtilsKt;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.livestreamv2.filter.FindContourInfo;
import com.ss.avframework.livestreamv2.utils.ZlibCompressUtils;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class SeiCompositeWidget extends MiddlewareRoomWidget implements InterfaceC1572605yz {
    public InterfaceC1540405tn a;
    public InterfaceC1558805wl b;
    public InterfaceC1554905w8 c;
    public C936670aNC d;
    public C270020AbN e;
    public Integer g;
    public C1567605yB j;
    public int k;
    public InterfaceC1561905xG l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1562005xH f6354m;
    public InterfaceC1558405wh n;
    public InterfaceC1573705zA o;
    public InterfaceC1573205z5 p;
    public InterfaceC1538605tV q;
    public InterfaceC1573905zC r;
    public InterfaceC1573305z6 s;
    public final boolean f = C0ZL5.LIZIZ();
    public final C1552605vl h = new C1552605vl();
    public final C1557905wc i = C1557805wb.LIZ.getValue();

    /* renamed from: t, reason: collision with root package name */
    public final CompositeDisposable f6355t = new CompositeDisposable();

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public final InterfaceC1558405wh Jg() {
        if (this.n == null) {
            this.n = C1572805z1.LJII(getComponentContext());
        }
        return this.n;
    }

    public final InterfaceC1562005xH Kg() {
        if (this.f6354m == null) {
            this.f6354m = C1572805z1.LJIIIIZZ(getComponentContext());
        }
        return this.f6354m;
    }

    public final void Ig() {
        Room room;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter == null || (room = DataCenterExtensionsKt.room(dataCenter)) == null || !C0C6V.LIZ(room, false)) {
            return;
        }
        final IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        int iHashCode = hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bindBackupSeiGuestManager: roomId = ");
        sb.append(room.getRoomId());
        sb.append(", client = ");
        sb.append(currentClient);
        sb.append(", msgManager = ");
        sb.append(iMessageManager);
        C069B.LIZ(iHashCode, "SeiCompositeWidget", StringBuilderCache.release(sb), true);
        if (currentClient != null && iMessageManager != null) {
            C936670aNC c936670aNCLIZ = C061P.LIZ(room, 0, currentClient, new InterfaceC909130Zem() { // from class: X.05z4
                @Override // X.InterfaceC909130Zem
                public final void LIZ(int i, C936680aND listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    iMessageManager.removeMessageListener(i, listener);
                }

                @Override // X.InterfaceC909130Zem
                public final void LIZIZ(int i, C936680aND listener) {
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    iMessageManager.addMessageListener(i, listener);
                }
            }, new InterfaceC909120Zel() { // from class: X.05z9
                @Override // X.InterfaceC909120Zel
                public final void onSei(String seiStr, C0C61 backupSeiInfo) {
                    Room room2;
                    boolean zLP0;
                    Intrinsics.checkNotNullParameter(seiStr, "seiStr");
                    Intrinsics.checkNotNullParameter(backupSeiInfo, "backupSeiInfo");
                    SeiCompositeWidget seiCompositeWidget = this.LIZ;
                    seiCompositeWidget.getClass();
                    DataCenter dataCenter2 = seiCompositeWidget.dataCenter;
                    if (dataCenter2 != null) {
                        room2 = DataCenterExtensionsKt.room(dataCenter2);
                    } else {
                        room2 = null;
                    }
                    InterfaceC1540405tn interfaceC1540405tn = seiCompositeWidget.a;
                    if (interfaceC1540405tn != null) {
                        zLP0 = interfaceC1540405tn.LP0();
                    } else {
                        zLP0 = false;
                    }
                    if (C1807306vk.LIZ(C1807306vk.LIZIZ(room2, zLP0), 2)) {
                        int iHashCode2 = seiCompositeWidget.hashCode();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("call onSeiCallbackByBackup, ");
                        sb2.append(backupSeiInfo);
                        sb2.append(", sei = ");
                        sb2.append(seiStr);
                        C069B.LIZ(iHashCode2, "SeiCompositeWidget", StringBuilderCache.release(sb2), false);
                        InterfaceC1562005xH interfaceC1562005xHKg = seiCompositeWidget.Kg();
                        if (interfaceC1562005xHKg != null) {
                            interfaceC1562005xHKg.j(seiStr, backupSeiInfo);
                        }
                        if (seiCompositeWidget.o == null) {
                            seiCompositeWidget.o = C1572805z1.LJIIJ(seiCompositeWidget.getComponentContext());
                        }
                        InterfaceC1573705zA interfaceC1573705zA = seiCompositeWidget.o;
                        if (interfaceC1573705zA != null) {
                            interfaceC1573705zA.j(seiStr, backupSeiInfo);
                        }
                    }
                }
            });
            this.d = c936670aNCLIZ;
            c936670aNCLIZ.LIZIZ();
            return;
        }
        C069B.LIZ(hashCode(), "SeiCompositeWidget", "bindBackupSeiGuestManager: failure", true);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        LoadState loadState;
        PropertyOwner loadState2;
        Disposable disposableLIZ;
        InterfaceC1540405tn interfaceC1540405tn;
        PropertyOwner loadState3;
        Disposable disposableLIZIZ;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        PropertyOwner loadState4;
        Disposable disposableLIZLLL;
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        this.b = C1572805z1.LJI(getComponentContext());
        this.c = C1572805z1.LIZ(getComponentContext());
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        boolean z = false;
        if (interfaceC1540405tn2 != null && interfaceC1540405tn2.LP0()) {
            InterfaceC1554905w8 interfaceC1554905w8 = this.c;
            if (interfaceC1554905w8 != null && (loadState4 = interfaceC1554905w8.getLoadState()) != null && (disposableLIZLLL = IComponentAbilityKt.LIZLLL(loadState4, new ALambdaS834S0100000_3(this, 234))) != null) {
                RxUtilKt.LIZIZ(disposableLIZLLL, this.f6355t);
            }
        } else {
            InterfaceC1540405tn interfaceC1540405tn3 = this.a;
            if (interfaceC1540405tn3 != null && !interfaceC1540405tn3.isAudiencePortrait()) {
                InterfaceC1554905w8 interfaceC1554905w82 = this.c;
                if (interfaceC1554905w82 != null && (loadState3 = interfaceC1554905w82.getLoadState()) != null && (disposableLIZIZ = IComponentAbilityKt.LIZIZ(loadState3, new ALambdaS834S0100000_3(this, 235))) != null) {
                    RxUtilKt.LIZIZ(disposableLIZIZ, this.f6355t);
                }
            } else {
                if (C06UT.LIZIZ() && ((interfaceC1540405tn = this.a) == null || interfaceC1540405tn.isAudiencePortrait())) {
                    z = true;
                }
                int iLIZ = C1577905zq.LIZ(z);
                if (iLIZ != 0) {
                    if (iLIZ != 1) {
                        if (iLIZ != 2) {
                            if (iLIZ != 3) {
                                loadState = LoadState.P1_BEGIN;
                            } else {
                                loadState = LoadState.P1_BEGIN;
                            }
                        } else {
                            loadState = LoadState.P0_END;
                        }
                    } else {
                        loadState = LoadState.P0_BEGIN;
                    }
                } else {
                    loadState = LoadState.FS_END;
                }
                Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                InterfaceC1554905w8 interfaceC1554905w83 = this.c;
                if (interfaceC1554905w83 != null && (loadState2 = interfaceC1554905w83.getLoadState()) != null && (disposableLIZ = MiddlewareChatChannelUtilsKt.LIZ(loadState2, new ALambdaS226S0300000_3(booleanRef, loadState, this, 13))) != null) {
                    RxUtilKt.LIZIZ(disposableLIZ, this.f6355t);
                }
            }
        }
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZ(InterfaceC1572605yz.class, this);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        Long lValueOf;
        Room room;
        Long lValueOf2;
        Room room2;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null && (interfaceC1572905z2LIZ = componentContext.LIZ()) != null) {
            interfaceC1572905z2LIZ.LIZIZ(InterfaceC1572605yz.class);
        }
        this.f6355t.dispose();
        if (this.d != null) {
            int iHashCode = hashCode();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unbindBackupSeiGuestManager: roomId = ");
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null) {
                lValueOf2 = Long.valueOf(room2.getId());
            } else {
                lValueOf2 = null;
            }
            sb.append(lValueOf2);
            C069B.LIZ(iHashCode, "SeiCompositeWidget", StringBuilderCache.release(sb), true);
            C936670aNC c936670aNC = this.d;
            if (c936670aNC != null) {
                c936670aNC.detach();
            }
        }
        if (this.e != null) {
            int iHashCode2 = hashCode();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unbindBackupSeiAnchorManager: roomId = ");
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            sb2.append(lValueOf);
            C069B.LIZ(iHashCode2, "SeiCompositeWidget", StringBuilderCache.release(sb2), true);
            C270020AbN c270020AbN = this.e;
            if (c270020AbN != null) {
                c270020AbN.LIZIZ();
            }
        }
        C1567605yB c1567605yB = this.j;
        if (c1567605yB != null) {
            c1567605yB.LIZIZ();
        }
        this.j = null;
        this.a = null;
        this.c = null;
        this.b = null;
        this.l = null;
        this.f6354m = null;
        this.n = null;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
    }

    @Override // X.InterfaceC1572605yz
    public final void notifySeiForMonitor(String str) {
        InterfaceC1540405tn interfaceC1540405tn;
        InterfaceC1558405wh interfaceC1558405whJg;
        if (str == null) {
            return;
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (((interfaceC1540405tn2 != null && interfaceC1540405tn2.isAudiencePortrait()) || (interfaceC1540405tn = this.a) == null || interfaceC1540405tn.isAudienceLandscape()) && (interfaceC1558405whJg = Jg()) != null) {
            interfaceC1558405whJg.notifySeiForMonitor(str);
        }
    }

    @Override // X.InterfaceC1572605yz, com.bytedance.android.live.platformplayer.widget.SeiCallback
    public final void onBinarySei(ByteBuffer byteBuffer) {
        InterfaceC1599400rc7 interfaceC1599400rc7LIZIZ;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtY2;
        FindContourInfo contourInfoFromByteBuffer;
        InterfaceC1599400rc7 interfaceC1599400rc7LIZIZ2;
        InterfaceC1162204Zt<C1552605vl> interfaceC1162204ZtNu;
        if (byteBuffer != null && C1599360rc3.LIZ()) {
            C1557905wc c1557905wc = this.i;
            if (c1557905wc != null && c1557905wc.LIZ.booleanValue()) {
                int i = this.k;
                if (i < this.i.LIZIZ) {
                    this.k = i + 1;
                } else {
                    this.k = 0;
                    return;
                }
            }
            try {
                C1557905wc c1557905wc2 = this.i;
                if (c1557905wc2 != null && c1557905wc2.LIZJ) {
                    if (this.j == null) {
                        this.j = new C1567605yB(this.h);
                    }
                    C1567605yB c1567605yB = this.j;
                    if (c1567605yB != null) {
                        c1567605yB.LIZ(byteBuffer);
                        return;
                    }
                    return;
                }
                if (C1578090r3k.LIZIZ() != null && (interfaceC1599400rc7LIZIZ = C1578090r3k.LIZIZ()) != null && (interfaceC1162204ZtY2 = interfaceC1599400rc7LIZIZ.y2()) != null && interfaceC1162204ZtY2.getValue().booleanValue() && (contourInfoFromByteBuffer = ZlibCompressUtils.getContourInfoFromByteBuffer(byteBuffer)) != null) {
                    this.h.LIZ = contourInfoFromByteBuffer;
                    if (contourInfoFromByteBuffer.mVersion == 1 && C1578090r3k.LIZIZ() != null && (interfaceC1599400rc7LIZIZ2 = C1578090r3k.LIZIZ()) != null && (interfaceC1162204ZtNu = interfaceC1599400rc7LIZIZ2.Nu()) != null) {
                        interfaceC1162204ZtNu.setValue(this.h);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.fra1.w.SeiCompositeWidget", "tryDispatchToCarnivalContour", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("CARNIVAL_MESSAGE", "parse binary data error");
            }
        }
    }

    @Override // X.InterfaceC1572605yz, com.bytedance.android.live.platformplayer.widget.SeiCallback
    public final void onSei(String str) {
        boolean zLP0;
        Room room;
        Room room2;
        GestureDetectLayout gestureDetectLayoutXS;
        JSONObject jSONObject;
        int iOptInt;
        IRenderView renderView;
        boolean z;
        int iIntValue;
        RoomContext roomContext;
        C903530ZPw c903530ZPwContext;
        C1573505z8 c1573505z8;
        InterfaceC1573305z6 interfaceC1573305z6;
        InterfaceC1572905z2 interfaceC1572905z2LIZ;
        IOpenPlatformAudienceService iOpenPlatformAudienceService;
        InterfaceC1538605tV interfaceC1538605tV;
        InterfaceC1572905z2 interfaceC1572905z2LIZ2;
        InterfaceC1573205z5 interfaceC1573205z5;
        InterfaceC1572905z2 interfaceC1572905z2LIZ3;
        InterfaceC1561905xG interfaceC1561905xG;
        InterfaceC1572905z2 interfaceC1572905z2LIZ4;
        InterfaceC1572905z2 interfaceC1572905z2LIZ5;
        if (str == null) {
            return;
        }
        InterfaceC1540405tn interfaceC1540405tn = this.a;
        if (interfaceC1540405tn != null) {
            zLP0 = interfaceC1540405tn.LP0();
        } else {
            zLP0 = false;
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1 = null;
        interfaceC1561905xG = null;
        InterfaceC1561905xG interfaceC1561905xG2 = null;
        interfaceC1162204ZtBl1 = null;
        if (zLP0) {
            if (this.l == null) {
                LayerContext componentContext = getComponentContext();
                if (componentContext != null && (interfaceC1572905z2LIZ5 = componentContext.LIZ()) != null) {
                    interfaceC1561905xG2 = (InterfaceC1561905xG) interfaceC1572905z2LIZ5.getAbility(InterfaceC1561905xG.class);
                }
                this.l = interfaceC1561905xG2;
            }
            InterfaceC1561905xG interfaceC1561905xG3 = this.l;
            if (interfaceC1561905xG3 != null) {
                interfaceC1561905xG3.onSei(str);
            }
            InterfaceC1562005xH interfaceC1562005xHKg = Kg();
            if (interfaceC1562005xHKg != null) {
                interfaceC1562005xHKg.onSei(str);
            }
            InterfaceC1558405wh interfaceC1558405whJg = Jg();
            if (interfaceC1558405whJg != null) {
                interfaceC1558405whJg.onSei(str);
                return;
            }
            return;
        }
        if (this.l == null) {
            LayerContext componentContext2 = getComponentContext();
            if (componentContext2 != null && (interfaceC1572905z2LIZ4 = componentContext2.LIZ()) != null) {
                interfaceC1561905xG = (InterfaceC1561905xG) interfaceC1572905z2LIZ4.getAbility(InterfaceC1561905xG.class);
            } else {
                interfaceC1561905xG = null;
            }
            this.l = interfaceC1561905xG;
        }
        InterfaceC1561905xG interfaceC1561905xG4 = this.l;
        if (interfaceC1561905xG4 != null) {
            interfaceC1561905xG4.onSei(str);
        }
        if (this.p == null) {
            LayerContext componentContext3 = getComponentContext();
            if (componentContext3 != null && (interfaceC1572905z2LIZ3 = componentContext3.LIZ()) != null) {
                interfaceC1573205z5 = (InterfaceC1573205z5) interfaceC1572905z2LIZ3.getAbility(InterfaceC1573205z5.class);
            } else {
                interfaceC1573205z5 = null;
            }
            this.p = interfaceC1573205z5;
        }
        InterfaceC1573205z5 interfaceC1573205z52 = this.p;
        if (interfaceC1573205z52 != null) {
            interfaceC1573205z52.onSei(str);
        }
        boolean z2 = C0C6V.LIZ;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        Intrinsics.checkNotNull(room);
        if (!C0C6V.LIZ(room, false)) {
            InterfaceC1562005xH interfaceC1562005xHKg2 = Kg();
            if (interfaceC1562005xHKg2 != null) {
                interfaceC1562005xHKg2.onSei(str);
            }
            if (this.o == null) {
                this.o = C1572805z1.LJIIJ(getComponentContext());
            }
            InterfaceC1573705zA interfaceC1573705zA = this.o;
            if (interfaceC1573705zA != null) {
                interfaceC1573705zA.onSei(str);
            }
        }
        InterfaceC1558405wh interfaceC1558405whJg2 = Jg();
        if (interfaceC1558405whJg2 != null) {
            interfaceC1558405whJg2.onSei(str);
        }
        if (this.q == null) {
            LayerContext componentContext4 = getComponentContext();
            if (componentContext4 != null && (interfaceC1572905z2LIZ2 = componentContext4.LIZ()) != null) {
                interfaceC1538605tV = (InterfaceC1538605tV) interfaceC1572905z2LIZ2.getAbility(InterfaceC1538605tV.class);
            } else {
                interfaceC1538605tV = null;
            }
            this.q = interfaceC1538605tV;
        }
        InterfaceC1538605tV interfaceC1538605tV2 = this.q;
        if (interfaceC1538605tV2 != null) {
            interfaceC1538605tV2.onSei(str);
        }
        IInteractGameService iInteractGameService = (IInteractGameService) ServiceManager.getService(IInteractGameService.class);
        if (iInteractGameService != null) {
            iInteractGameService.onSei(str);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            room2 = DataCenterExtensionsKt.room(dataCenter2);
        } else {
            room2 = null;
        }
        InterfaceC1558805wl interfaceC1558805wl = this.b;
        if (interfaceC1558805wl != null) {
            gestureDetectLayoutXS = interfaceC1558805wl.XS();
        } else {
            gestureDetectLayoutXS = null;
        }
        if (!(gestureDetectLayoutXS instanceof GestureDetectLayout)) {
            gestureDetectLayoutXS = null;
        }
        if (room2 != null && gestureDetectLayoutXS != null) {
            if (this.r == null) {
                this.r = C1572805z1.LJIIIZ(getComponentContext());
            }
            InterfaceC1573905zC interfaceC1573905zC = this.r;
            if (interfaceC1573905zC != null) {
                interfaceC1573905zC.pp(str, gestureDetectLayoutXS, room2);
            }
        }
        if (this.f) {
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "miniapp_anchor_operation_page_sei", false, 2, (Object) null) && (iOpenPlatformAudienceService = (IOpenPlatformAudienceService) ServiceManager.getService(IOpenPlatformAudienceService.class)) != null) {
                iOpenPlatformAudienceService.onSei(str);
            }
        } else {
            IOpenPlatformAudienceService iOpenPlatformAudienceService2 = (IOpenPlatformAudienceService) ServiceManager.getService(IOpenPlatformAudienceService.class);
            if (iOpenPlatformAudienceService2 != null) {
                iOpenPlatformAudienceService2.onSei(str);
            }
        }
        InterfaceC1540405tn interfaceC1540405tn2 = this.a;
        if (interfaceC1540405tn2 != null && !interfaceC1540405tn2.isAudiencePortrait()) {
            return;
        }
        if (this.s == null) {
            LayerContext componentContext5 = getComponentContext();
            if (componentContext5 != null && (interfaceC1572905z2LIZ = componentContext5.LIZ()) != null) {
                interfaceC1573305z6 = (InterfaceC1573305z6) interfaceC1572905z2LIZ.getAbility(InterfaceC1573305z6.class);
            } else {
                interfaceC1573305z6 = null;
            }
            this.s = interfaceC1573305z6;
        }
        InterfaceC1573305z6 interfaceC1573305z62 = this.s;
        if (interfaceC1573305z62 != null) {
            interfaceC1573305z62.onSei(str);
        }
        C920810Zxc.a.LIZIZ(str);
        if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "anchor_video_play", false, 2, (Object) null)) {
            return;
        }
        ALogger.d("VideoPlay", str);
        try {
            ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient == null || (c903530ZPwContext = currentClient.context()) == null || (c1573505z8 = c903530ZPwContext.LJII) == null || (jSONObject = c1573505z8.LIZ) == null) {
                jSONObject = new JSONObject(str);
            }
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("anchor_video_play");
            if (jSONObjectOptJSONObject != null) {
                iOptInt = jSONObjectOptJSONObject.optInt("status");
            } else {
                iOptInt = 0;
            }
            MiddlewareRoomContext middlewareRoomContext = getMiddlewareRoomContext();
            if ((middlewareRoomContext instanceof RoomContext) && (roomContext = (RoomContext) middlewareRoomContext) != null) {
                interfaceC1162204ZtBl1 = roomContext.bl1();
            }
            ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
            if (currentClient2 == null || (renderView = currentClient2.getRenderView()) == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = renderView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (iOptInt != 1) {
                z = false;
                if (this.g == null) {
                    return;
                }
            } else {
                z = true;
            }
            if (z) {
                iIntValue = 8388693;
            } else {
                Integer num = this.g;
                if (num == null) {
                    return;
                } else {
                    iIntValue = num.intValue();
                }
            }
            int i = layoutParams2.gravity;
            if (iIntValue == i) {
                return;
            }
            if (i != 8388693) {
                this.g = Integer.valueOf(i);
            }
            layoutParams2.gravity = iIntValue;
            renderView.setLayoutParams(layoutParams2);
            if (interfaceC1162204ZtBl1 != null) {
                interfaceC1162204ZtBl1.setValue(Boolean.valueOf(z));
            }
            C1631206Kd c1631206KdLIZ = C1630906Ka.LIZ(Integer.valueOf(this.dataCenter.hashCode()));
            C1587250rIW c1587250rIW = new C1587250rIW(true, false, "VideoPlay");
            if (c1631206KdLIZ == null) {
                return;
            }
            c1631206KdLIZ.LIZIZ(c1587250rIW);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ui.fra1.w.SeiCompositeWidget", "tryModifyVideoPlayParams", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
