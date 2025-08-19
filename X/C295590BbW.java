package X;

import Y.AConsumerS94S0100000_6;
import com.bytedance.android.live.liveinteract.linkpanel.api.LinkAnchorApi;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.TalkRoomSearchFragment;
import com.bytedance.android.live.network.LiveClient;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295590BbW extends AbstractC293370BVc {
    public Disposable LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00af  */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0Bbc] */
    /* JADX WARN: Type inference failed for: r8v0, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() {
        /*
            r12 = this;
            V extends X.0BW2 r3 = r12.LIZIZ
            X.0Bbc r3 = (X.AbstractC295650Bbc) r3
            if (r3 == 0) goto Lea
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            r4 = 0
            if (r0 == 0) goto Lac
            java.lang.String r5 = r0.getCurrentUserIdStr()
        L19:
            r1 = 1
            r9 = 0
            if (r5 == 0) goto La9
            boolean r0 = com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt.isNotNullOrEmpty(r5)
            if (r0 != r1) goto La9
            r0 = 1
        L24:
            java.lang.String r2 = "SearchUserHistoryStore"
            if (r0 == 0) goto Laf
            java.util.Map<java.lang.String, java.util.LinkedList<com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser>> r1 = X.C295600BbX.LIZ
            boolean r0 = r1.containsKey(r5)
            if (r0 == 0) goto Laf
            java.lang.String r0 = "anchorId find"
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r1 = r1.get(r5)
            java.util.AbstractSequentialList r1 = (java.util.AbstractSequentialList) r1
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserInfoCenter()
            if (r0 == 0) goto La7
            java.util.List r11 = r0.getOnlineUserList()
        L4f:
            if (r1 == 0) goto Le2
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r10 = r1.iterator()
        L5a:
            boolean r0 = r10.hasNext()
            if (r0 == 0) goto Le7
            java.lang.Object r7 = r10.next()
            r6 = r7
            com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser r6 = (com.bytedance.android.live.liveinteract.plantform.model.IListSearchUser) r6
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = r6.getInviteInfo()
            if (r0 == 0) goto L70
            r0.setHasInvited(r9)
        L70:
            if (r11 == 0) goto L9f
            java.util.Iterator r5 = r11.iterator()
        L76:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L9f
            java.lang.Object r2 = r5.next()
            r0 = r2
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r0 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto La5
            java.lang.String r1 = r0.getIdString()
        L8d:
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r6.getUser()
            if (r0 == 0) goto La3
            java.lang.String r0 = r0.getIdString()
        L97:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L76
            if (r2 != 0) goto L5a
        L9f:
            r8.add(r7)
            goto L5a
        La3:
            r0 = r4
            goto L97
        La5:
            r1 = r4
            goto L8d
        La7:
            r11 = r4
            goto L4f
        La9:
            r0 = 0
            goto L24
        Lac:
            r5 = r4
            goto L19
        Laf:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "anchorId not find, "
            r1.append(r0)
            java.lang.Class<com.bytedance.android.live.user.IMiddlewareUserService> r0 = com.bytedance.android.live.user.IMiddlewareUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.user.IMiddlewareUserService r0 = (com.bytedance.android.live.user.IMiddlewareUserService) r0
            com.bytedance.android.livesdk.user.IMiddlewareUserCenter r0 = r0.user()
            if (r0 == 0) goto Lca
            java.lang.String r4 = r0.getCurrentUserIdStr()
        Lca:
            r1.append(r4)
            java.lang.String r0 = " != "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r2, r0)
            java.util.LinkedList r8 = new java.util.LinkedList
            r8.<init>()
            goto Le7
        Le2:
            java.util.LinkedList r8 = new java.util.LinkedList
            r8.<init>()
        Le7:
            r3.CV(r8)
        Lea:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C295590BbW.LIZLLL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C295590BbW(final TalkRoomSearchFragment view) {
        new AbstractC293610BWa<AbstractC295650Bbc>(view) { // from class: X.0BVc
        };
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void LJ(int i, long j, String queryWord) {
        Intrinsics.checkNotNullParameter(queryWord, "queryWord");
        this.LIZJ = ((InterfaceC1419010mvA) ((LinkAnchorApi) LiveClient.get().getService(LinkAnchorApi.class)).userSearch(j, queryWord, i).as(LIZJ())).LIZJ(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 195), 100), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 196), 100));
    }
}
