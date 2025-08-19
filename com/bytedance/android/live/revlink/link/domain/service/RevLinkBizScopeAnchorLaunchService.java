package com.bytedance.android.live.revlink.link.domain.service;

import X.C07VH;
import X.C20864816e3;
import X.C20974716vm;
import X.C20981016wn;
import X.C21223317um;
import X.C21234017wV;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.revlink.link.biz.RevLinkBizAnchorMultiScope;
import com.bytedance.android.live.revlink.link.biz.RevLinkBizAnchorPKScope;
import com.bytedance.android.live.revlink.link.domain.RevLinkDomainAnchorScope;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RevLinkBizScopeAnchorLaunchService implements C07VH {
    public final C20974716vm a;
    public final RevLinkDomainAnchorScope b;
    public final CompositeDisposable c;
    public RevLinkBizAnchorPKScope d;
    public RevLinkBizAnchorMultiScope e;

    @Override // X.C07VH
    public final void onStop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop ");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
        C21223317um.LIZJ(4, "RevLinkBizScopeAnchorLaunchService", StringBuilderCache.release(sb), null);
        LIZ();
        this.c.clear();
    }

    public final void LIZ() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("end biz scope with pkBizScope=");
        sb.append(this.d);
        sb.append(" isEntered=");
        RevLinkBizAnchorPKScope revLinkBizAnchorPKScope = this.d;
        if (revLinkBizAnchorPKScope != null) {
            boolValueOf = Boolean.valueOf(C21234017wV.LIZIZ(revLinkBizAnchorPKScope));
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" multiBizScope=");
        sb.append(this.e);
        sb.append(" isEntered=");
        RevLinkBizAnchorMultiScope revLinkBizAnchorMultiScope = this.e;
        if (revLinkBizAnchorMultiScope != null) {
            boolValueOf2 = Boolean.valueOf(C21234017wV.LIZIZ(revLinkBizAnchorMultiScope));
        } else {
            boolValueOf2 = null;
        }
        sb.append(boolValueOf2);
        sb.append("  ");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
        C21223317um.LIZJ(4, "RevLinkBizScopeAnchorLaunchService", StringBuilderCache.release(sb), null);
        RevLinkBizAnchorPKScope revLinkBizAnchorPKScope2 = this.d;
        if (revLinkBizAnchorPKScope2 != null) {
            C20981016wn.LIZIZ(revLinkBizAnchorPKScope2);
        }
        RevLinkBizAnchorMultiScope revLinkBizAnchorMultiScope2 = this.e;
        if (revLinkBizAnchorMultiScope2 != null) {
            C20981016wn.LIZIZ(revLinkBizAnchorMultiScope2);
        }
        this.d = null;
        this.e = null;
    }

    @Override // X.C07VH
    public final void onStart() {
        DisposableKt.bind(this.a.m5().subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 54)), this.c);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart ");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
        C21223317um.LIZJ(4, "RevLinkBizScopeAnchorLaunchService", StringBuilderCache.release(sb), null);
    }

    /* renamed from: com.bytedance.android.live.revlink.link.domain.service.RevLinkBizScopeAnchorLaunchService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, RevLinkBizScopeAnchorLaunchService.class, "handleBizEnd", "handleBizEnd(Ljava/lang/Integer;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke2(num);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Integer num) {
            RevLinkBizScopeAnchorLaunchService revLinkBizScopeAnchorLaunchService = (RevLinkBizScopeAnchorLaunchService) this.receiver;
            revLinkBizScopeAnchorLaunchService.getClass();
            if (num != null) {
                num.intValue();
                if (C20864816e3.LIZ()) {
                    num.intValue();
                    return;
                }
                int iIntValue = num.intValue();
                if (iIntValue != 1) {
                    if (iIntValue != 7) {
                        return;
                    }
                    RevLinkBizAnchorMultiScope revLinkBizAnchorMultiScope = revLinkBizScopeAnchorLaunchService.e;
                    if (revLinkBizAnchorMultiScope != null) {
                        C20981016wn.LIZIZ(revLinkBizAnchorMultiScope);
                    }
                    revLinkBizScopeAnchorLaunchService.e = null;
                    return;
                }
                RevLinkBizAnchorPKScope revLinkBizAnchorPKScope = revLinkBizScopeAnchorLaunchService.d;
                if (revLinkBizAnchorPKScope != null) {
                    C20981016wn.LIZIZ(revLinkBizAnchorPKScope);
                }
                revLinkBizScopeAnchorLaunchService.d = null;
            }
        }
    }

    public final void LIZIZ(String str) {
        if (C20864816e3.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refreshBizScope with source: ");
            sb.append(str);
            sb.append("  ");
            sb.append(hashCode());
            sb.append(' ');
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
            C21223317um.LIZJ(4, "RevLinkBizScopeAnchorLaunchService", StringBuilderCache.release(sb), null);
            if (this.e == null) {
                RevLinkDomainAnchorScope domainAnchorScope = this.b;
                Intrinsics.checkNotNullParameter(domainAnchorScope, "domainAnchorScope");
                RevLinkBizAnchorMultiScope.__ScopeImpl __scopeimpl = new RevLinkBizAnchorMultiScope.__ScopeImpl(domainAnchorScope);
                __scopeimpl.__buildScope();
                this.e = __scopeimpl;
                C21234017wV.LIZ(__scopeimpl);
                return;
            }
            return;
        }
        int scene = this.a.getScene();
        RevLinkBizAnchorPKScope revLinkBizAnchorPKScope = this.d;
        if (revLinkBizAnchorPKScope != null) {
            C20981016wn.LIZIZ(revLinkBizAnchorPKScope);
        }
        RevLinkBizAnchorMultiScope revLinkBizAnchorMultiScope = this.e;
        if (revLinkBizAnchorMultiScope != null) {
            C20981016wn.LIZIZ(revLinkBizAnchorMultiScope);
        }
        this.d = null;
        this.e = null;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("refreshBizScope with context scene: ");
        sb2.append(scene);
        sb2.append(" with source: ");
        sb2.append(str);
        sb2.append("  ");
        sb2.append(hashCode());
        sb2.append(' ');
        sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
        C21223317um.LIZJ(4, "RevLinkBizScopeAnchorLaunchService", StringBuilderCache.release(sb2), null);
        if (scene == 1) {
            RevLinkDomainAnchorScope domainAnchorScope2 = this.b;
            Intrinsics.checkNotNullParameter(domainAnchorScope2, "domainAnchorScope");
            RevLinkBizAnchorPKScope.__ScopeImpl __scopeimpl2 = new RevLinkBizAnchorPKScope.__ScopeImpl(domainAnchorScope2);
            __scopeimpl2.__buildScope();
            this.d = __scopeimpl2;
            C21234017wV.LIZ(__scopeimpl2);
            return;
        }
        RevLinkDomainAnchorScope domainAnchorScope3 = this.b;
        Intrinsics.checkNotNullParameter(domainAnchorScope3, "domainAnchorScope");
        RevLinkBizAnchorMultiScope.__ScopeImpl __scopeimpl3 = new RevLinkBizAnchorMultiScope.__ScopeImpl(domainAnchorScope3);
        __scopeimpl3.__buildScope();
        this.e = __scopeimpl3;
        C21234017wV.LIZ(__scopeimpl3);
    }

    public RevLinkBizScopeAnchorLaunchService(C20974716vm context, RevLinkDomainAnchorScope domainAnchorScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(domainAnchorScope, "domainAnchorScope");
        this.a = context;
        this.b = domainAnchorScope;
        this.c = new CompositeDisposable();
    }
}
