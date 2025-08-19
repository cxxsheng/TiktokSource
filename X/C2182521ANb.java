package X;

import Y.AObjectS307S0100000_16;
import androidx.activity.result.ActivityResultCaller;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.VEEffectSeekBar;
import com.ss.android.ugc.aweme.effect.VEEffectSeekLayout;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1ANb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182521ANb implements ViewPager.OnPageChangeListener {
    public final /* synthetic */ C2182511ANa a;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public C2182521ANb(C2182511ANa c2182511ANa) {
        this.a = c2182511ANa;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        this.a.LJIIJ();
        CreativeMonitorExperiment.LJII("click_effect_tab", new AObjectS307S0100000_16(this, 1));
        C2182511ANa c2182511ANa = this.a;
        c2182511ANa.LJJJIL = c2182511ANa.LJJIJIIJI.LJJ(i).getName();
        List<EffectPointModel> currentEffect = null;
        if (this.a.LJJIJIIJI.getItem(i) instanceof C1AI1) {
            this.a.LJIIL();
            EffectPointModel effectPointModel = this.a.LJJIL;
            if (effectPointModel != null && !"0".equals(effectPointModel.getKey())) {
                if (!ProfileManager.VERSION.equals(this.a.LJJIL.getKey())) {
                    this.a.LJJI(true);
                    ArrayList arrayList = new ArrayList();
                    EffectPointModel effectPointModel2 = new EffectPointModel();
                    int startPoint = this.a.LJJIL.getStartPoint();
                    int endPoint = this.a.LJJIL.getEndPoint();
                    effectPointModel2.setUiStartPoint(startPoint);
                    effectPointModel2.setUiEndPoint(endPoint);
                    arrayList.add(effectPointModel2);
                    this.a.LJIJJ(arrayList, true, false);
                } else {
                    C2182511ANa c2182511ANa2 = this.a;
                    c2182511ANa2.LJIIIIZZ.LIZIZ(c2182511ANa2.LJJIIJZLJL, true);
                    this.a.LJIJJ(null, false, false);
                }
            } else {
                this.a.LJIIIIZZ.LIZIZ(0, true);
                this.a.LJIJJ(null, false, false);
            }
            this.a.LJJJIL = "time_effect";
            return;
        }
        if (C0S20.LIZ(this.a.LJJIJIIJI.LJJ(i).getKey())) {
            ActivityResultCaller activityResultCaller = this.a.LJJIJIIJI.c;
            if (activityResultCaller != null) {
                currentEffect = ((InterfaceC2182621ANl) activityResultCaller).getCurrentEffect();
            }
            this.a.LJJI(true);
            this.a.LJIJJ(currentEffect, true, false);
            return;
        }
        ActivityResultCaller activityResultCaller2 = this.a.LJJIJIIJI.c;
        if (activityResultCaller2 != null) {
            List<EffectPointModel> currentEffect2 = ((InterfaceC2182621ANl) activityResultCaller2).getCurrentEffect();
            C2182511ANa c2182511ANa3 = this.a;
            VEEffectSeekLayout vEEffectSeekLayout = c2182511ANa3.LJIIIIZZ;
            boolean z = c2182511ANa3.LJJII.LIZ;
            vEEffectSeekLayout.f.clear();
            vEEffectSeekLayout.f.addAll(currentEffect2);
            VEEffectSeekBar vEEffectSeekBar = vEEffectSeekLayout.a;
            vEEffectSeekBar.f = vEEffectSeekLayout.f;
            vEEffectSeekBar.g = z;
            vEEffectSeekBar.postInvalidate();
        }
        VEEffectSeekBar vEEffectSeekBar2 = this.a.LJIIIIZZ.a;
        if (vEEffectSeekBar2.f9687m) {
            vEEffectSeekBar2.f9687m = false;
            vEEffectSeekBar2.invalidate();
        }
        this.a.LJIJJ(null, false, false);
    }
}
