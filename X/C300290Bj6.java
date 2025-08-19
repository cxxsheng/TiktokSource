package X;

import X.C0C07;
import X.C0C58;
import X.C0C5M;
import X.C0C62;
import X.C0C7H;
import X.C0CB7;
import X.C0CCE;
import X.C12M5;
import X.C274780Aj3;
import X.C289910BHu;
import X.C292570BSa;
import X.C309360Bxj;
import X.C312360C6d;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC300310Bj8;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.InteractLinkFullLinkMonitor;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApis;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkInitResult;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.message.ClientUIInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S2210100_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0Bj6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C300290Bj6 {
    public final DataCenter LIZ;
    public final Context LIZIZ;
    public final IRoom LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final LifecycleOwner LJFF;
    public boolean LJI;
    public boolean LJII;
    public final C300280Bj5 LJIIIIZZ;

    public final void LIZ() {
        if (C292570BSa.LIZ() != null && C292570BSa.LIZ().LJLJJLL(2)) {
            this.LIZ.lambda$put$1("cmd_force_close_linkin_before_videotalk", Boolean.TRUE);
            C0C7H.LJIIJ().LJIILL(2);
            C0C7H.LJIIJ().LJI(this.LJIIIIZZ);
            return;
        }
        LIZIZ(false);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.bytedance.android.livesdkapi.depend.model.live.Room] */
    /* JADX WARN: Type inference failed for: r2v25, types: [T, java.lang.Object] */
    public final void LIZIZ(boolean z) throws JSONException {
        final InterfaceC300310Bj8 interfaceC300310Bj8 = null;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = C309360Bxj.LJIIJ().getCurrentRoom();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (objectRef.element == 0) {
            DataCenter dataCenter = this.LIZ;
            if (dataCenter != null) {
                objectRef.element = dataCenter.get("data_room", (String) null);
            }
            if (objectRef.element == 0) {
                return;
            }
        }
        IService service = ServiceManager.getService(IMultiLinkServiceExternal.class);
        Intrinsics.checkNotNull(service);
        if (((IMultiLinkServiceExternal) service).getMultiDataHolderExternal().getChannelId() != 0) {
            ToastUtil.centerToast(R.string.__res_0x7f119ae5);
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJLIIIJLLLLLLLZ("during_pk");
            return;
        }
        if (this.LJII) {
            return;
        }
        this.LJII = true;
        C0C6P.LIZ((LiveMode) this.LIZ.get("data_live_mode", (String) LiveMode.UNDEFINED));
        final int i = this.LIZLLL;
        final String str = "8,12";
        C314530CEm.LJIIJ(i);
        Single<C12M5<ILinkInitResult>> singleInitV2 = ((LinkApis) LiveClient.get().getService(LinkApis.class)).initV2(((IRoom) objectRef.element).getId(), 4, 16, false, i, "8,12", 0, this.LJ, 2);
        IService service2 = ServiceManager.getService(IInteractService.class);
        Intrinsics.checkNotNull(service2);
        ((IInteractService) service2).setDynamicFromAudience(false);
        final String str2 = "click_bottom_bar_icon";
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        int i2 = this.LJ;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJLIIIJJI(i, i2, "click_bottom_bar_icon");
        InteractLinkFullLinkMonitor.LJIIIIZZ(i, "8,12", "click_bottom_bar_icon");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        singleInitV2.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<C12M5<ILinkInitResult>, Unit>(jCurrentTimeMillis, str, i, str2, interfaceC300310Bj8, objectRef) { // from class: com.bytedance.android.live.liveinteract.videotalk.utils.VideoLinkModeSelectManager$openTalkRoom$1
            public final /* synthetic */ int $finalSelectScene;
            public final /* synthetic */ Ref.ObjectRef<IRoom> $mRoom;
            public final /* synthetic */ String $openSource;
            public final /* synthetic */ InterfaceC300310Bj8 $openVideoTalkRoomCallback;
            public final /* synthetic */ long $startTime;
            public final /* synthetic */ String $supportScenes;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
                this.$mRoom = objectRef;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C12M5<ILinkInitResult> c12m5) throws Throwable {
                String str3;
                C12M5<ILinkInitResult> c12m52 = c12m5;
                Intrinsics.checkNotNull(c12m52);
                ILinkInitResult iLinkInitResult = c12m52.LIZJ;
                Intrinsics.checkNotNull(iLinkInitResult);
                C312360C6d.LIZLLL(iLinkInitResult, c12m52.logId);
                this.this$0.LJII = false;
                C0C58 c0c58LJIIL = C0C58.LJIIL();
                if (c12m52.LIZJ == null) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a29d);
                    Exception exc = new Exception("response invalid");
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - this.$startTime;
                    C0CB7.LJLLI(jCurrentTimeMillis2, exc);
                    InteractLinkFullLinkMonitor.LJIIIZ(this.$finalSelectScene, jCurrentTimeMillis2, this.$supportScenes, this.$openSource, exc);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("initV2Success reqScene=");
                    sb.append(this.$finalSelectScene);
                    sb.append(" initResult=");
                    sb.append(c12m52.LIZJ);
                    ALogger.w("ttlive_link_video", StringBuilderCache.release(sb));
                    C0C58 c0c58LJIIL2 = C0C58.LJIIL();
                    ILinkInitResult iLinkInitResult2 = c12m52.LIZJ;
                    Intrinsics.checkNotNull(iLinkInitResult2);
                    c0c58LJIIL2.LJJIIZ = iLinkInitResult2.isSupportVideo();
                    C0C62 c0c62LJFF = C309360Bxj.LJFF();
                    if (c0c62LJFF != null) {
                        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = c0c62LJFF.LLIIZ();
                        Intrinsics.checkNotNull(interfaceC1702406epLLIIZ);
                        if (interfaceC1702406epLLIIZ.getValue() != null) {
                            ILinkInitResult iLinkInitResult3 = c12m52.LIZJ;
                            Intrinsics.checkNotNull(iLinkInitResult3);
                            if (iLinkInitResult3.getScene() != 0) {
                                InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = c0c62LJFF.LLIIZ();
                                Intrinsics.checkNotNull(interfaceC1702406epLLIIZ2);
                                C0CCE value = interfaceC1702406epLLIIZ2.getValue();
                                Intrinsics.checkNotNull(value);
                                ILinkInitResult iLinkInitResult4 = c12m52.LIZJ;
                                Intrinsics.checkNotNull(iLinkInitResult4);
                                int scene = iLinkInitResult4.getScene();
                                ILinkInitResult iLinkInitResult5 = c12m52.LIZJ;
                                Intrinsics.checkNotNull(iLinkInitResult5);
                                List<Integer> playModes = iLinkInitResult5.getPlayModes();
                                ILinkInitResult iLinkInitResult6 = c12m52.LIZJ;
                                Intrinsics.checkNotNull(iLinkInitResult6);
                                int uiLayout = iLinkInitResult6.getUiLayout();
                                ILinkInitResult iLinkInitResult7 = c12m52.LIZJ;
                                Intrinsics.checkNotNull(iLinkInitResult7);
                                value.gj(new C0C5M(scene, playModes, uiLayout, iLinkInitResult7.getClientUIInfo(), 8));
                                PluginProperty<Integer> pluginProperty = C0C07.LLJJIII;
                                ILinkInitResult iLinkInitResult8 = c12m52.LIZJ;
                                Intrinsics.checkNotNull(iLinkInitResult8);
                                Integer numValueOf = Integer.valueOf(iLinkInitResult8.getScene());
                                pluginProperty.getClass();
                                C289910BHu.LJ(pluginProperty, numValueOf);
                            } else {
                                InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ3 = c0c62LJFF.LLIIZ();
                                Intrinsics.checkNotNull(interfaceC1702406epLLIIZ3);
                                C0CCE value2 = interfaceC1702406epLLIIZ3.getValue();
                                Intrinsics.checkNotNull(value2);
                                int i3 = this.$finalSelectScene;
                                ILinkInitResult iLinkInitResult9 = c12m52.LIZJ;
                                Intrinsics.checkNotNull(iLinkInitResult9);
                                List<Integer> playModes2 = iLinkInitResult9.getPlayModes();
                                ILinkInitResult iLinkInitResult10 = c12m52.LIZJ;
                                Intrinsics.checkNotNull(iLinkInitResult10);
                                value2.gj(new C0C5M(i3, playModes2, iLinkInitResult10.getUiLayout(), (ClientUIInfo) null, 24));
                            }
                        }
                    }
                    if (C309360Bxj.LJIIJ() != null && C309360Bxj.LJIIJ().getRoom() != null) {
                        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
                        Intrinsics.checkNotNull(room);
                        if (room.getValue().getLinkerDetail() != null) {
                            ILinkInitResult iLinkInitResult11 = c12m52.LIZJ;
                            Intrinsics.checkNotNull(iLinkInitResult11);
                            if (iLinkInitResult11.getPlayModes() != null) {
                                ArrayList arrayList = new ArrayList();
                                ILinkInitResult iLinkInitResult12 = c12m52.LIZJ;
                                Intrinsics.checkNotNull(iLinkInitResult12);
                                Iterator<Integer> it = iLinkInitResult12.getPlayModes().iterator();
                                while (it.hasNext()) {
                                    arrayList.add(Long.valueOf(it.next().intValue()));
                                }
                                InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
                                Intrinsics.checkNotNull(room2);
                                ILinkerDetail linkerDetail = room2.getValue().getLinkerDetail();
                                Intrinsics.checkNotNull(linkerDetail);
                                linkerDetail.setPlayModes(arrayList);
                            }
                        }
                    }
                    this.$mRoom.element.setLinkInitResult(c12m52.LIZJ);
                    ILinkInitResult iLinkInitResult13 = c12m52.LIZJ;
                    Intrinsics.checkNotNull(iLinkInitResult13);
                    c0c58LJIIL.LJIIJ = iLinkInitResult13.getRtcExtInfo();
                    ILinkInitResult iLinkInitResult14 = c12m52.LIZJ;
                    Intrinsics.checkNotNull(iLinkInitResult14);
                    c0c58LJIIL.LJIIL = iLinkInitResult14.getLiveCoreExtInfo();
                    ILinkInitResult iLinkInitResult15 = c12m52.LIZJ;
                    Intrinsics.checkNotNull(iLinkInitResult15);
                    c0c58LJIIL.LJIIZILJ = iLinkInitResult15.getMultiLiveCoreInfo();
                    ILinkInitResult iLinkInitResult16 = c12m52.LIZJ;
                    Intrinsics.checkNotNull(iLinkInitResult16);
                    c0c58LJIIL.LJIILIIL = iLinkInitResult16.getMultiRtcInfo();
                    long jCurrentTimeMillis3 = System.currentTimeMillis() - this.$startTime;
                    C0CB7.LJLLILLLL(jCurrentTimeMillis3);
                    String str4 = this.$supportScenes;
                    ILinkInitResult iLinkInitResult17 = c12m52.LIZJ;
                    Intrinsics.checkNotNull(iLinkInitResult17);
                    int scene2 = iLinkInitResult17.getScene();
                    ILinkInitResult iLinkInitResult18 = c12m52.LIZJ;
                    Intrinsics.checkNotNull(iLinkInitResult18);
                    InteractLinkFullLinkMonitor.LJIIJ(str4, 0, scene2, iLinkInitResult18, jCurrentTimeMillis3, c12m52.logId, this.$openSource);
                    ILinkInitResult iLinkInitResult19 = c12m52.LIZJ;
                    Intrinsics.checkNotNull(iLinkInitResult19);
                    if (TextUtils.isEmpty(iLinkInitResult19.getLinkMicIdStr())) {
                        c0c58LJIIL.LJFF = iLinkInitResult19.getLinkMicIdStr();
                        c0c58LJIIL.LJ = iLinkInitResult19.getLinkMicIdStr();
                    } else {
                        c0c58LJIIL.LJ = iLinkInitResult19.getLinkMicIdStr();
                        c0c58LJIIL.LJFF = iLinkInitResult19.getLinkMicIdStr();
                    }
                    c0c58LJIIL.LJIIIZ = iLinkInitResult19.getVendor();
                    c0c58LJIIL.LJIIJ = iLinkInitResult19.getRtcExtInfo();
                    if (C292570BSa.LIZ() != null) {
                        C292570BSa.LIZ().mh(32, "initV2");
                    }
                    C0C7H.LJIIJ().LJIILL(2);
                    IService service3 = ServiceManager.getService(IMiddlewareUserService.class);
                    Intrinsics.checkNotNull(service3);
                    ((IMiddlewareUserService) service3).user().updateCurrentUser().subscribe(new LiveEmptyObserver());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onInitV2Success ");
                    sb2.append(iLinkInitResult19);
                    ALogger.i("ttlive_link", StringBuilderCache.release(sb2));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("live_type", "video_live");
                    TalkRoomLogUtils.LJLIIL(Integer.valueOf(iLinkInitResult19.getScene()), null, linkedHashMap);
                    List<Integer> playModes3 = iLinkInitResult19.getPlayModes();
                    Intrinsics.checkNotNullExpressionValue(playModes3, "getPlayModes(...)");
                    TalkRoomLogUtils.LLF(playModes3, linkedHashMap);
                    ILinkInitResult iLinkInitResult20 = c12m52.LIZJ;
                    Intrinsics.checkNotNull(iLinkInitResult20);
                    if (iLinkInitResult20.getPlayModes() != null) {
                        ILinkInitResult iLinkInitResult21 = c12m52.LIZJ;
                        Intrinsics.checkNotNull(iLinkInitResult21);
                        if (iLinkInitResult21.getPlayModes().contains(1)) {
                            linkedHashMap.put("play_type", "video_friend");
                        }
                    }
                    if (LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ().booleanValue()) {
                        str3 = "on";
                    } else {
                        str3 = "off";
                    }
                    linkedHashMap.put("is_camera_allow", str3);
                    if (this.$mRoom.element.getCircleInfo() != null && this.$mRoom.element.getCircleInfo().getCircleId() > 0) {
                        linkedHashMap.put("circle_name", this.$mRoom.element.getCircleInfo().getCircleName());
                    }
                    linkedHashMap.put("shoot_way", "null");
                    String str5 = TalkRoomLogUtils.LJ;
                    if (str5 != null) {
                        Intrinsics.checkNotNull(str5);
                        linkedHashMap.put("source", str5);
                    }
                    if (C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
                        linkedHashMap.put("is_invite_only", ProfileManager.VERSION);
                    } else {
                        linkedHashMap.put("is_invite_only", "0");
                    }
                    TalkRoomLogUtils.LJLJLJ(linkedHashMap);
                    MiddlewareLiveLogger.inst().sendLog("anchor_audience_connection_open_success", linkedHashMap, IRoom.class, C274780Aj3.class);
                }
                return Unit.INSTANCE;
            }
        }, 199), new AConsumerS94S0100000_6((Function1) new ALambdaS0S2210100_6(this, jCurrentTimeMillis, "8,12", "click_bottom_bar_icon", (InterfaceC300310Bj8) null, z, 0), 199));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Bj5] */
    public C300290Bj6(DataCenter mDataCenter, Context context, IRoom mRoom, int i, int i2, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = mDataCenter;
        this.LIZIZ = context;
        this.LIZJ = mRoom;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = lifecycleOwner;
        this.LJIIIIZZ = new InterfaceC1698806eF<Integer>() { // from class: X.0Bj5
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Integer num) throws JSONException {
                Integer num2 = num;
                if (num2 != null && num2.intValue() == 0) {
                    ALogger.e("ttlive_link", "close video interact and open video talk");
                    this.a.LIZ.lambda$put$1("data_need_restore_video_interact", Boolean.TRUE);
                    C0C7H.LJIIJ().LJIIIZ(this);
                    this.a.LIZIZ(false);
                }
            }
        };
    }
}
