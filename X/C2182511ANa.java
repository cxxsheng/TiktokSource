package X;

import Y.ACListenerS82S0100000_46;
import Y.AContinuationS690S0100000_46;
import Y.AObjectS307S0100000_16;
import Y.AObjectS80S1200000_46;
import android.graphics.Bitmap;
import android.view.KeyEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.effect.NoScrollViewPager;
import com.ss.android.ugc.aweme.effect.TimeEffectMobHelper;
import com.ss.android.ugc.aweme.effect.VEEffectSeekLayout;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditView;
import com.ss.android.ugc.aweme.shortvideo.edit.CutVideoReverseVideoGenerator;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.EffectChooseVideoCoverView;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.widget.statusview.AVStatusView;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VERecordData;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.1ANa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182511ANa {
    public static final /* synthetic */ int LJJLIIIJL = 0;
    public VideoPublishEditModel LIZ;
    public InterfaceC752300TWf LIZIZ;
    public C908020Zcz LIZJ;
    public MutableLiveData<C715290Ruu> LIZLLL;
    public C0S1J LJ;
    public MutableLiveData<Boolean> LJFF;
    public HandlerC285110Azi LJI;
    public LifecycleOwner LJII;
    public VEEffectSeekLayout LJIIIIZZ;
    public LinearLayout LJIIIZ;
    public FrameLayout LJIIJ;
    public ImageView LJIIJJI;
    public RelativeLayout LJIIL;
    public TextView LJIILIIL;
    public RelativeLayout LJIILJJIL;
    public LinearLayout LJIILL;
    public AVStatusView LJIILLIIL;
    public TextView LJIIZILJ;
    public TextView LJIJ;
    public NoScrollViewPager LJIJI;
    public StyleTabLayout LJIJJ;
    public EffectChooseVideoCoverView LJIJJLI;
    public VideoEditView LJIL;
    public CutMultiVideoViewModel LJJ;
    public C0S4B LJJI;
    public C0S1H LJJIFFI;
    public C741620SwH LJJII;
    public VideoCoverDataSource LJJIII;
    public C2182571ANg LJJIIJ;
    public int LJJIIJZLJL;
    public RunnableC2182561ANf LJJIIZ;
    public RunnableC2182611ANk LJJIIZI;
    public View LJJIJ;
    public C741540Sw9 LJJIJIIJI;
    public boolean LJJIJIIJIL;
    public FragmentActivity LJJIJIL;
    public InterfaceC716520Rwt LJJIJL;
    public InterfaceC730710Seg LJJIJLIJ;
    public EffectPointModel LJJIL;
    public EffectPointModel LJJIZ;
    public C714970RuO LJJJ;
    public String LJJJIL;
    public ArrayList<EffectPointModel> LJJJJ;
    public ArrayList<EffectPointModel> LJJJJI;
    public MutableLiveData<Bitmap> LJJJJJ;
    public MutableLiveData<Boolean> LJJJJJL;
    public HandlerC285110Azi LJJJJL;
    public EditEffectVideoModel LJJJJLI;
    public InterfaceC741440Svz LJJJJLL;
    public C756190Teg LJJJJZ;
    public C2182521ANb LJJJJZI;
    public C0GX3 LJJJLIIL;
    public InterfaceC2182651ANo LJJJLZIJ;
    public String LJJJZ;
    public int LJJL;
    public C1374850llw LJJLI;
    public View LJJLIIIJILLIZJL;
    public View LJJLIIIJJI;
    public final C1ANW LJJJI = new C1ANW();
    public int LJJJJIZL = -1;
    public final C1ANY LJJJLL = new C0GR3() { // from class: X.1ANY
        @Override // X.C0GR3
        public final boolean onKeyDown(int i, KeyEvent keyEvent) {
            C2182511ANa c2182511ANa = this.a;
            if (i == 4) {
                if (c2182511ANa.LJJIJIIJIL) {
                    TextView textView = c2182511ANa.LJIJ;
                    if (textView != null) {
                        textView.performClick();
                        return true;
                    }
                    return true;
                }
                return false;
            }
            c2182511ANa.getClass();
            return false;
        }
    };
    public boolean LJJLIIIIJ = false;
    public boolean LJJLIIIJ = true;
    public final RunnableC2182591ANi LJJLIIIJJIZ = new Runnable() { // from class: X.1ANi
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C2182511ANa c2182511ANa = this.a;
            if (c2182511ANa.LJJIFFI == null) {
                return;
            }
            this.a.LJJII((int) c2182511ANa.LJJII.LIZJ(), false);
            C2182511ANa c2182511ANa2 = this.a;
            c2182511ANa2.LJJJJL.postDelayed(c2182511ANa2.LJJLIIIJJIZ, 0L);
        }
    };

    public final boolean LJIIIIZZ() {
        C0S1H c0s1h = this.LJJIFFI;
        if (c0s1h == null || c0s1h.getState() != VEEditor.VEState.STARTED) {
            return false;
        }
        return true;
    }

    public final void LJIILJJIL() {
        this.LJJIIZ = null;
        this.LJJIIZI = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJI, null);
        QmiHandler.removeCallbacksAndMessages2(this.LJJJJL, null);
    }

    public final int LJFF() {
        if (this.LJIIJ.getHeight() == 0) {
            return (int) UIUtils.dip2Px(this.LJJIJIL, 276.0f);
        }
        return this.LJIIJ.getHeight() + 16;
    }

    public final int LJI() {
        if (this.LJIILJJIL.getHeight() == 0) {
            return (int) UIUtils.dip2Px(this.LJJIJIL, 56.0f);
        }
        return this.LJIILJJIL.getHeight();
    }

    public final int LJII() {
        return (((C706770RhA.LIZJ(this.LJJIJIL) - LJI()) - LJFF()) - C706770RhA.LJIILIIL(this.LJJIJIL)) - C706770RhA.LJFF(this.LJJIJIL);
    }

    public final void LJIIJ() {
        this.LIZLLL.setValue(C715290Ruu.LIZJ());
        LIZJ(false);
        C0SVS.LIZ(this.LJIIJJI, true);
        ImageView imageView = this.LJIIJJI;
        if (imageView != null && !this.LJJLIIIJ) {
            imageView.setVisibility(0);
        }
    }

    public final void LJIIJJI() {
        this.LIZLLL.setValue(C715290Ruu.LIZ());
        C0SVS.LIZ(this.LJIIJJI, false);
        LIZJ(true);
        ImageView imageView = this.LJIIJJI;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public final void LJJIIJ() {
        ((LiveData) this.LJJJJLI.g.getValue()).setValue(Float.valueOf(this.LJIL.getSelectedTime()));
        LJJIIJZLJL(true);
    }

    public final boolean LIZ() {
        if (!this.LJJIJIIJIL) {
            return true;
        }
        if (!this.LJJII.LIZLLL()) {
            return false;
        }
        MutableLiveData<C715290Ruu> mutableLiveData = this.LIZLLL;
        long j = this.LJJJI.LIZIZ;
        if (j < 0) {
            j = 0;
        }
        mutableLiveData.setValue(C715290Ruu.LIZLLL(j));
        LJJII((int) this.LJJJI.LIZJ, false);
        LJIIJ();
        return true;
    }

    public final void LJIIL() {
        InterfaceC752300TWf interfaceC752300TWf = this.LIZIZ;
        if (interfaceC752300TWf instanceof CutVideoReverseVideoGenerator) {
            CutVideoReverseVideoGenerator cutVideoReverseVideoGenerator = (CutVideoReverseVideoGenerator) interfaceC752300TWf;
            VERecordData recordVEData = C0S71.LIZJ(this.LIZ.multiEditVideoRecordData.curMultiEditVideoRecordData);
            EditPreviewInfo editPreviewInfo = this.LIZ.getPreviewInfo();
            cutVideoReverseVideoGenerator.getClass();
            Intrinsics.checkNotNullParameter(recordVEData, "recordVEData");
            Intrinsics.checkNotNullParameter(editPreviewInfo, "editPreviewInfo");
            cutVideoReverseVideoGenerator.LIZIZ = recordVEData;
            cutVideoReverseVideoGenerator.LIZJ = editPreviewInfo;
        }
        this.LIZIZ.prepare().continueWith(new AContinuationS690S0100000_46(this, 2), Task.UI_THREAD_EXECUTOR);
    }

    public final void LIZLLL() {
        if (this.LJJIFFI == null) {
            return;
        }
        int iLIZIZ = (int) this.LJJII.LIZIZ();
        long jLIZJ = this.LJJII.LIZJ();
        if ((!this.LJJII.LIZ && Math.abs(iLIZIZ - this.LJJIFFI.getDuration()) <= 80) || (this.LJJII.LIZ && Math.abs(iLIZIZ - this.LJJIFFI.getDuration()) <= 80)) {
            this.LIZLLL.setValue(C715290Ruu.LIZLLL(0L));
        } else {
            C1ANW c1anw = this.LJJJI;
            long j = iLIZIZ;
            c1anw.LIZIZ = j;
            c1anw.LIZJ = jLIZJ;
            this.LIZLLL.setValue(C715290Ruu.LIZLLL(j));
        }
        LJIIJJI();
    }

    public final void LJIILLIIL() {
        EffectPointModel effectPointModel;
        LJJII(0, false);
        int iLJJJJI = this.LJJIFFI.LJJJJI();
        this.LJIIIIZZ.setVideoDuration(iLJJJJI);
        this.LJIL.LJIILLIIL(iLJJJJI);
        if (C1ANX.LIZIZ(this.LJIJI, this.LJJIJIIJI, LJJIFFI()) && (effectPointModel = this.LJJIL) != null) {
            LJIIZILJ(effectPointModel.getStartPoint(), this.LJJIL.getEndPoint());
            LJJIIJ();
            this.LJIL.LJI();
        }
        this.LJJJI.LIZ(iLJJJJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJ() {
        this.LJJJJI = new ArrayList<>(this.LJJJJ);
        EffectPointModel effectPointModel = this.LJJIL;
        if (effectPointModel != null) {
            this.LJJIZ = effectPointModel.m830clone();
            "0".equals(this.LJJIL.getKey());
        } else {
            this.LJJIZ = null;
        }
        if (this.LJ.getValue() != 0) {
            this.LJJJ = ((C714970RuO) this.LJ.getValue()).clone();
        } else {
            this.LJJJ = null;
        }
        EffectPointModel effectPointModel2 = this.LJJIZ;
        if (effectPointModel2 != null && effectPointModel2.getKey().equals(ProfileManager.VERSION)) {
            ((LiveData) this.LJJJJLI.n.getValue()).setValue(Boolean.TRUE);
        } else {
            ((LiveData) this.LJJJJLI.n.getValue()).setValue(Boolean.FALSE);
        }
        if (this.LJJJLZIJ != null) {
            this.LJJJJI.size();
            this.LJJJLZIJ.LIZ();
        }
    }

    public final boolean LJJIFFI() {
        if (!this.LIZ.isMvThemeVideoType() && !this.LIZ.isStaticImageVideo() && !this.LIZ.isCanvas() && !this.LIZ.isMultiSegmentProp() && this.LIZ.getSmartVideoType() == -1 && !this.LIZ.isSmartMovieType() && !this.LIZ.isKtvMode()) {
            InterfaceC730710Seg interfaceC730710Seg = this.LJJIJLIJ;
            if (interfaceC730710Seg == null || !interfaceC730710Seg.Ua()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01fa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI() {
        /*
            Method dump skipped, instructions count: 664
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2182511ANa.LJIJJLI():void");
    }

    public final void LJJI(boolean z) {
        this.LJIL.LJIL(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(boolean z) {
        ((C2200071Aws) this.LJJIJL.gt().getValue()).h = z;
    }

    public final void LJIILIIL(boolean z) {
        C1AN8 c1an8;
        if ((this.LJIJJLI.getAdapter() instanceof C1AN8) && (c1an8 = (C1AN8) this.LJIJJLI.getAdapter()) != null && (c1an8.f ^ z)) {
            c1an8.f = z;
            c1an8.notifyDataSetChanged();
        }
        C2182411AMq c2182411AMq = this.LJIL.L;
        if (c2182411AMq != null && (c2182411AMq.o ^ z)) {
            c2182411AMq.o = z;
            c2182411AMq.notifyDataSetChanged();
        }
    }

    public final void LJIL(boolean z) {
        if (z) {
            this.LJIILL.setVisibility(0);
            this.LJIIIZ.setVisibility(8);
            AVStatusView aVStatusView = this.LJIILLIIL;
            if (aVStatusView != null) {
                aVStatusView.setVisibility(0);
                aVStatusView.setStatus(0);
                return;
            }
            return;
        }
        AVStatusView aVStatusView2 = this.LJIILLIIL;
        if (aVStatusView2 != null) {
            aVStatusView2.LIZIZ();
        }
        this.LJIILL.setVisibility(8);
        this.LJIIIZ.setVisibility(0);
        this.LJJLIIIJ = false;
        this.LJIIJJI.setVisibility(0);
    }

    public final void LJJ(boolean z) {
        int i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isPlaying=");
        sb.append(LJIIIIZZ());
        sb.append(",show=");
        sb.append(z);
        StringBuilderCache.release(sb);
        View view = this.LJJLIIIJILLIZJL;
        int i2 = 0;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        View view2 = this.LJJLIIIJJI;
        if (!z) {
            i2 = 8;
        }
        view2.setVisibility(i2);
    }

    public final void LJJIIJZLJL(boolean z) {
        if (z) {
            ((LiveData) this.LJJJJLI.h.getValue()).setValue(new C1A98(this.LJIL.getSelectedTime(), 1));
        } else {
            ((LiveData) this.LJJJJLI.h.getValue()).setValue(new C1A98(this.LJJIFFI.LJJJJI(), 0));
        }
    }

    public final void LIZIZ(List<EffectCategoryResponse> list) {
        if (list != null && !list.isEmpty()) {
            this.LJJL = list.size();
            this.LJIJJ.removeAllTabs();
            for (int i = 0; i < list.size(); i++) {
                C1369710lde c1369710lde = new C1369710lde(this.LJJIJIL);
                c1369710lde.setText(list.get(i).getName());
                c1369710lde.setTag(Integer.valueOf(i));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde, new ACListenerS82S0100000_46(this, 26));
                StyleTabLayout styleTabLayout = this.LJIJJ;
                C1374850llw c1374850llwNewTab = styleTabLayout.newTab();
                c1374850llwNewTab.LJ = c1369710lde;
                c1374850llwNewTab.LIZJ();
                styleTabLayout.addTab(c1374850llwNewTab);
            }
        }
    }

    public final boolean LJ(List<EffectCategoryResponse> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if ((this.LIZ.isMvThemeVideoType() && !this.LIZ.getEditContextModel().isPhotoMvMode()) || this.LIZ.isTextMode) {
            int i = 0;
            while (true) {
                if (i >= list.size()) {
                    break;
                }
                if (list.get(i) != null && C0S20.LIZ(list.get(i).getKey())) {
                    if (i != -1) {
                        list.remove(i);
                    }
                } else {
                    i++;
                }
            }
        }
        if (LJJIFFI()) {
            EffectCategoryResponse effectCategoryResponse = new EffectCategoryResponse();
            FragmentActivity fragmentActivity = this.LJJIJIL;
            if (fragmentActivity != null) {
                effectCategoryResponse.setName(fragmentActivity.getString(R.string.__res_0x7f118797));
            }
            list.add(effectCategoryResponse);
            return true;
        }
        return false;
    }

    public final void LJIIIZ(boolean z) {
        C741330Svo c741330Svo;
        C741380Svt c741380Svt;
        int i;
        if (z) {
            this.LIZ.mEffectList = new ArrayList<>(this.LJJJJLL.ci());
            VideoPublishEditModel videoPublishEditModel = this.LIZ;
            EffectPointModel effectPointModel = this.LJJIL;
            videoPublishEditModel.mTimeEffect = effectPointModel;
            if (effectPointModel != null && effectPointModel.getKey().equals(ProfileManager.VERSION) && this.LJJJJLL.gi().getValue() != null) {
                this.LIZ.getPreviewInfo().updateReverseVideoContent(this.LIZIZ.LIZ(), this.LIZIZ.LIZLLL(), this.LIZIZ.LIZJ());
            }
            VideoPublishEditModel videoPublishEditModel2 = this.LIZ;
            EffectPointModel effectPointModel2 = videoPublishEditModel2.mTimeEffect;
            if (effectPointModel2 != null) {
                videoPublishEditModel2.mEffectList.add(effectPointModel2);
            }
            CreativeMonitorExperiment.LJII("effect_confirm", new AObjectS307S0100000_16(this, 0));
            return;
        }
        this.LIZ.mEffectList = new ArrayList<>(this.LJJJJLL.ci());
        VideoPublishEditModel videoPublishEditModel3 = this.LIZ;
        EffectPointModel effectPointModel3 = this.LJJIL;
        videoPublishEditModel3.mTimeEffect = effectPointModel3;
        if (effectPointModel3 != null) {
            videoPublishEditModel3.mEffectList.add(effectPointModel3);
        }
        Fragment fragment = this.LJJIJIIJI.c;
        if ((fragment instanceof C741380Svt) && (c741380Svt = (C741380Svt) fragment) != null) {
            if (c741380Svt.f2256m.isEmpty()) {
                i = 8;
            } else {
                i = 0;
            }
            c741380Svt.CV(i);
        }
        Fragment fragment2 = this.LJJIJIIJI.c;
        if (!(fragment2 instanceof C741330Svo) || (c741330Svo = (C741330Svo) fragment2) == null) {
            return;
        }
        c741330Svo.AV();
    }

    public final void LJIILL(String str) {
        ArrayList<EffectPointModel> effectPointModels = this.LJIIIIZZ.getEffectPointModels();
        if (effectPointModels.isEmpty()) {
            return;
        }
        VEEditor.VEState state = this.LJJIFFI.getState();
        VEEffectSeekLayout vEEffectSeekLayout = this.LJIIIIZZ;
        vEEffectSeekLayout.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C715310Ruw.LJ("removeEffect", new AObjectS80S1200000_46(vEEffectSeekLayout, objectRef, str, 1));
        vEEffectSeekLayout.f.remove(objectRef.element);
        vEEffectSeekLayout.a.postInvalidate();
        if (effectPointModels.isEmpty()) {
            this.LIZLLL.setValue(C715290Ruu.LIZLLL(0L));
            LJJII((int) this.LJJII.LIZ(0L), false);
        } else {
            EffectPointModel effectPointModel = effectPointModels.get(effectPointModels.size() - 1);
            int uiEndPoint = effectPointModel.getUiEndPoint();
            if (effectPointModel.isFromEnd() ^ this.LJJII.LIZ) {
                uiEndPoint = this.LJJIFFI.LJJJJI() - uiEndPoint;
            }
            LJJII(uiEndPoint, false);
            this.LIZLLL.setValue(C715290Ruu.LIZLLL(uiEndPoint));
        }
        if (state == VEEditor.VEState.STARTED) {
            LJIIJ();
        }
    }

    public final void LJIIZILJ(final int i, final int i2) {
        if (i >= 0 && i2 >= 0 && !this.LJIL.LJJIIZ(i, i2, false)) {
            TimonTransmit.android_view_View_postDelayed(this.LJIL, new Runnable() { // from class: X.1AN7
                @Override // java.lang.Runnable
                public final void run() {
                    C2182511ANa c2182511ANa = this.a;
                    c2182511ANa.LJIL.LJJIIZ(i, i2, false);
                }
            }, 300L);
        }
    }

    public final void LJJII(int i, boolean z) {
        CutMultiVideoViewModel cutMultiVideoViewModel;
        C1G59.LIZJ(C1776250wDM.LIZIZ, String.format(Locale.getDefault(), "VEEffectSeekLayout->syncProgress: position: %d, fromCutTime: %b", Integer.valueOf(i), Boolean.valueOf(z)));
        VEEffectSeekLayout vEEffectSeekLayout = this.LJIIIIZZ;
        if (vEEffectSeekLayout != null) {
            vEEffectSeekLayout.LJI(i);
        }
        if (this.LJIL != null && (cutMultiVideoViewModel = this.LJJ) != null && !z) {
            cutMultiVideoViewModel.c.setValue(Long.valueOf(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI(final int r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2182511ANa.LJIJI(int, boolean):void");
    }

    public final void LJIJJ(List<EffectPointModel> list, boolean z, boolean z2) {
        int i;
        VideoEditView videoEditView = this.LJIL;
        int i2 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        videoEditView.setVisibility(i);
        boolean z3 = !z;
        VEEffectSeekLayout vEEffectSeekLayout = this.LJIIIIZZ;
        if (z3) {
            i2 = 0;
        }
        vEEffectSeekLayout.setVisibility(i2);
        if (z) {
            if (list != null && !list.isEmpty()) {
                LJIIZILJ(list.get(0).getUiStartPoint(), list.get(0).getUiEndPoint());
                this.LJIL.LJJ(true, z2, null);
            } else {
                this.LJIL.LJJ(false, z2, null);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIII(long j, long j2, boolean z) {
        String key;
        LJJIIJ();
        long j3 = j2 - j;
        int currentItem = this.LJIJI.getCurrentItem();
        if (currentItem < this.LJJIJIIJI.getCount()) {
            key = this.LJJIJIIJI.LJJ(currentItem).getKey();
        } else {
            key = null;
        }
        if (C1ANX.LIZIZ(this.LJIJI, this.LJJIJIIJI, LJJIFFI())) {
            C714970RuO c714970RuO = (C714970RuO) this.LJ.getValue();
            if (c714970RuO == null) {
                return;
            }
            int i = (int) j;
            this.LJJIL.setStartPoint(i);
            int i2 = (int) j2;
            this.LJJIL.setEndPoint(i2);
            this.LJJIL.setUiStartPoint(i);
            this.LJJIL.setUiEndPoint(i2);
            this.LJ.setValue(C714970RuO.LJIIIIZZ(j, j2, c714970RuO.a));
            this.LIZLLL.setValue(C715290Ruu.LIZLLL(j));
            EffectPointModel effectPointModel = this.LJJIL;
            if (effectPointModel != null && effectPointModel.getKey() != null) {
                String key2 = this.LJJIL.getKey();
                this.LJJJI.LIZLLL.put(key2, Long.valueOf(j));
                this.LJJJI.LJ.put(key2, Long.valueOf(Math.abs(j3)));
            }
        } else if (C0S20.LIZ(key)) {
            long jLIZ = this.LJJII.LIZ(j);
            long jLIZ2 = this.LJJII.LIZ(j2);
            C713310Rri c713310Rri = new C713310Rri();
            c713310Rri.LJI = 6;
            c713310Rri.LIZJ = jLIZ;
            c713310Rri.LIZLLL = jLIZ2;
            c713310Rri.LJ = j;
            c713310Rri.LJFF = j2;
            c713310Rri.LJII = this.LJJII.LIZ;
            this.LIZJ.setValue(c713310Rri);
        }
        LJIIJJI();
        if (!z) {
            TimeEffectMobHelper.onEffectDurationAdjustEvent(j3, this.LJIJI, this.LJJIJIIJI, this.LIZ, this.LJJIL, this.LJJJIL, LJJIFFI());
        }
    }
}
