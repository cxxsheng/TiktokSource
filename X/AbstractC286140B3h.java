package X;

import Y.ACListenerS7S0300000_6;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0B3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC286140B3h extends C0B2H {
    public final ImageView A;
    public final View B;
    public final TextView C;
    public final View D;
    public C286270B3u E;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f1381t;
    public final HSImageView u;
    public final HSImageView v;
    public final ImageView w;
    public final TextView x;
    public final View y;
    public final TextView z;

    public abstract void s2(FeedItem feedItem);

    public void t2(ImageModel imageModel) {
    }

    public final boolean r2() {
        C0B3E c0b3e = C0B3E.LIZ;
        if (c0b3e.getValue() != null && c0b3e.getValue().LIZ) {
            return true;
        }
        return false;
    }

    public final void u2(int i, View view) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public void q2(final ImageModel imageModel, final Room room) {
        final String strLJ;
        final long[] jArr = new long[1];
        C2284211EMe c2284211EMe = this.j;
        if (c2284211EMe != null) {
            strLJ = c2284211EMe.LJ();
        } else {
            strLJ = "live_live";
        }
        this.E = new C286270B3u();
        TransmitHandler transmitHandler = ImageLoader.LIZ;
        C286290B3w c286290B3w = new C286290B3w(imageModel);
        c286290B3w.LJI = true;
        c286290B3w.LJFF = false;
        c286290B3w.LJ = new ImageLoadListenerAdapter() { // from class: X.0B3s
            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
            public final void onLoadStarted(IImageModel iImageModel) {
                jArr[0] = SystemClock.currentThreadTimeMillis();
                HashMap map = new HashMap();
                map.put("enter_from_merge", "live_merge");
                map.put("enter_method", "live_cover");
                map.put("anchor_id", room.getOwnerUserIdString());
                map.put("request_id", room.getRequestId());
                map.put("room_id", String.valueOf(room.getId()));
                map.put("event_belong", "live_view");
                map.put("event_page", "live");
                map.put("event_type", "core");
                map.put("event_module", strLJ);
                this.LJ.getClass();
                map.put("request_page", "");
                C0B3N.LIZLLL("live_cover_show_start", map);
                C286270B3u c286270B3u = this.LJ.E;
                c286270B3u.getClass();
                c286270B3u.LIZJ = SystemClock.uptimeMillis();
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
            public final void onLoadFailed(IImageModel iImageModel, Exception exc) throws JSONException {
                HashMap map = new HashMap();
                map.put("enter_from_merge", "live_merge");
                map.put("enter_method", "live_cover");
                map.put("anchor_id", room.getOwnerUserIdString());
                map.put("request_id", room.getRequestId());
                map.put("room_id", String.valueOf(room.getId()));
                map.put("is_success", "0");
                int errorCode = 0;
                map.put("time", String.valueOf(SystemClock.currentThreadTimeMillis() - jArr[0]));
                map.put("event_belong", "live_view");
                map.put("event_page", "live");
                map.put("event_type", "core");
                map.put("event_module", strLJ);
                this.LJ.getClass();
                String message = "";
                map.put("request_page", "");
                C0B3N.LIZLLL("live_cover_show_finish", map);
                C286270B3u c286270B3u = this.LJ.E;
                String uri = iImageModel.getUri();
                if (c286270B3u.LIZJ > 0) {
                    SystemClock.uptimeMillis();
                }
                c286270B3u.LIZJ = 0L;
                JSONObject jSONObject = new JSONObject();
                if (exc instanceof ApiException) {
                    errorCode = ((ApiException) exc).getErrorCode();
                }
                if (exc != null) {
                    message = exc.getMessage();
                }
                BaseMonitor.LJIIL(jSONObject, "error_code", errorCode);
                BaseMonitor.LJIILJJIL(jSONObject, "error_msg", message);
                BaseMonitor.LJIILJJIL(jSONObject, "url", uri);
                C936910aNa.LJIIJJI("ttlive_feed_image_load_all", 1, null, jSONObject);
                C936910aNa.LJIIIIZZ("ttlive_feed_image_load_error", 1, jSONObject);
                this.LJ.u.setImageResource(R.drawable.__res_0x7f0866a6);
                this.LJ.t2(imageModel);
            }

            @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
            public final void onLoadSuccess(IImageModel iImageModel, int i, int i2, boolean z) throws JSONException {
                long jUptimeMillis;
                String strValueOf;
                HashMap map = new HashMap();
                map.put("enter_from_merge", "live_merge");
                map.put("enter_method", "live_cover");
                map.put("anchor_id", room.getOwnerUserIdString());
                map.put("request_id", room.getRequestId());
                map.put("room_id", String.valueOf(room.getId()));
                map.put("is_success", ProfileManager.VERSION);
                map.put("time", String.valueOf(SystemClock.currentThreadTimeMillis() - jArr[0]));
                map.put("event_belong", "live_view");
                map.put("event_page", "live");
                map.put("event_type", "core");
                map.put("event_module", strLJ);
                this.LJ.getClass();
                String uri = "";
                map.put("request_page", "");
                C0B3N.LIZLLL("live_cover_show_finish", map);
                C286270B3u c286270B3u = this.LJ.E;
                if (iImageModel != null) {
                    uri = iImageModel.getUri();
                }
                if (c286270B3u.LIZJ > 0) {
                    jUptimeMillis = SystemClock.uptimeMillis() - c286270B3u.LIZJ;
                } else {
                    jUptimeMillis = 0;
                }
                c286270B3u.LIZJ = 0L;
                JSONObject jSONObject = new JSONObject();
                BaseMonitor.LJIILJJIL(jSONObject, "url", uri);
                C936910aNa.LJIIJ("ttlive_feed_image_load_all", 0, jUptimeMillis, jSONObject);
                long j = C286260B3t.LIZ;
                if (j > C286260B3t.LIZIZ && C286260B3t.LIZLLL > 0 && !C286260B3t.LIZJ) {
                    C286260B3t.LIZIZ = j;
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - C286260B3t.LIZLLL;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (jElapsedRealtime > 0) {
                        strValueOf = String.valueOf(jElapsedRealtime);
                    } else {
                        strValueOf = "0";
                    }
                    linkedHashMap.put("duration", strValueOf);
                    C0B3N.LIZLLL("livesdk_cover_load_duration", linkedHashMap);
                }
            }
        };
        c286290B3w.LIZ(this.u);
    }

    @Override // X.C0B2H
    public void j2(FeedItem feedItem, Room room, int i) {
        String realNickName;
        String strLJJIII;
        u2(0, this.B);
        u2(8, this.y);
        this.A.setVisibility(8);
        ImageView imageView = this.w;
        if (imageView != null) {
            if (room.redEnvelopeNumber > 0) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(4);
            }
            ViewGroup.LayoutParams layoutParams = this.w.getLayoutParams();
            layoutParams.width = C1621630sBy.LIZJ(54.0f);
            layoutParams.height = C1621630sBy.LIZJ(20.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.w, layoutParams);
            this.w.setImageResource(R.drawable.__res_0x7f086b41);
        }
        User owner = room.getOwner();
        C300580BjZ liveHashTagInfo = room.getLiveHashTagInfo();
        String city = null;
        if (TextUtils.isEmpty(room.getTitle())) {
            if (r2()) {
                if (liveHashTagInfo != null) {
                    this.f1381t.setText(liveHashTagInfo.LIZIZ);
                } else if (owner != null) {
                    this.f1381t.setText(owner.getRealNickName());
                } else {
                    this.f1381t.setText((CharSequence) null);
                }
            } else if (owner != null) {
                this.f1381t.setText(owner.getRealNickName());
            } else {
                this.f1381t.setText((CharSequence) null);
            }
        } else if (r2()) {
            if (liveHashTagInfo != null) {
                this.f1381t.setText(C1878570ysO.LIZ("%s#%s", room.getTitle(), liveHashTagInfo.LIZIZ));
            } else {
                this.f1381t.setText(room.getTitle());
            }
        } else {
            this.f1381t.setText(C1878570ysO.LIZ("#%s", room.getTitle()));
        }
        ImageModel cover = room.getCover();
        if (cover != null && !Lists.isEmpty(cover.getUrls())) {
            q2(cover, room);
        } else {
            this.u.setImageResource(R.drawable.__res_0x7f0866a6);
            t2(cover);
        }
        ImageModel feedRoomLabel = room.getFeedRoomLabel();
        if (feedRoomLabel != null && !Lists.isEmpty(feedRoomLabel.getUrls())) {
            this.v.setVisibility(0);
            ImageLoader.LJIILLIIL(this.v, feedRoomLabel, new ImageLoadListenerAdapter() { // from class: X.0B3m
                @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                public final void onLoadSuccess(IImageModel iImageModel, int i2, int i3, boolean z) {
                    ViewGroup.LayoutParams layoutParams2 = this.LIZ.v.getLayoutParams();
                    layoutParams2.width = (int) (layoutParams2.height * (i2 / i3));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.v, layoutParams2);
                }
            }, feedRoomLabel.isAnimated());
        } else {
            this.v.setVisibility(8);
        }
        Room room2 = this.p;
        if (room2 != null) {
            TextView textView = this.C;
            if (room2.getStatus() == 4) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1196c6);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1196d3);
            }
            textView.setText(strLJJIII);
            if (room2.getStatus() == 4) {
                this.x.setVisibility(4);
            } else if (C946830ada.LIZJ()) {
                this.x.setText(C946830ada.LIZ(room2));
                if (C946830ada.LJ(room2)) {
                    this.x.setVisibility(8);
                } else {
                    this.x.setVisibility(0);
                }
            } else {
                this.x.setVisibility(0);
                this.x.setText(C946830ada.LIZLLL(room2));
            }
            View view = this.D;
            if (view != null) {
                view.setVisibility(8);
            }
        }
        if (owner != null) {
            city = owner.getCity();
        }
        if (StringUtils.isEmpty(city)) {
            this.z.setVisibility(8);
            u2(8, this.y);
        } else {
            this.z.setText(city);
            this.z.setVisibility(0);
        }
        View view2 = this.itemView;
        Object[] objArr = new Object[1];
        if (owner == null) {
            realNickName = "";
        } else {
            realNickName = owner.getRealNickName();
        }
        objArr[0] = realNickName;
        LiveAccessibilityHelper.LIZIZ(view2, C1621630sBy.LJJIIJ(R.string.__res_0x7f1196d4, objArr), false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS7S0300000_6(this, feedItem, room, 65));
        room.setLog_pb(feedItem.logPb);
        room.setRequestId(feedItem.resId);
    }

    public AbstractC286140B3h(View view, C0B2W c0b2w, InterfaceC2284511ENi interfaceC2284511ENi, FeedDataKey feedDataKey, InterfaceC2284741EOf interfaceC2284741EOf, InterfaceC275120Ajb interfaceC275120Ajb, PublishSubject publishSubject, PublishSubject publishSubject2, C0BEM c0bem) {
        super(view, c0b2w, interfaceC2284511ENi, feedDataKey, interfaceC2284741EOf, interfaceC275120Ajb, publishSubject, publishSubject2, c0bem);
        this.f1381t = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        this.u = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o3n);
        this.v = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_e_res_0x7f0a65d0);
        this.w = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vrn);
        this.x = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a6r);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m9p);
        this.z = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pzo);
        this.A = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o_8_res_0x7f0a6617);
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o___res_0x7f0a65f1);
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o___res_0x7f0a65f0);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o5y);
        C1621630sBy.LJJIII(R.string.__res_0x7f1196cf);
    }
}
