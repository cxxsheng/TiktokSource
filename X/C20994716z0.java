package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.live.revlink.impl.LynxCentralManager;
import com.bytedance.android.live.revlink.impl.pk.ui.MultiOptFrameLayout;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.live.revlink.link.core.RevLinkCoreAudienceScope;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAudienceScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.subjects.PublishSubject;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16z0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20994716z0 extends LiveWidget {
    public final C20870216ev a;
    public final RevLinkInfraAudienceScope b;
    public final LinkScope c;
    public final InterfaceC1487320ohL d;
    public final InterfaceC20888916hw e;
    public final InterfaceC20896516jA f;
    public final InterfaceC20897816jN g;
    public C20995016z3 h;
    public C20995416z7 i;
    public C20994916z2 j;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3c78;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void Ig() {
        C20974816vn c20974816vn;
        PublishSubject<Unit> publishSubjectB30;
        C20995016z3 c20995016z3 = this.h;
        if (c20995016z3 != null && (c20974816vn = c20995016z3.LJIILJJIL) != null && (publishSubjectB30 = c20974816vn.b30()) != null) {
            publishSubjectB30.onNext(Unit.INSTANCE);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        C20974816vn c20974816vn;
        C20974616vl c20974616vlLIZ;
        super.onPause();
        C20995016z3 c20995016z3 = this.h;
        if (c20995016z3 != null && (c20974816vn = c20995016z3.LJIILJJIL) != null && (c20974616vlLIZ = c20974816vn.LIZ()) != null) {
            c20974616vlLIZ.LJFF();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        C20974816vn c20974816vn;
        C20974616vl c20974616vlLIZ;
        super.onResume();
        C20995016z3 c20995016z3 = this.h;
        if (c20995016z3 != null && (c20974816vn = c20995016z3.LJIILJJIL) != null && (c20974616vlLIZ = c20974816vn.LIZ()) != null) {
            c20974616vlLIZ.LJIIIIZZ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJLJLI;
        try {
            super.onDestroy();
            C20995016z3 c20995016z3 = this.h;
            if (c20995016z3 != null) {
                RevLinkCoreAudienceScope revLinkCoreAudienceScope = c20995016z3.LJIILL;
                if (revLinkCoreAudienceScope != null) {
                    C20981016wn.LIZIZ(revLinkCoreAudienceScope);
                }
                C20974816vn c20974816vn = c20995016z3.LJIILJJIL;
                if (c20974816vn != null && (anchorLinkUserCenterV2LJJLJLI = c20974816vn.LJJLJLI()) != null) {
                    anchorLinkUserCenterV2LJJLJLI.clear(false);
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.im.mul1.w.rev29", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RevLinkAudienceWidget onDestroy crash with ");
            sb.append(ExceptionsKt__ExceptionsKt.stackTraceToString(th));
            C21223317um.LIZJ(4, "xuzr_crash", StringBuilderCache.release(sb), null);
        }
        C20995416z7 c20995416z7 = this.i;
        if (c20995416z7 != null) {
            C20995316z6 c20995316z6 = c20995416z7.LJFF;
            c20995316z6.LJI = null;
            c20995316z6.LJII = null;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c20995316z6.LIZ);
        }
        C20994916z2 c20994916z2 = this.j;
        if (c20994916z2 != null) {
            c20994916z2.LIZ();
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        MultiOptFrameLayout multiOptFrameLayout;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        IRoom iRoom;
        Object objCreateFailure;
        C20939316q4 c20939316q4X1;
        super.onCreate();
        View view = this.contentView;
        if (view != null && (multiOptFrameLayout = (MultiOptFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.roe)) != null) {
            AnonymousClass1702 anonymousClass1702 = AnonymousClass1702.LIZ;
            anonymousClass1702.getClass();
            multiOptFrameLayout.setHasFixSize(((Boolean) AnonymousClass1702.LJFF.getValue(anonymousClass1702, AnonymousClass1702.LIZIZ[3])).booleanValue());
            View view2 = this.contentView;
            if (view2 != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.v68)) != null) {
                LynxCentralManager lynxCentralManager = new LynxCentralManager(multiOptFrameLayout, (C17AI) C1486800ogV.LIZ(C17AI.class));
                C21120917eG c21120917eG = new C21120917eG(this);
                View view3 = this.contentView;
                if (view3 != null && (frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.v6__res_0x7f0a9109)) != null) {
                    Context context = this.context;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    C20994916z2 c20994916z2 = new C20994916z2(context, frameLayout2);
                    this.j = c20994916z2;
                    IRoom value = this.d.getRoomContext().getRoom().getValue();
                    if (value instanceof IRoom) {
                        iRoom = value;
                    } else {
                        iRoom = null;
                    }
                    enableSubWidgetManager();
                    Context context2 = this.context;
                    Intrinsics.checkNotNullExpressionValue(context2, "context");
                    DataCenter dataCenter = this.dataCenter;
                    Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                    WidgetManager subWidgetManager = this.subWidgetManager;
                    Intrinsics.checkNotNullExpressionValue(subWidgetManager, "subWidgetManager");
                    View contentView = this.contentView;
                    Intrinsics.checkNotNullExpressionValue(contentView, "contentView");
                    C20995416z7 c20995416z7 = new C20995416z7(context2, iRoom, dataCenter, frameLayout, c20994916z2, subWidgetManager, contentView, multiOptFrameLayout);
                    this.i = c20995416z7;
                    C20870216ev c20870216ev = this.a;
                    RevLinkInfraAudienceScope revLinkInfraAudienceScope = this.b;
                    LinkScope linkScope = this.c;
                    InterfaceC1487320ohL interfaceC1487320ohL = this.d;
                    InterfaceC20888916hw interfaceC20888916hw = this.e;
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1641590siA interfaceC1641590siA = (InterfaceC1641590siA) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1641590siA.class);
                    InterfaceC1936107bQ interfaceC1936107bQLIZ = C15979067i.LIZ();
                    Intrinsics.checkNotNull(interfaceC1936107bQLIZ);
                    InterfaceC1628390sMs interfaceC1628390sMs = (InterfaceC1628390sMs) C1486680ogJ.LIZIZ(interfaceC1936107bQLIZ, InterfaceC1628390sMs.class);
                    InterfaceC20896516jA interfaceC20896516jA = this.f;
                    InterfaceC20897816jN interfaceC20897816jN = this.g;
                    String strLIZJ = C20986716xi.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    C20995016z3 c20995016z3 = new C20995016z3(c20870216ev, revLinkInfraAudienceScope, linkScope, interfaceC1487320ohL, lynxCentralManager, interfaceC20888916hw, interfaceC1641590siA, interfaceC1628390sMs, interfaceC20896516jA, interfaceC20897816jN, strLIZJ, c21120917eG, c20995416z7, c20994916z2);
                    this.h = c20995016z3;
                    try {
                        objCreateFailure = c20995016z3.LIZ(c20995016z3.LIZ);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.rev.widgetservice.RevLinkAudienceFacade", "att", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1873isSuccessimpl(objCreateFailure)) {
                        C20974816vn context3 = (C20974816vn) objCreateFailure;
                        c20995016z3.LJIILJJIL = context3;
                        RevLinkInfraAudienceScope infraScope = c20995016z3.LIZIZ;
                        Intrinsics.checkNotNullParameter(context3, "context");
                        Intrinsics.checkNotNullParameter(infraScope, "infraScope");
                        RevLinkCoreAudienceScope.__ScopeImpl __scopeimpl = new RevLinkCoreAudienceScope.__ScopeImpl(infraScope);
                        __scopeimpl.setContext(context3);
                        __scopeimpl.__buildScope();
                        c20995016z3.LJIILL = __scopeimpl;
                        C21234017wV.LIZ(__scopeimpl);
                    }
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl != null) {
                        LinkScope linkScope2 = c20995016z3.LIZJ;
                        ScopeManager.LIZ.getClass();
                        InterfaceC20901816k1 interfaceC20901816k1 = (InterfaceC20901816k1) ((C07VH) ScopeManager.LJFF(linkScope2, InterfaceC20901816k1.class));
                        if (interfaceC20901816k1 != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
                            c20939316q4X1.LJJJJIZL("rev_link_audience_context_build_crash", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("throwable", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl))));
                        }
                    }
                }
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onConfigurationChanged(Configuration configuration) {
        C0QFA c0qfaLIZ;
        C20974616vl c20974616vlLIZ;
        super.onConfigurationChanged(configuration);
        C20995016z3 c20995016z3 = this.h;
        if (c20995016z3 != null) {
            if (configuration != null) {
                c0qfaLIZ = C21032317Cc.LIZ(configuration);
            } else {
                c0qfaLIZ = null;
            }
            C20974816vn c20974816vn = c20995016z3.LJIILJJIL;
            if (c20974816vn != null && (c20974616vlLIZ = c20974816vn.LIZ()) != null) {
                c20974616vlLIZ.LJII(c0qfaLIZ);
            }
        }
    }

    public final void onSei(String str) {
        NextLiveData<RevSeiFrame> nextLiveDataKJ0;
        C20995016z3 c20995016z3 = this.h;
        if (c20995016z3 != null) {
            Lazy<RevSeiFrame> lazy = RevSeiFrame.LJJIIJ;
            RevSeiFrame revSeiFrameLIZ = C284150AyA.LIZ(str, false, 4);
            C20974816vn c20974816vn = c20995016z3.LJIILJJIL;
            if (c20974816vn != null && (nextLiveDataKJ0 = c20974816vn.KJ0()) != null) {
                nextLiveDataKJ0.setValue(revSeiFrameLIZ);
            }
        }
    }

    public C20994716z0(C20870216ev launchParam, RevLinkInfraAudienceScope infraScope, LinkScope linkScope, InterfaceC1487320ohL revRoomService, InterfaceC20888916hw roomDataCenterService, InterfaceC20896516jA interfaceC20896516jA, InterfaceC20897816jN interfaceC20897816jN) {
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        Intrinsics.checkNotNullParameter(infraScope, "infraScope");
        Intrinsics.checkNotNullParameter(linkScope, "linkScope");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(roomDataCenterService, "roomDataCenterService");
        this.a = launchParam;
        this.b = infraScope;
        this.c = linkScope;
        this.d = revRoomService;
        this.e = roomDataCenterService;
        this.f = interfaceC20896516jA;
        this.g = interfaceC20897816jN;
    }
}
