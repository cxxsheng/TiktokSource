package X;

import Y.AObjectS487S0100000_4;
import Y.AObjectS508S0100000_29;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.gestureguide.GestureType;
import com.ss.android.ugc.aweme.R;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mQL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1399900mQL {
    public static boolean LJIILIIL = true;
    public static boolean LJIILJJIL;
    public static boolean LJIILL;
    public final View LIZ;
    public final Function0<Integer> LIZIZ;
    public final Function0<Integer> LIZJ;
    public final TextView LIZLLL;
    public final ImageView LJ;
    public final DuxGuestureGuideLottieAnimationView LJFF;
    public final View LJI;
    public final View LJII;
    public boolean LJIIIIZZ;
    public final Map<String, Integer> LJIIIZ;
    public final AnimatorSet LJIIJ;
    public boolean LJIIJJI;
    public final List<String> LJIIL;

    public abstract void LIZ(boolean z);

    public abstract boolean LIZIZ();

    public abstract List<String> LIZJ();

    public abstract void LJI();

    public final int LIZLLL(String str) {
        this.LIZLLL.setText(str);
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.LJIIIZ;
        Object objValueOf = linkedHashMap.get(str);
        if (objValueOf == null) {
            this.LIZLLL.measure(0, 0);
            objValueOf = Integer.valueOf(this.LIZLLL.getMeasuredHeight());
            linkedHashMap.put(str, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    public final void LJFF(int i, boolean z) {
        this.LIZLLL.setVisibility(i);
        this.LJ.setVisibility(i);
        if (!TextUtils.isEmpty(this.LIZLLL.getText())) {
            this.LJII.setVisibility(i);
        }
        if (z) {
            this.LJFF.setVisibility(i);
            this.LJI.setVisibility(i);
        }
    }

    public final void LJ(int i, int i2, List list) {
        if (i2 == list.size()) {
            this.LIZLLL.setText("");
            this.LJII.setVisibility(8);
        } else if (LIZLLL((String) list.get(i2)) > i) {
            LJ(i, i2 + 1, list);
        }
    }

    public AbstractC1399900mQL(View rootView, AObjectS508S0100000_29 getAvatarHeight, AObjectS487S0100000_4 getBottomSpaceHeight) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(getAvatarHeight, "getAvatarHeight");
        Intrinsics.checkNotNullParameter(getBottomSpaceHeight, "getBottomSpaceHeight");
        this.LIZ = rootView;
        this.LIZIZ = getAvatarHeight;
        this.LIZJ = getBottomSpaceHeight;
        this.LJIIIZ = new LinkedHashMap();
        int iDip2Px = (int) UIUtils.dip2Px(rootView.getContext(), 76.0f);
        this.LJIIL = CollectionsKt__CollectionsKt.emptyList();
        C10W6.LIZJ().getUid();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yja);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.opg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJ = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.khh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = (DuxGuestureGuideLottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJFF = duxGuestureGuideLottieAnimationView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.wx8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.onb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        duxGuestureGuideLottieAnimationView.setRepeatCount(2);
        duxGuestureGuideLottieAnimationView.setRepeatMode(1);
        duxGuestureGuideLottieAnimationView.LIZJ(GestureType.SwipeLeft, DuxGuestureGuideLottieAnimationView.FromMode.Code);
        imageView.getLayoutParams().width = iDip2Px;
        imageView.setImageResource(R.drawable.__res_0x7f0814c7);
        textView.setEms(1);
        AnimatorSet animatorSet = new AnimatorSet();
        this.LJIIJ = animatorSet;
        animatorSet.setDuration(300L);
        float f = iDip2Px;
        animatorSet.playTogether(ObjectAnimator.ofFloat(textView, "translationX", f, 0.0f), ObjectAnimator.ofFloat(imageView, "translationX", f, 0.0f), ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "translationX", f, 0.0f));
        this.LJIIL = CollectionsKt___CollectionsKt.sortedWith(LIZJ(), new Comparator() { // from class: X.02Bx
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t2, T t3) {
                return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((String) t3).length()), Integer.valueOf(((String) t2).length()));
            }
        });
        this.LJIIJJI = LIZIZ();
    }
}
