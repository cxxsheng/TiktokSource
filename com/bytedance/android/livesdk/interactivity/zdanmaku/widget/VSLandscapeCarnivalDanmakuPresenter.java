package com.bytedance.android.livesdk.interactivity.zdanmaku.widget;

import X.C06AH;
import X.C1577500r2n;
import X.C1598370raS;
import X.C1599260rbt;
import X.InterfaceC1584170rDY;
import X.InterfaceC1594020rTR;
import X.InterfaceC1599000rbT;
import X.InterfaceC1599280rbv;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class VSLandscapeCarnivalDanmakuPresenter extends CarnivalDanmakuPresenter {
    public boolean u;
    public boolean v;
    public final VSLandscapeCarnivalDanmakuPresenter$cacheMessage$1 w;
    public final C1599260rbt x;

    @Override // com.bytedance.android.livesdk.interactivity.zdanmaku.widget.CarnivalDanmakuPresenter
    public final C1598370raS LJJJJZI() {
        return this.x;
    }

    @Override // com.bytedance.android.livesdk.interactivity.zdanmaku.widget.CarnivalDanmakuPresenter, com.bytedance.android.livesdk.chatroom.presenter.WidgetPresenter, X.C06GX
    public final void detachView() {
        super.detachView();
        clear();
    }

    @Override // com.bytedance.android.livesdk.interactivity.zdanmaku.widget.CarnivalDanmakuPresenter
    public final void LJJLIIIIJ() {
        InterfaceC1599280rbv interfaceC1599280rbv;
        this.u = true;
        Iterator<InterfaceC1594020rTR> it = iterator();
        while (it.hasNext()) {
            LJJL(it.next());
        }
        clear();
        if (C06AH.LIZ().LIZLLL() && !LJJJZ() && (interfaceC1599280rbv = (InterfaceC1599280rbv) getViewInterface()) != null) {
            interfaceC1599280rbv.wg();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.bytedance.android.livesdk.interactivity.zdanmaku.widget.VSLandscapeCarnivalDanmakuPresenter$cacheMessage$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0rbt] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0rbm] */
    public VSLandscapeCarnivalDanmakuPresenter(final BarrageWidgetContext barrageWidgetContext) {
        BarrageSetting barrageSettingLIZ;
        super(barrageWidgetContext);
        boolean z = false;
        if (C06AH.LIZ().LIZLLL() && (barrageSettingLIZ = InterfaceC1584170rDY.LIZLLL.LIZ()) != null && !barrageSettingLIZ.isCarnivalBarrageOpen()) {
            z = true;
        }
        this.v = z;
        this.w = new LimitQueue<InterfaceC1594020rTR>() { // from class: com.bytedance.android.livesdk.interactivity.zdanmaku.widget.VSLandscapeCarnivalDanmakuPresenter$cacheMessage$1
            @Override // com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue
            public void checkLimit() {
                if (size() > getLimitSize()) {
                    InterfaceC1594020rTR interfaceC1594020rTRPoll = poll();
                    if (interfaceC1594020rTRPoll.isSelfSendFake()) {
                        Intrinsics.checkNotNull(interfaceC1594020rTRPoll);
                        add(interfaceC1594020rTRPoll);
                    }
                }
            }

            public /* bridge */ boolean contains(InterfaceC1594020rTR interfaceC1594020rTR) {
                return super.contains((Object) interfaceC1594020rTR);
            }

            public /* bridge */ int indexOf(InterfaceC1594020rTR interfaceC1594020rTR) {
                return super.indexOf((Object) interfaceC1594020rTR);
            }

            public /* bridge */ int lastIndexOf(InterfaceC1594020rTR interfaceC1594020rTR) {
                return super.lastIndexOf((Object) interfaceC1594020rTR);
            }

            @Override // com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue, java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
            public final /* bridge */ InterfaceC1594020rTR remove(int i) {
                return removeAt(i);
            }

            @Override // com.bytedance.android.livesdk.interactivity.common.utils.LimitQueue
            public /* bridge */ InterfaceC1594020rTR removeAt(int i) {
                return remove(i);
            }

            @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
            public final /* bridge */ boolean contains(Object obj) {
                if (!(obj instanceof InterfaceC1594020rTR)) {
                    return false;
                }
                return contains((InterfaceC1594020rTR) obj);
            }

            @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
            public final /* bridge */ int indexOf(Object obj) {
                if (!(obj instanceof InterfaceC1594020rTR)) {
                    return -1;
                }
                return indexOf((InterfaceC1594020rTR) obj);
            }

            @Override // java.util.LinkedList, java.util.AbstractList, java.util.List
            public final /* bridge */ int lastIndexOf(Object obj) {
                if (!(obj instanceof InterfaceC1594020rTR)) {
                    return -1;
                }
                return lastIndexOf((InterfaceC1594020rTR) obj);
            }

            @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
            public final /* bridge */ boolean remove(Object obj) {
                if (!(obj instanceof InterfaceC1594020rTR)) {
                    return false;
                }
                return remove((InterfaceC1594020rTR) obj);
            }

            public /* bridge */ boolean remove(InterfaceC1594020rTR interfaceC1594020rTR) {
                return super.remove((Object) interfaceC1594020rTR);
            }
        };
        final ?? r1 = new InterfaceC1599000rbT<InterfaceC1594020rTR>() { // from class: X.0rbm
            @Override // X.InterfaceC1599000rbT
            public final boolean LIZ() {
                int iLLIIJI;
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    iLLIIJI = interfaceC1599280rbv.LLIIJI();
                } else {
                    iLLIIJI = 0;
                }
                if (iLLIIJI >= this.LIZ.e) {
                    return false;
                }
                return true;
            }

            @Override // X.InterfaceC1599000rbT
            public final void LIZIZ(InterfaceC1594020rTR interfaceC1594020rTR) {
                InterfaceC1594020rTR danmaku = interfaceC1594020rTR;
                Intrinsics.checkNotNullParameter(danmaku, "danmaku");
                InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.LIZ.getViewInterface();
                if (interfaceC1599280rbv != null) {
                    interfaceC1599280rbv.LJLI(danmaku, danmaku.isSelfSendFake());
                }
            }
        };
        this.x = new C1598370raS(barrageWidgetContext, this, r1) { // from class: X.0rbt
            public final C1599170rbk LJFF;

            @Override // X.AbstractC1599010rbU
            public final InterfaceC1598320raN<InterfaceC1594020rTR> LJI() {
                return this.LJFF;
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.0rbk] */
            {
                this.LJFF = new InterfaceC1598320raN<InterfaceC1594020rTR>() { // from class: X.0rbk
                    @Override // X.InterfaceC1598320raN
                    public final void LIZ(InterfaceC1594020rTR interfaceC1594020rTR) {
                        InterfaceC1594020rTR data = interfaceC1594020rTR;
                        Intrinsics.checkNotNullParameter(data, "data");
                        if (data.isSelfSendFake()) {
                            InterfaceC1599280rbv interfaceC1599280rbv = (InterfaceC1599280rbv) this.getViewInterface();
                            if (interfaceC1599280rbv != null) {
                                interfaceC1599280rbv.LJLI(data, data.isSelfSendFake());
                                return;
                            }
                            return;
                        }
                        C1599260rbt c1599260rbt = this;
                        c1599260rbt.getClass();
                        ((LinkedList) c1599260rbt.LJ).add(data);
                        c1599260rbt.LJIIJ();
                    }
                };
            }
        };
    }

    @Override // com.bytedance.android.livesdk.interactivity.zdanmaku.widget.CarnivalDanmakuPresenter
    public final void LJJJJL(InterfaceC1594020rTR chatMessage) {
        Intrinsics.checkNotNullParameter(chatMessage, "chatMessage");
        if (this.d.LIZ.booleanValue() && ((LinkedList) this.i).size() >= this.d.LIZLLL) {
            return;
        }
        if (chatMessage.isSelfSendFake()) {
            ((LinkedList) this.i).add(0, chatMessage);
        } else {
            ((LinkedList) this.i).add(chatMessage);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.zdanmaku.widget.CarnivalDanmakuPresenter, com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IBaseLiveMessage iBaseLiveMessage;
        if (!this.v && (iMessage instanceof IBaseLiveMessage) && (iBaseLiveMessage = (IBaseLiveMessage) iMessage) != null && Intrinsics.areEqual(iBaseLiveMessage.getMessageMethod(), "WebcastChatMessage")) {
            InterfaceC1594020rTR.LLLII.getClass();
            InterfaceC1594020rTR interfaceC1594020rTRLIZ = C1577500r2n.LIZ(iBaseLiveMessage);
            if (this.u) {
                LJJL(interfaceC1594020rTRLIZ);
            } else {
                if (interfaceC1594020rTRLIZ == null) {
                    return;
                }
                add(interfaceC1594020rTRLIZ);
            }
        }
    }
}
