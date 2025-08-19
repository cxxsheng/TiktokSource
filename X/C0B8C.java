package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.media.BdpMediaEntity;
import com.bytedance.bdp.appbase.media.chooser.BdpMediaPickActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0B8C, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0B8C extends Fragment implements View.OnClickListener, ViewPager.OnPageChangeListener, SceneInterface {
    public BdpMediaPickActivity c;
    public TextView d;
    public ImageView e;
    public Button f;
    public LinearLayout g;
    public ImageView h;
    public ViewPager j;
    public ArrayList<BdpMediaEntity> k;
    public ArrayList<BdpMediaEntity> l;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/bdp/appbase/media/chooser/view/BdpMediaPickPreviewFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "BdpMediaPickPreviewFragment";
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            uV(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            uV(this, view);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        TextView textView = this.d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append("/");
        sb.append(this.k.size());
        textView.setText(StringBuilderCache.release(sb));
        this.h.setSelected(this.l.contains(this.k.get(i)));
    }

    public static void uV(C0B8C c0b8c, View view) {
        String simpleName;
        if (view == c0b8c.e) {
            BdpMediaPickActivity bdpMediaPickActivity = c0b8c.c;
            bdpMediaPickActivity.f.notifyDataSetChanged();
            bdpMediaPickActivity.setupBtnText();
            c0b8c.c.getSupportFragmentManager().popBackStackImmediate();
        } else if (view == c0b8c.f) {
            c0b8c.c.done(c0b8c.l);
        } else if (view == c0b8c.g) {
            BdpMediaEntity bdpMediaEntity = c0b8c.k.get(c0b8c.j.getCurrentItem());
            boolean zContains = c0b8c.l.contains(bdpMediaEntity);
            c0b8c.h.setSelected(!zContains);
            if (!zContains) {
                c0b8c.l.add(bdpMediaEntity);
            } else {
                c0b8c.l.remove(bdpMediaEntity);
            }
            int size = c0b8c.l.size();
            int size2 = c0b8c.k.size();
            Button button = c0b8c.f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c0b8c.getString(R.string.__res_0x7f110c93));
            sb.append("(");
            sb.append(size);
            sb.append("/");
            sb.append(size2);
            sb.append(")");
            button.setText(StringBuilderCache.release(sb));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(c0b8c.toString());
                sb2.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.med.cho3.v.BdpMediaPickPreviewFragment", "com_bytedance_bdp_appbase_media_chooser_view_BdpMediaPickPreviewFragment_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d059d, viewGroup, false);
        this.e = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aw5);
        this.g = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aw8);
        this.h = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aw7);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aw4);
        this.f = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.aw_);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, this);
        this.j = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.viewpager);
        if (getActivity() != null && (getActivity() instanceof BdpMediaPickActivity)) {
            BdpMediaPickActivity bdpMediaPickActivity = (BdpMediaPickActivity) getActivity();
            this.c = bdpMediaPickActivity;
            this.k = bdpMediaPickActivity.f.c;
            ArrayList<BdpMediaEntity> arrayList = new ArrayList<>();
            this.l = arrayList;
            arrayList.addAll(this.k);
            this.h.setSelected(true);
            int size = this.k.size();
            Button button = this.f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(getString(R.string.__res_0x7f110c93));
            sb.append("(");
            sb.append(size);
            sb.append("/");
            sb.append(size);
            sb.append(")");
            button.setText(StringBuilderCache.release(sb));
            TextView textView = this.d;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("1/");
            sb2.append(this.k.size());
            textView.setText(StringBuilderCache.release(sb2));
            final ArrayList arrayList2 = new ArrayList();
            Iterator<BdpMediaEntity> it = this.k.iterator();
            while (it.hasNext()) {
                BdpMediaEntity next = it.next();
                C1782180wMv c1782180wMv = new C1782180wMv();
                Bundle bundle2 = new Bundle();
                bundle2.putParcelable("media", next);
                c1782180wMv.setArguments(bundle2);
                arrayList2.add(c1782180wMv);
            }
            final FragmentManager childFragmentManager = getChildFragmentManager();
            this.j.setAdapter(new FragmentStatePagerAdapter(childFragmentManager, arrayList2) { // from class: X.0B8D
                public final List<Fragment> a;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    return this.a.size();
                }

                @Override // androidx.fragment.app.FragmentStatePagerAdapter
                public final Fragment getItem(int i) {
                    return this.a.get(i);
                }

                {
                    this.a = arrayList2;
                }
            });
            this.j.addOnPageChangeListener(this);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
