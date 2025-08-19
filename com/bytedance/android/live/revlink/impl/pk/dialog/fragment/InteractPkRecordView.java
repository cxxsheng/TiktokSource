package com.bytedance.android.live.revlink.impl.pk.dialog.fragment;

import X.AbstractC210237178u;
import X.AnonymousClass1701;
import X.AnonymousClass1792;
import X.AnonymousClass1796;
import X.C0XF0;
import X.C0XNL;
import X.C1621630sBy;
import X.C1641000shD;
import X.C179S;
import X.C210150175l;
import X.C210220178d;
import X.C210232178p;
import X.C210234178r;
import X.C849740XEz;
import X.InterfaceC20867616eV;
import X.InterfaceC210254179l;
import Y.ACListenerS55S0200000_43;
import Y.ASListenerS31S0100000_43;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.livesdk.chatroom.ui.SSLinearLayoutManager;
import com.bytedance.android.livesdk.link.model.IBattleActivityPKConfig;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes39.dex */
public final class InteractPkRecordView extends ConstraintLayout implements InterfaceC210254179l {
    public C849740XEz a;
    public C849740XEz b;
    public View c;
    public LinkedList<Object> d;
    public final AnonymousClass1792 e;
    public boolean f;
    public boolean g;
    public int h;
    public String i;
    public IBattleActivityPKConfig j;
    public boolean k;
    public Function1<? super Boolean, Unit> l;

    /* renamed from: m, reason: collision with root package name */
    public AbstractC210237178u f6106m;
    public InterfaceC20867616eV n;

    private final InteractPkRecordView getView() {
        return this;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.di.fra.InteractPkRecordView", "com_bytedance_android_live_revlink_impl_pk_dialog_fragment_InteractPkRecordView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void E1(boolean z) {
        int i;
        String strLJJIII;
        if (C1641000shD.LIZ()) {
            i = R.id.uf3;
        } else {
            i = R.id.uf4;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C849740XEz c849740XEz = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPreloadProgressIcon");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        this.d = new LinkedList<>();
        C849740XEz c849740XEz2 = new C849740XEz();
        this.a = c849740XEz2;
        c849740XEz2.LLLLJI(C210150175l.class, new C210234178r());
        C849740XEz c849740XEz3 = this.a;
        if (c849740XEz3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c849740XEz3 = null;
        }
        final AnonymousClass1792 anonymousClass1792 = this.e;
        final InterfaceC20867616eV interfaceC20867616eV = this.n;
        if (interfaceC20867616eV == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inviteListener");
            interfaceC20867616eV = null;
        }
        final AbstractC210237178u abstractC210237178u = this.f6106m;
        c849740XEz3.LLLLJI(C210232178p.class, new C0XF0<C210232178p, C210220178d>(anonymousClass1792, interfaceC20867616eV, abstractC210237178u) { // from class: X.178k
            public final AnonymousClass1792 b;
            public final InterfaceC20867616eV c;
            public final AbstractC210237178u d;

            @Override // X.C0XF0
            public final void LJI(RecyclerView.ViewHolder viewHolder) {
                C210220178d holder = (C210220178d) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                holder.g = null;
                CompositeDisposable compositeDisposable = holder.h;
                if (compositeDisposable != null) {
                    compositeDisposable.dispose();
                }
                holder.h = null;
                ((PkTagsContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.zz5)).c = 0;
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C210232178p c210232178p) throws JSONException {
                C210220178d holder = (C210220178d) viewHolder;
                C210232178p item = c210232178p;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(item, "item");
                holder.i2(item.LJFF, item.LJI, item.LIZ, item.LIZIZ, item.LIZJ, item.LIZLLL, item.LJ, item);
                AnonymousClass1792 anonymousClass17922 = this.b;
                if (anonymousClass17922 != null) {
                    anonymousClass17922.LIZIZ();
                }
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d0a, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C210220178d(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.c, this.d);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC20867616eV, "listener");
                this.b = anonymousClass1792;
                this.c = interfaceC20867616eV;
                this.d = abstractC210237178u;
            }
        });
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.recycler_view);
        if (recyclerView != null) {
            C849740XEz c849740XEz4 = this.a;
            if (c849740XEz4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c849740XEz4 = null;
            }
            recyclerView.setAdapter(c849740XEz4);
            recyclerView.setLayoutManager(new SSLinearLayoutManager(getContext(), 1));
            recyclerView.setItemAnimator(null);
            recyclerView.addOnScrollListener(new ASListenerS31S0100000_43(this, 4));
        }
        C849740XEz c849740XEz5 = new C849740XEz();
        this.b = c849740XEz5;
        c849740XEz5.LLLLJI(AnonymousClass1796.class, new C0XF0<AnonymousClass1796, C179S>() { // from class: X.179R
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d1f, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C179S(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, AnonymousClass1796 anonymousClass1796) {
                C179S p0 = (C179S) viewHolder;
                AnonymousClass1796 p1 = anonymousClass1796;
                Intrinsics.checkNotNullParameter(p0, "p0");
                Intrinsics.checkNotNullParameter(p1, "p1");
                p0.getClass();
                p0.a = p1;
                TextView textView = p0.b;
                if (textView != null) {
                    textView.setText(p1.LIZ);
                }
                AnonymousClass1796 anonymousClass17962 = p0.a;
                if (anonymousClass17962 != null && anonymousClass17962.LIZIZ == 0) {
                    TextView textView2 = p0.b;
                    if (textView2 != null) {
                        textView2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086ffd));
                    }
                    TextView textView3 = p0.b;
                    if (textView3 != null) {
                        textView3.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0603d9));
                    }
                }
                TextView textView4 = p0.b;
                if (textView4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS55S0200000_43(p0, p1, 10));
                }
            }
        });
        ArrayList arrayList = new ArrayList();
        AnonymousClass1796 anonymousClass1796 = new AnonymousClass1796();
        anonymousClass1796.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f11aa92);
        anonymousClass1796.LIZIZ = 0;
        anonymousClass1796.LIZJ = this;
        arrayList.add(anonymousClass1796);
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        anonymousClass1701.getClass();
        if (((Boolean) AnonymousClass1701.LJIJJ.getValue(anonymousClass1701, AnonymousClass1701.LIZIZ[18])).booleanValue()) {
            AnonymousClass1796 anonymousClass17962 = new AnonymousClass1796();
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(anonymousClass1701.LIZ())) {
                strLJJIII = anonymousClass1701.LIZ();
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11aa91);
            }
            anonymousClass17962.LIZ = strLJJIII;
            anonymousClass17962.LIZIZ = 5;
            anonymousClass17962.LIZJ = this;
            arrayList.add(anonymousClass17962);
        }
        AnonymousClass1796 anonymousClass17963 = new AnonymousClass1796();
        anonymousClass17963.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119c68);
        anonymousClass17963.LIZIZ = 1;
        anonymousClass17963.LIZJ = this;
        arrayList.add(anonymousClass17963);
        AnonymousClass1796 anonymousClass17964 = new AnonymousClass1796();
        anonymousClass17964.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119c69);
        anonymousClass17964.LIZIZ = 3;
        anonymousClass17964.LIZJ = this;
        arrayList.add(anonymousClass17964);
        AnonymousClass1796 anonymousClass17965 = new AnonymousClass1796();
        anonymousClass17965.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f118f20);
        anonymousClass17965.LIZIZ = 4;
        anonymousClass17965.LIZJ = this;
        arrayList.add(anonymousClass17965);
        AnonymousClass1796 anonymousClass17966 = new AnonymousClass1796();
        anonymousClass17966.LIZ = C1621630sBy.LJJIII(R.string.__res_0x7f119c67);
        anonymousClass17966.LIZIZ = 2;
        anonymousClass17966.LIZJ = this;
        arrayList.add(anonymousClass17966);
        C849740XEz c849740XEz6 = this.b;
        if (c849740XEz6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabAdapter");
            c849740XEz6 = null;
        }
        c849740XEz6.setItems(arrayList);
        getView();
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vq0);
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new SSLinearLayoutManager(getContext(), 0));
        }
        getView();
        RecyclerView recyclerView3 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vq0);
        if (recyclerView3 != null) {
            C849740XEz c849740XEz7 = this.b;
            if (c849740XEz7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTabAdapter");
                c849740XEz7 = null;
            }
            recyclerView3.setAdapter(c849740XEz7);
        }
        getView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vq0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        C849740XEz c849740XEz8 = this.b;
        if (c849740XEz8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTabAdapter");
        } else {
            c849740XEz = c849740XEz8;
        }
        c849740XEz.notifyDataSetChanged();
        if (z) {
            this.e.LIZJ();
            if (this.f) {
                AbstractC210237178u abstractC210237178u2 = this.f6106m;
                if (abstractC210237178u2 != null) {
                    abstractC210237178u2.LJIIJ(0, true);
                }
                this.f = false;
            }
            setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractPkRecordView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new AnonymousClass1792();
        this.f = true;
        QmiHandler.setName2(new TransmitHandler(), "InteractPkRecordView_<init>_mHandler");
        this.i = "";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bc6, this, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dd  */
    @Override // X.InterfaceC210254179l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "title"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.178u r0 = r6.f6106m
            r5 = 0
            if (r0 == 0) goto L11
            int r0 = r0.LJI()
            if (r0 != r7) goto L11
            return
        L11:
            X.178u r0 = r6.f6106m
            if (r0 == 0) goto L18
            r0.LJIILIIL(r7)
        L18:
            X.0XEz r0 = r6.a
            java.lang.String r1 = "mAdapter"
            r4 = 0
            if (r0 != 0) goto L23
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r4
        L23:
            java.util.List<?> r0 = r0.a
            if (r0 == 0) goto L2a
            r0.clear()
        L2a:
            X.0XEz r0 = r6.a
            if (r0 != 0) goto L32
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r4
        L32:
            r0.notifyDataSetChanged()
            android.view.View r0 = r6.c
            if (r0 != 0) goto L3f
            java.lang.String r0 = "mPreloadProgressIcon"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = r4
        L3f:
            r0.setVisibility(r5)
            X.0XEz r0 = r6.a
            if (r0 != 0) goto L4a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r1)
            r0 = r4
        L4a:
            java.util.List<?> r0 = r0.a
            r0.clear()
            r6.getView()
            r0 = r6
            r3 = 2131398262(0x7f0a8e76, float:1.8417316E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r3)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto L89
            int r2 = r0.getChildCount()
            if (r2 < 0) goto L8b
        L64:
            r6.getView()
            r0 = r6
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r0, r3)
            android.view.ViewGroup r0 = (android.view.ViewGroup) r0
            if (r0 == 0) goto L84
            android.view.View r1 = r0.getChildAt(r5)
            if (r1 == 0) goto L84
            r1.setBackground(r4)
            android.widget.TextView r1 = (android.widget.TextView) r1
            java.lang.String r0 = "#80161823"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r1.setTextColor(r0)
        L84:
            if (r5 == r2) goto L8b
            int r5 = r5 + 1
            goto L64
        L89:
            r2 = 0
            goto L64
        L8b:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            int r0 = r7 + 1
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "options_click"
            r2.put(r0, r1)
            java.lang.String r0 = "tab_name"
            r2.put(r0, r8)
            X.0fsz r4 = new X.0fsz
            r4.<init>()
            X.0ft9 r1 = new X.0ft9
            java.util.Map<java.lang.String, java.lang.String> r0 = r4.LIZ
            r1.<init>(r0)
            r1.LIZIZ(r2)
            X.16pX r2 = new X.16pX
            r2.<init>()
            com.bytedance.android.livesdk.revenue.log.LogCommon r0 = com.bytedance.android.livesdk.revenue.log.LogCommon.ROOM
            r2.LIZIZ(r0)
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.util.List<java.lang.Object> r0 = r2.LIZ
            java.util.ArrayList r1 = (java.util.ArrayList) r1
            r1.addAll(r0)
            com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope$Companion r2 = com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope.Companion
            java.lang.Class<X.16eR> r1 = X.InterfaceC20867216eR.class
            com.bytedance.android.scope.ScopeManager r0 = com.bytedance.android.scope.ScopeManager.LIZ
            r0.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r1)
            if (r3 == 0) goto Ldd
            X.16eR r3 = (X.InterfaceC20867216eR) r3
            java.util.Map<java.lang.String, java.lang.String> r2 = r4.LIZ
            java.util.List<java.lang.Object> r1 = r4.LIZIZ
            java.lang.String r0 = "livesdk_all_pk_records_choice_panel_click"
            r3.LLIZLLLIL(r0, r1, r2)
            return
        Ldd:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkRecordView.LJIILL(int, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x030a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(com.bytedance.android.livesdk.link.model.IBattleRecordsResponse r15, int r16) {
        /*
            Method dump skipped, instructions count: 798
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.pk.dialog.fragment.InteractPkRecordView.D1(com.bytedance.android.livesdk.link.model.IBattleRecordsResponse, int):void");
    }
}
