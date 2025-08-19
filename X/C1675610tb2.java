package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.StickerWidgetDegradeExpr;
import com.ss.android.ugc.aweme.poi.widget.BubbleLayout;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.common.lynx.LynxFontLoader;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import defpackage.v2;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0tb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675610tb2 extends FrameLayout implements InterfaceC1665500tKj {
    public InteractStickerStruct a;
    public Aweme b;
    public InteractStickerParams c;
    public InterfaceC1666970tN6 d;
    public InteractSceneType e;
    public String f;
    public boolean g;
    public C0LIK h;
    public final Lazy i;
    public PopupWindow j;
    public final int k;
    public MotionEvent l;

    /* renamed from: m, reason: collision with root package name */
    public MotionEvent f3630m;
    public final TransmitHandler n;
    public final RunnableC1667880tOZ o;
    public final RunnableC1667870tOY p;
    public View q;

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.a;
    }

    private final C1675670tb8 getOnExitDetailFeedListener() {
        return (C1675670tb8) this.i.getValue();
    }

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
        LJI(this.o);
        PopupWindow popupWindow = this.j;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        return layoutParams;
    }

    private final String getBubbleTitle() {
        String str;
        String str2;
        VideoShareInfoStruct videoShareInfoStruct;
        InteractStickerStruct interactStickerStruct = this.a;
        if (interactStickerStruct != null && (videoShareInfoStruct = interactStickerStruct.postShareInfo) != null) {
            str = videoShareInfoStruct.extra;
        } else {
            str = null;
        }
        String strLJ = LJ(str);
        if (this.g) {
            C0LIK c0lik = this.h;
            if (c0lik == null || (str2 = c0lik.LIZJ) == null) {
                return "";
            }
            return str2;
        }
        if (!TextUtils.isEmpty(strLJ)) {
            return strLJ;
        }
        return this.f;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String getJumpToAid() {
        /*
            r6 = this;
            java.lang.String r5 = "1"
            r4 = 0
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r6.a     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L2d
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r0.postShareInfo     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L2d
            java.lang.String r0 = r0.extra     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L2d
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L5b
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r0 = "jumpUrl"
            java.lang.String r3 = r1.optString(r0)     // Catch: java.lang.Throwable -> L5b
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r6.a     // Catch: java.lang.Throwable -> L5b
            r2 = 0
            if (r0 == 0) goto L29
            int r1 = r0.getType()     // Catch: java.lang.Throwable -> L5b
            r0 = 23
            if (r1 != r0) goto L29
            r0 = 1
            goto L2a
        L29:
            r0 = 0
        L2a:
            if (r0 == 0) goto L2d
            goto L2f
        L2d:
            r1 = r4
            goto L55
        L2f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Throwable -> L5b
            java.lang.String r1 = "detail"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.contains$default(r3, r1, r2, r0, r4)     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r6.a     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L59
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r0.postShareInfo     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L59
            java.lang.String r0 = r0.shareFromType     // Catch: java.lang.Throwable -> L5b
        L45:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r6.a     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L2d
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r0.postShareInfo     // Catch: java.lang.Throwable -> L5b
            if (r0 == 0) goto L2d
            java.lang.String r1 = r0.shareFromKey     // Catch: java.lang.Throwable -> L5b
        L55:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L5b
            goto L6c
        L59:
            r0 = r4
            goto L45
        L5b:
            r3 = move-exception
            java.lang.String r2 = "gjutaid"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "c.s.a.u.aw.for1.ent.ForwardInteractStickerView"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r5)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r1)
        L6c:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L73
            r1 = r4
        L73:
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L82
            com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r0 = r6.a
            if (r0 == 0) goto L81
            com.ss.ugc.aweme.VideoShareInfoStruct r0 = r0.videoShareInfo
            if (r0 == 0) goto L81
            java.lang.String r4 = r0.awemeId
        L81:
            return r4
        L82:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675610tb2.getJumpToAid():java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01e2 A[Catch: Exception -> 0x0217, TryCatch #6 {Exception -> 0x0217, blocks: (B:102:0x01dc, B:104:0x01e2, B:106:0x01e6, B:109:0x01ec, B:111:0x0202, B:101:0x01d5, B:94:0x019c, B:96:0x01ac, B:97:0x01b4, B:99:0x01ba), top: B:236:0x019c, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ea  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0202 A[Catch: Exception -> 0x0217, TRY_LEAVE, TryCatch #6 {Exception -> 0x0217, blocks: (B:102:0x01dc, B:104:0x01e2, B:106:0x01e6, B:109:0x01ec, B:111:0x0202, B:101:0x01d5, B:94:0x019c, B:96:0x01ac, B:97:0x01b4, B:99:0x01ba), top: B:236:0x019c, inners: #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016f A[Catch: Exception -> 0x0219, TRY_ENTER, TryCatch #5 {Exception -> 0x0219, blocks: (B:75:0x0135, B:77:0x0155, B:78:0x0157, B:83:0x0162, B:86:0x016f, B:88:0x017b, B:90:0x017f, B:93:0x0185), top: B:235:0x0097 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ac A[Catch: Exception -> 0x01d4, TryCatch #8 {Exception -> 0x01d4, blocks: (B:94:0x019c, B:96:0x01ac, B:97:0x01b4, B:99:0x01ba), top: B:236:0x019c, outer: #6 }] */
    /* JADX WARN: Type inference failed for: r8v5, types: [com.bytedance.router.SmartRoute] */
    /* JADX WARN: Type inference failed for: r8v6, types: [com.bytedance.router.SmartRoute] */
    /* JADX WARN: Type inference failed for: r8v7, types: [com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            Method dump skipped, instructions count: 950
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675610tb2.LIZ():void");
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
        View view = this.q;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (StickerWidgetDegradeExpr.LIZ()) {
            super.setVisibility(0);
        } else {
            super.setVisibility(i);
        }
    }

    public final String LJ(String str) {
        try {
            String strOptString = new JSONObject(str).optString("jumpTitle");
            Intrinsics.checkNotNull(strOptString);
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.ent.ForwardInteractStickerView", "pabubtitfj", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public final void LJI(Runnable runnable) {
        try {
            QmiHandler.removeCallbacks2(this.n, runnable);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.for1.ent.ForwardInteractStickerView", "remcal1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.InterfaceC1665500tKj
    public final void X9(boolean z) {
        C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
        if (c1093580eSH.LIZLLL().isContinuePlayEnable(this.b, null) && !z) {
            c1093580eSH.LIZLLL().removePlayRecord(this.b);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0tOY] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0tOZ] */
    public C1675610tb2(Context context) {
        super(context, null, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = InteractSceneType.VIEW;
        this.f = "";
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 462));
        this.k = 10000;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ForwardInteractStickerView_<init>_handler");
        this.n = transmitHandler;
        this.o = new Runnable() { // from class: X.0tOZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1675610tb2 c1675610tb2 = this.a;
                c1675610tb2.LIZLLL(c1675610tb2.l);
            }
        };
        this.p = new Runnable() { // from class: X.0tOY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1666960tN5 interfaceC1666960tN5;
                C1675610tb2 c1675610tb2 = this.a;
                if (c1675610tb2.e == InteractSceneType.VIEW) {
                    return;
                }
                InteractStickerParams interactStickerParams = c1675610tb2.c;
                if (interactStickerParams != null && (interfaceC1666960tN5 = interactStickerParams.LJIILJJIL) != null) {
                    interfaceC1666960tN5.LIZJ();
                }
                C1675610tb2 c1675610tb22 = this.a;
                c1675610tb22.LIZLLL(c1675610tb22.l);
            }
        };
        int scaledDoubleTapSlop = ViewConfiguration.get(context).getScaledDoubleTapSlop();
        this.k = scaledDoubleTapSlop * scaledDoubleTapSlop;
        if (!ABManager.getInstance().getBooleanValue(true, "quick_share_fix_font_memory_leak", 31744, true)) {
            LynxFontLoader.LIZ.LIZ(context);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(!SettingsManager.getInstance().getBooleanValue("forward_post_lynx_debug_click", false));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.ent.ForwardInteractStickerView", "com_ss_android_ugc_aweme_forward_entrance_ForwardInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(String str) {
        String aid;
        String authorUid;
        String str2;
        String str3;
        Map<? extends String, ? extends String> mapLIZ;
        C1665280tKN c1665280tKN;
        String str4;
        VideoShareInfoStruct videoShareInfoStruct;
        VideoShareInfoStruct videoShareInfoStruct2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = this.b;
        String str5 = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.b;
        Integer num = null;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, "lynx");
        InteractStickerStruct interactStickerStruct = this.a;
        if (interactStickerStruct == null || (videoShareInfoStruct2 = interactStickerStruct.postShareInfo) == null || (str2 = videoShareInfoStruct2.shareFromKey) == null) {
            str2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("share_from_key", str2);
        InteractStickerStruct interactStickerStruct2 = this.a;
        if (interactStickerStruct2 == null || (videoShareInfoStruct = interactStickerStruct2.postShareInfo) == null || (str3 = videoShareInfoStruct.shareFromType) == null) {
            str3 = "";
        }
        eventMapBuilderNewBuilder.appendParam("share_from_type", str3);
        InteractStickerParams interactStickerParams = this.c;
        if (interactStickerParams != null && (c1665280tKN = interactStickerParams.LJIJI) != null && (str4 = c1665280tKN.LIZ) != null) {
            str5 = str4;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str5);
        InteractStickerStruct interactStickerStruct3 = this.a;
        if (interactStickerStruct3 != null) {
            mapLIZ = C0L9F.LIZ(interactStickerStruct3);
        } else {
            mapLIZ = null;
        }
        eventMapBuilderNewBuilder.appendParam(mapLIZ);
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            num = aweme3.categoryDa;
        }
        eventMapBuilderNewBuilder.appendParam("category_da", num);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.forward.entrance.ForwardInteractStickerView", "com.ss.android.ugc.aweme.forward.entrance.ForwardInteractStickerView", "mobShareBubbleEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent event) {
        float x;
        InterfaceC1666960tN5 interfaceC1666960tN5;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getActionMasked() == 0) {
            LJFF(this.o, 200L);
            LJFF(this.p, 400L);
            MotionEvent motionEvent = this.f3630m;
            if (motionEvent != null && this.l != null && event.getEventTime() - motionEvent.getEventTime() <= 100) {
                float rawX = motionEvent.getRawX() - event.getRawX();
                float rawY = motionEvent.getRawY() - event.getRawY();
                if ((rawX * rawX) + (rawY * rawY) < this.k) {
                    LJI(this.p);
                    if (this.e != InteractSceneType.VIEW) {
                        S9();
                        InteractStickerParams interactStickerParams = this.c;
                        if (interactStickerParams != null && (interfaceC1666960tN5 = interactStickerParams.LJIILJJIL) != null) {
                            InteractStickerStruct interactStickerStruct = this.a;
                            if (interactStickerStruct != null) {
                                interactStickerStruct.getType();
                            }
                            interfaceC1666960tN5.handleDoubleClick(event);
                        }
                    }
                    LJI(this.o);
                }
            }
            this.l = MotionEvent.obtain(event);
        } else if (event.getActionMasked() == 1) {
            this.f3630m = MotionEvent.obtain(event);
            LJI(this.p);
        } else if (event.getActionMasked() == 2) {
            MotionEvent motionEvent2 = this.l;
            float y = 0.0f;
            if (motionEvent2 != null) {
                x = motionEvent2.getX();
            } else {
                x = 0.0f;
            }
            MotionEvent motionEvent3 = this.l;
            if (motionEvent3 != null) {
                y = motionEvent3.getY();
            }
            if (Math.abs(event.getX() - x) > 5.0f || Math.abs(event.getY() - y) > 5.0f) {
                LJI(this.p);
            }
        } else {
            LJI(this.p);
        }
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, event, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.ent.ForwardInteractStickerView", "com_ss_android_ugc_aweme_forward_entrance_ForwardInteractStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String str) {
        String str2;
        String aid;
        String str3;
        C1665280tKN c1665280tKN;
        VideoShareInfoStruct videoShareInfoStruct;
        try {
            InteractStickerStruct interactStickerStruct = this.a;
            String authorUid = null;
            if (interactStickerStruct != null && (videoShareInfoStruct = interactStickerStruct.postShareInfo) != null) {
                str2 = videoShareInfoStruct.extra;
            } else {
                str2 = null;
            }
            JSONObject jSONObject = new JSONObject(str2);
            String strOptString = jSONObject.optString("roomId");
            if (strOptString == null) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Aweme aweme = this.b;
            String str4 = "";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            Aweme aweme2 = this.b;
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            }
            eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
            eventMapBuilderNewBuilder.appendParam("share_room_id", strOptString);
            String strOptString2 = jSONObject.optString("authorUid");
            if (strOptString2 == null) {
                strOptString2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("share_anchor_id", strOptString2);
            InteractStickerParams interactStickerParams = this.c;
            if (interactStickerParams == null || (c1665280tKN = interactStickerParams.LJIJI) == null || (str3 = c1665280tKN.LIZ) == null) {
                str3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str3);
            eventMapBuilderNewBuilder.appendParam("share_type", "live");
            String strOptString3 = jSONObject.optString("enterMethod");
            if (strOptString3 == null) {
                strOptString3 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_method", strOptString3);
            String strOptString4 = jSONObject.optString("enterFromMerge");
            if (strOptString4 != null) {
                str4 = strOptString4;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str4);
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
            if (!(!mapCreateReportParams.isEmpty())) {
                PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
            }
            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                if (entry.getValue() != null) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), String.valueOf(entry.getValue()));
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.forward.entrance.ForwardInteractStickerView", "com.ss.android.ugc.aweme.forward.entrance.ForwardInteractStickerView", "mobLiveBubbleEvent", "(Ljava/lang/String;)V", "0");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.for1.ent.ForwardInteractStickerView", "mlivbube", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LIZLLL(MotionEvent motionEvent) {
        long eventTime;
        long eventTime2;
        String str;
        InterfaceC1666960tN5 interfaceC1666960tN5;
        InterfaceC1666960tN5 interfaceC1666960tN52;
        String str2;
        VideoShareInfoStruct videoShareInfoStruct;
        String str3;
        VideoShareInfoStruct videoShareInfoStruct2;
        if (motionEvent == null) {
            return;
        }
        MotionEvent motionEvent2 = this.f3630m;
        if (motionEvent2 != null) {
            eventTime = motionEvent2.getEventTime();
        } else {
            eventTime = Long.MAX_VALUE;
        }
        MotionEvent motionEvent3 = this.l;
        if (motionEvent3 != null) {
            eventTime2 = motionEvent3.getEventTime();
        } else {
            eventTime2 = 0;
        }
        long j = eventTime - eventTime2;
        if (0 <= j && j < 201) {
            InteractStickerStruct interactStickerStruct = this.a;
            if (interactStickerStruct != null && (videoShareInfoStruct2 = interactStickerStruct.postShareInfo) != null) {
                str = videoShareInfoStruct2.extra;
            } else {
                str = null;
            }
            String strLJ = LJ(str);
            if (this.g) {
                C0LIK c0lik = this.h;
                if (c0lik != null) {
                    if (c0lik.LIZ) {
                        str3 = c0lik.LIZJ;
                    } else {
                        return;
                    }
                } else {
                    str3 = null;
                }
                if (TextUtils.isEmpty(str3)) {
                    return;
                }
            }
            if (!this.g) {
                InteractStickerStruct interactStickerStruct2 = this.a;
                if (interactStickerStruct2 != null && (videoShareInfoStruct = interactStickerStruct2.videoShareInfo) != null) {
                    str2 = videoShareInfoStruct.authorName;
                } else {
                    str2 = null;
                }
                if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(strLJ)) {
                    return;
                }
            }
            if (this.e == InteractSceneType.VIEW) {
                return;
            }
            final float rawX = motionEvent.getRawX();
            final float rawY = motionEvent.getRawY();
            C1093580eSH c1093580eSH = C1093580eSH.LIZIZ;
            if (!c1093580eSH.getCommonService().LIZIZ(this.b)) {
                PopupWindow popupWindow = this.j;
                if (popupWindow != null && popupWindow.isShowing()) {
                    InteractStickerParams interactStickerParams = this.c;
                    if (interactStickerParams != null && (interfaceC1666960tN52 = interactStickerParams.LJIILJJIL) != null) {
                        InteractStickerStruct interactStickerStruct3 = this.a;
                        if (interactStickerStruct3 != null) {
                            interactStickerStruct3.getType();
                        }
                        interfaceC1666960tN52.LIZIZ(this, this.a, false);
                    }
                    PopupWindow popupWindow2 = this.j;
                    if (popupWindow2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                    }
                } else {
                    InteractStickerParams interactStickerParams2 = this.c;
                    if (interactStickerParams2 != null && (interfaceC1666960tN5 = interactStickerParams2.LJIILJJIL) != null) {
                        InteractStickerStruct interactStickerStruct4 = this.a;
                        if (interactStickerStruct4 != null) {
                            interactStickerStruct4.getType();
                        }
                        interfaceC1666960tN5.LIZIZ(this, this.a, true);
                    }
                    InterfaceC1666970tN6 interfaceC1666970tN6 = this.d;
                    if (interfaceC1666970tN6 != null) {
                        interfaceC1666970tN6.LIZ();
                    }
                    final BubbleLayout bubbleLayout = new BubbleLayout(getContext());
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                    LinearLayout linearLayout = new LinearLayout(getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
                    linearLayout.setOrientation(0);
                    DmtTextView dmtTextView = new DmtTextView(getContext());
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f060095));
                    dmtTextView.setTextSize(13.0f);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView, new LinearLayout.LayoutParams(-2, -2));
                    dmtTextView.setMaxLines(1);
                    dmtTextView.setGravity(16);
                    dmtTextView.setText(getBubbleTitle());
                    TextPaint paint = dmtTextView.getPaint();
                    if (paint != null) {
                        paint.setFakeBoldText(true);
                    }
                    AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getContext(), null);
                    autoRTLImageView.setImageResource(R.drawable.__res_0x7f084dfd);
                    linearLayout.addView(dmtTextView);
                    linearLayout.addView(autoRTLImageView);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 2250));
                    bubbleLayout.addView(linearLayout);
                    bubbleLayout.measure(0, 0);
                    bubbleLayout.o = (bubbleLayout.getMeasuredWidth() / 2.0f) + UIUtils.dip2Px(getContext(), 7.0f);
                    bubbleLayout.p = 3;
                    final PopupWindow popupWindow3 = new PopupWindow(bubbleLayout, -2, -2);
                    TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0tb3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow3, this, 51, (int) (((int) rawX) - (bubbleLayout.getMeasuredWidth() / 2.0f)), (int) ((((int) rawY) - bubbleLayout.getMeasuredHeight()) - UIUtils.dip2Px(this.getContext(), 56.0f)));
                            C1675610tb2 c1675610tb2 = this;
                            c1675610tb2.LIZJ("share_to_story_show_jump_bubble");
                            c1675610tb2.LIZIZ("livesdk_live_show");
                        }
                    });
                    this.j = popupWindow3;
                    c1093580eSH.LIZLLL().tryPreloadIfNotCached(getJumpToAid());
                }
            }
            C0LIK c0lik2 = this.h;
            if (c0lik2 == null) {
                return;
            }
            c0lik2.LIZIZ();
        }
    }

    public final void LJFF(Runnable runnable, long j) {
        try {
            Result.m1866constructorimpl(Boolean.valueOf(this.n.postDelayed(runnable, j)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.for1.ent.ForwardInteractStickerView", "podel1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03aa A[PHI: r16
      0x03aa: PHI (r16v4 float) = (r16v3 float), (r16v5 float) binds: [B:148:0x03a7, B:139:0x034c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0184  */
    /* JADX WARN: Type inference failed for: r0v162 */
    /* JADX WARN: Type inference failed for: r0v163, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r0v203 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v12, types: [android.view.View, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v15 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r19v0, types: [X.0tb2, android.view.View, android.view.ViewGroup] */
    @Override // X.InterfaceC1665500tKj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void W9(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct r20, com.ss.android.ugc.aweme.sticker.InteractStickerParams r21, com.ss.android.ugc.aweme.base.InteractSceneType r22, com.ss.android.ugc.aweme.feed.model.Aweme r23, X.InterfaceC1666970tN6 r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1675610tb2.W9(com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct, com.ss.android.ugc.aweme.sticker.InteractStickerParams, com.ss.android.ugc.aweme.base.InteractSceneType, com.ss.android.ugc.aweme.feed.model.Aweme, X.0tN6):void");
    }

    @Override // X.InterfaceC1665500tKj
    public final void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(container, "container");
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BaseInteractStickerView.kt: updatePosition] sticker position, 计算贴纸位置，type=");
        sb.append(struct.getType());
        sb.append("containerWidth=");
        sb.append(i);
        sb.append(", containerHeight=");
        sb.append(i2);
        sb.append(", marginLeft=");
        sb.append(containerPosition.LIZJ);
        sb.append(", marginTop=");
        sb.append(containerPosition.LIZLLL);
        ToolsLogUtil.d(c418520GMl, StringBuilderCache.release(sb));
        C1338990kq6.LIZIZ(this);
    }
}
