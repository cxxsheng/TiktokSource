package X;

import android.R;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0WZO, reason: invalid class name */
/* loaded from: classes14.dex */
public class C0WZO extends Fragment {
    public final TransmitHandler c;
    public final C0WZQ d;
    public final C0WZP e;
    public ListAdapter f;
    public ListView g;
    public View h;
    public View j;
    public View k;
    public boolean l;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0WZQ] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0WZP] */
    public C0WZO() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "ListFragment_<init>_mHandler");
        this.c = transmitHandler;
        this.d = new Runnable() { // from class: X.0WZQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ListView listView = this.a.g;
                listView.focusableViewAvailable(listView);
            }
        };
        this.e = new AdapterView.OnItemClickListener() { // from class: X.0WZP
            @Override // android.widget.AdapterView.OnItemClickListener
            public final void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                this.a.getClass();
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        QmiHandler.removeCallbacks2(this.c, this.d);
        this.g = null;
        this.l = false;
        this.k = null;
        this.j = null;
        this.h = null;
        super.onDestroyView();
    }

    public final void uV() {
        if (this.g != null) {
            return;
        }
        View view = getView();
        if (view != null) {
            if (view instanceof ListView) {
                this.g = (ListView) view;
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, 16711681);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.empty);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                }
                this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, 16711682);
                this.k = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, 16711683);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.list);
                if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ListView)) {
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                        throw new RuntimeException("Your content must have a ListView whose id attribute is 'android.R.id.list'");
                    }
                    throw new RuntimeException("Content has view with id attribute 'android.R.id.list' that is not a ListView class");
                }
                ListView listView = (ListView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                this.g = listView;
                View view2 = this.h;
                if (view2 != null) {
                    listView.setEmptyView(view2);
                }
            }
            this.l = true;
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnItemClickListener(this.g, this.e);
            ListAdapter listAdapter = this.f;
            boolean z = false;
            if (listAdapter != null) {
                this.f = listAdapter;
                ListView listView2 = this.g;
                if (listView2 != null) {
                    listView2.setAdapter(listAdapter);
                    if (!this.l) {
                        if (requireView().getWindowToken() != null) {
                            z = true;
                        }
                        vV(true, z);
                    }
                }
            } else if (this.j != null) {
                vV(false, false);
            }
            this.c.post(this.d);
            return;
        }
        throw new IllegalStateException("Content view not yet created");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        uV();
    }

    public final void vV(boolean z, boolean z2) {
        uV();
        View view = this.j;
        if (view != null) {
            if (this.l == z) {
                return;
            }
            this.l = z;
            if (z) {
                if (z2) {
                    view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
                    this.k.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
                } else {
                    view.clearAnimation();
                    this.k.clearAnimation();
                }
                this.j.setVisibility(8);
                this.k.setVisibility(0);
                return;
            }
            if (z2) {
                view.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_in));
                this.k.startAnimation(AnimationUtils.loadAnimation(getContext(), R.anim.fade_out));
            } else {
                view.clearAnimation();
                this.k.clearAnimation();
            }
            this.j.setVisibility(0);
            this.k.setVisibility(8);
            return;
        }
        throw new IllegalStateException("Can't be used with a custom content view");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Context contextRequireContext = requireContext();
        FrameLayout frameLayout = new FrameLayout(contextRequireContext);
        LinearLayout linearLayout = new LinearLayout(contextRequireContext);
        linearLayout.setId(16711682);
        SceneContextHookUtil.setViewInvokePoint(linearLayout, "androidx.fragment.app.ListFragment.onCreateView()");
        linearLayout.setOrientation(1);
        linearLayout.setVisibility(8);
        linearLayout.setGravity(17);
        linearLayout.addView(new ProgressBar(contextRequireContext, null, R.attr.progressBarStyleLarge), new FrameLayout.LayoutParams(-2, -2));
        frameLayout.addView(linearLayout, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(contextRequireContext);
        frameLayout2.setId(16711683);
        SceneContextHookUtil.setViewInvokePoint(frameLayout2, "androidx.fragment.app.ListFragment.onCreateView()");
        TextView textView = new TextView(contextRequireContext);
        textView.setId(16711681);
        SceneContextHookUtil.setViewInvokePoint(textView, "androidx.fragment.app.ListFragment.onCreateView()");
        textView.setGravity(17);
        frameLayout2.addView(textView, new FrameLayout.LayoutParams(-1, -1));
        ListView listView = new ListView(contextRequireContext);
        listView.setId(R.id.list);
        SceneContextHookUtil.setViewInvokePoint(listView, "androidx.fragment.app.ListFragment.onCreateView()");
        listView.setDrawSelectorOnTop(false);
        frameLayout2.addView(listView, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }
}
