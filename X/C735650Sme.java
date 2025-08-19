package X;

import Y.ACListenerS18S0300000_17;
import Y.AComparatorS55S0000000_1;
import Y.AObserverS247S0100000_17;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.state.BoundingViewState;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Sme, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735650Sme extends FrameLayout {
    public final C734710Sl8 a;
    public final MutableLiveData<BoundingViewState> b;
    public final boolean c;
    public final AObserverS247S0100000_17 d;
    public final TransmitHandler e;
    public final RunnableC735670Smg f;
    public final LinearLayout g;
    public final LinearLayout h;
    public BaseSticker i;

    public final MutableLiveData<BoundingViewState> getBoundingVisibilityState() {
        return this.b;
    }

    public final C734710Sl8 getCoordinateTransformer() {
        return this.a;
    }

    public final void LIZ() {
        QmiHandler.removeCallbacks2(this.e, this.f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        bringToFront();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.g);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.h);
        BaseSticker baseSticker = this.i;
        if (baseSticker != null) {
            setupBubbleContainer(baseSticker);
            this.e.postDelayed(this.f, PageSessionHandleDelay.DEFAULT);
        }
    }

    public final void setSticker(BaseSticker baseSticker) {
        this.i = baseSticker;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.bub.StickerBubbleView", "com_ss_android_ugc_tools_sticker_bubble_StickerBubbleView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setupBubbleListView(BaseSticker baseSticker) throws Throwable {
        LinearLayout.LayoutParams layoutParams;
        int i = 0;
        for (Object obj : baseSticker.a.LJJIJ) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InterfaceC735680Smh interfaceC735680Smh = (InterfaceC735680Smh) obj;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1e89, this, false);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_icon);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_text);
            imageView.setImageResource(interfaceC735680Smh.LIZ());
            textView.setText(interfaceC735680Smh.LIZIZ());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS18S0300000_17(baseSticker, interfaceC735680Smh, this, 7));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            if (this.c) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BuildConfig.VERSION_CODE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            }
            this.h.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            if (i != baseSticker.a.LJJIJ.size() - 1) {
                LinearLayout linearLayout = this.h;
                if (this.c) {
                    layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BuildConfig.VERSION_CODE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                } else {
                    layoutParams = new LinearLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                View view = new View(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061b73));
                view.setAlpha(0.2f);
                linearLayout.addView(view);
            }
            i = i2;
        }
        this.g.addView(this.h, new FrameLayout.LayoutParams(-2, -2));
    }

    private final void setupBubbleContainer(BaseSticker baseSticker) throws Throwable {
        Pair pair;
        int iRoundToInt;
        if (baseSticker.a.LJJIJ.isEmpty()) {
            return;
        }
        C734710Sl8 c734710Sl8 = this.a;
        c734710Sl8.getClass();
        RectF rectFLIZLLL = c734710Sl8.LIZLLL(baseSticker);
        float fLJJJJLL = ((baseSticker.LJJJJLL() + 180.0f) % 360.0f) - 180.0f;
        Matrix matrix = new Matrix();
        matrix.setRotate(fLJJJJLL, rectFLIZLLL.centerX(), rectFLIZLLL.centerY());
        float[] fArr = {rectFLIZLLL.left - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), rectFLIZLLL.top - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), rectFLIZLLL.right + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), rectFLIZLLL.top - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), rectFLIZLLL.right + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), rectFLIZLLL.bottom + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), rectFLIZLLL.left - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), rectFLIZLLL.bottom + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))};
        matrix.mapPoints(fArr);
        if (fLJJJJLL >= -90.0f && fLJJJJLL <= 90.0f) {
            List<List> listChunked = CollectionsKt___CollectionsKt.chunked(ArraysKt___ArraysKt.toList(fArr), 2);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
            for (List list : listChunked) {
                arrayList.add(new PointF(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue()));
            }
            List listTake = CollectionsKt___CollectionsKt.take(arrayList, 2);
            float f = 2;
            PointF pointF = new PointF((((PointF) listTake.get(0)).x + ((PointF) listTake.get(1)).x) / f, (((PointF) listTake.get(0)).y + ((PointF) listTake.get(1)).y) / f);
            List listTakeLast = CollectionsKt___CollectionsKt.takeLast(arrayList, 2);
            pair = TuplesKt.to(pointF, new PointF((((PointF) listTakeLast.get(0)).x + ((PointF) listTakeLast.get(1)).x) / f, (((PointF) listTakeLast.get(0)).y + ((PointF) listTakeLast.get(1)).y) / f));
        } else {
            List<List> listChunked2 = CollectionsKt___CollectionsKt.chunked(ArraysKt___ArraysKt.toList(fArr), 2);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked2, 10));
            for (List list2 : listChunked2) {
                arrayList2.add(new PointF(((Number) list2.get(0)).floatValue(), ((Number) list2.get(1)).floatValue()));
            }
            List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS55S0000000_1(44));
            List listTake2 = CollectionsKt___CollectionsKt.take(listSortedWith, 2);
            float f2 = 2;
            PointF pointF2 = new PointF((((PointF) listTake2.get(0)).x + ((PointF) listTake2.get(1)).x) / f2, (((PointF) listTake2.get(0)).y + ((PointF) listTake2.get(1)).y) / f2);
            List listTakeLast2 = CollectionsKt___CollectionsKt.takeLast(listSortedWith, 2);
            pair = TuplesKt.to(pointF2, new PointF((((PointF) listTakeLast2.get(0)).x + ((PointF) listTakeLast2.get(1)).x) / f2, (((PointF) listTakeLast2.get(0)).y + ((PointF) listTakeLast2.get(1)).y) / f2));
        }
        PointF pointF3 = (PointF) pair.getFirst();
        PointF pointF4 = (PointF) pair.getSecond();
        if (this.c) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (baseSticker.a.LJJIJ.size() * 44) + 19.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (baseSticker.a.LJJIJ.size() * 36) + 19.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ImageView imageView = new ImageView(getContext());
        imageView.setImageResource(R.drawable.__res_0x7f083116);
        float f3 = iRoundToInt;
        if (pointF3.y - f3 > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            imageView.setScaleY(-1.0f);
            setupBubbleListView(baseSticker);
            this.g.addView(imageView, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            View view = this.g;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = (int) (pointF3.y - f3);
            if (this.c) {
                layoutParams.leftMargin = (int) (pointF3.x - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BuildConfig.VERSION_CODE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2));
            } else {
                layoutParams.leftMargin = (int) (pointF3.x - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2));
            }
            addView(view, layoutParams);
            return;
        }
        imageView.setScaleY(1.0f);
        this.g.addView(imageView, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        setupBubbleListView(baseSticker);
        View view2 = this.g;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.topMargin = (int) (pointF4.y + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (this.c) {
            layoutParams2.leftMargin = (int) (pointF3.x - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, BuildConfig.VERSION_CODE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2));
        } else {
            layoutParams2.leftMargin = (int) (pointF3.x - (MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 104, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2));
        }
        addView(view2, layoutParams2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0Smg] */
    public C735650Sme(Context context, C734710Sl8 coordinateTransformer, MutableLiveData boundingVisibilityState, boolean z) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        Intrinsics.checkNotNullParameter(boundingVisibilityState, "boundingVisibilityState");
        this.a = coordinateTransformer;
        this.b = boundingVisibilityState;
        this.c = z;
        AObserverS247S0100000_17 aObserverS247S0100000_17 = new AObserverS247S0100000_17(this, 32);
        this.d = aObserverS247S0100000_17;
        try {
            boundingVisibilityState.observeForever(aObserverS247S0100000_17);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.t.st.bub.StickerBubbleView", "addVisibilityObserver", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "StickerBubbleView_<init>_handler");
        this.e = transmitHandler;
        this.f = new Runnable() { // from class: X.0Smg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getBoundingVisibilityState().postValue(BoundingViewState.HIDE_BUBBLE_AND_BOUNDING_BOX);
            }
        };
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        this.g = linearLayout;
        LinearLayout linearLayout2 = new LinearLayout(context);
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundResource(R.drawable.__res_0x7f080d8f);
        this.h = linearLayout2;
    }
}
