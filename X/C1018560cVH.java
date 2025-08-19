package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.pdp.headimage.api.HeadImageRateApi;
import com.bytedance.locallife.pdp.headimage.view.rate.MultiPicRateView;
import com.bytedance.locallife.pdp.headimage.view.rate.SimpleRateView;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.retrofit2.SsResponse;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0cVH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018560cVH extends AbstractC1018640cVP {
    public final C1018590cVK a;
    public String b;
    public Disposable c;
    public boolean d;
    public final SmartImageView e;
    public final View f;
    public final View g;
    public final SmartImageView h;
    public final SmartImageView i;
    public final View j;
    public final View k;
    public final SmartImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final SmartImageView f2813m;
    public final DuxTextView n;
    public final DuxTextView o;
    public final MultiPicRateView p;
    public final SimpleRateView q;
    public final SimpleRateView r;
    public C347290Dci s;

    /* renamed from: t, reason: collision with root package name */
    public C1018670cVS f2814t;

    public final C16OB j2() {
        InterfaceC1916910zsE interfaceC1916910zsE;
        C1018590cVK c1018590cVK = this.a;
        if (c1018590cVK != null && (interfaceC1916910zsE = c1018590cVK.LIZIZ) != null) {
            return new C16OB(interfaceC1916910zsE);
        }
        return null;
    }

    @Override // X.AbstractC1018640cVP
    public final void onDetachedFromWindow() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        if (Intrinsics.areEqual(this.b, "loading")) {
            this.b = "initial";
        }
    }

    @Override // X.AbstractC1018640cVP
    public final void onViewAttachedToWindow() {
        if (!Intrinsics.areEqual(this.b, "success") && !Intrinsics.areEqual(this.b, "loading")) {
            o2();
        }
    }

    public final void l2() {
        int iLIZIZ;
        if (this.d) {
            iLIZIZ = StatusBarUtils.getStatusBarHeight(this.itemView.getContext()) + C1906080zal.LIZIZ(30);
        } else {
            iLIZIZ = C1906080zal.LIZIZ(44);
        }
        int iLIZJ = ((((C305480BrT.LIZJ() - iLIZIZ) - C1906080zal.LIZIZ(40)) / 2) - ((((C305480BrT.LIZJ() - (C1906080zal.LIZIZ(12) * 2)) * 244) / 351) / 2)) + iLIZIZ;
        View view = this.f;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = iLIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
    }

    public final void o2() {
        String str;
        String str2;
        Map<String, String> mapLIZ;
        String str3;
        Map<String, String> mapLIZ2;
        Map<String, String> mapLIZ3;
        m2("loading");
        HeadImageRateApi.LIZ.getClass();
        HeadImageRateApi headImageRateApi = (HeadImageRateApi) HostServiceUtilsKt.LJJIJLIJ().LIZJ(HeadImageRateApi.class, HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), CollectionsKt__CollectionsKt.emptyList());
        Pair[] pairArr = new Pair[9];
        pairArr[0] = TuplesKt.to("option_type", ProfileManager.VERSION);
        pairArr[1] = TuplesKt.to("sort_by", ProfileManager.VERSION);
        pairArr[2] = TuplesKt.to("scene_type", "2");
        C16OB c16obJ2 = j2();
        String str4 = "";
        if (c16obJ2 == null || (mapLIZ3 = c16obJ2.LIZ()) == null || (str = mapLIZ3.get("product_id")) == null) {
            str = "";
        }
        pairArr[3] = TuplesKt.to("spu_id", str);
        pairArr[4] = TuplesKt.to("feed_mode", ProfileManager.VERSION);
        pairArr[5] = TuplesKt.to("next", "");
        pairArr[6] = TuplesKt.to("location_permission", "0");
        pairArr[7] = TuplesKt.to("need_show_tags", "true");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", "product_head");
        C16OB c16obJ22 = j2();
        if (c16obJ22 == null || (mapLIZ2 = c16obJ22.LIZ()) == null || (str2 = mapLIZ2.get("project_enter_id")) == null) {
            str2 = "";
        }
        jSONObject.put("session_id", str2);
        C16OB c16obJ23 = j2();
        if (c16obJ23 != null && (mapLIZ = c16obJ23.LIZ()) != null && (str3 = mapLIZ.get("poi_enter_id")) != null) {
            str4 = str3;
        }
        jSONObject.put("poi_enter_id", str4);
        pairArr[8] = TuplesKt.to("ugc_mob_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        headImageRateApi.getRateInfo(MapsKt__MapsKt.mapOf(pairArr)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<SsResponse<C347270Dcg>>() { // from class: X.0Dch
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.m2("error");
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.c = d;
            }

            @Override // io.reactivex.Observer
            public final void onNext(SsResponse<C347270Dcg> ssResponse) {
                SsResponse<C347270Dcg> response = ssResponse;
                Intrinsics.checkNotNullParameter(response, "response");
                if (response.body().LIZIZ() == 0) {
                    this.a.s = (C347290Dci) GsonProtectorUtils.fromJson(new Gson(), response.body().LIZ(), C347290Dci.class);
                    this.a.m2("success");
                    return;
                }
                this.a.m2("error");
            }
        });
    }

    @Override // X.AbstractC1018640cVP
    public final void i2(JSONObject json) {
        boolean z;
        Intrinsics.checkNotNullParameter(json, "json");
        if (json.optInt("current_distance_to_top") < 40) {
            z = true;
        } else {
            z = false;
        }
        if (this.d != z) {
            this.d = z;
            l2();
        }
    }

    public final void k2(C2198708cg c2198708cg) {
        C16OB c16obJ2 = j2();
        String str = "";
        if (c16obJ2 != null) {
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("has_pic", ProfileManager.VERSION);
            String str2 = c2198708cg.LJI;
            if (str2 == null) {
                str2 = "";
            }
            pairArr[1] = TuplesKt.to("rate_author_id", str2);
            String str3 = c2198708cg.LJII;
            if (str3 == null) {
                str3 = "";
            }
            pairArr[2] = TuplesKt.to("rate_id", str3);
            c16obJ2.LIZIZ("show_poi_comment_content", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        C16OB c16obJ22 = j2();
        if (c16obJ22 != null) {
            Pair[] pairArr2 = new Pair[3];
            pairArr2[0] = TuplesKt.to("has_pic", ProfileManager.VERSION);
            String str4 = c2198708cg.LJI;
            if (str4 == null) {
                str4 = "";
            }
            pairArr2[1] = TuplesKt.to("rate_author_id", str4);
            String str5 = c2198708cg.LJII;
            if (str5 != null) {
                str = str5;
            }
            pairArr2[2] = TuplesKt.to("rate_id", str);
            c16obJ22.LIZIZ("show_poi_comment_content_instant", MapsKt__MapsKt.mutableMapOf(pairArr2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02a9 A[PHI: r16
      0x02a9: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v7 java.lang.String) binds: [B:169:0x02a6, B:155:0x026e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02ae A[PHI: r16 r20
      0x02ae: PHI (r16v2 java.lang.String) = (r16v1 java.lang.String), (r16v6 java.lang.String), (r16v6 java.lang.String), (r16v6 java.lang.String) binds: [B:172:0x02ab, B:158:0x0278, B:160:0x027e, B:162:0x0284] A[DONT_GENERATE, DONT_INLINE]
      0x02ae: PHI (r20v1 java.lang.String) = (r20v0 java.lang.String), (r20v5 java.lang.String), (r20v5 java.lang.String), (r20v5 java.lang.String) binds: [B:172:0x02ab, B:158:0x0278, B:160:0x027e, B:162:0x0284] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02b3 A[PHI: r16 r20 r22
      0x02b3: PHI (r16v3 java.lang.String) = (r16v2 java.lang.String), (r16v5 java.lang.String) binds: [B:175:0x02b0, B:165:0x028e] A[DONT_GENERATE, DONT_INLINE]
      0x02b3: PHI (r20v2 java.lang.String) = (r20v1 java.lang.String), (r20v4 java.lang.String) binds: [B:175:0x02b0, B:165:0x028e] A[DONT_GENERATE, DONT_INLINE]
      0x02b3: PHI (r22v1 java.lang.String) = (r22v0 java.lang.String), (r22v3 java.lang.String) binds: [B:175:0x02b0, B:165:0x028e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02b8  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02d5 A[PHI: r8
      0x02d5: PHI (r8v1 java.lang.String) = 
      (r8v0 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
      (r8v3 java.lang.String)
     binds: [B:187:0x02d1, B:62:0x012e, B:64:0x0134, B:66:0x013a, B:73:0x0157, B:75:0x015d, B:77:0x0163, B:79:0x0169, B:81:0x016f, B:82:0x0171, B:84:0x0177, B:86:0x017d, B:88:0x0183] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:207:0x031e  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x0375 A[PHI: r2
      0x0375: PHI (r2v2 java.util.ArrayList) = (r2v1 java.util.ArrayList), (r2v1 java.util.ArrayList), (r2v4 java.util.ArrayList) binds: [B:29:0x00bb, B:31:0x00c1, B:193:0x02e3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m2(java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1018560cVH.m2(java.lang.String):void");
    }

    @Override // X.AbstractC1018640cVP
    public final void h2(C1018670cVS itemInfo, C1018590cVK contextData) {
        Intrinsics.checkNotNullParameter(itemInfo, "itemInfo");
        Intrinsics.checkNotNullParameter(contextData, "contextData");
        this.f2814t = itemInfo;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load("https://lf3-static.bytednsdoc.com/obj/eden-cn/bfnupqeh7plsbps/detailpage/main_info_rate_background.png");
        lightenImageRequestBuilderLoad.intoImageView(this.e);
        lightenImageRequestBuilderLoad.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load("https://lf3-static.bytednsdoc.com/obj/eden-cn/4201eh7pxnultuloj/comment/right_arrow.png");
        lightenImageRequestBuilderLoad2.intoImageView(this.h);
        lightenImageRequestBuilderLoad2.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load("https://lf3-static.bytednsdoc.com/obj/eden-cn/4201eh7pxnultuloj/comment/comment_split.png");
        lightenImageRequestBuilderLoad3.intoImageView(this.i);
        lightenImageRequestBuilderLoad3.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load("https://lf3-static.bytednsdoc.com/obj/eden-cn/4201eh7pxnultuloj/comment/right_arrow.png");
        lightenImageRequestBuilderLoad4.intoImageView(this.l);
        lightenImageRequestBuilderLoad4.display();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad5 = Lighten.load("https://lf3-static.bytednsdoc.com/obj/eden-cn/4201eh7pxnultuloj/comment/comment_split.png");
        lightenImageRequestBuilderLoad5.intoImageView(this.f2813m);
        lightenImageRequestBuilderLoad5.display();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.j, new ACListenerS40S0100000_2(this, 4));
        if (!Intrinsics.areEqual(this.b, "success")) {
            o2();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1018560cVH(View itemView, C1018590cVK c1018590cVK) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c1018590cVK;
        this.b = "initial";
        this.d = true;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ey4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.findViewById(R.id.container_bg)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.e = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.findViewById(R.id.container)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mtc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "itemView.findViewById(R.id.loading_container)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pyo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "itemView.findViewById(R.id.loading_right_arrow)");
        this.h = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pxc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "itemView.findViewById(R.id.loading_bottom_split)");
        this.i = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.hvh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "itemView.findViewById(R.id.error_container)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zhg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "itemView.findViewById(R.id.success_container)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zhh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "itemView.findViewById(R.id.success_right_arrow)");
        this.l = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zhf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "itemView.findViewById(R.id.success_bottom_split)");
        this.f2813m = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wqa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "itemView.findViewById(R.id.rate_title)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        this.n = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vev);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "itemView.findViewById(R.id.rate_sub_title)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.veu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "itemView.findViewById(R.id.rate_score)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        this.o = duxTextView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.rpo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "itemView.findViewById(R.id.multipic_rate_view)");
        this.p = (MultiPicRateView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.isj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "itemView.findViewById(R.id.first_simple_rate_view)");
        this.q = (SimpleRateView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xk1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "itemView.findViewById(R.….second_simple_rate_view)");
        this.r = (SimpleRateView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        C2182508a4.LJFF(duxTextView, 600);
        C2182508a4.LJ(duxTextView, 16.0f);
        C2182508a4.LJ((DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, 12.0f);
        C2182508a4.LJ(duxTextView2, 12.0f);
        ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
        layoutParams.height = C305480BrT.LIZJ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
        layoutParams2.height = ((C305480BrT.LIZJ() - (C1906080zal.LIZIZ(12) * 2)) * 244) / 351;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams2);
        this.d = c1018590cVK != null ? c1018590cVK.LIZJ : true;
        l2();
    }
}
