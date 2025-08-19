package com.bytedance.android.live.liveinteract.awemeplay.view;

import X.C0C4G;
import X.C0C4H;
import X.C0C4M;
import X.C0Q6W;
import X.C0XNL;
import X.C303080Bnb;
import X.C309360Bxj;
import X.C311550C3a;
import X.C311720C3r;
import X.C312220C5p;
import X.InterfaceC1162204Zt;
import X.InterfaceC311700C3p;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.awemeplay.model.VideoTab;
import com.bytedance.android.live.liveinteract.awemeplay.view.LiveVideoCommentSelectAwemePanelView;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveVideoCommentSelectAwemePanelView extends ConstraintLayout implements InterfaceC311700C3p, View.OnClickListener {
    public final boolean a;
    public C0C4G b;
    public List<VideoTab> c;
    public TabLayout d;
    public TabLayout e;
    public TextView f;
    public ViewPager g;
    public View h;
    public View i;
    public TextView j;
    public LiveDoubleColorBallAnimationView k;
    public ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public Fragment f5833m;
    public C0C4M n;
    public LinearLayout o;
    public LinearLayout p;
    public View q;
    public final CompositeDisposable r;
    public LiveDialog s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5834t;
    public Integer u;
    public final boolean v;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.r.dispose();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getCurrentTabType() {
        /*
            r4 = this;
            java.util.List<com.bytedance.android.live.liveinteract.awemeplay.model.VideoTab> r3 = r4.c
            r2 = 0
            if (r3 == 0) goto L25
            androidx.viewpager.widget.ViewPager r0 = r4.g
            if (r0 == 0) goto L2b
            int r1 = r0.getCurrentItem()
            if (r1 < 0) goto L26
        Lf:
            int r0 = r3.size()
            if (r1 >= r0) goto L26
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.liveinteract.awemeplay.model.VideoTab r0 = (com.bytedance.android.live.liveinteract.awemeplay.model.VideoTab) r0
            java.lang.Integer r0 = r0.getType()
        L1f:
            if (r0 == 0) goto L25
            int r2 = r0.intValue()
        L25:
            return r2
        L26:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r2)
            goto L1f
        L2b:
            r1 = 0
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.awemeplay.view.LiveVideoCommentSelectAwemePanelView.getCurrentTabType():int");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r.add(RxBus.LIZJ().LIZIZ(C312220C5p.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 64), 30)));
    }

    public void setCallback(C0C4M callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.n = callback;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            D1(this, view);
        } else {
            OperateMonitor.onClick(view, LiveVideoCommentSelectAwemePanelView.class.getName());
            D1(this, view);
        }
    }

    public final void E1(int i) {
        C0C4G c0c4g;
        MutableLiveData<VideoTab> mutableLiveData;
        List<VideoTab> list = this.c;
        if (list != null && (!list.isEmpty()) && i >= 0 && i < list.size() && (c0c4g = this.b) != null && (mutableLiveData = c0c4g.c) != null) {
            mutableLiveData.setValue(list.get(i));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.awemeplay.v.LiveVideoCommentSelectAwemePanelView", "com_bytedance_android_live_liveinteract_awemeplay_view_LiveVideoCommentSelectAwemePanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void H1(String action) {
        String ownerUserIdString;
        long roomId;
        IRoom value;
        IRoom value2;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room == null || (value2 = room.getValue()) == null || (ownerUserIdString = value2.getOwnerUserIdString()) == null) {
            ownerUserIdString = "";
        }
        InterfaceC1162204Zt<IRoom> room2 = C309360Bxj.LJIIJ().getRoom();
        if (room2 != null && (value = room2.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        Intrinsics.checkNotNullParameter(action, "action");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLJLLL(TalkRoomLogUtils.LJIILL(), linkedHashMap);
        linkedHashMap.put("anchor_id", ownerUserIdString);
        linkedHashMap.put("room_id", String.valueOf(roomId));
        C303080Bnb.LIZIZ(linkedHashMap);
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        linkedHashMap.put("action_type", action);
        MiddlewareLiveLogger.inst().sendLog("livesdk_video_comment_search_entry", linkedHashMap, new Object[0]);
    }

    public static void D1(LiveVideoCommentSelectAwemePanelView liveVideoCommentSelectAwemePanelView, View view) {
        Integer numValueOf;
        MutableLiveData<C0C4H> mutableLiveData;
        C0C4H value;
        liveVideoCommentSelectAwemePanelView.getClass();
        String simpleName = null;
        try {
            if (view != null) {
                numValueOf = Integer.valueOf(view.getId());
                if (numValueOf != null) {
                    if (numValueOf.intValue() == R.id._1f__res_0x7f0ab2bb) {
                        C0C4G c0c4g = liveVideoCommentSelectAwemePanelView.b;
                        if (c0c4g != null) {
                            c0c4g.Yk1(C311550C3a.LIZ);
                        }
                    } else if (numValueOf.intValue() == R.id.zqo) {
                        C0C4G c0c4g2 = liveVideoCommentSelectAwemePanelView.b;
                        if (c0c4g2 != null && (mutableLiveData = c0c4g2.b) != null && (value = mutableLiveData.getValue()) != null) {
                            C0C4G c0c4g3 = liveVideoCommentSelectAwemePanelView.b;
                            if (c0c4g3 != null) {
                                c0c4g3.Yk1(new C311720C3r(value, liveVideoCommentSelectAwemePanelView.getCurrentTabType()));
                            }
                        } else {
                            C0C4M c0c4m = liveVideoCommentSelectAwemePanelView.n;
                            if (c0c4m != null) {
                                c0c4m.LIZIZ();
                            }
                        }
                    }
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(liveVideoCommentSelectAwemePanelView.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                    return;
                }
                return;
            }
            numValueOf = null;
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.awemeplay.v.LiveVideoCommentSelectAwemePanelView", "com_bytedance_android_live_liveinteract_awemeplay_view_LiveVideoCommentSelectAwemePanelView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.xh8) {
                C0C4M c0c4m2 = liveVideoCommentSelectAwemePanelView.n;
                if (c0c4m2 != null) {
                    c0c4m2.LJ();
                }
                H1("click");
            } else if (numValueOf.intValue() == R.id.xh7) {
                C0C4M c0c4m3 = liveVideoCommentSelectAwemePanelView.n;
                if (c0c4m3 != null) {
                    c0c4m3.LJ();
                }
                H1("click");
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveVideoCommentSelectAwemePanelView(Context context, boolean z) throws Resources.NotFoundException {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.r = new CompositeDisposable();
        boolean z2 = true;
        this.v = true;
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d37f4, this);
        setBackgroundResource(R.color.white);
        if (!z && !((Boolean) C0Q6W.q2.getValue(null, C0Q6W.LIZ[404])).booleanValue()) {
            z2 = false;
        }
        this.v = z2;
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0v7_res_0x7f0aaef3);
        if (z) {
            this.d = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ga_res_0x7f0ab2be);
            this.e = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1f__res_0x7f0ab2bd);
            View view = this.q;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIJI(view);
            }
            this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xh8);
            this.p = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xh7);
        } else {
            this.d = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1f__res_0x7f0ab2bd);
            this.e = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1ga_res_0x7f0ab2be);
            this.o = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xh7);
            this.p = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xh8);
        }
        TabLayout tabLayout = this.e;
        if (tabLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(tabLayout);
        }
        LinearLayout linearLayout = this.p;
        if (linearLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(linearLayout);
        }
        TabLayout tabLayout2 = this.d;
        if (tabLayout2 != null) {
            UtilityKotlinExtentionsKt.LJIL(tabLayout2);
        }
        LinearLayout linearLayout2 = this.o;
        if (linearLayout2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(linearLayout2);
        }
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1gb_res_0x7f0ab2bf);
        this.g = viewPager;
        if (viewPager != null) {
            viewPager.setOffscreenPageLimit(4);
        }
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1f__res_0x7f0ab2ba);
        this.k = (LiveDoubleColorBallAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1f9_res_0x7f0ab2b9);
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1f__res_0x7f0ab2bc);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1f__res_0x7f0ab2bb);
        this.l = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zqo);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._01i_res_0x7f0aafce);
        TextView textView = this.j;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        }
        ViewPager viewPager2 = this.g;
        if (viewPager2 != null) {
            viewPager2.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0C4K
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    LiveVideoCommentSelectAwemePanelView liveVideoCommentSelectAwemePanelView = this.a;
                    if (liveVideoCommentSelectAwemePanelView.f5834t) {
                        liveVideoCommentSelectAwemePanelView.E1(i);
                    } else {
                        liveVideoCommentSelectAwemePanelView.u = Integer.valueOf(i);
                    }
                }
            });
        }
        if (z) {
            ImageView imageView = this.l;
            if (imageView != null) {
                UtilityKotlinExtentionsKt.LJIJI(imageView);
            }
            ImageView imageView2 = this.l;
            if (imageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, null);
                return;
            }
            return;
        }
        if (z2) {
            ImageView imageView3 = this.l;
            if (imageView3 != null) {
                imageView3.setBackgroundResource(R.drawable.__res_0x7f087263);
            }
            ImageView imageView4 = this.l;
            if (imageView4 == null) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView4, new ACListenerS42S0100000_4(this, 22));
            return;
        }
        ImageView imageView5 = this.l;
        if (imageView5 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView5, this);
    }
}
