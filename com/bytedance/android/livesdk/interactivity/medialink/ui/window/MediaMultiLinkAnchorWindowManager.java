package com.bytedance.android.livesdk.interactivity.medialink.ui.window;

import X.C04YG;
import X.C1621630sBy;
import X.C17J2;
import X.C17JI;
import X.C17JM;
import X.C17JR;
import X.C20893716ii;
import X.C21044317Gs;
import X.C21050017Ix;
import X.C21051717Jo;
import X.C21056417Lj;
import X.C2359291HGy;
import X.C267270ASs;
import X.C274780Aj3;
import X.C280530AsK;
import X.C307780BvB;
import X.C307790BvC;
import X.InterfaceC1162204Zt;
import X.InterfaceC21044417Gt;
import X.InterfaceC21048517Ii;
import X.InterfaceC21052117Js;
import X.InterfaceC21054217Kn;
import X.InterfaceC21056217Lh;
import Y.AConsumerS128S0100000_41;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkMicIdInfo;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.interactivity.medialink.contract.MediaMultiAnchorLinkContext;
import com.bytedance.android.livesdk.interactivity.medialink.ui.MediaMultiAnchorWindowV2;
import com.bytedance.android.livesdk.interactivity.medialink.widget.mixer.WindowsPosition;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.message.model.AnchorUpdateLayoutContent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.mixer.VideoMixer;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class MediaMultiLinkAnchorWindowManager extends C21051717Jo implements Observer<KVData>, InterfaceC21052117Js, InterfaceC21054217Kn, InterfaceC21056217Lh {
    public final FrameLayout a;
    public final RoomContext b;
    public final DataCenter c;
    public final C17JI d;
    public final MediaMultiEnlargeWidget e;
    public final MediaMultiAnchorLinkContext f;
    public final String g;
    public final ArrayList<MediaMultiAnchorWindowV2> h;
    public final HashMap<String, ILayerControl.ILayer> i;
    public final int j;
    public final int k;
    public final double l;

    /* renamed from: m, reason: collision with root package name */
    public final double f6636m;
    public MediaMultiAnchorWindowV2 n;
    public ViewGroup o;
    public C307780BvB p;
    public final CompositeDisposable q;
    public Room r;
    public final LifecycleOwner s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, Boolean> f6637t;
    public final C21056417Lj u;
    public Disposable v;
    public int w;
    public final C307790BvC x;
    public Map<String, ? extends WindowsPosition> y;

    @Override // X.InterfaceC21052117Js
    public final Map<String, WindowsPosition> LJIIJJI() {
        return this.y;
    }

    @Override // X.InterfaceC21056217Lh
    public final int LJIIIIZZ() {
        return C1621630sBy.LIZJ(16.0f);
    }

    public static C21050017Ix LJIJI() {
        C21050017Ix c21050017IxJ8;
        C17JR.a4.getClass();
        C17JR c17jrLIZ = C17JM.LIZ();
        if (c17jrLIZ == null || (c21050017IxJ8 = c17jrLIZ.J8()) == null) {
            return new C17J2();
        }
        return c21050017IxJ8;
    }

    public final int LJIJJ() {
        return (int) (LJIJI().LIZ(RangesKt___RangesKt.coerceAtLeast(this.h.size(), 2)).LIZJ() * this.k);
    }

    @Override // X.InterfaceC21054217Kn
    public final MediaMultiAnchorWindowV2 LJIILJJIL() {
        String ownerUserIdString;
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2;
        String idStr;
        User user;
        Iterator<MediaMultiAnchorWindowV2> it = this.h.iterator();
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
                idStr = user.getIdStr();
            } else {
                idStr = null;
            }
            Room room = this.r;
            if (room != null) {
                ownerUserIdString = room.getOwnerUserIdString();
            }
        } while (!Intrinsics.areEqual(idStr, ownerUserIdString));
        return mediaMultiAnchorWindowV2;
    }

    public final List<String> LJJ() {
        ArrayList arrayList = new ArrayList();
        Iterator<MediaMultiAnchorWindowV2> it = this.h.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            MediaMultiAnchorWindowV2 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String interactId = next.getInteractId();
            if (interactId != null && !TextUtils.isEmpty(interactId)) {
                arrayList.add(interactId);
            }
        }
        return arrayList;
    }

    public final String LJIL() {
        List<AnchorLinkUser> onlineUserList;
        Object ownerUserIdString;
        String interactId;
        String idString;
        InterfaceC1162204Zt<Room> room;
        Room value;
        C17JI c17ji = this.d;
        if (c17ji != null && (onlineUserList = c17ji.getOnlineUserList()) != null) {
            Iterator<T> it = onlineUserList.iterator();
            while (true) {
                ownerUserIdString = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                User user = ((AnchorLinkUser) next).getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                C04YG c04yg = RoomContext.R9;
                DataCenter dataCenter = this.c;
                c04yg.getClass();
                RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                if (roomContextLIZ != null && (room = roomContextLIZ.getRoom()) != null && (value = room.getValue()) != null) {
                    ownerUserIdString = value.getOwnerUserIdString();
                }
                if (Intrinsics.areEqual(idString, ownerUserIdString)) {
                    ownerUserIdString = next;
                    break;
                }
            }
            AnchorLinkUser anchorLinkUser = (AnchorLinkUser) ownerUserIdString;
            if (anchorLinkUser != null && (interactId = anchorLinkUser.getInteractId()) != null) {
                return interactId;
            }
            return "";
        }
        return "";
    }

    public final void LJJIIJ() {
        InterfaceC1162204Zt<Integer> cleanMode;
        Observable<Integer> observableOnValueChanged;
        Disposable disposableSubscribe;
        ALogger.i("ttlive_media_anchor_link_wm", "start");
        this.r = (Room) this.c.get("data_room", (String) new Room());
        C17JI c17ji = this.d;
        if (c17ji != null) {
            c17ji.LJ(this);
        }
        this.q.add(RxBus.LIZJ().LIZIZ(LiveEvent.class).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS927S0100000_43(this, 387), 10)));
        this.c.observeForever("DATA_IS_HIDE_INTERACTION", this);
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.p = new C307780BvB(context);
        RoomContext roomContext = this.b;
        if (roomContext != null && (cleanMode = roomContext.getCleanMode()) != null && (observableOnValueChanged = cleanMode.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS927S0100000_43(this, 388), 10))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.q);
        }
    }

    public final void LJJIIJZLJL(Function1<? super C307790BvC, Unit> procedure) {
        Intrinsics.checkNotNullParameter(procedure, "procedure");
        procedure.invoke(this.x);
        C307780BvB c307780BvB = this.p;
        if (c307780BvB != null) {
            c307780BvB.setState(this.x);
        }
    }

    public final MediaMultiAnchorWindowV2 LJIJJLI(String str) {
        Iterator<MediaMultiAnchorWindowV2> it = this.h.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            MediaMultiAnchorWindowV2 next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
            if (C280530AsK.LIZIZ("0") && Intrinsics.areEqual(mediaMultiAnchorWindowV2.getUid(), "0")) {
                return mediaMultiAnchorWindowV2;
            }
            if (TextUtils.equals(mediaMultiAnchorWindowV2.getInteractId(), str)) {
                return mediaMultiAnchorWindowV2;
            }
        }
        return null;
    }

    @Override // X.InterfaceC21052117Js
    public final WindowsPosition LJIIJ(String interactId) {
        Map<String, ? extends WindowsPosition> map;
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        C17JI c17ji = this.d;
        if (c17ji != null && c17ji.LLIZLLLIL(interactId) != null) {
            MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIJJLI = LJIJJLI(interactId);
            if (mediaMultiAnchorWindowV2LJIJJLI == null) {
                return null;
            }
            String interactId2 = mediaMultiAnchorWindowV2LJIJJLI.getInteractId();
            if (!Intrinsics.areEqual(mediaMultiAnchorWindowV2LJIJJLI.getLinkMicId(), interactId) || interactId2 == null || interactId2.length() == 0 || (map = this.y) == null) {
                return null;
            }
            return map.get(interactId2);
        }
        Map<String, ? extends WindowsPosition> map2 = this.y;
        if (map2 == null) {
            return null;
        }
        return map2.get(interactId);
    }

    public final void LJJI(String str) throws Throwable {
        UILayout defaultUILayout;
        int size = ((ArrayList) LJJ()).size();
        if (size != this.w) {
            this.w = size;
            MediaMultiEnlargeWidget mediaMultiEnlargeWidget = this.e;
            if (mediaMultiEnlargeWidget != null) {
                AnchorUpdateLayoutContent.AnchorLayoutRange anchorLayoutRange = AnchorUpdateLayoutContent.AnchorLayoutRange.AnchorLayoutRangeMyRoom;
                AnchorUpdateLayoutContent.UpdateAnchorLayoutType updateAnchorLayoutType = AnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown;
                if (size >= 4) {
                    C17JM c17jm = C17JR.a4;
                    c17jm.getClass();
                    C17JR c17jrLIZ = C17JM.LIZ();
                    if (c17jrLIZ != null) {
                        defaultUILayout = c17jrLIZ.getDefaultUILayout();
                    } else {
                        defaultUILayout = null;
                    }
                    if (defaultUILayout == UILayout.Enlarge) {
                        mediaMultiEnlargeWidget.Jg(C267270ASs.LIZIZ(), "default enlarge", true, true, false);
                    } else {
                        mediaMultiEnlargeWidget.f = false;
                        mediaMultiEnlargeWidget.e = "";
                        mediaMultiEnlargeWidget.g = false;
                        c17jm.getClass();
                        C17JR c17jrLIZ2 = C17JM.LIZ();
                        if (c17jrLIZ2 != null) {
                            c17jrLIZ2.E3(UILayout.Normal, "default UILayout is normal", false);
                        }
                    }
                } else {
                    mediaMultiEnlargeWidget.f = false;
                    mediaMultiEnlargeWidget.e = "";
                    mediaMultiEnlargeWidget.g = false;
                    C17JR.a4.getClass();
                    C17JR c17jrLIZ3 = C17JM.LIZ();
                    if (c17jrLIZ3 != null) {
                        c17jrLIZ3.E3(UILayout.Normal, "windowCount < 4", false);
                    }
                }
            }
        }
        LJIIZILJ(str);
    }

    public final void LJJIII(String str) {
        String strLIZJ;
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIJJLI = LJIJJLI(str);
        boolean zRemove = TypeIntrinsics.asMutableCollection(this.h).remove(mediaMultiAnchorWindowV2LJIJJLI);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove window removed:");
        sb.append(zRemove);
        sb.append(' ');
        sb.append(str);
        sb.append(' ');
        if (mediaMultiAnchorWindowV2LJIJJLI != null) {
            strLIZJ = mediaMultiAnchorWindowV2LJIJJLI.LIZJ();
        } else {
            strLIZJ = null;
        }
        sb.append(strLIZJ);
        ALogger.i("ttlive_media_anchor_link_wm", StringBuilderCache.release(sb));
        ILayerControl.ILayer iLayer = this.i.get(str);
        if (iLayer != null) {
            VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
            videoMixerDescription.setVisibility(false);
            iLayer.updateDescription(videoMixerDescription);
            TypeIntrinsics.asMutableMap(this.i).remove(str);
        }
        LJJI("rtcUserLeave");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        String idStr;
        String ownerUserIdString;
        User user;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -2068819755 && key.equals("DATA_IS_HIDE_INTERACTION") && CleanScreenABUtils.enableOptimize(Boolean.TRUE)) {
            LJJIIJZLJL(AFLambdaS402S0000000_43.get$arr$(175));
            Boolean bool = (Boolean) kVData.getData();
            if (bool != null) {
                boolean zBooleanValue = bool.booleanValue();
                Iterator<MediaMultiAnchorWindowV2> it = this.h.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    MediaMultiAnchorWindowV2 next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
                    AnchorLinkUser anchorLinkUser = mediaMultiAnchorWindowV2.getAnchorLinkUser();
                    if (anchorLinkUser != null && (user = anchorLinkUser.getUser()) != null) {
                        idStr = user.getIdStr();
                    } else {
                        idStr = null;
                    }
                    Room room = this.r;
                    if (room != null) {
                        ownerUserIdString = room.getOwnerUserIdString();
                    } else {
                        ownerUserIdString = null;
                    }
                    if (!Intrinsics.areEqual(idStr, ownerUserIdString)) {
                        mediaMultiAnchorWindowV2.LIZIZ(zBooleanValue);
                    }
                }
            }
        }
    }

    public final void onEvent(LiveEvent liveEvent) {
        if (liveEvent != null) {
            if (liveEvent.getAction() == 30) {
                if (!Lists.isEmpty(this.h)) {
                    this.h.get(0).LJIILIIL(this.h.size(), false);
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
            if (!Lists.isEmpty(this.h)) {
                this.h.get(0).LJIILIIL(this.h.size(), true);
            }
            HashMap map2 = new HashMap();
            map2.put("interact_function", "anchor_connect");
            map2.put("anchor_status", "suspend");
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_suspend_reminder_show", map2, C274780Aj3.class, Room.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x03a4  */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.Map, java.util.Map<java.lang.String, ? extends com.bytedance.android.livesdk.interactivity.medialink.widget.mixer.WindowsPosition>] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(java.lang.String r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.medialink.ui.window.MediaMultiLinkAnchorWindowManager.LJIIZILJ(java.lang.String):void");
    }

    @Override // X.InterfaceC21054217Kn
    public final void LJIIL(UILayout uiLayout, String source) throws Throwable {
        Intrinsics.checkNotNullParameter(uiLayout, "uiLayout");
        Intrinsics.checkNotNullParameter(source, "source");
        LJIIZILJ(source);
    }

    @Override // X.C21051717Jo, X.C17JX
    public final void LIZJ(int i, List<AnchorLinkUser> list) throws Throwable {
        AnchorLinkMicIdInfo anchorLinkMicIdInfo;
        String str;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) list;
                AnchorLinkUser anchorLinkUser = (AnchorLinkUser) copyOnWriteArrayList.get(i2);
                AnchorLinkMicIdInfo anchorLinkMicIdInfo2 = anchorLinkUser.getAnchorLinkMicIdInfo();
                if (anchorLinkMicIdInfo2 != null) {
                    ArrayList<MediaMultiAnchorWindowV2> arrayList = this.h;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<MediaMultiAnchorWindowV2> it = arrayList.iterator();
                    while (it.hasNext()) {
                        MediaMultiAnchorWindowV2 next = it.next();
                        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2 = next;
                        if (Intrinsics.areEqual(anchorLinkMicIdInfo2.mainLinkMicId, mediaMultiAnchorWindowV2.getInteractId()) || Intrinsics.areEqual(anchorLinkMicIdInfo2.backupLinkMicId, mediaMultiAnchorWindowV2.getInteractId())) {
                            arrayList2.add(next);
                        }
                    }
                    if (arrayList2.size() > 1) {
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV22 = (MediaMultiAnchorWindowV2) it2.next();
                            if (!Intrinsics.areEqual(mediaMultiAnchorWindowV22.getInteractId(), anchorLinkMicIdInfo2.getInUseLinkMicId())) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("remove duplicate window ");
                                sb.append(mediaMultiAnchorWindowV22.LIZJ());
                                sb.append(" when onlineListChanged, ");
                                sb.append(anchorLinkMicIdInfo2);
                                ALogger.e("ttlive_media_anchor_link_wm", StringBuilderCache.release(sb));
                                this.h.remove(mediaMultiAnchorWindowV22);
                                ILayerControl.ILayer iLayer = this.i.get(mediaMultiAnchorWindowV22.getInteractId());
                                if (iLayer != null) {
                                    VideoMixer.VideoMixerDescription videoMixerDescription = new VideoMixer.VideoMixerDescription();
                                    videoMixerDescription.setVisibility(false);
                                    iLayer.updateDescription(videoMixerDescription);
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("removeDuplicateWindow_");
                                sb2.append(mediaMultiAnchorWindowV22.getInteractId());
                                LJJI(StringBuilderCache.release(sb2));
                            }
                        }
                    }
                }
                Iterator<MediaMultiAnchorWindowV2> it3 = this.h.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    MediaMultiAnchorWindowV2 next2 = it3.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV23 = next2;
                    if (!TextUtils.equals(anchorLinkUser.getInteractId(), mediaMultiAnchorWindowV23.getInteractId())) {
                        AnchorLinkMicIdInfo anchorLinkMicIdInfo3 = anchorLinkUser.getAnchorLinkMicIdInfo();
                        if (anchorLinkMicIdInfo3 != null) {
                            str = anchorLinkMicIdInfo3.backupLinkMicId;
                        } else {
                            str = null;
                        }
                        if (TextUtils.equals(str, mediaMultiAnchorWindowV23.getInteractId())) {
                        }
                    }
                    if (mediaMultiAnchorWindowV23.getAnchorLinkUser() == null && anchorLinkUser.getAnchorLinkMicIdInfo() != null && (anchorLinkMicIdInfo = anchorLinkUser.getAnchorLinkMicIdInfo()) != null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("ensureStreamStateWhenFirstSetLinkUser ");
                        sb3.append(mediaMultiAnchorWindowV23.LIZJ());
                        sb3.append(' ');
                        sb3.append(anchorLinkUser.toSimpleString());
                        sb3.append(' ');
                        sb3.append(anchorLinkMicIdInfo);
                        ALogger.e("ttlive_media_anchor_link_wm", StringBuilderCache.release(sb3));
                        InterfaceC21044417Gt.X3.getClass();
                        InterfaceC21044417Gt interfaceC21044417GtLIZ = C21044317Gs.LIZ();
                        if (interfaceC21044417GtLIZ != null) {
                            interfaceC21044417GtLIZ.M7();
                        }
                    }
                    AnchorLinkUser anchorLinkUser2 = (AnchorLinkUser) copyOnWriteArrayList.get(i2);
                    this.h.size();
                    mediaMultiAnchorWindowV23.LJIILJJIL(anchorLinkUser2);
                }
            }
        }
    }

    public final MediaMultiAnchorWindowV2 LJIJ(Context context, String str, AnchorLinkUser anchorLinkUser) {
        String interactId;
        AnchorLinkMicIdInfo anchorLinkMicIdInfo;
        if (anchorLinkUser != null && (anchorLinkMicIdInfo = anchorLinkUser.getAnchorLinkMicIdInfo()) != null && Intrinsics.areEqual(anchorLinkMicIdInfo.backupLinkMicId, str) && str != null) {
            interactId = anchorLinkUser.getInteractId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("backup window must use mainLinkMicId ");
            sb.append(str);
            sb.append(" -> ");
            sb.append(interactId);
            ALogger.e("ttlive_media_anchor_link_wm", StringBuilderCache.release(sb));
        } else {
            interactId = str;
        }
        return new MediaMultiAnchorWindowV2(context, this.c, interactId, (AnchorLinkUser) ModelXCastToKt.getFlexOriginInstance(anchorLinkUser), this);
    }

    public final void LJJIFFI(View view, String str, String reqSrc) {
        String simpleName;
        List<AnchorLinkUser> onlineUserList;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        AnchorLinkUser anchorLinkUserLLILLL = null;
        if (view != null) {
            simpleName = view.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        C17JI c17ji = this.d;
        if (c17ji != null) {
            anchorLinkUserLLILLL = c17ji.LLILLL(str, true);
        }
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIJ = LJIJ(context, str, anchorLinkUserLLILLL);
        C17JI c17ji2 = this.d;
        if (c17ji2 != null && (onlineUserList = c17ji2.getOnlineUserList()) != null) {
            onlineUserList.size();
        }
        mediaMultiAnchorWindowV2LJIJ.LJIILJJIL(anchorLinkUserLLILLL);
        if (view == null) {
            this.n = mediaMultiAnchorWindowV2LJIJ;
        }
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIJJLI = LJIJJLI(str);
        if (mediaMultiAnchorWindowV2LJIJJLI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserJoin");
            sb.append(simpleName);
            sb.append(' ');
            sb.append(reqSrc);
            sb.append(", remove ");
            sb.append(str);
            sb.append(' ');
            sb.append(mediaMultiAnchorWindowV2LJIJ.LIZJ());
            ALogger.e("ttlive_media_anchor_link_wm", StringBuilderCache.release(sb));
            this.h.remove(mediaMultiAnchorWindowV2LJIJJLI);
        }
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(mediaMultiAnchorWindowV2LJIJ, mediaMultiAnchorWindowV2LJIJ.a);
            ViewParent parent = view.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, -1));
            mediaMultiAnchorWindowV2LJIJ.a = view;
            mediaMultiAnchorWindowV2LJIJ.addView(view, 0);
        }
        this.h.add(mediaMultiAnchorWindowV2LJIJ);
        LJJI("onFirstFrame");
    }

    public final void LJJII(String str, ILayerControl.ILayer iLayer, String reqSrc) {
        AnchorLinkUser anchorLinkUserLLILLL;
        List<AnchorLinkUser> onlineUserList;
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        if (str != null) {
            this.i.put(str, iLayer);
        }
        C17JI c17ji = this.d;
        if (c17ji != null) {
            anchorLinkUserLLILLL = c17ji.LLILLL(str, true);
        } else {
            anchorLinkUserLLILLL = null;
        }
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIJ = LJIJ(context, str, anchorLinkUserLLILLL);
        C17JI c17ji2 = this.d;
        if (c17ji2 != null && (onlineUserList = c17ji2.getOnlineUserList()) != null) {
            onlineUserList.size();
        }
        mediaMultiAnchorWindowV2LJIJ.LJIILJJIL(anchorLinkUserLLILLL);
        MediaMultiAnchorLinkContext.o.getClass();
        String strLIZJ = C20893716ii.LIZJ();
        if (strLIZJ == null) {
            strLIZJ = LJIL();
        }
        if (TextUtils.equals(strLIZJ, str)) {
            this.n = mediaMultiAnchorWindowV2LJIJ;
        }
        MediaMultiAnchorWindowV2 mediaMultiAnchorWindowV2LJIJJLI = LJIJJLI(str);
        if (mediaMultiAnchorWindowV2LJIJJLI != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserJoinLayer ");
            sb.append(reqSrc);
            sb.append(", remove ");
            sb.append(str);
            sb.append(' ');
            sb.append(mediaMultiAnchorWindowV2LJIJ.LIZJ());
            ALogger.e("ttlive_media_anchor_link_wm", StringBuilderCache.release(sb));
            this.h.remove(mediaMultiAnchorWindowV2LJIJJLI);
        }
        this.h.add(mediaMultiAnchorWindowV2LJIJ);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onFirstLayer_");
        sb2.append(reqSrc);
        LJJI(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.17Lj] */
    public MediaMultiLinkAnchorWindowManager(FrameLayout container, RoomContext roomContext, DataCenter dataCenter, C17JI c17ji, InterfaceC21048517Ii interfaceC21048517Ii, MediaMultiEnlargeWidget mediaMultiEnlargeWidget, MediaMultiAnchorLinkContext mediaMultiAnchorLinkContext, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = container;
        this.b = roomContext;
        this.c = dataCenter;
        this.d = c17ji;
        this.e = mediaMultiEnlargeWidget;
        this.f = mediaMultiAnchorLinkContext;
        this.g = "https://lf3-webcastcdn-tos.douyinstatic.com/obj/live-android/dy_pk_rematch_loading.webp";
        this.h = new ArrayList<>();
        this.i = new HashMap<>();
        int iMin = Math.min(UIUtils.getScreenWidth(C1621630sBy.LJI()), UIUtils.getScreenHeight(C1621630sBy.LJI()));
        this.j = iMin;
        int i = (iMin * 16) / 9;
        this.k = i;
        this.l = iMin * 0.49583333333333335d;
        this.f6636m = i * 0.40286458333333336d;
        this.q = new CompositeDisposable();
        this.s = lifecycleOwner;
        this.f6637t = new HashMap<>();
        this.u = new Object() { // from class: X.17Lj
        };
        new C17J2();
        this.x = new C307790BvC(true);
    }
}
