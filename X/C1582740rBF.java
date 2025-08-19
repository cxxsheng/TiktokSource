package X;

import Y.AUListenerS208S0200000_1;
import Y.AUListenerS209S0200000_2;
import Y.AUListenerS225S0200000_32;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.AnimatorUtilsKt;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentFlowContext;
import com.bytedance.android.livesdk.interactivity.api.comment.plugin.CommentInputConfig;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.InputFunctionList;
import com.bytedance.android.livesdk.interactivity.comment.frequentchat.util.FrequentChatABHelper;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionEnum;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionManager;
import com.bytedance.android.livesdk.interactivity.comment.newinput.framework.InputFunctionType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS56S0210000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582740rBF extends AbstractC1581920r9v {
    public final int A;
    public final AbstractC1582200rAN c;
    public final HorizontalScrollView d;
    public final HorizontalScrollView e;
    public final LinearLayout f;
    public final LinearLayout g;
    public final LinearLayout h;
    public InputFunctionManager i;
    public boolean j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f3455m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final boolean r;
    public final List<InputFunction> s;

    /* renamed from: t, reason: collision with root package name */
    public final int f3456t;
    public final int u;
    public final int v;
    public final int w;
    public final long x;
    public final Integer y;
    public C1582830rBO z;

    public final InputFunctionEnum LJIIIIZZ(InputFunctionEnum inputFunctionEnum) {
        List<InputFunction> list = this.s;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InputFunction inputFunction = (InputFunction) it.next();
                if (inputFunctionEnum.getMark() == inputFunction.functionId) {
                    int i = inputFunction.type;
                    InputFunctionType inputFunctionType = InputFunctionType.Common;
                    if (i != inputFunctionType.getType()) {
                        inputFunctionType = InputFunctionType.Special;
                    }
                    inputFunctionEnum.setType(inputFunctionType);
                    inputFunctionEnum.setPriority(inputFunction.priority);
                }
            }
        }
        return inputFunctionEnum;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1582740rBF(C1582730rBE c1582730rBE, View sectionView, AbstractC1582200rAN bridge) {
        IRoom iRoomMiddlewareRoom;
        CommentInputConfig.State state;
        boolean z;
        C1575450qzU c1575450qzULJJJI;
        DataCenter dataCenterLJJIJLIJ;
        InterfaceC1702406ep<InputFunctionList> interfaceC1702406epEF;
        InputFunctionList value;
        CommentInputConfig commentInputConfig;
        super(sectionView, bridge);
        Intrinsics.checkNotNullParameter(sectionView, "sectionView");
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        this.c = bridge;
        this.d = (HorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(sectionView, R.id.opa);
        this.e = (HorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(sectionView, R.id.v_f_res_0x7f0a91df);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(sectionView, R.id.vlg);
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(sectionView, R.id.lxr);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(sectionView, R.id.lxq);
        this.j = true;
        this.k = bridge.LJJJLIIL();
        this.l = FrequentChatABHelper.LIZIZ(bridge);
        DataCenter dataCenterLJJIJLIJ2 = bridge.LJJIJLIJ();
        List<InputFunction> list = null;
        if (dataCenterLJJIJLIJ2 != null) {
            iRoomMiddlewareRoom = DataCenterMiddlewareExKt.middlewareRoom(dataCenterLJJIJLIJ2);
        } else {
            iRoomMiddlewareRoom = null;
        }
        this.f3455m = C1577820r3J.LIZ(bridge, iRoomMiddlewareRoom);
        this.n = bridge.LJJJLL();
        CommentFlowContext commentFlowContextLJJIL = bridge.LJJIL();
        if (commentFlowContextLJJIL != null && (commentInputConfig = commentFlowContextLJJIL.LJFF) != null) {
            state = commentInputConfig.LJIIIZ;
        } else {
            state = null;
        }
        if (state == CommentInputConfig.State.ForceOpen) {
            z = true;
        } else if (state != CommentInputConfig.State.ForeClose && (c1575450qzULJJJI = bridge.LJJJI()) != null) {
            z = c1575450qzULJJJI.LJFF;
        } else {
            z = false;
        }
        this.o = z;
        this.p = bridge.LJJJJLL();
        this.q = bridge.LJJJJZI();
        this.r = bridge.LJJJJL();
        AbstractC1582200rAN abstractC1582200rAN = c1582730rBE.LIZ;
        if (abstractC1582200rAN != null) {
            dataCenterLJJIJLIJ = abstractC1582200rAN.LJJIJLIJ();
        } else {
            dataCenterLJJIJLIJ = null;
        }
        InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(dataCenterLJJIJLIJ, null);
        if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epEF = interfaceC1583400rCJLIZ.EF()) != null && (value = interfaceC1702406epEF.getValue()) != null) {
            list = value.list;
        }
        this.s = list;
        int iLJIIIZ = C1621630sBy.LJIIIZ(R.dimen.__res_0x7f070c1d);
        this.f3456t = iLJIIIZ;
        this.u = UtilityKotlinExtentionsKt.LJIIJ(26);
        this.v = UtilityKotlinExtentionsKt.LJIIJ(20);
        this.w = UtilityKotlinExtentionsKt.LJIIJ(4);
        this.x = 250L;
        this.y = new SettingKey<Integer>() { // from class: X.04Vc
        }.getValue();
        this.A = C1621630sBy.LJJI() - iLJIIIZ;
    }

    public final void LJII(View view, long j, boolean z) {
        int iMin;
        int iLIZJ;
        int iMin2;
        TextView textView;
        float f;
        int i;
        int i2;
        String a11y;
        InputFunctionEnum inputFunctionEnum;
        View view2;
        int iLIZJ2;
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        char c = 0;
        if (z) {
            InputFunctionManager inputFunctionManager = this.i;
            if (inputFunctionManager != null) {
                iLIZJ2 = inputFunctionManager.LIZJ();
            } else {
                iLIZJ2 = 0;
            }
            iMin = Math.min(3, iLIZJ2) * this.f3456t;
            iMin2 = this.A;
        } else {
            iMin = this.A;
            InputFunctionManager inputFunctionManager2 = this.i;
            if (inputFunctionManager2 != null) {
                iLIZJ = inputFunctionManager2.LIZJ();
            } else {
                iLIZJ = 0;
            }
            iMin2 = Math.min(3, iLIZJ) * this.f3456t;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(iMin, iMin2);
        valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS225S0200000_32(this, valueAnimatorOfInt, 18));
        Intrinsics.checkNotNull(valueAnimatorOfInt);
        arrayList.add(valueAnimatorOfInt);
        C1582830rBO c1582830rBO = this.z;
        if (c1582830rBO != null && (view2 = c1582830rBO.getView()) != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e7i);
        } else {
            textView = null;
        }
        float f2 = 0.0f;
        if (z) {
            f = 0.0f;
            f2 = 45.0f;
        } else {
            f = 45.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration(j);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0200000_1((Object) textView, (Object) valueAnimatorOfFloat, 4));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        arrayList.add(valueAnimatorOfFloat);
        if (z) {
            i = this.w;
            i2 = 0;
        } else {
            i = 0;
            i2 = this.w;
        }
        int childCount = this.g.getChildCount();
        int i3 = 0;
        while (i3 < childCount) {
            View childAt = this.g.getChildAt(i3);
            int[] iArr = new int[2];
            iArr[c] = i2;
            iArr[1] = i;
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(iArr);
            valueAnimatorOfInt2.setDuration(j);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS209S0200000_2(childAt, valueAnimatorOfInt2, 3));
            Intrinsics.checkNotNull(valueAnimatorOfInt2);
            arrayList.add(valueAnimatorOfInt2);
            i3++;
            c = 0;
        }
        AnimatorUtilsKt.doOnStart(valueAnimatorOfInt, new ALambdaS505S0200000_32(view, this, 204));
        AnimatorUtilsKt.doOnEnd(valueAnimatorOfInt, new ALambdaS56S0210000_32(this, z, view, 6));
        animatorSet.playTogether(arrayList);
        animatorSet.start();
        if (z) {
            LiveAccessibilityHelper.LIZ(this.h, "关闭");
            this.d.setImportantForAccessibility(4);
            return;
        }
        LinearLayout linearLayout = this.h;
        C1582830rBO c1582830rBO2 = this.z;
        if (c1582830rBO2 != null && (inputFunctionEnum = c1582830rBO2.LIZ) != null) {
            a11y = inputFunctionEnum.getA11y();
        } else {
            a11y = null;
        }
        LiveAccessibilityHelper.LIZ(linearLayout, a11y);
        this.d.setImportantForAccessibility(1);
    }
}
