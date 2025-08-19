package X;

import Y.ACListenerS43S0100000_6;
import Y.AConsumerS176S0000000_6;
import Y.AConsumerS94S0100000_6;
import Y.AObjectS16S0000000_6;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApis;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.user.api.IUserServiceV2;
import com.bytedance.android.live.user.api.UserSetting;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.config.link.VideoRoomPreApplyLinkUtils;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* renamed from: X.0BZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C294400BZb extends C0BW2<AbstractC293610BWa> implements Observer<KVData> {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1412m = 0;
    public DataCenter f;
    public boolean h;
    public boolean j;
    public IRoom g = C309360Bxj.LJIIJ().getCurrentRoom();
    public final C294420BZd k = new InterfaceC1698806eF<Integer>() { // from class: X.0BZd
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Integer num) throws JSONException {
            if (num.intValue() == 0) {
                ALogger.e("ttlive_link", "close video interact and open video ktv");
                this.a.f.lambda$put$1("data_need_restore_video_interact", Boolean.TRUE);
                C0C7H.LJIIJ().LJIIIZ(this.a.k);
                this.a.HV();
            }
        }
    };
    public final C294410BZc l = new InterfaceC1698806eF<Integer>() { // from class: X.0BZc
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Integer num) throws JSONException {
            if (num.intValue() == 0) {
                ALogger.e("ttlive_link", "close video interact and open video talk");
                this.a.f.lambda$put$1("data_need_restore_video_interact", Boolean.TRUE);
                C0C7H.LJIIJ().LJIIIZ(this.a.l);
                C294400BZb c294400BZb = this.a;
                c294400BZb.GV(VideoTalkIntegrationUtils.INSTANCE.isAnchorIntegrationV2(c294400BZb.g), null);
            }
        }
    };

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/plantform/dialog/AudienceTypeFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AudienceTypeFragment";
    }

    @Override // X.C0BW2
    public final float vV() {
        if (C309430Bxq.LJJJJJL()) {
            return 168.0f;
        }
        return 152.0f;
    }

    @Override // X.C0BW2
    public final String getTitle() {
        if (C0Q6W.LJJJJLL()) {
            boolean z = C0BST.LIZ;
            return C1621630sBy.LJJIII(R.string.__res_0x7f11a298);
        }
        return C1621630sBy.LJJIII(R.string.__res_0x7f11a297);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C0C7H.LJIIJ().LJIIIZ(this.k);
        C0C7H.LJIIJ().LJIIIZ(this.l);
        DataCenter dataCenter = this.f;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
    }

    public final void EV() {
        if (C292570BSa.LIZ() != null && C292570BSa.LIZ().LJLJJLL(2)) {
            this.f.lambda$put$1("cmd_force_close_linkin_before_videotalk", Boolean.TRUE);
            C0C7H.LJIIJ().LJIILL(2);
            C0C7H.LJIIJ().LJI(this.l);
            return;
        }
        GV(VideoTalkIntegrationUtils.INSTANCE.isAnchorIntegrationV2(this.g), null);
    }

    public final void FV() {
        if (C292570BSa.LIZ() != null && C292570BSa.LIZ().LJLJJLL(2)) {
            this.f.lambda$put$1("cmd_force_close_linkin_before_videotalk", Boolean.TRUE);
            C0C7H.LJIIJ().LJIILL(2);
            C0C7H.LJIIJ().LJI(this.k);
            return;
        }
        HV();
    }

    public final void HV() throws JSONException {
        boolean zIsKtvComponentV2Enable = ((IKtvService) ServiceManager.getService(IKtvService.class)).isKtvComponentV2Enable();
        TalkRoomLogUtils.LJJLIIIJL("ktv_tab");
        if (zIsKtvComponentV2Enable) {
            if (ServiceManager.getService(IKtvService.class) != null && ((IKtvService) ServiceManager.getService(IKtvService.class)).isMultiChorusEnable()) {
                TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LLIILZL("user_chorus");
            } else {
                TalkRoomLogUtils talkRoomLogUtils2 = TalkRoomLogUtils.LIZ;
                TalkRoomLogUtils.LLIILZL("music");
            }
            GV(VideoTalkIntegrationUtils.INSTANCE.isAnchorIntegrationV2(this.g), new InterfaceC294450BZg() { // from class: X.0BZe
            });
        } else {
            this.f.lambda$put$1("cmd_open_ktv_component_with_link_check", new Pair(Boolean.TRUE, "ktv_tab"));
        }
        C0BUS c0bus = this.c;
        if (c0bus != null) {
            c0bus.dismiss();
        }
    }

    public static void CV(View view) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            float fLIZIZ = C649420PSn.LIZIZ();
            if (layoutParams != null && fLIZIZ > 1.0f) {
                layoutParams.width = (int) (layoutParams.width / fLIZIZ);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(KVData kVData) {
        C0BUS c0bus;
        KVData kVData2 = kVData;
        if (kVData2 != null && TextUtils.equals(kVData2.getKey(), "live_audience_type_dialog_dismiss") && (c0bus = this.c) != null) {
            c0bus.dismiss();
        }
    }

    public static void IV(View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4jv_res_0x7f0ac636);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4jy_res_0x7f0ac639);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3j2_res_0x7f0abff0);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f086583);
        imageView.setImageResource(R.drawable.__res_0x7f087290);
        textView.setText(R.string.__res_0x7f11a98d);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        if (this.f != null) {
            VideoRoomPreApplyLinkUtils.INSTANCE.setPreMessageNumberDotCount("");
            this.f.lambda$put$1("data_video_talk_dot_with_number_show", "");
            this.f.observe("live_audience_type_dialog_dismiss", this);
        }
    }

    public final void GV(final boolean z, final InterfaceC294450BZg interfaceC294450BZg) throws JSONException {
        Single<C12M5<ILinkInitResult>> singleInitV2;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.g == null) {
            DataCenter dataCenter = this.f;
            if (dataCenter != null) {
                this.g = (IRoom) dataCenter.get("data_room", (String) null);
            }
            if (this.g == null) {
                return;
            }
        }
        if (((IMultiLinkServiceExternal) ServiceManager.getService(IMultiLinkServiceExternal.class)).getMultiDataHolderExternal().getChannelId() != 0) {
            ToastUtil.centerToast(R.string.__res_0x7f119ae5);
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJLLLLLLLZ("during_pk");
        } else {
            if (this.j) {
                return;
            }
            this.j = true;
            C0C6P.LIZ((LiveMode) this.f.get("data_live_mode", (String) LiveMode.UNDEFINED));
            final int iIntValue = C0C07.LLJJIII.LIZ().intValue();
            C314530CEm.LJIIJ(iIntValue);
            if (z) {
                singleInitV2 = ((LinkApis) LiveClient.get().getService(LinkApis.class)).initV2(this.g.getId(), 4, 16, false, iIntValue, "8,12", 0, 0, 1);
            } else {
                singleInitV2 = ((LinkApis) LiveClient.get().getService(LinkApis.class)).initV2(this.g.getId(), 4, false, iIntValue, "8,12");
            }
            ((IInteractService) ServiceManager.getService(IInteractService.class)).setDynamicFromAudience(false);
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJJI(iIntValue, 0, "click_bottom_bar_icon");
            InteractLinkFullLinkMonitor.LJIIIIZZ(iIntValue, "8,12", "click_bottom_bar_icon");
            ((InterfaceC1419010mvA) singleInitV2.as(uV())).LIZJ(new Consumer() { // from class: X.0C4F
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws Throwable {
                    String str;
                    C294400BZb c294400BZb = this.a;
                    long j = jCurrentTimeMillis;
                    int i = iIntValue;
                    InterfaceC294450BZg interfaceC294450BZg2 = interfaceC294450BZg;
                    ExtraResponse extraResponse = (ExtraResponse) obj;
                    c294400BZb.getClass();
                    C312360C6d.LIZLLL((ILinkInitResult) extraResponse.LIZJ, extraResponse.logId);
                    c294400BZb.j = false;
                    C0C58 c0c58LJIIL = C0C58.LJIIL();
                    if (extraResponse.LIZJ == 0) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a29d);
                        Exception exc = new Exception("response invalid");
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                        C0CB7.LJLLI(jCurrentTimeMillis2, exc);
                        InteractLinkFullLinkMonitor.LJIIIZ(i, jCurrentTimeMillis2, "8,12", "click_bottom_bar_icon", exc);
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initV2Success reqScene=");
                    sb.append(i);
                    sb.append(" initResult=");
                    sb.append(extraResponse.LIZJ);
                    ALogger.w("ttlive_link_video", StringBuilderCache.release(sb));
                    C0C58.LJIIL().LJJIIZ = ((ILinkInitResult) extraResponse.LIZJ).isSupportVideo();
                    C0C62 c0c62LJFF = C309360Bxj.LJFF();
                    if (c0c62LJFF != null && c0c62LJFF.LLIIZ().getValue() != null) {
                        if (((ILinkInitResult) extraResponse.LIZJ).getScene() != 0) {
                            c0c62LJFF.LLIIZ().getValue().gj(new C0C5M(((ILinkInitResult) extraResponse.LIZJ).getScene(), ((ILinkInitResult) extraResponse.LIZJ).getPlayModes(), ((ILinkInitResult) extraResponse.LIZJ).getUiLayout()));
                            PluginProperty<Integer> pluginProperty = C0C07.LLJJIII;
                            Integer numValueOf = Integer.valueOf(((ILinkInitResult) extraResponse.LIZJ).getScene());
                            pluginProperty.getClass();
                            C289910BHu.LJ(pluginProperty, numValueOf);
                        } else {
                            c0c62LJFF.LLIIZ().getValue().gj(new C0C5M(i, ((ILinkInitResult) extraResponse.LIZJ).getPlayModes(), ((ILinkInitResult) extraResponse.LIZJ).getUiLayout()));
                        }
                    }
                    if (C309360Bxj.LJIIJ() != null && C309360Bxj.LJIIJ().getRoom() != null && C309360Bxj.LJIIJ().getRoom().getValue().getLinkerDetail() != null && ((ILinkInitResult) extraResponse.LIZJ).getPlayModes() != null) {
                        ArrayList arrayList = new ArrayList();
                        Iterator<Integer> it = ((ILinkInitResult) extraResponse.LIZJ).getPlayModes().iterator();
                        while (it.hasNext()) {
                            arrayList.add(Long.valueOf(it.next().intValue()));
                        }
                        C309360Bxj.LJIIJ().getRoom().getValue().getLinkerDetail().setPlayModes(arrayList);
                    }
                    c294400BZb.g.setLinkInitResult((ILinkInitResult) extraResponse.LIZJ);
                    c0c58LJIIL.LJIIJ = ((ILinkInitResult) extraResponse.LIZJ).getRtcExtInfo();
                    c0c58LJIIL.LJIIL = ((ILinkInitResult) extraResponse.LIZJ).getLiveCoreExtInfo();
                    c0c58LJIIL.LJIIZILJ = ((ILinkInitResult) extraResponse.LIZJ).getMultiLiveCoreInfo();
                    c0c58LJIIL.LJIILIIL = ((ILinkInitResult) extraResponse.LIZJ).getMultiRtcInfo();
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - j;
                    C0CB7.LJLLILLLL(jCurrentTimeMillis3);
                    InteractLinkFullLinkMonitor.LJIIJ("8,12", 0, ((ILinkInitResult) extraResponse.LIZJ).getScene(), (ILinkInitResult) extraResponse.LIZJ, jCurrentTimeMillis3, extraResponse.logId, "click_bottom_bar_icon");
                    ILinkInitResult iLinkInitResult = (ILinkInitResult) extraResponse.LIZJ;
                    if (TextUtils.isEmpty(iLinkInitResult.getLinkMicIdStr())) {
                        c0c58LJIIL.LJFF = iLinkInitResult.getLinkMicIdStr();
                        c0c58LJIIL.LJ = iLinkInitResult.getLinkMicIdStr();
                    } else {
                        c0c58LJIIL.LJ = iLinkInitResult.getLinkMicIdStr();
                        c0c58LJIIL.LJFF = iLinkInitResult.getLinkMicIdStr();
                    }
                    c0c58LJIIL.LJIIIZ = iLinkInitResult.getVendor();
                    c0c58LJIIL.LJIIJ = iLinkInitResult.getRtcExtInfo();
                    if (C292570BSa.LIZ() != null) {
                        C292570BSa.LIZ().mh(32, "initV2");
                    }
                    C0BUS c0bus = c294400BZb.c;
                    if (c0bus != null) {
                        c0bus.dismiss();
                    }
                    C0C7H.LJIIJ().LJIILL(2);
                    if (UserSetting.LIZIZ()) {
                        IUserServiceV2 iUserServiceV2 = (IUserServiceV2) ServiceManager.getService(IUserServiceV2.class);
                        if (iUserServiceV2 != null) {
                            iUserServiceV2.updateCurrentUser(c294400BZb.f, "AudienceTypeFragment").subscribe(new LiveEmptyObserver());
                        }
                    } else {
                        ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().updateCurrentUser().subscribe(new LiveEmptyObserver());
                    }
                    if (interfaceC294450BZg2 != null) {
                        IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
                        Boolean bool = Boolean.TRUE;
                        ((IKtvService) ServiceManager.getService(IKtvService.class)).sendKtvComponentV2Command((InterfaceC269810Ab2) iKtvService.createKtvCommand(1, bool, "ktv_tab", null, bool, "ktv_tab", null));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onInitV2Success ");
                    sb2.append(iLinkInitResult);
                    ALogger.i("ttlive_link", StringBuilderCache.release(sb2));
                    HashMap map = new HashMap();
                    map.put("live_type", "video_live");
                    TalkRoomLogUtils.LJLIL(Integer.valueOf(iLinkInitResult.getScene()), map);
                    TalkRoomLogUtils.LLF(iLinkInitResult.getPlayModes(), map);
                    if (((ILinkInitResult) extraResponse.LIZJ).getPlayModes() != null && ((ILinkInitResult) extraResponse.LIZJ).getPlayModes().contains(1)) {
                        map.put("play_type", "video_friend");
                    }
                    if (LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue()) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    map.put("is_camera_allow", str);
                    if (c294400BZb.g.getCircleInfo() != null && c294400BZb.g.getCircleInfo().getCircleId() > 0) {
                        map.put("circle_name", c294400BZb.g.getCircleInfo().getCircleName());
                    }
                    map.put("shoot_way", "null");
                    String str2 = TalkRoomLogUtils.LJ;
                    if (str2 != null) {
                        map.put("source", str2);
                    }
                    if (C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
                        map.put("is_invite_only", ProfileManager.VERSION);
                    } else {
                        map.put("is_invite_only", "0");
                    }
                    TalkRoomLogUtils.LJLJLJ(map);
                    if (MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class).getMap().get("enter_from") == "group_live") {
                        map.put("source", "group_live");
                    }
                    MiddlewareLiveLogger.inst().sendLog("anchor_audience_connection_open_success", map, IRoom.class, C274780Aj3.class);
                }
            }, new Consumer() { // from class: X.0BZh
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws JSONException, Resources.NotFoundException {
                    final C294400BZb c294400BZb = this.a;
                    final boolean z2 = z;
                    final InterfaceC294450BZg interfaceC294450BZg2 = interfaceC294450BZg;
                    long j = jCurrentTimeMillis;
                    Throwable th = (Throwable) obj;
                    c294400BZb.getClass();
                    new C1417120ms7(1, new Function0() { // from class: X.0BZf
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() throws JSONException {
                            c294400BZb.GV(z2, interfaceC294450BZg2);
                            return null;
                        }
                    }, new AObjectS16S0000000_6(0)).LIZJ(th);
                    c294400BZb.j = false;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
                    C0CB7.LJLLI(jCurrentTimeMillis2, th);
                    InteractLinkFullLinkMonitor.LJIIIZ(0, jCurrentTimeMillis2, "8,12", "click_bottom_bar_icon", th);
                    if ((th instanceof ApiServerException) && ((ApiException) th).getErrorCode() == 31011) {
                        ((InterfaceC1419010mvA) ((LinkApi) LiveClient.get().getService(LinkApi.class)).getLatestBanRecord(13L).as(c294400BZb.uV())).LIZJ(new AConsumerS94S0100000_6(c294400BZb, 0), new AConsumerS176S0000000_6(0));
                    } else {
                        ExceptionUtils.handleException(c294400BZb.getContext(), th, R.string.__res_0x7f11a29d);
                    }
                    c294400BZb.h = false;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        long roomId;
        Object ownerUserIdString;
        IRoom value;
        IRoom value2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d39a1, viewGroup, false);
        TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
        TalkRoomLogUtils.LLIILZL("link_icon");
        boolean z = C0BST.LIZ;
        if (C309430Bxq.LJJJJJL()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d39a3, viewGroup, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_interact);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_interact_desc);
            if (!C0Q6W.LJLJI() && C293340BUz.LIZ(this.f)) {
                IV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.video_ktv_room);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.video_ktv_room_icon);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_video_ktv_tips);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f086583);
                imageView.setImageResource(R.drawable.__res_0x7f086e16);
                textView2.setText(R.string.__res_0x7f11a98d);
            }
            VideoRoomPreApplyLinkUtils videoRoomPreApplyLinkUtils = VideoRoomPreApplyLinkUtils.INSTANCE;
            if (videoRoomPreApplyLinkUtils.audienceMultiEntrance(this.g)) {
                if (videoRoomPreApplyLinkUtils.labGroupOneSubTwo(this.g)) {
                    textView.setText(R.string.__res_0x7f11b15d);
                } else {
                    textView.setText(R.string.__res_0x7f11b15c);
                }
            }
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d39a2, viewGroup, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_interact);
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_interact_desc);
            VideoRoomPreApplyLinkUtils videoRoomPreApplyLinkUtils2 = VideoRoomPreApplyLinkUtils.INSTANCE;
            if (videoRoomPreApplyLinkUtils2.audienceMultiEntrance(this.g)) {
                if (videoRoomPreApplyLinkUtils2.labGroupOneSubTwo(this.g)) {
                    textView3.setText(R.string.__res_0x7f11b15d);
                } else {
                    textView3.setText(R.string.__res_0x7f11b15c);
                }
            }
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3j2_res_0x7f0abff0)).setText(R.string.__res_0x7f11b15e);
            if (!C0Q6W.LJLJI() && C293340BUz.LIZ(this.f)) {
                IV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
        }
        if (C649420PSn.LIZLLL()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.double_talk);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4jv_res_0x7f0ac636);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.video_ktv_room);
            CV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            CV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            CV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.double_talk), new ACListenerS43S0100000_6(this, 0));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4jv_res_0x7f0ac636), new ACListenerS43S0100000_6(this, 1));
        if (C309430Bxq.LJJJJJL()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.video_ktv_room), new ACListenerS43S0100000_6(this, 2));
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value2 = room.getValue()) != null) {
            roomId = value2.getRoomId();
        } else {
            roomId = 0;
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 == null || (value = room2.getValue()) == null || (ownerUserIdString = value.getOwnerUserIdString()) == null) {
            ownerUserIdString = 0L;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        TalkRoomLogUtils.LLFF(linkedHashMap);
        linkedHashMap.put("source", "ktv_tab");
        linkedHashMap.put("room_id", String.valueOf(roomId));
        linkedHashMap.put("anchor_id", ownerUserIdString.toString());
        MiddlewareLiveLogger.inst().sendLog("livesdk_live_music_icon_show", linkedHashMap, IRoom.class);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
