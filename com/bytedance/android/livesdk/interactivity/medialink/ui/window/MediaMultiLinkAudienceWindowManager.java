package com.bytedance.android.livesdk.interactivity.medialink.ui.window;

import X.C1295704vQ;
import X.C1355220lGH;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C17I0;
import X.C17JI;
import X.C17JM;
import X.C17JP;
import X.C17JR;
import X.C21043217Gh;
import X.C21047417Hx;
import X.C21047717Ia;
import X.C21049117Io;
import X.C21051717Jo;
import X.C21056317Li;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C307780BvB;
import X.C307790BvC;
import X.C672110QHu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1419000mv9;
import X.InterfaceC21050617Jd;
import X.InterfaceC21054217Kn;
import X.InterfaceC21054417Kp;
import X.InterfaceC21056217Lh;
import X.InterfaceC909140Zen;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS180S0100000_43;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiHelper;
import com.bytedance.android.live.liveinteract.api.utils.LiveSeiUtil;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.interactivity.medialink.contract.MediaMultiAnchorLinkContext;
import com.bytedance.android.livesdk.interactivity.medialink.logs.MediaMultiEnterRoomTracer;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.SeiAppData;
import com.bytedance.android.livesdkapi.model.SeiRegion;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.miniapp_api.MicroConstants;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS229S0300000_6;
import kotlin.jvm.internal.ALambdaS57S1000000_6;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class MediaMultiLinkAudienceWindowManager extends C21051717Jo implements InterfaceC909140Zen, Observer<KVData>, C17I0, InterfaceC21050617Jd, InterfaceC21054217Kn, InterfaceC21056217Lh {
    public final C307790BvC A;
    public final AObjectS180S0100000_43 B;
    public final FrameLayout a;
    public final RoomContext b;
    public final DataCenter c;
    public final C17JI d;
    public final MediaMultiAnchorLinkContext e;
    public final float f;
    public final float g;
    public final LiveSeiHelper h;
    public final ArrayList<MediaMultiAnchorWindowV2> i;
    public InterfaceC21054417Kp j;
    public C307780BvB k;
    public final CompositeDisposable l;

    /* renamed from: m, reason: collision with root package name */
    public Room f6638m;
    public LiveEvent n;
    public final LifecycleOwner o;
    public boolean p;
    public int q;
    public String r;
    public SeiAppData s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f6639t;
    public Integer u;
    public boolean v;
    public final HashMap<String, Boolean> w;
    public int x;
    public C21047417Hx y;
    public final C21056317Li z;

    @Override // X.InterfaceC909140Zen
    public final boolean Pd(int i, int i2) {
        return i == 19;
    }

    @Override // X.InterfaceC21050617Jd
    public final List<MediaMultiAnchorWindowV2> LJIIIZ() {
        return this.i;
    }

    @Override // X.InterfaceC21050617Jd
    public final int LJIILIIL() {
        return this.i.size();
    }

    @Override // X.InterfaceC21056217Lh
    public final int LJIIIIZZ() {
        if (this.v) {
            return C1621630sBy.LIZJ(this.f);
        }
        return C1621630sBy.LIZJ(this.g);
    }

    @Override // X.InterfaceC21050617Jd
    public final boolean LJIILL() {
        Activity activityLIZ = C1295704vQ.LIZ(this.a.getContext());
        if (activityLIZ == null || (activityLIZ.getWindow().getAttributes().flags & 1024) != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21050617Jd
    public final boolean isPortrait() {
        int i = this.q;
        if (i == -1) {
            if (!OrientationUtils.LJIIL()) {
                return true;
            }
            return false;
        }
        if (!OrientationUtils.LJIILIIL(i)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21054217Kn
    public final MediaMultiAnchorWindowV2 LJIILJJIL() {
        String ownerUserIdString;
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2;
        String idString;
        User user;
        Iterator<MediaMultiAnchorWindowV2> it = this.i.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        do {
            ownerUserIdString = null;
            if (!it.hasNext()) {
                return null;
            }
            MediaMultiAnchorWindowV2 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            mediaMultiAnchorWindowV2 = next;
            AnchorLinkUser anchorLinkUser = mediaMultiAnchorWindowV2.getAnchorLinkUser();
            if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            Room room = this.f6638m;
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            }
        } while (!Intrinsics.areEqual(idString, ownerUserIdString));
        return mediaMultiAnchorWindowV2;
    }

    @Override // X.InterfaceC21050617Jd
    public final C1355220lGH LJII() {
        if (!PadConfigUtils.LIZJ()) {
            return new C1355220lGH(0, null, null, null, false);
        }
        if (this.v) {
            return new C1355220lGH(C1621630sBy.LIZJ(this.f), Integer.valueOf(R.drawable.__res_0x7f0863ad), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(32)), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(112)), true);
        }
        return new C1355220lGH(C1621630sBy.LIZJ(this.g), Integer.valueOf(R.drawable.__res_0x7f0863ad), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(32)), Integer.valueOf(UtilityKotlinExtentionsKt.LJIIJ(112)), true);
    }

    public final void LJIJJ() {
        C672110QHu c672110QHuLIZIZ;
        InterfaceC21054417Kp interfaceC21054417Kp = this.j;
        if (interfaceC21054417Kp != null && (c672110QHuLIZIZ = interfaceC21054417Kp.LIZIZ(this)) != null) {
            Pair pair = new Pair(Integer.valueOf(c672110QHuLIZIZ.LJFF), this.c.get("data_pk_renderview_width", (String) 0));
            this.c.lambda$put$1("cmd_multi_state_change", c672110QHuLIZIZ);
            this.c.lambda$put$1("cmd_adjust_video_interact_stream_bottom", pair);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._1aq_res_0x7f0ab1de);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id._1ao_res_0x7f0ab1dc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
        }
    }

    public final void LJIJJLI() {
        C21047717Ia c21047717Ia;
        InterfaceC1162204Zt<Integer> cleanMode;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        MediaMultiEnterRoomTracer.LJIIIIZZ = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("windowManagerStart source=");
        sb.append(MediaMultiEnterRoomTracer.LIZ);
        ALogger.w("MediaLinkEnterRoomTracer", StringBuilderCache.release(sb));
        MediaMultiEnterRoomTracer.LJI = 0L;
        MediaMultiEnterRoomTracer.LJII = 0L;
        ALogger.e("ttlive_anchor_link_wm", "start");
        this.c.observe("cmd_gift_dialog_switch", this.B);
        this.c.observe("data_video_size_pair", this.B);
        boolean zIsPortrait = isPortrait();
        this.v = zIsPortrait;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LiveMode liveMode = (LiveMode) this.c.get("data_live_mode");
        if (liveMode == null) {
            liveMode = LiveMode.UNDEFINED;
        }
        C21047417Hx c21047417Hx = new C21047417Hx(context, liveMode, this.c);
        this.y = c21047417Hx;
        c21047417Hx.LIZIZ(zIsPortrait);
        C21047417Hx c21047417Hx2 = this.y;
        if (c21047417Hx2 != null) {
            c21047417Hx2.LJFF = this;
            c21047717Ia = c21047417Hx2.LJ;
        } else {
            c21047717Ia = null;
        }
        this.j = c21047717Ia;
        this.f6638m = (Room) this.c.get("data_room", (String) new Room());
        C17JI c17ji = this.d;
        if (c17ji != null) {
            c17ji.LJ(this);
        }
        this.l.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 391), 215)));
        this.c.observeForever("DATA_IS_HIDE_INTERACTION", this);
        Context context2 = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C307780BvB c307780BvB = new C307780BvB(context2);
        this.k = c307780BvB;
        c307780BvB.setState(this.A);
        Object obj = this.c.get("data_first_frame_sei", "");
        if (obj instanceof String) {
            String str = (String) obj;
            if (!TextUtils.isEmpty(str)) {
                MediaMultiEnterRoomTracer.LJIIJJI = true;
                LJIJI(this, str, false, true, 2);
            }
        }
        RoomContext roomContext = this.b;
        if (roomContext != null && (cleanMode = roomContext.getCleanMode()) != null && (observableOnValueChanged = cleanMode.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 392), 215))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.l);
        }
        MediaMultiEnterRoomTracer.LJIIIZ = System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("windowManagerDone source=");
        sb2.append(MediaMultiEnterRoomTracer.LIZ);
        ALogger.w("MediaLinkEnterRoomTracer", StringBuilderCache.release(sb2));
        MediaMultiEnterRoomTracer.LIZ();
    }

    @Override // X.C17I0
    public final void LJI(C21047717Ia c21047717Ia) {
        this.j = c21047717Ia;
        onSeiUpdated(this.s);
    }

    public final MediaMultiAnchorWindowV2 LJIJ(String str) {
        Iterator<MediaMultiAnchorWindowV2> it = this.i.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            MediaMultiAnchorWindowV2 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
            if (UserIdCompat.Companion.isValidUid("0") && Intrinsics.areEqual(mediaMultiAnchorWindowV2.getUid(), "0")) {
                return mediaMultiAnchorWindowV2;
            }
            if (TextUtils.equals(mediaMultiAnchorWindowV2.getInteractId(), str)) {
                return mediaMultiAnchorWindowV2;
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        Boolean bool;
        String idString;
        String ownerUserIdString;
        User user;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -2068819755 && key.equals("DATA_IS_HIDE_INTERACTION") && CleanScreenABUtils.enableOptimize(Boolean.FALSE) && (bool = (Boolean) kVData.getData()) != null) {
            boolean zBooleanValue = bool.booleanValue();
            Iterator<MediaMultiAnchorWindowV2> it = this.i.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                MediaMultiAnchorWindowV2 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
                AnchorLinkUser anchorLinkUser = mediaMultiAnchorWindowV2.getAnchorLinkUser();
                if (anchorLinkUser != null && (user = anchorLinkUser.mUser) != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                Room room = this.f6638m;
                if (room != null) {
                    ownerUserIdString = room.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                if (!Intrinsics.areEqual(idString, ownerUserIdString)) {
                    mediaMultiAnchorWindowV2.LIZIZ(zBooleanValue);
                }
            }
        }
    }

    public final void onEvent(LiveEvent liveEvent) {
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIILJJIL;
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIILJJIL2;
        if (liveEvent != null) {
            this.n = liveEvent;
            if (liveEvent.getAction() == 30) {
                if (!Lists.isEmpty(this.i) && (mediaMultiAnchorWindowV2LJIILJJIL2 = LJIILJJIL()) != null) {
                    mediaMultiAnchorWindowV2LJIILJJIL2.LJIILIIL(this.i.size(), false);
                }
                HashMap map = new HashMap();
                map.put("interact_function", "anchor_connect");
                map.put("anchor_status", "background");
                C2359291HGy.LIZLLL().sendLog("livesdk_anchor_suspend_reminder_show", map, C274780Aj3.class, Room.class);
                return;
            }
            if (liveEvent.getAction() != 31) {
                return;
            }
            if (!Lists.isEmpty(this.i) && (mediaMultiAnchorWindowV2LJIILJJIL = LJIILJJIL()) != null) {
                mediaMultiAnchorWindowV2LJIILJJIL.LJIILIIL(this.i.size(), true);
            }
            HashMap map2 = new HashMap();
            map2.put("interact_function", "anchor_connect");
            map2.put("anchor_status", "suspend");
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_suspend_reminder_show", map2, C274780Aj3.class, Room.class);
        }
    }

    @Override // X.InterfaceC909140Zen
    public final void onSeiUpdated(SeiAppData seiAppData) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        UILayout uILayout;
        String strLIZ;
        WindowLayoutType windowLayoutType;
        String strLIZJ;
        SeiRegion mSeiRegion;
        AnchorLinkUser anchorLinkUserLLILLL;
        String idString;
        String ownerUserIdString;
        C21043217Gh c21043217GhLIZ;
        boolean z;
        User user;
        String realNickName;
        User user2;
        List<AnchorLinkUser> onlineUserList;
        SeiAppData seiAppData2 = seiAppData;
        if (seiAppData2 != null) {
            List<SeiRegion> listLJFF = seiAppData2.LJFF();
            if (listLJFF != null) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(listLJFF, new Comparator() { // from class: X.17Fy
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        SeiRegion regionL = (SeiRegion) obj;
                        SeiRegion regionR = (SeiRegion) obj2;
                        Intrinsics.checkNotNullParameter(regionL, "regionL");
                        Intrinsics.checkNotNullParameter(regionR, "regionR");
                        if (regionL.getY() == regionR.getY()) {
                            if (regionL.getX() == regionR.getX()) {
                                return 0;
                            }
                            if (regionL.getX() >= regionR.getX()) {
                                return 1;
                            }
                        } else if (regionL.getY() >= regionR.getY()) {
                            return 1;
                        }
                        return -1;
                    }
                });
            }
        } else {
            seiAppData2 = null;
        }
        boolean zIsPortrait = isPortrait();
        this.v = zIsPortrait;
        C21047417Hx c21047417Hx = this.y;
        if (c21047417Hx != null) {
            c21047417Hx.LIZIZ(zIsPortrait);
        }
        InterfaceC21054417Kp interfaceC21054417Kp = this.j;
        this.p = true;
        this.s = seiAppData2;
        if (seiAppData2 != null) {
            MediaMultiEnterRoomTracer.LJI = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seiUpdateStart source=");
            sb.append(MediaMultiEnterRoomTracer.LIZ);
            ALogger.w("MediaLinkEnterRoomTracer", StringBuilderCache.release(sb));
            Iterator<Map.Entry<String, Boolean>> it = this.w.entrySet().iterator();
            while (it.hasNext()) {
                this.w.put(it.next().getKey(), Boolean.FALSE);
            }
            C17JR.a4.getClass();
            C17JR c17jrLIZ = C17JM.LIZ();
            if (c17jrLIZ != null) {
                c17jrLIZ.g3(seiAppData2);
            }
            if (seiAppData2.LJFF() != null) {
                int i = 0;
                for (SeiRegion seiRegion : seiAppData2.LJFF()) {
                    int i2 = i + 1;
                    if (this.w.containsKey(seiRegion.getInteractId())) {
                        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIJ = LJIJ(seiRegion.getInteractId());
                        if (mediaMultiAnchorWindowV2LJIJ != null) {
                            mSeiRegion = mediaMultiAnchorWindowV2LJIJ.getMSeiRegion();
                        } else {
                            mSeiRegion = null;
                        }
                        Intrinsics.checkNotNull(seiRegion);
                        if (mSeiRegion != null && mSeiRegion.getX() == seiRegion.getX() && mSeiRegion.getY() == seiRegion.getY() && mSeiRegion.getWidth() == seiRegion.getWidth() && mSeiRegion.getHeight() == seiRegion.getHeight()) {
                            if (mediaMultiAnchorWindowV2LJIJ != null) {
                                C17JI c17ji = this.d;
                                if (c17ji != null) {
                                    anchorLinkUserLLILLL = c17ji.LLILLL(seiRegion.getInteractId(), false);
                                } else {
                                    anchorLinkUserLLILLL = null;
                                }
                                C17JI c17ji2 = this.d;
                                if (c17ji2 != null && (onlineUserList = c17ji2.getOnlineUserList()) != null) {
                                    onlineUserList.size();
                                }
                                mediaMultiAnchorWindowV2LJIJ.LJIILJJIL(anchorLinkUserLLILLL);
                                if (!mediaMultiAnchorWindowV2LJIJ.p && seiRegion.isMuteAudio()) {
                                    Object[] objArr = new Object[1];
                                    AnchorLinkUser anchorLinkUser = mediaMultiAnchorWindowV2LJIJ.getAnchorLinkUser();
                                    if (anchorLinkUser != null && (user2 = anchorLinkUser.getUser()) != null) {
                                        realNickName = user2.getRealNickName();
                                    } else {
                                        realNickName = null;
                                    }
                                    objArr[0] = realNickName;
                                    ToastUtil.centerToast(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a5df, objArr));
                                }
                                mediaMultiAnchorWindowV2LJIJ.LJIIJJI(seiRegion.isMuteAudio());
                                AnchorLinkUser anchorLinkUser2 = mediaMultiAnchorWindowV2LJIJ.getAnchorLinkUser();
                                if (anchorLinkUser2 != null && (user = anchorLinkUser2.mUser) != null) {
                                    idString = user.getIdString();
                                } else {
                                    idString = null;
                                }
                                Room room = this.f6638m;
                                if (room != null) {
                                    ownerUserIdString = room.getOwnerUserIdString();
                                } else {
                                    ownerUserIdString = null;
                                }
                                if (!Intrinsics.areEqual(idString, ownerUserIdString) && ((c21043217GhLIZ = seiAppData2.LIZ()) == null || i != c21043217GhLIZ.LIZJ())) {
                                    if (seiRegion.getStatus() == 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    mediaMultiAnchorWindowV2LJIJ.LJIILIIL(seiAppData2.LJFF().size(), z);
                                }
                                mediaMultiAnchorWindowV2LJIJ.setMSeiRegion(seiRegion);
                                mediaMultiAnchorWindowV2LJIJ.setMPosition(Integer.valueOf(i));
                            }
                            this.w.put(seiRegion.getInteractId(), Boolean.TRUE);
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, mediaMultiAnchorWindowV2LJIJ);
                            TypeIntrinsics.asMutableCollection(this.i).remove(mediaMultiAnchorWindowV2LJIJ);
                            LJIIZILJ(seiRegion, seiAppData2, i);
                            if (mediaMultiAnchorWindowV2LJIJ != null) {
                                mediaMultiAnchorWindowV2LJIJ.setMSeiRegion(seiRegion);
                                mediaMultiAnchorWindowV2LJIJ.setMPosition(Integer.valueOf(i));
                            }
                            this.w.put(seiRegion.getInteractId(), Boolean.TRUE);
                        }
                    } else {
                        Intrinsics.checkNotNull(seiRegion);
                        LJIIZILJ(seiRegion, seiAppData2, i);
                    }
                    i = i2;
                }
            }
            String str = this.r;
            if (str != null && interfaceC21054417Kp != null) {
                interfaceC21054417Kp.LIZJ(this, str);
            }
            for (Map.Entry<String, Boolean> entry : this.w.entrySet()) {
                String key = entry.getKey();
                if (!entry.getValue().booleanValue()) {
                    MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIJ2 = LJIJ(key);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.a, mediaMultiAnchorWindowV2LJIJ2);
                    TypeIntrinsics.asMutableCollection(this.i).remove(mediaMultiAnchorWindowV2LJIJ2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("remove ");
                    if (mediaMultiAnchorWindowV2LJIJ2 != null) {
                        strLIZJ = mediaMultiAnchorWindowV2LJIJ2.LIZJ();
                    } else {
                        strLIZJ = null;
                    }
                    sb2.append(strLIZJ);
                    sb2.append(" not in windowsMap ");
                    sb2.append(this.w);
                    ALogger.w("ttlive_anchor_link_wm", StringBuilderCache.release(sb2));
                }
            }
            List<SeiRegion> listLJFF2 = seiAppData2.LJFF();
            if (listLJFF2 != null) {
                for (SeiRegion seiRegion2 : listLJFF2) {
                    MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIJ3 = LJIJ(seiRegion2.getInteractId());
                    if (mediaMultiAnchorWindowV2LJIJ3 != null) {
                        String interactId = seiRegion2.getInteractId();
                        C21043217Gh c21043217GhLIZ2 = seiAppData2.LIZ();
                        if (c21043217GhLIZ2 != null && c21043217GhLIZ2.LIZIZ() == 1) {
                            uILayout = UILayout.Enlarge;
                        } else {
                            uILayout = UILayout.Normal;
                        }
                        C21043217Gh c21043217GhLIZ3 = seiAppData2.LIZ();
                        if (c21043217GhLIZ3 == null || (strLIZ = c21043217GhLIZ3.LIZ()) == null) {
                            strLIZ = "";
                        }
                        if (interactId == null) {
                            if (uILayout == UILayout.Enlarge) {
                                windowLayoutType = WindowLayoutType.EnlargeSmall;
                            } else {
                                windowLayoutType = WindowLayoutType.Normal;
                            }
                        } else if (uILayout == UILayout.Enlarge) {
                            if (Intrinsics.areEqual(interactId, strLIZ)) {
                                windowLayoutType = WindowLayoutType.EnlargeBig;
                            } else {
                                windowLayoutType = WindowLayoutType.EnlargeSmall;
                            }
                        } else {
                            windowLayoutType = WindowLayoutType.Normal;
                        }
                        mediaMultiAnchorWindowV2LJIJ3.setWindowLayoutType(windowLayoutType);
                        mediaMultiAnchorWindowV2LJIJ3.setTotalWindowCount(this.i.size());
                    }
                }
            }
            MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext = this.e;
            if (mediaMultiAnchorLinkContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) mediaMultiAnchorLinkContext.f.LIZ(mediaMultiAnchorLinkContext, MediaMultiAnchorLinkContext.p[4])) != null && this.i.size() != ((Number) interfaceC1162304Zu.getValue()).intValue()) {
                interfaceC1162304Zu.setValue(Integer.valueOf(this.i.size()));
            }
            LJIJJ();
            onEvent(this.n);
            if (this.i.size() > 0 && MediaMultiEnterRoomTracer.LJII == 0) {
                MediaMultiEnterRoomTracer.LJII = System.currentTimeMillis();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("seiUpdateDone source=");
                sb3.append(MediaMultiEnterRoomTracer.LIZ);
                ALogger.w("MediaLinkEnterRoomTracer", StringBuilderCache.release(sb3));
                MediaMultiEnterRoomTracer.LIZ();
            }
        }
    }

    @Override // X.InterfaceC21054217Kn
    public final void LJIIL(UILayout uiLayout, String source) {
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        Intrinsics.checkNotNullParameter(source, "source");
    }

    @Override // X.C21051717Jo, X.C17JX
    public final void LIZJ(int i, List<? extends AnchorLinkUser> list) {
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Iterator<MediaMultiAnchorWindowV2> it = this.i.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (true) {
                    if (it.hasNext()) {
                        MediaMultiAnchorWindowV2 next = it.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
                        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                        if (TextUtils.equals(((AnchorLinkUser) copyOnWriteArrayList.get(i2)).getInteractId(), mediaMultiAnchorWindowV2.getInteractId())) {
                            AnchorLinkUser anchorLinkUser = (AnchorLinkUser) copyOnWriteArrayList.get(i2);
                            this.i.size();
                            mediaMultiAnchorWindowV2.LJIILJJIL(anchorLinkUser);
                            break;
                        }
                    }
                }
            }
        }
    }

    public final void LJIIZILJ(SeiRegion seiRegion, SeiAppData seiAppData, int i) {
        AnchorLinkUser anchorLinkUserLLILLL;
        AnchorLinkUser anchorLinkUserLLILLL2;
        String idString;
        User user;
        List<AnchorLinkUser> onlineUserList;
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String interactId = seiRegion.getInteractId();
        C17JI c17ji = this.d;
        String ownerUserIdString = null;
        if (c17ji != null) {
            anchorLinkUserLLILLL = c17ji.LLILLL(seiRegion.getInteractId(), false);
        } else {
            anchorLinkUserLLILLL = null;
        }
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = new MediaMultiAnchorWindowV2(context, this.c, interactId, (AnchorLinkUser) ModelXCastToKt.getFlexOriginInstance(anchorLinkUserLLILLL), this);
        C17JI c17ji2 = this.d;
        if (c17ji2 != null) {
            anchorLinkUserLLILLL2 = c17ji2.LLILLL(seiRegion.getInteractId(), false);
        } else {
            anchorLinkUserLLILLL2 = null;
        }
        C17JI c17ji3 = this.d;
        if (c17ji3 != null && (onlineUserList = c17ji3.getOnlineUserList()) != null) {
            onlineUserList.size();
        }
        mediaMultiAnchorWindowV2.LJIILJJIL(anchorLinkUserLLILLL2);
        mediaMultiAnchorWindowV2.LJIIJJI(seiRegion.isMuteAudio());
        AnchorLinkUser anchorLinkUser = mediaMultiAnchorWindowV2.getAnchorLinkUser();
        if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        Room room = this.f6638m;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        }
        if (!Intrinsics.areEqual(idString, ownerUserIdString)) {
            C21043217Gh c21043217GhLIZ = seiAppData.LIZ();
            boolean z = true;
            if (c21043217GhLIZ == null || i != c21043217GhLIZ.LIZJ()) {
                if (seiRegion.getStatus() != 0) {
                    z = false;
                }
                mediaMultiAnchorWindowV2.LJIILIIL(seiAppData.LJFF().size(), z);
            }
        }
        this.a.addView(mediaMultiAnchorWindowV2, 0);
        if (PadConfigUtils.LIZJ()) {
            boolean z2 = this.v;
            seiAppData.LJFF().size();
            mediaMultiAnchorWindowV2.q = z2;
            mediaMultiAnchorWindowV2.LJI();
        }
        this.i.add(mediaMultiAnchorWindowV2);
        mediaMultiAnchorWindowV2.setMSeiRegion(seiRegion);
        mediaMultiAnchorWindowV2.setMPosition(Integer.valueOf(i));
        this.w.put(seiRegion.getInteractId(), Boolean.TRUE);
    }

    @Override // X.InterfaceC21050617Jd
    public final void LJIILLIIL(C17JP layoutData, Integer num, Integer num2, Integer num3) {
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        C307780BvB c307780BvB = this.k;
        if (c307780BvB == null) {
            return;
        }
        c307780BvB.getView();
        if (c307780BvB.getParent() == null) {
            FrameLayout frameLayout = this.a;
            c307780BvB.getView();
            frameLayout.addView(c307780BvB);
        }
        c307780BvB.getView();
        C21049117Io.LIZIZ(c307780BvB, layoutData);
        new ALambdaS229S0300000_6(num, num2, num3, 16).invoke(this.A);
        C307780BvB c307780BvB2 = this.k;
        if (c307780BvB2 != null) {
            c307780BvB2.setState(this.A);
        }
    }

    public static void LJIJI(MediaMultiLinkAudienceWindowManager mediaMultiLinkAudienceWindowManager, String str, boolean z, boolean z2, int i) {
        Integer numValueOf;
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        mediaMultiLinkAudienceWindowManager.z.getClass();
        if (str != null && !TextUtils.isEmpty(str)) {
            try {
                JSONObject rawSeiJsonObject = LiveSeiUtil.INSTANCE.getRawSeiJsonObject(str);
                if (rawSeiJsonObject.has("info") && rawSeiJsonObject.has("source") && TextUtils.equals(rawSeiJsonObject.optString("source"), "zego")) {
                    Object obj = rawSeiJsonObject.get("info");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject");
                    rawSeiJsonObject = (JSONObject) obj;
                }
                if (rawSeiJsonObject.has("app_data")) {
                    String string = JSONObjectProtectorUtils.getString(rawSeiJsonObject, "app_data");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    JSONObject jSONObject = new JSONObject(new Regex("\\\\").replace(string, ""));
                    if (jSONObject.has(MicroConstants.Key.VERSION)) {
                        numValueOf = Integer.valueOf(jSONObject.optInt(MicroConstants.Key.VERSION));
                        if (numValueOf != null && numValueOf.intValue() == 19) {
                            mediaMultiLinkAudienceWindowManager.r = str;
                        }
                    }
                } else if (TextUtils.equals(rawSeiJsonObject.optString("source"), "TTLiveSDK_Android") || TextUtils.equals(rawSeiJsonObject.optString("source"), "TTLiveSDK_IOS") || TextUtils.equals(rawSeiJsonObject.optString("source"), "TTLiveSDK_Windows")) {
                    if (rawSeiJsonObject.has("stream_type") && JSONObjectProtectorUtils.getInt(rawSeiJsonObject, "stream_type") == 1) {
                        numValueOf = -1;
                    } else {
                        numValueOf = 0;
                    }
                    if (numValueOf != null) {
                        mediaMultiLinkAudienceWindowManager.r = str;
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.med2.ut.sei3", "gver6", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        mediaMultiLinkAudienceWindowManager.h.updateSei(str);
        if (!z2 && !z) {
            if (mediaMultiLinkAudienceWindowManager.p) {
                Single map = Single.just(str).map(new AFunctionS475S0100000_43((Function1) new ALambdaS57S1000000_6(str, 8), 51));
                final AFLambdaS358S0000000_6 aFLambdaS358S0000000_6 = AFLambdaS358S0000000_6.get$arr$(230);
                ((InterfaceC1419000mv9) map.filter(new Predicate(aFLambdaS358S0000000_6) { // from class: X.17Jz
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS358S0000000_6, "function");
                        this.a = aFLambdaS358S0000000_6;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj2) {
                        return ((Boolean) this.a.invoke(obj2)).booleanValue();
                    }
                }).LJFF(C1634230sWI.LJFF(mediaMultiLinkAudienceWindowManager.o))).LIZJ(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(mediaMultiLinkAudienceWindowManager, 390), 215), new AConsumerS130S0100000_43((Function1) AFLambdaS401S0000000_42.get$arr$(10), 215));
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSei: isInit:");
        sb.append(z);
        sb.append(" isFirstSei:");
        sb.append(z2);
        sb.append(' ');
        sb.append(str);
        ALogger.e("ttlive_anchor_link_wm", StringBuilderCache.release(sb));
        if (str == null || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null)) {
            return;
        }
        StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null);
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.17Li] */
    public MediaMultiLinkAudienceWindowManager(FrameLayout container, RoomContext roomContext, DataCenter dataCenter, C17JI c17ji, MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = container;
        this.b = roomContext;
        this.c = dataCenter;
        this.d = c17ji;
        this.e = mediaMultiAnchorLinkContext;
        this.f = 16.0f;
        this.g = 40.0f;
        this.h = new LiveSeiHelper(this);
        this.i = new ArrayList<>();
        this.l = new CompositeDisposable();
        this.o = lifecycleOwner;
        this.q = -1;
        this.v = true;
        this.w = new HashMap<>();
        System.currentTimeMillis();
        this.z = new Object() { // from class: X.17Li
        };
        this.A = new C307790BvC(false);
        this.B = new AObjectS180S0100000_43(this, (MediatorLiveData<Integer>) 30);
    }
}
