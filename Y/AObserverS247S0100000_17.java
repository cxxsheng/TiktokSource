package Y;

import X.C0GHI;
import X.C0S1E;
import X.C0S1H;
import X.C0S42;
import X.C0SWH;
import X.C0SXI;
import X.C0SXY;
import X.C0SYC;
import X.C0SYD;
import X.C0SYF;
import X.C0SZP;
import X.C0T36;
import X.C1367070lZO;
import X.C1367150lZW;
import X.C1776250wDM;
import X.C1ANW;
import X.C1G59;
import X.C20786516Fo;
import X.C2182511ANa;
import X.C2268221DjV;
import X.C410370FwG;
import X.C505910Jly;
import X.C709200Rl5;
import X.C709510Rla;
import X.C709700Rlt;
import X.C712410RqG;
import X.C713310Rri;
import X.C714970RuO;
import X.C715150Rug;
import X.C715290Ruu;
import X.C715310Ruw;
import X.C718650S0u;
import X.C718760S1f;
import X.C719460S3x;
import X.C719480S3z;
import X.C719670S4s;
import X.C721230SAs;
import X.C721530SBw;
import X.C727110SXi;
import X.C727230SXu;
import X.C735650Sme;
import X.C735660Smf;
import X.C735840Smx;
import X.C740440SuN;
import X.C741590SwE;
import X.C741620SwH;
import X.C744800T3j;
import X.C757550Tgs;
import X.InterfaceC726750SVy;
import Y.ACallableS404S0100000_17;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ttve.model.MVInfoBean;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerInputLayout;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;
import com.ss.android.ugc.aweme.shortvideo.cut.videoedit.VideoEditViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.model.VEEffectSelectOp;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.VEVideoPublishPreviewActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.story.gesture.StoryStickerGestureLayout;
import com.ss.android.ugc.aweme.sticker.text.DefaultTextStickerInputMobListener;
import com.ss.android.ugc.aweme.sticker.text.StoryTextStickerViewModel;
import com.ss.android.ugc.aweme.story.shootvideo.IMEditActivity;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.NextStepType;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.state.BoundingViewState;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public class AObserverS247S0100000_17 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws Throwable {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
            case 18:
                onChanged$18(this, obj);
                break;
            case 19:
                onChanged$19(this, obj);
                break;
            case 20:
                onChanged$20(this, obj);
                break;
            case 21:
                onChanged$21(this, obj);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                onChanged$22(this, obj);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                onChanged$23(this, obj);
                break;
            case 24:
                onChanged$24(this, obj);
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                onChanged$25(this, obj);
                break;
            case 26:
                onChanged$26(this, obj);
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                onChanged$27(this, obj);
                break;
            case 28:
                onChanged$28(this, obj);
                break;
            case 29:
                onChanged$29(this, obj);
                break;
            case 30:
                onChanged$30(this, obj);
                break;
            case 31:
                onChanged$31(this, obj);
                break;
            case 32:
                onChanged$32(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                onChanged$33(this, obj);
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                onChanged$34(this, obj);
                break;
        }
    }

    public AObserverS247S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$14(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.finish();
    }

    public static final void onChanged$16(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.P4(false, false);
    }

    public static final void onChanged$17(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.P4(true, true);
    }

    public static final void onChanged$18(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.P4(true, false);
    }

    public static final void onChanged$20(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        vEVideoPublishEditActivity.R = (View) obj;
        vEVideoPublishEditActivity.yc0();
    }

    public static final void onChanged$7(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.E4(true);
    }

    public static final void onChanged$8(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        ((VEVideoPublishEditActivity) aObserverS247S0100000_17.l0).f12408X = (C744800T3j) obj;
    }

    public static final void onChanged$10(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        AudioEffectParam audioEffectParam;
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        if (vEVideoPublishEditActivity.r.isFastImport() && (audioEffectParam = vEVideoPublishEditActivity.r.veAudioEffectParam) != null) {
            vEVideoPublishEditActivity.f12406J.Co(C715150Rug.LIZ(audioEffectParam));
        }
    }

    public static final void onChanged$13(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        vEVideoPublishEditActivity.e5(R.string.__res_0x7f11265f, R.string.__res_0x7f11265e, R.string.__res_0x7f1129fc, new ACListenerS544S0100000_17(vEVideoPublishEditActivity, 8));
    }

    public static final void onChanged$15(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        vEVideoPublishEditActivity.Q = ((Boolean) obj).booleanValue();
    }

    public static final void onChanged$24(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C0SXI c0sxi = (C0SXI) aObserverS247S0100000_17.l0;
        c0sxi.getClass();
        if (((C719460S3x) obj).LIZ == 1) {
            c0sxi.LJIIIZ(false, false);
        } else {
            c0sxi.LJIIIZ(true, false);
        }
    }

    public static final void onChanged$29(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) throws Throwable {
        C0S1E c0s1e = (C0S1E) aObserverS247S0100000_17.l0;
        c0s1e.LIZ((InfoStickerModel) obj, c0s1e.LJFF.getValue());
    }

    public static final void onChanged$6(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        vEVideoPublishEditActivity.W4(DraftSaveFrom.EDIT_CLICK_SAVE, (String) ((Pair) obj).getSecond());
    }

    public static final void onChanged$0(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS247S0100000_17.l0;
        C714970RuO c714970RuO = (C714970RuO) obj;
        if (c714970RuO == null) {
            c2182511ANa.getClass();
            return;
        }
        C715310Ruw.LIZLLL("", c2182511ANa.LJJIFFI, new AObjectS189S0200000_17(c2182511ANa, c714970RuO, 0));
        if (!c2182511ANa.LIZ.musicSyncMode()) {
            return;
        }
        c2182511ANa.LJJIFFI.LIZJ();
    }

    public static final void onChanged$1(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS247S0100000_17.l0;
        C741590SwE c741590SwE = (C741590SwE) obj;
        c2182511ANa.getClass();
        if (c741590SwE != null && c741590SwE.LIZ == 0 && !TextUtils.isEmpty(c741590SwE.LIZIZ)) {
            long j = c741590SwE.LIZJ;
            if (j > 0) {
                CharSequence charSequence = c741590SwE.LIZIZ;
                RelativeLayout relativeLayout = c2182511ANa.LJIIL;
                if (relativeLayout != null) {
                    relativeLayout.setVisibility(0);
                    TimonTransmit.android_view_View_postDelayed(c2182511ANa.LJIIL, new ARunnableS353S0100000_17(c2182511ANa, 2), j);
                }
                TextView textView = c2182511ANa.LJIILIIL;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
        }
    }

    public static final void onChanged$11(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        C1G59.LIZJ(C1776250wDM.LIZIZ, "receive prepare done event in edit page presist");
        C0T36.LJIIIIZZ().LJIJJ(1, true);
        if (vEVideoPublishEditActivity.getEditor() != null && vEVideoPublishEditActivity.r.infoStickerModel != null) {
            C715310Ruw.LIZLLL("VEVideoPublishEditActivity#subtitleMap", vEVideoPublishEditActivity.getEditor(), new AObjectS308S0100000_17(vEVideoPublishEditActivity, 19));
        }
    }

    public static final void onChanged$22(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        IMEditActivity iMEditActivity = (IMEditActivity) aObserverS247S0100000_17.l0;
        int i = IMEditActivity.f12877t;
        iMEditActivity.getClass();
        if (((Integer) obj).intValue() != 0) {
            CreativeStyleToastFactory.LIZJ(iMEditActivity.getApplicationContext(), iMEditActivity.getString(R.string.__res_0x7f11615d));
            iMEditActivity.finish();
        } else {
            iMEditActivity.f12878m.setVideoLength(iMEditActivity.getEditor().getDuration());
        }
    }

    public static final void onChanged$26(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C718650S0u c718650S0u = (C718650S0u) aObserverS247S0100000_17.l0;
        android.util.Pair pair = (android.util.Pair) obj;
        if (pair != null) {
            c718650S0u.LJIJJ.LLILLL(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue());
            MutableLiveData<android.util.Pair<Integer, Integer>> mutableLiveData = c718650S0u.LJIILLIIL;
            if (mutableLiveData != null) {
                mutableLiveData.postValue(null);
                return;
            }
            return;
        }
        c718650S0u.getClass();
    }

    public static final void onChanged$27(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C718650S0u c718650S0u = (C718650S0u) aObserverS247S0100000_17.l0;
        InfoStickerModel infoStickerModel = (InfoStickerModel) obj;
        c718650S0u.getClass();
        if (infoStickerModel != null && !Lists.isEmpty(infoStickerModel.stickers)) {
            C715310Ruw.LIZLLL("", c718650S0u.LJIJJ, new AObjectS189S0200000_17(c718650S0u, infoStickerModel, 27));
        }
    }

    public static final void onChanged$28(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C0S1E c0s1e = (C0S1E) aObserverS247S0100000_17.l0;
        android.util.Pair pair = (android.util.Pair) obj;
        if (pair != null) {
            c0s1e.LJIJJ.LLILLL(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue());
            MutableLiveData<android.util.Pair<Integer, Integer>> mutableLiveData = c0s1e.LJIILLIIL;
            if (mutableLiveData != null) {
                mutableLiveData.postValue(null);
                return;
            }
            return;
        }
        c0s1e.getClass();
    }

    public static final void onChanged$32(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        BoundingViewState state = (BoundingViewState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        int i = C735660Smf.LIZ[state.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3 && i != 4) {
                return;
            }
            C735650Sme c735650Sme = (C735650Sme) aObserverS247S0100000_17.l0;
            c735650Sme.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c735650Sme);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c735650Sme.g);
            QmiHandler.removeCallbacks2(c735650Sme.e, c735650Sme.f);
            return;
        }
        ((C735650Sme) aObserverS247S0100000_17.l0).LIZ();
    }

    public static final void onChanged$19(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        final VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        ((Pair) obj).getSecond();
        EditStickerAdaptApi editStickerAdaptApiBg1 = vEVideoPublishEditActivity.N.Bg1();
        if (editStickerAdaptApiBg1 != null) {
            editStickerAdaptApiBg1.LJJIJLIJ();
        }
        EditorMobHelper.LJ(vEVideoPublishEditActivity.r, "save_video", vEVideoPublishEditActivity.V4(), false);
        vEVideoPublishEditActivity.r.getEditReportModel().setQuickSaveLocal(true);
        EditRootScene editRootScene = vEVideoPublishEditActivity.N;
        C709200Rl5 c709200Rl5LIZ = C709700Rlt.LIZ(vEVideoPublishEditActivity);
        c709200Rl5LIZ.LIZIZ(vEVideoPublishEditActivity.o, vEVideoPublishEditActivity.z);
        c709200Rl5LIZ.LIZJ(NextStepType.JUST_SAVE_VIDEO_TO_LOCAL);
        c709200Rl5LIZ.LIZLLL = false;
        c709200Rl5LIZ.LJ = new C709510Rla() { // from class: X.0RlY
            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final boolean LIZIZ(C709730Rlw c709730Rlw) {
                return false;
            }

            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final void LIZJ() {
                vEVideoPublishEditActivity.H = false;
            }

            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final Task<Void> LIZ() {
                VEVideoPublishEditActivity vEVideoPublishEditActivity2 = vEVideoPublishEditActivity;
                vEVideoPublishEditActivity2.getClass();
                return Task.callInBackground(new ACallableS404S0100000_17(vEVideoPublishEditActivity2, 3));
            }
        };
        editRootScene.LLLLLZ(c709200Rl5LIZ.LIZ());
    }

    public static final void onChanged$21(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishPreviewActivity vEVideoPublishPreviewActivity = (VEVideoPublishPreviewActivity) aObserverS247S0100000_17.l0;
        int i = VEVideoPublishPreviewActivity.o;
        vEVideoPublishPreviewActivity.getClass();
        C1G59.LJIILIIL(C0GHI.LIZIZ, "receive prepare done event in publish preview page");
        C715310Ruw.LIZLLL("VVPPA#mSubtitleMap", vEVideoPublishPreviewActivity.c.LJIJJ, new AObjectS308S0100000_17(vEVideoPublishPreviewActivity, 25));
        Bitmap bitmapLIZJ = C757550Tgs.LIZJ(vEVideoPublishPreviewActivity.b);
        if (bitmapLIZJ != null) {
            vEVideoPublishPreviewActivity.c.LJIJJ.LJLJL(bitmapLIZJ);
        }
        vEVideoPublishPreviewActivity.c.LJIJJ.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(vEVideoPublishPreviewActivity.getResources(), R.color.ConstBGInverse));
    }

    public static final void onChanged$25(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        InfoStickerEditView infoStickerEditView;
        C719480S3z c719480S3z = (C719480S3z) aObserverS247S0100000_17.l0;
        C719460S3x c719460S3x = (C719460S3x) obj;
        c719480S3z.getClass();
        int i = c719460S3x.LIZ;
        boolean z = true;
        if (i == 1) {
            c719480S3z.uV(c719460S3x.LIZIZ, c719460S3x.LJFF, c719460S3x.LJI, c719460S3x.LJII, false, c719460S3x.LIZJ, c719460S3x.LIZLLL);
        } else if (i == 0) {
            c719480S3z.uV(c719460S3x.LIZIZ, c719460S3x.LJFF, c719460S3x.LJI, c719460S3x.LJII, true, c719460S3x.LIZJ, c719460S3x.LIZLLL);
        }
        C0S42 c0s42 = c719480S3z.e;
        if (c0s42 != null) {
            IMEditActivity iMEditActivity = ((C719670S4s) c0s42).LIZ;
            if (c719460S3x.LIZ != 0) {
                z = false;
            }
            C0SXI c0sxi = iMEditActivity.n;
            C0SZP c0szp = c0sxi.LJIIJ;
            if (c0szp != null && !c0szp.x) {
                c0szp.LJI(z);
            }
            C0SWH c0swh = c0sxi.LJI;
            if (c0swh != null && (infoStickerEditView = c0swh.c) != null && !infoStickerEditView.y && infoStickerEditView != null) {
                infoStickerEditView.l = z;
                if (!z) {
                    C718760S1f c718760S1f = infoStickerEditView.i;
                    if (c718760S1f.LIZIZ != null) {
                        c718760S1f.LIZ();
                        infoStickerEditView.invalidate();
                    }
                }
            }
            C0SXY c0sxy = c0sxi.LJIL;
            if (c0sxy != null) {
                c0sxy.LIZLLL(z);
            }
            if (z) {
                iMEditActivity.l.Zk1().setValue(Boolean.FALSE);
            }
        }
    }

    public static final void onChanged$31(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        BoundingViewState state = (BoundingViewState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state != BoundingViewState.HIDE_BUBBLE) {
            if (!state.isBoundingBoxShown() && !state.isBoundingBoxUpdate()) {
                C735840Smx c735840Smx = (C735840Smx) aObserverS247S0100000_17.l0;
                BaseSticker baseSticker = c735840Smx.q;
                if (baseSticker != null) {
                    baseSticker.LLFF(false);
                }
                c735840Smx.q = null;
                c735840Smx.invalidate();
                QmiHandler.removeCallbacks2(c735840Smx.s, c735840Smx.f2243t);
                return;
            }
            C735840Smx c735840Smx2 = (C735840Smx) aObserverS247S0100000_17.l0;
            QmiHandler.removeCallbacks2(c735840Smx2.s, c735840Smx2.f2243t);
            c735840Smx2.invalidate();
            if (c735840Smx2.q == null || !c735840Smx2.f.LIZ()) {
                return;
            }
            BaseSticker baseSticker2 = c735840Smx2.q;
            if (baseSticker2 != null) {
                baseSticker2.LLFF(true);
            }
            c735840Smx2.s.postDelayed(c735840Smx2.f2243t, PageSessionHandleDelay.DEFAULT);
        }
    }

    public static final void onChanged$33(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C1367150lZW c1367150lZW = ((C727230SXu) aObserverS247S0100000_17.l0).d;
        MutableLiveData<Pair<FilterBean, String>> mutableLiveDataYk1 = ((C505910Jly) ViewModelProviders.of(c1367150lZW.e).get(C505910Jly.class)).Yk1();
        C1367070lZO c1367070lZO = c1367150lZW.g;
        if (!Lists.isEmpty(c1367070lZO.f3277m)) {
            for (T t2 : c1367070lZO.f3277m) {
                if (C0SYF.LJIIJJI(t2, c1367070lZO.u)) {
                    break;
                }
            }
            t2 = null;
        } else {
            t2 = null;
        }
        mutableLiveDataYk1.setValue(new Pair<>(t2, null));
    }

    public static final void onChanged$34(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C727230SXu c727230SXu = (C727230SXu) aObserverS247S0100000_17.l0;
        Pair pair = (Pair) obj;
        c727230SXu.h = null;
        if (pair != null) {
            FilterBean filterBean = (FilterBean) pair.getFirst();
            String str = (String) pair.getSecond();
            if (filterBean != null && C0SYF.LJIIJJI(filterBean, c727230SXu.s)) {
                c727230SXu.h = filterBean;
                if (c727230SXu.q.booleanValue()) {
                    if (c727230SXu.r.LIZ(c727230SXu.h) == 0.0f) {
                        c727230SXu.g.setVisibility(8);
                    } else {
                        c727230SXu.g.setVisibility(0);
                        c727230SXu.g.setProgress(C0SYF.LJIIIZ(c727230SXu.r, c727230SXu.h));
                        int iLJIIIIZZ = C0SYF.LJIIIIZZ(c727230SXu.r, c727230SXu.h);
                        if (iLJIIIIZZ != 0 && iLJIIIIZZ != 100) {
                            c727230SXu.g.setDefaultDotProgress(C0SYF.LJIIIIZZ(c727230SXu.r, c727230SXu.h));
                        } else {
                            c727230SXu.g.setDefaultDotProgress(-1);
                        }
                    }
                }
                c727230SXu.f2206m.LIZJ(filterBean, str);
            }
        }
    }

    public static final void onChanged$5(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        final VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        ((Pair) obj).getSecond();
        EditorMobHelper.LJ(vEVideoPublishEditActivity.r, "save_image", vEVideoPublishEditActivity.V4(), false);
        EditRootScene editRootScene = vEVideoPublishEditActivity.N;
        C709200Rl5 c709200Rl5LIZ = C709700Rlt.LIZ(vEVideoPublishEditActivity);
        c709200Rl5LIZ.LIZJ(NextStepType.JUST_SAVE_IMAGE_TO_LOCAL);
        c709200Rl5LIZ.LIZIZ(vEVideoPublishEditActivity.o, vEVideoPublishEditActivity.z);
        c709200Rl5LIZ.LIZLLL = false;
        c709200Rl5LIZ.LJ = new C709510Rla() { // from class: X.0RlZ
            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final boolean LIZIZ(C709730Rlw c709730Rlw) {
                return false;
            }

            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final void LIZJ() {
                vEVideoPublishEditActivity.H = false;
            }

            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final Task<Void> LIZ() {
                VEVideoPublishEditActivity vEVideoPublishEditActivity2 = vEVideoPublishEditActivity;
                vEVideoPublishEditActivity2.getClass();
                return Task.callInBackground(new ACallableS404S0100000_17(vEVideoPublishEditActivity2, 3));
            }
        };
        editRootScene.LLLLLZ(c709200Rl5LIZ.LIZ());
        vEVideoPublishEditActivity.r.getEditReportModel().setQuickSaveLocal(true);
    }

    public static final void onChanged$9(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        C721530SBw c721530SBw = (C721530SBw) obj;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        Intent intent = new Intent(vEVideoPublishEditActivity, ((C20786516Fo) AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getApplicationService()).LJ());
        intent.addFlags(603979776);
        intent.putExtra("key_change_ban_music", true);
        intent.putExtra("key_change_ban_music_struct", c721530SBw.LIZLLL);
        intent.putExtra("key_change_ban_voice_struct", (Parcelable) c721530SBw.LJ);
        intent.putExtra("key_change_ban_music_aweme_id", c721530SBw.LIZ);
        intent.putExtra("key_change_ban_music_video_id", c721530SBw.LIZIZ);
        intent.putExtra("key_change_ban_music_aweme_cover", c721530SBw.LIZJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(vEVideoPublishEditActivity, intent);
    }

    public static final void onChanged$3(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS247S0100000_17.l0;
        Boolean bool = (Boolean) obj;
        if (c2182511ANa.LJJII != null && bool != null) {
            int iLJJIJIIJI = c2182511ANa.LJJIFFI.LJJIJIIJI();
            C741620SwH c741620SwH = c2182511ANa.LJJII;
            boolean zBooleanValue = bool.booleanValue();
            c741620SwH.LIZ = zBooleanValue;
            c741620SwH.LIZIZ.LJJIFFI.LLIIIILZ(zBooleanValue);
            if (c741620SwH.LIZIZ.LIZ.isFastImport() || c741620SwH.LIZIZ.LIZ.isCutSameVideoType() || c741620SwH.LIZIZ.LIZ.supportCutVideo()) {
                C2182511ANa c2182511ANa2 = c741620SwH.LIZIZ;
                c2182511ANa2.LJJJJLL.di(VEVolumeChangeOp.ofVoice(c2182511ANa2.LIZ.voiceVolume));
            }
            if (iLJJIJIIJI != c2182511ANa.LJJIFFI.LJJIJIIJI()) {
                c2182511ANa.LJJJJLL.getTrackType().setValue(Integer.valueOf(c2182511ANa.LJJIFFI.LJJIJIIJI()));
            }
            C1ANW c1anw = c2182511ANa.LJJJI;
            int duration = c2182511ANa.LJJIFFI.getDuration();
            int iLJJJJI = c2182511ANa.LJJIFFI.LJJJJI();
            long j = c1anw.LIZIZ;
            if (j >= 0 && j > 0) {
                long j2 = duration;
                if (j < 0) {
                    j = 0;
                }
                c1anw.LIZIZ = j2 - j;
            }
            long j3 = c1anw.LIZJ;
            if (j3 > 0) {
                c1anw.LIZJ = iLJJJJI - j3;
            }
            C715310Ruw.LJ("", new AObjectS497S0100000_17(c2182511ANa, 0));
        }
    }

    public static final void onChanged$30(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) throws Throwable {
        C0S1E c0s1e = (C0S1E) aObserverS247S0100000_17.l0;
        InfoStickerModel infoStickerModel = (InfoStickerModel) obj;
        c0s1e.LIZ(infoStickerModel, c0s1e.LJFF.getValue());
        HashMap<Integer, StickerItemModel> mapLJJJJIZL = C2268221DjV.LIZ().LJIIZILJ().LJJJJIZL();
        if (infoStickerModel != null && !Lists.isEmpty(infoStickerModel.stickers)) {
            mapLJJJJIZL.clear();
            for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                if (stickerItemModel == null) {
                    new AObjectS497S0100000_17(infoStickerModel, 19);
                } else if (stickerItemModel.isSubtitle() || stickerItemModel.isSubtitleRule()) {
                    int iLJIILLIIL = c0s1e.LJIJJ.LJIILLIIL();
                    if (iLJIILLIIL == -1) {
                        new AObjectS497S0100000_17(infoStickerModel, 20);
                    } else {
                        stickerItemModel.setId(iLJIILLIIL);
                        mapLJJJJIZL.put(Integer.valueOf(iLJIILLIIL), stickerItemModel);
                        c0s1e.LJIJJ.LJIL(iLJIILLIIL, stickerItemModel.currentOffsetX, stickerItemModel.currentOffsetY);
                        c0s1e.LJIJJ.LJJIIJ(iLJIILLIIL, stickerItemModel.scale);
                        c0s1e.LJIJJ.LJ(iLJIILLIIL, -stickerItemModel.rotateAngle);
                        c0s1e.LJIJJ.LJJIJ(iLJIILLIIL, stickerItemModel.startTime, stickerItemModel.endTime);
                        c0s1e.LJIJJ.LIZIZ(iLJIILLIIL, stickerItemModel.layerWeight);
                    }
                }
            }
        }
    }

    public static final void onChanged$4(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C712410RqG c712410RqGM4;
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObserverS247S0100000_17.l0;
        C0S1H c0s1h = (C0S1H) obj;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        if (c0s1h != null && c0s1h.getState() != null && c0s1h.getState().ordinal() >= VEEditor.VEState.INITIALIZED.ordinal()) {
            vEVideoPublishEditActivity.r.setVideoLength(c0s1h.getDuration());
            VideoPublishEditModel videoPublishEditModel = vEVideoPublishEditActivity.x;
            if (videoPublishEditModel != null) {
                videoPublishEditModel.setVideoLength(c0s1h.getDuration());
            }
            if (vEVideoPublishEditActivity.r.isMvThemeVideoType()) {
                MVInfoBean mvInfo = c0s1h.getMvInfo();
                if (mvInfo.width > 0 && mvInfo.height > 0) {
                    EditVideoSegment editVideoSegment = vEVideoPublishEditActivity.r.getPreviewInfo().getVideoList().get(0);
                    vEVideoPublishEditActivity.r.getPreviewInfo().getVideoList().set(0, editVideoSegment.copy(editVideoSegment.getVideoPath(), editVideoSegment.getAudioPath(), new VideoFileInfo(mvInfo.width, mvInfo.height, c0s1h.getDuration(), 30, 0)));
                }
            }
            if ((vEVideoPublishEditActivity.r.isRealDraft() || vEVideoPublishEditActivity.r.isFromCrash()) && (c712410RqGM4 = vEVideoPublishEditActivity.M4()) != null) {
                C721230SAs.LJII(c712410RqGM4.LIZ.LJIIIZ(), VEVideoPublishEditActivity.L4(vEVideoPublishEditActivity.r), vEVideoPublishEditActivity.P, vEVideoPublishEditActivity.N.LLLLIILLL());
                vEVideoPublishEditActivity.P.rf1(vEVideoPublishEditActivity.r.getAdvanceEditorModel());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$2(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C713310Rri c713310Rri;
        long jLJJJJI;
        C713310Rri c713310Rri2;
        C2182511ANa c2182511ANa = (C2182511ANa) aObserverS247S0100000_17.l0;
        VEEffectSelectOp vEEffectSelectOp = (VEEffectSelectOp) obj;
        c2182511ANa.getClass();
        if (vEEffectSelectOp != null) {
            int i = vEEffectSelectOp.mType;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            EffectModel effectModel = vEEffectSelectOp.mEffectModel;
                            EffectPointModel effectPointModel = vEEffectSelectOp.mPreviousModel;
                            AVServiceImpl.LIZ().setLastStickerId(effectModel.key, effectModel.resourceId, -1);
                            c2182511ANa.LIZLLL.setValue(C715290Ruu.LIZLLL(0L));
                            VideoEditViewModel videoEditViewModel = c2182511ANa.LJIL.getVideoEditViewModel();
                            if (videoEditViewModel != null && !C410370FwG.LIZ(videoEditViewModel.fl1()) && videoEditViewModel.fl1().size() == 1) {
                                jLJJJJI = videoEditViewModel.fl1().get(0).c;
                            } else {
                                jLJJJJI = c2182511ANa.LJJIFFI.LJJJJI();
                            }
                            long jLIZ = c2182511ANa.LJJII.LIZ(jLJJJJI);
                            if (effectPointModel == null) {
                                String str = effectModel.resDir;
                                c713310Rri2 = new C713310Rri();
                                c713310Rri2.LJI = 5;
                                c713310Rri2.LJIIJ = str;
                                c713310Rri2.LIZJ = 0L;
                                c713310Rri2.LIZLLL = jLIZ;
                            } else {
                                String str2 = effectModel.resDir;
                                int index = effectPointModel.getIndex();
                                String uuid = effectPointModel.getUuid();
                                c713310Rri2 = new C713310Rri();
                                c713310Rri2.LJI = 8;
                                c713310Rri2.LJIIJ = str2;
                                c713310Rri2.LIZJ = 0L;
                                c713310Rri2.LIZLLL = jLIZ;
                                c713310Rri2.LIZ = new int[]{index};
                                c713310Rri2.LIZIZ = new String[]{uuid};
                            }
                            c713310Rri2.LJ = 0L;
                            c713310Rri2.LJFF = jLJJJJI;
                            c713310Rri2.LJIIIIZZ = effectModel.color;
                            c713310Rri2.LJIIJJI = effectModel.key;
                            c713310Rri2.LJIIL = effectModel.name;
                            c713310Rri2.LJII = c2182511ANa.LJJII.LIZ;
                            c713310Rri2.LJIILJJIL = effectModel.category;
                            c713310Rri2.LJIILL = effectModel.extra;
                            c2182511ANa.LIZJ.setValue(c713310Rri2);
                            c2182511ANa.LJIIJJI();
                            return;
                        }
                        return;
                    }
                    int i2 = vEEffectSelectOp.action;
                    EffectModel effectModel2 = vEEffectSelectOp.mEffectModel;
                    if (i2 == 0) {
                        if (c2182511ANa.LJJIFFI == null) {
                            C1G59.LJI(C1776250wDM.LIZIZ, "VEEffectHelper selectFilterEffect mVEEditor is null");
                            return;
                        }
                        if (c2182511ANa.LJJII.LIZLLL()) {
                            return;
                        }
                        AVServiceImpl.LIZ().setLastStickerId(effectModel2.key, effectModel2.resourceId, -1);
                        C713310Rri c713310RriLIZ = C713310Rri.LIZ(c2182511ANa.LJJII.LIZJ(), effectModel2.resDir);
                        c713310RriLIZ.LJ = c2182511ANa.LJJII.LIZJ();
                        c713310RriLIZ.LJIIIIZZ = effectModel2.color;
                        c713310RriLIZ.LJIIJJI = effectModel2.key;
                        c713310RriLIZ.LJIIL = effectModel2.name;
                        c713310RriLIZ.LJII = c2182511ANa.LJJII.LIZ;
                        c713310RriLIZ.LJIILJJIL = effectModel2.category;
                        c713310RriLIZ.LJIILL = effectModel2.extra;
                        c2182511ANa.LIZJ.setValue(c713310RriLIZ);
                        c2182511ANa.LJIIJJI();
                        CreativeMonitorExperiment.LJII("effect_click", new AObjectS188S0200000_16(c2182511ANa, effectModel2, 1));
                        return;
                    }
                    if (i2 != 1 || (c713310Rri = (C713310Rri) c2182511ANa.LIZJ.getValue()) == null || c713310Rri.LJI != 0) {
                        return;
                    }
                    C713310Rri c713310RriLIZIZ = C713310Rri.LIZIZ(c2182511ANa.LJJII.LIZJ());
                    c713310RriLIZIZ.LJFF = c2182511ANa.LJJII.LIZJ();
                    c713310RriLIZIZ.LJII = c2182511ANa.LJJII.LIZ;
                    c2182511ANa.LIZJ.setValue(c713310RriLIZIZ);
                    c2182511ANa.LJIIJ();
                    return;
                }
                EffectModel effectModel3 = vEEffectSelectOp.mEffectModel;
                if (c2182511ANa.LJJII.LIZLLL()) {
                    return;
                }
                AVServiceImpl.LIZ().setLastStickerId(effectModel3.key, effectModel3.resourceId, -1);
                C713310Rri c713310RriLIZ2 = C713310Rri.LIZ(c2182511ANa.LJJII.LIZJ(), effectModel3.resDir);
                c713310RriLIZ2.LJ = c2182511ANa.LJJII.LIZJ();
                c713310RriLIZ2.LJIIIIZZ = effectModel3.color;
                c713310RriLIZ2.LJIIJJI = effectModel3.key;
                c713310RriLIZ2.LJIIL = effectModel3.name;
                c713310RriLIZ2.LJII = c2182511ANa.LJJII.LIZ;
                c713310RriLIZ2.LJIILJJIL = effectModel3.category;
                c713310RriLIZ2.LJIILIIL = effectModel3.duration;
                c713310RriLIZ2.LJIILL = effectModel3.extra;
                c2182511ANa.LIZJ.setValue(c713310RriLIZ2);
                c2182511ANa.LJIIJJI();
                long j = c713310RriLIZ2.LJ + effectModel3.duration;
                C713310Rri c713310RriLIZIZ2 = C713310Rri.LIZIZ(c2182511ANa.LJJIFFI.LJJIJL((int) j));
                c713310RriLIZIZ2.LJFF = j;
                c713310RriLIZIZ2.LJII = c2182511ANa.LJJII.LIZ;
                c2182511ANa.LIZJ.setValue(c713310RriLIZIZ2);
                CreativeMonitorExperiment.LJII("effect_click", new AObjectS188S0200000_16(c2182511ANa, effectModel3, 0));
                return;
            }
            c2182511ANa.LJIJI(vEEffectSelectOp.mTimePosition, false);
        }
    }

    public static final void onChanged$23(AObserverS247S0100000_17 aObserverS247S0100000_17, Object obj) {
        C0S1H c0s1h;
        IMEditActivity iMEditActivity = (IMEditActivity) aObserverS247S0100000_17.l0;
        int i = IMEditActivity.f12877t;
        iMEditActivity.getClass();
        C1G59.LJIILIIL(C1776250wDM.LIZIZ, "receive prepare done event in edit page");
        final C0SXI c0sxi = iMEditActivity.n;
        if (c0sxi != null) {
            c0sxi.LJJIFFI = true;
            c0sxi.LJ();
            if (c0sxi.LJIIJ == null) {
                FrameLayout frameLayout = (FrameLayout) c0sxi.LJII.findViewById(R.id._0d3_res_0x7f0aac07);
                c0sxi.LJIIIZ = frameLayout;
                C0SZP c0szp = new C0SZP(c0sxi.LJII, c0sxi.LJIIIIZZ, frameLayout, c0sxi.LIZLLL);
                c0sxi.LJIIJ = c0szp;
                c0szp.r.setTextStickerInputMobListener(new DefaultTextStickerInputMobListener(c0sxi.LJI(), c0sxi.LIZLLL.getEditReportModel().getShootWay(), c0sxi.LIZLLL.getEditContextModel().getCreationId(), c0sxi.LIZLLL.cameraType, c0sxi.LJFF()));
                C0SZP c0szp2 = c0sxi.LJIIJ;
                StoryStickerGestureLayout storyStickerGestureLayout = c0sxi.LJIILLIIL;
                if (storyStickerGestureLayout == null) {
                    c0szp2.getClass();
                } else {
                    c0szp2.e = storyStickerGestureLayout;
                    ((ArrayList) storyStickerGestureLayout.b).add(0, c0szp2.p);
                    StoryStickerGestureLayout storyStickerGestureLayout2 = c0szp2.e;
                    if (storyStickerGestureLayout2 != null) {
                        c0szp2.g = storyStickerGestureLayout2.getDeleteView();
                    }
                    c0szp2.g.LIZJ();
                }
                C0SZP c0szp3 = c0sxi.LJIIJ;
                String shootWay = c0sxi.LIZLLL.getEditReportModel().getShootWay();
                String creationId = c0sxi.LIZLLL.getEditContextModel().getCreationId();
                boolean zLJI = c0sxi.LJI();
                boolean zLJFF = c0sxi.LJFF();
                String str = c0sxi.LIZLLL.cameraType;
                TextStickerInputLayout textStickerInputLayout = c0szp3.r;
                textStickerInputLayout.z = shootWay;
                textStickerInputLayout.A = creationId;
                textStickerInputLayout.D = zLJI;
                textStickerInputLayout.E = zLJFF;
                textStickerInputLayout.B = str;
                final C0SZP c0szp4 = c0sxi.LJIIJ;
                c0szp4.y = new C0SYC() { // from class: X.0SXh
                    @Override // X.C0SYC
                    public final void LIZ() {
                    }

                    @Override // X.C0SYC
                    public final void dismiss() {
                        c0sxi.LJIIIZ(true, false);
                    }

                    @Override // X.C0SYC
                    public final void show() {
                        c0sxi.LJIIIZ(false, false);
                    }
                };
                c0szp4.r.setInputLayoutShowListener(new C0SYC() { // from class: X.0SXg
                    @Override // X.C0SYC
                    public final void LIZ() {
                    }

                    @Override // X.C0SYC
                    public final void show() {
                        C0SYC c0syc = c0szp4.y;
                        if (c0syc != null) {
                            c0syc.show();
                        }
                    }

                    @Override // X.C0SYC
                    public final void dismiss() {
                        C744010T0i c744010T0i = c0szp4.h;
                        if (c744010T0i != null) {
                            c744010T0i.LJIILIIL();
                        }
                        TextStickerInputLayout textStickerInputLayout2 = c0szp4.r;
                        if (textStickerInputLayout2 != null) {
                            textStickerInputLayout2.LIZJ();
                        }
                    }
                });
                C0SZP c0szp5 = c0sxi.LJIIJ;
                c0szp5.f = new C727110SXi(c0sxi);
                c0szp5.i = new InterfaceC726750SVy() { // from class: X.0SXV
                    @Override // X.InterfaceC726750SVy
                    public final void LIZ() {
                        C0SXI c0sxi2 = c0sxi;
                        C0SWH c0swh = c0sxi2.LJI;
                        if (c0swh != null) {
                            c0swh.LIZIZ();
                        }
                        C0SXY c0sxy = c0sxi2.LJIL;
                        if (c0sxy != null) {
                            c0sxy.LJJIJLIJ();
                        }
                    }
                };
                c0sxi.LIZJ.Zk1().observe(c0sxi.LJII, new AObjectS155S0100000_17(c0sxi, 19));
                StoryTextStickerViewModel storyTextStickerViewModelLIZLLL = c0sxi.LJIIJ.LIZLLL();
                MutableLiveData<Boolean> liveData = c0sxi.LIZJ.Zk1();
                storyTextStickerViewModelLIZLLL.getClass();
                Intrinsics.checkNotNullParameter(liveData, "liveData");
                storyTextStickerViewModelLIZLLL.a = liveData;
            }
            if (c0sxi.LJIL == null && (c0s1h = c0sxi.LJIJ) != null) {
                VESize vESizeLJJ = c0s1h.LJJ();
                C740440SuN c740440SuNLJI = C2268221DjV.LIZ().LJIIZILJ().ce().LJI();
                c0sxi.LJIL = c740440SuNLJI;
                c740440SuNLJI.f2253m = vESizeLJJ;
                IMEditActivity iMEditActivity2 = c0sxi.LJII;
                c740440SuNLJI.LJI(iMEditActivity2, c0sxi.LJIILLIIL, (FrameLayout) iMEditActivity2.findViewById(R.id._0d3_res_0x7f0aac07));
                c0sxi.LJIL.LIZIZ(new C0SYD(c0sxi));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x0260, code lost:
    
        if (com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt.LJJIFFI(r3.r, r3.x, r13, r3.H0, (X.C0S3S) X.C697650RIa.LIZ(r3).LIZJ(X.C0S3S.class)) == false) goto L107;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$12(Y.AObserverS247S0100000_17 r13, java.lang.Object r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS247S0100000_17.onChanged$12(Y.AObserverS247S0100000_17, java.lang.Object):void");
    }
}
