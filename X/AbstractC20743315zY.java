package X;

import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.collect.net.PoiFeedDetailCollectApi;
import com.ss.android.ugc.aweme.poi.collect.viewmodel.PoiFeedCollectViewModel;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiDetail;
import defpackage.v2;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15zY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20743315zY extends AbstractC20743415zZ {
    public PoiBundle b;
    public PoiDetail c;
    public String d;
    public boolean e;
    public String f;
    public String g;
    public String h;

    @Override // X.AbstractC20743415zZ
    public void D1() {
    }

    public final String getFSceneName() {
        return this.h;
    }

    public final String getFToken() {
        return this.g;
    }

    public final PoiBundle getPoiBundle() {
        return this.b;
    }

    public final PoiDetail getPoiDetail() {
        return this.c;
    }

    public final String getSource() {
        return this.f;
    }

    public final String getPoiId() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("poiId");
        return null;
    }

    public void V1() {
        if (this.e) {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f116892).show();
        } else {
            DmtToast.makeNeutralToast(getContext(), R.string.__res_0x7f1168b3).show();
        }
    }

    @Override // X.AbstractC20743415zZ
    public final void I1() {
        C20745915zy c20745915zyE1 = E1();
        if (c20745915zyE1 != null) {
            if (this.e) {
                PoiMobServiceImpl.LJJIJIL().LJJ(c20745915zyE1);
                return;
            }
            PoiMobServiceImpl.LJJIJIL().LJJIIJZLJL(c20745915zyE1);
            C167J.LIZ.getClass();
            String str = c20745915zyE1.LJIIIIZZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = c20745915zyE1.LJJJLIIL;
            if (str3 == null) {
                str3 = "";
            }
            String str4 = c20745915zyE1.LJJJLL;
            if (str4 != null) {
                str2 = str4;
            }
            if (!C041T.LIZ(str3) || !C041T.LIZ(str2)) {
                return;
            }
            C167J.LIZIZ("poi_ad", "poi_collect_click", "map_click", str3, str2, str, C167J.LIZ(c20745915zyE1.LJJJZ));
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.15zb] */
    @Override // X.AbstractC20743415zZ
    public final void P1() throws Throwable {
        PoiFeedCollectViewModel collectViewModel = getCollectViewModel();
        if (collectViewModel != null) {
            String poiId = getPoiId();
            boolean z = this.e;
            String awemeId = getAwemeId();
            final ?? r2 = new InterfaceC20743715zc() { // from class: X.15zb
                @Override // X.InterfaceC20743715zc
                public final void onFailed() {
                    this.a.V1();
                }

                @Override // X.InterfaceC20743715zc
                public final void onSuccess(PoiCollectResponse poiCollectResponse) {
                    if (poiCollectResponse != null) {
                        this.a.L1(!r1.e, poiCollectResponse);
                    } else {
                        this.a.V1();
                    }
                }
            };
            String source = this.f;
            String fToken = this.g;
            String fSceneName = this.h;
            Intrinsics.checkNotNullParameter(poiId, "poiId");
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(fToken, "fToken");
            Intrinsics.checkNotNullParameter(fSceneName, "fSceneName");
            ((PoiFeedDetailCollectApi) collectViewModel.a.getValue()).collectPoi(poiId, !z ? 1 : 0, awemeId, source, fToken, fSceneName, null, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<PoiCollectResponse>() { // from class: X.15za
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    InterfaceC20743715zc interfaceC20743715zc = r2;
                    if (interfaceC20743715zc != null) {
                        interfaceC20743715zc.onFailed();
                    }
                    CrashlyticsWrapper.logException(e);
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(PoiCollectResponse poiCollectResponse) {
                    PoiCollectResponse t2 = poiCollectResponse;
                    Intrinsics.checkNotNullParameter(t2, "t");
                    InterfaceC20743715zc interfaceC20743715zc = r2;
                    if (interfaceC20743715zc != null) {
                        interfaceC20743715zc.onSuccess(t2);
                    }
                }
            });
        }
    }

    public final void setCollect(boolean z) {
        this.e = z;
    }

    public final void setPoiBundle(PoiBundle poiBundle) {
        this.b = poiBundle;
    }

    public final void setPoiDetail(PoiDetail poiDetail) {
        this.c = poiDetail;
    }

    public final void setFSceneName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.h = str;
    }

    public final void setFToken(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    public final void setPoiId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.d = str;
    }

    public final void setSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f = str;
    }

    @Override // X.AbstractC20743415zZ, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.col.v.PoiCollectNoSharingWidget", "com_ss_android_ugc_aweme_poi_collect_view_PoiCollectNoSharingWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC20743315zY(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC20743315zY(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = "";
        this.g = "";
        this.h = "";
    }

    public void Q1(PoiFeedCollectViewModel collectViewModel, String poiId, boolean z, String source, String fToken, String fSceneName) {
        Intrinsics.checkNotNullParameter(collectViewModel, "collectViewModel");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(fToken, "fToken");
        Intrinsics.checkNotNullParameter(fSceneName, "fSceneName");
        setPoiId(poiId);
        setCollectViewModel(collectViewModel);
        this.e = z;
        this.f = source;
        this.g = fToken;
        this.h = fSceneName;
        setCollectUi(z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 598));
    }
}
