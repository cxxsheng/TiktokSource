package com.bytedance.android.livesdk.chatroom.publicscreen;

import X.AbstractC1588240rK7;
import X.AbstractC1588420rKP;
import X.C1578450r4K;
import X.C1586700rHd;
import X.C2471409fZ;
import X.C2533109pW;
import X.InterfaceC1162204Zt;
import X.InterfaceC1585630rFu;
import Y.AConsumerS93S0100000_5;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.message.model.RoomMessage;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public final class GamePublicScreenPlugin extends AbstractC1588240rK7 implements Observer<KVData>, OnMessageListener {
    public static final /* synthetic */ int g = 0;
    public final DataCenter b;
    public final RoomContext c;
    public final boolean d;
    public final List<AbstractC1588420rKP> e;
    public CompositeDisposable f;

    @Override // X.AbstractC1588240rK7
    public final void LJIILLIIL() {
        ((ArrayList) this.e).clear();
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public static Integer LJIJ(RoomMessage roomMessage) {
        Text displayText;
        ITextFormat defaultFormat;
        String color;
        try {
            CommonMessageData commonMessageData = roomMessage.baseMessage;
            if (commonMessageData != null && (displayText = commonMessageData.getDisplayText()) != null && (defaultFormat = displayText.getDefaultFormat()) != null && (color = defaultFormat.getColor()) != null) {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
            }
            return null;
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.pub.gam96", "pacol", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LJIJI(C1586700rHd c1586700rHd) {
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtQQ;
        InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL = LJIILJJIL();
        if (interfaceC1585630rFuLJIILJJIL != null && (interfaceC1162204ZtQQ = interfaceC1585630rFuLJIILJJIL.qQ()) != null && !interfaceC1162204ZtQQ.getValue().booleanValue()) {
            InterfaceC1585630rFu interfaceC1585630rFuLJIILJJIL2 = LJIILJJIL();
            if (interfaceC1585630rFuLJIILJJIL2 != null) {
                interfaceC1585630rFuLJIILJJIL2.Y8(c1586700rHd);
                return;
            }
            return;
        }
        ((ArrayList) this.e).add(c1586700rHd);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        C2533109pW c2533109pW;
        if (iMessage instanceof C2471409fZ) {
            C2471409fZ c2471409fZ = (C2471409fZ) iMessage;
            if (c2471409fZ.b == 1 && !TextUtils.isEmpty(c2471409fZ.c) && (c2533109pW = (C2533109pW) GsonProtectorUtils.fromJson(GsonHelper.get(), c2471409fZ.c, C2533109pW.class)) != null && c2533109pW.LIZIZ() == 1 && !TextUtils.isEmpty(c2533109pW.LIZ())) {
                LJIJI(C1578450r4K.LIZ(null, PSMessageAction.UNKNOW, PublicScreenConfig$MessageModelType.GAME_ANCHOR_GAME_STATE, null, null, c2533109pW.LIZ(), false, false, false));
            }
        }
    }

    @Override // X.AbstractC1588240rK7
    public final void LJIILL(InterfaceC1585630rFu publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        this.f = new CompositeDisposable();
        if (LiveFlavorUtils.isDouyin && !this.c.isAnchor().getValue().booleanValue()) {
            this.c.LJIIL().LIZ(new ALambdaS889S0100000_5(this, 91));
            Object obj = this.b.get("data_room_game_extra_status", (String) null);
            if (obj != null) {
                onChanged(new KVData("data_room_game_extra_status", obj));
            }
            this.b.observe("data_room_game_extra_status", this);
        }
        if (this.c.Yl1().getValue() == LiveMode.VIDEO) {
            this.b.observe("CMD_INTERCT_AUDIO_ZHUFEN_BUBBLE", this);
        }
        if (this.d) {
            this.b.observe("data_push_2_public_screen_message", this);
        }
        Disposable disposableSubscribe = publicScreenContext.qQ().onValueChanged().subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5(this, 92), 17));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        CompositeDisposable compositeDisposable = this.f;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
    }

    @Override // androidx.lifecycle.Observer
    /* renamed from: LJIIZILJ, reason: merged with bridge method [inline-methods] */
    public final void onChanged(KVData kVData) {
        JSONObject jSONObject;
        RoomMessage roomMessage;
        CommonMessageData commonMessageData;
        Text displayText;
        RoomMessage roomMessage2;
        CommonMessageData commonMessageData2;
        Text displayText2;
        if (kVData == null) {
            return;
        }
        String key = kVData.getKey();
        int iHashCode = key.hashCode();
        if (iHashCode != 80048643) {
            if (iHashCode != 1114022349) {
                if (iHashCode == 1969428479 && key.equals("data_room_game_extra_status") && (roomMessage2 = (RoomMessage) kVData.getData()) != null) {
                    PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType = PublicScreenConfig$MessageModelType.GAME_ANCHOR_GAME_STATE;
                    String content = roomMessage2.getContent();
                    if (content == null && ((commonMessageData2 = roomMessage2.baseMessage) == null || (displayText2 = commonMessageData2.getDisplayText()) == null || (content = displayText2.getDefaultPattern()) == null)) {
                        content = "";
                    }
                    LJIJI(C1578450r4K.LIZ(null, PSMessageAction.UNKNOW, publicScreenConfig$MessageModelType, null, LJIJ(roomMessage2), content, false, false, false));
                    return;
                }
                return;
            }
            if (!key.equals("data_push_2_public_screen_message") || (roomMessage = (RoomMessage) kVData.getData()) == null) {
                return;
            }
            PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType2 = PublicScreenConfig$MessageModelType.GAME_OPEN_APP_STATUS;
            String content2 = roomMessage.getContent();
            if (content2 == null && ((commonMessageData = roomMessage.baseMessage) == null || (displayText = commonMessageData.getDisplayText()) == null || (content2 = displayText.getDefaultPattern()) == null)) {
                content2 = "";
            }
            LJIJI(C1578450r4K.LIZ(null, PSMessageAction.UNKNOW, publicScreenConfig$MessageModelType2, null, LJIJ(roomMessage), content2, false, false, false));
            return;
        }
        if (!key.equals("CMD_INTERCT_AUDIO_ZHUFEN_BUBBLE") || (jSONObject = (JSONObject) kVData.getData()) == null) {
            return;
        }
        String strOptString = jSONObject.optString("enterRoomText");
        String strOptString2 = jSONObject.optString("text");
        boolean zOptBoolean = jSONObject.optBoolean("isFromEnterRoom");
        if (jSONObject.optBoolean("isAnchor")) {
            if (TextUtils.isEmpty(strOptString2)) {
                return;
            }
            PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType3 = PublicScreenConfig$MessageModelType.GAME_ZHUFEN_BUBBLE_TEXT;
            Intrinsics.checkNotNull(strOptString2);
            LJIJI(C1578450r4K.LIZ(null, PSMessageAction.UNKNOW, publicScreenConfig$MessageModelType3, null, null, strOptString2, false, false, false));
            return;
        }
        if (zOptBoolean) {
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType4 = PublicScreenConfig$MessageModelType.GAME_ZHUFEN_BUBBLE_TEXT;
            Intrinsics.checkNotNull(strOptString);
            LJIJI(C1578450r4K.LIZ(null, PSMessageAction.UNKNOW, publicScreenConfig$MessageModelType4, null, null, strOptString, false, false, false));
            return;
        }
        if (TextUtils.isEmpty(strOptString2)) {
            return;
        }
        PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType5 = PublicScreenConfig$MessageModelType.GAME_ZHUFEN_BUBBLE_TEXT;
        Intrinsics.checkNotNull(strOptString2);
        LJIJI(C1578450r4K.LIZ(null, PSMessageAction.UNKNOW, publicScreenConfig$MessageModelType5, null, null, strOptString2, false, false, false));
    }

    public GamePublicScreenPlugin(DataCenter dataCenter, RoomContext roomContext) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.b = dataCenter;
        this.c = roomContext;
        this.d = true;
        this.e = new ArrayList();
    }
}
