package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS60S0200000_49;
import Y.AConsumerS136S0100000_49;
import Y.AConsumerS182S0000000_19;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.feed.context.LiveFeedContext;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindow;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.subjects.PublishSubject;
import org.json.JSONException;

/* renamed from: X.1EP4, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EP4 extends C0BF6<FeedItem> {
    public final HSImageView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public int g;
    public FeedItem h;
    public final View i;
    public final boolean j;
    public boolean k;
    public final PublishSubject<Object> l;

    /* renamed from: m, reason: collision with root package name */
    public final PublishSubject<Object> f4808m;
    public final InterfaceC2284511ENi n;
    public final FeedDataKey o;

    @Override // X.C0BF6
    public final void onViewDetachedFromWindow() {
        this.a = false;
    }

    public final void l2() {
        C1EP5 c1ep5LIZIZ = LiveFeedContext.hostService().LIZIZ();
        this.itemView.getContext();
        this.itemView.hashCode();
        c1ep5LIZIZ.K0();
    }

    @Override // X.C0BF6
    public final void onViewAttachedToWindow() throws JSONException {
        C0B2E c0b2e;
        this.a = true;
        FeedItem feedItem = this.h;
        if (feedItem != null && (c0b2e = feedItem.item) != null && (c0b2e instanceof HotsoonAd)) {
            C1EP5 c1ep5LIZIZ = LiveFeedContext.hostService().LIZIZ();
            this.itemView.getContext();
            ((HotsoonAd) c0b2e).LIZ("");
            c1ep5LIZIZ.LLFF();
            C1EP5 c1ep5LIZIZ2 = LiveFeedContext.hostService().LIZIZ();
            this.itemView.getContext();
            c1ep5LIZIZ2.v1();
        }
    }

    @Override // X.C0BF6
    public final void unbind() {
        super.unbind();
        if (this.h != null) {
            C1EP5 c1ep5LIZIZ = LiveFeedContext.hostService().LIZIZ();
            this.itemView.getContext();
            this.itemView.hashCode();
            c1ep5LIZIZ.G0();
        }
        if (this.k) {
            this.k = false;
            if (this.h != null) {
                C1EP5 c1ep5LIZIZ2 = LiveFeedContext.hostService().LIZIZ();
                this.itemView.getContext();
                c1ep5LIZIZ2.LLLLIL();
            }
        }
    }

    public final void j2(String str) {
        C0B2E c0b2e;
        FeedItem feedItem = this.h;
        if (feedItem != null && (c0b2e = feedItem.item) != null && (c0b2e instanceof HotsoonAd)) {
            HotsoonAd hotsoonAd = (HotsoonAd) c0b2e;
            if (hotsoonAd.LJI().equals("app")) {
                LiveFeedContext.hostService().LIZIZ().onClickEvent(this.itemView.getContext(), this.h.adJSONObject, "feed_ad", str, true);
                return;
            }
            hotsoonAd.LIZ(str);
            C1EP5 c1ep5LIZIZ = LiveFeedContext.hostService().LIZIZ();
            this.itemView.getContext();
            c1ep5LIZIZ.LLFF();
            C1EP5 c1ep5LIZIZ2 = LiveFeedContext.hostService().LIZIZ();
            this.itemView.getContext();
            c1ep5LIZIZ2.v1();
        }
    }

    public final void k2(int i, FeedItem feedItem) {
        C0B2E c0b2e;
        if (feedItem != null && (c0b2e = feedItem.item) != null && (c0b2e instanceof HotsoonAd)) {
            HotsoonAd hotsoonAd = (HotsoonAd) c0b2e;
            if (i == 1 || i == 2) {
                hotsoonAd.LIZJ();
            }
            C1EP5 c1ep5LIZIZ = LiveFeedContext.hostService().LIZIZ();
            this.itemView.getContext();
            c1ep5LIZIZ.LJJLIIIJILLIZJL();
        }
    }

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        FeedItem feedItem2 = feedItem;
        this.h = feedItem2;
        if (!this.k) {
            this.k = true;
            if (feedItem2 != null) {
                C1EP5 c1ep5LIZIZ = LiveFeedContext.hostService().LIZIZ();
                this.itemView.getContext();
                c1ep5LIZIZ.p1();
            }
        }
        if (this.g <= 0) {
            this.g = UIUtils.getScreenWidth(this.c.getContext());
        }
        HSImageView hSImageView = this.c;
        int i2 = this.g;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, new RelativeLayout.LayoutParams(i2, i2));
        if (feedItem2 != null) {
            C0B2E c0b2e = feedItem2.item;
            if (c0b2e instanceof HotsoonAd) {
                HotsoonAd hotsoonAd = (HotsoonAd) c0b2e;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS60S0200000_49(this, feedItem2, 2));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS60S0200000_49(this, feedItem2, 3));
                if (this.j) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new View.OnLongClickListener() { // from class: X.0B4P
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            C1EP4 c1ep4 = this.a;
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(c1ep4.itemView, iArr);
                            int[] iArr2 = new int[2];
                            View view2 = (View) c1ep4.itemView.getParent();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view2, iArr2);
                            int iLIZJ = C1621630sBy.LIZJ(78.0f);
                            int iMax = Math.max(0, iArr2[1] - iArr[1]);
                            int height = (c1ep4.itemView.getHeight() - iMax) - Math.max(0, ((iArr[1] + c1ep4.itemView.getHeight()) - iArr2[1]) - view2.getHeight());
                            float f = iLIZJ / 2.0f;
                            if (height < (c1ep4.itemView.getHeight() / 2.0f) + f) {
                                return false;
                            }
                            View viewInflate = View.inflate(c1ep4.itemView.getContext(), R.layout.__res_0x7f0d3b64, null);
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.f6__res_0x7f0a2bee);
                            ((FrameLayout.LayoutParams) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()).topMargin = (int) (((c1ep4.itemView.getHeight() / 2.0f) - f) - iMax);
                            LivePopupWindow livePopupWindow = new LivePopupWindow(viewInflate, c1ep4.itemView.getWidth(), height, true);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS43S0100000_6(livePopupWindow, 645));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS19S0200000_6(c1ep4, livePopupWindow, 161));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(livePopupWindow, c1ep4.itemView, 51, iArr[0], iArr[1] + iMax);
                            view.getParent().requestDisallowInterceptTouchEvent(true);
                            return true;
                        }
                    });
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, null);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, new ACListenerS60S0200000_49(this, feedItem2, 4));
                if (!CollectionUtils.isEmpty(hotsoonAd.LIZLLL()) && hotsoonAd.LIZLLL().get(0) != null && !CollectionUtils.isEmpty(hotsoonAd.LIZLLL().get(0).LIZ())) {
                    this.c.setImageURI(hotsoonAd.LIZLLL().get(0).LIZ().get(0));
                }
                if (!TextUtils.isEmpty(hotsoonAd.LJFF())) {
                    this.d.setText(hotsoonAd.LJFF());
                    this.d.setVisibility(0);
                } else {
                    this.d.setVisibility(8);
                }
                if (!TextUtils.isEmpty(hotsoonAd.LJ())) {
                    this.f.setText(hotsoonAd.LJ());
                }
                this.e.setText(hotsoonAd.LIZIZ());
                l2();
                PublishSubject<Object> publishSubject = this.l;
                if (publishSubject != null) {
                    i2(publishSubject.subscribe(new AConsumerS136S0100000_49(this, 103), new AConsumerS182S0000000_19(34)));
                }
                PublishSubject<Object> publishSubject2 = this.f4808m;
                if (publishSubject2 != null) {
                    i2(publishSubject2.subscribe(new AConsumerS136S0100000_49(this, 104), new AConsumerS182S0000000_19(34)));
                }
            }
        }
    }

    public C1EP4(View view, InterfaceC2284511ENi interfaceC2284511ENi, FeedDataKey feedDataKey, InterfaceC2284741EOf interfaceC2284741EOf, PublishSubject publishSubject, PublishSubject publishSubject2) {
        boolean z;
        super(view);
        this.g = -1;
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mi1);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1l0_res_0x7f0ab3a2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_left_icon);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2__res_0x7f0a04e7);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._08u_res_0x7f0ab0f2);
        new C1232180i3p();
        if (feedDataKey != null && interfaceC2284741EOf != null && interfaceC2284741EOf.LIZ(feedDataKey.c)) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        this.n = interfaceC2284511ENi;
        this.o = feedDataKey;
        this.l = publishSubject;
        this.f4808m = publishSubject2;
        LiveFeedContext.hostService().LIZIZ().LJLLI();
    }
}
