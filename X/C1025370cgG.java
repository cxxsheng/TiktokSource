package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0cgG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1025370cgG {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public Function1<? super Boolean, Unit> LJFF;

    public final void LIZ() {
        if (!this.LIZLLL && !this.LIZJ && this.LJ) {
            LIZIZ(true);
        }
        if (this.LIZJ || (!this.LJ && !this.LIZLLL)) {
            this.LIZ = true;
            C1023700cdZ.LIZ("StoryListFragmentVisibleHelper", "onResume true");
            Function1<? super Boolean, Unit> function1 = this.LJFF;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
        }
        this.LJ = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(boolean r5) {
        /*
            r4 = this;
            boolean r0 = r4.LIZIZ
            if (r0 != 0) goto L5
            return
        L5:
            boolean r0 = r4.LIZ
            if (r5 != r0) goto La
            return
        La:
            X.03vE r0 = X.C1039703vE.LIZ
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap<kotlin.reflect.KClass<?>, java.lang.Object> r1 = X.C1039703vE.LIZIZ
            java.lang.Class<X.0egt> r0 = X.InterfaceC1102640egt.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.Object r3 = r1.get(r0)
            if (r3 != 0) goto L3e
            com.ss.android.ugc.campaign.log.CampaignLogger r2 = com.ss.android.ugc.campaign.log.CampaignLogger.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "inject not found: "
            r1.append(r0)
            java.lang.Class<X.0egt> r0 = X.InterfaceC1102640egt.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            java.lang.String r0 = r0.getQualifiedName()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CampaignServiceManager"
            r2.e(r0, r1)
        L3e:
            boolean r0 = r3 instanceof X.InterfaceC1102640egt
            if (r0 != 0) goto L43
            r3 = 0
        L43:
            X.0egt r3 = (X.InterfaceC1102640egt) r3
            if (r3 == 0) goto L73
            boolean r1 = r3.LJI()
            r0 = 1
            if (r1 != r0) goto L73
        L4e:
            java.lang.String r2 = "StoryListFragmentVisibleHelper"
            if (r0 == 0) goto L75
            r4.LIZ = r5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onVisibleToUserChanged:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1023700cdZ.LIZ(r2, r0)
            kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r1 = r4.LJFF
            if (r1 == 0) goto L72
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r1.invoke(r0)
        L72:
            return
        L73:
            r0 = 0
            goto L4e
        L75:
            java.lang.String r0 = "setVisibleToUser check error"
            com.ss.android.agilelogger.ALog.i(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1025370cgG.LIZIZ(boolean):void");
    }
}
