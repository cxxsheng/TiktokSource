package com.bytedance.android.format.live.feedcard;

import X.AbstractC2278081DzP;
import X.C1637570sbg;
import X.C1681040tjn;
import X.C2202641B2l;
import X.C2202751B2w;
import X.C2271241DoN;
import X.C2277901Dz7;
import X.C2278361Dzr;
import X.C928390a9q;
import X.C945080aal;
import X.InterfaceC2202731B2u;
import X.InterfaceC2278141DzV;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.live.FormatLiveFragment;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.live.rips.video.FormatLiveVideoLogic;
import com.bytedance.android.format.live.room.task.PingFormatLiveTask;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.FormatLiveRoomType;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLiveSharedFeedCard extends AbstractC2278081DzP {
    public FormatLiveRoom E;
    public TextView G;
    public String H;

    /* renamed from: J, reason: collision with root package name */
    public FrameLayout f5356J;
    public View K;
    public FrameLayout L;
    public boolean M;
    public String D = "";
    public String F = "";
    public int I = FormatLiveRoom.PlayType.V2.getType();
    public final Lazy N = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(22));

    @Override // X.AbstractC2278081DzP
    public final int LJI() {
        return R.layout.__res_0x7f0d3b94;
    }

    @Override // X.AbstractC2278081DzP
    public final int LJIIIIZZ() {
        return this.I;
    }

    @Override // X.AbstractC2278081DzP
    public final String LJII() {
        String roomId;
        FormatLiveRoom formatLiveRoom = this.E;
        if (formatLiveRoom == null || (roomId = formatLiveRoom.getRoomId()) == null) {
            return "0";
        }
        return roomId;
    }

    @Override // X.AbstractC2278081DzP
    public final String LJIIIZ() {
        return String.valueOf(FormatLiveRoomType.SHARED.getValue());
    }

    public final FormatFeedRtcManager LJIJI() {
        return (FormatFeedRtcManager) this.N.getValue();
    }

    @Override // X.AbstractC2278081DzP, X.InterfaceC928400a9r
    public final void onDestroyView() {
        LJIIJJI();
        LJIJI().LIZ();
    }

    public final void LJIL() {
        View view;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.I == FormatLiveRoom.PlayType.V2.getType() && (view = this.K) != null) {
            int iLJIIIZ = ((int) UtilityKotlinExtentionsKt.LJIIIZ(80.0f)) + AbstractC2278081DzP.LJIIJ();
            View view2 = this.K;
            ViewGroup.LayoutParams layoutParams = null;
            if (view2 != null) {
                layoutParams = view2.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = iLJIIIZ;
            }
            view.setVisibility(0);
        }
    }

    public final void LJJ() {
        if (this.o > 0) {
            TextView textView = this.G;
            if (textView != null) {
                UtilityKotlinExtentionsKt.LJIL(textView);
            }
            TextView textView2 = this.G;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.o);
                sb.append("人在线");
                textView2.setText(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        TextView textView3 = this.G;
        if (textView3 == null) {
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(textView3);
    }

    @Override // X.InterfaceC928400a9r
    public final void onPause() {
        if (!this.M) {
            return;
        }
        this.M = false;
        HashMap<String, String> map = new HashMap<>();
        map.put("room_size", String.valueOf(this.o));
        LJIILJJIL("avatar_live_preview_duration", map);
        LJIJJ();
        FormatFeedRtcManager formatFeedRtcManagerLJIJI = LJIJI();
        formatFeedRtcManagerLJIJI.getClass();
        ALogger.i("FormatFeedRtcManager", "onPause");
        formatFeedRtcManagerLJIJI.LJIILJJIL = false;
        formatFeedRtcManagerLJIJI.LJFF("page pause", true);
    }

    @Override // X.InterfaceC928400a9r
    public final void onResume() {
        if (this.M || FormatLiveFragment.e) {
            return;
        }
        this.M = true;
        LJIL();
        FormatFeedRtcManager formatFeedRtcManagerLJIJI = LJIJI();
        formatFeedRtcManagerLJIJI.getClass();
        ALogger.i("FormatFeedRtcManager", "onResume");
        formatFeedRtcManagerLJIJI.LJIILJJIL = true;
        PingFormatLiveTask pingFormatLiveTask = formatFeedRtcManagerLJIJI.LJIIL;
        if (pingFormatLiveTask != null) {
            pingFormatLiveTask.LJIIIIZZ = false;
        }
        formatFeedRtcManagerLJIJI.LJ(false);
        LJIILLIIL();
    }

    @Override // X.InterfaceC928400a9r
    public final void onViewHolderUnSelected() {
        if (!this.M) {
            return;
        }
        this.M = false;
        HashMap<String, String> map = new HashMap<>();
        map.put("room_size", String.valueOf(this.o));
        LJIILJJIL("avatar_live_preview_duration", map);
        LJIJJ();
        FormatFeedRtcManager formatFeedRtcManagerLJIJI = LJIJI();
        formatFeedRtcManagerLJIJI.getClass();
        ALogger.i("FormatFeedRtcManager", "onPause");
        formatFeedRtcManagerLJIJI.LJIILJJIL = false;
        formatFeedRtcManagerLJIJI.LJFF("page pause", true);
    }

    @Override // X.AbstractC2278081DzP, X.InterfaceC928400a9r
    public final void unBind() {
        LJIIJJI();
        LJIJI().LIZ();
        C2278361Dzr.LJIIJ(this.F);
        this.r = false;
        this.E = null;
        this.H = null;
        this.D = "";
        this.F = "";
        EventBusWrapper.unregister(this);
    }

    public final void LJIJJ() {
        long jLJIIIIZZ = C2278361Dzr.LJIIIIZZ(this.F);
        long jLJFF = C2278361Dzr.LJFF(this.F);
        if (jLJFF > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - jLJFF;
            HashMap<String, String> map = new HashMap<>();
            map.put("room_size", String.valueOf(this.o));
            map.put("slice_item_id", String.valueOf(this.H));
            map.put("slice_index", String.valueOf(jLJIIIIZZ));
            map.put("duration", String.valueOf(jCurrentTimeMillis));
            LJIILJJIL("avatar_live_preview_slice_duration", map);
        }
    }

    @Override // X.InterfaceC928400a9r
    public final void LIZ(long j) {
        this.f4761t = j;
        if (this.M || FormatLiveFragment.e) {
            return;
        }
        this.M = true;
        LJIL();
        FormatFeedRtcManager formatFeedRtcManagerLJIJI = LJIJI();
        formatFeedRtcManagerLJIJI.getClass();
        ALogger.i("FormatFeedRtcManager", "onResume");
        formatFeedRtcManagerLJIJI.LJIILJJIL = true;
        PingFormatLiveTask pingFormatLiveTask = formatFeedRtcManagerLJIJI.LJIIL;
        if (pingFormatLiveTask != null) {
            pingFormatLiveTask.LJIIIIZZ = false;
        }
        formatFeedRtcManagerLJIJI.LJ(false);
        LJIILLIIL();
    }

    @Override // X.AbstractC2278081DzP
    public final void LIZLLL(final Function2<? super Boolean, ? super String, Unit> resultCallback) {
        String roomId;
        FormatLiveRoom.RtcInfo rtcInfo;
        String roomId2;
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
        Context context = this.c;
        if (context != null && iFormatOuterServiceLJIIIIZZ != null) {
            iFormatOuterServiceLJIIIIZZ.LJI();
            C2202641B2l c2202641B2l = C2202641B2l.LIZ;
            C2202751B2w c2202751B2w = new C2202751B2w(context, this.d, this.i, 0);
            Bundle bundle = new Bundle();
            LIZJ(bundle);
            FragmentBundleDataDelegateKt.put(bundle, "enter_live_method", "feed");
            FragmentBundleDataDelegateKt.put(bundle, "avatar_recmd_extra", this.l);
            FormatLiveRoom formatLiveRoom = this.E;
            String str = "";
            if (formatLiveRoom == null || (roomId = formatLiveRoom.getRoomId()) == null) {
                roomId = "";
            }
            FragmentBundleDataDelegateKt.put(bundle, "format_live_room_id", roomId);
            FormatLiveRoom formatLiveRoom2 = this.E;
            if (formatLiveRoom2 != null && (rtcInfo = formatLiveRoom2.getRtcInfo()) != null && (roomId2 = rtcInfo.getRoomId()) != null) {
                str = roomId2;
            }
            FragmentBundleDataDelegateKt.put(bundle, "format_live_rtc_room_id", str);
            FragmentBundleDataDelegateKt.put(bundle, "cache_key", this.F);
            FragmentBundleDataDelegateKt.put(bundle, "format_live_room_type", Integer.valueOf(FormatLiveRoomType.SHARED.getValue()));
            c2202751B2w.LJ = bundle;
            Bundle bundle2 = new Bundle();
            FragmentBundleDataDelegateKt.put(bundle2, "enter_from", "homepage_hot");
            FragmentBundleDataDelegateKt.put(bundle2, "enter_method", "live_cell");
            FragmentBundleDataDelegateKt.put(bundle2, "item_id", this.f);
            c2202751B2w.LJFF = bundle2;
            c2202641B2l.LIZIZ(c2202751B2w, new InterfaceC2202731B2u() { // from class: X.1DzQ
                @Override // X.InterfaceC2202731B2u
                public final void LIZ(String reason, boolean z) {
                    PingFormatLiveTask pingFormatLiveTask;
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    resultCallback.invoke(Boolean.valueOf(z), reason);
                    if (z && (pingFormatLiveTask = this.LJIJI().LJIIL) != null) {
                        pingFormatLiveTask.LJIIIIZZ = true;
                    }
                }
            });
        }
    }

    public final void LJIJJLI(FormatLiveRoom.SliceItemInfo sliceItemInfo) {
        String sliceName;
        Long lValueOf;
        Long lValueOf2;
        long startTime;
        String str;
        String sliceName2;
        String roomId;
        FormatLiveRoom.AvatarInfo avatarInfo;
        String str2 = "";
        if (sliceItemInfo == null || (sliceName = sliceItemInfo.getSliceName()) == null) {
            sliceName = "";
        }
        this.k = sliceName;
        InterfaceC2278141DzV interfaceC2278141DzV = this.s;
        if (interfaceC2278141DzV != null) {
            interfaceC2278141DzV.LIZIZ(sliceName);
        }
        String sliceName3 = null;
        if (sliceItemInfo != null) {
            lValueOf = Long.valueOf(sliceItemInfo.getSliceItemId());
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        this.p = strValueOf;
        long jLJIIIIZZ = C2278361Dzr.LJIIIIZZ(this.F);
        if (sliceItemInfo != null) {
            this.H = String.valueOf(sliceItemInfo.getSliceItemId());
            this.n = sliceItemInfo.getProductId();
        }
        long j = jLJIIIIZZ + 1;
        HashMap<String, String> map = new HashMap<>();
        map.put("room_size", String.valueOf(this.o));
        if (sliceItemInfo != null) {
            lValueOf2 = Long.valueOf(sliceItemInfo.getSliceItemId());
        } else {
            lValueOf2 = null;
        }
        map.put("slice_item_id", String.valueOf(lValueOf2));
        map.put("slice_index", String.valueOf(j));
        long avatarUid = 0;
        if (sliceItemInfo != null) {
            startTime = sliceItemInfo.getStartTime();
        } else {
            startTime = 0;
        }
        String str3 = "0";
        if (startTime <= 0) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("is_start", str);
        LJIILJJIL("avatar_live_preview_slice_show", map);
        C2278361Dzr.LIZJ(j, this.F);
        LJIJJ();
        C2278361Dzr.LIZLLL(System.currentTimeMillis(), this.F);
        FormatLiveRoom formatLiveRoom = this.E;
        if (formatLiveRoom != null && (avatarInfo = formatLiveRoom.getAvatarInfo()) != null) {
            avatarUid = avatarInfo.getAvatarUid();
        }
        long j2 = this.n;
        FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.API_REQUEST;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/window/product");
        String str4 = this.e;
        FormatLiveRoom formatLiveRoom2 = this.E;
        if (formatLiveRoom2 != null && (roomId = formatLiveRoom2.getRoomId()) != null) {
            str3 = roomId;
        }
        LJ(formatLiveMonitorData, linkedHashMap, str4, str3, 0, "");
        FormatApi formatApi = C2277901Dz7.LIZ;
        Observable observableLIZIZ = C2277901Dz7.LIZIZ(avatarUid, j2, this.f4760m);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableLIZIZ.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 12), 8), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 13), 8));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        CompositeDisposable compositeDisposable = this.y;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        if (sliceItemInfo != null) {
            sliceName3 = sliceItemInfo.getSliceName();
        }
        if (StringExtKt.isNotNullOrEmpty(sliceName3)) {
            if (sliceItemInfo != null && (sliceName2 = sliceItemInfo.getSliceName()) != null) {
                str2 = sliceName2;
            }
            this.k = str2;
            InterfaceC2278141DzV interfaceC2278141DzV2 = this.s;
            if (interfaceC2278141DzV2 != null) {
                interfaceC2278141DzV2.LIZIZ(str2);
            }
        }
    }

    @Override // X.AbstractC2278081DzP, X.InterfaceC928400a9r
    public final void LIZIZ(FrameLayout view, TextView onlineNumTv, HashMap params, C928390a9q callback, Integer num) {
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String roomId;
        Object parent;
        View view2;
        View viewFindViewWithTag;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(onlineNumTv, "onlineNumTv");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        super.LIZIZ(view, onlineNumTv, params, callback, num);
        View view3 = this.b;
        if (view3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.i86);
        } else {
            frameLayout = null;
        }
        this.f5356J = frameLayout;
        View view4 = this.b;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.y1e);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.K = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.G = onlineNumTv;
        C1681040tjn c1681040tjn = FormatLiveVideoLogic.Companion;
        Context context = this.c;
        FrameLayout frameLayout2 = this.f5356J;
        int i = this.w;
        int i2 = this.x;
        int iLJIIJ = AbstractC2278081DzP.LJIIJ();
        c1681040tjn.getClass();
        FrameLayout frameLayoutLIZ = C1681040tjn.LIZ(context, frameLayout2, i, i2, iLJIIJ);
        Intrinsics.checkNotNullParameter(frameLayoutLIZ, "<set-?>");
        this.L = frameLayoutLIZ;
        TransmitHandler transmitHandler = FormatUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("playId is ");
        sb.append(this.d);
        FormatUtil.LJIIZILJ(StringBuilderCache.release(sb));
        String str = (String) params.get("avatar_room_id");
        if (str == null) {
            str = "";
        }
        this.D = str;
        FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.API_REQUEST;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/avatar_live/enter");
        String str2 = this.e;
        FormatLiveRoom formatLiveRoom = this.E;
        if (formatLiveRoom == null || (roomId = formatLiveRoom.getRoomId()) == null) {
            roomId = "0";
        }
        LJ(formatLiveMonitorData, linkedHashMap, str2, roomId, 0, "");
        FormatApi formatApi = C2277901Dz7.LIZ;
        Observable observableLIZ = C2277901Dz7.LIZ(new C2271241DoN(this.d, "homepage_hot", "live_cell", this.D, this.f, this.h, FormatLiveRoomType.SHARED.getValue(), this.l, new HashMap()));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableLIZ.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 10), 8), new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 11), 8));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        CompositeDisposable compositeDisposable = this.y;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        View view5 = this.b;
        if (view5 != null) {
            parent = view5.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view2 = (View) parent) != null && (viewFindViewWithTag = view2.findViewWithTag("product_content_area")) != null) {
            viewFindViewWithTag.findViewWithTag("tv_product_exp_name");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewWithTag, null);
            viewFindViewWithTag.setVisibility(8);
        }
        EventBusWrapper.register(this);
    }
}
