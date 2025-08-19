package X;

import Y.AObserverS251S0100000_21;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.api.SearchCommodityAggregateResponse;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z8S, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z8S extends C0OBJ implements C0Z8M {
    public C1182040gkx a;
    public FrameLayout b;
    public ImageView c;
    public ECSearchParam d;
    public C1196090h7c e;
    public Function0<Unit> f;
    public boolean g;
    public int h;
    public BulletCardView i;
    public final String j;
    public final C0Z8U k;

    @Override // X.C0Z8M
    public final String Wb() {
        return "goods";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        C0Z8G c0z8g = C0Z8G.LIZ;
        C0Z8G.LIZIZ.remove(this);
    }

    @Override // X.C0Z8M
    public final void XF(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.C0Z8M
    public final void ZQ(C0Z8H data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0Z8M
    public final void uU(C0Z8F record) {
        Intrinsics.checkNotNullParameter(record, "record");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Z8U] */
    public C0Z8S(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.h = -1;
        this.j = "ec_search_feel_good_submitted";
        this.k = new JsEventSubscriber() { // from class: X.0Z8U
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                C1196090h7c c1196090h7c = this.a.e;
                if (c1196090h7c != null) {
                    c1196090h7c.reset();
                }
            }
        };
    }

    @Override // X.C0Z8M
    public final void t5(C0Z8H data) {
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!this.g && (i = this.h) >= 0 && data.LIZJ >= i) {
            SearchTool.LJIILJJIL(new Runnable() { // from class: X.0Z8T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0Z8S c0z8s = this.a;
                    if (!c0z8s.g) {
                        c0z8s.g = true;
                        try {
                            Function0<Unit> function0 = c0z8s.f;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.rib.ECSearchResultFeedbackPresenter$onCardBindDone$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ECSearchParam eCSearchParam;
        QLiveData<Pair<Integer, SearchCommodityAggregateResponse>> qLiveData;
        C1182040gkx c1182040gkx = (C1182040gkx) getQContext().vmOfFragment(C1182040gkx.class);
        this.a = c1182040gkx;
        if (c1182040gkx != null) {
            eCSearchParam = c1182040gkx.d;
        } else {
            eCSearchParam = null;
        }
        this.d = eCSearchParam;
        this.b = (FrameLayout) getQuery().find(R.id.gtj).view();
        this.c = (ImageView) getQuery().find(R.id.ilu).view();
        C1182040gkx c1182040gkx2 = this.a;
        if (c1182040gkx2 != null && (qLiveData = c1182040gkx2.o) != null) {
            qLiveData.observe(getFragment(), new AObserverS251S0100000_21(this, 16));
        }
    }
}
