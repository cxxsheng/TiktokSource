package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.CommerceChallengeNestedLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.CommerceChallengeTask;
import com.ss.android.ugc.aweme.discover.model.SimpleAdInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1328930kZs extends FrameLayout implements InterfaceC1329120kaB {
    public static final /* synthetic */ int A = 0;
    public final View a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public C0BO3 k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public C1328940kZt f3196m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public C1373305Iy q;
    public Challenge r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public List<? extends Aweme> f3197t;
    public List<? extends Aweme> u;
    public SimpleAdInfo v;
    public final List<Function0<Unit>> w;
    public C1373305Iy x;
    public final C1328700kZV y;
    public final C1328710kZW z;

    static {
        new C1328880kZn();
    }

    public final Activity getActivity() {
        return ViewUtils.getActivity(this);
    }

    private final View getDescPop() {
        return (View) this.d.getValue();
    }

    private final DmtTextView getMDescTitle() {
        Object value = this.e.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final RecyclerView getMElasticLayer() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final LinearLayout getMExampleContainer() {
        Object value = this.n.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final RecyclerView getMExampleList() {
        Object value = this.p.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RecyclerView) value;
    }

    private final DmtTextView getMExampleTitle() {
        Object value = this.o.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final ViewGroup getMTaskJoinedStatusContainer() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final DmtTextView getMTaskJoinedTimesTv() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final ViewGroup getMTaskStatusContainer() {
        Object value = this.f.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    private final DmtTextView getMTaskStatusTv() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    private final CommerceChallengeNestedLayout getNestedLayout() {
        return (CommerceChallengeNestedLayout) this.b.getValue();
    }

    public final void LIZ() {
        getNestedLayout().LIZ(false, true);
    }

    public final DmtTextView getMTaskJoinedStatusTv() {
        Object value = this.i.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DmtTextView) value;
    }

    public final View getPopMask() {
        return (View) this.c.getValue();
    }

    public final boolean LIZIZ() {
        CommerceChallengeNestedLayout nestedLayout = getNestedLayout();
        if (!nestedLayout.f9126t) {
            if (!nestedLayout.s && nestedLayout.getTranslationY() < nestedLayout.l) {
                return true;
            }
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        C1257830ijC.LIZ.LIZ().LIZIZ();
        C0BO3 c0bo3 = this.k;
        if (c0bo3 != null) {
            c0bo3.cancel();
        }
    }

    public final void LIZJ() {
        CommerceChallengeTask commerceChallengeTask;
        Integer taskType;
        String string;
        Challenge challenge = this.r;
        if (challenge != null && (commerceChallengeTask = challenge.getCommerceChallengeTask()) != null) {
            Integer taskType2 = commerceChallengeTask.getTaskType();
            if ((taskType2 != null && taskType2.intValue() == 6) || ((taskType = commerceChallengeTask.getTaskType()) != null && taskType.intValue() == 2)) {
                getMExampleTitle().setText(getContext().getString(R.string.__res_0x7f1151ef));
                return;
            }
            DmtTextView mExampleTitle = getMExampleTitle();
            if (TextUtils.isEmpty(this.s)) {
                string = getContext().getString(R.string.__res_0x7f112c50);
            } else {
                string = this.s;
            }
            mExampleTitle.setText(string);
            return;
        }
        getMExampleTitle().setText(this.s);
    }

    @Override // X.InterfaceC1329120kaB
    public final void show() {
        String cid;
        CommerceChallengeTask commerceChallengeTask;
        getNestedLayout().LIZ(true, true);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Challenge challenge = this.r;
        String id = null;
        if (challenge != null) {
            cid = challenge.getCid();
        } else {
            cid = null;
        }
        eventMapBuilderNewBuilder.appendParam("tag_id", cid);
        Challenge challenge2 = this.r;
        if (challenge2 != null && (commerceChallengeTask = challenge2.getCommerceChallengeTask()) != null) {
            id = commerceChallengeTask.getId();
        }
        eventMapBuilderNewBuilder.appendParam("task_id", id);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_commerce_tag_float_layer", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.ChallengeDescPopUpView", "com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.ChallengeDescPopUpView", "show", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019c  */
    /* JADX WARN: Type inference failed for: r11v0, types: [X.0kZw] */
    /* JADX WARN: Type inference failed for: r6v8, types: [X.0BO3, android.os.CountDownTimer, java.lang.Object] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            Method dump skipped, instructions count: 1038
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1328930kZs.onAttachedToWindow():void");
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.ela.cha62", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_elasticlayer_ChallengeDescPopUpView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.0kZV] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.0kZW] */
    public C1328930kZs(final Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d0712, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 105));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 106));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 94));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 95));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 103));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 104));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 102));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 101));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 100));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 96));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 97));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 99));
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 98));
        this.w = new ArrayList();
        this.y = new InterfaceC1366005Gd() { // from class: X.0kZV
            @Override // X.InterfaceC1366005Gd
            public final void LIZ(int i, Aweme aweme) {
                String cid;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                InterfaceC1323240kQh interfaceC1323240kQhLIZ = C1257830ijC.LIZ.LIZ();
                Activity activity = this.LIZ.getActivity();
                Challenge challenge = this.LIZ.r;
                String cid2 = null;
                if (challenge != null) {
                    cid = challenge.getCid();
                } else {
                    cid = null;
                }
                interfaceC1323240kQhLIZ.LJIILJJIL(activity, aweme, cid);
                C1328930kZs c1328930kZs = this.LIZ;
                c1328930kZs.getClass();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Challenge challenge2 = c1328930kZs.r;
                if (challenge2 != null) {
                    cid2 = challenge2.getCid();
                }
                eventMapBuilderNewBuilder.appendParam("challenge_id", cid2);
                eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                eventMapBuilderNewBuilder.appendParam("order", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_challenge_video_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.ChallengeDescPopUpView", "com.ss.android.ugc.aweme.commerce_challenge_impl.view.elasticlayer.ChallengeDescPopUpView", "sendClickVideoCardEvent", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;I)V", "0");
            }
        };
        this.z = new InterfaceC1366005Gd() { // from class: X.0kZW
            @Override // X.InterfaceC1366005Gd
            public final void LIZ(int i, Aweme aweme) {
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                InterfaceC1323240kQh interfaceC1323240kQhLIZ = C1257830ijC.LIZ.LIZ();
                Activity activity = ViewUtils.getActivity(context);
                C1328930kZs c1328930kZs = this;
                interfaceC1323240kQhLIZ.LJIIZILJ(activity, c1328930kZs.u, aweme, i, c1328930kZs.r, c1328930kZs);
            }
        };
    }
}
