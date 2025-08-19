package X;

import Y.ACallableS134S0200000_41;
import Y.ACallableS395S0100000_8;
import Y.ACallableS69S0300000_41;
import Y.AContinuationS300S0200000_12;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.ies.im.core.client.StrangerListModelImpl;
import com.bytedance.im.core.client.mi.StrangerQueryType;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.b2c.libra.B2CLibraConfigUtils;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMStrangerBoxUseConversationSortSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadPoolExecutor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20455714uG extends ViewModel implements InterfaceC20406414mJ, InterfaceC1860300yOv {
    public final /* synthetic */ StrangerListModelImpl a;
    public final ExecutorService b;
    public final String c;
    public final Lazy d;
    public final MutableLiveData e;
    public final List<C1754790vek> f;
    public Boolean g;
    public final Lazy h;

    public final void Yk1(AbstractC20455714uG observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.LIZ(observer);
    }

    public void bl1(List<C1754790vek> resultList) {
        Intrinsics.checkNotNullParameter(resultList, "resultList");
    }

    public abstract void fl1(List<C1754790vek> list, boolean z);

    public abstract void gl1(List<Conversation> list, List<C1754790vek> list2, boolean z);

    @Override // X.InterfaceC20406414mJ
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return false;
    }

    public ExecutorService el1() {
        return this.b;
    }

    public final HashSet<Conversation> cl1() {
        return (HashSet) this.h.getValue();
    }

    public final MutableLiveData<List<C1754790vek>> dl1() {
        return (MutableLiveData) this.d.getValue();
    }

    public final boolean isLoading() {
        return this.a.LIZIZ().isLoading();
    }

    @Override // X.InterfaceC20406414mJ
    public void Y3() {
        C568800MCl.LIZ();
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDeleteAll: ");
        sb.append(((ArrayList) this.f).size());
        IMLog.i(str, StringBuilderCache.release(sb));
        MutableLiveData<List<C1754790vek>> mutableLiveDataDl1 = dl1();
        ArrayList arrayList = (ArrayList) this.f;
        arrayList.clear();
        mutableLiveDataDl1.postValue(arrayList);
        cl1().clear();
    }

    @Override // X.InterfaceC20406414mJ
    public final void xb() {
        Conversation conversationLJLLLLLL;
        C568800MCl.LIZ();
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMarkAllRead: ");
        sb.append(((ArrayList) this.f).size());
        IMLog.i(str, StringBuilderCache.release(sb));
        boolean zLIZIZ = B2CLibraConfigUtils.LIZIZ();
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            C1754790vek c1754790vek = (C1754790vek) it.next();
            c1754790vek.LJJJJLL(0);
            if (zLIZIZ && (conversationLJLLLLLL = c1754790vek.LJLLLLLL()) != null && ConversationExtKt.LJLL(conversationLJLLLLLL)) {
                ConversationExtKt.LLLII(conversationLJLLLLLL, "a:s_un_read_b2c_stranger_reach_msg", "", true);
            }
        }
        cl1().clear();
        dl1().postValue(this.f);
    }

    public final <T extends AbstractC1859050yMu> void jl1(List<T> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty()) {
            return;
        }
        Collections.sort(list, new Comparator() { // from class: X.0yNy
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                AbstractC1859050yMu abstractC1859050yMu = (AbstractC1859050yMu) obj;
                AbstractC1859050yMu abstractC1859050yMu2 = (AbstractC1859050yMu) obj2;
                Intrinsics.checkNotNull(abstractC1859050yMu, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.session.StrangerSession");
                C1754790vek c1754790vek = (C1754790vek) abstractC1859050yMu;
                Intrinsics.checkNotNull(abstractC1859050yMu2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.module.session.session.StrangerSession");
                C1754790vek c1754790vek2 = (C1754790vek) abstractC1859050yMu2;
                if (B2CLibraConfigUtils.LIZIZ()) {
                    boolean zLJLL = ConversationExtKt.LJLL(c1754790vek.LJLLLLLL());
                    boolean zLJLL2 = ConversationExtKt.LJLL(c1754790vek2.LJLLLLLL());
                    if (zLJLL) {
                        if (!zLJLL2) {
                            return -1;
                        }
                    } else if (zLJLL2) {
                        return 1;
                    }
                }
                Message messageLJJLIIIIJ = c1754790vek.LJJLIIIIJ();
                Message messageLJJLIIIIJ2 = c1754790vek2.LJJLIIIIJ();
                if (!C1859720yNz.LIZ(messageLJJLIIIIJ) && C1859720yNz.LIZ(messageLJJLIIIIJ2)) {
                    return -1;
                }
                if (C1859720yNz.LIZ(messageLJJLIIIIJ) && !C1859720yNz.LIZ(messageLJJLIIIIJ2)) {
                    return 1;
                }
                if (((Number) IMStrangerBoxUseConversationSortSetting.LIZ.getValue()).intValue() == 1) {
                    return Intrinsics.compare(c1754790vek2.LJIJJ(), c1754790vek.LJIJJ());
                }
                return Intrinsics.compare(abstractC1859050yMu2.LJIL(), abstractC1859050yMu.LJIL());
            }
        });
    }

    @Override // X.InterfaceC20406414mJ
    public final void Ih(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGet end: ");
        sb.append(((ArrayList) this.f).size());
        sb.append(", ");
        sb.append(conversation.getConversationId());
        IMLog.i(str, StringBuilderCache.release(sb));
    }

    public final List<C1754790vek> al1(List<? extends Conversation> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                C1754790vek c1754790vekZk1 = Zk1((Conversation) it.next());
                if (c1754790vekZk1 != null) {
                    arrayList.add(c1754790vekZk1);
                }
            }
        }
        bl1(arrayList);
        return arrayList;
    }

    public final void cj(String bizInfo) {
        Intrinsics.checkNotNullParameter(bizInfo, "bizInfo");
        StrangerListModelImpl strangerListModelImpl = this.a;
        strangerListModelImpl.getClass();
        if (strangerListModelImpl.LIZIZ().isLoading()) {
            C20437814rN.LIZLLL();
            C20437914rO.LIZ.LIZIZ("StrangerConversationModel", "loadMore loading now");
        } else {
            strangerListModelImpl.LIZIZ().Lh(0, bizInfo);
        }
    }

    public final void il1(String bizInfo) {
        Intrinsics.checkNotNullParameter(bizInfo, "bizInfo");
        StrangerListModelImpl strangerListModelImpl = this.a;
        strangerListModelImpl.getClass();
        if (strangerListModelImpl.LIZIZ().isLoading()) {
            C20437814rN.LIZLLL();
            C20437914rO.LIZ.LIZIZ("StrangerConversationModel", "refresh loading now");
        } else {
            strangerListModelImpl.LIZIZ().yb(bizInfo);
        }
    }

    @Override // X.InterfaceC20406414mJ
    public final void LJJJLL(Conversation conversation) {
        String conversationId;
        C568800MCl.LIZ();
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDelete: ");
        sb.append(((ArrayList) this.f).size());
        sb.append(", ");
        String conversationId2 = null;
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        IMLog.i(str, StringBuilderCache.release(sb));
        if (conversation != null) {
            String conversationId3 = conversation.getConversationId();
            int i = 0;
            if (conversationId3 != null && conversationId3.length() != 0) {
                int size = this.f.size();
                while (true) {
                    if (i < size) {
                        String strLJIIZILJ = ((AbstractC1859050yMu) ((ArrayList) this.f).get(i)).LJIIZILJ();
                        Intrinsics.checkNotNull(conversation);
                        if (Intrinsics.areEqual(strLJIIZILJ, conversation.getConversationId())) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                String str2 = this.c;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onDelete: ");
                sb2.append(((ArrayList) this.f).size());
                sb2.append(", ");
                if (conversation != null) {
                    conversationId2 = conversation.getConversationId();
                }
                sb2.append(conversationId2);
                sb2.append(", ");
                sb2.append(i);
                IMLog.i(str2, StringBuilderCache.release(sb2));
                if (i >= 0) {
                    cl1().remove(conversation);
                    ((ArrayList) this.f).remove(i);
                    dl1().postValue(this.f);
                }
            }
        }
    }

    public final C1754790vek Zk1(Conversation conversation) {
        if (conversation == null) {
            return null;
        }
        if (ConversationExtKt.LLJJIJI(conversation) && conversation.isSingleChat()) {
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the conversation.unreadCount ");
            sb.append(conversation.getUnreadCount());
            IMLog.i(str, StringBuilderCache.release(sb));
            if (conversation.getUnreadCount() > 0) {
                cl1().add(conversation);
            } else {
                cl1().remove(conversation);
            }
            IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(conversation, "StrangerListAdapterV2", false, false);
            if (!(iMBaseSessionLIZJ instanceof C1754790vek)) {
                return null;
            }
            return (C1754790vek) iMBaseSessionLIZJ;
        }
        String str2 = this.c;
        StringBuilder sb2 = new StringBuilder("convert not stranger: ");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(conversation.getConversationId());
        sb3.append(", ");
        sb3.append(conversation.isStranger());
        sb3.append(", ");
        sb3.append(conversation.isSingleChat());
        sb2.append(StringBuilderCache.release(sb3));
        IMLog.e(str2, sb2.toString());
        return null;
    }

    public AbstractC20455714uG(StrangerQueryType strangerQueryType, ImThreadPoolExecutor singleExecutor) {
        Intrinsics.checkNotNullParameter(singleExecutor, "singleExecutor");
        InterfaceC1860300yOv.e4.getClass();
        C1730040v0p.LIZ.getClass();
        this.a = new StrangerListModelImpl(20, strangerQueryType == null ? StrangerQueryType.ALL : strangerQueryType);
        this.b = singleExecutor;
        this.c = "BaseTabStrangerListModel";
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(256));
        this.e = dl1();
        this.f = new ArrayList();
        this.h = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(426));
        Yk1(this);
    }

    @Override // X.InterfaceC20406414mJ
    public final void y1(final List<Conversation> list, final boolean z) {
        int i;
        Message lastMessage;
        if (list != null && !list.isEmpty()) {
            Conversation conversation = list.get(0);
            if (conversation != null && (lastMessage = conversation.getLastMessage()) != null && lastMessage.getContent() != null) {
                i = 2;
            } else {
                i = 3;
            }
            C20456014uJ.LJ = i;
            C20456014uJ.LJFF = false;
        } else {
            C20456014uJ.LJFF = false;
        }
        if (C20456014uJ.LIZ() && C20456014uJ.LIZIZ > 0) {
            C20456014uJ.LIZJ = (int) (System.currentTimeMillis() - C20456014uJ.LIZIZ);
        }
        if (list != null) {
            ImTask.callInBackground("StrangerListAdapterV2_onRefreshConversation", new ACallableS395S0100000_8(list, 4));
        }
        this.g = Boolean.valueOf(z);
        Task.call(new ACallableS134S0200000_41(this, list, 1), el1()).continueWith(new Continuation() { // from class: X.0JiM
            @Override // bolts.Continuation
            public final Object then(Task task) {
                if (task.isCompleted()) {
                    IMLog.i(this.a.c, "onRefreshConversationOpt task is isCompleted ");
                    AbstractC20455714uG abstractC20455714uG = this.a;
                    List<Conversation> list2 = list;
                    Object result = task.getResult();
                    Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
                    abstractC20455714uG.gl1(list2, (List) result, z);
                } else if (task.isFaulted()) {
                    String str = this.a.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRefreshConversationOpt the error is  ");
                    sb.append(task.getError());
                    IMLog.e(str, StringBuilderCache.release(sb));
                } else if (task.isCancelled()) {
                    IMLog.e(this.a.c, "onRefreshConversationOpt the task is cancel ");
                }
                return Unit.INSTANCE;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.InterfaceC20406414mJ
    public final void V1(List<Conversation> list, final boolean z) {
        Integer numValueOf;
        C568800MCl.LIZ();
        List<C1754790vek> list2 = this.f;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it = ((ArrayList) list2).iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC1859050yMu) it.next()).LJIIZILJ());
        }
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMore: ");
        sb.append(((ArrayList) this.f).size());
        sb.append(", ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(z);
        IMLog.i(str, StringBuilderCache.release(sb));
        Task.call(new ACallableS69S0300000_41(this, arrayList, list, 1), el1()).continueWith(new AContinuationS300S0200000_12(this, new Function1<List<C1754790vek>, Unit>() { // from class: X.14uH
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(List<C1754790vek> list3) {
                List<C1754790vek> sessionList = list3;
                Intrinsics.checkNotNullParameter(sessionList, "sessionList");
                this.a.fl1(sessionList, z);
                return Unit.INSTANCE;
            }
        }, 12), Task.UI_THREAD_EXECUTOR);
    }

    public final int hl1(C1754790vek c1754790vek, Conversation conversation, int i) {
        String conversationId;
        C568800MCl.LIZ();
        int i2 = -1;
        String conversationId2 = null;
        if (c1754790vek == null) {
            String str = this.c;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdate session null: ");
            if (conversation != null) {
                conversationId2 = conversation.getConversationId();
            }
            sb.append(conversationId2);
            IMLog.e(str, StringBuilderCache.release(sb));
            return -1;
        }
        String str2 = this.c;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onUpdate start: ");
        sb2.append(((ArrayList) this.f).size());
        sb2.append(", ");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        sb2.append(conversationId);
        sb2.append(", ");
        sb2.append(i);
        IMLog.i(str2, StringBuilderCache.release(sb2));
        int size = ((ArrayList) this.f).size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                break;
            }
            if (Intrinsics.areEqual(((AbstractC1859050yMu) ((ArrayList) this.f).get(i3)).LJIIZILJ(), c1754790vek.LJIIZILJ())) {
                i2 = i3;
                if (i2 >= 0) {
                    ((ArrayList) this.f).set(i2, c1754790vek);
                }
            } else {
                i3++;
            }
        }
        ((ArrayList) this.f).add(c1754790vek);
        jl1(this.f);
        String str3 = this.c;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onUpdate end: ");
        sb3.append(((ArrayList) this.f).size());
        sb3.append(", ");
        if (conversation != null) {
            conversationId2 = conversation.getConversationId();
        }
        sb3.append(conversationId2);
        sb3.append(", ");
        sb3.append(i);
        IMLog.i(str3, StringBuilderCache.release(sb3));
        dl1().postValue(this.f);
        return i2;
    }
}
