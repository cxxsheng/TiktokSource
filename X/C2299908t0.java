package X;

import Y.ACListenerS18S0200000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08t0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2299908t0 extends LandscapeFragmentBasePresenter implements InterfaceC2219408g1 {
    public C2300008t1 u;

    @Override // X.InterfaceC2302308tO
    public final void onHide() {
        LLJZIJLIL().f1302m.setValue(Boolean.FALSE);
    }

    @Override // X.InterfaceC2302308tO
    public final void onShow() {
        LLJZIJLIL().f1302m.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC2219408g1
    public final float LJJJJ() {
        Pair<Float, Integer> value = LLJLLL().d.getValue();
        if (value != null) {
            return value.getFirst().floatValue();
        }
        return 1.0f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2299908t0(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        float fFloatValue;
        if (z) {
            Pair<Float, Integer> value = LLJLLL().d.getValue();
            if (value != null) {
                fFloatValue = value.getFirst().floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            LLLIILIL(fFloatValue);
        }
    }

    public final void LLLIILIL(float f) {
        if (f == 1.0f) {
            getQuery().text("倍速");
        } else {
            Query query = getQuery();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C840710Wri.LIZ(f));
            sb.append('x');
            query.text(StringBuilderCache.release(sb));
        }
        CharSequence text = getQuery().getText();
        if (text != null) {
            C0HHR.LIZ(getView(), text.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    @Override // X.InterfaceC2219408g1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJIL(float r13) {
        /*
            r12 = this;
            X.08xw r0 = r12.LLJLLL()
            X.09B0<kotlin.Pair<java.lang.Float, java.lang.Integer>> r0 = r0.d
            java.lang.Object r0 = r0.getValue()
            kotlin.Pair r0 = (kotlin.Pair) r0
            if (r0 == 0) goto Lbf
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
        L18:
            float r0 = r13 - r0
            float r1 = java.lang.Math.abs(r0)
            r0 = 981668463(0x3a83126f, float:0.001)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            r3 = 0
            if (r0 < 0) goto Lac
            X.08xw r0 = r12.LLJLLL()
            X.09B0<kotlin.Pair<java.lang.Float, java.lang.Integer>> r2 = r0.d
            java.lang.Float r1 = java.lang.Float.valueOf(r13)
            r0 = 2
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2.postValue(r0)
            X.0tow r0 = r12.h
            r2 = 0
            if (r0 == 0) goto Lbd
            X.09DR r0 = r0.getPlayer()
            if (r0 == 0) goto Lbd
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r1 = r0.getPlayerState()
        L4b:
            com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState r0 = com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState.STATE_PLAYING
            if (r1 == r0) goto L71
            X.08uy r0 = r12.LLJZIJLIL()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.x2
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Laf
            int r0 = X.C2305108tq.LIZ
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r12.l
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
        L6b:
            boolean r0 = X.C2305108tq.LIZ(r0)
            if (r0 == 0) goto Laf
        L71:
            X.08uy r0 = r12.LLJZIJLIL()
            androidx.lifecycle.MutableLiveData<X.08tL> r1 = r0.V2
            X.08t5 r0 = new X.08t5
            r0.<init>()
            r1.setValue(r0)
            java.lang.String r1 = java.lang.String.valueOf(r13)
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r12.l
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
        L8b:
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r12.l
            if (r0 == 0) goto L93
            boolean r3 = r0.isFirst()
        L93:
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r12.LLJZ()
            java.lang.String r4 = r0.g1
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r12.LLJZ()
            java.lang.String r5 = r0.p1
            java.lang.String r6 = "click_change_speed_entrance"
            java.util.HashMap r11 = r12.LLJLILLLLZIIL()
            r7 = 0
            r8 = r7
            r9 = r7
            r10 = r7
            X.C09CE.LJIIJ(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
        Lac:
            return
        Lad:
            r0 = r2
            goto L6b
        Laf:
            X.0tow r0 = r12.h
            if (r0 == 0) goto L71
            X.09DR r0 = r0.getPlayer()
            if (r0 == 0) goto L71
            r0.resume()
            goto L71
        Lbd:
            r1 = r2
            goto L4b
        Lbf:
            r0 = 1065353216(0x3f800000, float:1.0)
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2299908t0.LLJJJIL(float):void");
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        LLJLLL().d.observe(getQContext().lifecycleOwner(), new C1172104bU(new ALambdaS888S0100000_4(this, 353)), true);
        View view2 = getQuery().view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS18S0200000_4(view2, this, 219));
        Query query = getQuery();
        int i = C2297808sf.LJIIIIZZ;
        int i2 = C2297808sf.LJIIIZ;
        query.expandTouchSize(i, i2, i, i2);
    }
}
