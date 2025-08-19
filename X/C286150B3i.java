package X;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.UIUtils;
import io.reactivex.subjects.PublishSubject;

/* renamed from: X.0B3i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C286150B3i extends AbstractC286140B3h {
    public static int F = -1;

    @Override // X.AbstractC286140B3h
    public final void t2(ImageModel imageModel) {
        if (imageModel == null) {
            v2(0, 0);
        } else {
            v2(imageModel.width, imageModel.height);
        }
    }

    @Override // X.AbstractC286140B3h
    public final void s2(FeedItem feedItem) {
        Bundle bundle = new Bundle();
        String strLJ = this.e.b;
        C2284211EMe c2284211EMe = this.j;
        if (c2284211EMe != null) {
            strLJ = c2284211EMe.LJ();
            if (TextUtils.isEmpty(strLJ)) {
                strLJ = "live_merge_null";
            }
        }
        bundle.putString("source", strLJ);
        Bundle bundle2 = new Bundle();
        bundle2.putString("live_source", "live_small_picture");
        bundle2.putString("subtab", strLJ);
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1", bundle2);
        bundle.putString("log_pb", feedItem.logPb);
        bundle.putString("request_id", feedItem.resId);
        bundle.putString("enter_from", "live");
        if (this.j != null) {
            bundle.putLong("live.intent.extra.USER_FROM", r0.LJIIJJI());
        }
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
        o2(feedItem, true, "small_picture", bundle);
    }

    @Override // X.AbstractC286140B3h
    public final void q2(ImageModel imageModel, Room room) {
        v2(imageModel.getWidth(), imageModel.getHeight());
        super.q2(imageModel, room);
    }

    public final void v2(int i, int i2) {
        int i3;
        if (F <= 0) {
            F = (UIUtils.getScreenWidth(this.itemView.getContext()) - 3) / 2;
        }
        if (i > 0 && i2 > 0) {
            i3 = (F * i2) / i;
        } else {
            i3 = F;
        }
        ViewGroup.LayoutParams layoutParams = this.u.getLayoutParams();
        int i4 = layoutParams.width;
        int i5 = F;
        if (i4 == i5 && layoutParams.height == i3) {
            return;
        }
        layoutParams.width = i5;
        layoutParams.height = i3;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.u, layoutParams);
    }

    @Override // X.AbstractC286140B3h, X.C0B2H
    public final void j2(FeedItem feedItem, Room room, int i) {
        super.j2(feedItem, room, i);
        u2(8, this.y);
    }

    public C286150B3i(View view, C0B2W c0b2w, InterfaceC2284511ENi interfaceC2284511ENi, FeedDataKey feedDataKey, InterfaceC2284741EOf interfaceC2284741EOf, InterfaceC275120Ajb interfaceC275120Ajb, PublishSubject publishSubject, PublishSubject publishSubject2, C2284171EMa c2284171EMa) {
        super(view, c0b2w, interfaceC2284511ENi, feedDataKey, interfaceC2284741EOf, interfaceC275120Ajb, publishSubject, publishSubject2, c2284171EMa);
    }
}
