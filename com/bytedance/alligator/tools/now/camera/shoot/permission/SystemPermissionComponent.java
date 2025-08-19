package com.bytedance.alligator.tools.now.camera.shoot.permission;

import X.C1373670lk2;
import X.C1770870w4g;
import X.C1772340w73;
import X.C1772870w7u;
import X.C1773020w89;
import X.C1795780wir;
import Y.ATListenerS616S0100000_6;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator;
import com.bytedance.alligator.tools.now.camera.utils.SystemPermissionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.runtime.widget.RoundedFrameLayout;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS154S0400000_35;
import kotlin.jvm.internal.ALambdaS61S0500000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes30.dex */
public final class SystemPermissionComponent {
    public final ViewGroup LIZ;
    public Function0<Unit> LIZIZ;
    public Function0<Unit> LIZJ;
    public Function0<Unit> LIZLLL;
    public final List<String> LJ = new ArrayList();
    public final List<Pair<Function0<View>, ViewShape>> LJFF = new ArrayList();
    public final Paint LJI;
    public View LJII;
    public View LJIIIIZZ;
    public RoundedFrameLayout LJIIIZ;

    public static void LIZLLL(View view) {
        view.setBackground(null);
        view.setAlpha(0.34f);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nas)).setVisibility(0);
    }

    public SystemPermissionComponent(ViewGroup viewGroup) {
        this.LIZ = viewGroup;
        Paint paint = new Paint();
        paint.setColor(0);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint.setFlags(1);
        this.LJI = paint;
    }

    public final Rect LIZJ(View view) {
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        Rect rect = new Rect();
        int i = iArr[0];
        rect.set(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
        int[] iArr2 = {0, 0};
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(viewGroup, iArr2);
        }
        rect.offset(-iArr2[0], -iArr2[1]);
        return rect;
    }

    public final void LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (((ArrayList) this.LJ).isEmpty()) {
            return;
        }
        Iterator it = ((ArrayList) this.LJ).iterator();
        boolean z = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (SystemPermissionUtils.LIZJ(activity, str)) {
                if (Intrinsics.areEqual(str, "android.permission.CAMERA")) {
                    View view = this.LJIIIIZZ;
                    if (view != null) {
                        LIZLLL(view);
                    }
                } else {
                    Intrinsics.areEqual(str, "android.permission.RECORD_AUDIO");
                }
            } else {
                z = false;
            }
        }
        if (z) {
            ((ArrayList) this.LJFF).clear();
            Function0<Unit> function0 = this.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
            Function0<Unit> function02 = this.LIZIZ;
            if (function02 != null) {
                function02.invoke();
            }
            ViewGroup viewGroup = this.LIZ;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LJII);
                return;
            }
            return;
        }
        C1795780wir.LIZ().LJIIIIZZ().LJIJI();
    }

    public final void LIZ(FragmentActivity activity) {
        int iIntValue;
        int iIntValue2;
        String string;
        int iIntValue3;
        int iIntValue4;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewGroup viewGroup = this.LIZ;
        if (viewGroup == null) {
            return;
        }
        Iterator it = ((ArrayList) this.LJ).iterator();
        while (it.hasNext()) {
            if (!SystemPermissionUtils.LIZJ(activity, (String) it.next())) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2705, viewGroup, false);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setZ(999.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setWillNotDraw(false);
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ATListenerS616S0100000_6(this, 0));
                C1772340w73 c1772340w73LIZLLL = C1795780wir.LIZ().getUiService().LIZLLL();
                Integer num = c1772340w73LIZLLL.LJIIJJI;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = R.color.__res_0x7f0616c5;
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, iIntValue));
                RoundedFrameLayout roundedFrameLayout = (RoundedFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.s_1_res_0x7f0a7eac);
                this.LJIIIZ = roundedFrameLayout;
                if (roundedFrameLayout != null) {
                    roundedFrameLayout.setBackgroundResource(R.color.__res_0x7f060080);
                }
                CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
                C1773020w89.LJIIIZ(this.LJIIIZ, C1770870w4g.LIZIZ);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._26c_res_0x7f0abd25);
                if (MomentService.INSTANCE.LJFF()) {
                    BrandService brandService = BrandService.INSTANCE;
                    Integer num2 = c1772340w73LIZLLL.LJIIJ;
                    if (num2 != null) {
                        iIntValue4 = num2.intValue();
                    } else {
                        iIntValue4 = R.string.__res_0x7f117656;
                    }
                    string = brandService.getString(iIntValue4);
                } else {
                    BrandService brandService2 = BrandService.INSTANCE;
                    Integer num3 = c1772340w73LIZLLL.LJIIJ;
                    if (num3 != null) {
                        iIntValue2 = num3.intValue();
                    } else {
                        iIntValue2 = R.string.__res_0x7f117657;
                    }
                    brandService2.getClass();
                    string = brandService2.getString(iIntValue2, BrandService.LIZIZ);
                }
                textView.setText(string);
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.naq);
                Integer num4 = c1772340w73LIZLLL.LJII;
                if (num4 != null) {
                    iIntValue3 = num4.intValue();
                } else {
                    iIntValue3 = R.drawable.__res_0x7f0829de;
                }
                imageView.setImageResource(iIntValue3);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cm7);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1772340w73LIZLLL.LJIIIIZZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c1772340w73LIZLLL.LJIIIIZZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, marginLayoutParams);
                    if (SystemPermissionUtils.LIZIZ(activity)) {
                        LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    } else {
                        C1772870w7u.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        C1373670lk2.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS61S0500000_35(this, activity, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 0));
                    }
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-1, -1));
                    this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    Function0<Unit> function0 = this.LIZLLL;
                    if (function0 != null) {
                        function0.invoke();
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        }
        ((ArrayList) this.LJFF).clear();
        Function0<Unit> function02 = this.LIZJ;
        if (function02 != null) {
            function02.invoke();
        }
    }

    public final void LJ(FragmentActivity activity, View view, ViewGroup viewGroup, View view2) {
        SystemPermissionUtils systemPermissionUtils = SystemPermissionUtils.LIZ;
        ALambdaS154S0400000_35 aLambdaS154S0400000_35 = new ALambdaS154S0400000_35(this, view, viewGroup, view2, 0);
        Intrinsics.checkNotNullParameter(activity, "activity");
        String string = activity.getString(R.string.__res_0x7f11235d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        systemPermissionUtils.getClass();
        SystemPermissionUtils.LJFF(activity, "android.permission.CAMERA", string, null, aLambdaS154S0400000_35, null);
    }
}
