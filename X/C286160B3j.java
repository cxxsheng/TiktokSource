package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;

/* renamed from: X.0B3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286160B3j extends AbstractC286140B3h {
    public static int F = -1;

    @Override // X.AbstractC286140B3h
    public final void s2(FeedItem feedItem) {
        C2284211EMe c2284211EMe;
        Bundle bundle = new Bundle();
        Bundle bundle2 = new Bundle();
        bundle2.putString("live_source", "live_big_picture");
        String strLJ = this.e.b;
        if (strLJ.contains("live") && (c2284211EMe = this.j) != null) {
            strLJ = c2284211EMe.LJ();
            if (TextUtils.isEmpty(strLJ)) {
                strLJ = "live_merge_null";
            }
        }
        bundle2.putString("subtab", strLJ);
        bundle.putString("source", strLJ);
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1", bundle2);
        bundle.putString("log_pb", feedItem.logPb);
        bundle.putString("request_id", feedItem.resId);
        if (this.j != null) {
            bundle.putLong("live.intent.extra.USER_FROM", r0.LJIIJJI());
        }
        bundle.putString("enter_from", "live");
        bundle.putString("enter_from_merge", strLJ);
        if (feedItem.isRecommendCard) {
            bundle.putString("enter_from_merge_recommend", "pop_card");
        }
        if (!TextUtils.isEmpty(feedItem.liveReason)) {
            bundle.putString("live_reason", feedItem.liveReason);
        }
        if (feedItem.getRoom() != null && !TextUtils.isEmpty(feedItem.getRoom().itemExplicitInfo)) {
            bundle.putString("live_recommend_info", feedItem.getRoom().itemExplicitInfo);
        }
        bundle.putString("enter_method", "live_cover");
        o2(feedItem, true, "big_picture", bundle);
    }

    @Override // X.AbstractC286140B3h, X.C0B2H
    public final void j2(FeedItem feedItem, Room room, int i) {
        super.j2(feedItem, room, i);
        if (!TextUtils.isEmpty(room.getDistanceCity())) {
            this.z.setText(room.getDistanceCity());
        } else if (!TextUtils.isEmpty(room.getDistance())) {
            this.z.setText(room.getDistance());
            HashMap map = new HashMap();
            map.put("event_belong", "live_function");
            map.put("event_page", "city");
            map.put("event_type", "show");
            C0B3N.LIZLLL("boost_info_show", map);
        }
        if (F <= 0) {
            F = UIUtils.getScreenWidth(this.u.getContext());
        }
        HSImageView hSImageView = this.u;
        int i2 = F;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, new RelativeLayout.LayoutParams(i2, i2));
    }

    public C286160B3j(View view, C0B2W c0b2w, InterfaceC2284511ENi interfaceC2284511ENi, FeedDataKey feedDataKey, InterfaceC2284741EOf interfaceC2284741EOf, InterfaceC275120Ajb interfaceC275120Ajb, PublishSubject publishSubject, PublishSubject publishSubject2, C0BEM c0bem) {
        super(view, c0b2w, interfaceC2284511ENi, feedDataKey, interfaceC2284741EOf, interfaceC275120Ajb, publishSubject, publishSubject2, c0bem);
    }
}
