package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener;
import com.ss.android.ugc.aweme.sticker.types.DiyPropMobHelper;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FCn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307181FCn extends C0RQ2 implements StickerViewStateListener, C0ROB {
    public final AppCompatActivity b;
    public final InterfaceC700130RRo c;
    public final InterfaceC2307151FCk d;
    public final Function0<ViewGroup> e;
    public final InterfaceC2307171FCm f;
    public final InterfaceC699930RQu g;
    public final Function0<Integer> h;
    public final Function2<String, String, Unit> i;
    public final Function1<Effect, Boolean> j;
    public final Function2<Effect, String, C2307141FCj> k;
    public final InterfaceC2307201FCp l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f4868m;
    public final boolean n;
    public final Function1<Effect, Boolean> o;
    public boolean p;
    public Effect q;
    public final C2307111FCg r;
    public final C694510R5y<Unit> s;

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LIZIZ(View stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJIILLIIL() {
    }

    @Override // X.C0RQ2
    public final void LJ() {
        this.q = null;
        C2307111FCg c2307111FCg = this.r;
        for (int i = 0; i < c2307111FCg.LIZ.size(); i++) {
            int iKeyAt = c2307111FCg.LIZ.keyAt(i);
            C2307091FCe c2307091FCe = c2307111FCg.LIZ.get(iKeyAt);
            C1363400lTT c1363400lTT = c2307091FCe.LIZIZ;
            if (c1363400lTT != null) {
                c1363400lTT.LIZ();
            }
            c2307091FCe.LJ("");
            c2307111FCg.LIZ.get(iKeyAt).LJIIIZ = false;
        }
        ViewGroup viewGroupInvoke = this.e.invoke();
        if (viewGroupInvoke != null) {
            ArrayList arrayList = new ArrayList();
            int childCount = viewGroupInvoke.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroupInvoke, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C1457905gU) {
                    arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupInvoke, (View) it.next());
            }
            arrayList.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJII(StickerViewStateListener.AnimateState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.p = true;
    }

    @Override // X.C0RQ2
    public final boolean LIZLLL(C700330RSi session) {
        Intrinsics.checkNotNullParameter(session, "session");
        Effect effect = session.LIZ;
        Function1<Effect, Boolean> function1 = this.j;
        if (function1 != null) {
            return function1.invoke(effect).booleanValue();
        }
        return C0RQX.LJIILIIL(effect);
    }

    @Override // com.ss.android.ugc.aweme.sticker.panel.StickerViewStateListener
    public final void LJI(StickerViewStateListener.AnimateState state) {
        Effect effect;
        Intrinsics.checkNotNullParameter(state, "state");
        this.p = false;
        if (state == StickerViewStateListener.AnimateState.AFTER_ANIMATE && (effect = this.q) != null) {
            C2307111FCg c2307111FCg = this.r;
            c2307111FCg.getClass();
            if (!effect.getTags().contains("AR")) {
                effect.getTags().contains("text2d");
            }
            C2307191FCo c2307191FCo = c2307111FCg.LIZIZ;
            C2307141FCj c2307141FCj = c2307191FCo.LIZLLL;
            if (c2307141FCj != null) {
                c2307191FCo.LIZJ = c2307141FCj;
                c2307191FCo.LIZLLL = null;
                c2307191FCo.LIZ(c2307141FCj);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c9  */
    @Override // X.C0RQ2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse r13, X.C700330RSi r14) {
        /*
            r12 = this;
            java.lang.String r0 = "result"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "session"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            com.ss.android.ugc.effectmanager.effect.model.Effect r7 = r14.LIZ
            r12.q = r7
            X.1FCk r6 = r12.d
            androidx.appcompat.app.AppCompatActivity r2 = r12.b
            r5 = 0
            if (r2 == 0) goto L5b
            int r1 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Exception -> L4f
            r0 = 24
            if (r1 < r0) goto L44
            android.content.res.Resources r0 = r2.getResources()     // Catch: java.lang.Exception -> L4f
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.Exception -> L4f
            android.os.LocaleList r0 = r0.getLocales()     // Catch: java.lang.Exception -> L4f
            java.util.Locale r1 = r0.get(r5)     // Catch: java.lang.Exception -> L4f
        L2b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L4f
            r0.<init>()     // Catch: java.lang.Exception -> L4f
            java.lang.String r3 = r1.getLanguage()     // Catch: java.lang.Exception -> L4f
            java.lang.String r2 = "-"
            java.lang.String r1 = r1.getCountry()     // Catch: java.lang.Exception -> L4f
            java.lang.String r0 = "getCountry(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L4f
            java.lang.String r1 = O.O.C(r3, r2, r1)     // Catch: java.lang.Exception -> L4f
            goto L5d
        L44:
            android.content.res.Resources r0 = r2.getResources()     // Catch: java.lang.Exception -> L4f
            android.content.res.Configuration r0 = r0.getConfiguration()     // Catch: java.lang.Exception -> L4f
            java.util.Locale r1 = r0.locale     // Catch: java.lang.Exception -> L4f
            goto L2b
        L4f:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.st.ty.ar.tex.aru"
            java.lang.String r0 = "glan3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5b:
            java.lang.String r1 = "zh-CN"
        L5d:
            java.lang.String r0 = "getLanguage(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r6.LJIILL(r1)
            kotlin.jvm.functions.Function0<android.view.ViewGroup> r0 = r12.e
            java.lang.Object r11 = r0.invoke()
            android.view.ViewGroup r11 = (android.view.ViewGroup) r11
            if (r11 == 0) goto Lcf
            X.1FCg r10 = r12.r
            X.1FCm r9 = r12.f
            androidx.appcompat.app.AppCompatActivity r8 = r12.b
            kotlin.jvm.functions.Function0<java.lang.Integer> r6 = r12.h
            boolean r4 = r12.n
        L79:
            android.util.SparseArray<X.1FCe> r0 = r10.LIZ
            int r0 = r0.size()
            if (r5 >= r0) goto Lcf
            android.util.SparseArray<X.1FCe> r0 = r10.LIZ
            int r2 = r0.keyAt(r5)
            r3 = 1
            if (r4 == 0) goto Lb5
            X.05gP r1 = new X.05gP
            r1.<init>(r8, r7)
        L8f:
            r1.setTopMarginSupplier(r6)
            r11.addView(r1)
            android.util.SparseArray<X.1FCe> r0 = r10.LIZ
            java.lang.Object r2 = r0.get(r2)
            X.1FCe r2 = (X.C2307091FCe) r2
            r2.LIZJ(r1)
            r2.LJ = r9
            X.0lTT r0 = r2.LIZIZ
            if (r0 == 0) goto Lb0
            X.0lTT r1 = r2.LIZIZ
            X.1FCh r0 = new X.1FCh
            r0.<init>()
            r1.LIZIZ(r0)
        Lb0:
            r2.LJIIIZ = r3
            int r5 = r5 + 1
            goto L79
        Lb5:
            if (r2 == 0) goto Lc9
            if (r2 == r3) goto Lc3
            r0 = 2
            if (r2 == r0) goto Lc9
            X.05gU r1 = new X.05gU
            r0 = 0
            r1.<init>(r8, r0)
            goto L8f
        Lc3:
            X.05gR r1 = new X.05gR
            r1.<init>(r8)
            goto L8f
        Lc9:
            X.05gQ r1 = new X.05gQ
            r1.<init>(r8)
            goto L8f
        Lcf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2307181FCn.LJFF(com.ss.android.ugc.aweme.sticker.presenter.handler.session.StickerHandleResponse, X.0RSi):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    @Override // X.C0ROB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessageReceived(int r7, int r8, int r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2307181FCn.onMessageReceived(int, int, int, java.lang.String):void");
    }

    public C2307181FCn(AppCompatActivity activity, ObjectContainer diContainer, InterfaceC700130RRo stickerDataManager, C700750RTy effectController, Function0 textRootView, InterfaceC2307171FCm onEffectShow, Function0 topMarginSupplier, Function2 diyPropUpdateText, Function1 function1, Function2 function2, DiyPropMobHelper diyPropMobHelper, Function1 function12) {
        C0RQ1 toolsLogger = C0RQ1.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(effectController, "effectController");
        Intrinsics.checkNotNullParameter(textRootView, "textRootView");
        Intrinsics.checkNotNullParameter(onEffectShow, "onEffectShow");
        Intrinsics.checkNotNullParameter(toolsLogger, "toolsLogger");
        Intrinsics.checkNotNullParameter(topMarginSupplier, "topMarginSupplier");
        Intrinsics.checkNotNullParameter(diyPropUpdateText, "diyPropUpdateText");
        this.b = activity;
        this.c = stickerDataManager;
        this.d = effectController;
        this.e = textRootView;
        this.f = onEffectShow;
        this.g = toolsLogger;
        this.h = topMarginSupplier;
        this.i = diyPropUpdateText;
        this.j = function1;
        this.k = function2;
        this.l = diyPropMobHelper;
        this.f4868m = true;
        this.n = true;
        this.o = function12;
        textRootView.invoke();
        this.r = new C2307111FCg(activity, diContainer, stickerDataManager, effectController, diyPropUpdateText, function1, diyPropMobHelper);
        this.s = new C694510R5y<>();
    }
}
