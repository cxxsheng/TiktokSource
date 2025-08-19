package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.InteractSceneType;
import com.ss.android.ugc.aweme.base.InteractStickerContainer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.widget.BubbleLayout;
import com.ss.android.ugc.aweme.setting.StickersContainerUnify;
import com.ss.android.ugc.aweme.sticker.InteractStickerParams;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0tN1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1666920tN1 extends View implements InterfaceC1665500tKj {
    public InteractStickerStruct a;
    public InteractStickerParams b;
    public Aweme c;
    public InteractSceneType d;
    public PopupWindow e;
    public InterfaceC1666970tN6 f;
    public MotionEvent g;
    public MotionEvent h;
    public final int i;
    public final int j;
    public final TransmitHandler k;
    public final RunnableC1666950tN4 l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1666940tN3 f3603m;

    public abstract void LIZJ();

    public void LIZLLL() {
    }

    public abstract void LJ();

    @Override // X.InterfaceC1665500tKj
    public final void T9() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void U9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public void X9(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final ViewGroup.LayoutParams Z9() {
        return null;
    }

    @Override // X.InterfaceC1665500tKj
    public final void aa(boolean z) {
    }

    @Override // X.InterfaceC1665500tKj
    public final void clearData() {
    }

    public abstract String getBubbleTitle();

    @Override // X.InterfaceC1665500tKj
    public final void onDestroy() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onPause() {
    }

    @Override // X.InterfaceC1665500tKj
    public final void onRenderFirstFrame(String str) {
    }

    public void LIZIZ() {
        LIZJ();
    }

    @Override // X.InterfaceC1665500tKj
    public final void LJIILLIIL() {
        C1338990kq6.LIZIZ(this);
    }

    public final Aweme getAweme() {
        return this.c;
    }

    public final PopupWindow getBubbleWindow() {
        return this.e;
    }

    public final InterfaceC1666970tN6 getCallback() {
        return this.f;
    }

    public final InteractStickerStruct getData() {
        return this.a;
    }

    public final int getDebugBackgroundColor() {
        return this.i;
    }

    public final InteractStickerParams getInteractStickerParams() {
        return this.b;
    }

    public final InteractSceneType getSceneType() {
        return this.d;
    }

    @Override // X.InterfaceC1665500tKj
    public InteractStickerStruct getStruct() {
        return this.a;
    }

    @Override // X.InterfaceC1665500tKj
    public final void S9() {
        LJII(this.l);
        PopupWindow popupWindow = this.e;
        if (popupWindow != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
    }

    public View LIZ() {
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 4658));
        return linearLayout;
    }

    public final void setAweme(Aweme aweme) {
        this.c = aweme;
    }

    public final void setBubbleWindow(PopupWindow popupWindow) {
        this.e = popupWindow;
    }

    public final void setCallback(InterfaceC1666970tN6 interfaceC1666970tN6) {
        this.f = interfaceC1666970tN6;
    }

    public final void setData(InteractStickerStruct interactStickerStruct) {
        this.a = interactStickerStruct;
    }

    public void setDefaultPosition(InteractStickerContainer interactStickerContainer) {
        C1338990kq6.LIZ(this, interactStickerContainer);
    }

    public final void setInteractStickerParams(InteractStickerParams interactStickerParams) {
        this.b = interactStickerParams;
    }

    @Override // X.InterfaceC1665500tKj
    public final void ba(InteractStickerContainer container) {
        Intrinsics.checkNotNullParameter(container, "container");
    }

    public final void setSceneType(InteractSceneType interactSceneType) {
        Intrinsics.checkNotNullParameter(interactSceneType, "<set-?>");
        this.d = interactSceneType;
    }

    public final void LJII(Runnable runnable) {
        try {
            QmiHandler.removeCallbacks2(this.k, runnable);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.com.com131", "remcal1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        ABManager.getInstance().getBooleanValue(true, "interact_sticker_debug_switch", 31744, false);
    }

    public void LJFF(MotionEvent motionEvent) {
        long eventTime;
        long eventTime2;
        if (motionEvent == null) {
            return;
        }
        MotionEvent motionEvent2 = this.h;
        if (motionEvent2 != null) {
            eventTime = motionEvent2.getEventTime();
        } else {
            eventTime = Long.MAX_VALUE;
        }
        MotionEvent motionEvent3 = this.g;
        if (motionEvent3 != null) {
            eventTime2 = motionEvent3.getEventTime();
        } else {
            eventTime2 = 0;
        }
        long j = eventTime - eventTime2;
        if (0 > j || j >= 201 || this.d == InteractSceneType.VIEW) {
            return;
        }
        LJIIIIZZ(motionEvent.getRawX(), motionEvent.getRawY());
        LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0tN4] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0tN3] */
    public AbstractC1666920tN1(Context context) {
        super(context, null, -1);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = InteractSceneType.VIEW;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99ff94c2");
        new RectF();
        Paint paint = new Paint();
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00FFFF"));
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(5.0f);
        this.j = 10000;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommonInteractStickerView_<init>_handler");
        this.k = transmitHandler;
        this.l = new Runnable() { // from class: X.0tN4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AbstractC1666920tN1 abstractC1666920tN1 = this.a;
                abstractC1666920tN1.LJFF(abstractC1666920tN1.g);
            }
        };
        this.f3603m = new Runnable() { // from class: X.0tN3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1666960tN5 interfaceC1666960tN5;
                if (this.a.getSceneType() == InteractSceneType.VIEW) {
                    return;
                }
                InteractStickerParams interactStickerParams = this.a.getInteractStickerParams();
                if (interactStickerParams != null && (interfaceC1666960tN5 = interactStickerParams.LJIILJJIL) != null) {
                    interfaceC1666960tN5.LIZJ();
                }
                AbstractC1666920tN1 abstractC1666920tN1 = this.a;
                abstractC1666920tN1.LJFF(abstractC1666920tN1.g);
            }
        };
        int scaledDoubleTapSlop = ViewConfiguration.get(context).getScaledDoubleTapSlop();
        this.j = scaledDoubleTapSlop * scaledDoubleTapSlop;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1666920tN1.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void LJI(Runnable runnable, long j) {
        try {
            Result.m1866constructorimpl(Boolean.valueOf(this.k.postDelayed(runnable, j)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.st.com.com131", "podel1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public void LJIIIIZZ(final float f, final float f2) {
        InterfaceC1666960tN5 interfaceC1666960tN5;
        InterfaceC1666960tN5 interfaceC1666960tN52;
        PopupWindow popupWindow = this.e;
        if (popupWindow != null && popupWindow.isShowing()) {
            InteractStickerParams interactStickerParams = this.b;
            if (interactStickerParams != null && (interfaceC1666960tN52 = interactStickerParams.LJIILJJIL) != null) {
                InteractStickerStruct interactStickerStruct = this.a;
                if (interactStickerStruct != null) {
                    interactStickerStruct.getType();
                }
                interfaceC1666960tN52.LIZIZ(this, this.a, false);
            }
            PopupWindow popupWindow2 = this.e;
            if (popupWindow2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow2);
                return;
            }
            return;
        }
        InteractStickerParams interactStickerParams2 = this.b;
        if (interactStickerParams2 != null && (interfaceC1666960tN5 = interactStickerParams2.LJIILJJIL) != null) {
            InteractStickerStruct interactStickerStruct2 = this.a;
            if (interactStickerStruct2 != null) {
                interactStickerStruct2.getType();
            }
            interfaceC1666960tN5.LIZIZ(this, this.a, true);
        }
        InterfaceC1666970tN6 interfaceC1666970tN6 = this.f;
        if (interfaceC1666970tN6 != null) {
            interfaceC1666970tN6.LIZ();
        }
        final BubbleLayout bubbleLayout = new BubbleLayout(getContext());
        bubbleLayout.addView(LIZ());
        bubbleLayout.measure(0, 0);
        bubbleLayout.o = (bubbleLayout.getMeasuredWidth() / 2.0f) + UIUtils.dip2Px(getContext(), 7.0f);
        bubbleLayout.p = 3;
        final PopupWindow popupWindow3 = new PopupWindow(bubbleLayout, -2, -2);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0tN2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow3, this, 51, (int) (((int) f) - (bubbleLayout.getMeasuredWidth() / 2.0f)), (int) ((((int) f2) - bubbleLayout.getMeasuredHeight()) - UIUtils.dip2Px(this.getContext(), 56.0f)));
                this.LIZLLL();
            }
        });
        this.e = popupWindow3;
    }

    public void W9(InteractStickerStruct data, InteractStickerParams interactStickerParams, InteractSceneType interactSceneType, Aweme aweme, InterfaceC1666970tN6 callback) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(interactSceneType, "interactSceneType");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = data;
        this.b = interactStickerParams;
        this.c = aweme;
        this.f = callback;
        this.d = interactSceneType;
    }

    @Override // X.InterfaceC1665500tKj
    public void Y9(InteractStickerStruct struct, NormalTrackTimeStamp location, C1665620tKv containerPosition, InteractStickerContainer container, int i, int i2, Integer num) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(containerPosition, "containerPosition");
        Intrinsics.checkNotNullParameter(container, "container");
        float x = location.getX();
        float y = location.getY();
        float width = location.getWidth();
        float height = location.getHeight();
        if (StickersContainerUnify.useNewStickerPosition(struct)) {
            x = location.getGlobalX();
            y = location.getGlobalY();
            width = location.getGlobalW();
            height = location.getGlobalH();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        float f = i;
        layoutParams2.width = (int) (width * f);
        float f2 = i2;
        layoutParams2.height = (int) (height * f2);
        PointF pointF = new PointF(((f * x) + containerPosition.LIZJ) - (getLayoutParams().width / 2.0f), ((f2 * y) + containerPosition.LIZLLL) - (getLayoutParams().height / 2.0f));
        setX(pointF.x);
        setY(pointF.y);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, getLayoutParams());
        setRotation(location.getRotation());
        setVisibility(0);
    }
}
