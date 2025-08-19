package com.bytedance.android.live.draggablecomponent;

import X.AnonymousClass0671;
import X.C06GX;
import X.C06O5;
import X.C06O9;
import X.C06OA;
import X.C06OB;
import X.C15812060x;
import X.C1596210rWy;
import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC1162304Zu;
import X.InterfaceC1596470rXO;
import Y.AConsumerS91S0100000_3;
import android.text.SpannableString;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.message.model.InfoBoxMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DraggableComponentPresenter extends C06GX<C06O9> implements Observer<KVData>, OnMessageListener {
    public final DataCenter b;
    public Disposable d;
    public IMessageManager e;
    public final CompositeDisposable c = new CompositeDisposable();
    public final List<Integer> f = CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(MessageType.INFO_BOX_MESSAGE.getIntType()));

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.c.clear();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        IMessageManager iMessageManager = this.e;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public DraggableComponentPresenter(DataCenter dataCenter) {
        this.b = dataCenter;
    }

    public static void LJJJJL(InfoBoxMessage infoBoxSyncData) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        Intrinsics.checkNotNullParameter(infoBoxSyncData, "infoBoxSyncData");
        Long l = infoBoxSyncData.scene;
        if (l != null && l.longValue() == 0) {
            Text text = infoBoxSyncData.title;
            if (text != null) {
                AnonymousClass0671.LIZ.getClass();
                C1596210rWy.LIZIZ.LJ(text, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.06OC
                    @Override // X.InterfaceC1596470rXO
                    public final void LIZ(IImageModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    @Override // X.InterfaceC1596470rXO
                    public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                        InterfaceC1162304Zu interfaceC1162304Zu2;
                        Intrinsics.checkNotNullParameter(spannable, "spannable");
                        Intrinsics.checkNotNullParameter(info, "info");
                        C06OB.g.getClass();
                        C06OB c06obLIZ = C06O5.LIZ();
                        if (c06obLIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c06obLIZ.c.LIZ(c06obLIZ, C06OB.h[1])) != null) {
                            interfaceC1162304Zu2.setValue(spannable);
                        }
                    }
                });
            }
            Text text2 = infoBoxSyncData.foldTitle;
            if (text2 != null) {
                AnonymousClass0671.LIZ.getClass();
                C1596210rWy.LIZIZ.LJ(text2, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.06OD
                    @Override // X.InterfaceC1596470rXO
                    public final void LIZ(IImageModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    @Override // X.InterfaceC1596470rXO
                    public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                        InterfaceC1162304Zu interfaceC1162304Zu2;
                        Intrinsics.checkNotNullParameter(spannable, "spannable");
                        Intrinsics.checkNotNullParameter(info, "info");
                        C06OB.g.getClass();
                        C06OB c06obLIZ = C06O5.LIZ();
                        if (c06obLIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c06obLIZ.b.LIZ(c06obLIZ, C06OB.h[0])) != null) {
                            interfaceC1162304Zu2.setValue(spannable);
                        }
                    }
                });
            }
            Text text3 = infoBoxSyncData.content;
            if (text3 != null) {
                AnonymousClass0671.LIZ.getClass();
                C1596210rWy.LIZIZ.LJ(text3, null, new C15812060x(0.0f), new InterfaceC1596470rXO() { // from class: X.06OE
                    @Override // X.InterfaceC1596470rXO
                    public final void LIZ(IImageModel model) {
                        Intrinsics.checkNotNullParameter(model, "model");
                    }

                    @Override // X.InterfaceC1596470rXO
                    public final void LIZJ(SpannableString spannable, C1596560rXX info) {
                        InterfaceC1162304Zu interfaceC1162304Zu2;
                        Intrinsics.checkNotNullParameter(spannable, "spannable");
                        Intrinsics.checkNotNullParameter(info, "info");
                        C06OB.g.getClass();
                        C06OB c06obLIZ = C06O5.LIZ();
                        if (c06obLIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c06obLIZ.d.LIZ(c06obLIZ, C06OB.h[2])) != null) {
                            interfaceC1162304Zu2.setValue(spannable);
                        }
                    }
                });
            }
            C06OB.g.getClass();
            C06OB c06obLIZ = C06O5.LIZ();
            if (c06obLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c06obLIZ.e.LIZ(c06obLIZ, C06OB.h[3])) != null) {
                interfaceC1162304Zu.setValue(infoBoxSyncData.background);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        IMessageManager iMessageManager;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1434292000 && key.equals("data_message_manager") && (iMessageManager = (IMessageManager) kVData.getData()) != null) {
            this.e = iMessageManager;
            Iterator<T> it = this.f.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                IMessageManager iMessageManager2 = this.e;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(iIntValue, this);
                }
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (!(iMessage instanceof InfoBoxMessage)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("组件消息触达 消息类型: ");
        InfoBoxMessage infoBoxMessage = (InfoBoxMessage) iMessage;
        sb.append(infoBoxMessage.action);
        ALogger.i("DraggableComponentPresenter", StringBuilderCache.release(sb));
        Long l = infoBoxMessage.action;
        long jLongValue = 0;
        if (l != null) {
            if (l.longValue() == 0) {
                getViewInterface().Z8(new C06OA(0L, infoBoxMessage));
                return;
            }
            if (l.longValue() != 1) {
                return;
            }
            Disposable disposable = this.d;
            if (disposable != null) {
                disposable.dispose();
            }
            Observable observableJust = Observable.just(1);
            Long l2 = infoBoxMessage.delay;
            if (l2 != null) {
                jLongValue = l2.longValue();
            }
            Observable observableDelay = observableJust.delay(jLongValue, TimeUnit.MILLISECONDS);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.d = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, iMessage, 10), 37));
        }
    }
}
