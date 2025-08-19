package X;

import Y.ACListenerS54S0100000_17;
import Y.AObjectS141S0100000_1;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.model.EffectTextModel;
import com.ss.android.ugc.aweme.editSticker.text.EditTextStickerViewModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextBean;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr;
import com.ss.android.ugc.gamora.editor.cover.title.RecTitleFragment;
import com.ss.android.ugc.gamora.editor.cover.title.widget.RecTextViewWithImg;
import com.ss.android.ugc.gamora.editor.cover.title.widget.RecTitleTabLayout;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C744050T0m extends EffectTextMgr {
    public final C744080T0p LJIJI;
    public final EditTextStickerViewModel LJIJJ;

    @Override // com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr
    public final void LJIIIIZZ(boolean z) {
        if (z) {
            this.LJIJ.c.setValue(C744300T1l.LJIIIIZZ(this.LJII.getTextWrapList()));
        } else {
            this.LJIJ.b.setValue(Integer.valueOf(this.LJIJJ.Yk1()));
            C744000T0h c744000T0h = this.LJIJ;
            c744000T0h.e.setValue(c744000T0h.c.getValue());
        }
    }

    @Override // com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr
    public final void LIZ(List<EffectTextBean> beans) {
        EffectTextBean next;
        Intrinsics.checkNotNullParameter(beans, "beans");
        Iterator<EffectTextBean> it = beans.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LJ.LIZ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        EffectTextBean effectTextBean = next;
        if (effectTextBean != null) {
            Effect effect = effectTextBean.LIZ;
            String string = this.LIZ.getString(R.string.__res_0x7f116b84);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            effect.setName(string);
            effectTextBean.LIZ.setEffectId("standard");
            return;
        }
        Effect effect2 = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
        effect2.setEffectId("standard");
        String string2 = this.LIZ.getString(R.string.__res_0x7f116b84);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        effect2.setName(string2);
        ((ArrayList) beans).add(0, new EffectTextBean(effect2, new C0T11(true, false)));
    }

    public C744050T0m(FragmentActivity appCompatActivity, C744080T0p info) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "appCompatActivity");
        Intrinsics.checkNotNullParameter(info, "info");
        FrameLayout frameLayout = info.LIZLLL;
        FrameLayout frameLayout2 = info.LJ;
        EffectTextModel effectTextModel = info.LJII;
        C744170T0y c744170T0y = new C744170T0y(0);
        c744170T0y.LJ = false;
        super(appCompatActivity, frameLayout, frameLayout2, effectTextModel, c744170T0y);
        this.LJIJI = info;
        this.LJIJJ = this.LJIIJ.LJFF();
    }

    @Override // com.ss.android.ugc.gamora.editor.cover.text.effect.EffectTextMgr
    public final void LJIIIZ(EffectTextBean bean, String str) {
        Intrinsics.checkNotNullParameter(bean, "bean");
        super.LJIIIZ(bean, this.LJIJ.e.getValue());
        this.LJIJ.b.setValue(Integer.valueOf(this.LJIJJ.Yk1()));
    }

    public final void LJIIJ(FrameLayout panelContainer, final FragmentManager fm) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(fm, "fm");
        Intrinsics.checkNotNullParameter(panelContainer, "panelContainer");
        View.inflate(panelContainer.getContext(), R.layout.__res_0x7f0d027f, panelContainer);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(panelContainer, R.id.s29);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(panelContainer, R.id.s3l);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(panelContainer, R.id.vie);
        ViewPager viewPager = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewPager != null) {
            viewPager.setAdapter(new FragmentPagerAdapter(fm) { // from class: X.0T18
                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return 2;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(fm);
                    Intrinsics.checkNotNullParameter(fm, "fm");
                }

                @Override // androidx.fragment.app.FragmentPagerAdapter
                public final Fragment getItem(int i) {
                    if (i == 1) {
                        return new C744070T0o();
                    }
                    return new RecTitleFragment();
                }
            });
            viewPager.addOnPageChangeListener(new C2235351CUg((TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0T0d
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(int i) {
                    String str;
                    if (i == 0) {
                        str = MiPushMessage.KEY_TITLE;
                    } else {
                        str = "front";
                    }
                    InterfaceC743950T0c interfaceC743950T0c = this.a.LJIIJJI;
                    if (interfaceC743950T0c != null) {
                        interfaceC743950T0c.LJIIIZ(str);
                    }
                }
            });
        }
        RecTitleTabLayout recTitleTabLayout = (RecTitleTabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (recTitleTabLayout != null) {
            recTitleTabLayout.setupWithViewPager(viewPager);
            recTitleTabLayout.removeAllTabs();
            C1374850llw c1374850llwNewTab = recTitleTabLayout.newTab();
            Context context = recTitleTabLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1369710lde c1369710lde = new C1369710lde(context, 0);
            c1369710lde.setSelectColor(recTitleTabLayout.getSelectColor());
            c1369710lde.setUnSelectColor(recTitleTabLayout.getUnSelectColor());
            c1369710lde.setText(c1369710lde.getContext().getString(R.string.__res_0x7f111fb6));
            c1374850llwNewTab.LJ = c1369710lde;
            c1374850llwNewTab.LIZJ();
            recTitleTabLayout.addTab(c1374850llwNewTab, true);
            C1374850llw c1374850llwNewTab2 = recTitleTabLayout.newTab();
            Context context2 = recTitleTabLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            C1369710lde c1369710lde2 = new C1369710lde(context2, 0);
            c1369710lde2.setSelectColor(recTitleTabLayout.getSelectColor());
            c1369710lde2.setUnSelectColor(recTitleTabLayout.getUnSelectColor());
            c1369710lde2.setText(c1369710lde2.getContext().getString(R.string.__res_0x7f111fb5));
            c1374850llwNewTab2.LJ = c1369710lde2;
            c1374850llwNewTab2.LIZJ();
            recTitleTabLayout.addTab(c1374850llwNewTab2, false);
        }
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (frameLayout != null) {
            RecTextViewWithImg recTextViewWithImg = (RecTextViewWithImg) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.vif);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS54S0100000_17(this, 70));
            recTextViewWithImg.getTextView().setText(this.LIZ.getString(R.string.__res_0x7f11766d));
            recTextViewWithImg.getImgView().setImageResource(R.drawable.__res_0x7f0806ca);
            this.LJIJ.b.observe(this.LIZ, new AObjectS141S0100000_1(frameLayout, 71));
        }
        C0T0S c0t0s = this.LJIIJ;
        c0t0s.L = new ALambdaS542S0200000_17(this, c0t0s, 105);
        c0t0s.M = new ALambdaS848S0100000_17(this, 889);
        c0t0s.N = new ALambdaS848S0100000_17(this, 890);
    }
}
