package X;

import Y.ACallableS11S1000000_26;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sdk.xbridge.cn.storage.utils.NativeProviderFactory;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G0i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329491G0i implements InterfaceC19407610pb {
    public IProfileCardEntryView a;
    public LinearLayout b;
    public SmartImageView c;
    public DmtTextView d;
    public boolean e;
    public C19408410pj f;
    public String g;
    public boolean h;
    public boolean i = true;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    public final void LIZLLL(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        C2329531G0m c2329531G0m;
        String strLIZ;
        C2329541G0n c2329541G0n;
        String strLIZJ;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZLLL;
        String strLIZJ2;
        ViewGroup.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        String strLIZLLL2;
        if (iProfileCardEntryView != null) {
            this.f = c19408410pj;
            String strLIZLLL3 = null;
            try {
                c2329531G0m = (C2329531G0m) GsonUtil.fromJson(c19408410pj.LIZLLL.cardData, C2329531G0m.class);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.pro21.min19", "ucarv", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                c2329531G0m = null;
            }
            if (c2329531G0m == null) {
                strLIZ = null;
            } else {
                try {
                    strLIZ = c2329531G0m.LIZ();
                } catch (JsonSyntaxException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan1.pro21.min19", "ucarv", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    c2329541G0n = null;
                }
            }
            c2329541G0n = (C2329541G0n) GsonUtil.fromJson(strLIZ, C2329541G0n.class);
            CardEntry cardEntry = c19408410pj.LIZLLL;
            Intrinsics.checkNotNullExpressionValue(cardEntry, "getCardEntry(...)");
            iProfileCardEntryView.LIZJ(c19408410pj);
            if (c2329531G0m != null) {
                strLIZJ = c2329531G0m.LIZJ();
                strLIZIZ = c2329531G0m.LIZIZ();
            } else {
                strLIZJ = null;
                strLIZIZ = null;
            }
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                if (c2329531G0m != null) {
                    strLIZIZ2 = c2329531G0m.LIZIZ();
                } else {
                    strLIZIZ2 = null;
                }
            } else {
                strLIZIZ2 = cardEntry.subtitle;
            }
            if (c2329541G0n != null) {
                strLIZLLL = c2329541G0n.LIZLLL();
                strLIZJ2 = c2329541G0n.LIZJ();
            } else {
                strLIZLLL = null;
                strLIZJ2 = null;
            }
            DmtTextView dmtTextView = this.d;
            if (dmtTextView != null) {
                dmtTextView.setText(strLIZIZ2);
            }
            DmtTextView dmtTextView2 = this.d;
            if (dmtTextView2 != null) {
                layoutParams = dmtTextView2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof LinearLayout.LayoutParams) {
                layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            } else {
                layoutParams2 = null;
            }
            if (strLIZJ == null) {
                if (layoutParams2 != null) {
                    layoutParams2.leftMargin = 0;
                }
                SmartImageView smartImageView = this.c;
                if (smartImageView != null) {
                    smartImageView.setVisibility(8);
                }
            } else {
                if (layoutParams2 != null) {
                    layoutParams2.leftMargin = (int) UIUtils.dip2Px(iProfileCardEntryView.getContext(), 4.0f);
                }
                SmartImageView smartImageView2 = this.c;
                if (smartImageView2 != null) {
                    smartImageView2.setVisibility(0);
                }
            }
            DmtTextView dmtTextView3 = this.d;
            if (dmtTextView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView3, layoutParams2);
            }
            SmartImageView smartImageView3 = this.c;
            if (smartImageView3 != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZJ);
                lightenImageRequestBuilderLoad.into(smartImageView3);
                lightenImageRequestBuilderLoad.display();
            }
            if (this.g != null) {
                if (c2329531G0m != null) {
                    strLIZLLL2 = c2329531G0m.LIZLLL();
                } else {
                    strLIZLLL2 = null;
                }
                if (!Intrinsics.areEqual(strLIZLLL2, this.g) && this.h && this.i) {
                    if (c2329531G0m != null) {
                        strLIZLLL3 = c2329531G0m.LIZLLL();
                    }
                    LIZIZ(strLIZLLL3, strLIZIZ2, strLIZLLL, strLIZJ2);
                }
            }
        }
    }

    public final void LIZ(C19408410pj c19408410pj, FragmentActivity fragmentActivity) {
        C2329531G0m c2329531G0m;
        String strLIZ;
        C2329541G0n c2329541G0n;
        String strLIZIZ;
        String strLIZIZ2;
        String strLIZLLL;
        String strLIZLLL2;
        String strLIZJ;
        String stringExtra;
        Uri data;
        String strOptString = "rcarse";
        String str = "";
        if (c19408410pj != null) {
            try {
                c2329531G0m = (C2329531G0m) GsonUtil.fromJson(c19408410pj.LIZLLL.cardData, C2329531G0m.class);
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.pro21.min19", "rcarse", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                c2329531G0m = null;
            }
            if (c2329531G0m == null) {
                strLIZ = null;
            } else {
                try {
                    strLIZ = c2329531G0m.LIZ();
                } catch (JsonSyntaxException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan1.pro21.min19", "rcarse", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    c2329541G0n = null;
                }
            }
            c2329541G0n = (C2329541G0n) GsonUtil.fromJson(strLIZ, C2329541G0n.class);
            if (c2329531G0m != null) {
                strLIZIZ = c2329531G0m.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                if (c2329531G0m != null) {
                    strLIZIZ2 = c2329531G0m.LIZIZ();
                } else {
                    strLIZIZ2 = null;
                }
            } else {
                strLIZIZ2 = c19408410pj.LIZLLL.subtitle;
            }
            try {
                Object obj = c19408410pj.LJ.get("common_param_for_microapp");
                if (!(obj instanceof String) || (stringExtra = (String) obj) == null) {
                    stringExtra = "";
                }
                if (stringExtra.length() == 0 && fragmentActivity != null && (data = fragmentActivity.getIntent().getData()) != null && Intrinsics.areEqual(data.getHost(), "user") && Intrinsics.areEqual(data.getPath(), "/homepage") && (stringExtra = fragmentActivity.getIntent().getStringExtra("common_param_for_microapp")) == null) {
                    stringExtra = "";
                }
                strOptString = new JSONObject(stringExtra).optString("show_enter_from");
            } catch (JSONException e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.lan1.pro21.min19", strOptString, "org/json/JSONException", ProfileManager.VERSION);
            }
            if (strOptString == null) {
                strOptString = "";
            }
            if (c2329531G0m != null) {
                strLIZLLL = c2329531G0m.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            if (c2329541G0n != null) {
                strLIZLLL2 = c2329541G0n.LIZLLL();
                strLIZJ = c2329541G0n.LIZJ();
            } else {
                strLIZLLL2 = null;
                strLIZJ = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String uid = c19408410pj.LIZJ.getUid();
            if (uid != null) {
                str = uid;
            }
            eventMapBuilderNewBuilder.appendParam("to_user_id", str);
            eventMapBuilderNewBuilder.appendParam("entrance_position", c19408410pj.LIZ + 1);
            eventMapBuilderNewBuilder.appendParam("entrance_num", c19408410pj.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("enter_from", "person_homepage");
            eventMapBuilderNewBuilder.appendParam("service_name", "small_program");
            eventMapBuilderNewBuilder.appendParam("service_type", "common_services");
            eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
            eventMapBuilderNewBuilder.appendParam("mp_id", strLIZLLL);
            eventMapBuilderNewBuilder.appendParam("show_name", strLIZIZ2);
            eventMapBuilderNewBuilder.appendParam("show_enter_from", strOptString);
            eventMapBuilderNewBuilder.appendParam("show_reason", strLIZLLL2);
            eventMapBuilderNewBuilder.appendParam("show_module_type", strLIZJ);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_common_service_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card.MiniAppProfileCardEntryService", "com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card.MiniAppProfileCardEntryService", "reportCardShowEvent", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Landroidx/fragment/app/FragmentActivity;)V", "0");
            LIZIZ(strLIZLLL, strLIZIZ2, strLIZLLL2, strLIZJ);
        }
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, final FragmentActivity fragmentActivity) {
        if (iProfileCardEntryView != null) {
            this.a = iProfileCardEntryView;
            iProfileCardEntryView.LIZJ(c19408410pj);
            Context context = iProfileCardEntryView.getContext();
            C0XZE profileLargeFontModeUtil = ProfileServiceImpl.LIZ().getProfileLargeFontModeUtil();
            LinearLayout linearLayout = new LinearLayout(context);
            this.b = linearLayout;
            linearLayout.setOrientation(0);
            this.c = new SmartImageView(context);
            int iLJFF = profileLargeFontModeUtil.LJFF(16);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iLJFF, iLJFF);
            LinearLayout linearLayout2 = this.b;
            if (linearLayout2 != null) {
                linearLayout2.addView(this.c, layoutParams);
            }
            SmartImageView smartImageView = this.c;
            if (smartImageView != null) {
                CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                builderNewBuilder.cornersRadius(iLJFF);
                smartImageView.setCircleOptions(builderNewBuilder.build());
            }
            layoutParams.gravity = 16;
            DmtTextView dmtTextView = new DmtTextView(context);
            this.d = dmtTextView;
            dmtTextView.setTextSize(0, profileLargeFontModeUtil.LJFF(12));
            DmtTextView dmtTextView2 = this.d;
            if (dmtTextView2 != null) {
                dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
            }
            DmtTextView dmtTextView3 = this.d;
            if (dmtTextView3 != null) {
                dmtTextView3.setGravity(17);
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            LinearLayout linearLayout3 = this.b;
            if (linearLayout3 != null) {
                linearLayout3.addView(this.d, layoutParams2);
            }
            iProfileCardEntryView.setCustomSubTitleView(this.b);
        }
        LIZLLL(iProfileCardEntryView, c19408410pj);
        return new InterfaceC19408910po() { // from class: X.1G0j
            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                return null;
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                ALog.d("MiniAppProfileCardEntryService", "onClearData");
                C2329491G0i c2329491G0i = this.a;
                c2329491G0i.a = null;
                c2329491G0i.b = null;
                c2329491G0i.c = null;
                c2329491G0i.d = null;
                c2329491G0i.f = null;
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                ALog.d("MiniAppProfileCardEntryService", "onUpdateCardEventParams");
                if (iProfileCardEntryView2 != null) {
                    iProfileCardEntryView2.LIZJ(c19408410pj2);
                    this.a.LIZLLL(iProfileCardEntryView2, c19408410pj2);
                }
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                this.a.h = z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("visibleChangeOnScroll,visible = ");
                sb.append(z);
                sb.append(", isCurView = ");
                sb.append(Intrinsics.areEqual(iProfileCardEntryView2, this.a.a));
                ALog.d("MiniAppProfileCardEntryService", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(iProfileCardEntryView2, this.a.a) && z) {
                    this.a.LIZ(c19408410pj2, fragmentActivity);
                }
            }

            @Override // X.InterfaceC19408910po
            public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                Context context2;
                C2329531G0m c2329531G0m;
                String strLIZ;
                C2329541G0n c2329541G0n;
                String strLIZIZ;
                String strLIZLLL;
                String strLIZIZ2;
                JSONObject jSONObject;
                C2329491G0i c2329491G0i = this.a;
                C19408410pj c19408410pj3 = c2329491G0i.f;
                if (c19408410pj3 != null) {
                    c19408410pj2 = c19408410pj3;
                }
                if (c19408410pj2 == null) {
                    return false;
                }
                CardEntry cardEntry = c19408410pj2.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(cardEntry, "getCardEntry(...)");
                String str = cardEntry.gotoUrl;
                if (TextUtils.isEmpty(str)) {
                    ALog.e("MiniAppProfileCardEntryService", "url is empty");
                    return false;
                }
                Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
                String strLIZLLL2 = null;
                try {
                    C2329531G0m c2329531G0m2 = (C2329531G0m) GsonUtil.fromJson(cardEntry.cardData, C2329531G0m.class);
                    if (c2329531G0m2 != null) {
                        builderBuildUpon.appendQueryParameter("sub_micro_app_id", c2329531G0m2.LIZLLL());
                    }
                } catch (JsonSyntaxException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.pro21.MiniAppProfileCardEntryService$initCardEntry$1", "ocarcl", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                }
                if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "lynx_mp_landing_page_douyin", false, 2, (Object) null)) {
                    Object objLIZ = NativeProviderFactory.LIZ(AppContextManager.INSTANCE.getApplicationContext()).LIZ("lynx_mp_landing_page", "landing_page_cache_data", "native", null);
                    if (objLIZ == null || (jSONObject = FormatExtensionKtKt.toJSONObject(objLIZ)) == null) {
                        jSONObject = new JSONObject();
                    }
                    if (jSONObject.length() > 0) {
                        builderBuildUpon.appendQueryParameter("initial_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).appendQueryParameter("miniapp_user_cache_id", AccountProxyService.get().userService().getCurUserId());
                    }
                }
                String string = builderBuildUpon.build().toString();
                c2329491G0i.e = true;
                ALog.d("MiniAppProfileCardEntryService", "onCardClick,url = " + string);
                String str2 = "";
                if (iProfileCardEntryView2 == null) {
                    context2 = null;
                } else {
                    try {
                        context2 = iProfileCardEntryView2.getContext();
                    } catch (OfgException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan1.pro21.MiniAppProfileCardEntryService$initCardEntry$1", "ocarcl", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
                        ALog.i("MiniAppProfileCardEntryService", "getDeviceId:UserService#getServerDeviceId occurred ofg exception! err=" + e2);
                    }
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, string);
                Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
                RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroApp, ""));
                try {
                    c2329531G0m = (C2329531G0m) GsonUtil.fromJson(c19408410pj2.LIZLLL.cardData, C2329531G0m.class);
                } catch (JsonSyntaxException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min.lan1.pro21.min19", "rcarcle", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    c2329531G0m = null;
                }
                if (c2329531G0m == null) {
                    strLIZ = null;
                } else {
                    try {
                        strLIZ = c2329531G0m.LIZ();
                    } catch (JsonSyntaxException e4) {
                        CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.min.lan1.pro21.min19", "rcarcle", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        c2329541G0n = null;
                    }
                }
                c2329541G0n = (C2329541G0n) GsonUtil.fromJson(strLIZ, C2329541G0n.class);
                if (c2329531G0m != null && (strLIZIZ2 = c2329531G0m.LIZIZ()) != null && strLIZIZ2.length() != 0) {
                    if (c2329531G0m != null) {
                        strLIZIZ = c2329531G0m.LIZIZ();
                    } else {
                        strLIZIZ = null;
                    }
                } else {
                    strLIZIZ = c19408410pj2.LIZLLL.subtitle;
                }
                if (c2329541G0n != null) {
                    strLIZLLL = c2329541G0n.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                if (c2329531G0m != null) {
                    strLIZLLL2 = c2329531G0m.LIZLLL();
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                String uid = c19408410pj2.LIZJ.getUid();
                if (uid != null) {
                    str2 = uid;
                }
                eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
                eventMapBuilderNewBuilder.appendParam("entrance_position", c19408410pj2.LIZ + 1);
                eventMapBuilderNewBuilder.appendParam("entrance_num", c19408410pj2.LIZIZ);
                eventMapBuilderNewBuilder.appendParam("enter_from", "person_homepage");
                eventMapBuilderNewBuilder.appendParam("service_name", "small_program");
                eventMapBuilderNewBuilder.appendParam("service_type", "common_services");
                eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
                eventMapBuilderNewBuilder.appendParam("mp_id", strLIZLLL2);
                eventMapBuilderNewBuilder.appendParam("show_name", strLIZIZ);
                eventMapBuilderNewBuilder.appendParam("show_reason", strLIZLLL);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_common_service_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card.MiniAppProfileCardEntryService", "com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card.MiniAppProfileCardEntryService", "reportCardClickEvent", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;)V", "0");
                return true;
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                C2329491G0i c2329491G0i = this.a;
                c2329491G0i.h = z;
                c2329491G0i.i = z2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageVisibleChanged,cardVisible = ");
                sb.append(z);
                sb.append(" , pageVisible = ");
                sb.append(z2);
                sb.append(", isCurView = ");
                sb.append(Intrinsics.areEqual(iProfileCardEntryView2, this.a.a));
                ALog.d("MiniAppProfileCardEntryService", StringBuilderCache.release(sb));
                if (Intrinsics.areEqual(iProfileCardEntryView2, this.a.a) && z2 && z) {
                    this.a.LIZ(c19408410pj2, fragmentActivity);
                }
            }
        };
    }

    public final void LIZIZ(String str, String str2, String str3, String str4) {
        if (this.e) {
            this.e = false;
            return;
        }
        if (str == null) {
            return;
        }
        this.g = str;
        Task.callInBackground(new ACallableS11S1000000_26(str, 0)).continueWith((Continuation) new Continuation() { // from class: X.09DY
            @Override // bolts.Continuation
            public final Object then(Task task) {
                boolean z;
                Integer numValueOf;
                String str5;
                BaseResponse baseResponse;
                BaseResponse baseResponse2;
                BaseResponse baseResponse3;
                if (task != null && (baseResponse3 = (BaseResponse) task.getResult()) != null && baseResponse3.status_code == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("requestCardShowReport failed! code = ");
                    if (task != null && (baseResponse2 = (BaseResponse) task.getResult()) != null) {
                        numValueOf = Integer.valueOf(baseResponse2.status_code);
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(",msg = ");
                    if (task != null && (baseResponse = (BaseResponse) task.getResult()) != null) {
                        str5 = baseResponse.message;
                    } else {
                        str5 = null;
                    }
                    sb.append(str5);
                    ALog.e("MiniAppProfileCardEntryService", StringBuilderCache.release(sb));
                }
                return null;
            }
        }, Task.UI_THREAD_EXECUTOR);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("mp_id", str);
        eventMapBuilderNewBuilder.appendParam("show_name", str2);
        eventMapBuilderNewBuilder.appendParam("show_reason", str3);
        eventMapBuilderNewBuilder.appendParam("show_module_type", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_common_service_title_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card.MiniAppProfileCardEntryService", "com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card.MiniAppProfileCardEntryService", "reportMiniAppShowEvent", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
