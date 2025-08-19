package X;

import Y.ACListenerS19S0200000_6;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS176S0000000_6;
import Y.AConsumerS272S0200000_6;
import Y.AConsumerS94S0100000_6;
import Y.AFunctionS231S0000000_6;
import android.app.Activity;
import android.content.ContextWrapper;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.commonui.LivePadAdaptMultiWin;
import com.bytedance.android.live.core.utils.ImageLoadListenerAdapter;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.livesdk.config.LIVE_DRAWER_CITY_TAB_STYLE;
import com.bytedance.android.livesdk.feed.drawerfeed.widget.FixedRatioRelativeLayout;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.log.model.LiveDrawerLog;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.LiveFollowScene;
import com.bytedance.android.livesdk.user.UnFollowWithVerifyParams;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.widget.DrawLiveCoverOptView;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAppearance;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0B3g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C286130B3g extends AbstractC913000Zl1 {
    public static int H0 = -1;
    public static final List<String> L0 = Arrays.asList("homepage_follow", "homepage_follow_ecom", "homepage_ecom_follow");

    /* renamed from: Y, reason: collision with root package name */
    public static int f1378Y = -1;
    public static int Z = -1;
    public final ViewGroup M;
    public final ViewGroup N;

    /* renamed from: O, reason: collision with root package name */
    public final ViewGroup f1379O;
    public final ImageView P;
    public final TextView Q;
    public final ViewGroup R;
    public boolean S;
    public Disposable T;
    public final HSImageView U;
    public final View V;
    public ViewOnLayoutChangeListenerC286200B3n W;

    /* renamed from: X, reason: collision with root package name */
    public final DrawLiveCoverOptView f1380X;

    public String C2() {
        return "";
    }

    public String z2() {
        if (this.I) {
            return "drawer_cell";
        }
        return "drawer_cover";
    }

    public static Boolean F2() {
        if (!C286110B3e.LIZIZ()) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(OrientationUtils.LJIIL());
    }

    @Override // X.C0BF6
    public final void unbind() {
        ViewGroup viewGroup;
        super.unbind();
        ViewOnLayoutChangeListenerC286200B3n viewOnLayoutChangeListenerC286200B3n = this.W;
        if (viewOnLayoutChangeListenerC286200B3n != null && (viewGroup = this.M) != null) {
            viewGroup.removeOnLayoutChangeListener(viewOnLayoutChangeListenerC286200B3n);
        }
        this.W = null;
    }

    public boolean D2() {
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService != null && liveService.getLiveOntologyRecord() != null) {
            return L0.contains(TTLiveService.getLiveService().getLiveOntologyRecord().getReqFrom());
        }
        return false;
    }

    public boolean H2() {
        if (!C285970B2q.LIZ.getValue().booleanValue() || TTLiveService.getLiveService() == null || TTLiveService.getLiveService().getLiveOntologyRecord() == null) {
            return false;
        }
        String enterFromMerge = TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
        TTLiveService.getLiveService().getLiveOntologyRecord().getEnterMethod();
        return C0B3A.LIZ(enterFromMerge);
    }

    public HashMap<String, String> A2() {
        String enterFromMerge;
        String str;
        HashMap<String, String> map = new HashMap<>();
        if (TTLiveService.getLiveService() != null) {
            enterFromMerge = TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
        } else {
            enterFromMerge = "";
        }
        map.put("drawer_page", enterFromMerge);
        Room room = this.p;
        if (room != null && room.isMergeVSRoom()) {
            LiveVSLog.p.getClass();
            map.putAll(C930870aDq.LIZIZ(room).LIZ());
            Activity activityLIZ = C1901330zT6.LIZ(this.itemView.getContext());
            if (activityLIZ != null) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLIZ) != 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLIZ) != 6) {
                    str = "portrait";
                } else {
                    str = "landscape";
                }
                map.put("vs_screen_type", str);
            }
        }
        return map;
    }

    @Override // X.C0B2H
    public String k2() {
        C0BEM c0bem = this.o;
        if (c0bem != null && c0bem.a7() != null) {
            String strLJIIIZ = this.o.a7().LJIIIZ();
            String strLJ = this.o.a7().LJ();
            if (!TextUtils.isEmpty(strLJIIIZ)) {
                return strLJIIIZ;
            }
            if (!TextUtils.isEmpty(strLJ)) {
                return strLJ;
            }
        }
        if (L0.contains(super.k2())) {
            return "drawer_follow";
        }
        if (TextUtils.equals(super.k2(), "homepage_fresh")) {
            return "drawer_city";
        }
        return "drawer_hot";
    }

    @Override // X.AbstractC286140B3h
    public final void t2(ImageModel imageModel) {
        if (imageModel == null) {
            G2(0, 0);
        } else {
            G2(imageModel.width, imageModel.height);
        }
    }

    public final void x2(Room room) {
        if (room == null) {
            return;
        }
        C0B2W c0b2w = this.c;
        i2(c0b2w.LIZ.dislikeRoomForDouyin(room.getId(), room.getOwnerUserIdString(), room.getRequestId(), "", k2(), z2()).map(new AFunctionS231S0000000_6(1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS272S0200000_6(this, room, 13), new AConsumerS94S0100000_6(this, 334)));
    }

    public final void I2(final Room room) {
        long followStatus;
        Object context;
        if (room != null && room.getOwner() != null) {
            FollowInfo followInfo = room.getOwner().getFollowInfo();
            if (followInfo != null) {
                followStatus = followInfo.getFollowStatus();
            } else {
                followStatus = 0;
            }
            int i = (int) followStatus;
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.getService(IUserService.class)).user();
            UnFollowWithVerifyParams.Builder builder = new UnFollowWithVerifyParams.Builder();
            View view = this.itemView;
            Activity activity = null;
            if (view != null && (context = view.getContext()) != null) {
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    }
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
            }
            builder.setActivity(activity);
            builder.setFollowStatus(i);
            builder.setRoomId(room.getId());
            builder.setUserId(room.getOwnerUserIdString());
            UnFollowWithVerifyParams.Builder builder2 = builder;
            builder2.setExtraParams(LiveFollowExtraInfoHelper.getFollowExtraParamsMap(LiveFollowScene.LIVE_DRAWER));
            interfaceC1485280oe3User.unFollowWithRobotVerify(builder2.build()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C1485210odw>() { // from class: X.0B2j
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable th) {
                    ToastUtil.centerToast(R.string.__res_0x7f1196ce);
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable disposable) {
                    if (disposable != null) {
                        this.b.i2(disposable);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(C1485210odw c1485210odw) {
                    C286130B3g c286130B3g = this.b;
                    c286130B3g.d.LJI(c286130B3g.e, String.valueOf(room.getId()));
                    C286130B3g c286130B3g2 = this.b;
                    if (c286130B3g2.p != null) {
                        C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                        String strK2 = c286130B3g2.k2();
                        String strZ2 = c286130B3g2.z2();
                        HashMap map = new HashMap();
                        map.put("enter_from_merge", strK2);
                        map.put("enter_method", strZ2);
                        map.put("action_type", "click");
                        map.put("request_page", "long_press");
                        map.put("to_user_id", String.valueOf(c286130B3g2.p.getOwnerUserIdString()));
                        map.put("event_page", "live_cover");
                        map.putAll(c286130B3g2.A2());
                        C2359291HGy.LIZLLL().sendLog("livesdk_unfollow", map, Room.class, LiveAdLog.inst());
                    }
                }
            });
        }
    }

    public final void w2(boolean z) {
        String str;
        if (z) {
            if (this.p != null) {
                ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
                String strK2 = k2();
                String strZ2 = z2();
                if (filter.getMap().containsKey("action_type")) {
                    str = filter.getMap().get("action_type");
                } else {
                    str = "";
                }
                HashMap map = new HashMap();
                map.put("enter_from_merge", strK2);
                map.put("enter_method", strZ2);
                map.put("action_type", str);
                map.put("event_page", "live_cover");
                map.putAll(A2());
                C2359291HGy.LIZLLL().sendLog("livesdk_click_trans_layer", map, Room.class);
            }
            this.S = true;
            UIUtils.setViewVisibility(this.N, 0);
            UIUtils.setViewVisibility(this.R, 8);
            UIUtils.setViewVisibility(this.f1380X, 8);
            return;
        }
        UIUtils.setViewVisibility(this.N, 8);
        this.S = false;
        UIUtils.setViewVisibility(this.f1380X, 0);
    }

    @Override // X.AbstractC286140B3h
    public final void s2(FeedItem feedItem) {
        String str;
        C2284211EMe c2284211EMe;
        if (feedItem != null && feedItem.getRoom() != null) {
            HashMap<String, String> mapA2 = A2();
            ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(LiveDrawerLog.class);
            if (filter != null && filter.getMap() != null) {
                filter.getMap().putAll(mapA2);
                LiveDrawerLog liveDrawerLog = new LiveDrawerLog();
                liveDrawerLog.setRoomId(feedItem.getRoom().getId());
                filter.setData(liveDrawerLog);
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
        String strLJ = this.e.b;
        if (strLJ.contains("live") && (c2284211EMe = this.j) != null) {
            strLJ = c2284211EMe.LJ();
        }
        bundle.putString("source", strLJ);
        Bundle bundle2 = new Bundle();
        bundle2.putString("live_source", "live_small_picture");
        bundle2.putString("subtab", strLJ);
        Map<String, String> map = this.f1372m;
        String enterFromMerge = "";
        if (map == null || TextUtils.isEmpty(map.get("pull_type"))) {
            str = "";
        } else {
            str = this.f1372m.get("pull_type");
        }
        bundle2.putString("pull_type", str);
        if (!TextUtils.isEmpty(this.f1372m.get("cover_content_category"))) {
            bundle2.putString("cover_content_category", this.f1372m.get("cover_content_category"));
        }
        bundle.putBundle("live.intent.extra.ENTER_LIVE_EXTRA_V1", bundle2);
        bundle.putString("log_pb", feedItem.logPb);
        bundle.putString("request_id", feedItem.resId);
        bundle.putInt("live.intent.extra.ITEM_TYPE", feedItem.type);
        bundle.putString("enter_from", "live");
        if (this.j != null) {
            bundle.putLong("live.intent.extra.USER_FROM", r0.LJIIJJI());
        }
        bundle.putString("enter_from_merge", k2());
        bundle.putString("enter_method", z2());
        bundle.putInt("live.intent.extra.ENTER_LIVE_ORDER", this.q);
        if (feedItem.isRecommendCard) {
            bundle.putString("enter_from_merge_recommend", "pop_card");
        }
        if (!TextUtils.isEmpty(feedItem.liveReason)) {
            bundle.putString("live_reason", feedItem.liveReason);
        }
        if (feedItem.getRoom() != null && !TextUtils.isEmpty(feedItem.getRoom().itemExplicitInfo)) {
            bundle.putString("live_recommend_info", feedItem.getRoom().itemExplicitInfo);
        }
        if (TTLiveService.getLiveService() != null) {
            enterFromMerge = TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
        }
        bundle.putString("drawer_page", enterFromMerge);
        bundle.putString("drawer_inner_req_from", C2());
        if (feedItem.getRoom() != null && feedItem.getRoom().contentLabel != null) {
            bundle.putString("drawer_room_icon_type", String.valueOf(feedItem.getRoom().contentLabel.getImageType()));
        }
        o2(feedItem, false, "small_picture", bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0B3n, android.view.View$OnLayoutChangeListener] */
    @Override // X.AbstractC286140B3h
    public final void q2(final ImageModel imageModel, Room room) {
        if (LivePadAdaptMultiWin.shouldAdapt()) {
            ?? r1 = new View.OnLayoutChangeListener() { // from class: X.0B3n
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    this.b.G2(imageModel.getWidth(), imageModel.getHeight());
                }
            };
            this.W = r1;
            ViewGroup viewGroup = this.M;
            if (viewGroup != 0) {
                viewGroup.addOnLayoutChangeListener(r1);
            }
        }
        G2(imageModel.getWidth(), imageModel.getHeight());
        super.q2(imageModel, room);
    }

    public final void G2(int i, int i2) {
        int i3;
        int i4;
        if (F2().booleanValue()) {
            i3 = Z;
        } else {
            i3 = H0;
        }
        f1378Y = i3;
        f1378Y = (this.M.getMeasuredWidth() - 3) / 2;
        if (F2().booleanValue()) {
            Z = f1378Y;
        } else {
            H0 = f1378Y;
        }
        if (i > 0 && i2 > 0) {
            i4 = (int) (f1378Y / 0.7619048f);
        } else {
            i4 = f1378Y;
        }
        ViewGroup.LayoutParams layoutParams = this.u.getLayoutParams();
        int i5 = layoutParams.width;
        int i6 = f1378Y;
        if (i5 == i6 && layoutParams.height == i4) {
            return;
        }
        layoutParams.width = i6;
        layoutParams.height = i4;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.u, layoutParams);
    }

    @Override // X.C0B2H
    public final void m2(Room room, Map<String, String> map) throws JSONException {
        String idStr;
        String city;
        int userCount;
        String str;
        int userCount2;
        String city2;
        String str2;
        int userCount3;
        ((HashMap) map).putAll(A2());
        String strCreateBtmId = ((IMiddlewareHostBusiness) ServiceManager.getService(IHostBusiness.class)).createBtmId(((IMiddlewareHostBusiness) ServiceManager.getService(IHostBusiness.class)).getBtmIdByWidget("livesdk_live_drawer_widget"), this.R);
        if (!strCreateBtmId.isEmpty()) {
            ((HashMap) map).put("btm_id", strCreateBtmId);
        }
        super.m2(room, map);
        if (room == null) {
            return;
        }
        if (room.getOwner() == null) {
            idStr = "0";
        } else {
            idStr = room.getOwner().getIdStr();
        }
        HashMap map2 = new HashMap();
        map2.put("enter_from_merge", k2());
        map2.put("enter_method", z2());
        map2.put("anchor_id", idStr);
        map2.put("request_id", room.getRequestId());
        map2.put("room_id", String.valueOf(room.getId()));
        map2.put("action_type", "click");
        JSONObject jSONObject = new JSONObject();
        String str3 = "";
        if (this.f1380X.getStyle() == 0) {
            try {
                if (room.getOwner() == null) {
                    city = "";
                } else {
                    city = room.getOwner().getCity();
                }
                jSONObject.put("location", city);
                if (!r2()) {
                    str3 = room.liveHashTagJson;
                }
                jSONObject.put("challenge_info", str3);
                if (room.isMediaRoom() && room.getStats() != null) {
                    userCount = room.getStats().getTotalUser();
                } else {
                    userCount = room.getUserCount();
                }
                jSONObject.put("user_count", userCount);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.f.dra5.vie.dra25", "oits", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else if (this.f1380X.getStyle() == 1) {
            try {
                if (r2()) {
                    str = "";
                } else {
                    str = room.liveHashTagJson;
                }
                jSONObject.put("challenge_info", str);
                if (!r2() || room.getLiveHashTagInfo() == null) {
                    str3 = room.contentTag;
                }
                jSONObject.put("content_tag", str3);
                if (room.isMediaRoom() && room.getStats() != null) {
                    userCount2 = room.getStats().getTotalUser();
                } else {
                    userCount2 = room.getUserCount();
                }
                jSONObject.put("user_count", userCount2);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.f.dra5.vie.dra25", "oits", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            ImageModel imageModel = room.contentLabel;
            if (imageModel != null) {
                map2.put("main_info", String.valueOf(imageModel.getImageType()));
            }
            ImageModel imageModel2 = room.operationLabel;
            if (imageModel2 != null) {
                map2.put("sub_info", String.valueOf(imageModel2.getImageType()));
            }
        } else if (this.f1380X.getStyle() == 2) {
            try {
                if (room.getOwner() == null) {
                    city2 = "";
                } else {
                    city2 = room.getOwner().getCity();
                }
                jSONObject.put("location", city2);
                if (r2()) {
                    str2 = "";
                } else {
                    str2 = room.liveHashTagJson;
                }
                jSONObject.put("challenge_info", str2);
                if (!r2() || room.getLiveHashTagInfo() == null) {
                    str3 = room.contentTag;
                }
                jSONObject.put("content_tag", str3);
                if (room.isMediaRoom() && room.getStats() != null) {
                    userCount3 = room.getStats().getTotalUser();
                } else {
                    userCount3 = room.getUserCount();
                }
                jSONObject.put("user_count", userCount3);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.f.dra5.vie.dra25", "oits", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
            ImageModel imageModel3 = room.contentLabel;
            if (imageModel3 != null) {
                map2.put("main_info", String.valueOf(imageModel3.getImageType()));
            }
            ImageModel imageModel4 = room.operationLabel;
            if (imageModel4 != null) {
                map2.put("sub_info", String.valueOf(imageModel4.getImageType()));
            }
        }
        map2.put("basic_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        map2.putAll(A2());
        C2359291HGy.LIZLLL().sendLog("live_cover_info", map2, new Object[0]);
    }

    @Override // X.AbstractC913000Zl1, X.AbstractC286140B3h, X.C0B2H
    public void j2(FeedItem feedItem, final Room room, int i) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        super.j2(feedItem, room, i);
        u2(8, this.y);
        if (room.isMediaRoom()) {
            u2(8, this.z);
            User owner = room.getOwner();
            if (owner != null && !TextUtils.isEmpty(owner.getRealNickName())) {
                u2(0, this.f1381t);
                this.f1381t.setText(owner.getRealNickName());
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new View.OnLongClickListener() { // from class: X.0B3k
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                C286130B3g c286130B3g = this.a;
                Room room2 = room;
                ViewGroup viewGroup3 = c286130B3g.N;
                if (viewGroup3 != null && viewGroup3.getVisibility() != 0) {
                    RxBus.LIZJ().LIZ(new C286220B3p(room2.getId()));
                    c286130B3g.w2(true);
                }
                return true;
            }
        });
        this.N.setVisibility(8);
        TTLiveService.getLiveService().getLiveOntologyRecord().getReqFrom();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.N, new ACListenerS43S0100000_6(this, 241));
        if (D2()) {
            this.P.setImageResource(R.drawable.__res_0x7f086ee0);
            this.Q.setText(R.string.__res_0x7f1196db);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.P, new ACListenerS19S0200000_6(this, room, 33));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.Q, new ACListenerS19S0200000_6(this, room, 34));
        } else {
            this.P.setImageResource(R.drawable.__res_0x7f0866dd);
            this.Q.setText(R.string.__res_0x7f1196ac);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.P, new ACListenerS19S0200000_6(this, room, 35));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.Q, new ACListenerS19S0200000_6(this, room, 36));
        }
        this.Q.setImportantForAccessibility(4);
        this.P.setImportantForAccessibility(4);
        ViewGroup viewGroup3 = this.f1379O;
        StringBuilder sb = StringBuilderCache.get();
        sb.append((Object) this.Q.getText());
        sb.append(this.itemView.getContext().getString(R.string.__res_0x7f1195a0));
        viewGroup3.setContentDescription(StringBuilderCache.release(sb));
        Disposable disposable = this.T;
        if (disposable != null && !disposable.isDisposed()) {
            this.T.dispose();
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C286220B3p.class).subscribe(new AConsumerS272S0200000_6(this, room, 12), new AConsumerS176S0000000_6(12));
        this.T = disposableSubscribe;
        if (disposableSubscribe != null) {
            i2(disposableSubscribe);
        }
        UIUtils.setViewVisibility(this.v, 8);
        UIUtils.setViewVisibility(this.R, 8);
        this.f1380X.setVisibility(0);
        this.f1380X.LIZJ(room);
        this.itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0B3o
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                Disposable disposable2 = this.a.T;
                if (disposable2 != null && !disposable2.isDisposed()) {
                    this.a.T.dispose();
                    this.a.T = null;
                }
            }
        });
        if (H2() && !TextUtils.isEmpty(room.getDistanceKm())) {
            DrawLiveCoverOptView drawLiveCoverOptView = this.f1380X;
            drawLiveCoverOptView.getClass();
            String distanceKm = room.getDistanceKm();
            if (!TextUtils.isEmpty(distanceKm)) {
                drawLiveCoverOptView.l.setText(distanceKm);
                drawLiveCoverOptView.l.setVisibility(0);
                drawLiveCoverOptView.d.setMaxEms(4);
            }
            drawLiveCoverOptView.f6940m.setVisibility(8);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) drawLiveCoverOptView.g.getLayoutParams();
            marginLayoutParams.bottomMargin = C1621630sBy.LIZJ(6.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(drawLiveCoverOptView.g, marginLayoutParams);
        }
        if (v2()) {
            DrawLiveCoverOptView drawLiveCoverOptView2 = this.f1380X;
            drawLiveCoverOptView2.getClass();
            String distanceKm2 = room.getDistanceKm();
            int iIntValue = LIVE_DRAWER_CITY_TAB_STYLE.INSTANCE.getValue().intValue();
            drawLiveCoverOptView2.l.setTypeface(Typeface.defaultFromStyle(1));
            if (iIntValue == 3) {
                drawLiveCoverOptView2.l.setVisibility(8);
                drawLiveCoverOptView2.f6940m.setVisibility(0);
                drawLiveCoverOptView2.d.setMaxEms(8);
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) drawLiveCoverOptView2.g.getLayoutParams();
                marginLayoutParams2.bottomMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(drawLiveCoverOptView2.g, marginLayoutParams2);
            } else if (iIntValue == 2) {
                if (!TextUtils.isEmpty(distanceKm2)) {
                    drawLiveCoverOptView2.l.setText(distanceKm2);
                    drawLiveCoverOptView2.l.setVisibility(0);
                    drawLiveCoverOptView2.d.setMaxEms(4);
                } else {
                    drawLiveCoverOptView2.l.setVisibility(8);
                    drawLiveCoverOptView2.d.setMaxEms(8);
                }
                drawLiveCoverOptView2.f6940m.setVisibility(8);
                ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) drawLiveCoverOptView2.g.getLayoutParams();
                marginLayoutParams3.bottomMargin = C1621630sBy.LIZJ(6.0f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(drawLiveCoverOptView2.g, marginLayoutParams3);
            } else {
                if (!TextUtils.isEmpty(distanceKm2)) {
                    drawLiveCoverOptView2.i.setText(distanceKm2);
                } else {
                    drawLiveCoverOptView2.i.setVisibility(8);
                }
                drawLiveCoverOptView2.d.setMaxEms(8);
                drawLiveCoverOptView2.l.setVisibility(8);
                drawLiveCoverOptView2.f6940m.setVisibility(0);
                ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) drawLiveCoverOptView2.g.getLayoutParams();
                marginLayoutParams4.bottomMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(drawLiveCoverOptView2.g, marginLayoutParams4);
            }
            this.f1380X.LJ(room, false);
        } else {
            this.f1380X.LJ(room, true);
        }
        View view = this.V;
        if (view != null) {
            view.setVisibility(0);
        }
        DrawLiveCoverOptView drawLiveCoverOptView3 = this.f1380X;
        if (drawLiveCoverOptView3 != null && (viewGroup2 = drawLiveCoverOptView3.n) != null) {
            viewGroup2.setBackgroundResource(R.drawable.__res_0x7f086166);
        }
        HSImageView hSImageView = this.U;
        if (hSImageView != null) {
            RoomAppearance roomAppearance = room.appearance;
            if (roomAppearance != null && roomAppearance.coverDynamicMask != null) {
                hSImageView.setVisibility(0);
                ImageModel imageModel = room.appearance.coverDynamicMask;
                TransmitHandler transmitHandler = ImageLoader.LIZ;
                C286290B3w c286290B3w = new C286290B3w(imageModel);
                c286290B3w.LJ = new ImageLoadListenerAdapter() { // from class: X.0B3l
                    @Override // com.bytedance.android.live.core.utils.ImageLoadListenerAdapter
                    public final void onLoadSuccess(IImageModel iImageModel, int i2, int i3, boolean z) {
                        ViewGroup.LayoutParams layoutParams = this.LIZ.U.getLayoutParams();
                        layoutParams.height = (int) (this.LIZ.U.getWidth() * (i3 / i2));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ.U, layoutParams);
                    }
                };
                c286290B3w.LJFF = true;
                c286290B3w.LIZ(this.U);
                View view2 = this.V;
                if (view2 != null) {
                    view2.setVisibility(8);
                }
                DrawLiveCoverOptView drawLiveCoverOptView4 = this.f1380X;
                if (drawLiveCoverOptView4 != null && (viewGroup = drawLiveCoverOptView4.n) != null) {
                    viewGroup.setBackground(null);
                    return;
                }
                return;
            }
            hSImageView.setVisibility(8);
        }
    }

    public C286130B3g(View view, C0B2W c0b2w, InterfaceC2284511ENi interfaceC2284511ENi, FeedDataKey feedDataKey, InterfaceC2284741EOf interfaceC2284741EOf, InterfaceC275120Ajb interfaceC275120Ajb, PublishSubject publishSubject, PublishSubject publishSubject2, ViewGroup viewGroup, Map map, C0BEM c0bem) {
        super(view, c0b2w, interfaceC2284511ENi, feedDataKey, interfaceC2284741EOf, interfaceC275120Ajb, publishSubject, publishSubject2, c0bem);
        this.M = viewGroup;
        this.N = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f8x);
        this.P = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mvr);
        this.Q = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._151_res_0x7f0ab6c8);
        this.f1379O = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f8g);
        this.R = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_container);
        DrawLiveCoverOptView drawLiveCoverOptView = (DrawLiveCoverOptView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o3w);
        this.f1380X = drawLiveCoverOptView;
        FixedRatioRelativeLayout fixedRatioRelativeLayout = (FixedRatioRelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gj_);
        this.U = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o3q);
        this.V = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o43);
        this.f1372m = map;
        fixedRatioRelativeLayout.setRatio(0.7619048f);
        if (F2().booleanValue()) {
            drawLiveCoverOptView.LIZ();
        }
    }
}
