package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.operation.OperationLikeState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation.AiChatOperationModule;
import com.ss.android.ugc.aweme.search.module.OperationType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207840hQZ implements InterfaceC1208200hR9 {
    public final /* synthetic */ AiChatOperationModule LIZ;

    /* JADX WARN: Code restructure failed: missing block: B:119:0x025d, code lost:
    
        if (((r0 == null || (r0 = r0.LJ()) == null || (r0 = r0.LJLJLJ()) == null) ? null : r0.n) == com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.QueryState.STREAMING) goto L120;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0508  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x050e  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x053a  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0578 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x057c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0581  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0583  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0589  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0590 A[PHI: r13
      0x0590: PHI (r13v4 boolean) = (r13v3 boolean), (r13v11 boolean) binds: [B:324:0x058c, B:271:0x0506] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:410:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:494:0x0887  */
    /* JADX WARN: Removed duplicated region for block: B:599:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:607:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v130, types: [X.0hQe] */
    /* JADX WARN: Type inference failed for: r2v101, types: [T, android.widget.PopupWindow] */
    /* JADX WARN: Type inference failed for: r2v104, types: [X.0hQg] */
    /* JADX WARN: Type inference failed for: r2v90, types: [X.0XIk] */
    /* JADX WARN: Type inference failed for: r7v26, types: [X.0hQf] */
    @Override // X.InterfaceC1208200hR9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(final java.lang.String r26, com.ss.android.ugc.aweme.search.module.OperationType r27, java.lang.Object r28) {
        /*
            Method dump skipped, instructions count: 2538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1207840hQZ.LJIIJ(java.lang.String, com.ss.android.ugc.aweme.search.module.OperationType, java.lang.Object):void");
    }

    @Override // X.InterfaceC1208200hR9
    public final C1208180hR7 LJIIIZ() {
        return this.LIZ.i;
    }

    @Override // X.InterfaceC1208200hR9
    public final C1208850hSC LIZIZ() {
        return (C1208850hSC) this.LIZ.h.getValue();
    }

    @Override // X.InterfaceC1208200hR9
    public final List<OperationType> LIZJ() {
        C1207920hQh c1207920hQh = this.LIZ.d;
        if (c1207920hQh != null) {
            return c1207920hQh.LIZIZ;
        }
        return null;
    }

    @Override // X.InterfaceC1208200hR9
    public final List<OperationType> LJII() {
        C1207920hQh c1207920hQh = this.LIZ.d;
        if (c1207920hQh != null) {
            return c1207920hQh.LIZ;
        }
        return null;
    }

    public C1207840hQZ(AiChatOperationModule aiChatOperationModule) {
        this.LIZ = aiChatOperationModule;
    }

    @Override // X.InterfaceC1208200hR9
    public final OperationLikeState LJFF(String searchId) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        OperationLikeState operationLikeState = (OperationLikeState) ((LinkedHashMap) this.LIZ.e).get(searchId);
        if (operationLikeState == null) {
            return OperationLikeState.NONE;
        }
        return operationLikeState;
    }

    @Override // X.C0X7K
    public final void retry(int i) {
        C1203130hIy c1203130hIyJ0 = this.LIZ.J0();
        if (c1203130hIyJ0 != null) {
            c1203130hIyJ0.b.setValue(Integer.valueOf(i));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048 A[RETURN] */
    @Override // X.InterfaceC1208200hR9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "searchId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.operation.AiChatOperationModule r0 = r4.LIZ
            X.0Z4V r0 = r0.I0()
            r3 = 0
            if (r0 == 0) goto L45
            X.0hMD r0 = r0.b
            if (r0 == 0) goto L45
            X.0Ys0 r1 = r0.LJIILIIL()
            if (r1 == 0) goto L45
            java.lang.Class<X.0hP1> r0 = X.InterfaceC1206880hP1.class
            java.lang.Object r1 = r1.LLZLI(r0)
            X.0hP1 r1 = (X.InterfaceC1206880hP1) r1
            if (r1 == 0) goto L45
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.core.StateType.VOICE_BROADCAST
            X.0h6e r2 = r1.LIZ(r0)
            X.0hP4 r2 = (X.AbstractC1206910hP4) r2
            if (r2 == 0) goto L46
            T r0 = r2.LIZ
            X.0hOY r0 = (X.C1206590hOY) r0
            if (r0 == 0) goto L46
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue r1 = r0.LIZ
        L34:
            com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.state.voice.AiChatVoiceBroadcastStateValue.BROADCASTING
            if (r1 != r0) goto L48
            T r0 = r2.LIZ
            X.0hOY r0 = (X.C1206590hOY) r0
            if (r0 == 0) goto L40
            java.lang.String r3 = r0.LIZIZ
        L40:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            return r0
        L45:
            r2 = r3
        L46:
            r1 = r3
            goto L34
        L48:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1207840hQZ.LJIIIIZZ(java.lang.String):boolean");
    }

    @Override // X.InterfaceC1208200hR9
    public final void LJI(String searchId, InterfaceC1207940hQj listener) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        List list = (List) ((LinkedHashMap) this.LIZ.f).get(searchId);
        if (list != null) {
            list.remove(listener);
        }
    }

    @Override // X.InterfaceC1208200hR9
    public final void LIZ(String searchId, InterfaceC1208040hQt listener) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZ.g;
        Object arrayList = linkedHashMap.get(searchId);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(searchId, arrayList);
        }
        List list = (List) arrayList;
        if (!list.contains(listener)) {
            list.add(listener);
        }
    }

    @Override // X.InterfaceC1208200hR9
    public final void LJ(String searchId, InterfaceC1207940hQj listener) {
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LIZ.f;
        Object arrayList = linkedHashMap.get(searchId);
        if (arrayList == null) {
            arrayList = new ArrayList();
            linkedHashMap.put(searchId, arrayList);
        }
        List list = (List) arrayList;
        if (!list.contains(listener)) {
            list.add(listener);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x015e A[ADDED_TO_REGION, ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a2 A[PHI: r2
      0x00a2: PHI (r2v1 boolean) = (r2v0 boolean), (r2v6 boolean) binds: [B:53:0x009f, B:19:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(java.lang.Object r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1207840hQZ.LJIIJJI(java.lang.Object, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(java.lang.Object r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1207840hQZ.LJIIL(java.lang.Object, java.lang.String):void");
    }

    @Override // X.InterfaceC1208200hR9
    public final void LIZLLL(String searchId, String cardId, String content) {
        C1205140hMD c1205140hMD;
        InterfaceC1203780hK1 interfaceC1203780hK1LJ;
        AiCardClientDataHolder aiCardClientDataHolderLLLLLJIL;
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OperationModule: onCardCopyContentReady searchId=");
        sb.append(searchId);
        sb.append(", cardId=");
        sb.append(cardId);
        C1200500hEj.LIZIZ("AiChatOperation", StringBuilderCache.release(sb));
        C0Z4V c0z4vL0 = this.LIZ.L0();
        if (c0z4vL0 != null && (c1205140hMD = c0z4vL0.b) != null && (interfaceC1203780hK1LJ = c1205140hMD.LJ()) != null && (aiCardClientDataHolderLLLLLJIL = interfaceC1203780hK1LJ.LLLLLJIL(searchId, true)) != null) {
            aiCardClientDataHolderLLLLLJIL.LJIIJJI(cardId, content);
        }
    }
}
