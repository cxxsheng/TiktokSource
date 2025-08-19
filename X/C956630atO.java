package X;

import O.O;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.profile.NewProfileInfoViewModel;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0atO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956630atO {
    public final String LIZ;
    public final InterfaceC956700atV LIZIZ;
    public final C955830as6 LIZJ;
    public final InterfaceC955840as7 LIZLLL;
    public final IRoom LJ;
    public final DataCenter LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;

    public final NewProfileUser LIZ() {
        return this.LIZIZ.I();
    }

    public final JSONObject LIZIZ() throws JSONException {
        String str;
        String str2;
        Map<String, String> map;
        String str3;
        Map<String, String> map2;
        JSONObject jSONObject = new JSONObject();
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        String str4 = "";
        if (filter == null || (map2 = filter.getMap()) == null || (str = map2.get("enter_from_merge")) == null) {
            str = "";
        }
        jSONObject.put("room_id", String.valueOf(this.LIZIZ.getRoom().getId()));
        jSONObject.put("author_id", String.valueOf(this.LIZIZ.getRoom().getOwnerUserIdStr()));
        jSONObject.put("chnid", str);
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
        if (filter2 != null && (map = filter2.getMap()) != null && (str3 = map.get("request_id")) != null) {
            str4 = str3;
        }
        jSONObject.put("request_id", str4);
        jSONObject.put("cid", LiveAdLog.inst().getCreativeId());
        if (!StringsKt__StringsJVMKt.startsWith$default(str, "ad_", false, 2, null) && !Intrinsics.areEqual(str, "topview") && !Intrinsics.areEqual(LiveAdLog.inst().getIsOtherChannel(), "effective_ad") && !Intrinsics.areEqual(LiveAdLog.inst().getIsOtherChannel(), "dou_plus")) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        jSONObject.put("is_from_ad", str2);
        return jSONObject;
    }

    public static String LIZJ(String str, ILiveLogFilter iLiveLogFilter) {
        String str2;
        if (iLiveLogFilter == null || (str2 = iLiveLogFilter.getMap().get(str)) == null) {
            return "";
        }
        return str2;
    }

    public static void LJFF(FragmentActivity fragmentActivity, String str) {
        if (str == null) {
            return;
        }
        ((IMiddlewareHostAction) ServiceManager.LJIIJ(IMiddlewareHostAction.class)).handleSchema(fragmentActivity, str, new Bundle());
    }

    public C956630atO(String mFromSource, NewProfileInfoViewModel profileViewModel) {
        Intrinsics.checkNotNullParameter(mFromSource, "mFromSource");
        Intrinsics.checkNotNullParameter(profileViewModel, "profileViewModel");
        this.LIZ = mFromSource;
        this.LIZIZ = profileViewModel;
        this.LIZJ = profileViewModel.s;
        this.LIZLLL = profileViewModel.k;
        this.LJ = profileViewModel.l;
        this.LJFF = profileViewModel.c;
        this.LJI = "live_is_shopping";
        this.LJII = "live_show_products";
        this.LJIIIIZZ = "live_click_products";
        this.LJIIIZ = "live_explain_product";
    }

    public final void LIZLLL(FragmentActivity fragmentActivity, String str, String str2) {
        JSONObject jSONObject;
        String currentUserIdStr;
        String str3;
        Map<String, String> map;
        String str4;
        Map<String, String> map2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        if (str.length() != 0) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            String str5 = "";
            if (filter != null) {
                String str6 = filter.getMap().get("enter_from_merge");
                if (str6 == null) {
                    str6 = "";
                }
                String str7 = filter.getMap().get("enter_method");
                if (str7 == null) {
                    str7 = "";
                }
                builderBuildUpon.appendQueryParameter("store_source_page", str6);
                builderBuildUpon.appendQueryParameter("store_source_method", str7);
            }
            builderBuildUpon.appendQueryParameter("pre_room_id", String.valueOf(this.LIZLLL.getId()));
            builderBuildUpon.appendQueryParameter("store_group_type", "live");
            builderBuildUpon.appendQueryParameter("entrance_location", str2);
            Uri uriBuild = builderBuildUpon.build();
            String queryParameter = uriBuild.getQueryParameter("entrance_info");
            try {
                if (queryParameter == null) {
                    jSONObject = new JSONObject();
                } else {
                    jSONObject = new JSONObject(queryParameter);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.use3.new47", "gesho1sc", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("NewUserProfile", O.C("generate shop schema error: ", e.getMessage()));
                jSONObject = new JSONObject();
            }
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                currentUserIdStr = "0";
            }
            jSONObject.put("uid", currentUserIdStr);
            jSONObject.put("room_id", String.valueOf(this.LIZIZ.getRoom().getId()));
            ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(IRoom.class);
            if (filter2 == null || (map2 = filter2.getMap()) == null || (str3 = map2.get("request_id")) == null) {
                str3 = "";
            }
            jSONObject.put("request_id", str3);
            ILiveLogFilter filter3 = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
            if (filter3 != null && (map = filter3.getMap()) != null && (str4 = map.get("enter_from_merge")) != null) {
                str5 = str4;
            }
            jSONObject.put("chnid", str5);
            jSONObject.put("live_guide_store", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(LIZIZ()));
            String string = UriUtils.removeQueryParameter(uriBuild, "entrance_info").buildUpon().appendQueryParameter("entrance_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)).build().toString();
            if (string != null) {
                LJFF(fragmentActivity, string);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(androidx.fragment.app.FragmentActivity r20, java.lang.String r21, com.bytedance.android.live.base.model.user.IBaseUser r22) {
        /*
            Method dump skipped, instructions count: 454
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C956630atO.LJ(androidx.fragment.app.FragmentActivity, java.lang.String, com.bytedance.android.live.base.model.user.IBaseUser):void");
    }
}
