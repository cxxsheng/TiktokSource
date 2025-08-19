package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ugc.live.sdk.message.data.HistoryMessageFetchParams;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0rQF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592040rQF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("HISTORY_COMMENT_TAG", msg);
    }

    public static boolean LIZ(IMessage message, IMessageManager iMessageManager) {
        List<IInterceptor> listEmptyList;
        IMessageManagerV2 iMessageManagerV2;
        C1DHL messageConfig;
        C1DHK c1dhkLJ;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(iMessageManager instanceof IMessageManagerV2) || (iMessageManagerV2 = (IMessageManagerV2) iMessageManager) == null || (messageConfig = iMessageManagerV2.getMessageConfig()) == null || (c1dhkLJ = messageConfig.LJ()) == null || (listEmptyList = c1dhkLJ.getInterceptors()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<IInterceptor> it = listEmptyList.iterator();
        while (it.hasNext()) {
            if (it.next().onMessage(message)) {
                return true;
            }
        }
        return false;
    }

    public static Disposable LIZIZ(final IMessageManager iMessageManager, C1591680rPf listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = C1591610rPY.LIZLLL();
        if (C1591610rPY.LIZJ()) {
            intRef.element += 12;
        }
        final HistoryMessageFetchParams historyMessageFetchParams = new HistoryMessageFetchParams(intRef.element);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0rQM
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<AbstractC1607270roo<C1591690rPg, Throwable>> emitter) {
                IMessageManagerV2 iMessageManagerV2;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("public screen first message processor start fetch history message, count: ");
                sb.append(intRef.element);
                C1592040rQF.LIZJ(StringBuilderCache.release(sb));
                final IMessageManager iMessageManager2 = iMessageManager;
                if ((iMessageManager2 instanceof IMessageManagerV2) && (iMessageManagerV2 = (IMessageManagerV2) iMessageManager2) != null) {
                    iMessageManagerV2.fetchHistoryMessage(historyMessageFetchParams, new OnHistoryMessageListener() { // from class: X.0rQN
                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener
                        public final void onFetchHistoryMessageFailed(Throwable error) {
                            Intrinsics.checkNotNullParameter(error, "error");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("fetch first history messages failed due to ");
                            sb2.append(error.getMessage());
                            C1592040rQF.LIZJ(StringBuilderCache.release(sb2));
                            if (!emitter.isDisposed()) {
                                emitter.onError(error);
                            }
                        }

                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnHistoryMessageListener
                        public final void onFetchHistoryMessageSuccess(List<? extends IMessage> messages, boolean z) {
                            Intrinsics.checkNotNullParameter(messages, "messages");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("fetch first history messages success, fetched count: ");
                            sb2.append(messages.size());
                            sb2.append(", hasMore: ");
                            sb2.append(z);
                            C1592040rQF.LIZJ(StringBuilderCache.release(sb2));
                            IMessageManager iMessageManager3 = iMessageManager2;
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : messages) {
                                if (!C1592040rQF.LIZ((IMessage) obj, iMessageManager3)) {
                                    arrayList.add(obj);
                                }
                            }
                            emitter.onSuccess(new C1607250rom(new C1591690rPg(arrayList, z)));
                        }
                    });
                }
            }
        });
        Long value = new SettingKey<Long>() { // from class: X.04Vy
            {
                Long.valueOf(PageSessionHandleDelay.DEFAULT);
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        Disposable disposableSubscribe = singleCreate.timeout(Math.max(500L, value.longValue()), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32(jCurrentTimeMillis, listener, 15), 267), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((InterfaceC1592060rQH) listener, LivePhotoEditExperiments.DEFAULT), 267));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }
}
