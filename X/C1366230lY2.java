package X;

import Y.AObjectS144S0100000_4;
import Y.AObjectS166S0100000_29;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.TimeDescConfig;
import com.ss.android.ugc.aweme.o.oseekbar.view.SeekBarState;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lY2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1366230lY2 extends AbstractC1362670lSI {
    public DuxTextView i;
    public DuxTextView j;
    public DuxImageView k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS166S0100000_29 f3271m;
    public final AObjectS144S0100000_4 n;
    public final AObjectS166S0100000_29 o;
    public final AObjectS166S0100000_29 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1366230lY2(OSeekbarConfig config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.f3271m = new AObjectS166S0100000_29(this, 178);
        this.n = new AObjectS144S0100000_4(this, 253);
        this.o = new AObjectS166S0100000_29(this, 177);
        this.p = new AObjectS166S0100000_29(this, 179);
    }

    public final String W(int i) {
        long jLongValue;
        NextLiveData<Long> nextLiveData;
        Long value;
        int iLJ = C568660MBx.LJ(i);
        C2337208z1 c2337208z1T = T();
        if (c2337208z1T != null && (nextLiveData = c2337208z1T.f1308m) != null && (value = nextLiveData.getValue()) != null) {
            jLongValue = value.longValue();
        } else {
            jLongValue = -1;
        }
        TimeDescConfig timeDescConfig = this.h.getTimeDescConfig();
        if (timeDescConfig != null && timeDescConfig.i && C568660MBx.LJ((int) jLongValue) / 3600 > 0) {
            return C568660MBx.LIZJ(iLJ);
        }
        return C568660MBx.LIZ(iLJ);
    }

    @Override // com.ss.android.ugc.aweme.o.oseekbar.presenter.BaseOSeekbarPresenter
    public final void V(OISeekbarModel oISeekbarModel) {
        NextLiveData<C2337008yz> nextLiveData;
        NextLiveData<Long> nextLiveData2;
        NextLiveData<Pair<SeekBarState.State, SeekBarState.State>> nextLiveData3;
        NextLiveData<C1366190lXy> nextLiveData4;
        long jLongValue;
        boolean z;
        Pair<Integer, Integer> pair;
        DuxImageView duxImageView;
        Pair<Float, Integer> pair2;
        DuxTextView duxTextView;
        Pair<Float, Integer> pair3;
        DuxTextView duxTextView2;
        int iIntValue;
        Pair<Integer, Integer> pair4;
        Pair<Integer, Integer> pair5;
        Pair<Integer, Integer> pair6;
        DuxImageView duxImageView2;
        Pair<Float, Integer> pair7;
        DuxTextView duxTextView3;
        Pair<Float, Integer> pair8;
        DuxTextView duxTextView4;
        int i;
        NextLiveData<C1366190lXy> nextLiveData5;
        C1366190lXy value;
        NextLiveData<Long> nextLiveData6;
        Long value2;
        this.h.getTimeDescConfig();
        try {
            this.i = (DuxTextView) getQuery().find(R.id.sq_).view();
            this.j = (DuxTextView) getQuery().find(R.id.srk).view();
            this.k = (DuxImageView) getQuery().find(R.id.srj).view();
            C2337208z1 c2337208z1T = T();
            if (c2337208z1T != null && (nextLiveData6 = c2337208z1T.f1308m) != null && (value2 = nextLiveData6.getValue()) != null) {
                jLongValue = value2.longValue();
            } else {
                jLongValue = -1;
            }
            DuxTextView duxTextView5 = this.i;
            if (duxTextView5 != null) {
                C2337208z1 c2337208z1T2 = T();
                if (c2337208z1T2 != null && (nextLiveData5 = c2337208z1T2.d) != null && (value = nextLiveData5.getValue()) != null) {
                    i = value.LIZ;
                } else {
                    i = 0;
                }
                duxTextView5.setText(W(i));
            }
            DuxTextView duxTextView6 = this.j;
            if (duxTextView6 != null) {
                duxTextView6.setText(W((int) jLongValue));
            }
            this.h.getTimeDescConfig();
            if (oISeekbarModel != null && oISeekbarModel.LJI()) {
                z = true;
            } else {
                z = false;
            }
            if (z || (oISeekbarModel != null && oISeekbarModel.LJFF())) {
                TimeDescConfig timeDescConfig = this.h.getTimeDescConfig();
                if (timeDescConfig != null && (pair3 = timeDescConfig.b) != null && (duxTextView2 = this.i) != null) {
                    duxTextView2.setTextSize(pair3.getSecond().intValue(), pair3.getFirst().floatValue());
                }
                TimeDescConfig timeDescConfig2 = this.h.getTimeDescConfig();
                if (timeDescConfig2 != null && (pair2 = timeDescConfig2.d) != null && (duxTextView = this.j) != null) {
                    duxTextView.setTextSize(pair2.getSecond().intValue(), pair2.getFirst().floatValue());
                }
                TimeDescConfig timeDescConfig3 = this.h.getTimeDescConfig();
                if (timeDescConfig3 != null && (pair = timeDescConfig3.f) != null && (duxImageView = this.k) != null) {
                    ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.width = pair.getFirst().intValue();
                        layoutParams.height = pair.getSecond().intValue();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
            } else {
                TimeDescConfig timeDescConfig4 = this.h.getTimeDescConfig();
                if (timeDescConfig4 != null && (pair8 = timeDescConfig4.c) != null && (duxTextView4 = this.i) != null) {
                    duxTextView4.setTextSize(pair8.getSecond().intValue(), pair8.getFirst().floatValue());
                }
                TimeDescConfig timeDescConfig5 = this.h.getTimeDescConfig();
                if (timeDescConfig5 != null && (pair7 = timeDescConfig5.e) != null && (duxTextView3 = this.j) != null) {
                    duxTextView3.setTextSize(pair7.getSecond().intValue(), pair7.getFirst().floatValue());
                }
                TimeDescConfig timeDescConfig6 = this.h.getTimeDescConfig();
                if (timeDescConfig6 != null && (pair6 = timeDescConfig6.g) != null && (duxImageView2 = this.k) != null) {
                    ViewGroup.LayoutParams layoutParams2 = duxImageView2.getLayoutParams();
                    if (layoutParams2 != null) {
                        layoutParams2.width = pair6.getFirst().intValue();
                        layoutParams2.height = pair6.getSecond().intValue();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView2, layoutParams2);
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                    }
                }
            }
            this.h.getTimeDescConfig();
            this.h.getTimeDescConfig();
            this.h.getTimeDescConfig();
            this.h.getTimeDescConfig();
            TimeDescConfig timeDescConfig7 = this.h.getTimeDescConfig();
            if (timeDescConfig7 != null && timeDescConfig7.h != null) {
                View view = getView();
                TimeDescConfig timeDescConfig8 = this.h.getTimeDescConfig();
                int iIntValue2 = -1;
                if (timeDescConfig8 != null && (pair5 = timeDescConfig8.h) != null) {
                    iIntValue = pair5.getFirst().intValue();
                } else {
                    iIntValue = -1;
                }
                TimeDescConfig timeDescConfig9 = this.h.getTimeDescConfig();
                if (timeDescConfig9 != null && (pair4 = timeDescConfig9.h) != null) {
                    iIntValue2 = pair4.getSecond().intValue();
                }
                ViewExtensionFunctionsKt.setMargin(view, -1, iIntValue, -1, iIntValue2);
            }
            getView().setVisibility(8);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.ose.pre.tim29", "inv", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C2337208z1 c2337208z1T3 = T();
        if (c2337208z1T3 != null && (nextLiveData4 = c2337208z1T3.d) != null) {
            nextLiveData4.observe(getQContext().lifecycleOwner(), this.f3271m, this.h.e);
        }
        TimeDescConfig timeDescConfig10 = this.h.getTimeDescConfig();
        if (timeDescConfig10 != null && timeDescConfig10.j) {
            C2337208z1 c2337208z1T4 = T();
            if (c2337208z1T4 != null && (nextLiveData3 = c2337208z1T4.i) != null) {
                nextLiveData3.observe(getQContext().lifecycleOwner(), this.p, this.h.e);
            }
        } else {
            C2337208z1 c2337208z1T5 = T();
            if (c2337208z1T5 != null && (nextLiveData = c2337208z1T5.a) != null) {
                nextLiveData.observe(getQContext().lifecycleOwner(), this.n, this.h.e);
            }
        }
        C2337208z1 c2337208z1T6 = T();
        if (c2337208z1T6 != null && (nextLiveData2 = c2337208z1T6.f1308m) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), this.o, this.h.e);
        }
    }
}
