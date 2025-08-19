package X;

import Y.ACListenerS29S1100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.util.Range;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.PagerSnapHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.lvideo.EntItemBaseInfo;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntTheaterBlockStruct;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aUr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941420aUr extends C09L0 implements OIDisplayListener {
    public final View e;
    public final DuxTextView f;
    public final View g;
    public final View h;
    public final RecyclerView i;
    public final C931220aEP j;
    public final C941320aUh k;

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentB() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentL() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentR() {
        return 1.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float displayOffsetPercentT() {
        return 0.0f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final String getDisplayItemKey() {
        return "lvt_live_zone";
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getInvisiblePercentThrottle() {
        return 0.1f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final float getVisiblePercentThrottle() {
        return 0.9f;
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final View getDisplaySensitiveView() {
        return C829960WaN.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardGone(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        C931220aEP c931220aEP = this.j;
        c931220aEP.c = false;
        c931220aEP.b.clear();
    }

    public final void h2(EntTheaterBlockStruct data) {
        EntWebcastInfo webcastSpInfo;
        String title;
        String subTitle;
        String blockTitle;
        Intrinsics.checkNotNullParameter(data, "data");
        DuxTextView duxTextView = this.f;
        if (duxTextView != null) {
            if (!TextUtils.isEmpty(data.getBlockTitle())) {
                blockTitle = data.getBlockTitle();
            } else {
                blockTitle = "热门演出";
            }
            duxTextView.setText(blockTitle);
        }
        String str = (String) LiveOuterService.LLLLLLIL().LLJJJJ().LIZ("live_theater_hotlive_button_schema", "");
        if (!TextUtils.isEmpty(str)) {
            View view = this.g;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.h;
            if (view2 != null) {
                view2.setVisibility(0);
            }
            View view3 = this.g;
            if (view3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view3, new ACListenerS29S1100000_2(this, str, 31));
            }
        } else {
            View view4 = this.g;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            View view5 = this.h;
            if (view5 != null) {
                view5.setVisibility(8);
            }
        }
        List<EntItemStruct> itemList = data.getItemList();
        if (this.i != null) {
            int i = 1;
            if (itemList == null) {
                itemList = null;
            } else {
                ArrayList arrayList = new ArrayList();
                for (Object obj : itemList) {
                    EntItemStruct entItemStruct = (EntItemStruct) obj;
                    EntWebcastInfo webcastSpInfo2 = entItemStruct.getWebcastSpInfo();
                    if ((webcastSpInfo2 != null && webcastSpInfo2.checkLivePlayingStatus()) || ((webcastSpInfo = entItemStruct.getWebcastSpInfo()) != null && webcastSpInfo.checkLiveNotStartStatus())) {
                        EntItemBaseInfo baseInfo = entItemStruct.getBaseInfo();
                        if (baseInfo != null && baseInfo.getCover() != null) {
                            EntItemBaseInfo baseInfo2 = entItemStruct.getBaseInfo();
                            if (baseInfo2 != null) {
                                title = baseInfo2.getTitle();
                            } else {
                                title = null;
                            }
                            if (!TextUtils.isEmpty(title)) {
                                EntItemBaseInfo baseInfo3 = entItemStruct.getBaseInfo();
                                if (baseInfo3 != null) {
                                    subTitle = baseInfo3.getSubTitle();
                                } else {
                                    subTitle = null;
                                }
                                if (!TextUtils.isEmpty(subTitle)) {
                                    arrayList.add(obj);
                                }
                            }
                        }
                    }
                }
                if (itemList.size() > 1) {
                    i = 2;
                }
            }
            RecyclerView recyclerView = this.i;
            Context context = this.e.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            recyclerView.setLayoutManager(new GridLayoutManager(context, i, 0, false));
            this.i.addItemDecoration(this.j);
            try {
                new PagerSnapHelper().attachToRecyclerView(this.i);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lvt.liv229.lvt5", "set3con2v", "java/lang/IllegalStateException", ProfileManager.VERSION);
            }
            C941320aUh c941320aUh = this.k;
            c941320aUh.b = itemList;
            this.i.setAdapter(c941320aUh);
        }
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplayRange(CardContextState cardContextState, Range<Float> range) {
        C829960WaN.LIZJ(cardContextState, range);
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardInvisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardVisiblePercent(CardContextState contextState, float f) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
    }

    @Override // com.ss.android.ugc.aweme.o.focusplay.display.OIDisplayListener
    public final void onCardDisplay(CardContextState contextState, C09HB cardCallback) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Intrinsics.checkNotNullParameter(cardCallback, "cardCallback");
        C829960WaN.LIZIZ(contextState, cardCallback);
        C931220aEP c931220aEP = this.j;
        c931220aEP.c = true;
        RecyclerView listView = this.i;
        Intrinsics.checkNotNullExpressionValue(listView, "listView");
        c931220aEP.LIZLLL(listView);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0aUi] */
    public C941420aUr(View view, Fragment fragment, HashMap<String, String> extra) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.e = view;
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._27m_res_0x7f0abd5a);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yq__res_0x7f0aa183);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ngn);
        this.i = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wol);
        this.j = new C931220aEP(new InterfaceC931230aEQ() { // from class: X.0aUi
            @Override // X.InterfaceC931230aEQ
            public final void LIZ(int i) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition;
                ViewOnAttachStateChangeListenerC941310aUg viewOnAttachStateChangeListenerC941310aUg;
                boolean z;
                String str;
                Long userId;
                RecyclerView recyclerView = this.LIZ.i;
                Room liveRoom = null;
                Long ticketId = null;
                Long appointmentId = null;
                if (recyclerView != null) {
                    viewHolderFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
                } else {
                    viewHolderFindViewHolderForAdapterPosition = null;
                }
                if ((viewHolderFindViewHolderForAdapterPosition instanceof ViewOnAttachStateChangeListenerC941310aUg) && (viewOnAttachStateChangeListenerC941310aUg = (ViewOnAttachStateChangeListenerC941310aUg) viewHolderFindViewHolderForAdapterPosition) != null) {
                    EntItemStruct entItemStruct = viewOnAttachStateChangeListenerC941310aUg.f2738m;
                    if (entItemStruct != null) {
                        int iLIZ = C941350aUk.LIZ(entItemStruct);
                        if (iLIZ != 31 && iLIZ != 41) {
                            z = false;
                        } else {
                            z = true;
                        }
                        String str2 = "0";
                        if (z) {
                            HashMap map = new HashMap();
                            map.put("enter_from_merge", "lvideo_page");
                            map.put("enter_method", "living_zone");
                            map.put("is_paidlive", ProfileManager.VERSION);
                            EntWebcastInfo webcastSpInfo = entItemStruct.getWebcastSpInfo();
                            if (webcastSpInfo != null && webcastSpInfo.isVs()) {
                                str2 = ProfileManager.VERSION;
                            }
                            map.put("is_vs", str2);
                            EntWebcastInfo webcastSpInfo2 = entItemStruct.getWebcastSpInfo();
                            if (webcastSpInfo2 != null) {
                                ticketId = webcastSpInfo2.getTicketId();
                            }
                            map.put("ticket_id", String.valueOf(ticketId));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_paidlive_screenroom_buyticket_show", map, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobBuyTicketCardShow", "(Lcom/ss/android/ugc/aweme/lvideo/EntItemStruct;)V", "0");
                        } else {
                            int i2 = iLIZ / 10;
                            if (i2 == 5) {
                                EntWebcastInfo webcastSpInfo3 = entItemStruct.getWebcastSpInfo();
                                if (webcastSpInfo3 != null && webcastSpInfo3.isAppointment()) {
                                    str = "booking";
                                } else {
                                    str = "not_booking";
                                }
                                HashMap map2 = new HashMap();
                                map2.put("enter_from_merge", "lvideo_page");
                                map2.put("enter_method", "living_zone");
                                EntWebcastInfo webcastSpInfo4 = entItemStruct.getWebcastSpInfo();
                                if (webcastSpInfo4 != null) {
                                    userId = webcastSpInfo4.getUserId();
                                } else {
                                    userId = null;
                                }
                                map2.put("anchor_id", String.valueOf(userId));
                                map2.put("booking_status", str);
                                EntWebcastInfo webcastSpInfo5 = entItemStruct.getWebcastSpInfo();
                                if (webcastSpInfo5 != null) {
                                    appointmentId = webcastSpInfo5.getAppointmentId();
                                }
                                map2.put("appointment_id", String.valueOf(appointmentId));
                                EntWebcastInfo webcastSpInfo6 = entItemStruct.getWebcastSpInfo();
                                if (webcastSpInfo6 != null && webcastSpInfo6.isVs()) {
                                    str2 = ProfileManager.VERSION;
                                }
                                map2.put("is_vs", str2);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_announce_card_show", map2, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobAnnounceCardShow", "(Lcom/ss/android/ugc/aweme/lvideo/EntItemStruct;Ljava/lang/String;)V", "0");
                            } else if (i2 == 1) {
                                EntWebcastInfo webcastSpInfo7 = entItemStruct.getWebcastSpInfo();
                                if (webcastSpInfo7 != null) {
                                    liveRoom = webcastSpInfo7.getLiveRoom();
                                }
                                C941360aUl.LJFF(liveRoom, "living_zone");
                            }
                        }
                    }
                    C941360aUl.LJ(viewOnAttachStateChangeListenerC941310aUg.f2738m, viewOnAttachStateChangeListenerC941310aUg.getAdapterPosition(), viewOnAttachStateChangeListenerC941310aUg.a);
                }
            }
        });
        this.k = new C941320aUh(extra);
    }
}
