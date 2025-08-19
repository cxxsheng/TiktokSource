package X;

import Y.AObjectS155S0100000_17;
import Y.AObjectS26S0000000_17;
import Y.AObserverS247S0100000_17;
import android.content.Context;
import android.util.Pair;
import android.view.SurfaceView;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyViewModel;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.filterparam.VERepeatFilterParam;
import com.ss.android.vesdk.filterparam.VESlowMotionFilterParam;
import dmt.av.video.VEPreviewMusicParams;
import dmt.av.video.VEPreviewParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VideoEditorConfigure;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S1E, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0S1E {
    public String LIZ;
    public Context LIZIZ;
    public LifecycleOwner LIZJ;
    public SurfaceView LIZLLL;
    public TransmitHandler LJ;
    public LiveData<VEPreviewParams> LJFF;
    public LiveData<VEPreviewMusicParams> LJI;
    public LiveData<C0S24> LJII;
    public LiveData<C715290Ruu> LJIIIIZZ;
    public LiveData<C713310Rri> LJIIIZ;
    public C0S1J<C714970RuO> LJIIJ;
    public C0S1J<C715160Ruh> LJIIJJI;
    public MutableLiveData LJIIL;
    public LiveData<C714510Rte> LJIILIIL;
    public LiveData<C714480Rtb> LJIILJJIL;
    public MutableLiveData<InfoStickerModel> LJIILL;
    public MutableLiveData<Pair<Integer, Integer>> LJIILLIIL;
    public MutableLiveData<InfoStickerModel> LJIIZILJ;
    public LiveData<C713010RrE> LJIJ;
    public C2200071Aws LJIJI;
    public C0S1H LJIJJ;
    public final MutableLiveData<Integer> LJIJJLI;
    public boolean LJIL;
    public final MutableLiveData<Void> LJJ;
    public Function0<Unit> LJJI;
    public C0S1F LJJIFFI;
    public final MutableLiveData<Boolean> LJJII;
    public boolean LJJIII;
    public boolean LJJIIJ;
    public final boolean LJJIIJZLJL;
    public volatile boolean LJJIIZ;
    public final VEVideoEditor LJJIIZI;
    public int LJJIJ;
    public int LJJIJIIJI;
    public final boolean LJJIJIIJIL;
    public EditBeautyViewModel LJJIJIL;
    public boolean LJJIJL;

    public final void LJ() {
        C0S1H c0s1h = this.LJIJJ;
        if (c0s1h != null) {
            c0s1h.destroy();
        }
        this.LJJI = null;
    }

    public final void LJI() {
        int i = this.LJJIJ;
        if (i == 1) {
            this.LJIJJ.LJJII(this.LJJIJIIJI);
        } else {
            if (i != 2) {
                return;
            }
            this.LJIJJ.LJJII(1);
        }
    }

    public final void LJFF(int i) {
        this.LJJIJ = i;
        VEVideoEditor vEVideoEditor = this.LJJIIZI;
        if (vEVideoEditor != null) {
            vEVideoEditor.LJIILJJIL = i;
        }
    }

    public static void LIZIZ(String str) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VECompile ");
        sb.append(str);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
    }

    public C0S1E(InterfaceC718640S0t interfaceC718640S0t) {
        int presenterVideoEditorType;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VEVideoPublishEditPresenter_<init>_mSafeHandler");
        this.LJ = transmitHandler;
        this.LJIJJLI = new MutableLiveData<>();
        this.LJIL = false;
        this.LJJ = new MutableLiveData<>();
        this.LJJI = null;
        this.LJJII = new MutableLiveData<>();
        this.LJJIII = false;
        this.LJJIIJ = false;
        this.LJJIIJZLJL = false;
        this.LJJIIZ = false;
        this.LJJIJIIJIL = false;
        this.LJJIJL = false;
        if (interfaceC718640S0t != null) {
            presenterVideoEditorType = interfaceC718640S0t.getPresenterVideoEditorType();
            this.LJJIJIIJIL = interfaceC718640S0t.enableSinglePhotoWYSWYG();
        } else {
            presenterVideoEditorType = 0;
        }
        VideoEditorConfigure videoEditorConfigure = new VideoEditorConfigure();
        new AObjectS26S0000000_17(6);
        new AObjectS26S0000000_17(7);
        videoEditorConfigure.LIZJ = false;
        VEVideoEditor vEVideoEditorLIZ = C717060Rxl.LIZ(presenterVideoEditorType, videoEditorConfigure);
        this.LJJIIZI = vEVideoEditorLIZ;
        if (presenterVideoEditorType == 6) {
            this.LJJIIJZLJL = true;
        }
        VEEditor.setEnableRefaComposer(videoEditorConfigure.LIZJ);
        vEVideoEditorLIZ.LJIIJJI = C0S22.LIZ("VEVideoPublishEditActivity");
    }

    public final void LJII(boolean z, boolean z2) {
        String str;
        if (!this.LJJIIJ) {
            this.LJJIIJ = true;
            this.LJJII.postValue(Boolean.valueOf(z));
            this.LJIJJ.LLIIIZ(this.LJJIFFI);
            if (z2) {
                str = "receive dld done event";
            } else {
                str = "not receive dld done event";
            }
            C1G59.LIZJ(C1776250wDM.LIZIZ, str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0306 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x00e9 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel r18, dmt.av.video.VEPreviewParams r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1082
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0S1E.LIZ(com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel, dmt.av.video.VEPreviewParams):void");
    }

    public final void LIZJ(Context context, LifecycleOwner lifecycleOwner, SurfaceView surfaceView) {
        LIZLLL(context, lifecycleOwner, surfaceView, false, false, null);
    }

    public void LIZLLL(Context context, LifecycleOwner lifecycleOwner, SurfaceView surfaceView, boolean z, boolean z2, InterfaceC718640S0t interfaceC718640S0t) {
        this.LJJIII = z;
        this.LIZIZ = context;
        this.LIZJ = lifecycleOwner;
        this.LIZLLL = surfaceView;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifecycleOwner);
        QmiHandler.setName2(handlerC285110Azi, "VEVideoPublishEditPresenter_onActivityCreated_mSafeHandler");
        this.LJ = handlerC285110Azi;
        this.LJFF.observe(this.LIZJ, new C0S1G(this, lifecycleOwner, z2, interfaceC718640S0t));
        this.LJFF.observe(this.LIZJ, new C718700S0z());
        this.LJI.observe(this.LIZJ, new AObjectS155S0100000_17(this, 220));
        this.LJI.observe(this.LIZJ, new C718700S0z());
        LIZIZ("init mVEPreviewMusicParamsLiveData finish");
        LiveData<C0S24> liveData = this.LJII;
        if (liveData != null) {
            liveData.observe(this.LIZJ, new AObjectS155S0100000_17(this, 221));
            this.LJII.observe(this.LIZJ, new C718700S0z());
        }
        LIZIZ("init mSelectedFilterLiveData finish");
        this.LJIIIIZZ.observe(this.LIZJ, new AObjectS155S0100000_17(this, 222));
        this.LJIIIIZZ.observe(this.LIZJ, new C718700S0z());
        this.LJIIIZ.observe(this.LIZJ, new AObjectS155S0100000_17(this, 223));
        this.LJIIIZ.observe(this.LIZJ, new C718700S0z());
        LIZIZ("init mFilterEffectOpLiveData finish");
        this.LJIIJ.LIZ(this.LIZJ, new C0S1K<C714970RuO>() { // from class: X.0RuP
            @Override // X.C0S1K
            public final void LIZ(C714970RuO c714970RuO, C714970RuO c714970RuO2) {
                boolean z3;
                C2200071Aws c2200071Aws;
                C714970RuO c714970RuO3 = c714970RuO;
                C714970RuO op = c714970RuO2;
                VEVideoEditor vEVideoEditor = this.LIZ.LJJIIZI;
                vEVideoEditor.getClass();
                Intrinsics.checkNotNullParameter(op, "op");
                C2200071Aws c2200071Aws2 = vEVideoEditor.LJI;
                if (c2200071Aws2 != null) {
                    z3 = c2200071Aws2.d;
                    if (!z3) {
                        c2200071Aws2.LIZJ(true, false);
                    }
                } else {
                    z3 = false;
                }
                vEVideoEditor.LJIL().LIZJ(c714970RuO3);
                if (c714970RuO3 != null) {
                    if (C714970RuO.LJII(c714970RuO3)) {
                        MutableLiveData<Boolean> mutableLiveData = vEVideoEditor.LIZJ;
                        if (mutableLiveData != null) {
                            mutableLiveData.setValue(Boolean.FALSE);
                        }
                    } else if (C714970RuO.LIZJ(c714970RuO3) || C714970RuO.LJFF(c714970RuO3)) {
                        vEVideoEditor.LJIJI().LJJIZ(c714970RuO3.d);
                    }
                }
                if (C714970RuO.LJII(op)) {
                    MutableLiveData<Boolean> mutableLiveData2 = vEVideoEditor.LIZJ;
                    if (mutableLiveData2 != null) {
                        mutableLiveData2.setValue(Boolean.TRUE);
                    }
                } else if (C714970RuO.LIZJ(op)) {
                    int i = (int) op.b;
                    int iMin = (int) (Math.min(vEVideoEditor.LJIJJLI(), op.c) - op.b);
                    VERepeatFilterParam vERepeatFilterParam = new VERepeatFilterParam();
                    vERepeatFilterParam.seqIn = i;
                    vERepeatFilterParam.repeatTime = 3;
                    vERepeatFilterParam.repeatDuration = iMin;
                    vERepeatFilterParam.timeMode = VEEditor.TIME_MODE.EDITOR_SLOMO_MODE.ordinal();
                    int iLLFFF = vEVideoEditor.LJIJI().LLFFF(vERepeatFilterParam);
                    if (iLLFFF >= 0) {
                        op.d = iLLFFF;
                    }
                    MutableLiveData<C714970RuO> mutableLiveData3 = vEVideoEditor.LIZLLL;
                    if (mutableLiveData3 != null) {
                        mutableLiveData3.setValue(op);
                    }
                } else if (C714970RuO.LJFF(op)) {
                    int i2 = (int) op.b;
                    int iMin2 = (int) (Math.min(vEVideoEditor.LJIJJLI(), op.c) - op.b);
                    VESlowMotionFilterParam vESlowMotionFilterParam = new VESlowMotionFilterParam();
                    vESlowMotionFilterParam.seqIn = i2;
                    vESlowMotionFilterParam.slowMotionDuration = iMin2;
                    vESlowMotionFilterParam.slowMotionSpeed = 0.5f;
                    vESlowMotionFilterParam.timeMode = VEEditor.TIME_MODE.EDITOR_SLOMO_MODE.ordinal();
                    int iLLFFF2 = vEVideoEditor.LJIJI().LLFFF(vESlowMotionFilterParam);
                    if (iLLFFF2 >= 0) {
                        op.d = iLLFFF2;
                    }
                    MutableLiveData<C714970RuO> mutableLiveData4 = vEVideoEditor.LIZLLL;
                    if (mutableLiveData4 != null) {
                        mutableLiveData4.setValue(op);
                    }
                }
                vEVideoEditor.LJIL().LIZIZ(op);
                if (!z3 && (c2200071Aws = vEVideoEditor.LJI) != null) {
                    c2200071Aws.LIZJ(false, false);
                }
            }
        });
        this.LJIIJ.observe(this.LIZJ, new C718700S0z());
        C0S1J<C715160Ruh> c0s1j = this.LJIIJJI;
        if (c0s1j == null) {
            c0s1j = new C0S1J<>();
        }
        c0s1j.LIZ(this.LIZJ, new C0S1K<C715160Ruh>() { // from class: X.0Rzu
            @Override // X.C0S1K
            public final void LIZ(C715160Ruh c715160Ruh, C715160Ruh c715160Ruh2) {
                VEVideoEditor vEVideoEditor = this.LIZ.LJJIIZI;
                Lazy<AudioEffectManager> lazy = AudioEffectManager.LIZ;
                C0SK6.LIZ().getClass();
                AudioEffectManager.LIZLLL();
                vEVideoEditor.LJI(c715160Ruh2);
            }
        });
        MutableLiveData mutableLiveData = this.LJIIL;
        if (mutableLiveData != null) {
            mutableLiveData.observe(this.LIZJ, new AObjectS155S0100000_17(this, 224));
            this.LJIIL.observe(this.LIZJ, new C718700S0z());
        }
        this.LJIILIIL.observe(this.LIZJ, new AObjectS155S0100000_17(this, 225));
        this.LJIILIIL.observe(this.LIZJ, new C718700S0z());
        this.LJIILJJIL.observe(this.LIZJ, new AObjectS155S0100000_17(this, 219));
        MutableLiveData<Pair<Integer, Integer>> mutableLiveData2 = this.LJIILLIIL;
        if (mutableLiveData2 != null) {
            mutableLiveData2.observe(this.LIZJ, new AObserverS247S0100000_17(this, 28));
        }
        LIZIZ("init mOutputSizeForInfoStickerItemsLiveData finish");
        MutableLiveData<InfoStickerModel> mutableLiveData3 = this.LJIILL;
        if (mutableLiveData3 != null) {
            mutableLiveData3.observe(this.LIZJ, new AObserverS247S0100000_17(this, 29));
            this.LJIILL.observe(this.LIZJ, new C718700S0z());
        }
        MutableLiveData<InfoStickerModel> mutableLiveData4 = this.LJIIZILJ;
        if (mutableLiveData4 != null) {
            mutableLiveData4.observe(this.LIZJ, new AObserverS247S0100000_17(this, 30));
            this.LJIIZILJ.observe(this.LIZJ, new C718700S0z());
        }
        LIZIZ("init mInfoStickerItemsWithSubtitleLiveData finish");
        LIZIZ("init mKtvLiveData finish");
        LiveData<C713010RrE> liveData2 = this.LJIJ;
        if (liveData2 != null) {
            liveData2.observe(this.LIZJ, new C718700S0z<C713010RrE>() { // from class: X.0S0w
                @Override // X.C718700S0z, androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    VEVideoEditor vEVideoEditor = this.b.LJJIIZI;
                    String str = C1390140mAb.LIZ;
                    C0SD0.LIZ();
                    vEVideoEditor.LIZLLL((C713010RrE) obj);
                }
            });
        }
        LIZIZ("init mAutoEnhanceControlOpLiveData finish");
    }
}
