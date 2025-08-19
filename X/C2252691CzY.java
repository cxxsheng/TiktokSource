package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.livetab.LiveTabViewModel;
import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CzY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2252691CzY extends AbstractC2252701CzZ<Room> {
    public final LiveTabViewModel b;
    public final SmartImageView c;
    public final DuxTextView d;
    public final ViewGroup e;
    public final LottieAnimationView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxTextView i;
    public Room j;
    public final SimpleDateFormat k;
    public final GradientDrawable l;

    /* renamed from: m, reason: collision with root package name */
    public final GradientDrawable f4680m;

    @Override // X.AbstractC2252701CzZ
    public final void h2(boolean z) {
        String str;
        String nameEn;
        String idStr;
        String requestId;
        String requestId2;
        String strLIZ;
        String string;
        PaidLiveData paidLiveData;
        IMainPaidLiveData iMainPaidLiveData;
        TicketData ticketSession;
        String ticketCategoryLogStr;
        PaidLiveData paidLiveData2;
        IMainPaidLiveData iMainPaidLiveData2;
        TicketData ticketSession2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onItemViewDisplayChanged(");
        sb.append(z);
        sb.append(", ");
        sb.append(this.a);
        sb.append(')');
        C2124908Ea.LIZ(this, StringBuilderCache.release(sb));
        if (z) {
            LiveTabViewModel liveTabViewModel = this.b;
            ProfileTabItem profileTabItem = liveTabViewModel.e;
            Room room = this.j;
            Pair[] pairArr = new Pair[2];
            if (liveTabViewModel.l) {
                str = "personal_homepage";
            } else {
                str = "others_homepage";
            }
            pairArr[0] = TuplesKt.to("enter_from_merge", str);
            if (profileTabItem == null || (nameEn = profileTabItem.getNameEn()) == null) {
                nameEn = "live_tab";
            }
            pairArr[1] = TuplesKt.to("enter_method", nameEn);
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            String str2 = "";
            if (room == null || (idStr = room.getIdStr()) == null) {
                idStr = "";
            }
            mapHashMapOf.put("room_id", idStr);
            String ownerUserIdString = null;
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            }
            mapHashMapOf.put("anchor_id", String.valueOf(ownerUserIdString));
            if (room == null || (requestId = room.getRequestId()) == null) {
                requestId = "";
            }
            mapHashMapOf.put("request_id", requestId);
            StringBuilder sb2 = new StringBuilder("{ \"impr_id\": \"");
            if (room == null || (requestId2 = room.getRequestId()) == null) {
                requestId2 = "";
            }
            sb2.append(requestId2);
            sb2.append("\" }");
            mapHashMapOf.put("log_pb", sb2.toString());
            mapHashMapOf.put("action_type", "click");
            if (room != null) {
                strLIZ = C427220GiL.LIZ(room.isPaidRoom());
            } else {
                strLIZ = "0";
            }
            TuplesKt.to("is_paidlive", strLIZ);
            if (room == null || (paidLiveData2 = room.paidLiveData) == null || (iMainPaidLiveData2 = (IMainPaidLiveData) paidLiveData2.castToOrNull(IMainPaidLiveData.class)) == null || (ticketSession2 = iMainPaidLiveData2.getTicketSession()) == null || (string = Long.valueOf(ticketSession2.ticketId).toString()) == null) {
                string = "";
            }
            TuplesKt.to("ticket_id", string);
            if (room != null && (paidLiveData = room.paidLiveData) != null && (iMainPaidLiveData = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class)) != null && (ticketSession = iMainPaidLiveData.getTicketSession()) != null && (ticketCategoryLogStr = ticketSession.getTicketCategoryLogStr()) != null) {
                str2 = ticketCategoryLogStr;
            }
            TuplesKt.to("ticket_type", str2);
            if (room != null) {
                mapHashMapOf.put("visibility_range", String.valueOf(room.visibilityRange));
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
            if (!(true ^ mapCreateReportParams.isEmpty())) {
                PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
            }
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                if (entry.getValue() != null) {
                    mapHashMapOf.put(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", mapHashMapOf, "com.ss.android.ugc.aweme.livetab.uitls.LiveTabLogger", "com.ss.android.ugc.aweme.livetab.uitls.LiveTabLogger", "logLiveShow", "(Lcom/ss/android/ugc/aweme/profile/model/ProfileTabItem;Lcom/bytedance/android/livesdkapi/depend/model/live/Room;Z)V", "0");
            LottieAnimationView lottieAnimationView = this.f;
            if (lottieAnimationView != null) {
                lottieAnimationView.c.LJ();
                lottieAnimationView.enableOrDisableHardwareLayer();
                return;
            }
            return;
        }
        LottieAnimationView lottieAnimationView2 = this.f;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.pauseAnimation();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2252691CzY(LiveTabViewModel tabViewModel, View itemView) {
        super(tabViewModel, itemView);
        Intrinsics.checkNotNullParameter(tabViewModel, "tabViewModel");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = tabViewModel;
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cover);
        this.d = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k78);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k7k);
        this.f = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ksf);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.time);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.count);
        this.k = new SimpleDateFormat("MM月dd日 HH:mm", Locale.getDefault());
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f061211), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f06120e)});
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TL_BR);
        gradientDrawable.setCornerRadius(UIUtils.dip2Px(itemView.getContext(), 2.0f));
        this.l = gradientDrawable;
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColors(new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f061210), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f06120f)});
        gradientDrawable2.setOrientation(GradientDrawable.Orientation.TL_BR);
        gradientDrawable2.setCornerRadius(UIUtils.dip2Px(itemView.getContext(), 2.0f));
        this.f4680m = gradientDrawable2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new DebounceOnClickListener() { // from class: X.1CzX
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                String nameEn;
                String str;
                C2252691CzY c2252691CzY = this.a;
                Room room = c2252691CzY.j;
                if (room != null) {
                    LiveOuterService.LLLLLLIL().LJJLIL();
                    C937470aOU c937470aOU = C620150ODy.LIZ;
                    Context context = c2252691CzY.itemView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C923160a1P c923160a1P = new C923160a1P(context, room);
                    ProfileTabItem profileTabItem = c2252691CzY.b.e;
                    if (profileTabItem == null || (nameEn = profileTabItem.getNameEn()) == null) {
                        nameEn = "live_tab";
                    }
                    AbstractC922680a0d abstractC922680a0d = c923160a1P.LIZIZ;
                    abstractC922680a0d.LJFF = nameEn;
                    if (c2252691CzY.b.l) {
                        str = "personal_homepage";
                    } else {
                        str = "others_homepage";
                    }
                    abstractC922680a0d.LJ = str;
                    c923160a1P.LIZIZ.LJI = room.getRequestId();
                    c937470aOU.LIZJ(c923160a1P);
                }
            }
        });
    }
}
