package X;

import Y.ACListenerS18S0200000_4;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.ui.NoticeView;
import java.util.HashMap;

/* renamed from: X.08fP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2215608fP {
    public final NoticeView LIZ;
    public final View.OnClickListener LIZIZ;

    public C2215608fP(NoticeView noticeView, FragmentActivity fragmentActivity, C2215708fQ c2215708fQ, ACListenerS18S0200000_4 aCListenerS18S0200000_4) {
        HashMap map;
        int iIntValue;
        HashMap map2;
        this.LIZ = noticeView;
        this.LIZIZ = aCListenerS18S0200000_4;
        noticeView.setVisibility(0);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i = c2215708fQ.LIZIZ;
        if (i == 2) {
            spannableStringBuilder.append((CharSequence) fragmentActivity.getString(R.string.__res_0x7f11b5e3, Integer.valueOf((int) c2215708fQ.LIZ)));
        } else if (i == 1) {
            spannableStringBuilder.append((CharSequence) fragmentActivity.getString(R.string.__res_0x7f11b5e2, Integer.valueOf((int) c2215708fQ.LIZ)));
        } else {
            noticeView.setVisibility(8);
        }
        spannableStringBuilder.append((CharSequence) " ");
        SpannableString spannableString = new SpannableString(fragmentActivity.getString(R.string.__res_0x7f113627));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivity, R.color.__res_0x7f0600fd)), 0, spannableString.length(), 33);
        spannableStringBuilder.append((CharSequence) spannableString);
        noticeView.setTitleText(spannableStringBuilder);
        noticeView.setOnInternalClickListener(new InterfaceC1451305fQ() { // from class: X.08fO
            @Override // X.InterfaceC1451305fQ
            public final void onItemClick() {
                C2215608fP c2215608fP = this.LIZ;
                View.OnClickListener onClickListener = c2215608fP.LIZIZ;
                if (onClickListener != null) {
                    onClickListener.onClick(c2215608fP.LIZ);
                }
                this.LIZ.LIZ.setVisibility(8);
            }

            @Override // X.InterfaceC1451305fQ
            public final void onCloseClick() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("close_profile_alert_show", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.profile.ui.widget.ProfileCompleteViewHolder", "com.ss.android.ugc.aweme.profile.ui.widget.ProfileCompleteViewHolder$1", "onCloseClick", "()V", "0");
                this.LIZ.LIZ.setVisibility(8);
                this.LIZ.getClass();
                C08R9 c08r9 = C08R9.a;
                this.LIZ.getClass();
                c08r9.onClick(this.LIZ.LIZ);
            }
        });
        Gson gson = new Gson();
        C1IMO c1imo = C818910Vxe.LIZ;
        if (c1imo.LJII == null) {
            c1imo.LJII = new SharePrefCacheItem<>("complete_profile_show_count", "");
        }
        try {
            map = (HashMap) GsonProtectorUtils.fromJson(new Gson(), c1imo.LJII.getCache(), new TypeToken<HashMap<String, Integer>>() { // from class: X.087v
            }.getType());
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.w.pro121", "recs", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        map = map == null ? new HashMap() : map;
        if (map.containsKey(AccountProxyService.userService().getCurUserId())) {
            iIntValue = ((Integer) map.get(AccountProxyService.userService().getCurUserId())).intValue();
        } else {
            iIntValue = 0;
        }
        map.put(AccountProxyService.userService().getCurUserId(), Integer.valueOf(iIntValue + 1));
        String json = GsonProtectorUtils.toJson(gson, map);
        C1IMO c1imo2 = C818910Vxe.LIZ;
        if (c1imo2.LJII == null) {
            c1imo2.LJII = new SharePrefCacheItem<>("complete_profile_show_count", "");
        }
        c1imo2.LJII.LIZLLL(json, false);
        if (c1imo2.LJIIIIZZ == null) {
            c1imo2.LJIIIIZZ = new SharePrefCacheItem<>("complete_profile_last_show_time", "");
        }
        try {
            map2 = (HashMap) GsonProtectorUtils.fromJson(new Gson(), c1imo2.LJIIIIZZ.getCache(), new TypeToken<HashMap<String, Long>>() { // from class: X.087w
            }.getType());
        } catch (JsonSyntaxException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.ui.w.pro121", "recs", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        map2 = map2 == null ? new HashMap() : map2;
        map2.put(AccountProxyService.userService().getCurUserId(), Long.valueOf(System.currentTimeMillis()));
        String json2 = GsonProtectorUtils.toJson(gson, map2);
        C1IMO c1imo3 = C818910Vxe.LIZ;
        if (c1imo3.LJIIIIZZ == null) {
            c1imo3.LJIIIIZZ = new SharePrefCacheItem<>("complete_profile_last_show_time", "");
        }
        c1imo3.LJIIIIZZ.LIZLLL(json2, false);
    }
}
