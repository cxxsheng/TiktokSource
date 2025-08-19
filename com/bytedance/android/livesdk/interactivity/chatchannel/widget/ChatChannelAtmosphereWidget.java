package com.bytedance.android.livesdk.interactivity.chatchannel.widget;

import X.AbstractC1602990rhu;
import X.C1578490r4O;
import X.C1579100r5N;
import X.C1580100r6z;
import X.C1580220r7B;
import X.C1580230r7C;
import X.C1580250r7E;
import X.C1580260r7F;
import X.InterfaceC1579000r5D;
import X.InterfaceC1580200r79;
import X.InterfaceC1580270r7G;
import X.InterfaceC1580710r7y;
import X.InterfaceC1606650rno;
import X.InterfaceC1640970shA;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.ChatChannelAtmosphereWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelAtmosphereWidget extends RoomRecyclableWidget implements OnMessageListener {
    public CompositeDisposable a;
    public InterfaceC1580200r79 b;
    public C1580250r7E<C1580100r6z> c;
    public boolean d;
    public final C1580230r7C e = new InterfaceC1580270r7G<C1580100r6z>() { // from class: X.0r7C
        @Override // X.InterfaceC1580270r7G
        public final void LIZ(C1580260r7F<C1580100r6z> assetsDownloadModel) {
            Intrinsics.checkNotNullParameter(assetsDownloadModel, "assetsDownloadModel");
            ChatChannelAtmosphereWidget chatChannelAtmosphereWidget = this.LIZ;
            if (!chatChannelAtmosphereWidget.d && chatChannelAtmosphereWidget.dataCenter != null) {
                RoomContext dataContext = chatChannelAtmosphereWidget.getDataContext();
                DataCenter dataCenter = chatChannelAtmosphereWidget.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                if (ChatChannelUtils.LJIIL(dataContext, dataCenter)) {
                    chatChannelAtmosphereWidget.Ig("startPlay");
                    InterfaceC1580200r79 interfaceC1580200r79 = chatChannelAtmosphereWidget.b;
                    if (interfaceC1580200r79 != null) {
                        interfaceC1580200r79.LIZ(new C1580300r7J(assetsDownloadModel.LIZIZ, 4));
                        return;
                    }
                    return;
                }
            }
            chatChannelAtmosphereWidget.Jg("start play, blockMessage = true");
        }
    };
    public final C1580220r7B f = new InterfaceC1606650rno() { // from class: X.0r7B
        public boolean LIZ;

        @Override // X.InterfaceC1606650rno
        public final void LIZ(int i, int i2) {
        }

        @Override // X.InterfaceC1606650rno
        public final /* synthetic */ void LIZIZ(Map map) {
        }

        @Override // X.InterfaceC1606650rno
        public final void LIZJ(float f, float f2, float f3, float f4) {
        }

        @Override // X.InterfaceC1606650rno
        public final /* synthetic */ void onFirstFrame() {
        }

        @Override // X.InterfaceC1606650rno
        public final void onStop() {
            this.LIZIZ.Ig("play onStop");
        }

        @Override // X.InterfaceC1606650rno
        public final void onEnd() {
            this.LIZIZ.Ig("play onEnd");
            this.LIZ = false;
        }

        @Override // X.InterfaceC1606650rno
        public final void onStart() {
            this.LIZIZ.Ig("play onStart");
            if (!this.LIZ) {
                this.LIZ = true;
                C1578730r4m.LJII("livesdk_match_chat_effect_show", null);
            }
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d38cc;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        Ig("onUnload");
        CompositeDisposable compositeDisposable = this.a;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        Jg("on unload");
        this.b = null;
    }

    public final void Ig(String str) {
        ALogger.i("ChatChannelAtmosphereWidget", str);
    }

    public final void Jg(String str) {
        Ig(str);
        InterfaceC1580200r79 interfaceC1580200r79 = this.b;
        if (interfaceC1580200r79 != null) {
            interfaceC1580200r79.release();
        }
        C1580250r7E<C1580100r6z> c1580250r7E = this.c;
        if (c1580250r7E != null) {
            c1580250r7E.LIZJ.clear();
            c1580250r7E.LIZLLL.LIZ = null;
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        boolean zBooleanValue;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        IAssetsManager assetsManager = ((IGiftServiceExternal) ServiceManager.LJIIJ(IGiftServiceExternal.class)).getAssetsManager();
        if (assetsManager != null) {
            RoomContext dataContext = getDataContext();
            if (dataContext != null && (interfaceC1702306eoIsAnchor = dataContext.isAnchor()) != null) {
                zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
            } else {
                zBooleanValue = false;
            }
            this.c = new C1580250r7E<>(zBooleanValue, assetsManager);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        InterfaceC1580710r7y interfaceC1580710r7yLIZ;
        InterfaceC1702406ep<InterfaceC1579000r5D> interfaceC1702406epMS;
        Ig("onLoad");
        this.a = new CompositeDisposable();
        RoomContext roomContext = getRoomContext();
        if (roomContext != null && (interfaceC1580710r7yLIZ = C1578490r4O.LIZ(roomContext)) != null && (interfaceC1702406epMS = interfaceC1580710r7yLIZ.MS()) != null) {
            interfaceC1702406epMS.LIZ(new ALambdaS916S0100000_32(this, 612));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (this.d || !(iMessage instanceof C1580100r6z) || C1579100r5N.LIZ((AbstractC1602990rhu) iMessage) != ChatChannelUtils.LIZLLL(getDataContext())) {
            return;
        }
        final C1580260r7F c1580260r7F = new C1580260r7F();
        c1580260r7F.LIZ = ((C1580100r6z) iMessage).b;
        c1580260r7F.LIZJ = System.currentTimeMillis();
        final C1580250r7E<C1580100r6z> c1580250r7E = this.c;
        if (c1580250r7E != null) {
            C1580230r7C successListener = this.e;
            Intrinsics.checkNotNullParameter(successListener, "successListener");
            c1580250r7E.LIZJ.add(c1580260r7F);
            c1580250r7E.LIZLLL.LIZ = successListener;
            if (c1580250r7E.LIZIZ.Wa(c1580260r7F.LIZ) == null) {
                c1580250r7E.LIZIZ.jb(new InterfaceC1640970shA() { // from class: X.0r7D
                    @Override // X.InterfaceC1640970shA
                    public final void LIZIZ() {
                        c1580250r7E.LIZIZ.jd(this);
                    }

                    @Override // X.InterfaceC1640970shA
                    public final void LIZ(List<? extends IAssetsModel> assetsModels) {
                        Intrinsics.checkNotNullParameter(assetsModels, "assetsModels");
                        C1580250r7E<AbstractC1602990rhu> c1580250r7E2 = c1580250r7E;
                        c1580250r7E2.LIZIZ.Kg0(c1580260r7F.LIZ, c1580250r7E2.LIZLLL, 4);
                        c1580250r7E.LIZIZ.jd(this);
                    }
                });
                c1580250r7E.LIZIZ.Mv0(4, c1580260r7F.LIZ, "fetchAssetById", c1580250r7E.LIZ);
                return;
            }
            c1580250r7E.LIZIZ.Kg0(c1580260r7F.LIZ, c1580250r7E.LIZLLL, 4);
        }
    }
}
