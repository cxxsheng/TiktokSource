package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.digitavatar.ktvavatar.KtvSingMode;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0C2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311320C2d extends C1627510sLS {
    public static final C310650Bzo q;
    public static final /* synthetic */ KProperty<Object>[] r;
    public final C951570alE b;
    public final C951570alE c;
    public final C951570alE d;
    public final C951570alE e;
    public final C951570alE f;
    public final C951570alE g;
    public final C951570alE h;
    public final C951570alE i;
    public final C951570alE j;
    public final C951570alE k;
    public final C951570alE l;

    /* renamed from: m, reason: collision with root package name */
    public final C951570alE f1430m;
    public final C951570alE n;
    public boolean o;
    public String p;

    public final InterfaceC1162204Zt<C311340C2f> cl1() {
        return (InterfaceC1162204Zt) this.g.LIZ(this, r[5]);
    }

    public final InterfaceC1616790s4A<ITalkRoomDynamicEmojiFlex> fl1() {
        return (InterfaceC1616790s4A) this.f1430m.LIZ(this, r[11]);
    }

    public final InterfaceC1616790s4A<C0C74> gl1() {
        return (InterfaceC1616790s4A) this.j.LIZ(this, r[8]);
    }

    public final InterfaceC1162204Zt<KtvSingMode> hl1() {
        return (InterfaceC1162204Zt) this.f.LIZ(this, r[4]);
    }

    public final InterfaceC1162204Zt<Boolean> il1() {
        return (InterfaceC1162204Zt) this.k.LIZ(this, r[9]);
    }

    public final VideoShowMode bl1() {
        return (VideoShowMode) ((InterfaceC1162304Zu) this.h.LIZ(this, r[6])).getValue();
    }

    public final boolean dl1() {
        return ((Boolean) ((InterfaceC1162304Zu) this.c.LIZ(this, r[1])).getValue()).booleanValue();
    }

    public final VideoShowMode el1() {
        return (VideoShowMode) ((InterfaceC1162304Zu) this.e.LIZ(this, r[3])).getValue();
    }

    public final void kl1() {
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), cl1().getValue());
        PluginProperty<Map<String, String>> pluginProperty = LiveInfraPluginProperties.LIVE_VOICE_ROOM_KTV_DIGIT_AVATAR;
        Map<String, String> mapLIZ = pluginProperty.LIZ();
        Intrinsics.checkNotNullExpressionValue(mapLIZ, "getValue(...)");
        Map<String, String> map = mapLIZ;
        String strLJJJJZI = C309430Bxq.LJJJJZI();
        strLJJJJZI.toString();
        map.put(strLJJJJZI, json);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, map);
    }

    public final void al1() {
        boolean zBooleanValue;
        IRoom value;
        Boolean boolIsAnchor = C309360Bxj.LJIIJ().isAnchor();
        if (boolIsAnchor != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        } else {
            zBooleanValue = false;
        }
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (!((ArrayList) C311350C2g.LIZIZ(value, zBooleanValue, false)).contains(bl1())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkEnsureVideoShowMode: 当前showMode为");
            sb.append(bl1());
            sb.append("，但是房间/用户不支持该showMode，so校正为AUDIO");
            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
            ll1(VideoShowMode.AUDIO);
        }
    }

    public C311320C2d() {
        Boolean bool = Boolean.FALSE;
        this.b = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.c = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.d = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        VideoShowMode videoShowMode = VideoShowMode.AUDIO;
        this.e = C1606420rnR.LIZ(this, videoShowMode, AFLambdaS390S0000000_32.get$arr$(332));
        this.f = C1606420rnR.LIZ(this, KtvSingMode.AUDIO, AFLambdaS390S0000000_32.get$arr$(332));
        this.g = C1606420rnR.LIZ(this, new C311340C2f(false, null, null, 63), AFLambdaS390S0000000_32.get$arr$(332));
        this.h = C1606420rnR.LIZ(this, videoShowMode, AFLambdaS390S0000000_32.get$arr$(332));
        this.i = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.j = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.k = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.l = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.f1430m = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        this.n = C1606450rnU.LIZ(this, AFLambdaS390S0000000_32.get$arr$(329));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C311320C2d.class, "restoreDigitAvatar", "getRestoreDigitAvatar()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C311320C2d.class, "isDigitAvatarLoading", "isDigitAvatarLoading()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C311320C2d.class, "isDigitAvatarLoaded", "isDigitAvatarLoaded()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C311320C2d.class, "lastViewShowMode", "getLastViewShowMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(C311320C2d.class, "singMode", "getSingMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(C311320C2d.class, "digitAvatar", "getDigitAvatar()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl6);
        PropertyReference1Impl propertyReference1Impl7 = new PropertyReference1Impl(C311320C2d.class, "currentVideoShowMode", "getCurrentVideoShowMode()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl7);
        PropertyReference1Impl propertyReference1Impl8 = new PropertyReference1Impl(C311320C2d.class, "setVideoShowModeEvent", "getSetVideoShowModeEvent()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl8);
        PropertyReference1Impl propertyReference1Impl9 = new PropertyReference1Impl(C311320C2d.class, "setVideoShowModeResult", "getSetVideoShowModeResult()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl9);
        PropertyReference1Impl propertyReference1Impl10 = new PropertyReference1Impl(C311320C2d.class, "usedAvatarThisLinkRound", "getUsedAvatarThisLinkRound()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl10);
        PropertyReference1Impl propertyReference1Impl11 = new PropertyReference1Impl(C311320C2d.class, "currentUsingDigitAvatarInVideoTalkRoom", "getCurrentUsingDigitAvatarInVideoTalkRoom()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl11);
        PropertyReference1Impl propertyReference1Impl12 = new PropertyReference1Impl(C311320C2d.class, "sendAvatarEmoji", "getSendAvatarEmoji()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl12);
        PropertyReference1Impl propertyReference1Impl13 = new PropertyReference1Impl(C311320C2d.class, "requestUpdateAvatar", "getRequestUpdateAvatar()Lcom/bytedance/live/datacontext/IEventMember;", 0);
        Reflection.property1(propertyReference1Impl13);
        PropertyReference1Impl propertyReference1Impl14 = new PropertyReference1Impl(C311320C2d.class, "isPickImageWithGallery", "isPickImageWithGallery()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl14);
        PropertyReference1Impl propertyReference1Impl15 = new PropertyReference1Impl(C311320C2d.class, "isPickImageWidthCamera", "isPickImageWidthCamera()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl15);
        r = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6, propertyReference1Impl7, propertyReference1Impl8, propertyReference1Impl9, propertyReference1Impl10, propertyReference1Impl11, propertyReference1Impl12, propertyReference1Impl13, propertyReference1Impl14, propertyReference1Impl15};
        q = new C310650Bzo();
    }

    public final void Zk1() {
        IRoom value;
        String ownerUserIdString;
        IRoom value2;
        String strLIZ;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<IRoom> room;
        boolean z;
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ == null) {
            return;
        }
        int i = C310710Bzu.LIZ[hl1().getValue().ordinal()];
        IRoom value3 = null;
        boolean zBooleanValue = false;
        if (i != 1) {
            if (i == 2) {
                InterfaceC1162204Zt<IRoom> room2 = interfaceC1591810rPsLJIIJ.getRoom();
                if (room2 != null) {
                    value = room2.getValue();
                } else {
                    value = null;
                }
                if (C0C07.LLIIII.LIZ().booleanValue()) {
                    if (value != null) {
                        ownerUserIdString = value.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    if (Intrinsics.areEqual(ownerUserIdString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                        if (((Boolean) C0Q6W.y2.getValue(null, C0Q6W.LIZ[412])).booleanValue()) {
                            return;
                        }
                    } else {
                        if (value != null) {
                            strLIZ = C292530BRw.LIZ(value, "ktv_enable_avatar", "");
                        } else {
                            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(C183P.LJFF(InterfaceC1591810rPs.class))) != null && (room = roomDataContext.getRoom()) != null) {
                                value2 = room.getValue();
                            } else {
                                value2 = null;
                            }
                            strLIZ = C292530BRw.LIZ(value2, "ktv_enable_avatar", "");
                        }
                        if (strLIZ.length() == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (z) {
                            if (((Boolean) C0Q6W.z2.getValue(null, C0Q6W.LIZ[413])).booleanValue()) {
                                return;
                            }
                        } else if (Intrinsics.areEqual(strLIZ, "2") && ((Boolean) C0Q6W.z2.getValue(null, C0Q6W.LIZ[413])).booleanValue()) {
                            return;
                        }
                        float score = DeviceScoreHelper.getScore(true);
                        if (score <= 0.0f || score >= ((Number) C0Q6W.LLLZ.getValue(null, C0Q6W.LIZ[210])).floatValue()) {
                            return;
                        }
                    }
                }
                ALogger.i("KtvDigitAvatar", "checkEnsureSingMode: 当前演唱模式为DIGIT_AVATAR，但是房间/用户不支持avatar演唱，so校正为AUDIO");
                hl1().setValue(KtvSingMode.AUDIO);
                return;
            }
            return;
        }
        Boolean boolIsAnchor = interfaceC1591810rPsLJIIJ.isAnchor();
        if (boolIsAnchor != null) {
            zBooleanValue = boolIsAnchor.booleanValue();
        }
        InterfaceC1162204Zt<IRoom> room3 = interfaceC1591810rPsLJIIJ.getRoom();
        if (room3 != null) {
            value3 = room3.getValue();
        }
        if (C309430Bxq.LJJJLL(1, value3, zBooleanValue)) {
            return;
        }
        ALogger.i("KtvDigitAvatar", "checkEnsureSingMode: 当前演唱模式为VIDEO，但是房间/用户不支持视频演唱，so校正为AUDIO");
        hl1().setValue(KtvSingMode.AUDIO);
    }

    public final void ml1(boolean z) {
        ((InterfaceC1162304Zu) this.c.LIZ(this, r[1])).setValue(Boolean.valueOf(z));
    }

    public final Disposable jl1(Consumer<VideoShowMode> currentVideoShowModeObserver) {
        Intrinsics.checkNotNullParameter(currentVideoShowModeObserver, "currentVideoShowModeObserver");
        ALogger.w("DigitAvatarContext", "observeCurrentVideoShowMode");
        return ((InterfaceC1162204Zt) this.h.LIZ(this, r[6])).onValueChanged().subscribe(currentVideoShowModeObserver);
    }

    public final void ll1(VideoShowMode currentVideoShowMode) {
        Intrinsics.checkNotNullParameter(currentVideoShowMode, "currentVideoShowMode");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCurrentVideoShowMode ;; newVideoShowMode == ");
        sb.append(currentVideoShowMode);
        sb.append(" ;; oldVideoShowMode == ");
        sb.append(bl1());
        ALogger.w("DigitAvatarContext", StringBuilderCache.release(sb));
        ((InterfaceC1162304Zu) this.h.LIZ(this, r[6])).setValue(currentVideoShowMode);
    }
}
