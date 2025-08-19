package com.bytedance.android.live.broadcastgame.opengame.test;

import X.AbstractC1443570nYm;
import X.C0BOK;
import X.C0BOL;
import X.C0XNL;
import X.C1428370nAG;
import X.C1462970o44;
import X.C1621630sBy;
import X.C1929407aL;
import X.InterfaceC1162704Zy;
import X.InterfaceC1476870oQU;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS775S0100000_30;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.opengame.performance.OpenPlatformPerfDog;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.NumberFormat;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenPlatformPerformancePanel extends FrameLayout {
    public final /* synthetic */ C1428370nAG a;
    public Disposable b;
    public final ArrayList<C0BOL> c;
    public final LinkedList<String> d;
    public final RecyclerView e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public float f5726m;
    public int n;
    public int o;
    public float p;

    public final InterfaceC1476870oQU getOpenPlatformPerfProvider() {
        return OpenPlatformPerfDog.LIZ;
    }

    public final void LIZIZ() {
        Disposable disposableSubscribe = Observable.create(new AOSubscribeS775S0100000_30(this, 3)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 655), 295), new AConsumerS117S0100000_30((Function1) AFLambdaS356S0000000_4.get$arr$(47), 295));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.a.LIZ(disposableSubscribe);
    }

    public static String LIZ(float f) {
        if (f < 0.0f) {
            f = 0.0f;
        }
        try {
            NumberFormat percentInstance = NumberFormat.getPercentInstance();
            percentInstance.setMaximumFractionDigits(2);
            String str = percentInstance.format(Float.valueOf(f));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (ParseException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.tes.ope86", "trat", "java/text/ParseException", ProfileManager.VERSION);
            return "0";
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro2.ope.tes.ope86", "com_bytedance_android_live_broadcastgame_opengame_test_OpenPlatformPerformancePanel_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenPlatformPerformancePanel(final Context context, ViewGroup rootView) {
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyDl1;
        Observable<AbstractC1443570nYm<Boolean>> observableOnValueChanged;
        Disposable disposableSubscribe;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        C1428370nAG c1428370nAG = new C1428370nAG();
        this.a = c1428370nAG;
        final ArrayList<C0BOL> arrayList = new ArrayList<>();
        this.c = arrayList;
        LinkedList<String> linkedList = new LinkedList<>();
        this.d = linkedList;
        setVisibility(8);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(185.0f), -2);
        layoutParams.topMargin = C1621630sBy.LIZJ(176.0f);
        layoutParams.rightMargin = C1621630sBy.LIZJ(10.0f);
        layoutParams.gravity = 8388613;
        rootView.addView(this, layoutParams);
        View viewInflate = FrameLayout.inflate(context, R.layout.__res_0x7f0d3fee, null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fox);
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setAdapter(new RecyclerView.Adapter<C0BOK>(arrayList, context) { // from class: X.0BOJ
            public final List<C0BOL> a;
            public final Context b;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            {
                Intrinsics.checkNotNullParameter(arrayList, "items");
                Intrinsics.checkNotNullParameter(context, "context");
                this.a = arrayList;
                this.b = context;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3ff6, viewGroup, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C0BOK(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                C0BOK holder = (C0BOK) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(holder.b);
                UtilityKotlinExtentionsKt.LJJIFFI(holder.a, false);
                for (String str : this.a.get(i).LIZIZ) {
                    TextView textView = new TextView(this.b);
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                    textView.setAlpha(0.8f);
                    textView.setTextSize(1, 12.0f);
                    textView.setText(str);
                    holder.b.addView(textView);
                }
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.e = recyclerView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title), new ACListenerS40S0100000_2((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.foy), 280));
        addView(viewInflate);
        arrayList.add(new C0BOL(linkedList));
        C1462970o44.P.getClass();
        C1462970o44 c1462970o44LIZ = C1929407aL.LIZ();
        if (c1462970o44LIZ != null && (interfaceC1162704ZyDl1 = c1462970o44LIZ.dl1()) != null && (observableOnValueChanged = interfaceC1162704ZyDl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 653), 295))) != null) {
            c1428370nAG.LIZ(disposableSubscribe);
        }
    }
}
