package X;

import android.text.TextUtils;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.proto.SortType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.config.IPrivateConfig;
import com.ss.android.ugc.aweme.im.sdk.group.utils.GroupInfoHelper$getNonPublicGroupCount$1;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0xqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838770xqC {
    public static final C1835430xko LIZ = C1835430xko.LIZ;
    public static final C1753440vcZ LIZIZ = C1753440vcZ.LIZ;

    @JvmStatic
    public static final boolean LIZ() {
        if (C0FQE.LIZIZ().canShowGroupCardInProfile == 1) {
            return true;
        }
        IPrivateConfig.LIZ.getClass();
        if (C1754710vec.LIZ(10000)) {
            return true;
        }
        return false;
    }

    public static List LIZLLL() {
        List<Conversation> listLJFF = C1723450uqC.LIZ().LJFF();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJFF) {
            if (((Conversation) obj).isMember()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final Conversation LIZJ(String str) {
        return C1723450uqC.LIZ().LJII(str);
    }

    public static void LJII(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new GroupInfoHelper$getNonPublicGroupCount$1(100, callback, null), 2, null);
    }

    @JvmStatic
    public static final boolean LJIIIIZZ(IMContact iMContact) {
        if ((iMContact instanceof IMConversation) && ((IMConversation) iMContact).getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            return true;
        }
        return false;
    }

    public static String LJI(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        if (conversation.getCoreInfo() != null && !TextUtils.isEmpty(conversation.getCoreInfo().getName())) {
            return conversation.getCoreInfo().getName();
        }
        return null;
    }

    public static Object LJIIIZ(Function1 function1, Function2 function2) throws NumberFormatException {
        ArrayList arrayList = new ArrayList();
        long j = Long.parseLong(C0FQE.LIZ());
        long sortOrder = Long.MAX_VALUE;
        int i = 0;
        while (true) {
            List listLJIILLIIL = C1723450uqC.LIZ().LJIILLIIL(sortOrder, j, 0, 100);
            if (listLJIILLIIL == null || listLJIILLIIL.isEmpty()) {
                break;
            }
            for (Object obj : listLJIILLIIL) {
                if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            i++;
            if (((Boolean) function2.invoke(arrayList, Boxing.boxInt(i * 100))).booleanValue()) {
                break;
            }
            sortOrder = ((Conversation) CollectionsKt___CollectionsKt.last(listLJIILLIIL)).getSortOrder();
        }
        return arrayList;
    }

    public static void LIZIZ(long j, long j2, final Function4 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        SortType sortType = SortType.CREATED_TIME;
        IPageRequestListener<List<Conversation>> iPageRequestListener = new IPageRequestListener<List<Conversation>>() { // from class: X.0xqD
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                callback.invoke(null, -1L, Boolean.TRUE, iMError);
            }

            @Override // com.bytedance.im.core.client.callback.IPageRequestListener
            public final void onResult(List<Conversation> list, long j3, boolean z) {
                callback.invoke(list, Long.valueOf(j3), Boolean.valueOf(z), null);
            }
        };
        c20433414qfLIZ.getClass();
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        C20433614qh.LJ().getOwnedGroupList(0, j, j2, sortType, iPageRequestListener);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.0xqE] */
    public static void LJFF(long j, long j2, final Function4 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        ?? r6 = new IPageRequestListener<List<Conversation>>() { // from class: X.0xqE
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                callback.invoke(null, -1L, Boolean.TRUE, iMError);
                C1854550yFe.LJLJLJ(Boolean.FALSE, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }

            @Override // com.bytedance.im.core.client.callback.IPageRequestListener
            public final void onResult(List<Conversation> list, long j3, boolean z) {
                callback.invoke(list, Long.valueOf(j3), Boolean.valueOf(z), null);
                C1854550yFe.LJLJLJ(Boolean.TRUE, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            }
        };
        c20433414qfLIZ.getClass();
        C20433614qh.LJ().u1(IMEnum.ConversationType.GROUP_CHAT, j, j2, r6);
    }

    public static void LJ(final long j, final long j2, final int i, final Function4 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cursor: ");
        sb.append(j);
        sb.append(", ownerId: ");
        sb.append(j2);
        sb.append(", type: ");
        sb.append(i);
        sb.append(", limit: ");
        sb.append(20);
        IMLog.i(StringBuilderCache.release(sb));
        ImTask.callInBackground("GroupInfoHelper_getGroupListFromLocal", new Callable() { // from class: X.0UkM
            public final /* synthetic */ int d = 20;

            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C1723450uqC.LIZ().LJIILLIIL(j, j2, i, this.d);
            }
        }).continueWith(new Continuation() { // from class: X.02e5
            public final /* synthetic */ int a = 20;

            /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x004d  */
            @Override // bolts.Continuation
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object then(bolts.Task r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = r9.getResult()
                    java.util.List r0 = (java.util.List) r0
                    r7 = 0
                    if (r0 == 0) goto L4f
                    int r2 = r0.size()
                    if (r2 <= 0) goto L50
                    java.lang.Object r1 = r9.getResult()
                    java.util.List r1 = (java.util.List) r1
                    if (r1 == 0) goto L50
                    int r0 = r2 + (-1)
                    java.lang.Object r0 = r1.get(r0)
                    com.bytedance.im.core.model.Conversation r0 = (com.bytedance.im.core.model.Conversation) r0
                    if (r0 == 0) goto L50
                    long r5 = r0.getSortOrder()
                L25:
                    int r0 = r8.a
                    if (r2 != r0) goto L30
                    r1 = 1
                    int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L30
                    r7 = 1
                L30:
                    kotlin.jvm.functions.Function4<java.util.List<com.bytedance.im.core.model.Conversation>, java.lang.Long, java.lang.Boolean, com.bytedance.im.core.model.IMError, kotlin.Unit> r4 = r2
                    java.lang.Object r0 = r9.getResult()
                    java.util.List r0 = (java.util.List) r0
                    r3 = 0
                    if (r0 == 0) goto L4d
                    java.util.List r2 = kotlin.collections.CollectionsKt.toMutableList(r0)
                L3f:
                    java.lang.Long r1 = java.lang.Long.valueOf(r5)
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
                    r4.invoke(r2, r1, r0, r3)
                    kotlin.Unit r0 = kotlin.Unit.INSTANCE
                    return r0
                L4d:
                    r2 = r3
                    goto L3f
                L4f:
                    r2 = 0
                L50:
                    r5 = 0
                    goto L25
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C678602e5.then(bolts.Task):java.lang.Object");
            }
        }, Task.UI_THREAD_EXECUTOR);
    }
}
