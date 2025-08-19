package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import X.AbstractC1941107cE;
import X.C04YG;
import X.C078V;
import X.C078W;
import X.C07LX;
import X.C1617190s4o;
import X.C1621630sBy;
import X.C1622030sCc;
import X.C1622900sE1;
import X.C1623170sES;
import X.C1623280sEd;
import X.C1623340sEj;
import X.C1623420sEr;
import X.C1623430sEs;
import X.C1623450sEu;
import X.C1673506aA;
import X.C1713006gX;
import X.C1813906wo;
import X.C18537077s;
import X.C18568078x;
import X.C1861807Av;
import X.C1861907Aw;
import X.C1888307La;
import X.C1888507Lc;
import X.C1888807Lf;
import X.C1931207ad;
import X.C471310ITm;
import X.C941030aUE;
import X.InterfaceC1577450r2i;
import X.InterfaceC1618680s7D;
import X.InterfaceC1623120sEN;
import X.InterfaceC1623330sEi;
import X.InterfaceC1702406ep;
import X.InterfaceC1808906w0;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.config.setting.ToolbarDynamicConfig;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.AnchorMainPostOptUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.stats.ToolbarLoadTimeStatsVM;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_ANCHOR_TOOLBAR_BACKUP_REQ;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.TOOLBAR_ADD_MSG_FILTER_LOGIC;
import com.bytedance.android.livesdk.message.model.ToolBarControlMessage;
import com.bytedance.android.livesdk.toolbarservice.api.IToolbarService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS226S0300000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS608S0200000_32;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BottomToolbarViewModel extends ViewModel implements OnMessageListener, InterfaceC1618680s7D, InterfaceC1808906w0 {
    public static final /* synthetic */ int k = 0;
    public Context a;
    public final DataCenter b;
    public final ButtonReplaceDialogManager c;
    public final Lazy d;
    public NewToolbarDataManager e;
    public CompositeDisposable f;
    public final C1813906wo g;
    public final ToolbarOperateManager h;
    public final InterfaceC1623120sEN i;
    public final long j;

    @Override // X.InterfaceC1618680s7D
    public final int E7() {
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            return interfaceC1623120sEN.E7();
        }
        return -1;
    }

    @Override // X.InterfaceC1618680s7D
    public final InterfaceC1623330sEi z6() {
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            return interfaceC1623120sEN.z6();
        }
        return null;
    }

    @Override // X.InterfaceC1618680s7D
    public final List<Integer> F50() {
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            List<Integer> listLt = interfaceC1623120sEN.lt(C1617190s4o.LIZ);
            if (listLt == null) {
                return new ArrayList();
            }
            return listLt;
        }
        return new ArrayList();
    }

    public final boolean isAnchor() {
        Object value = this.d.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Boolean) value).booleanValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            interfaceC1623120sEN.onCleared();
            return;
        }
        super.onCleared();
        this.f.dispose();
        this.a = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vm clear finish this is :");
        sb.append(hashCode());
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
    }

    public final void al1() {
        if (!isAnchor()) {
            if (new SSettingKey<Boolean>() { // from class: X.0sEt
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                Lazy lazy = ToolbarComponentCheckManager.LIZ;
                ToolbarComponentCheckManager.LJFF(this.b, NewToolbarButtonConstants.CommerceCart.INSTANCE);
                ToolbarComponentCheckManager.LJFF(this.b, C18568078x.LJ);
            }
            Lazy lazy2 = ToolbarComponentCheckManager.LIZ;
            ToolbarComponentCheckManager.LJFF(this.b, C1931207ad.LJ);
            ToolbarComponentCheckManager.LJFF(this.b, C1861807Av.LJ);
            ToolbarComponentCheckManager.LJFF(this.b, C1861907Aw.LJ);
            ToolbarComponentCheckManager.LJFF(this.b, NewToolbarButtonConstants.LifeGroupon.LJ);
        }
        Lazy lazy3 = ToolbarComponentCheckManager.LIZ;
        ToolbarComponentCheckManager.LJFF(this.b, C18537077s.LJ);
        ToolbarComponentCheckManager.LJFF(this.b, NewToolbarButtonConstants.GamePromote.LJ);
        ToolbarComponentCheckManager.LJFF(this.b, NewToolbarButtonConstants.MiniApp.LJ);
    }

    @Override // X.InterfaceC1808906w0
    public final AbstractC1941107cE D3(int i) {
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            return interfaceC1623120sEN.D3(i);
        }
        return this.g.D3(i);
    }

    @Override // X.InterfaceC1808906w0
    public final void gh(AbstractC1941107cE config) {
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            interfaceC1623120sEN.gh(config);
        } else {
            this.g.LJFF(config);
        }
    }

    @Override // X.InterfaceC1618680s7D
    public final boolean oe(int i) {
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            return interfaceC1623120sEN.oe(i);
        }
        NewToolbarDataManager newToolbarDataManager = this.e;
        if (newToolbarDataManager == null) {
            return false;
        }
        Iterable iterableEmptyList = newToolbarDataManager.LIZLLL;
        if (iterableEmptyList == null && (iterableEmptyList = CollectionsKt__CollectionsKt.emptyList()) == null) {
            return false;
        }
        for (Object obj : iterableEmptyList) {
            if (((C1888507Lc) obj).LIZ == i) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1618680s7D
    public final int v1(int i) {
        Object next;
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            return interfaceC1623120sEN.v1(i);
        }
        NewToolbarDataManager newToolbarDataManager = this.e;
        if (newToolbarDataManager != null) {
            Iterable iterableEmptyList = newToolbarDataManager.LIZLLL;
            if (iterableEmptyList != null || (iterableEmptyList = CollectionsKt__CollectionsKt.emptyList()) != null) {
                Iterator it = iterableEmptyList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((C1888507Lc) next).LJFF == i) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1888507Lc c1888507Lc = (C1888507Lc) next;
                if (c1888507Lc != null) {
                    return c1888507Lc.LIZ;
                }
                return -1;
            }
            return -1;
        }
        return -1;
    }

    @Override // X.InterfaceC1618680s7D
    public final C1888507Lc Ga(int i) {
        Iterable iterableEmptyList;
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            return interfaceC1623120sEN.Ga(i);
        }
        NewToolbarDataManager newToolbarDataManager = this.e;
        Object obj = null;
        if (newToolbarDataManager == null) {
            return null;
        }
        Collection collectionEmptyList = newToolbarDataManager.LJ;
        if (collectionEmptyList == null && (collectionEmptyList = CollectionsKt__CollectionsKt.emptyList()) == null) {
            return null;
        }
        NewToolbarDataManager newToolbarDataManager2 = this.e;
        if (newToolbarDataManager2 == null || ((iterableEmptyList = newToolbarDataManager2.LIZLLL) == null && (iterableEmptyList = CollectionsKt__CollectionsKt.emptyList()) == null)) {
            iterableEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List listPlus = CollectionsKt___CollectionsKt.plus(collectionEmptyList, iterableEmptyList);
        if (listPlus == null) {
            return null;
        }
        Iterator it = listPlus.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C1888507Lc) next).LIZ == i) {
                obj = next;
                break;
            }
        }
        return (C1888507Lc) obj;
    }

    @Override // X.InterfaceC1618680s7D
    public final void H1(int i) {
        C1888507Lc next;
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            interfaceC1623120sEN.H1(i);
            return;
        }
        NewToolbarDataManager newToolbarDataManager = this.e;
        if (newToolbarDataManager != null) {
            ArrayList<C1888507Lc> arrayList = newToolbarDataManager.LIZLLL;
            if (arrayList != null) {
                Iterator<C1888507Lc> it = arrayList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next.LIZ == i) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1888507Lc c1888507Lc = next;
                if (c1888507Lc != null) {
                    newToolbarDataManager.LJII.LIZJ(new C1623280sEd(c1888507Lc, c1888507Lc, 7, null));
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh data is null - ");
            sb.append(i);
            ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1618680s7D
    public final List<ToolbarButton> ki(Boolean bool) {
        Iterable<C1888507Lc> iterableEmptyList;
        boolean zIsAnchor;
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            List<ToolbarButton> listKi = interfaceC1623120sEN.ki(bool);
            if (listKi == null) {
                return new ArrayList();
            }
            return listKi;
        }
        NewToolbarDataManager newToolbarDataManager = this.e;
        if (newToolbarDataManager != null && ((iterableEmptyList = newToolbarDataManager.LJ) != null || (iterableEmptyList = CollectionsKt__CollectionsKt.emptyList()) != null)) {
            ArrayList arrayList = new ArrayList();
            for (C1888507Lc c1888507Lc : iterableEmptyList) {
                if (bool != null) {
                    zIsAnchor = bool.booleanValue();
                } else {
                    zIsAnchor = isAnchor();
                }
                ToolbarButton toolbarButtonLIZIZ = C1622900sE1.LIZIZ(c1888507Lc, zIsAnchor, true);
                if (toolbarButtonLIZIZ != null) {
                    arrayList.add(toolbarButtonLIZIZ);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        ArrayList<C1888507Lc> arrayList;
        String strRelease;
        String strValueOf;
        String str;
        if (this.i != null) {
            ALogger.i("NewToolbarLog", "onMessage by impl");
            return;
        }
        if (!(iMessage instanceof ToolBarControlMessage)) {
            return;
        }
        if (ToolbarDynamicConfig.isV1Open()) {
            ToolBarControlMessage toolBarControlMessage = (ToolBarControlMessage) iMessage;
            StringBuilder sb = new StringBuilder("Receive msg:");
            sb.append(toolBarControlMessage.componentType);
            sb.append(" ");
            sb.append(toolBarControlMessage.text);
            sb.append(" ");
            int i = toolBarControlMessage.eventType;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("unknown action：");
                                sb2.append(toolBarControlMessage.eventType);
                                strRelease = StringBuilderCache.release(sb2);
                            } else {
                                strRelease = "UPDATE";
                            }
                        } else {
                            strRelease = "NoPermission";
                        }
                    } else {
                        strRelease = "HasPermission";
                    }
                } else {
                    strRelease = "DOWN";
                }
            } else {
                strRelease = "UP";
            }
            sb.append(strRelease);
            sb.append(" ");
            int i2 = toolBarControlMessage.opType;
            if (i2 != 0) {
                if (i2 != 1) {
                    strValueOf = String.valueOf(i2);
                } else {
                    strValueOf = "toMore";
                }
            } else {
                strValueOf = "toToolbar";
            }
            sb.append(strValueOf);
            sb.append(" ");
            CommonMessageData commonMessageData = toolBarControlMessage.baseMessage;
            if (commonMessageData == null || (str = commonMessageData.logId) == null) {
                str = "";
            }
            sb.append(str);
            ALogger.i("NewToolbarLog", sb.toString());
        }
        this.b.lambda$put$1("data_toolbar_control_message", iMessage);
        NewToolbarDataManager newToolbarDataManager = this.e;
        if (newToolbarDataManager != null) {
            ToolBarControlMessage message = (ToolBarControlMessage) iMessage;
            Intrinsics.checkNotNullParameter(message, "message");
            C1888507Lc model = C1888307La.LIZ(message);
            if (TOOLBAR_ADD_MSG_FILTER_LOGIC.INSTANCE.getValue().booleanValue() && C07LX.LIZ(model)) {
                String string = model.toString();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("filter msg ");
                sb3.append(string);
                ALogger.i("NewToolbarLog", StringBuilderCache.release(sb3));
                return;
            }
            C471310ITm.LIZ(Boolean.valueOf(C1888807Lf.LIZIZ()), new ALambdaS557S0200000_32(newToolbarDataManager, model, 15));
            int i3 = message.eventType;
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            if (i3 != 5) {
                                return;
                            }
                            int i4 = message.opType;
                            List<String> list = newToolbarDataManager.LJI;
                            if (list != null && list.contains(String.valueOf(model.LIZ)) && (arrayList = newToolbarDataManager.LIZLLL) != null && arrayList.remove(model)) {
                                model.LJIIJJI.LIZIZ = true;
                                ArrayList<C1888507Lc> arrayList2 = newToolbarDataManager.LIZLLL;
                                if (arrayList2 != null) {
                                    arrayList2.add(model);
                                }
                            }
                            newToolbarDataManager.LJII.LIZJ(new C1623280sEd(model, 5, Integer.valueOf(i4)));
                            return;
                        }
                        Lazy lazy = ToolbarComponentCheckManager.LIZ;
                        DataCenter dataCenter = newToolbarDataManager.LIZ;
                        Intrinsics.checkNotNullParameter(model, "model");
                        ToolbarComponentCheckManager.LJII(dataCenter, new ALambdaS863S0100000_32(model, 89), new ALambdaS916S0100000_32(model, 203));
                        newToolbarDataManager.LJII(model);
                        ArrayList<C1888507Lc> arrayList3 = newToolbarDataManager.LJ;
                        if (arrayList3 != null) {
                            arrayList3.remove(model);
                        }
                        newToolbarDataManager.LJII.LIZJ(new C1623280sEd(model, 4, null));
                        return;
                    }
                    if (newToolbarDataManager.LJFF(message)) {
                        return;
                    }
                    newToolbarDataManager.LJIIIZ(message);
                    newToolbarDataManager.LIZIZ(model, message.opType);
                    return;
                }
                newToolbarDataManager.LJI(model, message.opType);
                return;
            }
            if (newToolbarDataManager.LJFF(message)) {
                return;
            }
            newToolbarDataManager.LJIIIZ(message);
            newToolbarDataManager.LIZIZ(model, message.opType);
        }
    }

    public final void onToolbarEvent(C1623420sEr c1623420sEr) {
        Map<ExtendedToolbarButton, View> map;
        Set<ExtendedToolbarButton> setKeySet;
        Map<ExtendedToolbarButton, View> map2;
        View view;
        C078V c078vLJFF;
        C078W c078wLIZ;
        boolean z = true;
        String string = null;
        if (c1623420sEr instanceof C1623280sEd) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onToolbarEvent:");
            C1623280sEd c1623280sEd = (C1623280sEd) c1623420sEr;
            C1888507Lc c1888507Lc = c1623280sEd.LIZJ;
            if (c1888507Lc != null) {
                string = c1888507Lc.toString();
            }
            sb.append(string);
            sb.append('-');
            sb.append(c1623280sEd.LIZLLL);
            sb.append('-');
            sb.append(c1623420sEr.LIZ);
            sb.append('-');
            sb.append(c1623420sEr.LIZIZ);
            ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
            switch (c1623420sEr.LIZ) {
                case 1:
                    this.h.LIZLLL("up", ((C1623280sEd) c1623420sEr).LIZLLL, new ALambdaS916S0100000_32(this, CameraPositionSearchWaitTime.DEFAULT));
                    break;
                case 2:
                    C1623280sEd c1623280sEd2 = (C1623280sEd) c1623420sEr;
                    this.h.LJII(c1623280sEd2.LIZLLL);
                    this.h.LIZ(c1623280sEd2.LIZLLL);
                    break;
                case 3:
                    this.h.LJII(((C1623280sEd) c1623420sEr).LIZLLL);
                    break;
                case 4:
                    C1623280sEd c1623280sEd3 = (C1623280sEd) c1623420sEr;
                    this.h.LJII(c1623280sEd3.LIZLLL);
                    this.h.LJI(c1623280sEd3.LIZLLL);
                    break;
                case 5:
                    ToolbarOperateManager toolbarOperateManager = this.h;
                    C1888507Lc toolbarButton = ((C1623280sEd) c1623420sEr).LIZLLL;
                    Integer num = c1623420sEr.LIZIZ;
                    toolbarOperateManager.getClass();
                    Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
                    if (num != null && num.intValue() == 1) {
                        c078vLJFF = C1673506aA.LIZJ();
                    } else {
                        z = false;
                        c078vLJFF = C1673506aA.LJFF();
                    }
                    Intrinsics.checkNotNull(c078vLJFF);
                    C1813906wo c1813906wo = toolbarOperateManager.LIZJ;
                    if (c1813906wo != null && (c078wLIZ = c1813906wo.LIZ(toolbarButton, z, toolbarOperateManager.LJ())) != null) {
                        c078vLJFF.LJJIJ(toolbarButton, c078wLIZ);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(toolbarButton);
                        sb2.append(" updating ");
                        sb2.append(c078wLIZ.getClass().getSimpleName());
                        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb2));
                        break;
                    } else {
                        ALogger.e("NewToolbarLog", "error, updating an unload behavior.");
                        break;
                    }
                case 6:
                    C1623280sEd c1623280sEd4 = (C1623280sEd) c1623420sEr;
                    C1888507Lc c1888507Lc2 = c1623280sEd4.LIZJ;
                    if (c1888507Lc2 != null) {
                        this.h.LJII(c1888507Lc2);
                        this.h.LIZ(c1623280sEd4.LIZJ);
                        this.h.LIZLLL("switch", c1623280sEd4.LIZLLL, new ALambdaS505S0200000_32(this, c1623420sEr, 61));
                        break;
                    }
                    break;
                case 7:
                    ToolbarOperateManager toolbarOperateManager2 = this.h;
                    C1888507Lc model = ((C1623280sEd) c1623420sEr).LIZLLL;
                    toolbarOperateManager2.getClass();
                    Intrinsics.checkNotNullParameter(model, "model");
                    toolbarOperateManager2.LIZLLL("refresh", model, new ALambdaS505S0200000_32(toolbarOperateManager2, model, 65));
                    break;
            }
            return;
        }
        if (!(c1623420sEr instanceof C1623340sEj)) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onToolbarEvent:");
        sb3.append(c1623420sEr.LIZ);
        sb3.append('-');
        sb3.append(c1623420sEr.LIZIZ);
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb3));
        int i = c1623420sEr.LIZ;
        if (i != 100) {
            if (i != 101) {
                return;
            }
            final ToolbarOperateManager toolbarOperateManager3 = this.h;
            List<C1888507Lc> list = ((C1623340sEj) c1623420sEr).LIZJ;
            toolbarOperateManager3.getClass();
            if (list == null) {
                return;
            }
            for (final C1888507Lc c1888507Lc3 : list) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("more ");
                sb4.append(c1888507Lc3.LIZIZ);
                AnchorMainPostOptUtils.post(new Runnable() { // from class: X.0sEo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        toolbarOperateManager3.LIZ(c1888507Lc3);
                    }
                }, StringBuilderCache.release(sb4), false);
            }
            return;
        }
        final ToolbarOperateManager toolbarOperateManager4 = this.h;
        List<C1888507Lc> list2 = ((C1623340sEj) c1623420sEr).LIZJ;
        toolbarOperateManager4.LIZLLL.clear();
        if (list2 != null) {
            for (final C1888507Lc c1888507Lc4 : list2) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("toolbar ");
                sb5.append(c1888507Lc4.LIZIZ);
                AnchorMainPostOptUtils.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarOperateManager$initToolbarData$1$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ToolbarLoadTimeStatsVM.Companion.LIZIZ(C04YG.LIZLLL(RoomContext.R9, toolbarOperateManager4.LIZ, 0L, 2)).YI0(c1888507Lc4.LIZ);
                        ToolbarOperateManager toolbarOperateManager5 = toolbarOperateManager4;
                        toolbarOperateManager5.LIZLLL("roomEnter", c1888507Lc4, new ALambdaS916S0100000_32(toolbarOperateManager5, 204));
                    }
                }, StringBuilderCache.release(sb5), false);
            }
        }
        if (!C1622030sCc.LIZ()) {
            return;
        }
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(ToolbarButton.COMMERCE.extended(), ToolbarButton.GAME_PROMOTE_AUDIENCE.extended());
        C078V c078vLJFF2 = C1673506aA.LJFF();
        if (!(c078vLJFF2 instanceof C078V) || c078vLJFF2 == null || (map = c078vLJFF2.LIZJ) == null || (setKeySet = ((HashMap) map).keySet()) == null) {
            return;
        }
        for (ExtendedToolbarButton extendedToolbarButton : setKeySet) {
            if (arrayListArrayListOf.contains(extendedToolbarButton) && c078vLJFF2.LJIIL(extendedToolbarButton) == null && (map2 = c078vLJFF2.LIZJ) != null && (view = (View) ((HashMap) map2).get(extendedToolbarButton)) != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
        }
    }

    public final void Yk1(Room room, InterfaceC1577450r2i interfaceC1577450r2i) {
        PropertyOwner propertyOwner;
        Disposable disposableSubscribe;
        boolean z;
        RoomRetrofitApi roomRetrofitApi;
        Observable<C941030aUE<Room>> roomInfoByScene;
        Observable<C941030aUE<Room>> observableObserveOn;
        Observable<C941030aUE<Room>> observableSubscribeOn;
        Disposable disposableSubscribe2;
        PropertyOwner propertyOwner2;
        Disposable disposableSubscribe3;
        Intrinsics.checkNotNullParameter(room, "room");
        ALogger.i("NewToolbarLog", "onRoomEnter");
        ToolbarLoadTimeStatsVM.Companion.LIZIZ(C04YG.LIZLLL(RoomContext.R9, this.b, 0L, 2)).Oz0("toolbar_true_load");
        InterfaceC1623120sEN interfaceC1623120sEN = this.i;
        if (interfaceC1623120sEN != null) {
            if (interfaceC1623120sEN.getCompositeDisposable() != null) {
                C1813906wo c1813906wo = this.g;
                DataCenter dataCenter = this.b;
                Context contextLJI = this.a;
                if (contextLJI == null) {
                    contextLJI = C1621630sBy.LJI();
                }
                Intrinsics.checkNotNull(contextLJI);
                c1813906wo.LJ(dataCenter, contextLJI, interfaceC1623120sEN);
            }
            InterfaceC1623120sEN interfaceC1623120sEN2 = this.i;
            if (interfaceC1623120sEN2 != null) {
                interfaceC1623120sEN2.xU(room, interfaceC1577450r2i);
                return;
            }
            return;
        }
        if (C1623430sEs.LIZ.getValue().booleanValue()) {
            al1();
        }
        if (!this.f.isDisposed()) {
            this.f.dispose();
        }
        this.f = new CompositeDisposable();
        NewToolbarDataManager newToolbarDataManager = new NewToolbarDataManager(this.b);
        this.e = newToolbarDataManager;
        this.c.LIZLLL = newToolbarDataManager;
        C1813906wo c1813906wo2 = this.g;
        DataCenter dataCenter2 = this.b;
        Context contextLJI2 = this.a;
        if (contextLJI2 == null) {
            contextLJI2 = C1621630sBy.LJI();
        }
        Intrinsics.checkNotNull(contextLJI2);
        c1813906wo2.LJ(dataCenter2, contextLJI2, null);
        ToolbarOperateManager toolbarOperateManager = this.h;
        C1813906wo componentConfigManager = this.g;
        toolbarOperateManager.getClass();
        Intrinsics.checkNotNullParameter(componentConfigManager, "componentConfigManager");
        toolbarOperateManager.LIZJ = componentConfigManager;
        if (C1623450sEu.LIZ.getValue().booleanValue()) {
            NewToolbarDataManager newToolbarDataManager2 = this.e;
            if (newToolbarDataManager2 != null && (propertyOwner2 = newToolbarDataManager2.LJIIIIZZ) != null && (disposableSubscribe3 = propertyOwner2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 198), 138), new AConsumerS119S0100000_32((Function1) AFLambdaS390S0000000_32.get$arr$(98), 138))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe3, this.f);
            }
        } else {
            NewToolbarDataManager newToolbarDataManager3 = this.e;
            if (newToolbarDataManager3 != null && (propertyOwner = newToolbarDataManager3.LJIIIIZZ) != null && (disposableSubscribe = propertyOwner.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 199), 138))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, this.f);
            }
        }
        C1623170sES.LIZ.clear();
        ALambdaS608S0200000_32 aLambdaS608S0200000_32 = new ALambdaS608S0200000_32(this, room, 6);
        boolean z2 = true;
        if (room.roomCart != null) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = room.hasCommerceGoods;
        if (z || !z3) {
            z2 = false;
        }
        if ((LIVE_ENABLE_ANCHOR_TOOLBAR_BACKUP_REQ.INSTANCE.getValue().booleanValue() && isAnchor()) || !z2) {
            aLambdaS608S0200000_32.invoke("Direct Load", room.toolbarData);
            return;
        }
        C1713006gX.LIZLLL().getClass();
        LiveClient liveClient = LiveClient.get();
        if (liveClient == null || (roomRetrofitApi = (RoomRetrofitApi) liveClient.getService(RoomRetrofitApi.class)) == null || (roomInfoByScene = roomRetrofitApi.getRoomInfoByScene(room.getId(), "check_toolbar")) == null || (observableObserveOn = roomInfoByScene.observeOn(AndroidSchedulers.mainThread())) == null || (observableSubscribeOn = observableObserveOn.subscribeOn(Schedulers.io())) == null || (disposableSubscribe2 = observableSubscribeOn.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS226S0300000_3(this, (BottomToolbarViewModel) room, (Room) aLambdaS608S0200000_32, (Function2<? super String, ? super LiveToolbarData, Unit>) 15), 138), new AConsumerS119S0100000_32((Function1) new ALambdaS476S0200000_3((Function2) aLambdaS608S0200000_32, (Function2<? super String, ? super LiveToolbarData, Unit>) room, (Room) 80), 138))) == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableSubscribe2, this.f);
    }

    public BottomToolbarViewModel(Context context, DataCenter dataCenter, boolean z) {
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        InterfaceC1623120sEN interfaceC1623120sENCreateBottomToolbarViewModelImpl;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = context;
        this.b = dataCenter;
        this.c = new ButtonReplaceDialogManager(dataCenter);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 280));
        this.f = new CompositeDisposable();
        this.g = new C1813906wo();
        this.h = new ToolbarOperateManager(dataCenter);
        C471310ITm.LIZ(Boolean.valueOf(C1888807Lf.LIZIZ()), AFLambdaS299S0000000_3.get$arr$(213));
        ToolbarComponentCheckManager.LIZIZ(dataCenter);
        if (ToolbarDynamicConfig.useNewLoad(z)) {
            IToolbarService iToolbarService = (IToolbarService) ServiceManager.getService(IToolbarService.class);
            if (iToolbarService != null) {
                interfaceC1623120sENCreateBottomToolbarViewModelImpl = iToolbarService.createBottomToolbarViewModelImpl(this.a, dataCenter);
            } else {
                interfaceC1623120sENCreateBottomToolbarViewModelImpl = null;
            }
            this.i = interfaceC1623120sENCreateBottomToolbarViewModelImpl;
        } else {
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && (interfaceC1702406epLJIIL = roomContextLIZLLL.LJIIL()) != null) {
                interfaceC1702406epLJIIL.LIZ(new ALambdaS887S0100000_3(this, 617));
            }
            if (!C1623430sEs.LIZ.getValue().booleanValue()) {
                al1();
            }
        }
        ALogger.i("NewToolbarLog", "ViewModel init finish");
        this.j = 5L;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d2 A[PHI: r6
      0x00d2: PHI (r6v14 X.07Lc) = (r6v4 X.07Lc), (r6v17 X.07Lc) binds: [B:39:0x00d0, B:26:0x009f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Zk1(android.content.Context r25, long r26, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction r28, X.InterfaceC1460300nzl r29) {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.BottomToolbarViewModel.Zk1(android.content.Context, long, com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction, X.0nzl):void");
    }
}
