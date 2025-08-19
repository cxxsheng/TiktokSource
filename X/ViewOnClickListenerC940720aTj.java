package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.base.model.Appointment;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.pullrefresh.DoubleBallSwipeRefreshLayout;
import com.bytedance.android.livesdk.feed.services.AppointmentService;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aTj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class ViewOnClickListenerC940720aTj extends C0BF6<FeedItem> implements View.OnClickListener {
    public final Context c;
    public final Integer d;
    public final AbstractC2284191EMc e;
    public final HSImageView f;
    public final TextView g;
    public final TextView h;
    public final TextView i;
    public final TextView j;
    public final LottieAnimationView k;
    public Appointment l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f2737m;
    public String n;
    public String o;
    public final AppointmentService p;
    public Integer q;
    public DoubleBallSwipeRefreshLayout r;
    public List<Integer> s;

    @Override // X.C0BF6
    public final void onViewDetachedFromWindow() {
        this.a = false;
        this.f2737m.clear();
    }

    @Override // X.C0BF6
    public final void onViewAttachedToWindow() {
        Long lValueOf;
        this.a = true;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.r;
        if (doubleBallSwipeRefreshLayout != null && !doubleBallSwipeRefreshLayout.c) {
            List<Integer> list = this.s;
            if (list != null && CollectionsKt___CollectionsKt.contains(list, this.q)) {
                return;
            }
            AppointmentService appointmentService = this.p;
            String str = this.n;
            String str2 = this.o;
            Appointment appointment = this.l;
            Long lValueOf2 = null;
            if (appointment != null) {
                lValueOf = Long.valueOf(appointment.appointmentId);
            } else {
                lValueOf = null;
            }
            appointmentService.logAppointmentShow(null, str, str2, lValueOf);
            Integer num = this.q;
            if (num != null) {
                int iIntValue = num.intValue();
                List<Integer> list2 = this.s;
                if (list2 != null) {
                    list2.add(Integer.valueOf(iIntValue));
                }
            }
            Appointment appointment2 = this.l;
            if (appointment2 == null || !Intrinsics.areEqual(appointment2.isLiving, Boolean.TRUE)) {
                return;
            }
            HashMap map = new HashMap();
            map.put("enter_method", "live_program_list");
            map.put("enter_from_merge", "drawer_chosen");
            Appointment appointment3 = this.l;
            if (appointment3 != null) {
                lValueOf2 = Long.valueOf(appointment3.appointmentId);
            }
            map.put("program_id", String.valueOf(lValueOf2));
            C0B3N.LIZLLL("livesdk_live_show", map);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            j2(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC940720aTj.class.getName());
            j2(this, view);
        }
    }

    public static void j2(ViewOnClickListenerC940720aTj viewOnClickListenerC940720aTj, View view) {
        boolean zAreEqual;
        Map<Long, Appointment.LiveFragments> map;
        Long lValueOf;
        String str;
        Long lValueOf2;
        Boolean bool;
        Map<Long, Appointment.LiveFragments> map2;
        Appointment appointment;
        Map<Long, Appointment.LiveFragments> map3;
        Long lValueOf3;
        C0B36 liveOntologyRecord;
        Appointment appointment2 = viewOnClickListenerC940720aTj.l;
        if (appointment2 != null) {
            zAreEqual = Intrinsics.areEqual(appointment2.isLiving, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String simpleName = null;
        String strLJII = "";
        if (zAreEqual) {
            List<C2284211EMe> listLIZJ = C2284831EOo.LJFF().LIZJ();
            if (TTLiveService.getLiveService() != null) {
                ILiveService liveService = TTLiveService.getLiveService();
                if (liveService != null && (liveOntologyRecord = liveService.getLiveOntologyRecord()) != null) {
                    strLJII = liveOntologyRecord.getInnerUrl();
                } else {
                    strLJII = null;
                }
            }
            if (TextUtils.isEmpty(strLJII)) {
                for (C2284211EMe c2284211EMe : listLIZJ) {
                    if (c2284211EMe.LJIILIIL() == 5) {
                        strLJII = c2284211EMe.LJII();
                    }
                }
            }
            AppointmentService appointmentService = viewOnClickListenerC940720aTj.p;
            Appointment appointment3 = viewOnClickListenerC940720aTj.l;
            if (appointment3 != null) {
                lValueOf3 = Long.valueOf(appointment3.roomId);
            } else {
                lValueOf3 = null;
            }
            appointmentService.openLive(lValueOf3, strLJII, viewOnClickListenerC940720aTj.d, null, viewOnClickListenerC940720aTj.l, viewOnClickListenerC940720aTj.c, viewOnClickListenerC940720aTj.n);
        } else {
            Appointment appointment4 = viewOnClickListenerC940720aTj.l;
            if (appointment4 != null) {
                map = appointment4.liveExtractsMap;
            } else {
                map = null;
            }
            if (map != null && !map.isEmpty()) {
                Appointment appointment5 = viewOnClickListenerC940720aTj.l;
                if (appointment5 != null && (map2 = appointment5.liveExtractsMap) != null && !map2.isEmpty() && (appointment = viewOnClickListenerC940720aTj.l) != null && (map3 = appointment.liveExtractsMap) != null) {
                    viewOnClickListenerC940720aTj.p.openVideo(map3, viewOnClickListenerC940720aTj.c, null, viewOnClickListenerC940720aTj.n, appointment);
                }
            } else if (view != null && view.getId() == R.id.u16) {
                AppointmentService appointmentService2 = viewOnClickListenerC940720aTj.p;
                Appointment appointment6 = viewOnClickListenerC940720aTj.l;
                if (appointment6 != null) {
                    bool = appointment6.isReserved;
                } else {
                    bool = null;
                }
                Context context = viewOnClickListenerC940720aTj.c;
                Integer num = viewOnClickListenerC940720aTj.d;
                TextView mReserveButton = viewOnClickListenerC940720aTj.j;
                Intrinsics.checkNotNullExpressionValue(mReserveButton, "mReserveButton");
                appointmentService2.reserve(bool, context, num, mReserveButton, null, viewOnClickListenerC940720aTj.l, viewOnClickListenerC940720aTj.n, viewOnClickListenerC940720aTj.f2737m);
            } else {
                Appointment appointment7 = viewOnClickListenerC940720aTj.l;
                if (appointment7 != null) {
                    String str2 = appointment7.programJumpUrl;
                    if (str2 != null) {
                        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
                        Context contextLJI = C1621630sBy.LJI();
                        Intrinsics.checkNotNullExpressionValue(contextLJI, "getContext(...)");
                        iBaseBrowserService.buildFullScreenWebPage(contextLJI, str2).jump();
                        AppointmentService appointmentService3 = viewOnClickListenerC940720aTj.p;
                        String str3 = viewOnClickListenerC940720aTj.n;
                        Appointment appointment8 = viewOnClickListenerC940720aTj.l;
                        if (appointment8 != null) {
                            lValueOf2 = Long.valueOf(appointment8.appointmentId);
                        } else {
                            lValueOf2 = null;
                        }
                        appointmentService3.logClickReserve("others", null, str3, lValueOf2, "H5");
                    } else {
                        String anchorIdStr = appointment7.getAnchorIdStr();
                        if (anchorIdStr != null) {
                            HashMap map4 = new HashMap(1);
                            Appointment appointment9 = viewOnClickListenerC940720aTj.l;
                            if (appointment9 != null && (str = appointment9.secAnchorId) != null) {
                                strLJII = str;
                            }
                            map4.put("sec_user_id", strLJII);
                            ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().showUserProfile(anchorIdStr, null, map4);
                            AppointmentService appointmentService4 = viewOnClickListenerC940720aTj.p;
                            String str4 = viewOnClickListenerC940720aTj.n;
                            Appointment appointment10 = viewOnClickListenerC940720aTj.l;
                            if (appointment10 != null) {
                                lValueOf = Long.valueOf(appointment10.appointmentId);
                            } else {
                                lValueOf = null;
                            }
                            appointmentService4.logClickReserve("others", null, str4, lValueOf, "personal_page");
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC940720aTj.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.ada.AppointmentListAdapter$AppointmentItemViewHolder", "com_bytedance_android_livesdk_feed_adapter_AppointmentListAdapter$AppointmentItemViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x023c  */
    @Override // X.C0BF6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bind(com.bytedance.android.live.base.model.feed.FeedItem r12, int r13) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC940720aTj.bind(java.lang.Object, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC940720aTj(View itemView, Context context, Integer num, AbstractC2284191EMc abstractC2284191EMc) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = context;
        this.d = num;
        this.e = abstractC2284191EMc;
        this.f = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u17);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u1__res_0x7f0a89f5);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u19);
        this.i = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u1__res_0x7f0a89f3);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.u16);
        this.k = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o74);
        this.f2737m = new CompositeDisposable();
        this.n = "";
        this.o = "";
        this.p = new AppointmentService();
    }
}
