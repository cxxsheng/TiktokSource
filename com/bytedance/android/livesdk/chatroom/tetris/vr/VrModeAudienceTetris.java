package com.bytedance.android.livesdk.chatroom.tetris.vr;

import X.C059H;
import X.C06OH;
import X.C06VE;
import X.C06VF;
import X.C06VG;
import X.C06VH;
import X.C06VI;
import X.C06VK;
import X.C0QIG;
import X.C1567205y7;
import X.C1576005zX;
import X.C1659906Ve;
import X.C1699506eM;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS6S0110000_2;
import Y.AObjectS143S0100000_3;
import Y.AObjectS65S0200000_3;
import Y.AObserverS237S0100000_3;
import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.platformplayer.subcamera.SubStreamState;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.tetris.vr.ui.RecenterGuideView;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public final class VrModeAudienceTetris extends LiveTetris implements Observer<KVData> {
    public VrAudienceCursorView A;
    public View B;
    public TextView C;
    public View D;
    public RecenterGuideView E;
    public ImageView F;
    public RoomContext G;
    public C06VI H;
    public Disposable I;
    public boolean M;
    public long N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f6340O;
    public Disposable o;
    public Disposable p;
    public C06VG q;
    public C06VF r;
    public C06VH s;
    public AnimatorSet u;
    public View v;
    public View w;
    public ImageView x;
    public ImageView y;
    public ImageView z;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy<C06VE> f6341t = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 202));

    /* renamed from: J, reason: collision with root package name */
    public final CompositeDisposable f6339J = new CompositeDisposable();
    public final Rect K = new Rect();
    public final List<C06VK> L = new ArrayList();

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.LiveTetris, com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final void LJJJJLL() {
        C06VH c06vh = this.s;
        if (c06vh != null) {
            C1576005zX.LIZIZ(getDataCenter(), c06vh);
        }
        this.s = null;
    }

    public final DataCenter getDataCenter() {
        return ((MiddlewareBaseLayerContext) LJJIJIIJI()).getDataCenter();
    }

    public final void LJJJJL() {
        if (SettingKeyUtils.LJFF()) {
            VrUtils.LIZIZ(false, this.L, ((C1567205y7) LJJIJIIJI()).LIZIZ());
        }
        ((ArrayList) this.L).clear();
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.06OH, X.06VH] */
    public final void LJJJJJL() {
        Room value;
        InterfaceC1162204Zt<Room> room;
        RoomContext roomContext = this.G;
        if (roomContext != null && (room = roomContext.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        if (VrUtils.LJI(value) && this.s == null) {
            final Context context = LJJIJIIJI().LIZ;
            final C06VI c06vi = this.H;
            final DataCenter dataCenter = getDataCenter();
            ?? r3 = new C06OH(context, c06vi, dataCenter) { // from class: X.06VH
                public final C06VI LIZ;
                public final DataCenter LIZIZ;
                public WeakReference<LiveVerticalViewPager> LIZJ;
                public WeakReference<GestureDetectLayout> LIZLLL;
                public float LJ;
                public float LJFF;
                public boolean LJI;
                public final int LJII;
                public boolean LJIIIIZZ;
                public final C06VQ LJIIIZ;

                @Override // X.C06OH
                public final C06OM getConfig() {
                    return this.LJIIIZ;
                }

                @Override // X.C06OH
                public final boolean LIZLLL(ViewGroup gestureDetectLayout) {
                    Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
                    return false;
                }

                public final boolean LJFF(MotionEvent motionEvent) {
                    if (motionEvent.getActionMasked() != 3 || motionEvent.getX() != 0.0f || motionEvent.getY() != 0.0f) {
                        return false;
                    }
                    return true;
                }

                public final ViewGroup LJI(View view) {
                    if (view instanceof LiveVerticalViewPager) {
                        return (ViewGroup) view;
                    }
                    Object parent = view.getParent();
                    if (parent instanceof View) {
                        return LJI((View) parent);
                    }
                    return null;
                }

                public final boolean LJ(MotionEvent motionEvent) {
                    boolean z;
                    boolean z2;
                    InterfaceC1162704Zy<ArrayList<C06VK>> interfaceC1162704ZyJn1;
                    ArrayList<C06VK> value2;
                    RoomContext roomContextLIZLLL;
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtEn1;
                    C06VI c06vi2 = this.LIZ;
                    if (c06vi2 != null && c06vi2.JG()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean z3 = !z;
                    boolean z4 = !VrUtils.LJII(this.LIZIZ);
                    if (VrUtils.LJIILLIIL(this.LIZIZ, false) && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.LIZIZ, 0L, 2)) != null && (interfaceC1162204ZtEn1 = roomContextLIZLLL.En1()) != null && interfaceC1162204ZtEn1.getValue().booleanValue()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z3 && z4 && z2) {
                        return false;
                    }
                    RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                    if (roomContextLIZLLL2 == null || (interfaceC1162704ZyJn1 = roomContextLIZLLL2.jn1()) == null || (value2 = interfaceC1162704ZyJn1.getValue()) == null) {
                        return true;
                    }
                    Iterator<C06VK> it = value2.iterator();
                    boolean z5 = true;
                    while (it.hasNext()) {
                        View view = it.next().LIZ.get();
                        if (view != null && view.getVisibility() == 0) {
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                            int i = iArr[0];
                            Rect rect = new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
                            if (view.getGlobalVisibleRect(new Rect()) && rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) {
                                z5 = false;
                            }
                        }
                    }
                    return z5;
                }

                @Override // X.C06OH
                public final boolean LIZJ(MotionEvent motionEvent, ViewGroup viewGroup) {
                    C1542005u3.LIZ(viewGroup, motionEvent);
                    return false;
                }

                @Override // X.C06OH
                public final boolean LIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
                    LiveVerticalViewPager liveVerticalViewPager;
                    WeakReference<GestureDetectLayout> weakReference;
                    LiveVerticalViewPager liveVerticalViewPager2;
                    Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    if (!VrUtils.LJIJJLI(this.LIZIZ) && !VrUtils.LJIJ(this.LIZIZ)) {
                        return false;
                    }
                    float x = ev.getX();
                    float y = ev.getY();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onInterceptTouchEvent: ");
                    sb.append(ev);
                    ALogger.d("behavior-VrClearModeGestureBehavior", StringBuilderCache.release(sb));
                    int action = ev.getAction() & 255;
                    if (action != 0) {
                        if (action != 2) {
                            if (action == 3) {
                                this.LJI = false;
                            }
                        } else {
                            WeakReference<LiveVerticalViewPager> weakReference2 = this.LIZJ;
                            if (weakReference2 != null && (liveVerticalViewPager2 = weakReference2.get()) != null) {
                                liveVerticalViewPager2.requestDisallowInterceptTouchEvent(true);
                            }
                            if (this.LJ == Float.MIN_VALUE) {
                                this.LJ = x;
                            }
                            if (this.LJFF == Float.MIN_VALUE) {
                                this.LJFF = y;
                            }
                            float f = y - this.LJFF;
                            float f2 = x - this.LJ;
                            if ((this.LJIIIIZZ && Math.abs(f) > this.LJII) || Math.abs(f2) > this.LJII) {
                                this.LJI = true;
                                ALogger.d("behavior-VrPlayerGestureBehavior", "onInterceptTouchEvent: 拦截消费啦");
                            }
                        }
                    } else {
                        this.LJ = ev.getX();
                        this.LJFF = ev.getY();
                        this.LJI = false;
                        WeakReference<LiveVerticalViewPager> weakReference3 = this.LIZJ;
                        if (weakReference3 == null || weakReference3.get() == null) {
                            ViewGroup viewGroupLJI = LJI(gestureDetectLayout);
                            if (viewGroupLJI instanceof LiveVerticalViewPager) {
                                this.LIZJ = new WeakReference<>(viewGroupLJI);
                            }
                        }
                        if ((gestureDetectLayout instanceof GestureDetectLayout) && ((weakReference = this.LIZLLL) == null || weakReference.get() == null)) {
                            this.LIZLLL = new WeakReference<>(gestureDetectLayout);
                        }
                        WeakReference<LiveVerticalViewPager> weakReference4 = this.LIZJ;
                        if (weakReference4 != null && (liveVerticalViewPager = weakReference4.get()) != null) {
                            liveVerticalViewPager.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (SettingKeyUtils.LJI() && SettingKeyUtils.LJFF()) {
                        return LJ(ev);
                    }
                    if (!this.LJI || !VrUtils.LJFF()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.C06OH
                public final boolean LIZIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
                    boolean zLJFF;
                    C06VI c06vi2;
                    Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
                    Intrinsics.checkNotNullParameter(ev, "ev");
                    if (!VrUtils.LJIJJLI(this.LIZIZ) && !VrUtils.LJIJ(this.LIZIZ)) {
                        return false;
                    }
                    if (SettingKeyUtils.LJI() && SettingKeyUtils.LJFF()) {
                        zLJFF = LJ(ev);
                    } else {
                        zLJFF = VrUtils.LJFF();
                    }
                    if (zLJFF) {
                        int action = ev.getAction();
                        if (action != 0) {
                            if (action == 1 || action == 3) {
                                this.LJIIIIZZ = false;
                            }
                        } else {
                            this.LJIIIIZZ = true;
                        }
                        if (((SettingKeyUtils.LJI() && SettingKeyUtils.LJFF()) || this.LJIIIIZZ) && !LJFF(ev) && (c06vi2 = this.LIZ) != null) {
                            c06vi2.fi1(ev);
                        }
                    }
                    LJFF(ev);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("consume:");
                    sb.append(zLJFF);
                    sb.append("\tonTouchEvent:");
                    sb.append(ev);
                    ALogger.d("behavior-VrClearModeGestureBehavior", StringBuilderCache.release(sb));
                    return zLJFF;
                }

                {
                    Intrinsics.checkNotNullParameter(context, "ctx");
                    this.LIZ = c06vi;
                    this.LIZIZ = dataCenter;
                    this.LJ = Float.MIN_VALUE;
                    this.LJFF = Float.MIN_VALUE;
                    int scaledTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("touchSlop:");
                    sb.append(scaledTouchSlop);
                    ALogger.d("behavior-VrClearModeGestureBehavior", StringBuilderCache.release(sb));
                    this.LJII = scaledTouchSlop;
                    this.LJIIIZ = C06VQ.LIZJ;
                }
            };
            this.s = r3;
            C1576005zX.LIZ(getDataCenter(), r3);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void onDestroy() {
        RoomContext roomContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNn1;
        InterfaceC1162704Zy<ArrayList<C06VK>> interfaceC1162704ZyJn1;
        ArrayList<C06VK> value;
        AObjectS65S0200000_3 aObjectS65S0200000_3;
        ILivePlayerClient currentClient;
        IRoomEventHub eventHub;
        MutableLiveData<List<Float>> vrViewAngleChange;
        super.onDestroy();
        VrAudienceCursorView vrAudienceCursorView = this.A;
        if (vrAudienceCursorView != null && (aObjectS65S0200000_3 = vrAudienceCursorView.p) != null && (currentClient = LivePlatformPlayerManager.getCurrentClient()) != null && (eventHub = currentClient.getEventHub()) != null && (vrViewAngleChange = eventHub.getVrViewAngleChange()) != null) {
            vrViewAngleChange.removeObserver(aObjectS65S0200000_3);
        }
        C06VI c06vi = this.H;
        if (c06vi != null) {
            c06vi.GV0();
        }
        this.H = null;
        Disposable disposable = this.I;
        if (disposable != null) {
            disposable.dispose();
        }
        this.I = null;
        Disposable disposable2 = this.o;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.f6339J.clear();
        LJJJJJ(0);
        RecenterGuideView recenterGuideView = this.E;
        if (recenterGuideView != null) {
            recenterGuideView.LIZIZ();
        }
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        RoomContext roomContext2 = this.G;
        if (roomContext2 != null && (interfaceC1162704ZyJn1 = roomContext2.jn1()) != null && (value = interfaceC1162704ZyJn1.getValue()) != null) {
            value.clear();
        }
        LJJJJL();
        RoomContext roomContext3 = this.G;
        if ((roomContext3 != null && roomContext3.isCleared()) || (roomContext = this.G) == null || (interfaceC1162204ZtNn1 = roomContext.nn1()) == null) {
            return;
        }
        interfaceC1162204ZtNn1.setValue(Boolean.FALSE);
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final void LJJIJLIJ() {
        Object obj;
        boolean zIsSubStream;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> reset;
        DataCenter dataCenter = getDataCenter();
        SubStreamState subStreamState = null;
        if (dataCenter != null) {
            obj = dataCenter.get("cmd_current_sub_camera_state");
        } else {
            obj = null;
        }
        if (obj instanceof SubStreamState) {
            subStreamState = (SubStreamState) obj;
        }
        if (subStreamState != null) {
            zIsSubStream = subStreamState.isSubStream();
        } else {
            zIsSubStream = false;
        }
        ILivePlayerClient currentClient = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient != null) {
            ILivePlayerVRController.LLLLIIL.getClass();
            currentClient.setVrDirectMode(C1659906Ve.LIZIZ);
        }
        ILivePlayerClient currentClient2 = LivePlatformPlayerManager.getCurrentClient();
        if (currentClient2 != null && (eventHub = currentClient2.getEventHub()) != null && (reset = eventHub.getReset()) != null) {
            reset.observe(this, new AObjectS143S0100000_3(this, 82));
        }
        boolean z = true;
        UIUtils.setClickListener(true, this.w, new ACListenerS6S0110000_2(this, zIsSubStream, 12));
        UIUtils.setClickListener(true, this.x, new ACListenerS6S0110000_2(this, zIsSubStream, 13));
        UIUtils.setClickListener(true, this.v, new ACListenerS40S0100000_2(this, 594));
        UIUtils.setClickListener(true, this.F, new ACListenerS6S0110000_2(this, zIsSubStream, 14));
        DataCenter dataCenter2 = getDataCenter();
        if (dataCenter2 != null) {
            dataCenter2.observe("data_is_portrait", new AObserverS237S0100000_3(this, 8));
        }
        View view = this.w;
        if (view != null) {
            ((ArrayList) this.L).add(new C06VK(new WeakReference(view), false));
        }
        ImageView imageView = this.x;
        if (imageView != null) {
            ((ArrayList) this.L).add(new C06VK(new WeakReference(imageView), false));
        }
        View view2 = this.v;
        if (view2 != null) {
            ((ArrayList) this.L).add(new C06VK(new WeakReference(view2), false));
        }
        View view3 = this.B;
        if (view3 != null) {
            ((ArrayList) this.L).add(new C06VK(new WeakReference(view3), false));
        }
        VrAudienceCursorView vrAudienceCursorView = this.A;
        if (vrAudienceCursorView != null) {
            ((ArrayList) this.L).add(new C06VK(new WeakReference(vrAudienceCursorView), true));
        }
        ImageView imageView2 = this.y;
        if (imageView2 != null) {
            ((ArrayList) this.L).add(new C06VK(new WeakReference(imageView2), false));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS6S0110000_2(this, zIsSubStream, 10));
        }
        ImageView imageView3 = this.z;
        if (imageView3 != null) {
            ((ArrayList) this.L).add(new C06VK(new WeakReference(imageView3), false));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView3, new ACListenerS6S0110000_2(this, zIsSubStream, 11));
        }
        ImageView imageView4 = this.F;
        if (imageView4 != null) {
            if (!VrUtils.LJJI()) {
                imageView4.setVisibility(8);
            }
            ((ArrayList) this.L).add(new C06VK(new WeakReference(imageView4), false));
        }
        VrAudienceCursorView vrAudienceCursorView2 = this.A;
        if (vrAudienceCursorView2 != null) {
            vrAudienceCursorView2.getDragPosFilters().put("sensorBtn", new ALambdaS887S0100000_3(this, 437));
            vrAudienceCursorView2.getLandingPosFilters().put("sensorBtn", new ALambdaS887S0100000_3(this, 438));
        }
        VrAudienceCursorView vrAudienceCursorView3 = this.A;
        if (vrAudienceCursorView3 != null) {
            vrAudienceCursorView3.getDragPosFilters().put("exitBtn", new ALambdaS887S0100000_3(this, 439));
            vrAudienceCursorView3.getLandingPosFilters().put("exitBtn", new ALambdaS887S0100000_3(this, 440));
        }
        VrUtils.LIZ.getClass();
        if (VrUtils.LJ != 0) {
            z = false;
        }
        LJJJJLI(z, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x02b2  */
    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            Method dump skipped, instructions count: 696
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.tetris.vr.VrModeAudienceTetris.onCreate():void");
    }

    public final void LJJJJ(Function2<? super Float, ? super Float, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        View view = this.v;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, new int[2]);
            block.invoke(Float.valueOf((r1[0] - LayoutParamExtensionsKt.LJI(view)) - LayoutParamExtensionsKt.LJFF(view)), Float.valueOf(view.getMeasuredHeight() + LayoutParamExtensionsKt.LJII(view)));
        }
    }

    public final void LJJJIL(Function2<? super Float, ? super Float, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        View viewLJJIJIIJIL = LJJIJIIJIL();
        Intrinsics.checkNotNull(viewLJJIJIIJIL, "null cannot be cast to non-null type android.view.ViewGroup");
        C0QIG.LIZ((ViewGroup) viewLJJIJIIJIL, this.z, this.K);
        block.invoke(Float.valueOf(this.K.left - UIUtils.dip2Px(LJJIJIIJI().LIZ, 8.0f)), Float.valueOf(this.K.top - UIUtils.dip2Px(LJJIJIIJI().LIZ, 8.0f)));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        boolean zBooleanValue;
        KVData kVData = (KVData) obj;
        if (kVData != null && (key = kVData.getKey()) != null && key.hashCode() == -1122045708 && key.equals("data_hide_screen") && SettingKeyUtils.LJI() && SettingKeyUtils.LJFF()) {
            LJJJJLL();
            if (VrUtils.LJII(getDataCenter())) {
                LJJJJJL();
            }
            C06VI c06vi = this.H;
            if (c06vi != null) {
                Boolean bool = (Boolean) kVData.getData();
                if (bool != null) {
                    zBooleanValue = bool.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                c06vi.ok(zBooleanValue);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.layer.core.tetris.Tetris
    public final View LJJIIZ(C1699506eM inflater) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
            i = R.layout.__res_0x7f0d3edd;
        } else {
            i = R.layout.__res_0x7f0d3edc;
        }
        View viewLIZJ = inflater.LIZJ(i);
        this.v = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.close);
        this.w = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.h14);
        this.x = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.h15);
        this.z = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.sll);
        this.y = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.slk);
        this.A = (VrAudienceCursorView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id._42c_res_0x7f0ac91f);
        this.B = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.nt__res_0x7f0a5caa);
        this.C = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.h16);
        this.D = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.h15);
        this.E = (RecenterGuideView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.vjx);
        this.F = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZJ, R.id.db3);
        VrAudienceCursorView vrAudienceCursorView = this.A;
        if (vrAudienceCursorView != null) {
            vrAudienceCursorView.setDataCenter(getDataCenter());
        }
        return viewLIZJ;
    }

    public final void LJJJJJ(int i) {
        String str;
        String str2;
        String str3;
        Long lValueOf;
        Room room;
        String ownerUserIdString;
        Room room2;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        if (!this.f6340O) {
            return;
        }
        String strValueOf = String.valueOf(VrUtils.LJIIIZ(getDataCenter()));
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map4 = new HashMap();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str4 = "";
        if (filter == null || (map3 = filter.getMap()) == null || (str = map3.get("action_type")) == null) {
            str = "";
        }
        if (filter == null || (map2 = filter.getMap()) == null || (str2 = map2.get("enter_from_merge")) == null) {
            str2 = "";
        }
        if (filter == null || (map = filter.getMap()) == null || (str3 = map.get("enter_method")) == null) {
            str3 = "";
        }
        map4.put("enter_from_merge", str2);
        map4.put("enter_method", str3);
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null && (room2 = DataCenterExtensionsKt.room(dataCenter)) != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        map4.put("room_id", String.valueOf(lValueOf));
        DataCenter dataCenter2 = getDataCenter();
        if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null && (ownerUserIdString = room.getOwnerUserIdString()) != null) {
            str4 = ownerUserIdString;
        }
        map4.put("anchor_id", str4);
        map4.put("action_type", str);
        long j = this.N;
        if (j > 0) {
            map4.put("duration", String.valueOf(jCurrentTimeMillis - j));
        }
        map4.put("leave_type", String.valueOf(i));
        map4.put("screen_direction", strValueOf);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_vr_paly_duration", map4, new Object[0]);
    }

    public final void LJJJJLI(boolean z, boolean z2) {
        int i;
        String str;
        int i2;
        if (z) {
            if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
                i2 = R.drawable.__res_0x7f0872bb;
            } else {
                i2 = R.drawable.__res_0x7f086c1d;
            }
            ImageView imageView = this.y;
            if (imageView != null) {
                imageView.setImageDrawable(LJJIJIIJI().LIZ.getResources().getDrawable(i2));
            }
            if (SettingKeyUtils.LJI()) {
                SettingKeyUtils.LJII();
            }
            if (z2) {
                ToastUtil.centerToast("可通过转动手机切换视角", 0);
            }
        } else {
            if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
                i = R.drawable.__res_0x7f0872be;
            } else {
                i = R.drawable.__res_0x7f086c1b;
            }
            ImageView imageView2 = this.y;
            if (imageView2 != null) {
                imageView2.setImageDrawable(LJJIJIIJI().LIZ.getResources().getDrawable(i));
            }
            if (SettingKeyUtils.LJI() && SettingKeyUtils.LJII()) {
                str = "视角已固定";
            } else {
                str = "视角已固定，拖动屏幕切换视角";
            }
            if (z2) {
                ToastUtil.centerToast(str, 0);
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("vr_sensor_open", z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.tet.vr.vrm", "rvrsen1op", "org/json/JSONException", ProfileManager.VERSION);
        }
        LiveTraceLogger.inst().LJIIL("LiveVRMonitor_live_play", jSONObject);
    }

    public final void LJJJJI(String iconType, Map customParam, boolean z) {
        String str;
        String str2;
        InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        Intrinsics.checkNotNullParameter(customParam, "customParam");
        HashMap map = new HashMap();
        C059H.LIZ(getDataCenter(), map, true);
        map.put("vr_icon_type", iconType);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("is_original_vr", str);
        C06VI c06vi = this.H;
        if (c06vi != null && (interfaceC1162204ZtAw0 = c06vi.aw0()) != null && interfaceC1162204ZtAw0.getValue().booleanValue()) {
            str2 = "on";
        } else {
            str2 = "off";
        }
        map.put("gyroscope_state", str2);
        map.putAll(customParam);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_vrmodel_toolbar_click", map, new Object[0]);
    }
}
