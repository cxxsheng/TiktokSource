package X;

import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11s2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19677511s2 implements C12BW {
    public static final int h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
    public final /* synthetic */ C0X5B a;
    public final Context b;
    public final TabLayout c;
    public final View d;
    public final View e;
    public final View f;
    public C19677911s6 g;

    @Override // X.C12BW
    public final void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.a.autoDispose(disposable);
    }

    public C19677511s2(TabLayout tabLayout, Context context) {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C0X5B();
        this.b = context;
        this.c = tabLayout;
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d13dc, null);
        this.d = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jv8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jv9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
        C19617511iM c19617511iM = (C19617511iM) (c1627510sLSLJFF instanceof C19617511iM ? c1627510sLSLJFF : null);
        if (c19617511iM != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c19617511iM.p.LIZ(c19617511iM, C19617511iM.u[2])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 222), 53), new AConsumerS126S0100000_39((Function1) AFLambdaS383S0000000_25.get$arr$(19), 53))) != null) {
            autoDispose(disposableSubscribe);
        }
        GameCPLogger.LIZJ("GameBackToTopPopupWindow", "ppw init");
    }
}
