package X;

import android.os.SystemClock;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.PetAIMessageObserver$scanMsgExtSync$1$1;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.PetAIMessageObserver$startTimeoutDetection$1;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.exp.PetAIMemorySetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* renamed from: X.0Kjg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529970Kjg implements InterfaceC534120KqN {
    public final CoroutineScope a;
    public final MemoryStorageHelper b;
    public final InterfaceC525370KcG c;
    public volatile boolean d;
    public final boolean e;
    public final Lazy f;

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onAddMessage(int i, Message message) {
        C529980Kjh.LIZJ(this, i, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onClearMessage(String str, boolean z) {
        C529980Kjh.LIZLLL(this, str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onDelMessage(Message message) {
        C529980Kjh.LJ(this, message);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
        C529980Kjh.LJI(this, message, map, map2);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadNewer(List list, boolean z) {
        C529980Kjh.LJII(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoadOlder(List list) {
        C529980Kjh.LJIIIIZZ(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadOlder(List list, boolean z) {
        C529980Kjh.LJIIIZ(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoading() {
        C529980Kjh.LJIIJ(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
        C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
        C529980Kjh.LJIIL(this, list, i, str);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRecallMessage(Message message) {
        C529980Kjh.LJIILIIL(this, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRegisterStickObserver(List list) {
        C529980Kjh.LJIILJJIL(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
        C529980Kjh.LJIILLIIL(this, message, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onUpdateMessage(List list, int i) {
        C529980Kjh.LJIJ(this, list, i);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
        C529980Kjh.LJIJI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LJIJJ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    public C529970Kjg(MemoryManagerImpl memoryManager, MemoryStorageHelper storageHelper, CoroutineScope asyncScope) {
        Long l;
        Intrinsics.checkNotNullParameter(asyncScope, "asyncScope");
        Intrinsics.checkNotNullParameter(storageHelper, "storageHelper");
        Intrinsics.checkNotNullParameter(memoryManager, "memoryManager");
        this.a = asyncScope;
        this.b = storageHelper;
        this.c = memoryManager;
        this.d = true;
        this.e = PetAIMemorySetting.LIZIZ() && (l = PetAIMemorySetting.LIZ().LJIILIIL().get("msg_ext")) != null && l.longValue() >= 0;
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(BuildConfig.VERSION_CODE));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        Job job;
        C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
        if (message != null && message.getMsgStatus() == 2 && C1709040uSx.LJIIIZ(message) && message.getMsgId() > 0) {
            Pair pair = (Pair) ((ConcurrentHashMap) this.f.getValue()).put(Long.valueOf(message.getMsgId()), new Pair(Long.valueOf(SystemClock.elapsedRealtime()), BuildersKt__Builders_commonKt.launch$default(this.a, Dispatchers.getMain(), null, new PetAIMessageObserver$startTimeoutDetection$1(this, message, null), 2, null)));
            if (pair != null && (job = (Job) pair.getSecond()) != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
        boolean z;
        Long longOrNull;
        if (this.e && list != null && !this.d && i == 0) {
            long jLIZ = C539460Kyz.LIZ();
            long jLJIIJJI = PetAIMemorySetting.LIZ().LJIIJJI();
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Message message = (Message) it.next();
                if (jLIZ - message.getCreatedAt() >= jLJIIJJI) {
                    break;
                }
                String str = message.getExt().get("a:petai_memory_ts");
                if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
                    long jLongValue = longOrNull.longValue();
                    if (C1709040uSx.LJIIIZ(message)) {
                        String strValueOf = String.valueOf(message.getConversationShortId());
                        if (this.b.LJIIIIZZ(message.getConversationShortId(), true) && this.b.LJII(strValueOf, PlatformAbility.LIZIZ.getAccount().getCurUserId()) != jLongValue) {
                            BuildersKt__Builders_commonKt.launch$default(this.a, null, null, new PetAIMessageObserver$scanMsgExtSync$1$1(message, this, null), 3, null);
                            break;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (!((ConcurrentHashMap) this.f.getValue()).isEmpty() && list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                Message message2 = (Message) obj;
                if (C1709040uSx.LIZLLL(message2) && C1709040uSx.LJIILL(message2)) {
                    arrayList.add(obj);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Message message3 = (Message) it2.next();
                Long lLIZJ = C1708980uSr.LIZJ(message3);
                if (lLIZJ != null) {
                    long jLongValue2 = lLIZJ.longValue();
                    Pair pair = (Pair) ((ConcurrentHashMap) this.f.getValue()).remove(Long.valueOf(jLongValue2));
                    if (pair != null) {
                        long jLongValue3 = ((Number) pair.getFirst()).longValue();
                        Job.DefaultImpls.cancel$default((Job) pair.getSecond(), (CancellationException) null, 1, (Object) null);
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        if (jElapsedRealtime - jLongValue3 > PetAIMemorySetting.LIZ().LJIIL()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        LIZ(z, jLongValue3, jElapsedRealtime, Integer.valueOf(message3.getMsgType()), jLongValue2);
                    }
                }
            }
        }
    }

    public static void LIZ(boolean z, long j, long j2, Integer num, long j3) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(z ? 1 : 0, "status");
        c1849320y7D.LJIJJLI(j2 - j, "duration");
        c1849320y7D.LJI(num, "msg_type");
        c1849320y7D.LJIJJLI(j3, "server_msg_id");
        C1866710yZG.LJFF("ai_elf_consumption_time", c1849320y7D.builder());
    }
}
