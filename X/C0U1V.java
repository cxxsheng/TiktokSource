package X;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.tabs.DuxTabLayout;
import com.bytedance.ies.dmt.ui.widget.NoScrollViewPager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.ui.ScenePageAdapter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.rectitle.RecTitleScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.style.TextStyleScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.template.TextTemplateScene;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.utils.NewCoverMob;
import com.ss.android.ugc.aweme.shortvideo.newcover.ICoverEditData;
import com.ss.android.ugc.aweme.shortvideo.newcover.NCChooseEditActivityParams;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0U1V, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U1V extends AbstractViewOnClickListenerC769810U1o {
    public static final /* synthetic */ KProperty<Object>[] z;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f2304t;
    public LinearLayout u;
    public DuxTabLayout.Tab v;
    public DuxTabLayout.Tab w;
    public DuxTabLayout.Tab x;
    public final C680150QfK y;

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final int LLJJIJIL() {
        return R.layout.__res_0x7f0d2d6d;
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final int LLJLLL() {
        return R.layout.__res_0x7f0d012e;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0U1V.class, "params", "getParams()Lcom/ss/android/ugc/aweme/shortvideo/newcover/NCChooseEditActivityParams;", 0);
        Reflection.property1(propertyReference1Impl);
        z = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final void LLL() {
        LinearLayout linearLayout = this.f2304t;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.u;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0U1V(ObjectContainer objectContainer) {
        super(objectContainer);
        Intrinsics.checkNotNullParameter(objectContainer, "objectContainer");
        this.y = C680170QfM.LIZ(this.a, NCChooseEditActivityParams.class);
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o, android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LLLIILIL(this, view);
        } else {
            OperateMonitor.onClick(view, C0U1V.class.getName());
            LLLIILIL(this, view);
        }
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final void LLJJJ(DuxTabLayout duxTabLayout) {
        Intrinsics.checkNotNullParameter(duxTabLayout, "duxTabLayout");
        DuxTabLayout.Tab tabLJIIJJI = duxTabLayout.LJIIJJI(-1);
        tabLJIIJJI.LIZIZ(R.string.__res_0x7f11719d);
        duxTabLayout.LIZJ(tabLJIIJJI, 0, false);
        this.v = tabLJIIJJI;
        DuxTabLayout.Tab tabLJIIJJI2 = duxTabLayout.LJIIJJI(-1);
        tabLJIIJJI2.LIZIZ(R.string.__res_0x7f1171a0);
        duxTabLayout.LIZJ(tabLJIIJJI2, 1, false);
        this.w = tabLJIIJJI2;
        DuxTabLayout.Tab tabLJIIJJI3 = duxTabLayout.LJIIJJI(-1);
        tabLJIIJJI3.LIZIZ(R.string.__res_0x7f11719e);
        duxTabLayout.LIZJ(tabLJIIJJI3, 2, false);
        this.x = tabLJIIJJI3;
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final void LLLFF(DuxTabLayout.Tab tab) throws Resources.NotFoundException {
        this.f = tab;
        if (Intrinsics.areEqual(tab, this.v)) {
            NoScrollViewPager noScrollViewPager = this.c;
            if (noScrollViewPager != null) {
                noScrollViewPager.setCurrentItem(0);
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(tab, this.w)) {
            NoScrollViewPager noScrollViewPager2 = this.c;
            if (noScrollViewPager2 == null) {
                return;
            }
            noScrollViewPager2.setCurrentItem(1);
            return;
        }
        NoScrollViewPager noScrollViewPager3 = this.c;
        if (noScrollViewPager3 == null) {
            return;
        }
        noScrollViewPager3.setCurrentItem(2);
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o, com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._6o_res_0x7f0a056f);
        this.f2304t = linearLayout;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, this);
        }
        this.u = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hh2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hfi);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        LLLIIIIL(this.w);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LLLIILIL(X.C0U1V r6, android.view.View r7) {
        /*
            r6.getClass()
            boolean r0 = com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils.isDoubleClick(r7)
            r4 = 0
            if (r0 != 0) goto L78
            if (r7 == 0) goto L75
            int r0 = r7.getId()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
            r3 = 8
            r2 = 0
            if (r5 == 0) goto L75
            int r1 = r5.intValue()
            r0 = 2131375136(0x7f0a3420, float:1.8370411E38)
            if (r1 != r0) goto L58
            android.widget.LinearLayout r0 = r6.f2304t
            if (r0 == 0) goto L29
            r0.setVisibility(r2)
        L29:
            android.widget.LinearLayout r0 = r6.u
            if (r0 == 0) goto L30
            r0.setVisibility(r3)
        L30:
            java.lang.String r0 = ""
            r6.LLLII(r0)
            com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager r1 = r6.n
            if (r1 == 0) goto L78
            X.0U1U r0 = r1.LIZJ()
            r0.LJI()
            java.util.List<X.0U1W> r0 = r1.f
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L48:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r0 = r1.next()
            X.0U1W r0 = (X.C0U1W) r0
            r0.LIZ()
            goto L48
        L58:
            int r1 = r5.intValue()
            r0 = 2131363183(0x7f0a056f, float:1.8346168E38)
            if (r1 != r0) goto L75
            android.widget.LinearLayout r0 = r6.f2304t
            if (r0 == 0) goto L68
            r0.setVisibility(r3)
        L68:
            android.widget.LinearLayout r0 = r6.u
            if (r0 == 0) goto L6f
            r0.setVisibility(r2)
        L6f:
            com.bytedance.dux.tabs.DuxTabLayout$Tab r0 = r6.w
            r6.LLLIIIIL(r0)
            goto L78
        L75:
            super.onClick(r7)
        L78:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> Lc4
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> Lc4
            if (r0 == 0) goto Ld0
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> Lc4
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> Lc4
            if (r0 == 0) goto Ld0
            java.lang.String r3 = defpackage.v2.LIZ()     // Catch: java.lang.Exception -> Lc4
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lc4
            r2.<init>()     // Catch: java.lang.Exception -> Lc4
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Exception -> Lc4
            r2.append(r0)     // Catch: java.lang.Exception -> Lc4
            java.lang.String r0 = ",2,"
            r2.append(r0)     // Catch: java.lang.Exception -> Lc4
            java.lang.String r0 = r6.toString()     // Catch: java.lang.Exception -> Lc4
            r2.append(r0)     // Catch: java.lang.Exception -> Lc4
            r1 = 44
            r2.append(r1)     // Catch: java.lang.Exception -> Lc4
            if (r7 == 0) goto Lb1
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Exception -> Lc4
            java.lang.String r4 = r0.getSimpleName()     // Catch: java.lang.Exception -> Lc4
        Lb1:
            r2.append(r4)     // Catch: java.lang.Exception -> Lc4
            r2.append(r1)     // Catch: java.lang.Exception -> Lc4
            r2.append(r3)     // Catch: java.lang.Exception -> Lc4
            java.lang.String r1 = r2.toString()     // Catch: java.lang.Exception -> Lc4
            X.0PsT<java.lang.String> r0 = X.C0XNL.LIZJ     // Catch: java.lang.Exception -> Lc4
            r0.LIZ(r1)     // Catch: java.lang.Exception -> Lc4
            return
        Lc4:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sho.edi.new4.fea.tex.TextScene"
            java.lang.String r2 = "com_ss_android_ugc_aweme_shortvideo_edit_newcover_feature_text_TextScene_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0U1V.LLLIILIL(X.0U1V, android.view.View):void");
    }

    @Override // X.AbstractViewOnClickListenerC769810U1o
    public final ScenePageAdapter LLLIIL(final AbstractC2274651Dts groupScene, final ICoverEditData publishEditModel, final NewCoverMob newCoverMob, final EffectTextManager effectTextManager, final C765800TuB c765800TuB) {
        Intrinsics.checkNotNullParameter(groupScene, "groupScene");
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        final NCChooseEditActivityParams nCChooseEditActivityParams = (NCChooseEditActivityParams) this.y.getValue(this, z[0]);
        return new ScenePageAdapter(groupScene, nCChooseEditActivityParams, publishEditModel, newCoverMob, effectTextManager, c765800TuB) { // from class: X.0lfQ
            public final NCChooseEditActivityParams a;
            public final ICoverEditData b;
            public final NewCoverMob c;
            public final EffectTextManager d;
            public final C765800TuB e;
            public final Map<Integer, AbstractC2201941Azt> f;

            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return 3;
            }

            @Override // com.bytedance.scene.ui.ScenePageAdapter
            public final AbstractC2201941Azt getItem(int i) {
                AbstractC2201941Azt recTitleScene;
                if (this.f.containsKey(Integer.valueOf(i))) {
                    Object obj = ((LinkedHashMap) this.f).get(Integer.valueOf(i));
                    Intrinsics.checkNotNull(obj);
                    return (AbstractC2201941Azt) obj;
                }
                if (i != 0) {
                    if (i != 1) {
                        recTitleScene = new TextStyleScene(this.d);
                    } else {
                        recTitleScene = new TextTemplateScene(this.d);
                    }
                } else {
                    recTitleScene = new RecTitleScene(this.a, this.b, this.c, this.d, this.e);
                }
                this.f.put(Integer.valueOf(i), recTitleScene);
                return recTitleScene;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(groupScene);
                Intrinsics.checkNotNullParameter(groupScene, "groupScene");
                Intrinsics.checkNotNullParameter(nCChooseEditActivityParams, "params");
                Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
                this.a = nCChooseEditActivityParams;
                this.b = publishEditModel;
                this.c = newCoverMob;
                this.d = effectTextManager;
                this.e = c765800TuB;
                this.f = new LinkedHashMap();
            }
        };
    }
}
