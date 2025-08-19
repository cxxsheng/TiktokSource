package com.bytedance.android.live.revlink.link.domain.service;

import X.C07VH;
import X.C20864816e3;
import X.C20974816vn;
import X.C20981016wn;
import X.C21223317um;
import X.C21234017wV;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.revlink.link.biz.RevLinkBizAudienceMultiScope;
import com.bytedance.android.live.revlink.link.biz.RevLinkBizAudiencePKScope;
import com.bytedance.android.live.revlink.link.domain.RevLinkDomainAudienceScope;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RevLinkBizScopeAudienceLaunchService implements C07VH {
    public final C20974816vn a;
    public final RevLinkDomainAudienceScope b;
    public final CompositeDisposable c;
    public RevLinkBizAudiencePKScope d;
    public RevLinkBizAudienceMultiScope e;

    @Override // X.C07VH
    public final void onStart() {
        DisposableKt.bind(this.a.m5().subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass1(this), 55)), this.c);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart ");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
        C21223317um.LIZJ(4, "RevLinkBizScopeAnchorLaunchService", StringBuilderCache.release(sb), null);
    }

    @Override // X.C07VH
    public final void onStop() {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop ");
        sb.append(hashCode());
        sb.append(' ');
        sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
        C21223317um.LIZJ(4, "RevLinkBizScopeAnchorLaunchService", StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("end biz scope with pkBizScope=");
        sb2.append(this.d);
        sb2.append(" isEntered=");
        RevLinkBizAudiencePKScope revLinkBizAudiencePKScope = this.d;
        if (revLinkBizAudiencePKScope != null) {
            boolValueOf = Boolean.valueOf(C21234017wV.LIZIZ(revLinkBizAudiencePKScope));
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        sb2.append(" multiBizScope=");
        sb2.append(this.e);
        sb2.append(" isEntered=");
        RevLinkBizAudienceMultiScope revLinkBizAudienceMultiScope = this.e;
        if (revLinkBizAudienceMultiScope != null) {
            boolValueOf2 = Boolean.valueOf(C21234017wV.LIZIZ(revLinkBizAudienceMultiScope));
        } else {
            boolValueOf2 = null;
        }
        sb2.append(boolValueOf2);
        sb2.append("  ");
        sb2.append(hashCode());
        sb2.append(' ');
        sb2.append(ExceptionsKt__ExceptionsKt.stackTraceToString(new Error()));
        C21223317um.LIZJ(4, "RevLinkBizScopeAnchorLaunchService", StringBuilderCache.release(sb2), null);
        RevLinkBizAudiencePKScope revLinkBizAudiencePKScope2 = this.d;
        if (revLinkBizAudiencePKScope2 != null) {
            C20981016wn.LIZIZ(revLinkBizAudiencePKScope2);
        }
        RevLinkBizAudienceMultiScope revLinkBizAudienceMultiScope2 = this.e;
        if (revLinkBizAudienceMultiScope2 != null) {
            C20981016wn.LIZIZ(revLinkBizAudienceMultiScope2);
        }
        this.d = null;
        this.e = null;
        this.c.clear();
    }

    /* renamed from: com.bytedance.android.live.revlink.link.domain.service.RevLinkBizScopeAudienceLaunchService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, RevLinkBizScopeAudienceLaunchService.class, "handleBizEnd", "handleBizEnd(Ljava/lang/Integer;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke2(num);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Integer num) {
            RevLinkBizScopeAudienceLaunchService revLinkBizScopeAudienceLaunchService = (RevLinkBizScopeAudienceLaunchService) this.receiver;
            revLinkBizScopeAudienceLaunchService.getClass();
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
                    RevLinkBizAudienceMultiScope revLinkBizAudienceMultiScope = revLinkBizScopeAudienceLaunchService.e;
                    if (revLinkBizAudienceMultiScope != null) {
                        C20981016wn.LIZIZ(revLinkBizAudienceMultiScope);
                    }
                    revLinkBizScopeAudienceLaunchService.e = null;
                    return;
                }
                RevLinkBizAudiencePKScope revLinkBizAudiencePKScope = revLinkBizScopeAudienceLaunchService.d;
                if (revLinkBizAudiencePKScope != null) {
                    C20981016wn.LIZIZ(revLinkBizAudiencePKScope);
                }
                revLinkBizScopeAudienceLaunchService.d = null;
            }
        }
    }

    public final void LIZ(String str) {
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
                RevLinkDomainAudienceScope domainAudienceScope = this.b;
                Intrinsics.checkNotNullParameter(domainAudienceScope, "domainAudienceScope");
                RevLinkBizAudienceMultiScope.__ScopeImpl __scopeimpl = new RevLinkBizAudienceMultiScope.__ScopeImpl(domainAudienceScope);
                __scopeimpl.__buildScope();
                this.e = __scopeimpl;
                C21234017wV.LIZ(__scopeimpl);
                return;
            }
            return;
        }
        int scene = this.a.getScene();
        RevLinkBizAudiencePKScope revLinkBizAudiencePKScope = this.d;
        if (revLinkBizAudiencePKScope != null) {
            C20981016wn.LIZIZ(revLinkBizAudiencePKScope);
        }
        RevLinkBizAudienceMultiScope revLinkBizAudienceMultiScope = this.e;
        if (revLinkBizAudienceMultiScope != null) {
            C20981016wn.LIZIZ(revLinkBizAudienceMultiScope);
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
            RevLinkDomainAudienceScope domainAudienceScope2 = this.b;
            Intrinsics.checkNotNullParameter(domainAudienceScope2, "domainAudienceScope");
            RevLinkBizAudiencePKScope.__ScopeImpl __scopeimpl2 = new RevLinkBizAudiencePKScope.__ScopeImpl(domainAudienceScope2);
            __scopeimpl2.__buildScope();
            this.d = __scopeimpl2;
            C21234017wV.LIZ(__scopeimpl2);
            return;
        }
        RevLinkDomainAudienceScope domainAudienceScope3 = this.b;
        Intrinsics.checkNotNullParameter(domainAudienceScope3, "domainAudienceScope");
        RevLinkBizAudienceMultiScope.__ScopeImpl __scopeimpl3 = new RevLinkBizAudienceMultiScope.__ScopeImpl(domainAudienceScope3);
        __scopeimpl3.__buildScope();
        this.e = __scopeimpl3;
        C21234017wV.LIZ(__scopeimpl3);
    }

    public RevLinkBizScopeAudienceLaunchService(C20974816vn context, RevLinkDomainAudienceScope domainAudienceScope) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(domainAudienceScope, "domainAudienceScope");
        this.a = context;
        this.b = domainAudienceScope;
        this.c = new CompositeDisposable();
    }
}
