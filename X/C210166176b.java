package X;

import Y.AActionS602S0100000_43;
import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.live.datacontext.ConstantKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.176b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210166176b extends C1627510sLS implements InterfaceC20877816g9 {
    public static final C20877716g8 s;

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f4389t;
    public C177H b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01ws
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LinkRevPanelDataContext_mainHandler_delegate$lambda$0");
            return transmitHandler;
        }
    });
    public final CompositeDisposable d;
    public final Deque<View> e;
    public final C210189176y f;
    public int g;
    public final Lazy h;
    public final Lazy i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f4390m;
    public final C951570alE n;
    public final C951570alE o;
    public final C951570alE p;
    public C176Q q;
    public Map<String, String> r;

    public final InterfaceC1616790s4A<Pair<String, C210175176k>> al1() {
        return (InterfaceC1616790s4A) this.f4390m.LIZ(this, f4389t[3]);
    }

    public final InterfaceC1702406ep<C210174176j> bl1() {
        return (InterfaceC1702406ep) this.l.LIZ(this, f4389t[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C210166176b.class, "isOftenLinkList", "isOftenLinkList()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C210166176b.class, "recImplId", "getRecImplId()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C210166176b.class, "loader", "getLoader()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C210166176b.class, "loadCompleteEvent", "getLoadCompleteEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C210166176b.class, "loadFailEvent", "getLoadFailEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C210166176b.class, "loadCompleteRankEvent", "getLoadCompleteRankEvent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C210166176b.class, "loadFailRankEvent", "getLoadFailRankEvent()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl7);
        f4389t = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7};
        s = new C20877716g8();
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.176y] */
    public C210166176b() {
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.d = compositeDisposable;
        this.e = new LinkedList();
        this.f = new AsyncLayoutInflater.OnInflateFinishedListener() { // from class: X.176y
            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final /* synthetic */ void onCancel(int i) {
                AsyncLayoutInflater.OnInflateFinishedListener.CC.$default$onCancel(this, i);
            }

            @Override // androidx.asynclayoutinflater.view.AsyncLayoutInflater.OnInflateFinishedListener
            public final void onInflateFinished(View view, int i, ViewGroup viewGroup) {
                C210166176b c210166176b = this.LIZ;
                Intrinsics.checkNotNullParameter(view, "view");
                ((LinkedList) c210166176b.e).add(view);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("async done for ");
                sb.append(((LinkedList) c210166176b.e).size());
                C21223317um.LIZJ(4, "LinkRevPanelDataContext", StringBuilderCache.release(sb), null);
            }
        };
        RxUtilKt.LIZIZ(Yk1().subscribe(new AActionS602S0100000_43(this, 58)), compositeDisposable);
        this.h = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(380));
        this.i = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(381));
        this.j = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));
        this.k = C1606420rnR.LIZ(this, "", AFLambdaS390S0000000_32.get$arr$(332));
        this.l = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.f4390m = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.n = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.o = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
        this.p = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.177H, java.lang.Runnable] */
    public final void Zk1(Context context) {
        if (context == null) {
            return;
        }
        s.getClass();
        AnonymousClass1701 anonymousClass1701 = AnonymousClass1701.LIZ;
        final int asyncItemCount = anonymousClass1701.LJII().getAsyncItemCount();
        final int size = ((LinkedList) this.e).size();
        if (asyncItemCount > 0 && size < asyncItemCount) {
            final AsyncLayoutInflater asyncLayoutInflater = new AsyncLayoutInflater(context);
            if (this.b != null) {
                Handler handler = (Handler) this.c.getValue();
                C177H c177h = this.b;
                Intrinsics.checkNotNull(c177h);
                QmiHandler.removeCallbacks2(handler, c177h);
            }
            long asyncDelayTime = anonymousClass1701.LJII().getAsyncDelayTime();
            if (asyncDelayTime > 0) {
                ?? r1 = new Runnable() { // from class: X.177H
                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException {
                        int i = asyncItemCount;
                        int i2 = size;
                        AsyncLayoutInflater asyncLayoutInflater2 = asyncLayoutInflater;
                        C210166176b c210166176b = this;
                        int i3 = i - i2;
                        for (int i4 = 0; i4 < i3; i4++) {
                            asyncLayoutInflater2.LIZ(R.layout.__res_0x7f0d3cc2, null, c210166176b.f);
                        }
                    }
                };
                ((Handler) this.c.getValue()).postDelayed(r1, asyncDelayTime);
                this.b = r1;
            } else {
                int i = asyncItemCount - size;
                for (int i2 = 0; i2 < i; i2++) {
                    asyncLayoutInflater.LIZ(R.layout.__res_0x7f0d3cc2, null, this.f);
                }
            }
        }
    }
}
