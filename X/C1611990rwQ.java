package X;

import Y.AConsumerS119S0100000_32;
import android.animation.Animator;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.navi.userinfo_p.utils.RoomUserInfoUtil;
import com.bytedance.android.live.room.navi.userinfo_p.viewmodel.ElementMiddleVM;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0rwQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611990rwQ extends AbstractC1612110rwc {
    public final View d;
    public final String e;
    public final int f;
    public int g;
    public final int h;
    public final TextPaint i;
    public final CompositeDisposable j;
    public Animator k;

    @Override // X.AbstractC1612110rwc
    public final void LJIIIIZZ() {
        InterfaceC1613830rzO interfaceC1613830rzOLIZJ;
        super.LJIIIIZZ();
        this.j.clear();
        Animator animator = this.k;
        if (animator != null && animator.isRunning()) {
            animator.cancel();
        }
        if (RoomUserInfoUtil.LIZ(getDataCenter()) && (interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, getDataCenter())) != null) {
            InterfaceC1162704Zy<Boolean> interfaceC1162704ZyLJJIJL = interfaceC1613830rzOLIZJ.LJJIJL();
            if (interfaceC1162704ZyLJJIJL != null) {
                interfaceC1162704ZyLJJIJL.setValue(Boolean.FALSE);
            }
            InterfaceC1162704Zy<Float> interfaceC1162704ZyLJJIJIIJIL = interfaceC1613830rzOLIZJ.LJJIJIIJIL();
            if (interfaceC1162704ZyLJJIJIIJIL != null) {
                interfaceC1162704ZyLJJIJIIJIL.setValue(null);
            }
        }
    }

    @Override // X.AbstractC1612110rwc
    public final void LJIIIZ() {
        int iRoundToInt;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJ;
        super.LJIIIZ();
        if (RoomUserInfoUtil.LIZJ(getDataCenter()) && (RoomUserInfoUtil.LIZIZ() == 2 || RoomUserInfoUtil.LIZIZ() == 4)) {
            Object value = RoomUserInfoUtil.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            this.g = MathKt__MathJVMKt.roundToInt(this.i.measureText(StringsKt__StringsJVMKt.repeat("龟", ((Number) value).intValue())));
        }
        DataCenter dataCenter = getDataCenter();
        if ((RoomUserInfoUtil.LIZJ(dataCenter) && (RoomUserInfoUtil.LIZIZ() == 2 || RoomUserInfoUtil.LIZIZ() == 4)) || RoomUserInfoUtil.LIZ(dataCenter)) {
            String name = this.a.getName();
            if (name == null) {
                iRoundToInt = 0;
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(this.i.measureText(name));
            }
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, getDataCenter());
            if (RoomUserInfoUtil.LIZ(getDataCenter()) && iRoundToInt > this.g && interfaceC1613830rzOLIZJ != null && (interfaceC1162204ZtLJIJ = interfaceC1613830rzOLIZJ.LJIJ()) != null && !interfaceC1162204ZtLJIJ.getValue().booleanValue()) {
                int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(iRoundToInt, this.h);
                if (interfaceC1613830rzOLIZJ != null) {
                    InterfaceC1162704Zy<Boolean> interfaceC1162704ZyLJJIJL = interfaceC1613830rzOLIZJ.LJJIJL();
                    if (interfaceC1162704ZyLJJIJL != null) {
                        interfaceC1162704ZyLJJIJL.setValue(Boolean.TRUE);
                    }
                    InterfaceC1162704Zy<Float> interfaceC1162704ZyLJJIJIIJIL = interfaceC1613830rzOLIZJ.LJJIJIIJIL();
                    if (interfaceC1162704ZyLJJIJIIJIL != null) {
                        interfaceC1162704ZyLJJIJIIJIL.setValue(Float.valueOf(0.0f));
                    }
                }
                this.a.LIZ().ng0().bl1().setValue(Integer.valueOf(iCoerceAtMost));
                this.a.LIZ().ng0().al1().setValue(Integer.valueOf(iCoerceAtMost));
                this.j.clear();
                Long l = RoomUserInfoUtil.LIZJ;
                if (l.longValue() >= 0) {
                    Observable<Long> observableTimer = Observable.timer(l.longValue(), TimeUnit.MILLISECONDS);
                    Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(...)");
                    RxUtilKt.LIZIZ(RxUtilKt.LJ(observableTimer).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS132S0101000_32(this, iCoerceAtMost, 1), 80)), this.j);
                }
            } else {
                int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(iRoundToInt, this.g), this.f);
                this.a.LIZ().ng0().bl1().setValue(Integer.valueOf(iCoerceAtLeast));
                this.a.LIZ().ng0().al1().setValue(Integer.valueOf(iCoerceAtLeast));
            }
            ElementMiddleVM elementMiddleVMNg0 = this.a.LIZ().ng0();
            LJIIJJI(((InterfaceC1162204Zt) elementMiddleVMNg0.i.LIZ(elementMiddleVMNg0, ElementMiddleVM.n[7])).onValueChanged(), new ALambdaS916S0100000_32(this, 91));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1611990rwQ(C1612020rwT userInfoAbility, View view) {
        TextPaint textPaint;
        TextView textView;
        super(userInfoAbility);
        Intrinsics.checkNotNullParameter(userInfoAbility, "userInfoAbility");
        this.d = view;
        this.e = "UserinfoWidthServiceElement";
        this.f = UtilityKotlinExtentionsKt.LJIIJ(66);
        this.g = UtilityKotlinExtentionsKt.LJIIJ(78);
        this.h = UtilityKotlinExtentionsKt.LJIIJ(137);
        if (view == null || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.user_name)) == null || (textPaint = textView.getPaint()) == null) {
            textPaint = new TextPaint();
            textPaint.setTextSize(12.0f);
        }
        this.i = textPaint;
        this.j = new CompositeDisposable();
    }
}
