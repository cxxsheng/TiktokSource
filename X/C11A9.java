package X;

import Y.ACListenerS54S0100000_17;
import Y.AObjectS142S0100000_2;
import Y.AObjectS75S0200000_19;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live_ad.utils.LiveAdUtilsKt;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.LiveDynamicViewModel;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* renamed from: X.11A9, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11A9 implements InterfaceC19407610pb {
    public static LiveDynamicViewModel b;
    public static boolean c;
    public static final C11A9 a = new C11A9();
    public static final C11AC d = new C11AC();
    public static final C1007560cDX e = new C1007560cDX();

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    public static Uri.Builder LIZ(String str, Map map) {
        Uri uri = Uri.parse(str);
        Intrinsics.checkNotNull(uri);
        Set<String> queryParameterNamesSafely = SchemaUtilsKt.getQueryParameterNamesSafely(uri);
        Uri.Builder builderClearQuery = Uri.parse(str).buildUpon().clearQuery();
        if (StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://webcast_anchor_dynamic", false, 2, null)) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            for (Map.Entry entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            Intrinsics.checkNotNull(builderBuildUpon);
            return builderBuildUpon;
        }
        if (!CollectionUtils.isEmpty(queryParameterNamesSafely) && queryParameterNamesSafely != null) {
            for (String str2 : queryParameterNamesSafely) {
                String queryParameter = uri.getQueryParameter(str2);
                if (!TextUtils.isEmpty(queryParameter)) {
                    if ("url".equals(str2)) {
                        Uri element = Uri.parse(queryParameter);
                        for (Map.Entry entry2 : map.entrySet()) {
                            Intrinsics.checkNotNullExpressionValue(element, "element");
                            String str3 = (String) entry2.getKey();
                            String str4 = (String) entry2.getValue();
                            if (str4 == null) {
                                str4 = "";
                            }
                            element = LiveAdUtilsKt.LIZIZ(element, str3, str4);
                        }
                        queryParameter = element.toString();
                    }
                    builderClearQuery.appendQueryParameter(str2, queryParameter);
                }
            }
        }
        Intrinsics.checkNotNull(builderClearQuery);
        return builderClearQuery;
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, final FragmentActivity fragmentActivity) {
        Object obj;
        String str;
        String str2;
        LiveDynamicViewModel liveDynamicViewModel;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        int i;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String str3;
        Long lLIZIZ;
        Long lLIZLLL;
        List<Integer> listLJFF;
        long jLongValue;
        Long lLIZ;
        int i2;
        Integer numLJI;
        int iIntValue;
        Integer numLJII;
        int iIntValue2;
        Integer numLJIIIIZZ;
        boolean z;
        Integer numLJI2;
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        LiveDynamicViewModel liveDynamicViewModel2 = new LiveDynamicViewModel();
        Map<String, Object> map = c19408410pj.LJ;
        Boolean boolValueOf = null;
        if (map != null) {
            obj = map.get("PARAM_IS_MY_PROFILE");
        } else {
            obj = null;
        }
        if (!(obj instanceof Boolean)) {
            obj = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(obj, Boolean.TRUE);
        liveDynamicViewModel2.LJIILIIL = zAreEqual;
        if (zAreEqual) {
            str = "personal_homepage";
        } else {
            str = "others_homepage";
        }
        liveDynamicViewModel2.LJIIIIZZ = str;
        if (liveDynamicViewModel2.LJIILIIL) {
            str2 = "personal_center";
        } else {
            str2 = "others_center";
        }
        liveDynamicViewModel2.LJIIIZ = str2;
        liveDynamicViewModel2.LJIIJ = "click";
        liveDynamicViewModel2.LJIIJJI = c19408410pj.LIZJ;
        b = liveDynamicViewModel2;
        try {
            CardEntry cardEntry = c19408410pj.LIZLLL;
            if (cardEntry != null && (str3 = cardEntry.cardData) != null) {
                C11AB c11ab = (C11AB) new Gson().fromJson(str3, C11AB.class);
                LiveDynamicViewModel liveDynamicViewModel3 = b;
                if (liveDynamicViewModel3 != null) {
                    liveDynamicViewModel3.LJ = c11ab;
                    if (c11ab != null && (numLJI2 = c11ab.LJI()) != null && numLJI2.equals(1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    liveDynamicViewModel3.LIZIZ = z;
                }
                LiveDynamicViewModel liveDynamicViewModel4 = b;
                if (liveDynamicViewModel4 != null) {
                    if (c11ab != null && (numLJIIIIZZ = c11ab.LJIIIIZZ()) != null) {
                        iIntValue2 = numLJIIIIZZ.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    liveDynamicViewModel4.LIZJ = iIntValue2;
                }
                LiveDynamicViewModel liveDynamicViewModel5 = b;
                if (liveDynamicViewModel5 != null) {
                    if (c11ab != null && (numLJII = c11ab.LJII()) != null) {
                        iIntValue = numLJII.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    liveDynamicViewModel5.LIZLLL = iIntValue;
                }
                LiveDynamicViewModel liveDynamicViewModel6 = b;
                if (liveDynamicViewModel6 != null) {
                    if (c11ab != null && (numLJI = c11ab.LJI()) != null && numLJI.equals(1)) {
                        i2 = 0;
                    } else {
                        i2 = 1;
                    }
                    liveDynamicViewModel6.LJIIL = i2;
                }
                LiveDynamicViewModel liveDynamicViewModel7 = b;
                if (liveDynamicViewModel7 != null) {
                    if (c11ab != null && (lLIZ = c11ab.LIZ()) != null) {
                        jLongValue = lLIZ.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    liveDynamicViewModel7.LJIILJJIL = jLongValue;
                }
                LiveDynamicViewModel liveDynamicViewModel8 = b;
                if (liveDynamicViewModel8 != null) {
                    if (c11ab == null) {
                        listLJFF = null;
                    } else {
                        listLJFF = c11ab.LJFF();
                    }
                    liveDynamicViewModel8.LJIILL = listLJFF;
                }
                if (b != null && c11ab != null && (lLIZLLL = c11ab.LIZLLL()) != null) {
                    lLIZLLL.longValue();
                }
                if (b != null && c11ab != null && (lLIZIZ = c11ab.LIZIZ()) != null) {
                    lLIZIZ.longValue();
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.car1.liv379", "incarent1", "java/lang/Exception", ProfileManager.VERSION);
        }
        c = false;
        LiveDynamicViewModel liveDynamicViewModel9 = b;
        if (liveDynamicViewModel9 != null) {
            boolValueOf = Boolean.valueOf(liveDynamicViewModel9.LJIILIIL);
        }
        LiveDynamicViewModel liveDynamicViewModel10 = b;
        if (liveDynamicViewModel10 == null || liveDynamicViewModel10.LIZLLL != 2 || (((liveDynamicViewModel = b) != null && liveDynamicViewModel.LIZJ == 0) || !Intrinsics.areEqual(boolValueOf, Boolean.FALSE))) {
            LiveDynamicViewModel liveDynamicViewModel11 = b;
            if (liveDynamicViewModel11 != null) {
                liveDynamicViewModel11.LJIIL = 0;
            }
        } else {
            c = true;
            CardEntry cardEntry2 = c19408410pj.LIZLLL;
            if (cardEntry2 != null && cardEntry2.cardData != null) {
                if (fragmentActivity != null) {
                    if (iProfileCardEntryView != null) {
                        LiveDynamicViewModel liveDynamicViewModel12 = b;
                        if (liveDynamicViewModel12 != null && liveDynamicViewModel12.LIZIZ) {
                            i = R.string.__res_0x7f116f63;
                        } else {
                            i = R.string.__res_0x7f116f64;
                        }
                        iProfileCardEntryView.LJIIIZ(ContextCompat.getString(fragmentActivity, i));
                        LiveDynamicViewModel liveDynamicViewModel13 = b;
                        if (liveDynamicViewModel13 != null && liveDynamicViewModel13.LIZIZ) {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f061607);
                        } else {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f061606);
                        }
                        iProfileCardEntryView.LJII(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    }
                    LiveDynamicViewModel liveDynamicViewModel14 = b;
                    if (liveDynamicViewModel14 != null && (nextLiveData2 = liveDynamicViewModel14.LJFF) != null) {
                        nextLiveData2.observe(fragmentActivity, new AObjectS75S0200000_19(fragmentActivity, iProfileCardEntryView, 6));
                    }
                    LiveDynamicViewModel liveDynamicViewModel15 = b;
                    if (liveDynamicViewModel15 != null && (nextLiveData = liveDynamicViewModel15.LJI) != null) {
                        nextLiveData.observe(fragmentActivity, new AObjectS142S0100000_2(fragmentActivity, 94));
                    }
                }
                if (iProfileCardEntryView != null) {
                    iProfileCardEntryView.setSubTitleOnClickListener(new ACListenerS54S0100000_17(c19408410pj, 37));
                }
            }
        }
        return new InterfaceC19408910po() { // from class: X.11AA
            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z2, boolean z3) {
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
            public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z2, boolean z3, int i3) {
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
                if (new SSettingKey<Boolean>() { // from class: X.0OqO
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    C11A9.d.a = null;
                }
                EventCenter.unregisterJsEventSubscriber("livesdk_dynamic_appointment_make", C11A9.d);
                EventCenter.unregisterJsEventSubscriber("livesdk_dynamic_page_show_time", C11A9.e);
                LiveDynamicViewModel liveDynamicViewModel16 = C11A9.b;
                if (liveDynamicViewModel16 != null) {
                    FragmentActivity fragmentActivity2 = fragmentActivity;
                    Disposable disposable = liveDynamicViewModel16.LIZ;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    if (fragmentActivity2 != null) {
                        liveDynamicViewModel16.LJFF.removeObservers(fragmentActivity2);
                        liveDynamicViewModel16.LJI.removeObservers(fragmentActivity2);
                    }
                }
                C11A9.b = null;
                C11A9.c = false;
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                iProfileCardEntryView2.LIZJ(c19408410pj2);
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z2) throws JSONException, NumberFormatException {
                Long lValueOf;
                String uid;
                Integer numValueOf;
                String str4;
                User user;
                LiveDynamicViewModel liveDynamicViewModel16;
                User user2;
                LiveDynamicViewModel liveDynamicViewModel17;
                String curUserId = AccountProxyService.userService().getCurUserId();
                if (z2) {
                    if (C11A9.c && (liveDynamicViewModel17 = C11A9.b) != null) {
                        liveDynamicViewModel17.LIZJ();
                    }
                    LiveDynamicViewModel liveDynamicViewModel18 = C11A9.b;
                    String uid2 = null;
                    if (liveDynamicViewModel18 != null) {
                        lValueOf = Long.valueOf(liveDynamicViewModel18.LJIILJJIL);
                    } else {
                        lValueOf = null;
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    if (c19408410pj2 != null && (user2 = c19408410pj2.LIZJ) != null) {
                        uid = user2.getUid();
                    } else {
                        uid = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("anchor_id", uid);
                    if (c19408410pj2 != null) {
                        numValueOf = Integer.valueOf(c19408410pj2.LIZ + 1);
                    } else {
                        numValueOf = null;
                    }
                    eventMapBuilderNewBuilder.appendParam("orientation_order", numValueOf);
                    LiveDynamicViewModel liveDynamicViewModel19 = C11A9.b;
                    if (liveDynamicViewModel19 != null && liveDynamicViewModel19.LIZLLL == 10 && lValueOf != null && lValueOf.longValue() != 0 && (liveDynamicViewModel16 = C11A9.b) != null && !liveDynamicViewModel16.LJIILIIL && !liveDynamicViewModel16.LIZIZ) {
                        str4 = ProfileManager.VERSION;
                    } else {
                        str4 = "0";
                    }
                    eventMapBuilderNewBuilder.appendParam("is_preview_exposed", str4);
                    if (c19408410pj2 != null && (user = c19408410pj2.LIZJ) != null) {
                        uid2 = user.getUid();
                    }
                    eventMapBuilderNewBuilder.appendParam("is_anchor", Intrinsics.areEqual(uid2, curUserId) ? 1 : 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_show_live_trend_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.cardentry.LiveDynamicCardEntryService", "com.ss.android.ugc.aweme.profile.cardentry.LiveDynamicCardEntryService$initCardEntry$3", "visibleChangeOnScroll", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;Z)V", "0");
                }
            }

            @Override // X.InterfaceC19408910po
            public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                Long lValueOf;
                String str4;
                String str5;
                String str6;
                String str7;
                LiveDynamicViewModel liveDynamicViewModel16;
                LiveDynamicViewModel liveDynamicViewModel17;
                String str8;
                if (c19408410pj2 == null || iProfileCardEntryView2 == null) {
                    return false;
                }
                LiveDynamicViewModel liveDynamicViewModel18 = C11A9.b;
                if (liveDynamicViewModel18 != null) {
                    lValueOf = Long.valueOf(liveDynamicViewModel18.LJIILJJIL);
                } else {
                    lValueOf = null;
                }
                C635840Oq3 c635840Oq3 = new SSettingKey<Boolean>() { // from class: X.0Oq3
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                };
                Boolean value = c635840Oq3.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                if (value.booleanValue()) {
                    C11AC c11ac = C11A9.d;
                    c11ac.a = iProfileCardEntryView2;
                    EventCenter.registerJsEventSubscriber("livesdk_dynamic_appointment_make", c11ac);
                }
                C1007560cDX c1007560cDX = C11A9.e;
                EventCenter.unregisterJsEventSubscriber("livesdk_dynamic_page_show_time", c1007560cDX);
                c1007560cDX.a = Long.valueOf(System.currentTimeMillis());
                EventCenter.registerJsEventSubscriber("livesdk_dynamic_page_show_time", c1007560cDX);
                Boolean value2 = c635840Oq3.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                boolean zBooleanValue = value2.booleanValue();
                String str9 = ProfileManager.VERSION;
                if (zBooleanValue && (liveDynamicViewModel16 = C11A9.b) != null && liveDynamicViewModel16.LIZLLL == 10 && lValueOf != null && lValueOf.longValue() != 0 && (liveDynamicViewModel17 = C11A9.b) != null && !liveDynamicViewModel17.LJIILIIL && !liveDynamicViewModel17.LIZIZ) {
                    long jLongValue2 = lValueOf.longValue();
                    String str10 = c19408410pj2.LIZLLL.gotoUrl;
                    if (str10 != null) {
                        Pair[] pairArr = new Pair[6];
                        LiveDynamicViewModel liveDynamicViewModel19 = C11A9.b;
                        if (liveDynamicViewModel19 == null || (str8 = liveDynamicViewModel19.LJIIIIZZ) == null) {
                            str8 = "";
                        }
                        pairArr[0] = TuplesKt.to("enter_from_merge", str8);
                        pairArr[1] = TuplesKt.to("enter_method", "live_cell");
                        pairArr[2] = TuplesKt.to("source", "10042");
                        pairArr[3] = TuplesKt.to("make_appoint_id", String.valueOf(jLongValue2));
                        LiveDynamicViewModel liveDynamicViewModel20 = C11A9.b;
                        if (liveDynamicViewModel20 == null || liveDynamicViewModel20.LIZLLL != 10) {
                            str9 = "0";
                        }
                        pairArr[4] = TuplesKt.to("is_preview_exposed", str9);
                        pairArr[5] = TuplesKt.to("orientation_order", Integer.valueOf(c19408410pj2.LIZ + 1).toString());
                        SmartRouter.buildRoute(fragmentActivity2, C11A9.LIZ(str10, MapsKt__MapsKt.mutableMapOf(pairArr)).toString()).open();
                    }
                    return true;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c19408410pj2.LIZLLL.gotoUrl);
                sb.append("&enter_from_merge=");
                LiveDynamicViewModel liveDynamicViewModel21 = C11A9.b;
                if (liveDynamicViewModel21 != null) {
                    str4 = liveDynamicViewModel21.LJIIIIZZ;
                } else {
                    str4 = null;
                }
                sb.append(str4);
                sb.append("&enter_method=");
                LiveDynamicViewModel liveDynamicViewModel22 = C11A9.b;
                if (liveDynamicViewModel22 != null) {
                    str5 = liveDynamicViewModel22.LJIIIZ;
                } else {
                    str5 = null;
                }
                sb.append(str5);
                String strRelease = StringBuilderCache.release(sb);
                Pair[] pairArr2 = new Pair[4];
                LiveDynamicViewModel liveDynamicViewModel23 = C11A9.b;
                if (liveDynamicViewModel23 == null || (str6 = liveDynamicViewModel23.LJIIIIZZ) == null) {
                    str6 = "";
                }
                pairArr2[0] = TuplesKt.to("enter_from_merge", str6);
                LiveDynamicViewModel liveDynamicViewModel24 = C11A9.b;
                if (liveDynamicViewModel24 == null || (str7 = liveDynamicViewModel24.LJIIIZ) == null) {
                    str7 = "";
                }
                pairArr2[1] = TuplesKt.to("enter_method", str7);
                LiveDynamicViewModel liveDynamicViewModel25 = C11A9.b;
                if (liveDynamicViewModel25 == null || liveDynamicViewModel25.LIZLLL != 10) {
                    str9 = "0";
                }
                pairArr2[2] = TuplesKt.to("is_preview_exposed", str9);
                pairArr2[3] = TuplesKt.to("orientation_order", Integer.valueOf(c19408410pj2.LIZ + 1).toString());
                SmartRouter.buildRoute(fragmentActivity2, C11A9.LIZ(strRelease, MapsKt__MapsKt.mutableMapOf(pairArr2)).toString()).open();
                return true;
            }
        };
    }
}
