package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.utils.GsonUtil;

/* renamed from: X.1G0l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329521G0l implements InterfaceC19407610pb {
    public C19408410pj a;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    public static void LIZ(C19408410pj c19408410pj) {
        String strLIZ;
        String strLIZ2;
        C2329531G0m c2329531G0m;
        if (c19408410pj == null) {
            return;
        }
        String strLIZIZ = null;
        try {
            c2329531G0m = (C2329531G0m) GsonUtil.fromJson(c19408410pj.LIZLLL.cardData, C2329531G0m.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.pro21.off7", "rcarse", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
        }
        if (c2329531G0m == null) {
            strLIZ = null;
        } else {
            try {
                strLIZ = c2329531G0m.LIZ();
            } catch (JsonSyntaxException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan1.pro21.off7", "rcarse", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            }
        }
        C2329541G0n c2329541G0n = (C2329541G0n) GsonUtil.fromJson(strLIZ, C2329541G0n.class);
        if (c2329541G0n == null) {
            strLIZ2 = null;
        } else {
            strLIZ2 = c2329541G0n.LIZ();
            strLIZIZ = c2329541G0n.LIZIZ();
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String uid = c19408410pj.LIZJ.getUid();
        if (uid == null) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
        eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
        eventMapBuilderNewBuilder.appendParam("mp_id", strLIZ2);
        eventMapBuilderNewBuilder.appendParam("show_name_type", strLIZIZ);
        eventMapBuilderNewBuilder.appendParam("show_main_title_name", c19408410pj.LIZLLL.title);
        eventMapBuilderNewBuilder.appendParam("show_sub_title_name", c19408410pj.LIZLLL.subtitle);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_official_mp_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card.OfficialMiniAppProfileCardEntryService", "com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card.OfficialMiniAppProfileCardEntryService", "reportCardShowEvent", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;)V", "0");
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        this.a = c19408410pj;
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        return new InterfaceC19408910po() { // from class: X.1G0k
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
                ALog.d("OfficialMiniAppProfileCardEntryService", "onClearData");
                this.a.a = null;
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                ALog.d("OfficialMiniAppProfileCardEntryService", "onUpdateCardEventParams");
                if (iProfileCardEntryView2 != null) {
                    iProfileCardEntryView2.LIZJ(c19408410pj2);
                    this.a.a = c19408410pj2;
                    iProfileCardEntryView2.LIZJ(c19408410pj2);
                }
            }

            @Override // X.InterfaceC19408910po
            public final void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("visibleChangeOnScroll,visible = ");
                sb.append(z);
                ALog.d("OfficialMiniAppProfileCardEntryService", StringBuilderCache.release(sb));
                if (z) {
                    this.a.getClass();
                    C2329521G0l.LIZ(c19408410pj2);
                }
            }

            @Override // X.InterfaceC19408910po
            public final boolean LJFF(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                String strLIZ;
                String strLIZ2;
                C2329531G0m c2329531G0m;
                C2329521G0l c2329521G0l = this.a;
                C19408410pj c19408410pj3 = c2329521G0l.a;
                if (c19408410pj3 != null) {
                    c19408410pj2 = c19408410pj3;
                }
                c2329521G0l.getClass();
                if (c19408410pj2 != null) {
                    String strLIZIZ = null;
                    try {
                        c2329531G0m = (C2329531G0m) GsonUtil.fromJson(c19408410pj2.LIZLLL.cardData, C2329531G0m.class);
                    } catch (JsonSyntaxException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan1.pro21.off7", "rcarcle", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                    }
                    if (c2329531G0m == null) {
                        strLIZ = null;
                    } else {
                        try {
                            strLIZ = c2329531G0m.LIZ();
                        } catch (JsonSyntaxException e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan1.pro21.off7", "rcarcle", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                        }
                    }
                    C2329541G0n c2329541G0n = (C2329541G0n) GsonUtil.fromJson(strLIZ, C2329541G0n.class);
                    if (c2329541G0n == null) {
                        strLIZ2 = null;
                    } else {
                        strLIZ2 = c2329541G0n.LIZ();
                        strLIZIZ = c2329541G0n.LIZIZ();
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    String uid = c19408410pj2.LIZJ.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                    eventMapBuilderNewBuilder.appendParam("_param_for_special", "micro_app");
                    eventMapBuilderNewBuilder.appendParam("mp_id", strLIZ2);
                    eventMapBuilderNewBuilder.appendParam("show_name_type", strLIZIZ);
                    eventMapBuilderNewBuilder.appendParam("show_main_title_name", c19408410pj2.LIZLLL.title);
                    eventMapBuilderNewBuilder.appendParam("show_sub_title_name", c19408410pj2.LIZLLL.subtitle);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_official_mp_entrance_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card.OfficialMiniAppProfileCardEntryService", "com.ss.android.ugc.aweme.miniapp_impl.landingpage.profile_card.OfficialMiniAppProfileCardEntryService", "reportCardClickEvent", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;)V", "0");
                    return false;
                }
                return false;
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPageVisibleChanged,cardVisible = ");
                sb.append(z);
                sb.append(" , pageVisible = ");
                sb.append(z2);
                ALog.d("OfficialMiniAppProfileCardEntryService", StringBuilderCache.release(sb));
                if (z2 && z) {
                    this.a.getClass();
                    C2329521G0l.LIZ(c19408410pj2);
                }
            }
        };
    }
}
