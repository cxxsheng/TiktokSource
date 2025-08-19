package X;

import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeDataManager;
import com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider;
import com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMShareMergeAwemeProvider$tryLoadNewer$1;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeItem;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0v3J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731580v3J extends IMAwemeIdBaseProvider {
    public static final /* synthetic */ int s = 0;
    public final Message o;
    public int p;
    public final List<ShareMergeItem> q;
    public ShareMergeDataManager r;

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider
    public final boolean LJIL() {
        boolean z = C193800i5.LIZ;
        if (!C193800i5.LIZ) {
            return C196200iT.LIZ;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider, com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void unregister() {
        super.unregister();
        this.r = null;
        ((ArrayList) this.q).clear();
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider, com.ss.android.ugc.aweme.im.service.IIMAwemeIdProvider
    public final void LJ(InterfaceC1731670v3S callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.LJ(callback);
        this.r = C580500Miz.LIZ(this.o);
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider
    public final void LJIJ(List<Message> cacheMessages) {
        boolean z;
        Intrinsics.checkNotNullParameter(cacheMessages, "cacheMessages");
        if ((!cacheMessages.isEmpty()) && (!LJIJI().isEmpty())) {
            z = !Intrinsics.areEqual(CollectionsKt___CollectionsKt.first((List) cacheMessages), CollectionsKt___CollectionsKt.first((List) LJIJI()));
        } else {
            z = false;
        }
        C2264421DdN c2264421DdNLJIJJLI = LJIJJLI(cacheMessages, z, false);
        InterfaceC1731670v3S interfaceC1731670v3S = this.f;
        if (interfaceC1731670v3S != null) {
            interfaceC1731670v3S.onIMLoadOlderResult(c2264421DdNLJIJJLI);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.innerstream.impl.provider.IMAwemeIdBaseProvider
    public final void LJIIZILJ(List<Message> msgListFromCache) {
        Intrinsics.checkNotNullParameter(msgListFromCache, "msgListFromCache");
        StringBuilder sb = new StringBuilder("msgListFromCache: ");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(msgListFromCache, 10));
        Iterator<T> it = msgListFromCache.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((Message) it.next()).getMsgId()));
        }
        sb.append(arrayList);
        sb.append(", hasMore = ");
        sb.append(this.i);
        sb.append(", size: ");
        sb.append(msgListFromCache.size());
        IMLog.i("IMShareMergeAwemeProvider", sb.toString());
        if (!msgListFromCache.isEmpty()) {
            C2264421DdN c2264421DdNLJIJJLI = LJIJJLI(msgListFromCache, true, false);
            InterfaceC1731670v3S interfaceC1731670v3S = this.f;
            if (interfaceC1731670v3S != null) {
                interfaceC1731670v3S.onIMLoadNewerResult(c2264421DdNLJIJJLI);
                return;
            }
            return;
        }
        if (this.i) {
            this.g = 3;
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new IMShareMergeAwemeProvider$tryLoadNewer$1(this, null), 2, null);
        } else {
            InterfaceC1731670v3S interfaceC1731670v3S2 = this.f;
            if (interfaceC1731670v3S2 == null) {
                return;
            }
            interfaceC1731670v3S2.onIMLoadNewerResult(LJIJJLI(null, false, false));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1731580v3J(Message originMsg, Message startMessage, List<Message> originMessages, boolean z, boolean z2, int[] iArr) {
        List<ShareMergeItem> msgids;
        List mutableList;
        super(startMessage, originMessages, iArr, z2, z);
        Intrinsics.checkNotNullParameter(originMsg, "originMsg");
        Intrinsics.checkNotNullParameter(startMessage, "startMessage");
        Intrinsics.checkNotNullParameter(originMessages, "originMessages");
        this.o = originMsg;
        int i = -1;
        this.p = -1;
        ArrayList arrayList = new ArrayList();
        this.q = arrayList;
        Object contentObj = originMsg.getContentObj();
        contentObj = contentObj == null ? C1754270vdu.LIZIZ().LJLIL(originMsg, true) : contentObj;
        ShareMergeContent shareMergeContent = (ShareMergeContent) (contentObj instanceof ShareMergeContent ? contentObj : null);
        if (shareMergeContent != null && (msgids = shareMergeContent.getMsgids()) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) msgids)) != null) {
            arrayList.addAll(mutableList);
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((ShareMergeItem) it.next()).getMsgId() == this.h) {
                i = i2;
                break;
            }
            i2++;
        }
        this.p = i;
        StringBuilder sb = new StringBuilder("totalMsgIds: ");
        List<ShareMergeItem> list = this.q;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<ShareMergeItem> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(Long.valueOf(it2.next().getMsgId()));
        }
        sb.append(arrayList2);
        IMLog.i("IMShareMergeAwemeProvider", sb.toString());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("totalMsg: ");
        sb2.append(((ArrayList) this.q).size());
        sb2.append(", has loadIndex: ");
        sb2.append(this.p);
        IMLog.i("IMShareMergeAwemeProvider", StringBuilderCache.release(sb2));
    }
}
