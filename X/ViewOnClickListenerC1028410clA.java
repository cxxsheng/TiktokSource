package X;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce.model.SimplePromotion;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0clA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewOnClickListenerC1028410clA extends AbstractC1028430clC implements InterfaceC1028590clS, View.OnClickListener {
    public final RemoteImageView b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final View f;
    public Aweme g;
    public C1028420clB h;
    public Activity i;
    public String j;
    public String k;

    @Override // X.InterfaceC1028590clS
    public final void setWeakIcon(String str) {
        this.k = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZLLL(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1028410clA.class.getName());
            LIZLLL(this, view);
        }
    }

    @Override // X.InterfaceC1028590clS
    public final void setMaxWidth(int i) {
        this.d.setMaxWidth(i - ((int) UIUtils.dip2Px(LIZJ(), 48.0f)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1028410clA(ViewGroup view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View.inflate(LIZJ(), R.layout.__res_0x7f0d352c, this.a);
        this.b = (RemoteImageView) LIZIZ(R.id.ykw);
        this.c = (TextView) LIZIZ(R.id.yk0);
        this.d = (TextView) LIZIZ(R.id.ykz);
        this.e = LIZIZ(R.id.ykq);
        this.f = LIZIZ(R.id.yku);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.ViewOnClickListenerC1028410clA r32, android.view.View r33) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewOnClickListenerC1028410clA.LIZLLL(X.0clA, android.view.View):void");
    }

    @Override // X.InterfaceC1028590clS
    public final void LIZ(FragmentActivity fragmentActivity, Aweme aweme, C1028420clB c1028420clB) throws JSONException {
        int iOptInt;
        String str;
        JSONObject jSONObjectLIZJ;
        String promotionId;
        Long lValueOf;
        String str2;
        String str3;
        String productId;
        Integer numValueOf;
        String str4;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Integer numValueOf2;
        String string;
        Long creativeId;
        CharSequence charSequence;
        AnchorInfo anchorInfo;
        String logExtra;
        JSONObject jSONObjectLJ;
        String title;
        UrlModel icon;
        if (aweme != null && aweme.hasPromotion() && !C21629519e6.LJJIIZI(aweme)) {
            this.g = aweme;
            this.i = fragmentActivity;
            this.h = c1028420clB;
            this.a.setVisibility(0);
            if (TiktokSkinHelper.isNightMode()) {
                this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.TextPrimary));
                this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.TextPrimary));
                this.f.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.__res_0x7f0623fc));
                this.e.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.__res_0x7f060098));
            } else {
                this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.TextReverse2));
                this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.TextReverse2));
                this.f.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.__res_0x7f060970));
                this.e.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LIZJ(), R.color.__res_0x7f06016f));
            }
            SimplePromotion promotion = aweme.getPromotion();
            AnchorInfo anchorInfo2 = aweme.getAnchorInfo();
            String str5 = null;
            if (anchorInfo2 != null) {
                this.e.setVisibility(0);
                this.e.setAlpha(1.0f);
                if (TextUtils.isEmpty(anchorInfo2.getTitleTag())) {
                    this.e.setVisibility(8);
                }
                this.c.setVisibility(0);
                this.c.setAlpha(1.0f);
                this.c.setText(anchorInfo2.getTitleTag());
                if (TextUtils.isEmpty(anchorInfo2.getTitle())) {
                    if (promotion != null) {
                        title = promotion.getShortTitle();
                    } else {
                        title = null;
                    }
                } else {
                    title = anchorInfo2.getTitle();
                }
                this.j = title;
                this.d.setText(title);
                String str6 = this.k;
                if (str6 != null && str6.length() != 0) {
                    UrlModel icon2 = anchorInfo2.getIcon();
                    if (icon2 != null && (icon = icon2.copy()) != null) {
                        List<String> urlList = icon.getUrlList();
                        if (urlList != null) {
                            urlList.add(0, this.k);
                        }
                    } else {
                        icon = null;
                    }
                } else {
                    icon = anchorInfo2.getIcon();
                }
                FrescoHelper.LJIIJJI(icon, this.b);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, this);
            Aweme aweme2 = this.g;
            if (aweme2 != null) {
                SimplePromotion promotion2 = aweme2.getPromotion();
                Aweme aweme3 = this.g;
                if (aweme3 != null && (anchorInfo = aweme3.getAnchorInfo()) != null && (logExtra = anchorInfo.getLogExtra()) != null && (jSONObjectLJ = C1027390cjW.LJ(logExtra)) != null) {
                    iOptInt = jSONObjectLJ.optInt("evaluation_icon", 0);
                } else {
                    iOptInt = 0;
                }
                int iMin = Math.min(iOptInt, 1);
                C1028420clB c1028420clB2 = this.h;
                if (c1028420clB2 != null) {
                    str = c1028420clB2.LIZ;
                } else {
                    str = null;
                }
                HashMap map = (HashMap) C0YR2.LIZLLL(aweme2, "product_entrance_show", str);
                String str7 = "";
                if (!TextUtils.isEmpty((CharSequence) map.get("search_id"))) {
                    jSONObjectLIZJ = EventTrackingUtils.LIZJ(this.i, aweme2, "product_entrance_show");
                    for (Map.Entry entry : map.entrySet()) {
                        if (!jSONObjectLIZJ.has((String) entry.getKey())) {
                            jSONObjectLIZJ.put((String) entry.getKey(), entry.getValue());
                        }
                    }
                    try {
                        CharSequence charSequence2 = (CharSequence) map.get("search_id");
                        if (charSequence2 != null && charSequence2.length() != 0) {
                            jSONObjectLIZJ.put("search_id", map.get("search_id"));
                        }
                        if (TextUtils.isEmpty(jSONObjectLIZJ.optString("search_result_id")) && (charSequence = (CharSequence) map.get("search_result_id")) != null && charSequence.length() != 0) {
                            Object obj = map.get("search_result_id");
                            if (obj == null) {
                                obj = "";
                            }
                            jSONObjectLIZJ.put("search_result_id", obj);
                        }
                        jSONObjectLIZJ.put("search_method", "video_anchor");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.an.ph.pic10", "posance", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                } else {
                    jSONObjectLIZJ = null;
                }
                ICommerceService iCommerceServiceLIZIZ = C1027220cjF.LIZIZ();
                C1027860ckH c1027860ckH = new C1027860ckH();
                c1027860ckH.LJI = aweme2.getAuthorUid();
                if (promotion2 != null) {
                    promotionId = promotion2.getPromotionId();
                } else {
                    promotionId = null;
                }
                c1027860ckH.LJIIJJI = promotionId;
                if (promotion2 != null) {
                    lValueOf = Long.valueOf(promotion2.getPromotionSource());
                } else {
                    lValueOf = null;
                }
                c1027860ckH.LJIIL = lValueOf;
                C1028420clB c1028420clB3 = this.h;
                if (c1028420clB3 != null) {
                    str2 = c1028420clB3.LIZ;
                } else {
                    str2 = null;
                }
                c1027860ckH.LJ = str2;
                c1027860ckH.LJIILLIIL = Integer.valueOf(aweme2.getFollowStatus());
                c1027860ckH.LJFF = aweme2.getAid();
                C1028420clB c1028420clB4 = this.h;
                if (c1028420clB4 != null) {
                    str3 = c1028420clB4.LIZIZ;
                } else {
                    str3 = null;
                }
                c1027860ckH.LJJIIJZLJL = str3;
                if (promotion2 != null) {
                    productId = promotion2.getProductId();
                } else {
                    productId = null;
                }
                c1027860ckH.LJJII = productId;
                c1027860ckH.LJJIIJ = "tuwen_cart_tag";
                C1028420clB c1028420clB5 = this.h;
                if (c1028420clB5 != null) {
                    numValueOf = Integer.valueOf(c1028420clB5.LIZJ);
                } else {
                    numValueOf = null;
                }
                c1027860ckH.LJJI = String.valueOf(numValueOf);
                c1027860ckH.LJJIJL = String.valueOf(iMin);
                Aweme aweme4 = this.g;
                C1028420clB c1028420clB6 = this.h;
                if (c1028420clB6 != null) {
                    str4 = c1028420clB6.LIZ;
                } else {
                    str4 = null;
                }
                c1027860ckH.LIZIZ = C0YR2.LIZLLL(aweme4, "product_entrance_show", str4);
                if (jSONObjectLIZJ == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                }
                c1027860ckH.LJJIIZ = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                c1027860ckH.LJJIJLIJ = this.j;
                if (aweme2.isAd()) {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
                    if (awemeRawAdLIZIZ != null && (creativeId = awemeRawAdLIZIZ.getCreativeId()) != null) {
                        string = creativeId.toString();
                    } else {
                        string = null;
                    }
                    c1027860ckH.LJJIIZI = string;
                }
                String requestId = aweme2.getRequestId();
                if (requestId != null) {
                    str7 = requestId;
                }
                c1027860ckH.LJJLIIIJ = str7;
                c1027860ckH.LJJIL = "product_card";
                HashMap map2 = new HashMap();
                Aweme aweme5 = this.g;
                if (aweme5 != null) {
                    numValueOf2 = Integer.valueOf(aweme5.getAwemeType());
                } else {
                    numValueOf2 = null;
                }
                map2.put("aweme_type", String.valueOf(numValueOf2));
                c1027860ckH.LIZIZ = map2;
                C1028420clB c1028420clB7 = this.h;
                if (c1028420clB7 != null) {
                    str5 = c1028420clB7.LJ;
                }
                c1027860ckH.LJLJI = str5;
                iCommerceServiceLIZIZ.logCommerceEvents("product_entrance_show", c1027860ckH);
                return;
            }
            return;
        }
        this.a.setVisibility(8);
    }
}
