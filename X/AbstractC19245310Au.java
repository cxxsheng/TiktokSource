package X;

import Y.ACListenerS50S0200000_38;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC19245310Au extends AbstractC192398108r<C19244810Ap> {
    public final Function0<C10BG> c;
    public final Function1<? super C192426109t, Unit> d;
    public Function2<Object, ? super Integer, Unit> e;
    public Function2<Object, ? super Integer, Unit> f;
    public final C192424109r g;
    public C09H8 h;
    public final Lazy i;

    public int j2() {
        return 0;
    }

    public void m2(C19244810Ap data, C19245410Av c19245410Av, SectionInteractType interactType) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactType, "interactType");
    }

    public Function0<C10BG> h2() {
        return this.c;
    }

    public final C109C i2() {
        return (C109C) this.i.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, X.10Ap] */
    public void l2(C192426109t holderData) {
        int iIntValue;
        C19245410Av c19245410Av;
        Intrinsics.checkNotNullParameter(holderData, "holderData");
        C192424109r c192424109r = this.g;
        C10CJ c10cj = holderData.LJ;
        c192424109r.getClass();
        Intrinsics.checkNotNullParameter(c10cj, "<set-?>");
        c192424109r.LJ = c10cj;
        C10CJ c10cj2 = holderData.LJI;
        Intrinsics.checkNotNullParameter(c10cj2, "<set-?>");
        c192424109r.LJFF = c10cj2;
        String str = holderData.LJFF;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c192424109r.LJI = str;
        Integer numLJFF = holderData.LIZ.LJFF();
        if (numLJFF != null || ((c19245410Av = holderData.LIZIZ) != null && (numLJFF = Integer.valueOf(c19245410Av.LJ())) != null)) {
            iIntValue = numLJFF.intValue();
        } else {
            iIntValue = 1;
        }
        c192424109r.LIZ = iIntValue;
        SectionInteractType sectionInteractType = holderData.LIZJ;
        Intrinsics.checkNotNullParameter(sectionInteractType, "<set-?>");
        c192424109r.LIZLLL = sectionInteractType;
        ?? r2 = holderData.LIZ;
        this.a = r2;
        m2(r2, holderData.LIZIZ, holderData.LIZJ);
        C10CT.LIZIZ.LIZ(holderData.LIZ, holderData.LJ.LIZ);
        k2(holderData.LIZ, holderData.LIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS50S0200000_38(this, holderData, 20));
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void k2(X.C19244810Ap r9, com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType r10) {
        /*
            Method dump skipped, instructions count: 858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC19245310Au.k2(X.10Ap, com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.109s] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.109s] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC19245310Au(int r7, android.view.ViewGroup r8, kotlin.jvm.functions.Function0 r9) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "parentView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.content.Context r1 = r8.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.app.Activity r2 = com.bytedance.dux.tools.ContextExtKt.LIZ(r1)
            r1 = 0
            if (r2 == 0) goto L25
            boolean r0 = r2 instanceof X.C0QLV
            if (r0 == 0) goto L69
            X.0QLV r2 = (X.C0QLV) r2
            X.0cU2 r0 = r2.getInflater()
            android.view.View r0 = r0.LIZ(r7)
        L23:
            if (r0 != 0) goto L31
        L25:
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r7, r8, r1)
        L31:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r6.<init>(r0)
            r6.c = r9
            X.10CJ r0 = X.C10CJ.LIZIZ
            kotlin.jvm.internal.ALambdaS922S0100000_38 r1 = new kotlin.jvm.internal.ALambdaS922S0100000_38
            r0 = 617(0x269, float:8.65E-43)
            r1.<init>(r6, r0)
            r6.d = r1
            X.109r r0 = new X.109r
            X.109s r1 = new X.109s
            r1.<init>()
            X.109s r2 = new X.109s
            r2.<init>()
            com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType r3 = com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.SectionInteractType.PAD_CHANNEL_HEAD_STABLE_NUM
            X.10CJ r4 = X.C10CJ.LIZIZ
            X.10CJ r5 = X.C10CJ.LJIILJJIL
            r0.<init>(r1, r2, r3, r4, r5)
            r6.g = r0
            kotlin.jvm.internal.ALambdaS869S0100000_38 r1 = new kotlin.jvm.internal.ALambdaS869S0100000_38
            r0 = 488(0x1e8, float:6.84E-43)
            r1.<init>(r6, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r6.i = r0
            return
        L69:
            android.content.Context r0 = r8.getContext()
            android.view.LayoutInflater r0 = android.view.LayoutInflater.from(r0)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(r0, r7, r8, r1)
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC19245310Au.<init>(int, android.view.ViewGroup, kotlin.jvm.functions.Function0):void");
    }
}
