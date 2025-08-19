package com.bytedance.android.livesdk.interactivity.api.publicscreen.api;

import X.InterfaceC1591580rPV;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class BaseTimingUpdater<T> {
    public final List<InterfaceC1591580rPV<T>> LIZ = new ArrayList();
    public final TransmitHandler LIZIZ;

    public abstract void LIZ();

    public abstract long LIZIZ();

    public void LJ() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
    }

    /* loaded from: classes13.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class HandlerMessage {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ HandlerMessage[] $VALUES;
            public static final HandlerMessage UPDATE;

            public static EnumEntries<HandlerMessage> getEntries() {
                return $ENTRIES;
            }

            public static HandlerMessage[] values() {
                return (HandlerMessage[]) $VALUES.clone();
            }

            static {
                HandlerMessage handlerMessage = new HandlerMessage();
                UPDATE = handlerMessage;
                HandlerMessage[] handlerMessageArr = {handlerMessage};
                $VALUES = handlerMessageArr;
                $ENTRIES = EnumEntriesKt.enumEntries(handlerMessageArr);
            }

            public static HandlerMessage valueOf(String str) {
                return (HandlerMessage) Enum.valueOf(HandlerMessage.class, str);
            }
        }
    }

    public final void LIZJ() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
        this.LIZIZ.sendEmptyMessageDelayed(Companion.HandlerMessage.UPDATE.ordinal(), LIZIZ());
    }

    public void LIZLLL() {
        QmiHandler.removeCallbacksAndMessages2(this.LIZIZ, null);
        this.LIZIZ.sendEmptyMessageDelayed(Companion.HandlerMessage.UPDATE.ordinal(), LIZIZ());
    }

    public BaseTimingUpdater() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback(this) { // from class: X.0rMV
            public final /* synthetic */ BaseTimingUpdater<T> a;

            {
                this.a = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message it) {
                try {
                    StackCarrier.replay(it);
                    Intrinsics.checkNotNullParameter(it, "it");
                    int i = it.what;
                    BaseTimingUpdater.Companion.HandlerMessage handlerMessage = BaseTimingUpdater.Companion.HandlerMessage.UPDATE;
                    if (i == handlerMessage.ordinal()) {
                        BaseTimingUpdater<T> baseTimingUpdater = this.a;
                        baseTimingUpdater.LIZ();
                        baseTimingUpdater.LIZIZ.sendEmptyMessageDelayed(handlerMessage.ordinal(), baseTimingUpdater.LIZIZ());
                    }
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "BaseTimingUpdater_<init>_handler");
        this.LIZIZ = transmitHandler;
    }
}
