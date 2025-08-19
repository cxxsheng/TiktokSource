package X;

import X.C1100580edZ;
import X.C1100670edi;
import X.C1100690edk;
import X.C1100850ee0;
import X.InterfaceC1100100ecn;
import android.os.SystemClock;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.PigeonLogger;
import com.ss.android.ecom.pigeon.base.monitor.PigeonChainMonitor;
import com.ss.android.ecom.pigeon.base.utils.TimeSyncHelper;
import com.ss.android.ecom.pigeon.conv.channel.AbsPigeonChannel;
import com.ss.android.ecom.pigeon.conv.channel.IGlobalPigeonMessageObserver;
import com.ss.android.ecom.pigeon.conv.model.IConversationModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReceiveMsgExtra;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxySendMetrics;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import com.ss.android.ecom.pigeon.message.model.PigeonReceiveMsgExtra;
import com.ss.android.ecom.pigeon.message.store.IMsgStore;
import com.ss.android.ecom.pigeon.message.store.impl.MsgStore$imProxyMessageObserver$1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS299S0300000_25;
import kotlin.jvm.internal.ALambdaS550S0200000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0edZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100580edZ<MSG_TYPE extends IMessageModel> implements IMsgStore<MSG_TYPE> {
    public final InterfaceC1100530edU<?, MSG_TYPE> LIZ;
    public final CopyOnWriteArraySet<IGlobalPigeonMessageObserver<MSG_TYPE>> LIZIZ;
    public final MsgStore$imProxyMessageObserver$1 LIZJ;

    @Override // com.ss.android.ecom.pigeon.message.store.IMsgStore
    public final void onStart() {
        this.LIZ.getPaasInternalContext().LIZJ.LIZ(this.LIZJ);
    }

    @Override // com.ss.android.ecom.pigeon.message.store.IMsgStore
    public final void onDestroy() {
        this.LIZIZ.clear();
        this.LIZ.getPaasInternalContext().LIZJ.LIZJ(this.LIZJ);
    }

    @Override // com.ss.android.ecom.pigeon.message.store.IMsgStore
    public final void registerGlobalMessageListener(IGlobalPigeonMessageObserver<MSG_TYPE> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.add(listener);
    }

    @Override // com.ss.android.ecom.pigeon.message.store.IMsgStore
    public final void removeGlobalMessageListener(IGlobalPigeonMessageObserver<MSG_TYPE> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.remove(listener);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ecom.pigeon.message.store.impl.MsgStore$imProxyMessageObserver$1] */
    public C1100580edZ(AbsPigeonChannel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ = channel;
        this.LIZIZ = new CopyOnWriteArraySet<>();
        this.LIZJ = new IMProxyMessageObserver(this) { // from class: com.ss.android.ecom.pigeon.message.store.impl.MsgStore$imProxyMessageObserver$1
            public final /* synthetic */ C1100580edZ<IMessageModel> LIZ;

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onLoadNewer(List<? extends IMProxyMessage> list, boolean z) {
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onLoadOlder(List<? extends IMProxyMessage> list, boolean z) {
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onQueryMessage(List<? extends IMProxyMessage> list, int i, String str) {
            }

            {
                this.LIZ = this;
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onDelMessage(IMProxyMessage iMProxyMessage) {
                if (iMProxyMessage == null) {
                    return;
                }
                C1100580edZ<IMessageModel> c1100580edZ = this.LIZ;
                c1100580edZ.LIZ(iMProxyMessage, new ALambdaS550S0200000_25((C1100580edZ) c1100580edZ, (C1100580edZ<IMessageModel>) iMProxyMessage, (IMProxyMessage) 23));
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onRecallMessage(IMProxyMessage iMProxyMessage) {
                if (iMProxyMessage == null) {
                    return;
                }
                IMessageModel iMessageModelMapMessage = this.LIZ.LIZ.mapMessage(iMProxyMessage);
                Iterator it = this.LIZ.LIZIZ.iterator();
                while (it.hasNext()) {
                    ((IGlobalPigeonMessageObserver) it.next()).onUpdateMessage(iMessageModelMapMessage, BuildConfig.VERSION_CODE);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onAddMessage(int i, IMProxyMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                C1100580edZ<IMessageModel> c1100580edZ = this.LIZ;
                c1100580edZ.LIZ(message, new ALambdaS550S0200000_25((C1100580edZ) c1100580edZ, (C1100580edZ<IMessageModel>) message, (IMProxyMessage) 22));
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onSendMessage(int i, IMProxyMessage message, IMProxySendMetrics proxyMetrics) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(proxyMetrics, "proxyMetrics");
                C1100580edZ<IMessageModel> c1100580edZ = this.LIZ;
                c1100580edZ.LIZ(message, new ALambdaS550S0200000_25((C1100580edZ) c1100580edZ, (C1100580edZ<IMessageModel>) message, (IMProxyMessage) 24));
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onGetMessage(List<? extends IMProxyMessage> list, final int i, final IMProxyReceiveMsgExtra extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (list == null) {
                    return;
                }
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                final long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                final C1100580edZ<IMessageModel> c1100580edZ = this.LIZ;
                for (final IMProxyMessage iMProxyMessage : list) {
                    c1100580edZ.LIZ(iMProxyMessage, new Function0<Unit>() { // from class: com.ss.android.ecom.pigeon.message.store.impl.MsgStore$imProxyMessageObserver$1$onGetMessage$1$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                            long j;
                            IMessageModel message = c1100580edZ.LIZ.mapMessage(iMProxyMessage);
                            IConversationModel conversation = c1100580edZ.LIZ.getConvStore().getConversation(iMProxyMessage.getConversationId());
                            if (conversation != null) {
                                C1100580edZ<IMessageModel> c1100580edZ2 = c1100580edZ;
                                IMProxyMessage iMProxyMessage2 = iMProxyMessage;
                                int i2 = i;
                                c1100580edZ2.getClass();
                                InterfaceC1100100ecn interfaceC1100100ecn = c1100580edZ2.LIZ.getPaasInternalContext().LIZ;
                                if (c1100580edZ2.LIZ.isForCMode()) {
                                    j = 1011010290003L;
                                } else {
                                    j = 1011010151001L;
                                }
                                C1100670edi c1100670edi = new C1100670edi(interfaceC1100100ecn, j);
                                c1100670edi.LIZLLL(conversation, c1100580edZ2.LIZ.getPigeonOptions().LJIIJ, iMProxyMessage2, i2);
                                c1100670edi.LIZJ();
                            }
                            long jElapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos();
                            long serverTime = TimeSyncHelper.INSTANCE.getServerTime();
                            C1100690edk c1100690edk = new C1100690edk();
                            c1100690edk.LIZJ = Integer.valueOf(i);
                            Intrinsics.checkNotNullParameter(message, "message");
                            c1100690edk.LIZIZ = message;
                            IMProxyReceiveMsgExtra proxyReceiveMsgExtra = extra;
                            Intrinsics.checkNotNullParameter(proxyReceiveMsgExtra, "proxyReceiveMsgExtra");
                            c1100690edk.LIZLLL = proxyReceiveMsgExtra;
                            c1100690edk.LJ = jElapsedRealtimeNanos;
                            c1100690edk.LJFF = jElapsedRealtimeNanos2;
                            c1100690edk.LJI = serverTime;
                            Map<String, Long> mapLIZ = c1100690edk.LIZ();
                            PigeonChainMonitor.LIZIZ.getValue().LIZJ(message, i, new C1100850ee0(extra, jElapsedRealtime, SystemClock.elapsedRealtime()), c1100580edZ.LIZ.getPaasInternalContext().LIZ);
                            Iterator it = c1100580edZ.LIZIZ.iterator();
                            while (it.hasNext()) {
                                IGlobalPigeonMessageObserver iGlobalPigeonMessageObserver = (IGlobalPigeonMessageObserver) it.next();
                                int i3 = i;
                                PigeonReceiveMsgExtra pigeonReceiveMsgExtra = new PigeonReceiveMsgExtra(extra, mapLIZ);
                                pigeonReceiveMsgExtra.LIZJ = serverTime;
                                iGlobalPigeonMessageObserver.onGetMessage(message, i3, pigeonReceiveMsgExtra);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    jElapsedRealtimeNanos = jElapsedRealtimeNanos;
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onUpdateMessage(List<? extends IMProxyMessage> list, Map<String, Map<String, String>> map, int i) {
                if (list == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if (((IMProxyMessage) obj).getSvrStatus() == 0) {
                        arrayList.add(obj);
                    }
                }
                C1100580edZ<IMessageModel> c1100580edZ = this.LIZ;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    IMProxyMessage iMProxyMessage = (IMProxyMessage) it.next();
                    c1100580edZ.LIZ(iMProxyMessage, new ALambdaS299S0300000_25((C1100580edZ) c1100580edZ, (C1100580edZ<IMessageModel>) iMProxyMessage, (IMProxyMessage) map, (Map<String, Map<String, String>>) 5));
                }
            }
        };
    }

    public final void LIZ(IMProxyMessage iMProxyMessage, Function0<Unit> function0) {
        IConversationModel conversation = this.LIZ.getConvStore().getConversation(iMProxyMessage.getConversationId());
        if (conversation != null) {
            if (conversation.getInboxType() == this.LIZ.getInboxType()) {
                function0.invoke();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(conversation.getBizConversationId());
            sb.append(", inbox:");
            sb.append(conversation.getInboxType());
            sb.append(" drop by channel ");
            sb.append(this.LIZ);
            PigeonLogger.dd("ConvStore#shouldIgnoreByChannel", StringBuilderCache.release(sb));
        }
    }
}
