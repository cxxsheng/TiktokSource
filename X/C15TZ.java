package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentAppreciateLayout;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentHeaderView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentInteractiveView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentMediaView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentProductCardView;
import com.bytedance.android.shopping.anchorv3.comment.widget.CommentReplyView;
import com.bytedance.android.ui.base.widget.round.RoundLinearLayout;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.15TZ, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15TZ extends LinearLayout {
    public static final List<Long> y = new ArrayList();
    public final CommentHeaderView a;
    public final CommentReplyView b;
    public final CommentProductCardView c;
    public final CommentAppreciateLayout d;
    public final ViewGroup e;
    public final TextView f;
    public final TextView g;
    public final FrameLayout h;
    public final LinearLayout i;
    public final TextView j;
    public final CommentInteractiveView k;
    public final CommentMediaView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f4174m;
    public final ECDraweeView n;
    public final List<C20567515Ti> o;
    public int p;
    public final List<C281140AtJ> q;
    public int r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC20565515So f4175t;
    public InterfaceC549920Lal u;
    public Function1<? super Integer, Unit> v;
    public final RoundLinearLayout w;
    public final C20567415Th x;

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004b, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0623  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0671  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x06a1  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06ee  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0714  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x074d  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x074f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0759  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02b4  */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v20, types: [java.lang.Long, java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO r50, final X.InterfaceC20565515So r51, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.Integer, kotlin.Unit> r52, kotlin.jvm.functions.Function0<kotlin.Unit> r53, X.InterfaceC549920Lal r54) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 2896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15TZ.LIZIZ(com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO, X.15So, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, X.0Lal):void");
    }

    public final void LIZLLL() {
        int i = this.p;
        if (i >= 0 && i < ((ArrayList) this.o).size()) {
            if (((C20567515Ti) ((ArrayList) this.o).get(this.p)).a.isPlaying()) {
                ((C20567515Ti) ((ArrayList) this.o).get(this.p)).a.pause();
                this.p = -1;
            }
        }
    }

    public final boolean LIZ() {
        Integer numValueOf;
        int marginBottom;
        int iIntValue;
        int iIntValue2;
        CommentParams commentParamsLJI;
        if (((ArrayList) this.o).isEmpty()) {
            return false;
        }
        CommentMediaView commentMediaView = this.l;
        if (commentMediaView != null) {
            numValueOf = Integer.valueOf(commentMediaView.getViewTopInScreen());
        } else {
            numValueOf = null;
        }
        List<Integer> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(numValueOf);
        List<C281140AtJ> list = this.q;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((C281140AtJ) it.next()).getViewTopInScreen()));
        }
        listMutableListOf.addAll(arrayList);
        long dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0702d0);
        InterfaceC20565515So interfaceC20565515So = this.f4175t;
        if (interfaceC20565515So != null) {
            interfaceC20565515So.LJJJJI();
        }
        long j = dimensionPixelOffset + 0;
        int screenHeight = ScreenUtils.getScreenHeight(getContext());
        InterfaceC20565515So interfaceC20565515So2 = this.f4175t;
        if (interfaceC20565515So2 != null && (commentParamsLJI = interfaceC20565515So2.LJI()) != null) {
            marginBottom = commentParamsLJI.getMarginBottom();
        } else {
            marginBottom = 0;
        }
        int i = screenHeight - marginBottom;
        int i2 = 0;
        for (Integer num : listMutableListOf) {
            int i3 = i2 + 1;
            CommentMediaView commentMediaView2 = this.l;
            if (commentMediaView2 != null) {
                iIntValue = commentMediaView2.getItemHeight();
            } else {
                iIntValue = 0;
            }
            if (num != null) {
                iIntValue = num.intValue();
            }
            if (iIntValue > j) {
                if (num != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                if (iIntValue2 < i && i2 < ((ArrayList) this.o).size()) {
                    if (this.p == i2 && ((C20567515Ti) ((ArrayList) this.o).get(i2)).a.isPlaying()) {
                        return true;
                    }
                    LIZLLL();
                    ((C20567515Ti) ((ArrayList) this.o).get(i2)).a.LJJJJ(false);
                    this.p = i2;
                    return true;
                }
            }
            i2 = i3;
        }
        LIZLLL();
        return false;
    }

    public final void setRvScrollListener(Function1<? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.v = listener;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.AnchorV3CommentNodeView", "com_bytedance_android_shopping_anchorv3_comment_widget_AnchorV3CommentNodeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.15Th] */
    public C15TZ(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = new ArrayList();
        this.p = -1;
        this.q = new ArrayList();
        this.r = -1;
        this.x = new InterfaceC20567915Tm() { // from class: X.15Th
            @Override // X.InterfaceC20567915Tm
            public final void LIZ(C20567515Ti videoViewHolder) {
                Intrinsics.checkNotNullParameter(videoViewHolder, "videoViewHolder");
                if (!((ArrayList) this.LIZ.o).contains(videoViewHolder)) {
                    ((ArrayList) this.LIZ.o).add(videoViewHolder);
                }
            }
        };
        PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0caa, this, true);
        this.a = (CommentHeaderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_e_res_0x7f0a2050);
        this.b = (CommentReplyView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ecc);
        this.c = (CommentProductCardView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ebr);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.a10);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ct0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cyf);
        this.d = (CommentAppreciateLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_g_res_0x7f0a1fda);
        this.h = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ea1);
        this.i = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ea2);
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ea3);
        this.l = (CommentMediaView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ea5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ct1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f4174m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_2_res_0x7f0a1ff0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = (CommentInteractiveView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.n = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d___res_0x7f0a2073);
        this.w = (RoundLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gug);
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0ZN3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C15TZ c15tz = this.a;
                ViewGroup.LayoutParams layoutParams = c15tz.getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c15tz, layoutParams);
            }
        });
    }

    public final void LIZJ(int i, int i2) {
        int i3;
        if ((this.r != i || i2 != this.p) && (i3 = this.p) >= 0 && i3 < ((ArrayList) this.o).size()) {
            if (((C20567515Ti) ((ArrayList) this.o).get(this.p)).a.isPlaying()) {
                ((C20567515Ti) ((ArrayList) this.o).get(this.p)).a.pause();
                this.p = -1;
            }
        }
    }
}
