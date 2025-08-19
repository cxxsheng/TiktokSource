package com.bytedance.android.live.broadcast.presenter;

import X.C06GX;
import X.C1445440nbn;
import X.C1637570sbg;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1448680nh1;
import Y.AConsumerS117S0100000_30;
import android.text.TextUtils;
import com.bytedance.android.live.broadcast.api.LiveForenoticeApi;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.widget.ForenoticeTimeSelectWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;

/* loaded from: classes25.dex */
public final class ForenoticeSettingPresenter extends C06GX<InterfaceC1448680nh1> {
    public final CompositeDisposable b = new CompositeDisposable();
    public String c;
    public boolean d;
    public String e;
    public String f;
    public final int[] g;
    public String h;
    public int i;
    public String j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5610m;
    public boolean n;
    public ScheduledSettingInfo o;
    public boolean p;

    @Override // X.C06GX
    public final void detachView() {
        super.detachView();
        this.b.clear();
        LJJJJL();
    }

    public ForenoticeSettingPresenter() {
        String[] strArr = ForenoticeTimeSelectWidget.i;
        this.g = new int[ForenoticeTimeSelectWidget.i.length];
    }

    public final void LJJJJL() {
        this.e = null;
        this.f = null;
        int length = this.g.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            this.g[i2] = 0;
            i++;
            i2++;
        }
        this.d = false;
        this.h = null;
        this.i = 0;
        this.j = null;
        this.k = false;
        this.l = false;
        this.f5610m = false;
        this.n = false;
        this.o = null;
    }

    public final void LJJJJLI() {
        if (TextUtils.isEmpty(this.e) || TextUtils.isEmpty(this.f) || this.p) {
            return;
        }
        this.p = true;
        InterfaceC1448680nh1 viewInterface = getViewInterface();
        if (viewInterface != null) {
            viewInterface.showLoading();
        }
        int[] iArr = this.g;
        int length = iArr.length;
        int i = 0;
        int iPow = 0;
        int i2 = 0;
        while (i < length) {
            iPow += iArr[i] * ((int) Math.pow(10.0d, (this.g.length - 1) - i2));
            i++;
            i2++;
        }
        this.i = iPow;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.e);
        sb.append(this.f);
        this.h = StringBuilderCache.release(sb);
        this.k = true;
        CompositeDisposable compositeDisposable = this.b;
        Observable<C941030aUE<C1445440nbn>> observableUpdateSchedule = ((LiveForenoticeApi) LiveClient.get().getService(LiveForenoticeApi.class)).updateSchedule(this.k, this.l, this.h, this.i, this.n);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableUpdateSchedule.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 172), 104), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 173), 104)));
    }
}
