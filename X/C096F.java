package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.utils.ApplicationUtil;
import com.bytedance.locallife.model.poi.resp.CollectTextConfig;
import com.bytedance.locallife.model.poi.resp.PoiAddress;
import com.bytedance.locallife.model.poi.resp.PoiBackendType;
import com.bytedance.locallife.model.poi.resp.SimplePoiInfoStruct;
import com.bytedance.locallife.poi.newdetail.api.PoiFeedDetailCollectApi;
import com.bytedance.locallife.poi.newdetail.widget.CheckableImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectResponse;
import com.ss.android.ugc.aweme.poi.collect.net.PoiCollectSceneInfoStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Arrays;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.096F, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C096F extends FrameLayout {
    public PoiBundle a;
    public final PoiFeedDetailCollectApi b;
    public boolean c;
    public SimplePoiInfoStruct d;
    public CollectTextConfig e;
    public int f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxTextView i;
    public final DuxTextView j;
    public final SimpleDraweeView k;
    public final LinearLayout l;

    /* renamed from: m, reason: collision with root package name */
    public final CheckableImageView f1316m;
    public final DuxTextView n;

    public final void LIZ() {
        int i;
        int i2;
        String before;
        String after;
        LinearLayout linearLayout = this.l;
        if (this.c) {
            i = R.drawable.__res_0x7f084cbd;
        } else {
            i = R.drawable.__res_0x7f084c6c;
        }
        linearLayout.setBackgroundResource(i);
        CheckableImageView checkableImageView = this.f1316m;
        if (this.c) {
            i2 = R.drawable.__res_0x7f084d35;
        } else {
            i2 = R.drawable.__res_0x7f084d33;
        }
        checkableImageView.setImageResource(i2);
        if (this.c) {
            this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ApplicationUtil.LIZ(), R.color.TextReverse));
            CollectTextConfig collectTextConfig = this.e;
            if (collectTextConfig != null && (after = collectTextConfig.getAfter()) != null) {
                this.n.setText(after);
                return;
            }
            return;
        }
        this.n.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ApplicationUtil.LIZ(), R.color.ConstTextInverse));
        CollectTextConfig collectTextConfig2 = this.e;
        if (collectTextConfig2 == null || (before = collectTextConfig2.getBefore()) == null) {
            return;
        }
        this.n.setText(before);
    }

    public final void LIZIZ() {
        String str;
        String str2;
        String str3;
        SimplePoiInfoStruct simplePoiInfoStruct = this.d;
        if (simplePoiInfoStruct == null) {
            return;
        }
        PoiFeedDetailCollectApi poiFeedDetailCollectApi = this.b;
        String poiId = simplePoiInfoStruct.getPoiId();
        if (poiId == null) {
            poiId = "";
        }
        int i = !this.c ? 1 : 0;
        PoiBundle poiBundle = this.a;
        if (poiBundle != null) {
            str = poiBundle.fTask;
            str2 = poiBundle.fToken;
            str3 = poiBundle.fSceneName;
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        poiFeedDetailCollectApi.collectPoi(poiId, i, null, str, str2, str3, null, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<PoiCollectResponse>() { // from class: X.15zg
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C096F c096f = this.a;
                if (c096f.c) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(c096f.getContext(), R.string.__res_0x7f116892, 0));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(c096f.getContext(), R.string.__res_0x7f1168b3, 0));
                }
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(PoiCollectResponse poiCollectResponse) throws Resources.NotFoundException {
                String poiId2;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                String str9;
                String code;
                String str10;
                String str11;
                String str12;
                String str13;
                Activity activity;
                Map<String, String> mapLJJIFFI;
                String poiId3;
                int iIntValue;
                String str14;
                PoiAddress poiAddress;
                PoiBackendType poiBackendType;
                PoiCollectSceneInfoStruct sceneInfoStruct;
                PoiCollectResponse t2 = poiCollectResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                if (this.a.c && (sceneInfoStruct = t2.getSceneInfoStruct()) != null) {
                    C096F c096f = this.a;
                    if (sceneInfoStruct.getTaskCounter() > 0) {
                        String string = c096f.getContext().getResources().getString(R.string.__res_0x7f1168b2);
                        Intrinsics.checkNotNullExpressionValue(string, "context.resources.getStr…ring.poi_collect_f_count)");
                        String str15 = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(sceneInfoStruct.getTaskCounter())}, 1));
                        Intrinsics.checkNotNullExpressionValue(str15, "format(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(c096f.getContext().getApplicationContext(), str15, 0));
                    }
                    String schema = sceneInfoStruct.getSchema();
                    if (schema != null) {
                        InterfaceC1507250pDU interfaceC1507250pDULJJJJI = HostServiceUtilsKt.LJJJJI();
                        Context context = c096f.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "context");
                        interfaceC1507250pDULJJJJI.LJFF(context, schema).LIZ();
                    }
                }
                InterfaceC1918030zu2 interfaceC1918030zu2LJIILLIIL = HostServiceUtilsKt.LJIILLIIL();
                C096F c096f2 = this.a;
                boolean z = c096f2.c;
                C20745815zx c20745815zx = new C20745815zx();
                SimplePoiInfoStruct simplePoiInfoStruct2 = c096f2.d;
                if (simplePoiInfoStruct2 != null) {
                    poiId2 = simplePoiInfoStruct2.getPoiId();
                } else {
                    poiId2 = null;
                }
                c20745815zx.LJI = poiId2;
                PoiBundle poiBundle2 = c096f2.a;
                if (poiBundle2 != null) {
                    str4 = poiBundle2.poiId;
                    if (str4 == null) {
                        str4 = poiBundle2.poiId;
                    }
                } else {
                    str4 = null;
                }
                c20745815zx.LJIILIIL = str4;
                c20745815zx.LIZLLL = "poi_page";
                if (poiBundle2 != null) {
                    str5 = poiBundle2.previousEnterFrom;
                } else {
                    str5 = null;
                }
                c20745815zx.LJ = str5;
                c20745815zx.LJIILL = "click_similar";
                if (poiBundle2 != null) {
                    str6 = poiBundle2.previousPageExtra;
                } else {
                    str6 = null;
                }
                c20745815zx.LJIILJJIL = str6;
                if (poiBundle2 != null) {
                    str7 = poiBundle2.awemeid;
                } else {
                    str7 = null;
                }
                c20745815zx.LJIIIZ = str7;
                if (poiBundle2 != null) {
                    str8 = poiBundle2.authorId;
                } else {
                    str8 = null;
                }
                c20745815zx.LJIJ = str8;
                if (poiBundle2 != null) {
                    str9 = poiBundle2.enterId;
                } else {
                    str9 = null;
                }
                c20745815zx.LIZIZ = str9;
                SimplePoiInfoStruct simplePoiInfoStruct3 = c096f2.d;
                if (simplePoiInfoStruct3 != null && (poiBackendType = simplePoiInfoStruct3.getPoiBackendType()) != null) {
                    code = poiBackendType.getCode();
                } else {
                    code = null;
                }
                c20745815zx.LIZ(code);
                PoiBundle poiBundle3 = c096f2.a;
                if (poiBundle3 != null) {
                    str10 = poiBundle3.backendType;
                    if (str10 == null) {
                        str10 = poiBundle3.backendType;
                    }
                } else {
                    str10 = null;
                }
                c20745815zx.LJJIIZI = str10;
                if (poiBundle3 != null) {
                    str11 = poiBundle3.previousPageExtra;
                } else {
                    str11 = null;
                }
                c20745815zx.LJIJJLI = str11;
                SimplePoiInfoStruct simplePoiInfoStruct4 = c096f2.d;
                if (simplePoiInfoStruct4 != null && (poiAddress = simplePoiInfoStruct4.getPoiAddress()) != null) {
                    str12 = poiAddress.cityCode;
                } else {
                    str12 = null;
                }
                c20745815zx.LJJIJ = str12;
                PoiBundle poiBundle4 = c096f2.a;
                if (poiBundle4 != null) {
                    str13 = poiBundle4.cityCode;
                    if (str13 == null) {
                        str13 = poiBundle4.cityCode;
                    }
                } else {
                    str13 = null;
                }
                c20745815zx.LJIIL = str13;
                Context context2 = c096f2.getContext();
                if (context2 instanceof Activity) {
                    activity = (Activity) context2;
                } else {
                    activity = null;
                }
                PoiBundle poiBundle5 = c096f2.a;
                if (poiBundle5 != null && (str14 = poiBundle5.searchParams) != null && str14.length() != 0) {
                    mapLJJIFFI = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("search_params", str14));
                } else {
                    mapLJJIFFI = HostServiceUtilsKt.LJJJJJL().LJJIFFI(activity);
                }
                c20745815zx.LJJIZ = mapLJJIFFI;
                c20745815zx.LJIIIIZZ = c096f2.f + 1;
                c20745815zx.LJIIJJI = ProfileManager.VERSION;
                interfaceC1918030zu2LJIILLIIL.LJJII(z, new C20745915zy(c20745815zx));
                C096F c096f3 = this.a;
                c096f3.c = !c096f3.c;
                InterfaceC1918030zu2 interfaceC1918030zu2LJIILLIIL2 = HostServiceUtilsKt.LJIILLIIL();
                boolean z2 = c096f3.c;
                SimplePoiInfoStruct simplePoiInfoStruct5 = c096f3.d;
                if (simplePoiInfoStruct5 != null) {
                    poiId3 = simplePoiInfoStruct5.getPoiId();
                } else {
                    poiId3 = null;
                }
                Integer collectCount = t2.getCollectCount();
                if (collectCount != null) {
                    iIntValue = collectCount.intValue();
                } else {
                    iIntValue = 0;
                }
                interfaceC1918030zu2LJIILLIIL2.LJJIJ(iIntValue, poiId3, z2);
                c096f3.LIZ();
                if (!c096f3.c) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(c096f3.getContext().getApplicationContext(), R.string.__res_0x7f116893, 0));
                    return;
                }
                PoiCollectSceneInfoStruct sceneInfoStruct2 = t2.getSceneInfoStruct();
                if (sceneInfoStruct2 == null) {
                    return;
                }
                if (sceneInfoStruct2.getTaskCounter() > 0) {
                    String string2 = c096f3.getContext().getResources().getString(R.string.__res_0x7f1168b2);
                    Intrinsics.checkNotNullExpressionValue(string2, "context.resources.getStr…ring.poi_collect_f_count)");
                    String str16 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(sceneInfoStruct2.getTaskCounter())}, 1));
                    Intrinsics.checkNotNullExpressionValue(str16, "format(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(c096f3.getContext().getApplicationContext(), str16, 0));
                }
                String schema2 = sceneInfoStruct2.getSchema();
                if (schema2 == null) {
                    return;
                }
                InterfaceC1507250pDU interfaceC1507250pDULJJJJI2 = HostServiceUtilsKt.LJJJJI();
                Context context3 = c096f3.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "context");
                interfaceC1507250pDULJJJJI2.LJFF(context3, schema2).LIZ();
            }
        });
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.PoiRecommendDitoItemView", "com_bytedance_locallife_poi_newdetail_component_PoiRecommendDitoItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C096F(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = (PoiFeedDetailCollectApi) HostServiceUtilsKt.LJJIJLIJ().create(HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), PoiFeedDetailCollectApi.class);
        this.f = -1;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2d08, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t9i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.poi_recommend_collect_title)");
        this.g = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t9n);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.poi_recommend_message_rank)");
        this.h = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t9l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.poi_recommend_message_label)");
        this.i = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t9o);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.poi_recommend_message_type)");
        this.j = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t9h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.poi_recommend_collect_img)");
        this.k = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t9e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.poi_recommend_collect_btn)");
        this.l = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t9f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(R.id.poi_recommend_collect_btn_ic)");
        this.f1316m = (CheckableImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.t9g);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(R.id.poi_recommend_collect_btn_text)");
        this.n = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
    }
}
