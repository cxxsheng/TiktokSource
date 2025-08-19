package X;

import android.graphics.Bitmap;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.util.ArrayList;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

/* renamed from: X.0Rwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC716520Rwt extends InterfaceC383470Ety {
    void Ap0(String str);

    MutableLiveData Ax();

    MutableLiveData Be();

    void CE0(C714510Rte c714510Rte);

    void Co(C715160Ruh c715160Ruh);

    void Cp0(int i, boolean z);

    MutableLiveData<C719460S3x> E30();

    MutableLiveData Ei1();

    void F81();

    int G61();

    MutableLiveData H51();

    void HQ(String str);

    MutableLiveData JF();

    MutableLiveData K31();

    MutableLiveData Ll();

    void Lq(boolean z, C744800T3j c744800T3j);

    ViewGroup.MarginLayoutParams NQ();

    MutableLiveData<Integer> Oz();

    MutableLiveData PX();

    FrameLayout Qs();

    int RF();

    MutableLiveData S();

    MutableLiveData SH();

    MutableLiveData<Boolean> Sh();

    void TX0(int i);

    void Uh1(boolean z);

    void VF(int i, boolean z);

    MutableLiveData Vi1();

    void WC(boolean z);

    void WF(boolean z);

    MutableLiveData X41();

    void XG0();

    @Deprecated(message = "not use in tiktok", replaceWith = @ReplaceWith(expression = "EditVolumeV2Api", imports = {}))
    void XL0(VEVolumeChangeOp vEVolumeChangeOp);

    MutableLiveData Xf();

    MutableLiveData Xf1();

    void Y61(C714480Rtb c714480Rtb);

    void YB(C0S24 c0s24);

    MutableLiveData<C715290Ruu> Z31();

    MutableLiveData aB();

    MutableLiveData ao();

    MutableLiveData ax0();

    void bg();

    void c11();

    MutableLiveData cJ0();

    LiveData<String> cT0(int i);

    ArrayList<EffectPointModel> ci();

    MutableLiveData e5();

    void e9(boolean z);

    MutableLiveData f2();

    boolean fG0(VEPreviewMusicParams vEPreviewMusicParams);

    void finish();

    void fv(String str);

    MutableLiveData<Bitmap> getFirstFrameBitmap();

    MutableLiveData<C0T5S> getPerformanceInfo();

    MutableLiveData gt();

    MutableLiveData hZ();

    MutableLiveData hw();

    MutableLiveData iU0();

    void ib0(C719460S3x c719460S3x);

    void iq0();

    void iy(int i);

    MutableLiveData jU();

    MutableLiveData k01();

    MutableLiveData kD0();

    MutableLiveData kM0();

    void kd0(int i, boolean z);

    MutableLiveData ke0();

    void lk1();

    MutableLiveData n4();

    void nf0();

    void pK0();

    MutableLiveData<C713010RrE> pN();

    MutableLiveData pQ0();

    InterfaceC714950RuM pY0();

    MutableLiveData qO();

    MutableLiveData r4();

    void s00(C715170Rui c715170Rui);

    C908020Zcz<C713310Rri> s20();

    VEVideoEditor sA();

    void sV0(FilterBean filterBean, FilterBean filterBean2, float f);

    C0S1J<C714970RuO> sg1();

    void t3(boolean z);

    void tc(boolean z, boolean z2, boolean z3);

    MutableLiveData tg1();

    MutableLiveData<Boolean> uq0();

    void vJ0(int i);

    void vT0(String str);

    MutableLiveData ve0();

    MutableLiveData wF0();

    MutableLiveData xa0();

    MutableLiveData xs0();
}
