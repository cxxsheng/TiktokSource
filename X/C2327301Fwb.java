package X;

import com.larus.business.markdown.api.depend.ICustomDataHandler;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManager;
import com.larus.business.markdown.api.depend.IMarkdownEnsureManagerKt;
import com.larus.business.markdown.api.extplugin.html.HtmlCssStyle;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fwb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2327301Fwb extends C2327381Fwj {
    public static boolean LJI;

    @Override // X.C2327591Fx4
    public final void LIZIZ(InterfaceC2299621Et3 visitor, String str) {
        Object objCreateFailure;
        IMarkdownEnsureManager iMarkdownEnsureManagerLIZ;
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        if (str != null && !LJI) {
            LJI = true;
        }
        try {
            super.LIZIZ(visitor, str);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null && (iMarkdownEnsureManagerLIZ = IMarkdownEnsureManagerKt.LIZ()) != null) {
            iMarkdownEnsureManagerLIZ.ensureNotReachHere(thM1869exceptionOrNullimpl, String.valueOf(thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    public C2327301Fwb(final List<? extends ICustomDataHandler> list, final Map<String, HtmlCssStyle> map, final boolean z) {
        LIZ(new AbstractC2327581Fx3(map, z) { // from class: X.1FwY
            public final Map<String, HtmlCssStyle> LIZ;
            public final boolean LIZIZ;

            @Override // X.AbstractC2327651FxA
            public final Collection LIZJ() {
                return CollectionsKt__CollectionsJVMKt.listOf("p");
            }

            {
                this.LIZ = map;
                this.LIZIZ = z;
            }

            @Override // X.AbstractC2327581Fx3
            public final Object LJ(MarkwonConfiguration configuration, RenderProps renderProps, InterfaceC2327701FxF tag) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(renderProps, "renderProps");
                Intrinsics.checkNotNullParameter(tag, "tag");
                return C2327221FwT.LIZ(tag, this.LIZ, this.LIZIZ);
            }
        });
        LIZ(new AbstractC2327581Fx3(map, z) { // from class: X.1FwZ
            public final Map<String, HtmlCssStyle> LIZ;
            public final boolean LIZIZ;

            @Override // X.AbstractC2327651FxA
            public final Collection LIZJ() {
                return CollectionsKt__CollectionsJVMKt.listOf("div");
            }

            {
                this.LIZ = map;
                this.LIZIZ = z;
            }

            @Override // X.AbstractC2327581Fx3
            public final Object LJ(MarkwonConfiguration configuration, RenderProps renderProps, InterfaceC2327701FxF tag) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(renderProps, "renderProps");
                Intrinsics.checkNotNullParameter(tag, "tag");
                return C2327221FwT.LIZ(tag, this.LIZ, this.LIZIZ);
            }
        });
        LIZ(new C2327471Fws(map, z) { // from class: X.1Fwa
            public final Map<String, HtmlCssStyle> LIZ;
            public final boolean LIZIZ;

            {
                this.LIZ = map;
                this.LIZIZ = z;
            }

            @Override // X.C2327471Fws, X.AbstractC2327581Fx3
            public final Object LJ(MarkwonConfiguration configuration, RenderProps renderProps, InterfaceC2327701FxF tag) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(renderProps, "renderProps");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Object objLJ = super.LJ(configuration, renderProps, tag);
                Object[] objArrLIZ = C2327221FwT.LIZ(tag, this.LIZ, this.LIZIZ);
                if (objLJ == null && objArrLIZ == null) {
                    return null;
                }
                ArrayList arrayList = new ArrayList();
                if (objArrLIZ != null) {
                    Iterator it = ArraysKt___ArraysKt.filterNotNull(objArrLIZ).iterator();
                    while (it.hasNext()) {
                        arrayList.add(it.next());
                    }
                }
                if (objLJ instanceof Object[]) {
                    Iterator it2 = ArraysKt___ArraysKt.filterNotNull((Object[]) objLJ).iterator();
                    while (it2.hasNext()) {
                        arrayList.add(it2.next());
                    }
                } else if (objLJ != null) {
                    arrayList.add(objLJ);
                }
                Object[] array = arrayList.toArray(new Object[0]);
                if (array != null) {
                    return array;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T>");
            }
        });
        LIZ(new AbstractC2327581Fx3(map, z) { // from class: X.1FwX
            public final Map<String, HtmlCssStyle> LIZ;
            public final boolean LIZIZ;

            @Override // X.AbstractC2327651FxA
            public final Collection LIZJ() {
                return CollectionsKt__CollectionsJVMKt.listOf("span");
            }

            {
                this.LIZ = map;
                this.LIZIZ = z;
            }

            @Override // X.AbstractC2327581Fx3
            public final Object LJ(MarkwonConfiguration configuration, RenderProps renderProps, InterfaceC2327701FxF tag) {
                Intrinsics.checkNotNullParameter(configuration, "configuration");
                Intrinsics.checkNotNullParameter(renderProps, "renderProps");
                Intrinsics.checkNotNullParameter(tag, "tag");
                return C2327221FwT.LIZ(tag, this.LIZ, this.LIZIZ);
            }
        });
        LIZ(new C2327531Fwy(map, z) { // from class: X.1Fwp
            public final Map<String, HtmlCssStyle> LIZ;
            public final boolean LIZIZ;

            {
                this.LIZ = map;
                this.LIZIZ = z;
            }

            @Override // X.C2327531Fwy, X.AbstractC2327651FxA
            public final void LIZ(InterfaceC2299621Et3 visitor, C2327621Fx7 renderer, InterfaceC2327701FxF tag) {
                Intrinsics.checkNotNullParameter(visitor, "visitor");
                Intrinsics.checkNotNullParameter(renderer, "renderer");
                Intrinsics.checkNotNullParameter(tag, "tag");
                super.LIZ(visitor, renderer, tag);
                C2299081EsB.LJFF(visitor.builder(), C2327221FwT.LIZ(tag, this.LIZ, this.LIZIZ), tag.start(), tag.end());
            }
        });
        LIZ(new AbstractC2327651FxA(list) { // from class: X.1Fwo
            public final List<ICustomDataHandler> LIZ;

            @Override // X.AbstractC2327651FxA
            public final Collection LIZJ() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"data-block", "data-inline", "data-inline-no-margin", "data-block-full"});
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.LIZ = list;
            }

            /* JADX WARN: Removed duplicated region for block: B:8:0x0027 A[PHI: r1
              0x0027: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v2 java.lang.String) binds: [B:7:0x0025, B:5:0x001c] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.AbstractC2327651FxA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.CharSequence LIZIZ(X.AbstractC2327671FxC r3, X.C2327521Fwx r4) {
                /*
                    r2 = this;
                    java.lang.String r0 = "tag"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
                    java.lang.String r0 = "emptyReplacement"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    java.util.Map r1 = r3.LIZLLL()
                    java.lang.String r0 = "alt"
                    java.lang.Object r1 = r1.get(r0)
                    java.lang.String r1 = (java.lang.String) r1
                    if (r1 == 0) goto L1e
                    int r0 = r1.length()
                    if (r0 != 0) goto L27
                L1e:
                    r4.getClass()
                    java.lang.String r1 = X.C2327521Fwx.LIZ(r3)
                    if (r1 == 0) goto L2d
                L27:
                    int r0 = r1.length()
                    if (r0 != 0) goto L2f
                L2d:
                    java.lang.String r1 = " "
                L2f:
                    return r1
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2327431Fwo.LIZIZ(X.1FxC, X.1Fwx):java.lang.CharSequence");
            }

            /* JADX WARN: Removed duplicated region for block: B:66:0x016e  */
            @Override // X.AbstractC2327651FxA
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(X.InterfaceC2299621Et3 r24, X.C2327621Fx7 r25, X.InterfaceC2327701FxF r26) {
                /*
                    Method dump skipped, instructions count: 378
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2327431Fwo.LIZ(X.1Et3, X.1Fx7, X.1FxF):void");
            }
        });
        LIZJ(SetsKt__SetsKt.setOf((Object[]) new String[]{"data-block", "data-block-full"}));
        this.LIZIZ.LIZJ.addAll(SetsKt__SetsKt.setOf((Object[]) new String[]{"data-inline", "data-inline-no-margin"}));
    }
}
