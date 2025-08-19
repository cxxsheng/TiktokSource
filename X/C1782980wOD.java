package X;

import Y.AObjectS172S0100000_35;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import t.TimonTransmit;

/* renamed from: X.0wOD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1782980wOD extends AbstractC20033213Jv {

    /* renamed from: m, reason: collision with root package name */
    public static final String[] f3749m = {"0MB/s", "2MB/s", "4MB/s", "6MB/s"};
    public static final String[] n = {"0sec", "5sec", "10sec", "15sec", "20sec"};
    public ViewGroup c;
    public ScrollView d;
    public TextView e;
    public final List<String> f;
    public C1782940wO9 g;
    public final C1783010wOG h;
    public C1782940wO9 j;
    public PthreadTimer k;
    public final List<Integer> l;

    @Override // X.AbstractC20033213Jv, X.C1HPK
    public final void ar() {
    }

    @Override // X.AbstractC20033213Jv, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/video/widget/MDLEventFragment";
    }

    @Override // X.AbstractC20033213Jv, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MDLEventFragment";
    }

    public C1782980wOD() {
        QArchLiveData<List<Integer>> qArchLiveData;
        C1783010wOG c1783010wOGYk1 = C1783010wOG.Yk1();
        this.h = c1783010wOGYk1;
        if (c1783010wOGYk1 != null && (qArchLiveData = c1783010wOGYk1.a) != null) {
            qArchLiveData.observe(this, new AObjectS172S0100000_35(this, 4));
        }
        this.l = new ArrayList();
        this.f = new ArrayList();
    }

    public final void vV() {
        if (this.k == null && this.j != null && this.l != null) {
            PthreadTimer pthreadTimer = new PthreadTimer("MDLEventFragment");
            this.k = pthreadTimer;
            pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0wOE
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        LIZ();
                    } finally {
                        StackCarrier.restore(this);
                    }
                }

                public final void LIZ() {
                    int iLJIILIIL;
                    if (C1690690tzM.LIZJ() != null) {
                        iLJIILIIL = (int) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJIILIIL();
                    } else {
                        iLJIILIIL = 0;
                    }
                    if (((ArrayList) this.b.l).size() >= this.b.j.getDataSize() && this.b.j.getDataSize() > 0) {
                        ((ArrayList) this.b.l).remove(0);
                    }
                    ((ArrayList) this.b.l).add(Integer.valueOf(iLJIILIIL));
                    C1782980wOD c1782980wOD = this.b;
                    C1782940wO9 c1782940wO9 = c1782980wOD.j;
                    c1782940wO9.n = c1782980wOD.l;
                    c1782940wO9.postInvalidate();
                }
            }, 0L, LivePhotoEditExperiments.DEFAULT);
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            PthreadTimer pthreadTimer = this.k;
            if (pthreadTimer != null) {
                pthreadTimer.cancel();
                this.k = null;
                return;
            }
            return;
        }
        vV();
    }

    @Override // X.AbstractC20033213Jv, X.C1HPK
    public final void onPreparePlay(String str) {
        TextView textView = this.e;
        if (textView != null) {
            uV(textView, "");
        } else {
            ((ArrayList) this.f).add("");
        }
        ((ArrayList) this.l).clear();
        C1782940wO9 c1782940wO9 = this.j;
        if (c1782940wO9 != null) {
            c1782940wO9.n = this.l;
            c1782940wO9.postInvalidate();
        }
    }

    @Override // X.AbstractC20033213Jv, X.C1HPK
    public void onMdlEvent(C1970407gx c1970407gx) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("[%s]%s\n", new SimpleDateFormat("HH:mm:ss").format(new Date(System.currentTimeMillis())), c1970407gx.toString(), Locale.US));
        TextView textView = this.e;
        if (textView != null) {
            uV(textView, sb.toString());
        } else {
            ((ArrayList) this.f).add(sb.toString());
        }
    }

    public final void uV(TextView textView, String str) {
        if (str.isEmpty()) {
            textView.setText("");
        } else {
            textView.append(str);
        }
        ScrollView scrollView = this.d;
        if (scrollView != null) {
            TimonTransmit.android_view_View_post(scrollView, new Runnable() { // from class: X.0wOH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.d.fullScroll(130);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, final ViewGroup viewGroup, Bundle bundle) {
        if (this.c == null) {
            this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d2813, viewGroup, false);
        }
        if (this.d == null) {
            this.d = (ScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.qmv);
        }
        if (this.e == null) {
            this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.qmw);
        }
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            uV(this.e, (String) it.next());
        }
        ((ArrayList) this.f).clear();
        if (this.g == null) {
            final FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            final FrameLayout frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.r3_);
            TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.0wOB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1782980wOD c1782980wOD = this.d;
                    C1782970wOC c1782970wOC = new C1782970wOC(viewGroup.getContext());
                    c1782970wOC.LIZ.a = frameLayout.getWidth();
                    c1782970wOC.LIZ.b = frameLayout.getHeight();
                    int width = (frameLayout.getWidth() * 100) / 60000;
                    C1782940wO9 c1782940wO9 = c1782970wOC.LIZ;
                    c1782940wO9.c = width;
                    String[] strArr = C1782980wOD.f3749m;
                    c1782940wO9.d = strArr.length;
                    c1782940wO9.e = 6000;
                    c1782940wO9.g = "speed(KB/s)";
                    c1782940wO9.f = strArr;
                    c1782940wO9.q = -256;
                    c1782940wO9.i = 60;
                    int i = c1782940wO9.a - 60;
                    c1782940wO9.k = i;
                    int i2 = c1782940wO9.b - 70;
                    c1782940wO9.l = i2;
                    c1782940wO9.j = i2 + 70;
                    c1782940wO9.f3748m = i / width;
                    c1782980wOD.g = c1782940wO9;
                    frameLayout.addView(this.d.g, layoutParams);
                    C1782980wOD c1782980wOD2 = this.d;
                    C1783010wOG c1783010wOG = c1782980wOD2.h;
                    if (c1783010wOG != null) {
                        c1783010wOG.d = c1782980wOD2.g.getDataSize();
                        final C1783010wOG c1783010wOG2 = this.d.h;
                        if (c1783010wOG2.c == null && c1783010wOG2.d > 0) {
                            PthreadTimer pthreadTimer = new PthreadTimer("etworkSpeedVM");
                            c1783010wOG2.c = pthreadTimer;
                            pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0wOF
                                public CallbackRunnable _d_p;

                                @Override // java.util.TimerTask, java.lang.Runnable
                                public final void run() {
                                    try {
                                        StackCarrier.replay(this);
                                        LIZ();
                                    } finally {
                                        StackCarrier.restore(this);
                                    }
                                }

                                public final void LIZ() {
                                    int iLIZLLL = C20049013Px.LIZLLL();
                                    int size = ((ArrayList) c1783010wOG2.b).size();
                                    C1783010wOG c1783010wOG3 = c1783010wOG2;
                                    int i3 = c1783010wOG3.d;
                                    if (size >= i3 && i3 > 0) {
                                        ((ArrayList) c1783010wOG3.b).remove(0);
                                    }
                                    ((ArrayList) c1783010wOG2.b).add(Integer.valueOf(iLIZLLL));
                                    C1783010wOG c1783010wOG4 = c1783010wOG2;
                                    c1783010wOG4.a.postValue(c1783010wOG4.b);
                                }
                            }, 0L, 100);
                        }
                    }
                }
            });
        }
        if (this.j == null) {
            final FrameLayout frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.tkm);
            final FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            TimonTransmit.android_view_View_post(frameLayout2, new Runnable() { // from class: X.0wOA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1782980wOD c1782980wOD = this.d;
                    C1782970wOC c1782970wOC = new C1782970wOC(viewGroup.getContext());
                    c1782970wOC.LIZ.a = frameLayout2.getWidth();
                    c1782970wOC.LIZ.b = frameLayout2.getHeight();
                    int width = (frameLayout2.getWidth() * LivePhotoEditExperiments.DEFAULT) / 60000;
                    C1782940wO9 c1782940wO9 = c1782970wOC.LIZ;
                    c1782940wO9.c = width;
                    String[] strArr = C1782980wOD.n;
                    c1782940wO9.d = strArr.length;
                    c1782940wO9.e = 30000;
                    c1782940wO9.g = "buffer(msec)";
                    c1782940wO9.f = strArr;
                    c1782940wO9.q = -256;
                    c1782940wO9.i = 60;
                    int i = c1782940wO9.a - 60;
                    c1782940wO9.k = i;
                    int i2 = c1782940wO9.b - 70;
                    c1782940wO9.l = i2;
                    c1782940wO9.j = i2 + 70;
                    c1782940wO9.f3748m = i / width;
                    c1782980wOD.j = c1782940wO9;
                    frameLayout2.addView(this.d.j, layoutParams2);
                    this.d.vV();
                }
            });
        }
        return this.c;
    }
}
