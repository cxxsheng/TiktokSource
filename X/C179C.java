package X;

import Y.AObjectS180S0100000_43;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.179C, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C179C extends LiveRecyclableWidget {
    public final AnonymousClass1765 a;
    public final InterfaceC210136174x b;
    public final View c;
    public final boolean d;
    public final String e;
    public final AnonymousClass1786 f;
    public ViewGroup g;
    public ViewGroup h;
    public ViewGroup i;
    public ViewGroup j;
    public ViewGroup k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f4410m;
    public View n;
    public C210170176f o;
    public C179A p;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3e97;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.LJIIIIZZ(this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        View viewFindViewById = findViewById(R.id.ufy);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.g = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.h = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.xi6);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.i = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.oy4);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.j = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.xp7);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.k = (ViewGroup) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.hn7);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.l = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R.id.hn8);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.f4410m = (TextView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.gb5);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.n = viewFindViewById8;
        ViewGroup viewGroup = this.i;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSearchLayout");
            viewGroup = null;
        }
        viewGroup.bringToFront();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        this.a.LJFF.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 72));
        this.a.LJIILLIIL.observe(this, new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 73));
        enableSubWidgetManager();
        this.p = new C179A(this.a, this.b, this.c, this.d, this.e, this.f);
        this.subWidgetManager.load(R.id.xi6, this.p);
        this.o = new C210170176f(this.a, this.e, this.f.LIZ);
        this.subWidgetManager.load(R.id.oy4, this.o);
        HSImageView hSImageView = (HSImageView) findViewById(R.id.hno);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_bg_pk_rivals_search_empty_dy.png");
        ImageLoader.LJIIJ(hSImageView, StringBuilderCache.release(sb));
    }

    public C179C(AnonymousClass1765 mPresenter, InterfaceC210136174x mDialog, View mTopView, boolean z, String mActivityName, AnonymousClass1786 searchSource) {
        Intrinsics.checkNotNullParameter(mPresenter, "mPresenter");
        Intrinsics.checkNotNullParameter(mDialog, "mDialog");
        Intrinsics.checkNotNullParameter(mTopView, "mTopView");
        Intrinsics.checkNotNullParameter(mActivityName, "mActivityName");
        Intrinsics.checkNotNullParameter(searchSource, "searchSource");
        this.a = mPresenter;
        this.b = mDialog;
        this.c = mTopView;
        this.d = z;
        this.e = mActivityName;
        this.f = searchSource;
    }
}
