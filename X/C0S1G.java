package X;

import Y.AObjectS189S0200000_17;
import Y.AObjectS497S0100000_17;
import Y.ARunnableS353S0100000_17;
import android.view.SurfaceView;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.effect.ClipsModel;
import com.ss.android.ugc.aweme.effect.MultiSegmentPropExtra;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.edit.audioeffect.AudioEffectParam;
import com.ss.android.ugc.gamora.editor.beauty.bean.EditPageBeautyInfo;
import com.ss.android.ugc.gamora.editor.beauty.impl.EditBeautyViewModel;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VECurveSpeedUtils;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import com.ss.android.vesdk.utils.TEArrayUtils;
import com.xiaomi.mipush.sdk.Constants;
import dmt.av.video.VEPreviewParams;
import dmt.av.video.editorfactory.VEVideoEditor;
import dmt.av.video.editorfactory.VEVideoEditorCutVideoImpl;
import dmt.av.video.editorfactory.VEVideoEditorMultiEditImpl;
import dmt.av.video.editorfactory.VEVideoEditorMusicEffectImpl;
import dmt.av.video.editorfactory.VEVideoEditorMvImpl;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0S1G, reason: invalid class name */
/* loaded from: classes10.dex */
public class C0S1G implements Observer<VEPreviewParams> {
    public final /* synthetic */ LifecycleOwner a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ InterfaceC718640S0t c;
    public final /* synthetic */ C0S1E d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v29, types: [X.0S1F, com.ss.android.vesdk.VECommonCallback] */
    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        final VEPreviewParams vEPreviewParams = (VEPreviewParams) obj;
        C718550S0k.LIZ(vEPreviewParams);
        C0S1E c0s1e = this.d;
        VEVideoEditor vEVideoEditor = c0s1e.LJJIIZI;
        vEVideoEditor.LJIJJ = new InterfaceC715110Ruc() { // from class: X.0S1I
            @Override // X.InterfaceC715110Ruc
            public final void LIZ() {
                C0S1G c0s1g = this.LIZ;
                VEPreviewParams vEPreviewParams2 = vEPreviewParams;
                C0S1E c0s1e2 = c0s1g.d;
                if (!c0s1e2.LJIL) {
                    c0s1e2.LJIL = true;
                    C1G59.LIZJ(C1776250wDM.LIZIZ, "receive prepare done event");
                    c0s1g.d.LJJ.postValue(null);
                    C0S1E c0s1e3 = c0s1g.d;
                    c0s1e3.getClass();
                    if (vEPreviewParams2 != null && vEPreviewParams2.getMultiSegmentPropInfo() != null && vEPreviewParams2.getRecordStickers() != null) {
                        String[] strArrSplit = vEPreviewParams2.getRecordStickers().split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                        if (strArrSplit.length > 0) {
                            Keva keva = C0S1Z.LIZ;
                            C0S1Z.LIZ(c0s1e3.LJJIIZI, strArrSplit[0], C2268221DjV.LIZ().LJJZZI().getEffectPlatform());
                        }
                    }
                }
            }
        };
        int iLJJII = vEVideoEditor.LJJII(c0s1e.LIZIZ, vEPreviewParams, c0s1e.LIZLLL, this.a);
        C715310Ruw.LJ("VEVideoPublishEditPresenter#initByNLE", new AObjectS497S0100000_17(this, 15));
        C0S1E c0s1e2 = this.d;
        c0s1e2.LJIJJ = c0s1e2.LJJIIZI.LJJ();
        boolean z = true;
        if (this.b) {
            this.d.getClass();
            if (vEPreviewParams == null || vEPreviewParams.getCanvasWidth() <= vEPreviewParams.getCanvasHeight()) {
                AVScreenAdaptPresenter.LIZ.LIZJ(vEPreviewParams.getCanvasWidth(), vEPreviewParams.getCanvasHeight(), this.d.LIZLLL);
                C0S1E c0s1e3 = this.d;
                SurfaceView surfaceView = c0s1e3.LIZLLL;
                if (surfaceView != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) surfaceView.getLayoutParams();
                    layoutParams.height--;
                    layoutParams.topMargin = 0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0s1e3.LIZLLL, layoutParams);
                }
            }
        }
        C0S1E c0s1e4 = this.d;
        C2200071Aws c2200071Aws = c0s1e4.LJJIIZI.LJI;
        c0s1e4.LJIJI = c2200071Aws;
        if (!vEPreviewParams.mEnableAutoStart && c2200071Aws != null) {
            c2200071Aws.LIZJ(true, false);
        }
        final C0S1E c0s1e5 = this.d;
        if (c0s1e5.LJJIII) {
            ?? r1 = new VECommonCallback() { // from class: X.0S1F
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str) {
                    boolean z2;
                    C0S1E c0s1e6 = c0s1e5;
                    if (i == 4119) {
                        if (!c0s1e6.LJJIIZ) {
                            if (i2 == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            c0s1e6.LJII(z2, true);
                            return;
                        }
                        return;
                    }
                    c0s1e6.getClass();
                }
            };
            c0s1e5.LJJIFFI = r1;
            c0s1e5.LJIJJ.LJJJI(r1);
            String str = C1390140mAb.LIZ;
            c0s1e5.LJIJJ.LJJJLIIL(C0SD0.LIZIZ());
            c0s1e5.LJIJJ.LJJZZI();
            c0s1e5.LJ.postDelayed(new ARunnableS353S0100000_17(c0s1e5, 15), TimeUnit.SECONDS.toMillis(2L));
        }
        final C0S1E c0s1e6 = this.d;
        c0s1e6.getClass();
        if (C0RE2.LIZ() && c0s1e6.LJJIJIL == null) {
            c0s1e6.LJIJJ.LJLL();
            LifecycleOwner owner = c0s1e6.LIZJ;
            C0GU1 effectPlatform = C2268221DjV.LIZ().LJJZZI().getEffectPlatform();
            int iLIZ = C019N.LIZ();
            C0S1H c0s1h = c0s1e6.LJIJJ;
            EditPageBeautyInfo editPageBeautyInfo = (EditPageBeautyInfo) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), vEPreviewParams.editPageBeautyInfo, EditPageBeautyInfo.class);
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
            c0s1e6.LJJIJIL = new EditBeautyViewModel(owner, effectPlatform, iLIZ, c0s1h, editPageBeautyInfo, null);
            VECommonCallback vECommonCallback = new VECommonCallback() { // from class: X.0S1L
                @Override // com.ss.android.vesdk.VECommonCallback
                public final /* synthetic */ void onCallBackForTrack(int i, int i2, float f, long j) {
                    VECommonCallback.CC.$default$onCallBackForTrack(this, i, i2, f, j);
                }

                @Override // com.ss.android.vesdk.VECommonCallback
                public final void onCallback(int i, int i2, float f, String str2) {
                    C0S1E c0s1e7 = c0s1e6;
                    if (i == 4143) {
                        c0s1e7.LJJIJL = true;
                        EditBeautyViewModel editBeautyViewModel = c0s1e7.LJJIJIL;
                        if (editBeautyViewModel != null) {
                            editBeautyViewModel.a.LIZIZ = true;
                            editBeautyViewModel.c.LIZIZ.td();
                            return;
                        }
                        return;
                    }
                    c0s1e7.getClass();
                }
            };
            C0S1H c0s1h2 = c0s1e6.LJIJJ;
            if (c0s1h2 != null) {
                c0s1h2.LJJJI(vECommonCallback);
            }
            c0s1e6.LJJIJIL.d = new AObjectS497S0100000_17(c0s1e6, 17);
        }
        InterfaceC718640S0t interfaceC718640S0t = this.c;
        if (interfaceC718640S0t != null) {
            C0S1E c0s1e7 = this.d;
            c0s1e7.getClass();
            InterfaceC1368210lbE interfaceC1368210lbELJI = C2268221DjV.LIZ().LJJZZI().LJI();
            C0R7Z c0r7zLJIIL = interfaceC1368210lbELJI.LJIIL();
            interfaceC1368210lbELJI.LJIIIZ(-1, false);
            LifecycleOwner owner2 = c0s1e7.LIZJ;
            final String editFilterId = interfaceC718640S0t.getPresenterFilterModel().getEditFilterId();
            final String selectedFilterResId = interfaceC718640S0t.getPresenterFilterModel().getSelectedFilterResId();
            final AObjectS189S0200000_17 aObjectS189S0200000_17 = new AObjectS189S0200000_17(c0s1e7, interfaceC718640S0t, 28);
            Intrinsics.checkNotNullParameter(c0r7zLJIIL, "<this>");
            Intrinsics.checkNotNullParameter(owner2, "owner");
            c0r7zLJIIL.LIZLLL().observe(owner2, new Observer() { // from class: X.0R7S
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    T next;
                    List list = (List) obj2;
                    Function1<FilterBean, Unit> function1 = aObjectS189S0200000_17;
                    Intrinsics.checkNotNull(list);
                    String str2 = selectedFilterResId;
                    String str3 = editFilterId;
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            FilterBean filterBean = (FilterBean) next;
                            if (Intrinsics.areEqual(filterBean.getResId(), str2)) {
                                break;
                            }
                            if (str3 != null) {
                                int id = filterBean.getId();
                                Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str3);
                                if (intOrNull != null && id == intOrNull.intValue()) {
                                    break;
                                }
                            }
                        } else {
                            next = (T) null;
                            break;
                        }
                    }
                    function1.invoke(next);
                }
            });
        }
        VEVideoEditor vEVideoEditor2 = this.d.LJJIIZI;
        vEVideoEditor2.getClass();
        vEVideoEditor2.LJIJI().LJJJI(new C715330Ruy(vEVideoEditor2));
        if (vEPreviewParams.getMultiSegmentPropInfo() != null) {
            Keva keva = C0S1Z.LIZ;
            VEVideoEditor veVideoEditor = this.d.LJJIIZI;
            MultiSegmentPropExtra multiSegmentPropInfo = vEPreviewParams.getMultiSegmentPropInfo();
            Intrinsics.checkNotNullParameter(veVideoEditor, "veVideoEditor");
            Intrinsics.checkNotNullParameter(multiSegmentPropInfo, "multiSegmentPropInfo");
            veVideoEditor.getClass();
            if (!multiSegmentPropInfo.getClips().isEmpty() && veVideoEditor.LJIIIIZZ != null) {
                List<ClipsModel> clips = multiSegmentPropInfo.getClips();
                int[] iArr = new int[clips.size()];
                int size = clips.size();
                VEClipTimelineParam[] vEClipTimelineParamArr = new VEClipTimelineParam[size];
                for (int i = 0; i < size; i++) {
                    iArr[i] = i;
                    ClipsModel clipsModel = clips.get(i);
                    float duration = clipsModel.getDuration();
                    List<Float> xPoints = clipsModel.getXPoints();
                    List<Float> yPoints = clipsModel.getYPoints();
                    float[] floatArray = TEArrayUtils.toFloatArray(xPoints);
                    float[] floatArray2 = TEArrayUtils.toFloatArray(yPoints);
                    float[] fArrTransferTrimPointXtoSeqPointX = VECurveSpeedUtils.transferTrimPointXtoSeqPointX(floatArray, floatArray2);
                    double aveCurveSpeed = new VECurveSpeedUtils(fArrTransferTrimPointXtoSeqPointX, floatArray2).getAveCurveSpeed();
                    VEClipTimelineParam vEClipTimelineParam = new VEClipTimelineParam();
                    vEClipTimelineParam.curveSpeedPointX = fArrTransferTrimPointXtoSeqPointX;
                    vEClipTimelineParam.curveSpeedPointY = floatArray2;
                    vEClipTimelineParam.trimIn = 0;
                    vEClipTimelineParam.trimOut = (int) (duration * 1000);
                    vEClipTimelineParam.speed = aveCurveSpeed;
                    vEClipTimelineParamArr[i] = vEClipTimelineParam;
                }
                veVideoEditor.LJIJI().setAutoPrepare(false);
                veVideoEditor.LJIJI().LLIILZL();
                veVideoEditor.LJIJI().LJLLI(0, iArr, vEClipTimelineParamArr);
                z = true;
                veVideoEditor.LJIJI().LJLLI(1, iArr, vEClipTimelineParamArr);
                veVideoEditor.LJIJI().setAutoPrepare(true);
            }
        }
        Function0<Unit> function0 = this.d.LJJI;
        if (function0 != null) {
            function0.invoke();
        }
        C0S1E c0s1e8 = this.d;
        VEVideoEditor vEVideoEditor3 = c0s1e8.LJJIIZI;
        if (c0s1e8.LJJIIJZLJL && vEPreviewParams.getRecordData().isMultiEditRetake()) {
            z = false;
        }
        vEVideoEditor3.LJJIII(z);
        if (this.d.LJIIJJI == null) {
            new C0S1J();
        }
        AudioEffectParam audioEffectParam = vEPreviewParams.mVeAudioEffectParam;
        if (audioEffectParam != null) {
            C715160Ruh c715160RuhLIZ = C715150Rug.LIZ(audioEffectParam);
            C0S1J<C715160Ruh> c0s1j = this.d.LJIIJJI;
            if (c0s1j == null) {
                c0s1j = new C0S1J<>();
            }
            c0s1j.setValue(c715160RuhLIZ);
        }
        C0S1E c0s1e9 = this.d;
        VEVideoEditor vEVideoEditor4 = c0s1e9.LJJIIZI;
        if (!(vEVideoEditor4 instanceof VEVideoEditorMusicEffectImpl) && !(vEVideoEditor4 instanceof VEVideoEditorMvImpl)) {
            if ((vEVideoEditor4 instanceof VEVideoEditorMultiEditImpl) || (vEVideoEditor4 instanceof VEVideoEditorCutVideoImpl)) {
                c0s1e9.LJIJJ.LLIILII(0, 0, vEPreviewParams.mVolume);
            } else {
                String[] strArr = vEPreviewParams.mAudioPaths;
                if (strArr != null && strArr.length == 1) {
                    c0s1e9.LJIJJ.LLIILII(0, 0, vEPreviewParams.mVolume);
                }
            }
        } else {
            c0s1e9.LJIJJ.LLIILII(0, 1, vEPreviewParams.mMusicVolume);
        }
        if (vEPreviewParams.mIsFastImport || vEPreviewParams.mIsCutSameType) {
            C0S1H c0s1h3 = this.d.LJIJJ;
            c0s1h3.LLIILII(c0s1h3.LLIIIJ().mOriginalSoundTrackIndex, this.d.LJIJJ.LLIIIJ().mOriginalSoundTrackType, vEPreviewParams.mVolume);
        }
        if (this.d.LJIJJ.LLILII() != 0) {
            C0S1H c0s1h4 = this.d.LJIJJ;
            c0s1h4.LLIILII(c0s1h4.LLILII(), this.d.LJIJJ.LJJIJIIJI(), vEPreviewParams.mVolume);
        }
        this.d.LJIJJLI.setValue(Integer.valueOf(iLJJII));
        this.d.getClass();
    }

    public C0S1G(C0S1E c0s1e, LifecycleOwner lifecycleOwner, boolean z, InterfaceC718640S0t interfaceC718640S0t) {
        this.d = c0s1e;
        this.a = lifecycleOwner;
        this.b = z;
        this.c = interfaceC718640S0t;
    }
}
