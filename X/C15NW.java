package X;

import X.InterfaceC20551115Na;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15NW, reason: invalid class name */
/* loaded from: classes38.dex */
public abstract class C15NW<State extends InterfaceC20551115Na> extends C15NX<State> {
    public final C15NU LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.15NU] */
    public C15NW(C15NY context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZJ = new C15NF(this) { // from class: X.15NU
            public final /* synthetic */ C15NW<State> LIZ;

            {
                this.LIZ = this;
            }

            /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
            @Override // X.C15NF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(java.lang.String r6, X.C15NB r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "conversationId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    java.lang.String r0 = "data"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                    X.15NW<State> r3 = r5.LIZ
                    com.ss.android.ugc.aweme.im.streak.core.vm.StreakLabelVM r3 = (com.ss.android.ugc.aweme.im.streak.core.vm.StreakLabelVM) r3
                    r3.getClass()
                    boolean r1 = com.ss.android.ugc.aweme.im.streak.settings.StreakFpsOpt.LIZJ
                    r4 = 4
                    java.lang.String r0 = "onBizDataUpdate enterFrom="
                    if (r1 == 0) goto Lad
                    X.0vUl r2 = X.C1748600vUl.LIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r0)
                    X.15NY r0 = r3.LIZ
                    java.lang.String r0 = r0.LIZJ
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.15NY r0 = r3.LIZ
                    java.lang.String r0 = r0.LIZIZ
                    X.C1748600vUl.LJFF(r2, r1, r0, r4)
                L33:
                    kotlin.jvm.internal.ALambdaS515S0200000_42 r1 = new kotlin.jvm.internal.ALambdaS515S0200000_42
                    r0 = 60
                    r1.<init>(r7, r3, r0)
                    r3.LIZ(r1)
                    X.15NY r0 = r3.LIZ
                    java.lang.String r1 = r0.LIZJ
                    java.lang.String r0 = "single_title_bar"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L64
                    X.15NY r0 = r3.LIZ
                    java.lang.String r1 = r0.LIZJ
                    java.lang.String r0 = "group_title_bar"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L64
                    X.15NY r0 = r3.LIZ
                    java.lang.String r1 = r0.LIZJ
                    java.lang.String r0 = "chat_half"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L64
                L61:
                    r3.LIZLLL = r7
                    return
                L64:
                    X.0vUl r2 = X.C1748600vUl.LIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "sendEvent: currentStreakData=="
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r0 = "，lastStreakData=="
                    r1.append(r0)
                    X.15NB r0 = r3.LIZLLL
                    r1.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.15NY r0 = r3.LIZ
                    java.lang.String r0 = r0.LIZIZ
                    X.C1748600vUl.LJFF(r2, r1, r0, r4)
                    com.ss.android.ugc.aweme.im.streak.constant.StreakState r1 = r7.a
                    com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.LIGHT
                    if (r1 != r0) goto L61
                    X.15NB r4 = r3.LIZLLL
                    r2 = 0
                    if (r4 == 0) goto Lab
                    com.ss.android.ugc.aweme.im.streak.constant.StreakState r1 = r4.a
                L94:
                    com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.GRAY
                    if (r1 == r0) goto La0
                    if (r4 == 0) goto L9c
                    com.ss.android.ugc.aweme.im.streak.constant.StreakState r2 = r4.a
                L9c:
                    com.ss.android.ugc.aweme.im.streak.constant.StreakState r0 = com.ss.android.ugc.aweme.im.streak.constant.StreakState.LIGHT_DOWN
                    if (r2 != r0) goto L61
                La0:
                    X.15IM r1 = new X.15IM
                    java.lang.String r0 = r7.h
                    r1.<init>(r0)
                    com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r1)
                    goto L61
                Lab:
                    r1 = r2
                    goto L94
                Lad:
                    X.0vUl r2 = X.C1748600vUl.LIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    r1.append(r0)
                    X.15NY r0 = r3.LIZ
                    java.lang.String r0 = r0.LIZJ
                    r1.append(r0)
                    java.lang.String r0 = " data == "
                    r1.append(r0)
                    r1.append(r7)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    X.15NY r0 = r3.LIZ
                    java.lang.String r0 = r0.LIZIZ
                    X.C1748600vUl.LJFF(r2, r1, r0, r4)
                    goto L33
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C15NU.LIZ(java.lang.String, X.15NB):void");
            }
        };
    }
}
