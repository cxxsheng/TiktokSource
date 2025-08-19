package X;

import X.C0XNL;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesResponse;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardBanner;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.MemberSchema;
import com.ss.android.ugc.aweme.live.goodsshelves.topbar.view.LiveLocalLifeTopBarFunctionView;
import com.ss.android.ugc.aweme.live.goodsshelves.ui.GoodsShelvesContentFragment;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS181S1100000_4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Y3, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08Y3 extends C08Y5 {
    public LinearLayout c;
    public DmtTextView d;
    public DmtTextView e;
    public DmtTextView f;
    public View g;
    public DmtTextView h;
    public LiveLocalLifeTopBarFunctionView i;
    public LiveLocalLifeCardBanner j;
    public C1GS9 k;

    public final LiveLocalLifeCardBanner getCardBanner() {
        return this.j;
    }

    public final C1GS9 getCouponMigrationInfo() {
        return this.k;
    }

    public final LiveLocalLifeTopBarFunctionView getFuntionView() {
        return this.i;
    }

    public final DmtTextView getPoiCity() {
        return this.f;
    }

    public final DmtTextView getPoiDistrictTown() {
        return this.h;
    }

    public final DmtTextView getPoiName() {
        return this.d;
    }

    public final LinearLayout getPoiNameLayout() {
        return this.c;
    }

    public final View getSplitLine() {
        return this.g;
    }

    public final DmtTextView getUserDistance() {
        return this.e;
    }

    public final void setCardBanner(LiveLocalLifeCardBanner liveLocalLifeCardBanner) {
        this.j = liveLocalLifeCardBanner;
    }

    public final void setCouponMigrationInfo(C1GS9 c1gs9) {
        this.k = c1gs9;
    }

    public final void setFuntionView(LiveLocalLifeTopBarFunctionView liveLocalLifeTopBarFunctionView) {
        this.i = liveLocalLifeTopBarFunctionView;
    }

    public final void setPoiCity(DmtTextView dmtTextView) {
        this.f = dmtTextView;
    }

    public final void setPoiDistrictTown(DmtTextView dmtTextView) {
        this.h = dmtTextView;
    }

    public final void setPoiName(DmtTextView dmtTextView) {
        this.d = dmtTextView;
    }

    public final void setPoiNameLayout(LinearLayout linearLayout) {
        this.c = linearLayout;
    }

    public final void setSplitLine(View view) {
        this.g = view;
    }

    public final void setUserDistance(DmtTextView dmtTextView) {
        this.e = dmtTextView;
    }

    @Override // X.C08Y5, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.top2.v.LiveLocalLifeSingleStoreShelfTopBar", "com_ss_android_ugc_aweme_live_goodsshelves_topbar_view_LiveLocalLifeSingleStoreShelfTopBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08Y3(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d297b, this, true);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t64);
        this.d = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t63);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._30s_res_0x7f0ac295);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ttt);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t_t_res_0x7f0a852c);
        this.h = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tzr);
        this.i = (LiveLocalLifeTopBarFunctionView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jpl);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.t2q);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 3041));
        }
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS42S0100000_4(this, 386));
        }
        this.j = new LiveLocalLifeCardBanner();
    }

    @Override // X.C08Y5
    public final void LIZ(LiveGoodsShelvesResponse liveGoodsShelvesResponse, String anchorId, Fragment fragment) {
        String poiName;
        boolean z;
        String userDistance;
        String member_schema_url;
        int i;
        int i2;
        int i3;
        int i4;
        GoodsShelvesContentFragment goodsShelvesContentFragment;
        Object obj;
        String poiDistrict;
        String poiTown;
        String poiCity;
        String userDistance2;
        String poiName2;
        Intrinsics.checkNotNullParameter(liveGoodsShelvesResponse, "liveGoodsShelvesResponse");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.LIZ(liveGoodsShelvesResponse, anchorId, fragment);
        setLiveLifeTopbarShowInfo(new C08Y7());
        this.j = liveGoodsShelvesResponse.getCard_banner();
        LinearLayout linearLayout = this.c;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LiveLocalLifeCardBanner liveLocalLifeCardBanner = this.j;
        final String string = null;
        if (liveLocalLifeCardBanner != null) {
            poiName = liveLocalLifeCardBanner.getPoiName();
        } else {
            poiName = null;
        }
        if (!TextUtils.isEmpty(poiName)) {
            LinearLayout linearLayout2 = this.c;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            C08Y7 liveLifeTopbarShowInfo = getLiveLifeTopbarShowInfo();
            if (liveLifeTopbarShowInfo != null) {
                liveLifeTopbarShowInfo.LIZ = true;
            }
        } else {
            LinearLayout linearLayout3 = this.c;
            if (linearLayout3 != null) {
                linearLayout3.setVisibility(8);
            }
        }
        DmtTextView dmtTextView = this.d;
        if (dmtTextView != null) {
            LiveLocalLifeCardBanner liveLocalLifeCardBanner2 = this.j;
            if (liveLocalLifeCardBanner2 != null) {
                poiName2 = liveLocalLifeCardBanner2.getPoiName();
            } else {
                poiName2 = null;
            }
            dmtTextView.setText(poiName2);
        }
        DmtTextView dmtTextView2 = this.e;
        if (dmtTextView2 != null) {
            LiveLocalLifeCardBanner liveLocalLifeCardBanner3 = this.j;
            if (liveLocalLifeCardBanner3 != null) {
                userDistance2 = liveLocalLifeCardBanner3.getUserDistance();
            } else {
                userDistance2 = null;
            }
            dmtTextView2.setText(userDistance2);
        }
        DmtTextView dmtTextView3 = this.f;
        if (dmtTextView3 != null) {
            LiveLocalLifeCardBanner liveLocalLifeCardBanner4 = this.j;
            if (liveLocalLifeCardBanner4 != null) {
                poiCity = liveLocalLifeCardBanner4.getPoiCity();
            } else {
                poiCity = null;
            }
            dmtTextView3.setText(poiCity);
        }
        DmtTextView dmtTextView4 = this.h;
        if (dmtTextView4 != null) {
            StringBuilder sb = StringBuilderCache.get();
            LiveLocalLifeCardBanner liveLocalLifeCardBanner5 = this.j;
            String str = "";
            if (liveLocalLifeCardBanner5 == null || (poiDistrict = liveLocalLifeCardBanner5.getPoiDistrict()) == null) {
                poiDistrict = "";
            }
            sb.append(poiDistrict);
            sb.append(' ');
            LiveLocalLifeCardBanner liveLocalLifeCardBanner6 = this.j;
            if (liveLocalLifeCardBanner6 != null && (poiTown = liveLocalLifeCardBanner6.getPoiTown()) != null) {
                str = poiTown;
            }
            sb.append(str);
            dmtTextView4.setText(StringBuilderCache.release(sb));
        }
        LiveLocalLifeCardBanner liveLocalLifeCardBanner7 = this.j;
        if (liveLocalLifeCardBanner7 != null && liveLocalLifeCardBanner7.getUserLocateScene() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            DmtTextView dmtTextView5 = this.f;
            if (dmtTextView5 != null) {
                dmtTextView5.setVisibility(0);
            }
            View view = this.g;
            if (view != null) {
                view.setVisibility(8);
            }
            DmtTextView dmtTextView6 = this.e;
            if (dmtTextView6 != null) {
                dmtTextView6.setVisibility(8);
            }
            DmtTextView dmtTextView7 = this.h;
            if (dmtTextView7 != null) {
                dmtTextView7.setVisibility(8);
            }
        } else {
            LiveLocalLifeCardBanner liveLocalLifeCardBanner8 = this.j;
            if (liveLocalLifeCardBanner8 != null && liveLocalLifeCardBanner8.getUserLocateScene() == 2) {
                DmtTextView dmtTextView8 = this.f;
                if (dmtTextView8 != null) {
                    dmtTextView8.setVisibility(0);
                }
                View view2 = this.g;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                DmtTextView dmtTextView9 = this.e;
                if (dmtTextView9 != null) {
                    dmtTextView9.setVisibility(8);
                }
                DmtTextView dmtTextView10 = this.h;
                if (dmtTextView10 != null) {
                    dmtTextView10.setVisibility(8);
                }
            } else {
                LiveLocalLifeCardBanner liveLocalLifeCardBanner9 = this.j;
                if (liveLocalLifeCardBanner9 != null) {
                    userDistance = liveLocalLifeCardBanner9.getUserDistance();
                } else {
                    userDistance = null;
                }
                if (TextUtils.isEmpty(userDistance)) {
                    DmtTextView dmtTextView11 = this.f;
                    if (dmtTextView11 != null) {
                        dmtTextView11.setVisibility(8);
                    }
                    DmtTextView dmtTextView12 = this.e;
                    if (dmtTextView12 != null) {
                        dmtTextView12.setVisibility(8);
                    }
                    View view3 = this.g;
                    if (view3 != null) {
                        view3.setVisibility(8);
                    }
                    DmtTextView dmtTextView13 = this.h;
                    if (dmtTextView13 != null) {
                        dmtTextView13.setVisibility(0);
                    }
                } else {
                    DmtTextView dmtTextView14 = this.f;
                    if (dmtTextView14 != null) {
                        dmtTextView14.setVisibility(8);
                    }
                    DmtTextView dmtTextView15 = this.e;
                    if (dmtTextView15 != null) {
                        dmtTextView15.setVisibility(0);
                    }
                    View view4 = this.g;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    DmtTextView dmtTextView16 = this.h;
                    if (dmtTextView16 != null) {
                        dmtTextView16.setVisibility(0);
                    }
                }
            }
        }
        final LiveLocalLifeTopBarFunctionView liveLocalLifeTopBarFunctionView = this.i;
        if (liveLocalLifeTopBarFunctionView != null) {
            C08Y7 liveLifeTopbarShowInfo2 = getLiveLifeTopbarShowInfo();
            liveLocalLifeTopBarFunctionView.f = anchorId;
            MemberSchema member_schema = liveGoodsShelvesResponse.getMember_schema();
            if (member_schema != null) {
                member_schema_url = member_schema.getMember_schema_url();
            } else {
                member_schema_url = null;
            }
            liveLocalLifeTopBarFunctionView.h = member_schema_url;
            liveLocalLifeTopBarFunctionView.i = liveLifeTopbarShowInfo2;
            Boolean hide_consult_btn = liveGoodsShelvesResponse.getHide_consult_btn();
            LinearLayout linearLayout4 = liveLocalLifeTopBarFunctionView.a;
            if (Intrinsics.areEqual(hide_consult_btn, Boolean.TRUE)) {
                i = 8;
            } else {
                i = 0;
            }
            linearLayout4.setVisibility(i);
            if (!Intrinsics.areEqual(hide_consult_btn, r8)) {
                if (liveLifeTopbarShowInfo2 != null) {
                    liveLifeTopbarShowInfo2.LIZLLL = true;
                }
                i2 = 1;
            } else {
                i2 = 0;
            }
            Map<String, Object> lynx_topbar_data = liveGoodsShelvesResponse.getLynx_topbar_data();
            if (lynx_topbar_data != null && (obj = lynx_topbar_data.get("order_center_url")) != null) {
                string = obj.toString();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveLocalLifeTopBarFunctionView.b, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.live.goodsshelves.topbar.view.LiveLocalLifeTopBarFunctionView$bindOrder$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ViewEventTracker.onViewClick(view5);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view5);
                    } else {
                        OperateMonitor.onClick(view5, LiveLocalLifeTopBarFunctionView$bindOrder$1.class.getName());
                        LIZ(this, view5);
                    }
                }

                public static void LIZ(LiveLocalLifeTopBarFunctionView$bindOrder$1 liveLocalLifeTopBarFunctionView$bindOrder$1, View view5) {
                    liveLocalLifeTopBarFunctionView$bindOrder$1.getClass();
                    Intrinsics.checkNotNull(view5);
                    LiveLocalLifeUtil.LJIIJ(view5, new ALambdaS181S1100000_4(liveLocalLifeTopBarFunctionView, string, 19));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + liveLocalLifeTopBarFunctionView$bindOrder$1.toString() + ',' + view5.getClass().getSimpleName() + ',' + v2.LIZ());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.goo1.top2.v.LiveLocalLifeTopBarFunctionView$bindOrder$1", "com_ss_android_ugc_aweme_live_goodsshelves_topbar_view_LiveLocalLifeTopBarFunctionView$bindOrder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            if (liveLifeTopbarShowInfo2 != null) {
                liveLifeTopbarShowInfo2.LIZJ = true;
            }
            int i5 = i2 + 1;
            MemberSchema member_schema2 = liveGoodsShelvesResponse.getMember_schema();
            if ((fragment instanceof GoodsShelvesContentFragment) && (goodsShelvesContentFragment = (GoodsShelvesContentFragment) fragment) != null) {
                i3 = goodsShelvesContentFragment.y;
            } else {
                i3 = 0;
            }
            liveLocalLifeTopBarFunctionView.c.setVisibility(8);
            if (member_schema2 != null) {
                LinearLayout linearLayout5 = liveLocalLifeTopBarFunctionView.c;
                if (member_schema2.getShow_member_entrance()) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                linearLayout5.setVisibility(i4);
                if (member_schema2.getShow_member_entrance()) {
                    if (i3 == 0) {
                        C2340401Gcd.LIZ("life_member_entrance_show", MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", "livebroadcasting"), TuplesKt.to("entrance_type", "icon")), true);
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(liveLocalLifeTopBarFunctionView.c, new ACListenerS18S0200000_4(liveLocalLifeTopBarFunctionView, member_schema2, 212));
                }
                if (member_schema2.getShow_member_entrance()) {
                    if (liveLifeTopbarShowInfo2 != null) {
                        liveLifeTopbarShowInfo2.LJ = true;
                    }
                    i5++;
                }
            }
            if (i5 > liveLocalLifeTopBarFunctionView.j) {
                liveLocalLifeTopBarFunctionView.a.setVisibility(8);
                liveLocalLifeTopBarFunctionView.c.setVisibility(8);
                liveLocalLifeTopBarFunctionView.d.setVisibility(0);
                C08Y7 c08y7 = liveLocalLifeTopBarFunctionView.i;
                if (c08y7 != null) {
                    c08y7.LJ = false;
                    c08y7.LIZLLL = false;
                    c08y7.LJFF = true;
                    return;
                }
                return;
            }
            liveLocalLifeTopBarFunctionView.d.setVisibility(8);
        }
    }
}
