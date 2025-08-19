package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectSceneInfoStruct;
import com.ss.android.ugc.aweme.poi.collect.net.PoiFeedDetailCollectApi;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import com.ss.android.ugc.aweme.poi.model.CollectTextConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20743815zd extends FrameLayout {
    public Map<Integer, View> a;
    public PoiBundle b;
    public final PoiFeedDetailCollectApi c;
    public boolean d;
    public SimplePoiInfoStruct e;
    public CollectTextConfig f;
    public int g;

    public final void LIZIZ() {
        int i;
        int i2;
        String before;
        String after;
        View viewLIZ = LIZ(R.id.t9e);
        if (this.d) {
            i = R.drawable.__res_0x7f084cbd;
        } else {
            i = R.drawable.__res_0x7f084c6c;
        }
        viewLIZ.setBackgroundResource(i);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) LIZ(R.id.t9f);
        if (this.d) {
            i2 = R.drawable.__res_0x7f084d35;
        } else {
            i2 = R.drawable.__res_0x7f084d33;
        }
        simpleDraweeView.setImageResource(i2);
        if (this.d) {
            ((TextView) LIZ(R.id.t9g)).setTextColor(ResUtilKt.getColor(R.color.TextReverse));
            CollectTextConfig collectTextConfig = this.f;
            if (collectTextConfig != null && (after = collectTextConfig.getAfter()) != null) {
                ((TextView) LIZ(R.id.t9g)).setText(after);
                return;
            }
            return;
        }
        ((TextView) LIZ(R.id.t9g)).setTextColor(ResUtilKt.getColor(R.color.ConstTextInverse));
        CollectTextConfig collectTextConfig2 = this.f;
        if (collectTextConfig2 == null || (before = collectTextConfig2.getBefore()) == null) {
            return;
        }
        ((TextView) LIZ(R.id.t9g)).setText(before);
    }

    public final void LIZLLL() {
        String str;
        String str2;
        String str3;
        SimplePoiInfoStruct simplePoiInfoStruct = this.e;
        if (simplePoiInfoStruct == null) {
            return;
        }
        PoiFeedDetailCollectApi poiFeedDetailCollectApi = this.c;
        String poiId = simplePoiInfoStruct.getPoiId();
        if (poiId == null) {
            poiId = "";
        }
        int i = !this.d ? 1 : 0;
        PoiBundle poiBundle = this.b;
        if (poiBundle != null) {
            str = poiBundle.fTask;
            str2 = poiBundle.fToken;
            str3 = poiBundle.fSceneName;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        poiFeedDetailCollectApi.collectPoi(poiId, i, null, str, str2, str3, null, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<PoiCollectResponse>() { // from class: X.15ze
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C20743815zd c20743815zd = this.a;
                if (c20743815zd.d) {
                    DmtToast.makeNeutralToast(c20743815zd.getContext(), R.string.__res_0x7f116892).show();
                } else {
                    DmtToast.makeNeutralToast(c20743815zd.getContext(), R.string.__res_0x7f1168b3).show();
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(PoiCollectResponse poiCollectResponse) throws Resources.NotFoundException {
                String poiId2;
                int iIntValue;
                PoiCollectResponse t2 = poiCollectResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (this.a.d) {
                    PoiMobServiceImpl.LJJIJIL().LJJ(this.a.LIZJ());
                    PoiCollectSceneInfoStruct sceneInfoStruct = t2.getSceneInfoStruct();
                    if (sceneInfoStruct != null) {
                        C20743815zd c20743815zd = this.a;
                        if (sceneInfoStruct.getTaskCounter() > 0) {
                            String string = c20743815zd.getContext().getResources().getString(R.string.__res_0x7f1168b2);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            String str4 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(sceneInfoStruct.getTaskCounter())}, 1));
                            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
                            DmtToast.makePositiveToast(c20743815zd.getContext().getApplicationContext(), str4).show();
                        }
                        String schema = sceneInfoStruct.getSchema();
                        if (schema != null) {
                            SmartRouter.buildRoute(c20743815zd.getContext(), schema).open();
                        }
                    }
                } else {
                    PoiMobServiceImpl.LJJIJIL().LJJIIJZLJL(this.a.LIZJ());
                }
                C20743815zd c20743815zd2 = this.a;
                c20743815zd2.d = !c20743815zd2.d;
                boolean z = c20743815zd2.d;
                SimplePoiInfoStruct simplePoiInfoStruct2 = c20743815zd2.e;
                if (simplePoiInfoStruct2 != null) {
                    poiId2 = simplePoiInfoStruct2.getPoiId();
                } else {
                    poiId2 = null;
                }
                C20744015zf c20744015zf = new C20744015zf(z ? 1 : 0, poiId2, 5);
                Integer collectCount = t2.getCollectCount();
                if (collectCount != null) {
                    iIntValue = collectCount.intValue();
                } else {
                    iIntValue = 0;
                }
                c20744015zf.LIZLLL = iIntValue;
                EventBusWrapper.post(c20744015zf);
                c20743815zd2.LIZIZ();
                if (!c20743815zd2.d) {
                    DmtToast.makePositiveToast(c20743815zd2.getContext().getApplicationContext(), R.string.__res_0x7f116893).show();
                    return;
                }
                PoiCollectSceneInfoStruct sceneInfoStruct2 = t2.getSceneInfoStruct();
                if (sceneInfoStruct2 == null) {
                    return;
                }
                if (sceneInfoStruct2.getTaskCounter() > 0) {
                    String string2 = c20743815zd2.getContext().getResources().getString(R.string.__res_0x7f1168b2);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String str5 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(sceneInfoStruct2.getTaskCounter())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                    DmtToast.makePositiveToast(c20743815zd2.getContext().getApplicationContext(), str5).show();
                }
                String schema2 = sceneInfoStruct2.getSchema();
                if (schema2 == null) {
                    return;
                }
                SmartRouter.buildRoute(c20743815zd2.getContext(), schema2).open();
            }
        });
    }

    public final C20745915zy LIZJ() {
        String poiId;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String poiBackendType;
        String str7;
        String str8;
        String cityCode;
        String str9;
        C20745815zx c20745815zx = new C20745815zx();
        SimplePoiInfoStruct simplePoiInfoStruct = this.e;
        Activity activity = null;
        if (simplePoiInfoStruct != null) {
            poiId = simplePoiInfoStruct.getPoiId();
        } else {
            poiId = null;
        }
        c20745815zx.LJI = poiId;
        PoiBundle poiBundle = this.b;
        if (poiBundle != null) {
            str = poiBundle.poiId;
            if (str == null) {
                str = poiBundle.poiId;
            }
        } else {
            str = null;
        }
        c20745815zx.LJIILIIL = str;
        c20745815zx.LIZLLL = "poi_page";
        if (poiBundle != null) {
            str2 = poiBundle.previousEnterFrom;
        } else {
            str2 = null;
        }
        c20745815zx.LJ = str2;
        c20745815zx.LJIILL = "click_similar";
        if (poiBundle != null) {
            str3 = poiBundle.previousPageExtra;
        } else {
            str3 = null;
        }
        c20745815zx.LJIILJJIL = str3;
        if (poiBundle != null) {
            str4 = poiBundle.awemeid;
        } else {
            str4 = null;
        }
        c20745815zx.LJIIIZ = str4;
        if (poiBundle != null) {
            str5 = poiBundle.authorId;
        } else {
            str5 = null;
        }
        c20745815zx.LJIJ = str5;
        if (poiBundle != null) {
            str6 = poiBundle.enterId;
        } else {
            str6 = null;
        }
        c20745815zx.LIZIZ = str6;
        SimplePoiInfoStruct simplePoiInfoStruct2 = this.e;
        if (simplePoiInfoStruct2 != null) {
            poiBackendType = simplePoiInfoStruct2.getPoiBackendType();
        } else {
            poiBackendType = null;
        }
        c20745815zx.LIZ(poiBackendType);
        PoiBundle poiBundle2 = this.b;
        if (poiBundle2 != null) {
            str7 = poiBundle2.backendType;
            if (str7 == null) {
                str7 = poiBundle2.backendType;
            }
        } else {
            str7 = null;
        }
        c20745815zx.LJJIIZI = str7;
        if (poiBundle2 != null) {
            str8 = poiBundle2.previousPageExtra;
        } else {
            str8 = null;
        }
        c20745815zx.LJIJJLI = str8;
        SimplePoiInfoStruct simplePoiInfoStruct3 = this.e;
        if (simplePoiInfoStruct3 != null) {
            cityCode = simplePoiInfoStruct3.getCityCode();
        } else {
            cityCode = null;
        }
        c20745815zx.LJJIJ = cityCode;
        PoiBundle poiBundle3 = this.b;
        if (poiBundle3 != null) {
            str9 = poiBundle3.cityCode;
            if (str9 == null) {
                str9 = poiBundle3.cityCode;
            }
        } else {
            str9 = null;
        }
        c20745815zx.LJIIL = str9;
        Context context = getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        c20745815zx.LJJIZ = PoiMobUtils.LJIJI(activity, this.b, "favourite_poi");
        c20745815zx.LJIIIIZZ = this.g + 1;
        c20745815zx.LJIIJJI = ProfileManager.VERSION;
        return new C20745915zy(c20745815zx);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20743815zd(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        this.c = C20687615qZ.LIZ();
        this.g = -1;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d288f, this);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiRecommendDitoItemView", "com_ss_android_ugc_aweme_newdetail_component_PoiRecommendDitoItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
