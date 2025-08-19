package com.bytedance.android.livesdk.floatview.inner;

import X.C07NN;
import X.C07P6;
import X.C0CIT;
import X.C1469670oEs;
import X.C1713006gX;
import X.C1IE6;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C279740Ar3;
import X.C442650HHg;
import X.C913030Zl4;
import X.C913940ZmX;
import X.C914120Zmp;
import X.C914140Zmr;
import X.CountDownTimerC913300ZlV;
import X.InterfaceC913090ZlA;
import X.InterfaceC914100Zmn;
import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.floatview.inner.VideoWatchingInnerFloatWindowManager;
import com.bytedance.android.livesdk.floatwindow.DummyViewStateListener;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindowManager;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager;
import com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor;
import com.bytedance.android.livesdkapi.floatview.InnerFloatViewTAG;
import com.bytedance.android.livesdkapi.floatview.InnerFloatWindowHelper;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class VideoWatchingInnerFloatWindowManager implements IInnerFloatWindowManager, IInnerFloatWindowSceneInterceptor {
    public static final Lazy<VideoWatchingInnerFloatWindowManager> p = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(492));
    public Room b;
    public HashMap<String, String> e;
    public C913940ZmX i;
    public C913030Zl4 j;
    public C914120Zmp k;
    public Long l;
    public CountDownTimerC913300ZlV n;
    public boolean o;
    public String a = InnerFloatViewTAG.TAG_VIDEO_PREVIEW.getTag();
    public String c = "";
    public String d = "";
    public float f = 8.0f;
    public float g = 8.0f;
    public float h = 44.0f;

    /* renamed from: m, reason: collision with root package name */
    public final List<IVideoFloatManager.VideoFloatManagerListener> f6449m = new ArrayList();

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final boolean LJJJJLI() {
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor
    public final boolean canShow() {
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor
    public final String tag() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final boolean LLJJI() {
        return !isPlaying();
    }

    public final LiveFloatWindow LIZIZ() {
        return (LiveFloatWindow) LiveFloatWindowManager.get(this.a);
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final boolean LLLLIIL() {
        if (LIZIZ() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final boolean floatWindowIsShowing() {
        LiveFloatWindow liveFloatWindowLIZIZ = LIZIZ();
        if (liveFloatWindowLIZIZ == null || !liveFloatWindowLIZIZ.isShowing()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final void hideFloatWindow() {
        LiveFloatWindow liveFloatWindowLIZIZ = LIZIZ();
        if (liveFloatWindowLIZIZ != null) {
            KeyEvent.Callback view = liveFloatWindowLIZIZ.getFloatView().getView();
            if (view instanceof InterfaceC914100Zmn) {
                InterfaceC914100Zmn interfaceC914100Zmn = (InterfaceC914100Zmn) view;
                interfaceC914100Zmn.LIZIZ();
                if (liveFloatWindowLIZIZ.isShowing()) {
                    liveFloatWindowLIZIZ.hide();
                    interfaceC914100Zmn.onPause();
                }
            }
        }
    }

    public final boolean isPlaying() {
        LivePlayerView mLivePlayerView;
        ILivePlayerClient client;
        LiveFloatWindow liveFloatWindowLIZIZ = LIZIZ();
        if (liveFloatWindowLIZIZ == null) {
            return false;
        }
        View view = liveFloatWindowLIZIZ.getFloatView().getView();
        if (!(view instanceof C913030Zl4) || (mLivePlayerView = ((C913030Zl4) view).getMLivePlayerView()) == null || (client = mLivePlayerView.getClient()) == null || !client.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final void showFloatWindow() {
        LiveFloatWindow liveFloatWindowLIZIZ = LIZIZ();
        if (liveFloatWindowLIZIZ == null) {
            return;
        }
        KeyEvent.Callback view = liveFloatWindowLIZIZ.getFloatView().getView();
        if (view instanceof InterfaceC914100Zmn) {
            InterfaceC914100Zmn interfaceC914100Zmn = (InterfaceC914100Zmn) view;
            if (interfaceC914100Zmn.isPaused() || !isPlaying()) {
                interfaceC914100Zmn.LIZJ();
            }
            if (!liveFloatWindowLIZIZ.isShowing()) {
                liveFloatWindowLIZIZ.show();
                interfaceC914100Zmn.onResume();
            }
        }
    }

    public final void LIZJ() throws JSONException {
        String str;
        String strCreateJumpSourceBtmToken;
        long[] jArr;
        String str2;
        boolean z;
        Room room = this.b;
        if (room == null) {
            return;
        }
        Activity topActivity = ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getTopActivity();
        if (Intrinsics.areEqual(this.a, InnerFloatViewTAG.TAG_LOTTERY_PREVIEW.getTag())) {
            str = "lottery";
        } else {
            str = "";
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("trigger_scene", str);
        jSONObject.put("initial_page", MiPushMessage.KEY_CONTENT);
        jSONObject.put("return_windows_type", "in");
        jSONObject.put("is_mini_auto_play", C279740Ar3.LIZIZ(this.o));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        String str3 = null;
        if (iHostBusiness != null) {
            strCreateJumpSourceBtmToken = iHostBusiness.createJumpSourceBtmToken("c486697.d415351");
        } else {
            strCreateJumpSourceBtmToken = null;
        }
        if (topActivity != null) {
            ILiveActionHandler iLiveActionHandlerLIZ = C1713006gX.LIZLLL().LIZ();
            C1IE6 c1ie6 = new C1IE6();
            c1ie6.LIZ = room.getId();
            c1ie6.LJJ = room.getRequestId();
            c1ie6.LJJIFFI = room.getLog_pb();
            c1ie6.LJI = this.c;
            c1ie6.LJIIIIZZ = this.d;
            c1ie6.LJJJJ = room;
            C914120Zmp c914120Zmp = this.k;
            if (c914120Zmp != null) {
                jArr = c914120Zmp.LIZIZ;
            } else {
                jArr = null;
            }
            c1ie6.LIZIZ = jArr;
            if (c914120Zmp != null) {
                str2 = c914120Zmp.LIZ;
            } else {
                str2 = null;
            }
            c1ie6.LIZJ = str2;
            c1ie6.LJJI = 1;
            Bundle bundle = new Bundle();
            C914120Zmp c914120Zmp2 = this.k;
            if (c914120Zmp2 != null) {
                str3 = c914120Zmp2.LIZLLL;
            }
            bundle.putString("live.intent.extra.drawtab_page", str3);
            c1ie6.LJJIII = bundle;
            c1ie6.LLJJJJLIIL = strCreateJumpSourceBtmToken;
            C914120Zmp c914120Zmp3 = this.k;
            if (c914120Zmp3 != null) {
                z = c914120Zmp3.LIZJ;
            } else {
                z = false;
            }
            c1ie6.LJIJ = z;
            c1ie6.LLILII = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            iLiveActionHandlerLIZ.openRoom(topActivity, c1ie6);
        }
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final void addVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        if (videoFloatManagerListener != null && !((ArrayList) this.f6449m).contains(videoFloatManagerListener)) {
            ((ArrayList) this.f6449m).add(videoFloatManagerListener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final void removeVideoFloatManagerListener(IVideoFloatManager.VideoFloatManagerListener videoFloatManagerListener) {
        if (videoFloatManagerListener != null && ((ArrayList) this.f6449m).contains(videoFloatManagerListener)) {
            ((ArrayList) this.f6449m).remove(videoFloatManagerListener);
        }
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowSceneInterceptor
    public final void showFloat(IRoom iRoom, C0CIT floatWindowConfig) {
        C914120Zmp c914120Zmp;
        Room room;
        Room room2;
        boolean z;
        Intrinsics.checkNotNullParameter(floatWindowConfig, "floatWindowConfig");
        Lazy<VideoWatchingInnerFloatWindowManager> lazy = p;
        VideoWatchingInnerFloatWindowManager value = lazy.getValue();
        String str = C1469670oEs.LIZ;
        String tag = InnerFloatViewTAG.TAG_VIDEO_PREVIEW.getTag();
        if (C1469670oEs.LIZ()) {
            tag = InnerFloatViewTAG.TAG_LOTTERY_PREVIEW.getTag();
        }
        value.a = tag;
        List<Pair<IInnerFloatWindowSceneInterceptor, Integer>> list = C914140Zmr.LIZ;
        String value2 = Mob.CC.getValue("enter_from_merge", C2359291HGy.LIZLLL().getFilter(C274780Aj3.class));
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        String value3 = Mob.CC.getValue("enter_method", C2359291HGy.LIZLLL().getFilter(C274780Aj3.class));
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        HashMap<String, String> map = new HashMap<>();
        String value4 = Mob.CC.getValue("action_type", C2359291HGy.LIZLLL().getFilter(C274780Aj3.class));
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        map.put("action_type", value4);
        String value5 = Mob.CC.getValue("video_id", C2359291HGy.LIZLLL().getFilter(C274780Aj3.class));
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        map.put("video_id", value5);
        DataCenter dataCenter = C914140Zmr.LIZJ;
        Long lLIZLLL = null;
        if (dataCenter == null) {
            c914120Zmp = null;
        } else {
            String drawUrl = DataCenterExtensionsKt.getDrawUrl(dataCenter);
            long[] roomIds = DataCenterExtensionsKt.getRoomIds(dataCenter);
            boolean zIsFromXTab = DataCenterExtensionsKt.isFromXTab(dataCenter);
            String value6 = Mob.CC.getValue("drawtab_page", C2359291HGy.LIZLLL().getFilter(C274780Aj3.class));
            Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
            c914120Zmp = new C914120Zmp(drawUrl, roomIds, zIsFromXTab, value6);
        }
        this.o = floatWindowConfig.LJ;
        if (floatWindowConfig.LIZ) {
            value2 = floatWindowConfig.LIZIZ;
            value3 = floatWindowConfig.LIZJ;
            map = floatWindowConfig.LIZLLL;
            c914120Zmp = null;
        }
        if (Intrinsics.areEqual(this.a, InnerFloatViewTAG.TAG_LOTTERY_PREVIEW.getTag())) {
            lLIZLLL = C1469670oEs.LIZLLL();
        }
        final VideoWatchingInnerFloatWindowManager value7 = lazy.getValue();
        if (iRoom != null && (room2 = (Room) ModelXCastToKt.toModel(iRoom)) != null) {
            value7.b = room2;
            value7.c = value2;
            value7.d = value3;
            value7.e = map;
            value7.k = c914120Zmp;
            value7.l = lLIZLLL;
            if (value7.LIZIZ() == null) {
                value7.g = 8.0f;
                value7.f = 8.0f;
                value7.h = 56.0f;
                if (C07NN.LIZJ(value7.b).mg(PaidSceneEnum.ALL) && C07P6.LIZ.getValue().booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                LiveFloatWindowManager.Builder builderWith = LiveFloatWindowManager.with(C442650HHg.LIZ());
                Application applicationLIZ = C442650HHg.LIZ();
                Intrinsics.checkNotNullExpressionValue(applicationLIZ, "getApplication(...)");
                String str2 = value7.a;
                HashMap map2 = new HashMap();
                map2.put("enter_from_merge", value7.c);
                map2.put("enter_method", value7.d);
                HashMap<String, String> map3 = value7.e;
                if (map3 != null) {
                    map2.putAll(map3);
                }
                C913030Zl4 c913030Zl4 = new C913030Zl4(applicationLIZ, str2, map2);
                value7.i = c913030Zl4.getFloatWindowLogger();
                c913030Zl4.setFloatViewListener(new InterfaceC913090ZlA() { // from class: X.0Zmk
                    @Override // X.InterfaceC913090ZlA
                    public final /* synthetic */ void LIZIZ(int i, int i2, int i3, int i4) {
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void LIZLLL(View releasedChild) {
                        Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void LJ(View changedView) {
                        Intrinsics.checkNotNullParameter(changedView, "changedView");
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void onClick() {
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final /* synthetic */ void onMuteButtonClick(boolean z2) {
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final /* synthetic */ void onReturnClick() {
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void onShow() {
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void LIZJ() {
                        VideoWatchingInnerFloatWindowManager videoWatchingInnerFloatWindowManager = this.LIZ;
                        C913940ZmX c913940ZmX = videoWatchingInnerFloatWindowManager.i;
                        if (c913940ZmX != null) {
                            c913940ZmX.LJIIJJI(true, videoWatchingInnerFloatWindowManager.b, null);
                        }
                        IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default(this.LIZ, 0L, null, false, 7, null);
                        C914040Zmh.LIZ("live end");
                        InnerFloatWindowHelper.LIZ(this.LIZ.f6449m, InnerFloatWindowHelper.ActionType.CLOSE, false);
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void onClose() {
                        VideoWatchingInnerFloatWindowManager videoWatchingInnerFloatWindowManager = this.LIZ;
                        C913940ZmX c913940ZmX = videoWatchingInnerFloatWindowManager.i;
                        if (c913940ZmX != null) {
                            c913940ZmX.LJIIJJI(false, videoWatchingInnerFloatWindowManager.b, null);
                        }
                        IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default(this.LIZ, 0L, null, false, 7, null);
                        C914040Zmh.LIZ("user close");
                        InnerFloatWindowHelper.LIZ(this.LIZ.f6449m, InnerFloatWindowHelper.ActionType.CLOSE, true);
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void onConfigurationChanged(Configuration newConfig) {
                        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                        LiveFloatWindow liveFloatWindowLIZIZ = this.LIZ.LIZIZ();
                        if (liveFloatWindowLIZIZ != null) {
                            liveFloatWindowLIZIZ.onConfigurationChanged(newConfig);
                        }
                    }

                    @Override // X.InterfaceC913090ZlA
                    public final void LIZ(int i, int i2) {
                        boolean z2;
                        LiveFloatWindow liveFloatWindowLIZIZ = this.LIZ.LIZIZ();
                        if (liveFloatWindowLIZIZ != null) {
                            VideoWatchingInnerFloatWindowManager videoWatchingInnerFloatWindowManager = this.LIZ;
                            liveFloatWindowLIZIZ.getFloatView().updateWH(i, i2);
                            if (!liveFloatWindowLIZIZ.isShowing()) {
                                liveFloatWindowLIZIZ.getFloatView().updatePos((Math.min(UIUtils.getScreenWidth(C442650HHg.LIZ()), UIUtils.getScreenHeight(C442650HHg.LIZ())) - i) - ((int) UIUtils.dip2Px(C442650HHg.LIZ(), videoWatchingInnerFloatWindowManager.g)), (int) UIUtils.dip2Px(C442650HHg.LIZ(), videoWatchingInnerFloatWindowManager.h));
                            } else {
                                int x = liveFloatWindowLIZIZ.getFloatView().getX();
                                int y = liveFloatWindowLIZIZ.getFloatView().getY();
                                int screenWidth = UIUtils.getScreenWidth(C442650HHg.LIZ());
                                int screenHeight = UIUtils.getScreenHeight(C442650HHg.LIZ());
                                int iDip2Px = (int) UIUtils.dip2Px(C442650HHg.LIZ(), videoWatchingInnerFloatWindowManager.g);
                                if (x < iDip2Px) {
                                    x = iDip2Px;
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                int i3 = (screenWidth - i) - iDip2Px;
                                if (x > i3) {
                                    x = i3;
                                    z2 = true;
                                }
                                if (y < 0) {
                                    y = 0;
                                    z2 = true;
                                }
                                int i4 = screenHeight - i2;
                                if (y > i4) {
                                    y = i4;
                                } else if (z2) {
                                }
                                liveFloatWindowLIZIZ.getFloatView().updatePos(x, y);
                            }
                            liveFloatWindowLIZIZ.show();
                            ALogger.i("InnerFloatWindowTracker", "window become visible");
                        }
                    }
                });
                value7.j = c913030Zl4;
                builderWith.setView(c913030Zl4);
                builderWith.setWidth(0);
                builderWith.setHeight(0);
                builderWith.setTag(value7.a);
                builderWith.setMoveType(3);
                builderWith.setMoveStyle(200L, new AccelerateDecelerateInterpolator());
                builderWith.setDesktopShow(true);
                builderWith.setNeedBanRecord(z);
                builderWith.setInsideWindow(true);
                builderWith.setDragLandingMarginIsSame(false);
                builderWith.setLandingMargin((int) UIUtils.dip2Px(C442650HHg.LIZ(), value7.f), (int) UIUtils.dip2Px(C442650HHg.LIZ(), 0.0f), (int) UIUtils.dip2Px(C442650HHg.LIZ(), value7.g), (int) UIUtils.dip2Px(C442650HHg.LIZ(), 0.0f));
                builderWith.setViewStateListener(new DummyViewStateListener() { // from class: X.0Zmg
                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onMoveEnd() {
                        C913940ZmX c913940ZmX = this.LIZ.i;
                        if (c913940ZmX != null) {
                            c913940ZmX.LJIIL();
                        }
                    }

                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onClick() throws JSONException {
                        String packageName;
                        if (C914140Zmr.LJI.a) {
                            Application applicationLIZ2 = C442650HHg.LIZ();
                            Intrinsics.checkNotNullExpressionValue(applicationLIZ2, "getApplication(...)");
                            Application applicationLIZ3 = C442650HHg.LIZ();
                            if (applicationLIZ3 == null || (packageName = applicationLIZ3.getPackageName()) == null) {
                                packageName = "";
                            }
                            if (C1456650nts.LIZIZ(applicationLIZ2, packageName)) {
                                VideoWatchingInnerFloatWindowManager videoWatchingInnerFloatWindowManager = this.LIZ;
                                C913940ZmX c913940ZmX = videoWatchingInnerFloatWindowManager.i;
                                if (c913940ZmX != null) {
                                    c913940ZmX.LJIIJ(videoWatchingInnerFloatWindowManager.b, null);
                                }
                                this.LIZ.LIZJ();
                                IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default(this.LIZ, 0L, null, false, 7, null);
                            }
                        } else {
                            VideoWatchingInnerFloatWindowManager videoWatchingInnerFloatWindowManager2 = this.LIZ;
                            C913940ZmX c913940ZmX2 = videoWatchingInnerFloatWindowManager2.i;
                            if (c913940ZmX2 != null) {
                                c913940ZmX2.LJIIJ(videoWatchingInnerFloatWindowManager2.b, null);
                            }
                            this.LIZ.LIZJ();
                            IInnerFloatWindowManager.DefaultImpls.dismissFloatWindow$default(this.LIZ, 0L, null, false, 7, null);
                        }
                        C914040Zmh.LIZ("click window");
                        InnerFloatWindowHelper.LIZ(this.LIZ.f6449m, InnerFloatWindowHelper.ActionType.CLICK, false);
                    }

                    /* JADX WARN: Type inference failed for: r0v11, types: [X.0ZlV, android.os.CountDownTimer, java.lang.Object] */
                    @Override // com.bytedance.android.livesdk.floatwindow.DummyViewStateListener, com.bytedance.android.livesdk.floatwindow.IViewStateListener
                    public final void onShow() {
                        C913030Zl4 c913030Zl42;
                        if (Intrinsics.areEqual(this.LIZ.a, InnerFloatViewTAG.TAG_LOTTERY_PREVIEW.getTag())) {
                            CountDownTimerC913300ZlV countDownTimerC913300ZlV = this.LIZ.n;
                            if (countDownTimerC913300ZlV != null) {
                                countDownTimerC913300ZlV.cancel();
                                this.LIZ.n = null;
                            }
                            final VideoWatchingInnerFloatWindowManager videoWatchingInnerFloatWindowManager = this.LIZ;
                            Long l = videoWatchingInnerFloatWindowManager.l;
                            if (l != null) {
                                long jLongValue = l.longValue() - System.currentTimeMillis();
                                if (jLongValue <= ImSdkSlowDbOpCostLimitSettings.DEFAULT && (c913030Zl42 = videoWatchingInnerFloatWindowManager.j) != null) {
                                    TextView textView = c913030Zl42.o;
                                    if (textView != null) {
                                        textView.setVisibility(8);
                                    }
                                    RelativeLayout relativeLayout = c913030Zl42.p;
                                    if (relativeLayout != null) {
                                        relativeLayout.setVisibility(8);
                                    }
                                }
                                ?? r0 = new CountDownTimer(jLongValue) { // from class: X.0ZlV
                                    public AsyncContext _async_context;

                                    @Override // android.os.CountDownTimer
                                    public final void onFinish() {
                                        CallbackContextCarrier.restore(CallbackContextCarrier.replay(this._async_context));
                                    }

                                    @Override // android.os.CountDownTimer
                                    public final void onTick(long j) {
                                        C913030Zl4 c913030Zl43;
                                        C913030Zl4 c913030Zl44;
                                        if (j < 15000 && j > ImSdkSlowDbOpCostLimitSettings.DEFAULT && (c913030Zl44 = videoWatchingInnerFloatWindowManager.j) != null) {
                                            TextView textView2 = c913030Zl44.o;
                                            if (textView2 != null) {
                                                textView2.setVisibility(8);
                                            }
                                            RelativeLayout relativeLayout2 = c913030Zl44.p;
                                            if (relativeLayout2 != null) {
                                                relativeLayout2.setVisibility(0);
                                            }
                                        }
                                        if (j <= ImSdkSlowDbOpCostLimitSettings.DEFAULT && (c913030Zl43 = videoWatchingInnerFloatWindowManager.j) != null) {
                                            TextView textView3 = c913030Zl43.o;
                                            if (textView3 != null) {
                                                textView3.setVisibility(8);
                                            }
                                            RelativeLayout relativeLayout3 = c913030Zl43.p;
                                            if (relativeLayout3 != null) {
                                                relativeLayout3.setVisibility(8);
                                            }
                                        }
                                    }
                                };
                                videoWatchingInnerFloatWindowManager.n = r0;
                                CallbackContextCarrier.captureAndSet(r0);
                                r0.start();
                            }
                        }
                        InnerFloatWindowHelper.LIZ(this.LIZ.f6449m, InnerFloatWindowHelper.ActionType.SHOW, false);
                    }
                });
                builderWith.build();
            }
        } else {
            value7.getClass();
        }
        VideoWatchingInnerFloatWindowManager value8 = lazy.getValue();
        LiveFloatWindow liveFloatWindowLIZIZ = value8.LIZIZ();
        if (liveFloatWindowLIZIZ != null) {
            KeyEvent.Callback view = liveFloatWindowLIZIZ.getFloatView().getView();
            if ((view instanceof InterfaceC914100Zmn) && (room = value8.b) != null) {
                liveFloatWindowLIZIZ.show();
                liveFloatWindowLIZIZ.hide();
                InterfaceC914100Zmn interfaceC914100Zmn = (InterfaceC914100Zmn) view;
                interfaceC914100Zmn.LIZLLL(room, value8.o);
                interfaceC914100Zmn.onStart();
            }
        }
        RxBus.LIZJ().LIZ(new LiveEvent(58));
    }

    @Override // com.bytedance.android.livesdkapi.floatview.IInnerFloatWindowManager
    public final void dismissFloatWindow(long j, String str, boolean z) {
        LiveFloatWindow liveFloatWindowLIZIZ = LIZIZ();
        if (liveFloatWindowLIZIZ != null) {
            KeyEvent.Callback view = liveFloatWindowLIZIZ.getFloatView().getView();
            if (view instanceof InterfaceC914100Zmn) {
                ((InterfaceC914100Zmn) view).stop();
                liveFloatWindowLIZIZ.dismiss();
                ALogger.i("InnerFloatWindowTracker", "window become invisible");
            }
        }
        this.b = null;
        this.c = "";
        this.d = "";
        this.e = null;
        this.f = 8.0f;
        this.g = 8.0f;
        this.h = 44.0f;
        this.i = null;
        this.k = null;
        this.j = null;
        CountDownTimerC913300ZlV countDownTimerC913300ZlV = this.n;
        if (countDownTimerC913300ZlV != null) {
            countDownTimerC913300ZlV.cancel();
        }
        this.n = null;
    }
}
