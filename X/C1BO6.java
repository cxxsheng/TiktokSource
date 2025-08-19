package X;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.MPFBottom2TabReplaceComponent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BO6, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BO6 extends C1FJ0 {
    public final Context LIZLLL;
    public final FrameLayout LJ;
    public final DuxTextView LJFF;
    public final DuxTextView LJI;
    public boolean LJII;
    public final List<Animator> LJIIIIZZ;
    public final List<SpringAnimation> LJIIIZ;
    public final /* synthetic */ MPFBottom2TabReplaceComponent LJIIJ;

    public final void LJIIIIZZ() {
        Iterator<Animator> it = this.LJIIIIZZ.iterator();
        while (it.hasNext()) {
            it.next().cancel();
            it.remove();
        }
        Iterator<SpringAnimation> it2 = this.LJIIIZ.iterator();
        while (it2.hasNext()) {
            it2.next().cancel();
            it2.remove();
        }
        this.LJ.setAlpha(0.0f);
        this.LJFF.setText("");
        this.LJFF.setAlpha(1.0f);
        this.LJFF.setRotation(0.0f);
        this.LJFF.setTranslationY(0.0f);
        this.LJI.setText("");
        this.LJI.setAlpha(0.0f);
        this.LJI.setRotation(0.0f);
        this.LJI.setTranslationY(0.0f);
        this.LJII = true;
    }

    @Override // X.C1FJ0
    public final void LJ(C1FJ0 disappear, C1FJ0 appear, int i) {
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        LJIIIIZZ();
        super.LJ(disappear, appear, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BO6(MPFBottom2TabReplaceComponent mPFBottom2TabReplaceComponent, FragmentActivity context, View root) {
        int i;
        int i2;
        C782350Ufm viewModel;
        MutableLiveData<Boolean> mutableLiveData;
        super(1, root);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(root, "root");
        this.LJIIJ = mPFBottom2TabReplaceComponent;
        this.LIZLLL = context;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.b30);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJ = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.b31);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJFF = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.b32);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DuxTextView duxTextView2 = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJI = duxTextView2;
        this.LJII = true;
        this.LJIIIIZZ = new ArrayList();
        this.LJIIIZ = new ArrayList();
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && !bottomTabAbility.jg0()) {
            i = R.drawable.__res_0x7f082413;
            i2 = R.color.__res_0x7f060df5;
        } else {
            i = R.drawable.__res_0x7f082412;
            i2 = R.color.__res_0x7f060df4;
        }
        frameLayout.setBackgroundResource(i);
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
        duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i2));
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null && (viewModel = bottomTabAbility2.getViewModel()) != null && (mutableLiveData = viewModel.a) != null) {
            mutableLiveData.observe(mPFBottom2TabReplaceComponent.getActivity(), new C853303Ey(new ALambdaS930S0100000_46(this, 477)));
        }
    }

    @Override // X.C1FJ0
    public final void LIZJ(C1FJ0 disappear, C1FJ0 appear, int i) {
        String title;
        DuxTextView duxTextView;
        Intrinsics.checkNotNullParameter(disappear, "disappear");
        Intrinsics.checkNotNullParameter(appear, "appear");
        super.LIZJ(disappear, appear, i);
        LJIIIIZZ();
        DuxTextView duxTextView2 = this.LJFF;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (title = bottomTabAbility.getTitle(this.LJIIJ.i)) == null) {
            title = "";
        }
        duxTextView2.setText(title);
        this.LJII = true;
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LJ, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.start();
        List<Animator> list = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat);
        ((ArrayList) list).add(objectAnimatorOfFloat);
        if (this.LJII) {
            duxTextView = this.LJFF;
        } else {
            duxTextView = this.LJI;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(duxTextView, "rotation", -4.0f, 4.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        objectAnimatorOfFloat2.setRepeatCount(-1);
        objectAnimatorOfFloat2.setRepeatMode(2);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat2.start();
        List<Animator> list2 = this.LJIIIIZZ;
        Intrinsics.checkNotNull(objectAnimatorOfFloat2);
        ((ArrayList) list2).add(objectAnimatorOfFloat2);
    }
}
