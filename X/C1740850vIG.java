package X;

import com.ss.android.ugc.aweme.emoji.emojichoose.EmojiChooseParams;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vIG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1740850vIG extends AbstractC1740950vIQ {
    public final CopyOnWriteArrayList<Emoji> LIZJ;
    public Resources LIZLLL;
    public final C1740890vIK LJ;

    @Override // X.AbstractC1740950vIQ
    public final String LIZIZ() {
        return "INTERACTIVE";
    }

    @Override // X.AbstractC1740950vIQ
    public final void LIZLLL() {
        this.LIZIZ = null;
        this.LIZJ.clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0vIK, java.lang.Object] */
    public C1740850vIG(EmojiChooseParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZJ = new CopyOnWriteArrayList<>();
        ?? r1 = new InterfaceC1740140vH7() { // from class: X.0vIK
            @Override // X.InterfaceC1740140vH7
            public final void LIZ(int i, Resources resources, List<Emoji> list) {
            }

            @Override // X.InterfaceC1740140vH7
            public final void LJ(List<String> list, List<String> list2) {
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
            @Override // X.InterfaceC1740140vH7
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJFF(java.util.HashMap<java.lang.String, java.util.LinkedHashMap<com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources, java.util.List<com.ss.android.ugc.aweme.emoji.model.Emoji>>> r7) {
                /*
                    r6 = this;
                    java.lang.String r0 = "INTERACTIVE"
                    java.lang.Object r0 = r7.get(r0)
                    java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
                    if (r0 == 0) goto L7c
                    java.util.Map$Entry r5 = com.im.infra.utils.IMExtKt.LIZJ(r0)
                    if (r5 == 0) goto L7c
                    X.0vIG r4 = r6.LIZ
                    java.lang.Object r0 = r5.getValue()
                    java.util.Collection r0 = (java.util.Collection) r0
                    boolean r0 = r0.isEmpty()
                    r0 = r0 ^ 1
                    if (r0 == 0) goto L7c
                    java.lang.Object r0 = r5.getKey()
                    com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources) r0
                    r4.LIZLLL = r0
                    java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji> r0 = r4.LIZJ
                    r0.clear()
                    java.lang.Object r0 = r5.getValue()
                    java.lang.Iterable r0 = (java.lang.Iterable) r0
                    java.util.Iterator r3 = r0.iterator()
                L37:
                    boolean r0 = r3.hasNext()
                    if (r0 == 0) goto L63
                    java.lang.Object r2 = r3.next()
                    com.ss.android.ugc.aweme.emoji.model.Emoji r2 = (com.ss.android.ugc.aweme.emoji.model.Emoji) r2
                    java.lang.String r1 = r2.getStickerInfoSource()
                    if (r1 == 0) goto L60
                    int r0 = r1.length()
                    if (r0 <= 0) goto L5e
                    r0 = 1
                L50:
                    java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                    boolean r0 = r0.booleanValue()
                    if (r0 == 0) goto L60
                L5a:
                    r2.setStickerInfoSource(r1)
                    goto L37
                L5e:
                    r0 = 0
                    goto L50
                L60:
                    java.lang.String r1 = "system_provided"
                    goto L5a
                L63:
                    java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji> r1 = r4.LIZJ
                    java.lang.Object r0 = r5.getValue()
                    java.util.Collection r0 = (java.util.Collection) r0
                    r1.addAll(r0)
                    X.0vKE r2 = r4.LIZIZ
                    if (r2 == 0) goto L7c
                    X.0vHY r1 = new X.0vHY
                    X.0vK0 r0 = X.C1741930vK0.LIZ
                    r1.<init>(r0)
                    r2.LIZ(r1)
                L7c:
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1740890vIK.LJFF(java.util.HashMap):void");
            }
        };
        this.LJ = r1;
        InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
        InteractiveResourceLoader interactiveResourceLoader2 = C1737250vCS.LIZ;
        interactiveResourceLoader2.getClass();
        interactiveResourceLoader2.LIZJ.add(r1);
    }

    @Override // X.AbstractC1740950vIQ
    public final void LJFF(C1742290vKa reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (Intrinsics.areEqual(reason, C1742290vKa.LIZ)) {
            C1740890vIK observer = this.LJ;
            InteractiveResourceLoader interactiveResourceLoader = C1737250vCS.LIZ;
            Intrinsics.checkNotNullParameter(observer, "observer");
            InteractiveResourceLoader interactiveResourceLoader2 = C1737250vCS.LIZ;
            interactiveResourceLoader2.getClass();
            if (interactiveResourceLoader2.LIZJ.contains(observer)) {
                interactiveResourceLoader2.LIZJ.remove(observer);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    @Override // X.AbstractC1740950vIQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(X.AbstractC1741360vJ5 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "fetchReason"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0vK2 r0 = X.C1741950vK2.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L1d
            X.0vK6 r0 = X.C1741990vK6.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L1d
            X.0LTS r0 = X.C0LTS.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L8e
        L1d:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji> r0 = r5.LIZJ
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L8e
            java.lang.String r1 = "EmoticonSourceManager"
            java.lang.String r0 = "互动表情数据获取"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r1, r0)
            com.ss.android.ugc.aweme.emoji.interactive.InteractiveResourceLoader r0 = X.C1737250vCS.LIZ
            kotlin.Pair r4 = X.C1737250vCS.LIZIZ()
            java.lang.Object r0 = r4.getFirst()
            com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = (com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources) r0
            r5.LIZLLL = r0
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji> r0 = r5.LIZJ
            r0.clear()
            java.lang.Object r0 = r4.getSecond()
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r3 = r0.iterator()
        L49:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L75
            java.lang.Object r2 = r3.next()
            com.ss.android.ugc.aweme.emoji.model.Emoji r2 = (com.ss.android.ugc.aweme.emoji.model.Emoji) r2
            java.lang.String r1 = r2.getStickerInfoSource()
            if (r1 == 0) goto L72
            int r0 = r1.length()
            if (r0 <= 0) goto L70
            r0 = 1
        L62:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L72
        L6c:
            r2.setStickerInfoSource(r1)
            goto L49
        L70:
            r0 = 0
            goto L62
        L72:
            java.lang.String r1 = "system_provided"
            goto L6c
        L75:
            java.util.concurrent.CopyOnWriteArrayList<com.ss.android.ugc.aweme.emoji.model.Emoji> r1 = r5.LIZJ
            java.lang.Object r0 = r4.getSecond()
            java.util.Collection r0 = (java.util.Collection) r0
            r1.addAll(r0)
            X.0vKE r2 = r5.LIZIZ
            if (r2 == 0) goto L8e
            X.0vHY r1 = new X.0vHY
            X.0vK0 r0 = X.C1741930vK0.LIZ
            r1.<init>(r0)
            r2.LIZ(r1)
        L8e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1740850vIG.LJI(X.0vJ5):void");
    }
}
