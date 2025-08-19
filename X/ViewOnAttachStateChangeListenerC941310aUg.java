package X;

import Y.ACListenerS23S0300000_22;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.distribute.LiveDistributeCardActionHandler;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.EntWebcastInfo;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class ViewOnAttachStateChangeListenerC941310aUg extends RecyclerView.ViewHolder implements View.OnAttachStateChangeListener {
    public final HashMap<String, String> a;
    public final String b;
    public final View c;
    public final SmartImageView d;
    public final DuxTextView e;
    public final DuxTextView f;
    public final DuxTextView g;
    public final DuxTextView h;
    public final DuxTextView i;
    public final DuxTextView j;
    public Disposable k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public EntItemStruct f2738m;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final Context getContext() {
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    public final void j2() {
        Disposable disposable = this.k;
        if (disposable != null) {
            disposable.dispose();
        }
        this.k = null;
        Disposable disposable2 = this.l;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.l = null;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        j2();
    }

    public final void h2(EntItemStruct entItemStruct) {
        Room liveRoom;
        EntWebcastInfo webcastSpInfo = entItemStruct.getWebcastSpInfo();
        if (webcastSpInfo != null && (liveRoom = webcastSpInfo.getLiveRoom()) != null) {
            LiveDistributeCardActionHandler.LIZIZ(getContext(), liveRoom, "lvideo_page", "living_zone", new HashMap());
        }
    }

    public final void k2(EntItemStruct data) {
        Triple triple;
        Intrinsics.checkNotNullParameter(data, "data");
        int iLIZ = C941350aUk.LIZ(data);
        Integer numValueOf = Integer.valueOf(R.color.ConstTextInverse);
        Integer numValueOf2 = Integer.valueOf(R.drawable.__res_0x7f08431e);
        if (iLIZ != 13 && iLIZ != 14 && iLIZ != 11 && iLIZ != 12) {
            if (iLIZ != 22 && iLIZ != 23) {
                if (iLIZ == 31) {
                    triple = new Triple("去购票", numValueOf2, numValueOf);
                } else if (iLIZ == 41) {
                    triple = new Triple("已购票", Integer.valueOf(R.drawable.__res_0x7f08431d), Integer.valueOf(R.color.TextPrimary));
                } else if (iLIZ == 53) {
                    triple = new Triple("已预约", Integer.valueOf(R.drawable.__res_0x7f08431d), Integer.valueOf(R.color.TextPrimary));
                } else if (iLIZ == 52) {
                    triple = new Triple("预约直播", numValueOf2, numValueOf);
                } else {
                    DuxTextView duxTextView = this.i;
                    if (duxTextView == null) {
                        return;
                    }
                    duxTextView.setVisibility(8);
                    return;
                }
            } else {
                triple = new Triple("进入回放", numValueOf2, numValueOf);
            }
        } else {
            triple = new Triple("进入直播", numValueOf2, numValueOf);
        }
        DuxTextView duxTextView2 = this.i;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
        DuxTextView duxTextView3 = this.i;
        if (duxTextView3 != null) {
            duxTextView3.setText((CharSequence) triple.getFirst());
        }
        DuxTextView duxTextView4 = this.i;
        if (duxTextView4 != null) {
            duxTextView4.setBackgroundResource(((Number) triple.getSecond()).intValue());
        }
        DuxTextView duxTextView5 = this.i;
        if (duxTextView5 != null) {
            duxTextView5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), ((Number) triple.getThird()).intValue()));
        }
        DuxTextView duxTextView6 = this.i;
        if (duxTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView6, new ACListenerS23S0300000_22(duxTextView6, this, data, 10));
        }
    }

    public final void l2(EntItemStruct data) {
        Triple triple;
        Intrinsics.checkNotNullParameter(data, "data");
        int iLIZ = C941350aUk.LIZ(data);
        if (iLIZ != 31 && iLIZ != 22) {
            if (iLIZ != 11 && iLIZ != 13) {
                if (iLIZ != 12 && iLIZ != 14) {
                    if (iLIZ == 23) {
                        triple = new Triple(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")), "回放", Integer.valueOf(R.drawable.__res_0x7f08436c));
                    } else if (iLIZ == 21) {
                        triple = new Triple(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")), "已购买", Integer.valueOf(R.drawable.__res_0x7f084367));
                    } else {
                        DuxTextView duxTextView = this.g;
                        if (duxTextView == null) {
                            return;
                        }
                        duxTextView.setVisibility(8);
                        return;
                    }
                } else {
                    triple = new Triple(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")), "首播中", Integer.valueOf(R.drawable.__res_0x7f084362));
                }
            } else {
                triple = new Triple(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF")), "直播中", Integer.valueOf(R.drawable.__res_0x7f084364));
            }
        } else {
            triple = new Triple(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#703A17")), "付费", Integer.valueOf(R.drawable.__res_0x7f084369));
        }
        DuxTextView duxTextView2 = this.g;
        if (duxTextView2 != null) {
            duxTextView2.setVisibility(0);
        }
        DuxTextView duxTextView3 = this.g;
        if (duxTextView3 != null) {
            duxTextView3.setTextColor(((Number) triple.getFirst()).intValue());
        }
        DuxTextView duxTextView4 = this.g;
        if (duxTextView4 != null) {
            duxTextView4.setText((CharSequence) triple.getSecond());
        }
        DuxTextView duxTextView5 = this.g;
        if (duxTextView5 != null) {
            duxTextView5.setBackgroundResource(((Number) triple.getThird()).intValue());
        }
    }

    public final void i2(EntItemStruct entItemStruct) {
        boolean z;
        Object obj;
        Long ticketId;
        Long userId;
        final String ticketSchema;
        EntWebcastInfo webcastSpInfo;
        EntWebcastInfo webcastSpInfo2;
        HashMap map = new HashMap();
        map.put("enter_from_merge", "lvideo_page");
        map.put("enter_method", "living_zone");
        map.put("is_paidlive", ProfileManager.VERSION);
        if (entItemStruct != null && (webcastSpInfo2 = entItemStruct.getWebcastSpInfo()) != null && webcastSpInfo2.isVs()) {
            z = true;
        } else {
            z = false;
        }
        String str = "0";
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_vs", obj);
        Long ticketId2 = null;
        if (entItemStruct != null && (webcastSpInfo = entItemStruct.getWebcastSpInfo()) != null) {
            ticketId2 = webcastSpInfo.getTicketId();
        }
        map.put("ticket_id", String.valueOf(ticketId2));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_paidlive_screenroom_buyticket_click", map, "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "com.ss.android.ugc.aweme.lvtheater.LVTLiveMobExt", "mobBuyTicketCardClick", "(Lcom/ss/android/ugc/aweme/lvideo/EntItemStruct;)V", "0");
        final HashMap map2 = new HashMap();
        map2.put("enter_from_merge", "lvideo_page");
        map2.put("enter_method", "living_zone");
        map2.put("ticket_entrance", "paidlive_screenroom_buyticket_card");
        map2.put("action_type", "click");
        map2.put("from_content_type", "pre_show_live");
        EntWebcastInfo webcastSpInfo3 = entItemStruct.getWebcastSpInfo();
        if (webcastSpInfo3 != null) {
            ticketId = webcastSpInfo3.getTicketId();
        } else {
            ticketId = null;
        }
        map2.put("from_content_id", String.valueOf(ticketId));
        EntWebcastInfo webcastSpInfo4 = entItemStruct.getWebcastSpInfo();
        if (webcastSpInfo4 != null) {
            userId = webcastSpInfo4.getUserId();
        } else {
            userId = null;
        }
        map2.put("from_author_id", String.valueOf(userId));
        EntWebcastInfo webcastSpInfo5 = entItemStruct.getWebcastSpInfo();
        if (webcastSpInfo5 != null && webcastSpInfo5.isVs()) {
            str = ProfileManager.VERSION;
        }
        map2.put("is_vs", str);
        map2.put("is_paidlive", ProfileManager.VERSION);
        Context context = getContext();
        EntWebcastInfo webcastSpInfo6 = entItemStruct.getWebcastSpInfo();
        String str2 = "";
        if (webcastSpInfo6 == null || (ticketSchema = webcastSpInfo6.getTicketSchema()) == null) {
            ticketSchema = "";
        }
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TextUtils.isEmpty(ticketSchema)) {
            if (!AccountProxyService.userService().isLogin()) {
                String str3 = (String) map2.get("enter_from_merge");
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = (String) map2.get("enter_method");
                if (str4 != null) {
                    str2 = str4;
                }
                AccountProxyService.showLogin(context, str3, str2, null, new AccountProxyService.OnLoginCallback() { // from class: X.0aTV
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultCancelled(Bundle bundle) {
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() {
                        LiveDistributeCardActionHandler.LJFF(ticketSchema, map2);
                    }
                });
                return;
            }
            LiveDistributeCardActionHandler.LJFF(ticketSchema, map2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnAttachStateChangeListenerC941310aUg(View itemView, HashMap<String, String> logParams) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(logParams, "logParams");
        this.a = logParams;
        this.b = "LVTLiveZoneItemViewHolder";
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.e01);
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m9c);
        this.e = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2mg_res_0x7f0aba03);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2me_res_0x7f0aba01);
        this.g = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2mf_res_0x7f0aba02);
        this.h = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2md_res_0x7f0aba00);
        this.i = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2mb_res_0x7f0ab9fe);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2mc_res_0x7f0ab9ff);
        itemView.addOnAttachStateChangeListener(this);
    }
}
