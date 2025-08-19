package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.live.broadcast.AnnouncementDataSource;
import com.bytedance.android.live.broadcast.dialog.AnnounceCreateSuccessDialog;
import com.bytedance.android.live.broadcast.utils.AnnounceCalendarUtil;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announce.AnnouncementTimeHelper;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.189N, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C189N extends AbstractC212786188v {
    public static final /* synthetic */ KProperty<Object>[] n;
    public final C951570alE k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f4455m;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C189N.class, "closeCreateDialog", "getCloseCreateDialog()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C189N.class, "showAddCalendarAlert", "getShowAddCalendarAlert()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl2);
        n = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // X.AbstractC212786188v
    public final void el1(C289320BFn action) {
        C182W c182w;
        String str;
        Activity currentActivity;
        C09B5<AnnouncementInfo> c09b5;
        AnnouncementInfo value;
        Intrinsics.checkNotNullParameter(action, "action");
        if ((action instanceof C18A2) && ((C18A2) action).LIZ) {
            C1487900oiH.LIZIZ(C189H.LIZ(Integer.valueOf(this.i)));
            final Context context = this.b;
            if (context != null && this.h != null) {
                int i = this.i;
                String str2 = this.l;
                AnnouncementTimeHelper announcementTimeHelper = AnnouncementTimeHelper.LIZ;
                AnnouncementDataSource announcementDataSourceLIZJ = AnnouncementDataSource.Companion.LIZJ(context);
                if (announcementDataSourceLIZJ != null && (c09b5 = announcementDataSourceLIZJ.b) != null && (value = c09b5.getValue()) != null) {
                    c182w = value.dateInfo;
                } else {
                    c182w = null;
                }
                List<Integer> scheduledWeekdays = announcementTimeHelper.getScheduledWeekdays(c182w, false);
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("is_anchor", "true");
                final String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                pairArr[1] = TuplesKt.to("appointment_id", str2);
                pairArr[2] = TuplesKt.to("enter_method", C189H.LIZ(Integer.valueOf(i)));
                pairArr[3] = TuplesKt.to("enter_from", "appointment");
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                final C18AU c18au = new C18AU(context);
                final LinkedHashMap linkedHashMap = new LinkedHashMap();
                C189F.LIZJ(i, linkedHashMap);
                Object obj = mapMutableMapOf.get("is_anchor");
                if (obj == null) {
                    obj = "";
                }
                linkedHashMap.put("is_anchor", obj);
                if (scheduledWeekdays != null && (!scheduledWeekdays.isEmpty())) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_cycle", str);
                Object obj2 = mapMutableMapOf.get("enter_method");
                if (obj2 == null) {
                    obj2 = "";
                }
                linkedHashMap.put("enter_method", obj2);
                Object obj3 = mapMutableMapOf.get("enter_from");
                if (obj3 == null) {
                    obj3 = "";
                }
                linkedHashMap.put("enter_from", obj3);
                Object obj4 = mapMutableMapOf.get("appointment_id");
                if (obj4 == null) {
                    obj4 = "";
                }
                linkedHashMap.put("appointment_id", obj4);
                Object obj5 = mapMutableMapOf.get("enter_from_merge");
                if (obj5 == null) {
                    obj5 = "";
                }
                linkedHashMap.put("enter_from_merge", obj5);
                if (c18au.LIZIZ()) {
                    C189F.LJI("livesdk_live_announce_calendar_add_success", linkedHashMap);
                    String str4 = (String) mapMutableMapOf.get("appointment_id");
                    if (str4 != null) {
                        str3 = str4;
                    }
                    AnnounceCalendarUtil.Companion.LIZ(c18au, context, true, null, scheduledWeekdays, str3);
                } else {
                    IHostApp iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class);
                    if (iHostApp != null && (currentActivity = iHostApp.getCurrentActivity()) != null) {
                        String str5 = (String) mapMutableMapOf.get("appointment_id");
                        if (str5 != null) {
                            str3 = str5;
                        }
                        SettingKey<Boolean> settingKey = C0WW3.LIZ;
                        new C21244117y8(currentActivity).LIZIZ(new InterfaceC1774330wAG() { // from class: X.189Y
                            public final /* synthetic */ boolean LIZ = true;
                            public final /* synthetic */ boolean LJ = true;
                            public final /* synthetic */ C18AO LJFF = null;

                            @Override // X.InterfaceC1774330wAG
                            public final void LIZ(String... permissions) {
                                Intrinsics.checkNotNullParameter(permissions, "permissions");
                                ToastUtil.centerToast(R.string.__res_0x7f118fab);
                            }

                            @Override // X.InterfaceC1774330wAG
                            public final void LIZJ(String... permissions) {
                                Intrinsics.checkNotNullParameter(permissions, "permissions");
                                if (this.LIZ) {
                                    C189F.LJI("livesdk_live_announce_calendar_add_success", linkedHashMap);
                                    AnnounceCalendarUtil.Companion.LIZ(c18au, context, this.LJ, this.LJFF, null, str3);
                                } else {
                                    AnnounceCalendarUtil.Companion.LIZJ(c18au, context, str3);
                                }
                            }
                        }, null, TokenCert.Companion.with("bpea-live_announcement_request_calendar"), "android.permission.WRITE_CALENDAR");
                    }
                }
            }
            ((InterfaceC1616790s4A) this.k.LIZ(this, n[0])).LIZ(Unit.INSTANCE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C189N(Context context, AnnounceCreateSuccessDialog lifeOwner) {
        super(context, lifeOwner);
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        this.k = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.f4455m = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(context, 27));
    }
}
