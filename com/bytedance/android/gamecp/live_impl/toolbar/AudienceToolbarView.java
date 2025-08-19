package com.bytedance.android.gamecp.live_impl.toolbar;

import X.AnonymousClass1208;
import X.C0AED;
import X.C0PIR;
import X.C0QEQ;
import X.C0XNL;
import X.C1617160s4l;
import X.C1753206n1;
import X.C19552811Vb;
import X.C19605411gP;
import X.C19646911n6;
import X.C19647111n8;
import X.C19650211nd;
import X.C19650311ne;
import X.C19650411nf;
import X.C19650511ng;
import X.C19650611nh;
import X.C19692811uV;
import X.C19692911uW;
import X.C19693111uY;
import X.C19698511vQ;
import X.C19699211vX;
import X.C1EWE;
import X.C411560FyB;
import X.C646030PFm;
import X.InterfaceC1162204Zt;
import X.InterfaceC19606011gV;
import X.InterfaceC19653411o9;
import X.InterfaceC19692611uT;
import X.InterfaceC19702011vz;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.animation.AudienceToolbarAnimHelper;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.gamecp.live_impl.timer.GameCardShowTimer;
import com.bytedance.android.gamecp.live_impl.utils.ToolbarReasonTag;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.android.livesdkapi.room.handler.IBaseLiveRoomFunctionHandler;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class AudienceToolbarView extends FrameLayout implements InterfaceC19702011vz {
    public final Context a;
    public final String b;
    public final ILiveRoomControllerProvider.ProviderSource c;
    public final String d;
    public Room e;
    public View f;
    public final View g;
    public boolean h;
    public final CompositeDisposable i;
    public long j;
    public C19699211vX k;
    public HSImageView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5525m;
    public InterfaceC19653411o9 n;
    public IBaseLiveRoomFunctionHandler o;
    public boolean p;
    public long q;
    public final CardAnimationControllerPreView r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public ITrackService f5526t;
    public AudienceToolbarAnimHelper u;
    public C19698511vQ v;
    public boolean w;
    public JSONObject x;
    public Disposable y;

    public final boolean getHasSHow() {
        return this.w;
    }

    public final String getRoomId() {
        return this.d;
    }

    public final ILiveRoomControllerProvider.ProviderSource getSource() {
        return this.c;
    }

    public final AudienceToolbarAnimHelper getToolbarAnimHelper() {
        return this.u;
    }

    public final String getUniqueKey() {
        return this.b;
    }

    @Override // X.InterfaceC19702011vz
    public final void onHide() {
        LJ();
    }

    public final void LJFF() {
        Bundle bundle = new Bundle();
        bundle.putString("componentType", new EnterKey.PreviewToolbar() { // from class: X.0s4m
        }.getName());
        IBaseLiveRoomFunctionHandler iBaseLiveRoomFunctionHandler = this.o;
        if (iBaseLiveRoomFunctionHandler != null) {
            iBaseLiveRoomFunctionHandler.enterRoom(C1617160s4l.LIZIZ.getName(), bundle, "promote_icon", null, null);
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("module_name", "game_promote"));
        IBaseLiveRoomFunctionHandler iBaseLiveRoomFunctionHandler2 = this.o;
        if (iBaseLiveRoomFunctionHandler2 != null) {
            iBaseLiveRoomFunctionHandler2.sendLogger("livesdk_preview_guide_click", mapMutableMapOf);
        }
    }

    public final void LJ() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        C19699211vX c19699211vX = this.k;
        if (c19699211vX != null && (interfaceC1162204ZtDl1 = c19699211vX.dl1()) != null) {
            interfaceC1162204ZtDl1.setValue(Boolean.FALSE);
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            iGameCPService.q(false);
        }
        IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService2 != null) {
            iGameCPService2.u();
        }
        if (this.j != -1) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.j;
            if (jCurrentTimeMillis > 1000) {
                Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis / 1000)), TuplesKt.to("enter_from", "live"));
                C19605411gP.LIZIZ(mapMutableMapOf);
                Map<? extends String, ? extends String> mapLIZIZ = C19552811Vb.LIZIZ("PageSourceLog");
                if (mapLIZIZ != null) {
                    mapMutableMapOf.putAll(mapLIZIZ);
                }
                HostProxy.getHostService().getLogService().logV3("livesdk_game_promote_user_promote_icon_duration", mapMutableMapOf);
            }
            this.j = -1L;
        }
    }

    public final void LIZ() {
        Object objCreateFailure;
        String string;
        boolean z;
        InterfaceC1162204Zt<Bundle> interfaceC1162204ZtCl1;
        String ownerUserId;
        String string2;
        InterfaceC1162204Zt<Bundle> interfaceC1162204ZtCl12;
        Bundle value;
        try {
            C19699211vX c19699211vX = this.k;
            if (c19699211vX != null && (interfaceC1162204ZtCl12 = c19699211vX.cl1()) != null && (value = interfaceC1162204ZtCl12.getValue()) != null) {
                string = value.getString("data", "");
            } else {
                string = null;
            }
            if (string != null && string.length() != 0) {
                z = false;
            } else {
                z = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.liv8.to.aud12", "ext2enro", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dataContext is ");
            sb.append(this.k);
            C1EWE.LIZIZ(4, "game-promote", StringBuilderCache.release(sb));
            return;
        }
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.d;
        String str2 = this.b;
        String strName = this.c.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ != null && roomContextLIZIZ.z) {
            return;
        }
        C1EWE.LIZIZ(4, "game-promote", "外流卡片自动打开详情页");
        View view = this.f;
        if (view != null) {
            C19647111n8.LJ(view, this.f5526t, false, this.d, this.b, this.c);
        }
        JSONObject jSONObject = new JSONObject(string);
        if (jSONObject.opt("platform_info") == null) {
            return;
        }
        String strOptString = jSONObject.optString("game_detail_extra", "{}");
        if (!C19646911n6.LIZIZ(C19646911n6.LIZ, this.a, true, this.d, this.b, this.c.name(), false, strOptString, 32)) {
            String strOptString2 = jSONObject.optString("unified_game_id", null);
            if (strOptString2 == null) {
                strOptString2 = jSONObject.optString("unifiedGameID");
            }
            int iOptInt = jSONObject.optInt("stage", 0);
            Bundle bundle = new Bundle();
            bundle.putString("game_id", strOptString2);
            bundle.putString("enter_from", "promote_icon");
            bundle.putString("start_page", "promote_icon");
            Room room = this.e;
            if (room == null || (ownerUserId = room.getOwnerUserId()) == null) {
                ownerUserId = "";
            }
            bundle.putString("promoter_id", ownerUserId);
            Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
            if (roomLIZJ == null || (string2 = Long.valueOf(roomLIZJ.getId()).toString()) == null) {
                string2 = "";
            }
            bundle.putString("room_id", string2);
            bundle.putString(MiPushMessage.KEY_EXTRA, strOptString);
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("previous_page", "live_detail"), TuplesKt.to("previous_module", CollectionsKt__CollectionsJVMKt.listOf("promote_icon")), TuplesKt.to("previous_module_attr", ""));
            Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type java.io.Serializable");
            bundle.putSerializable("track_previous_route", (Serializable) mapMutableMapOf);
            C19646911n6.LJFF(this.a, iOptInt, bundle);
        }
        String str3 = this.d;
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ(str3, "", "DEFAULT");
        if (roomContextLIZIZ2 != null) {
            roomContextLIZIZ2.z = true;
        }
        C19699211vX c19699211vX2 = this.k;
        if (c19699211vX2 != null && (interfaceC1162204ZtCl1 = c19699211vX2.cl1()) != null) {
            interfaceC1162204ZtCl1.setValue(new Bundle());
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1EWE.LIZIZ(6, "game-promote", String.valueOf(thM1869exceptionOrNullimpl.getMessage()));
        }
    }

    @Override // X.InterfaceC19702011vz
    public final void onUnload() {
        ITrackService iTrackService;
        InterfaceC19692611uT interfaceC19692611uTL;
        String idStr;
        Disposable disposable = this.y;
        if (disposable != null) {
            disposable.dispose();
        }
        this.y = null;
        CardAnimationControllerPreView.LJI(this.r, "icon_hide", null, null, null, 30);
        C19698511vQ c19698511vQ = this.v;
        if (c19698511vQ != null) {
            c19698511vQ.LJIIIIZZ = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("退出直播间-");
            Room room = c19698511vQ.LIZ;
            if (room != null) {
                idStr = room.getIdStr();
            } else {
                idStr = null;
            }
            sb.append(idStr);
            sb.append(" exit=");
            sb.append(c19698511vQ.LJIIIIZZ);
            sb.append(',');
            sb.append(c19698511vQ.LJ);
            sb.append('-');
            sb.append(c19698511vQ.LJFF);
            Logger.i("game-promote", StringBuilderCache.release(sb));
            c19698511vQ.LJIIJ.clear();
        }
        LIZIZ(false);
        this.f5525m = false;
        this.r.LJIILJJIL();
        AudienceToolbarAnimHelper audienceToolbarAnimHelper = this.u;
        if (audienceToolbarAnimHelper != null) {
            ImageView imageView = audienceToolbarAnimHelper.LJ;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvStatic");
                imageView = null;
            }
            imageView.clearAnimation();
            HSImageView hSImageView = audienceToolbarAnimHelper.LJFF;
            if (hSImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSdvGamepadAnimation");
                hSImageView = null;
            }
            hSImageView.clearAnimation();
            HSImageView hSImageView2 = audienceToolbarAnimHelper.LJFF;
            if (hSImageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSdvGamepadAnimation");
                hSImageView2 = null;
            }
            hSImageView2.setController(null);
            HSImageView hSImageView3 = audienceToolbarAnimHelper.LJI;
            if (hSImageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSdvSmallCardAnimation");
                hSImageView3 = null;
            }
            hSImageView3.clearAnimation();
            HSImageView hSImageView4 = audienceToolbarAnimHelper.LJI;
            if (hSImageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSdvSmallCardAnimation");
                hSImageView4 = null;
            }
            hSImageView4.setController(null);
            HSImageView hSImageView5 = audienceToolbarAnimHelper.LJII;
            if (hSImageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvIcon");
                hSImageView5 = null;
            }
            hSImageView5.clearAnimation();
            HSImageView hSImageView6 = audienceToolbarAnimHelper.LJII;
            if (hSImageView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvIcon");
                hSImageView6 = null;
            }
            hSImageView6.setController(null);
            audienceToolbarAnimHelper.LJIIJJI.clear();
            Disposable disposable2 = audienceToolbarAnimHelper.LJIIJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            audienceToolbarAnimHelper.LJIIJ = null;
            HSImageView hSImageView7 = audienceToolbarAnimHelper.LJII;
            if (hSImageView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvIcon");
                hSImageView7 = null;
            }
            hSImageView7.setVisibility(8);
            ImageView imageView2 = audienceToolbarAnimHelper.LJ;
            if (imageView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvStatic");
                imageView2 = null;
            }
            imageView2.setAlpha(1.0f);
            ImageView imageView3 = audienceToolbarAnimHelper.LJ;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvStatic");
                imageView3 = null;
            }
            imageView3.setVisibility(0);
        }
        GameCardShowTimer gameCardShowTimer = this.r.LJI;
        gameCardShowTimer.getClass();
        gameCardShowTimer.LJI();
        this.i.clear();
        InterfaceC19653411o9 interfaceC19653411o9 = this.n;
        if (interfaceC19653411o9 != null) {
            interfaceC19653411o9.LIZ();
        }
        this.n = null;
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (interfaceC19692611uTL = iGameCPService.L()) != null) {
            interfaceC19692611uTL.LJJIJIIJI();
        }
        LJIIIZ(false);
        View view = this.f;
        if (view != null && (iTrackService = this.f5526t) != null) {
            iTrackService.LJLLI(view);
        }
        HostProxy.getHostService().getLiveService().setPromoteInstanceId("");
    }

    private final long getIconLoadingDuration() {
        String str;
        long j;
        long jElapsedRealtime;
        boolean z;
        String str2;
        Object obj;
        Object obj2;
        boolean z2;
        Object obj3;
        Long l;
        Long l2;
        C19650511ng c19650511ng = RoomContext.g1;
        String str3 = this.d;
        String str4 = this.b;
        String strName = this.c.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str3, str4, strName);
        Long l3 = null;
        if (roomContextLIZIZ != null) {
            str = roomContextLIZIZ.C;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "live")) {
            roomContextLIZIZ.getClass();
        } else {
            HostProxy.getHostService().getLiveService().getStartRoomTime();
        }
        if (roomContextLIZIZ != null && roomContextLIZIZ.D) {
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ("", "", "DEFAULT");
            long j2 = 0;
            if (roomContextLIZIZ2 != null) {
                Long lValueOf = Long.valueOf(roomContextLIZIZ2.w);
                if (lValueOf.longValue() == 0) {
                    lValueOf.longValue();
                    c19650511ng.getClass();
                    RoomContext roomContextLIZIZ3 = C19650511ng.LIZIZ("", "", "DEFAULT");
                    if (roomContextLIZIZ3 != null) {
                        roomContextLIZIZ3.w = HostProxy.getHostService().getLiveService().getTimeStamp("enter_room", "start") + (SystemClock.elapsedRealtime() - SystemClock.uptimeMillis());
                    }
                }
            }
            C0QEQ c0qeqLIZ = C19650611nh.LIZ(this.d, this.b, this.c.name());
            if (new SettingKey<Boolean>() { // from class: X.04tC
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue() && c0qeqLIZ != null && (l = c0qeqLIZ.c) != null && l.longValue() > 0) {
                if (c0qeqLIZ != null && (l2 = c0qeqLIZ.c) != null) {
                    jElapsedRealtime = l2.longValue();
                } else {
                    jElapsedRealtime = 0;
                    if (c0qeqLIZ != null) {
                    }
                    z = true;
                }
                c0qeqLIZ.c = 0L;
                z = true;
            } else {
                c19650511ng.getClass();
                RoomContext roomContextLIZIZ4 = C19650511ng.LIZIZ("", "", "DEFAULT");
                if (roomContextLIZIZ4 != null) {
                    j = roomContextLIZIZ4.w;
                } else {
                    j = 0;
                }
                jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("real duration: ");
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (c0qeqLIZ != null) {
                j2 = c0qeqLIZ.b;
            }
            sb.append(jElapsedRealtime2 - j2);
            sb.append(" preload duration: ");
            if (c0qeqLIZ != null) {
                l3 = c0qeqLIZ.c;
            }
            sb.append(l3);
            StringBuilderCache.release(sb);
            boolean zAreEqual = Intrinsics.areEqual(roomContextLIZIZ.C, "live");
            Boolean boolValueOf = Boolean.valueOf(roomContextLIZIZ.B);
            C0AED c0aedLJII = C19650211nd.LJII(this.d, this.b, this.c.name());
            if (c0aedLJII == null || (str2 = c0aedLJII.c) == null) {
                str2 = "";
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("AudienceToolBarView reportIconShow gameId=");
            sb2.append(str2);
            sb2.append(", isFromIm=");
            sb2.append(zAreEqual);
            C1EWE.LIZIZ(4, "game-promote", StringBuilderCache.release(sb2));
            String str5 = "0";
            if (zAreEqual) {
                ILiveRoomControllerProvider.ProviderSource providerSource = this.c;
                Pair[] pairArr = new Pair[5];
                pairArr[0] = TuplesKt.to("is_from_im", ProfileManager.VERSION);
                pairArr[1] = TuplesKt.to("duration_from_im_receive", String.valueOf(jElapsedRealtime));
                if (providerSource == null || !C19650311ne.LIZIZ(providerSource)) {
                    obj3 = "0";
                } else {
                    obj3 = ProfileManager.VERSION;
                }
                pairArr[2] = TuplesKt.to("is_livecell_report", obj3);
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    str5 = ProfileManager.VERSION;
                }
                pairArr[3] = TuplesKt.to("screen_orientation_change", str5);
                pairArr[4] = TuplesKt.to("status", ProfileManager.VERSION);
                C0PIR.LIZ("dygame_tech_promote_icon_show", str2, MapsKt__MapsKt.hashMapOf(pairArr));
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis() - this.q;
                ILiveRoomControllerProvider.ProviderSource providerSource2 = this.c;
                Pair[] pairArr2 = new Pair[7];
                pairArr2[0] = TuplesKt.to("is_from_im", "0");
                pairArr2[1] = TuplesKt.to("duration_from_enter", String.valueOf(jElapsedRealtime));
                if (providerSource2 == null || !C19650311ne.LIZIZ(providerSource2)) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr2[2] = TuplesKt.to("is_livecell_report", obj);
                pairArr2[3] = TuplesKt.to("duration_from_create", String.valueOf(jCurrentTimeMillis));
                if (!z) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                pairArr2[4] = TuplesKt.to("is_from_preload", obj2);
                if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                    str5 = ProfileManager.VERSION;
                }
                pairArr2[5] = TuplesKt.to("screen_orientation_change", str5);
                pairArr2[6] = TuplesKt.to("status", ProfileManager.VERSION);
                C0PIR.LIZ("dygame_tech_promote_icon_show", str2, MapsKt__MapsKt.hashMapOf(pairArr2));
            }
            this.w = true;
            RoomContext roomContextLIZIZ5 = C19650511ng.LIZIZ(this.d, this.b, this.c.name());
            if (roomContextLIZIZ5 != null) {
                roomContextLIZIZ5.L = true;
            }
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV != null) {
                z2 = false;
                interfaceC19606011gV.reportJsbInvokeEvent(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("status", "show")));
            } else {
                z2 = false;
            }
            roomContextLIZIZ.D = z2;
            return jElapsedRealtime;
        }
        return -1L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(72:0|2|(1:4)|5|(1:7)(1:49)|8|(1:10)|11|(4:14|(1:16)|17|(1:19))|20|(1:22)|23|(1:25)|26|(1:28)|29|(1:31)(1:48)|32|(1:46)(53:36|(0)(1:40)|41|(4:358|50|57|(1:59))|60|(1:62)|63|(1:67)|68|(1:70)|71|(1:73)|74|(1:76)|77|(2:81|(2:83|(2:158|(1:160))(4:89|(1:155)(1:93)|94|(4:100|(1:102)|103|(1:105))(2:152|(1:154))))(2:161|(1:163)(2:164|(1:168))))|106|(2:108|(5:137|(1:139)|140|(1:148)(1:146)|147)(2:112|(1:114)))(2:149|(1:151))|(1:136)(1:118)|119|(2:121|(4:127|(2:128|(2:130|(1:367)(1:368))(2:366|135))|132|(4:364|171|(1:177)(1:175)|176)))(2:178|(1:182))|185|(1:253)(1:189)|190|(1:192)|193|(1:197)|198|(1:200)(1:252)|201|(1:203)(1:251)|204|(1:206)|207|(1:211)|212|(1:216)|217|(1:223)|224|(4:226|(1:236)|237|(1:249))|250|362|254|(2:290|308)(9:258|259|(4:261|(1:271)(1:265)|266|(1:272))(2:273|(5:284|285|(3:287|(1:289)|369)|291|(3:293|(9:295|(1:297)(1:312)|298|(1:300)(1:311)|301|(1:303)(1:310)|304|(1:306)(1:309)|307)(0)|308)))|279|(0)(1:283)|285|(0)|291|(0))|315|(2:319|(1:321))|360|322|323|(1:352)(1:(2:343|(4:345|(1:347)(1:351)|348|(1:350))))|353|354)|47|41|(5:43|358|50|57|(0))|60|(0)|63|(2:65|67)(1:169)|68|(0)|71|(0)|74|(0)|77|(3:79|81|(0)(0))|106|(0)(0)|(2:116|136)(0)|119|(0)(0)|185|(2:187|253)(0)|190|(0)|193|(2:195|197)|198|(0)(0)|201|(0)(0)|204|(0)|207|(2:209|211)|212|(2:214|216)|217|(3:219|221|223)|224|(0)|250|362|254|(3:256|290|308)(0)|315|(3:317|319|(0))|360|322|323|(0)(0)|353|354|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:313:0x06e9, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x06ea, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, "c.b.a.g.liv8.to.aud12", "trarel3gamins2sta", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r7));
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0494  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x04ea  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0565  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x05f5 A[Catch: all -> 0x06e9, TryCatch #2 {all -> 0x06e9, blocks: (B:254:0x056e, B:256:0x057e, B:258:0x0582, B:261:0x058e, B:263:0x0598, B:265:0x05a8, B:266:0x05ac, B:268:0x05b0, B:279:0x05d3, B:281:0x05d9, B:285:0x05e3, B:287:0x05f5, B:289:0x05fc, B:291:0x0610, B:293:0x0616, B:295:0x0620, B:297:0x062c, B:298:0x062e, B:300:0x0673, B:301:0x0677, B:303:0x0688, B:304:0x068c, B:306:0x069d, B:307:0x06a1, B:308:0x06db, B:312:0x06e5, B:273:0x05b9, B:275:0x05c7, B:277:0x05cd), top: B:362:0x056e }] */
    /* JADX WARN: Removed duplicated region for block: B:290:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0616 A[Catch: all -> 0x06e9, TryCatch #2 {all -> 0x06e9, blocks: (B:254:0x056e, B:256:0x057e, B:258:0x0582, B:261:0x058e, B:263:0x0598, B:265:0x05a8, B:266:0x05ac, B:268:0x05b0, B:279:0x05d3, B:281:0x05d9, B:285:0x05e3, B:287:0x05f5, B:289:0x05fc, B:291:0x0610, B:293:0x0616, B:295:0x0620, B:297:0x062c, B:298:0x062e, B:300:0x0673, B:301:0x0677, B:303:0x0688, B:304:0x068c, B:306:0x069d, B:307:0x06a1, B:308:0x06db, B:312:0x06e5, B:273:0x05b9, B:275:0x05c7, B:277:0x05cd), top: B:362:0x056e }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x0738  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x079c A[Catch: all -> 0x07a7, TryCatch #1 {all -> 0x07a7, blocks: (B:322:0x0721, B:327:0x073a, B:329:0x073e, B:331:0x0744, B:333:0x074a, B:335:0x0750, B:337:0x0757, B:339:0x075d, B:341:0x0765, B:343:0x076b, B:345:0x0784, B:347:0x0788, B:348:0x078a, B:350:0x0794, B:353:0x07a1, B:352:0x079c), top: B:360:0x0721 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x028a  */
    @Override // X.InterfaceC19702011vz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad() throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1973
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView.onLoad():void");
    }

    public final void setHasSHow(boolean z) {
        this.w = z;
    }

    public final void setToolbarAnimHelper(AudienceToolbarAnimHelper audienceToolbarAnimHelper) {
        this.u = audienceToolbarAnimHelper;
    }

    @Override // X.InterfaceC19702011vz
    public final void onMessage(IMessage iMessage) throws JSONException {
        C19698511vQ c19698511vQ = this.v;
        if (c19698511vQ != null) {
            c19698511vQ.LIZ(iMessage);
        }
    }

    public static void LJIIIZ(boolean z) {
        InterfaceC19692611uT interfaceC19692611uTL;
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null && (interfaceC19692611uTL = iGameCPService.L()) != null) {
            if (z) {
                interfaceC19692611uTL.LLFII();
            } else {
                interfaceC19692611uTL.LJLJJL();
            }
        }
    }

    public final void LIZIZ(boolean z) {
        if (!HostProxy.getHostService().getLiveService().hideToolbar(z)) {
            return;
        }
        LJ();
    }

    @Override // X.InterfaceC19702011vz
    public final void onClick(View v) throws JSONException {
        Intrinsics.checkNotNullParameter(v, "v");
        ILiveRoomControllerProvider.ProviderSource providerSource = this.c;
        if (providerSource == ILiveRoomControllerProvider.ProviderSource.PREVIEW) {
            if (this.o == null) {
                this.p = true;
                return;
            } else {
                LJFF();
                LJI(v);
                return;
            }
        }
        C19646911n6.LIZ.LIZ(this.a, true, this.d, this.b, providerSource.name(), false);
        LJI(v);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.liv8.to.aud12", "com_bytedance_android_gamecp_live_impl_toolbar_AudienceToolbarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZLLL(IBaseLiveRoomFunctionHandler functionHandler) {
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        Intrinsics.checkNotNullParameter(functionHandler, "functionHandler");
        this.o = functionHandler;
        if (this.c == ILiveRoomControllerProvider.ProviderSource.PREVIEW) {
            final ALambdaS976S0100000_39 aLambdaS976S0100000_39 = new ALambdaS976S0100000_39(this, 30);
            Observable<Boolean> observableObserveOn = functionHandler.LIZ().observeOn(AndroidSchedulers.mainThread());
            if (observableObserveOn != null && (disposableSubscribe2 = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) new Function1<Boolean, Unit>() { // from class: com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView$onFunctionHandlerAttached$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    Boolean bool2 = bool;
                    Function2<Boolean, Boolean, Unit> function2 = aLambdaS976S0100000_39;
                    Intrinsics.checkNotNull(bool2);
                    function2.invoke(bool2, Boolean.TRUE);
                    return Unit.INSTANCE;
                }
            }, 85))) != null) {
                AnonymousClass1208.LIZ(disposableSubscribe2, this.i);
            }
            Observable<Boolean> observableObserveOn2 = functionHandler.previewCompShowEvent().observeOn(AndroidSchedulers.mainThread());
            if (observableObserveOn2 != null && (disposableSubscribe = observableObserveOn2.subscribe(new AConsumerS126S0100000_39((Function1) new Function1<Boolean, Unit>() { // from class: com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView$onFunctionHandlerAttached$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    Boolean bool2 = bool;
                    Function2<Boolean, Boolean, Unit> function2 = aLambdaS976S0100000_39;
                    Intrinsics.checkNotNull(bool2);
                    function2.invoke(bool2, Boolean.FALSE);
                    return Unit.INSTANCE;
                }
            }, 85))) != null) {
                AnonymousClass1208.LIZ(disposableSubscribe, this.i);
            }
        }
        if (this.p) {
            LJFF();
        }
    }

    public final void LJIIIIZZ(JsonElement jsonElement) {
        IGameCpCloudGameService cloudGameService;
        boolean z = false;
        try {
            if (jsonElement == null) {
                C19646911n6.LIZJ(null, this.e, null, false, false);
                return;
            }
            ArrayList<C0AED> arrayList = (ArrayList) GsonProtectorUtils.fromJson(GsonHelper.get(), GsonProtectorUtils.toJson(GsonHelper.get(), jsonElement), new TypeToken<ArrayList<C0AED>>() { // from class: X.11uU
            }.getType());
            C19650411nf.LIZ(this.k, arrayList);
            C19646911n6.LIZJ(arrayList, this.e, null, false, false);
            if (arrayList == null) {
                return;
            }
            C19650511ng c19650511ng = RoomContext.g1;
            String str = this.d;
            String str2 = this.b;
            String strName = this.c.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
            if (roomContextLIZIZ != null) {
                InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1 = roomContextLIZIZ.cl1();
                if (interfaceC1162204ZtCl1 != null && interfaceC1162204ZtCl1.getValue().size() == 0) {
                    interfaceC1162204ZtCl1.setValue(arrayList);
                }
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1 = roomContextLIZIZ.hl1();
                if (interfaceC1162204ZtHl1 != null) {
                    if (!arrayList.isEmpty()) {
                        Iterator<C0AED> it = arrayList.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            } else if (it.next().k) {
                                z = true;
                                break;
                            }
                        }
                    }
                    interfaceC1162204ZtHl1.setValue(Boolean.valueOf(z));
                }
            }
            C19650411nf.LIZIZ(this.k, roomContextLIZIZ);
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null && (cloudGameService = iGameCPService.getCloudGameService()) != null) {
                cloudGameService.preloadCloudGamePlugin();
            }
        } catch (JsonIOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.liv8.to.aud12", "ugai", "com/google/gson/JsonIOException", ProfileManager.VERSION);
            C1EWE.LIZLLL("game-promote", null, e);
        }
    }

    @Override // X.InterfaceC19702011vz
    public final void onShow(ToolbarMatchInterface toolbarMatchInterface) {
        ArrayList<C0AED> value;
        InterfaceC1162204Zt<Bundle> interfaceC1162204ZtCl1;
        Observable<Bundle> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl12;
        View view = this.g;
        Intrinsics.checkNotNullParameter(view, "view");
        int componentId = 5;
        if (!view.isAttachedToWindow() && view.getParent() == null) {
            C1EWE.LIZIZ(5, "assertIsAddOnViewTree", "view is not add on view tree");
        }
        C19650511ng c19650511ng = RoomContext.g1;
        String str = this.d;
        String str2 = this.b;
        String strName = this.c.name();
        c19650511ng.getClass();
        RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
        if (roomContextLIZIZ != null && (interfaceC1162204ZtCl12 = roomContextLIZIZ.cl1()) != null) {
            value = interfaceC1162204ZtCl12.getValue();
        } else {
            value = null;
        }
        if (C19692811uV.LIZ.getValue().LIZIZ() != 1 && C19650211nd.LJIIIZ(value)) {
            if (this.h) {
                LIZIZ(true);
                HostProxy.getHostService().getLiveService().toolbarMoveToFold(true, 1);
            }
            C19698511vQ c19698511vQ = this.v;
            if (c19698511vQ != null) {
                c19698511vQ.LJII = 2;
            }
            if (toolbarMatchInterface != null) {
                componentId = toolbarMatchInterface.getComponentId();
            }
            C411560FyB.LIZ(componentId, ToolbarReasonTag.NORMAL, "game promote mini game enabled false");
            return;
        }
        if (C19692911uW.LIZ.getValue().LIZJ() == 1) {
            C19699211vX c19699211vX = this.k;
            if (c19699211vX != null && (interfaceC1162204ZtDl1 = c19699211vX.dl1()) != null) {
                interfaceC1162204ZtDl1.setValue(Boolean.TRUE);
            }
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null) {
                iGameCPService.q(true);
            }
            if (this.j == -1) {
                this.j = System.currentTimeMillis();
            }
            View mItemView = this.g;
            final Room room = this.e;
            Intrinsics.checkNotNullParameter(mItemView, "mItemView");
            TimonTransmit.android_view_View_postDelayed(mItemView, new Runnable() { // from class: X.11Ts
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    Long lValueOf;
                    String ownerUserId;
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("enter_from", "live");
                    String currentUserId = HostProxy.getHostService().getUserService().user().getCurrentUserId();
                    if (currentUserId == null) {
                        currentUserId = "0";
                    }
                    pairArr[1] = TuplesKt.to("user_id", currentUserId);
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    C19605411gP.LIZIZ(mapMutableMapOf);
                    Map<? extends String, ? extends String> mapLIZIZ = C19552811Vb.LIZIZ("PageSourceLog");
                    Map<? extends String, ? extends String> mapLIZIZ2 = C19552811Vb.LIZIZ("Room");
                    if (mapLIZIZ != null) {
                        mapMutableMapOf.putAll(mapLIZIZ);
                    }
                    if (mapLIZIZ2 != null) {
                        mapMutableMapOf.putAll(mapLIZIZ2);
                    }
                    HostProxy.getHostService().getLogService().logV3("livesdk_game_promote_user_promote_icon_show", mapMutableMapOf);
                    IHostLogService logService = HostProxy.getHostService().getLogService();
                    Room room2 = room;
                    String idStr = null;
                    if (room2 != null) {
                        lValueOf = Long.valueOf(room2.getId());
                    } else {
                        lValueOf = null;
                    }
                    JSONObject jSONObject = new JSONObject();
                    Room room3 = room;
                    if (room3 == null || (ownerUserId = room3.getOwnerUserId()) == null) {
                        ownerUserId = "";
                    }
                    jSONObject.putOpt("anchor_id", ownerUserId);
                    if (room3 != null) {
                        idStr = room3.getIdStr();
                    }
                    jSONObject.putOpt("room_id", idStr);
                    logService.sendLiveAdLog("othershow", "icon", lValueOf, jSONObject, false);
                }
            }, 1000L);
            C19699211vX c19699211vX2 = this.k;
            if (c19699211vX2 != null && (interfaceC1162204ZtCl1 = c19699211vX2.cl1()) != null && (observableOnValueChanged = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 361), 85))) != null) {
                AnonymousClass1208.LIZ(disposableSubscribe, this.i);
            }
            LIZ();
            return;
        }
        if (toolbarMatchInterface != null) {
            componentId = toolbarMatchInterface.getComponentId();
        }
        C411560FyB.LIZ(componentId, ToolbarReasonTag.NORMAL, "game promote enabled false");
    }

    public final void LIZJ(String str) {
        Room roomLIZJ;
        String ownerUserId;
        String str2;
        String str3;
        Map<String, Object> injectPreviewData;
        String str4;
        Room roomLJJJJZ;
        ILiveRoomControllerProvider.ProviderSource providerSource = this.c;
        ILiveRoomControllerProvider.ProviderSource providerSource2 = ILiveRoomControllerProvider.ProviderSource.PREVIEW;
        String str5 = "";
        if (providerSource != providerSource2 ? (roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ()) == null || (ownerUserId = roomLIZJ.getOwnerUserId()) == null : (roomLJJJJZ = HostProxy.getHostService().getLiveService().LJJJJZ(Long.parseLong(this.d), this.b, this.c.name())) == null || (ownerUserId = roomLJJJJZ.getOwnerUserId()) == null) {
            ownerUserId = "";
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            HashMap map = new HashMap();
            map.put("promote_id", ownerUserId);
            map.put("btn_type", "promote_icon");
            C0AED c0aedLJII = C19650211nd.LJII(this.d, this.b, this.c.name());
            if (c0aedLJII == null || (str2 = c0aedLJII.c) == null) {
                str2 = "";
            }
            map.put("game_id", str2);
            C0AED c0aedLJII2 = C19650211nd.LJII(this.d, this.b, this.c.name());
            if (c0aedLJII2 != null && (str4 = c0aedLJII2.o) != null) {
                str5 = str4;
            }
            map.put("promote_instance_id", str5);
            if (C19650311ne.LIZIZ(this.c)) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            map.put("is_preview", str3);
            map.put("unique_key", this.b);
            map.put("room_id", this.d);
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV != null && interfaceC19606011gV.isPreviewMergeInteract()) {
                if (this.c == providerSource2) {
                    map.put("is_livecell_report", ProfileManager.VERSION);
                }
                InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                Object obj = null;
                if (interfaceC19606011gV2 != null && (injectPreviewData = interfaceC19606011gV2.getInjectPreviewData(this.d, this.b, this.c.name())) != null) {
                    obj = injectPreviewData.get("componentType");
                }
                if (Intrinsics.areEqual(obj, "explain_card")) {
                    map.put("is_livecell_report", ProfileManager.VERSION);
                    map.put("enter_sub_method", "live_window_game_ad");
                } else if (Intrinsics.areEqual(obj, "gamecp_toolbar")) {
                    map.put("is_livecell_report", ProfileManager.VERSION);
                    map.put("enter_sub_method", "live_window_promote_icon");
                }
            }
            iGameCPService.LLLLLLLZIL(0, str, map, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0332  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.view.View r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 868
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView.LJI(android.view.View):void");
    }

    public final void LJII(float f, boolean z, boolean z2) throws JSONException {
        boolean z3;
        String str;
        String strLIZ;
        ITrackService iTrackServiceLLLILZ;
        String str2;
        boolean z4;
        boolean z5;
        ITrackService iTrackServiceLLLILZ2;
        IBaseLiveRoomFunctionHandler iBaseLiveRoomFunctionHandler;
        JSONObject jSONObjectOptJSONObject;
        View view;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str3 = this.b;
        ILiveRoomControllerProvider.ProviderSource providerSource = this.c;
        ILiveRoomControllerProvider.ProviderSource providerSource2 = ILiveRoomControllerProvider.ProviderSource.PREVIEW;
        if (providerSource == providerSource2) {
            z3 = true;
        } else {
            z3 = false;
        }
        C19650211nd.LIZ(str3, linkedHashMap, z3);
        JSONObject jSONObject = null;
        if (z) {
            C19650511ng c19650511ng = RoomContext.g1;
            String str4 = this.d;
            String str5 = this.b;
            String strName = this.c.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str4, str5, strName);
            if (roomContextLIZIZ != null) {
                jSONObject = roomContextLIZIZ.f5517O;
            }
            this.x = jSONObject;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null && interfaceC19606011gV.isPreviewMergeInteract()) {
            if (this.c == providerSource2) {
                linkedHashMap2.put("is_livecell_report", 1);
                if (z && z2 && (view = this.f) != null) {
                    C19647111n8.LIZ(view, this.f5526t, false, this.d, this.b, this.c);
                }
                str = "live_window_interact_area";
            } else {
                linkedHashMap2.put("is_livecell_report", 0);
                str = "live_detail";
            }
        } else {
            str = "live_detail";
        }
        JSONObject jSONObject2 = this.x;
        if (jSONObject2 == null || (jSONObjectOptJSONObject = jSONObject2.optJSONObject("route")) == null || (strLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null || strLIZ.length() == 0) {
            strLIZ = C1753206n1.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("previous_page", "start_page")));
        }
        if (z) {
            LIZJ("livesdk_game_promote_user_btn_show");
            if (this.c == providerSource2 && (iBaseLiveRoomFunctionHandler = this.o) != null) {
                iBaseLiveRoomFunctionHandler.sendLogger("livesdk_preview_guide_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("module_name", "game_promote")));
            }
            C19650511ng c19650511ng2 = RoomContext.g1;
            String str6 = this.d;
            String str7 = this.b;
            String strName2 = this.c.name();
            c19650511ng2.getClass();
            RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ(str6, str7, strName2);
            if (roomContextLIZIZ2 == null || (str2 = roomContextLIZIZ2.C) == null) {
                str2 = "enter";
            }
            linkedHashMap.put("show_time", str2);
            linkedHashMap.put("loading_duration", String.valueOf(getIconLoadingDuration()));
            linkedHashMap2.putAll(linkedHashMap);
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null && (iTrackServiceLLLILZ2 = iGameCPService.LLLILZ()) != null) {
                iTrackServiceLLLILZ2.LJIIL(this.g, "dygame_module_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("route", strLIZ), TuplesKt.to("location", C1753206n1.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("current_page", str)))), TuplesKt.to("module_name", "promote_icon"), TuplesKt.to("attr", C1753206n1.LIZ(linkedHashMap2))));
            }
            Context context = this.a;
            String str8 = this.b;
            if (this.c == providerSource2) {
                z4 = false;
                z5 = true;
            } else {
                z4 = false;
                z5 = false;
            }
            C19646911n6.LJ(context, z4, str8, z5);
            return;
        }
        linkedHashMap.put("duration", String.valueOf(f));
        linkedHashMap2.putAll(linkedHashMap);
        IGameCPService iGameCPService2 = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService2 == null || (iTrackServiceLLLILZ = iGameCPService2.LLLILZ()) == null) {
            return;
        }
        iTrackServiceLLLILZ.LJIIL(this.g, "dygame_module_duration", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("route", strLIZ), TuplesKt.to("location", C1753206n1.LIZ(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("current_page", str)))), TuplesKt.to("module_name", "promote_icon"), TuplesKt.to("attr", C1753206n1.LIZ(linkedHashMap2))));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudienceToolbarView(Context mContext, String uniqueKey, ILiveRoomControllerProvider.ProviderSource source, String roomId) throws Throwable {
        super(mContext, null, 0);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        this.a = mContext;
        this.b = uniqueKey;
        this.c = source;
        this.d = roomId;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1447, this, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.g = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.h = true;
        this.i = new CompositeDisposable();
        this.j = -1L;
        this.r = C19693111uY.LIZ.LIZ(this.d, this.b, this.c);
        this.s = -1L;
        setClipChildren(false);
    }
}
