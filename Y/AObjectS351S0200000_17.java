package Y;

import X.C08VT;
import X.C0SLF;
import X.C1395270mIs;
import X.C721520SBv;
import X.C722920SHf;
import X.InterfaceC687510QrC;
import X.InterfaceC689590QuY;
import X.InterfaceC741680SwN;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commentsticker.RecordCommentStickerComponent;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.interactsticker.videoqa.RecordVideoQAStickerComponent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackLivePhotoData;
import com.ss.android.ugc.aweme.sticker.text2.restore.TextStickerRestoreComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorBottomBarComponent;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarAPI;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.uicomponents.ADVEditorNavigationBarComponent;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.music.EffectMusicConsumeComponent;
import com.ss.android.ugc.aweme.tools.infini.enhancehdr.InfiniEnhanceHDRComponent;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV2;
import com.ss.android.ugc.aweme.tools.infini.livephoto.InfiniLivePhotoComponentV3;
import com.ss.android.ugc.aweme.tools.infini.livephoto.utils.InfiniEditLiveUtilsKt;
import com.ss.android.ugc.aweme.tools.infini.memories.MemoriesAnniversaryApiComponent;
import com.ss.android.ugc.aweme.tools.infini.music.edit.panel.InfiniMusicPanelComponentApi;
import com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class AObjectS351S0200000_17 implements C08VT {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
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
        }
    }

    public static final void onChanged$10(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        ((InfiniLivePhotoComponentV2) aObjectS351S0200000_17.l0).x0(((InfiniWindowsPreviewApi) aObjectS351S0200000_17.l1).r5());
    }

    public static final void onChanged$11(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        InfiniEditLiveUtilsKt.LJ((InfiniLivePhotoComponentV2) aObjectS351S0200000_17.l0, (InfiniWindowsPreviewApi) aObjectS351S0200000_17.l1);
    }

    public static final void onChanged$13(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        InfiniEditLiveUtilsKt.LJ((InfiniLivePhotoComponentV3) aObjectS351S0200000_17.l0, (InfiniWindowsPreviewApi) aObjectS351S0200000_17.l1);
    }

    public static final void onChanged$14(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        MemoriesAnniversaryApiComponent.s0((MemoriesAnniversaryApiComponent) aObjectS351S0200000_17.l0, (InfiniMusicPanelComponentApi) aObjectS351S0200000_17.l1, (AVMusic) obj);
    }

    public static final void onChanged$8(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        ((EffectMusicConsumeComponent) aObjectS351S0200000_17.l0).B0((InfiniMusicPanelComponentApi) aObjectS351S0200000_17.l1, (AVMusic) obj);
    }

    public static final void onChanged$9(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        InfiniEnhanceHDRComponent.z0((InfiniComposer) aObjectS351S0200000_17.l0, (InfiniEnhanceHDRComponent) aObjectS351S0200000_17.l1);
    }

    public static final void onChanged$0(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        boolean z;
        ((RecordCommentStickerComponent) aObjectS351S0200000_17.l0).s0().S9();
        RecordCommentStickerComponent recordCommentStickerComponent = (RecordCommentStickerComponent) aObjectS351S0200000_17.l0;
        if (((InterfaceC689590QuY) aObjectS351S0200000_17.l1).p70() && !((InterfaceC689590QuY) aObjectS351S0200000_17.l1).S91()) {
            z = true;
        } else {
            z = false;
        }
        recordCommentStickerComponent.LIZ(z);
    }

    public static final void onChanged$1(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        boolean z;
        ((RecordCommentStickerComponent) aObjectS351S0200000_17.l0).s0().S9();
        RecordCommentStickerComponent recordCommentStickerComponent = (RecordCommentStickerComponent) aObjectS351S0200000_17.l0;
        if (((InterfaceC687510QrC) aObjectS351S0200000_17.l1).lD0() && !((InterfaceC687510QrC) aObjectS351S0200000_17.l1).Ul() && !((InterfaceC687510QrC) aObjectS351S0200000_17.l1).ex0()) {
            z = true;
        } else {
            z = false;
        }
        recordCommentStickerComponent.LIZ(z);
    }

    public static final void onChanged$2(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        boolean z;
        ((RecordVideoQAStickerComponent) aObjectS351S0200000_17.l0).s0().S9();
        RecordVideoQAStickerComponent recordVideoQAStickerComponent = (RecordVideoQAStickerComponent) aObjectS351S0200000_17.l0;
        if (((InterfaceC689590QuY) aObjectS351S0200000_17.l1).p70() && !((InterfaceC689590QuY) aObjectS351S0200000_17.l1).S91()) {
            z = true;
        } else {
            z = false;
        }
        recordVideoQAStickerComponent.LIZ(z);
    }

    public static final void onChanged$3(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        boolean z;
        ((RecordVideoQAStickerComponent) aObjectS351S0200000_17.l0).s0().S9();
        RecordVideoQAStickerComponent recordVideoQAStickerComponent = (RecordVideoQAStickerComponent) aObjectS351S0200000_17.l0;
        if (((InterfaceC687510QrC) aObjectS351S0200000_17.l1).lD0() && !((InterfaceC687510QrC) aObjectS351S0200000_17.l1).Ul()) {
            z = true;
        } else {
            z = false;
        }
        recordVideoQAStickerComponent.LIZ(z);
    }

    public static final void onChanged$6(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        if (!((InfiniSubtitleApi) aObjectS351S0200000_17.l0).F7() && ((InfiniSubtitleApi) aObjectS351S0200000_17.l0).w().getValue().booleanValue()) {
            ((ADVEditorNavigationBarComponent) aObjectS351S0200000_17.l1).Gd(ADVEditorNavigationBarAPI.BarShowStateChangeFrom.BATCH_SUBTITLE, false);
        }
    }

    public static final void onChanged$7(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        if (!((InfiniSubtitleApi) aObjectS351S0200000_17.l0).F7() && ((InfiniSubtitleApi) aObjectS351S0200000_17.l0).w().getValue().booleanValue()) {
            ((ADVEditorNavigationBarComponent) aObjectS351S0200000_17.l1).Gd(ADVEditorNavigationBarAPI.BarShowStateChangeFrom.CLICK_SUBTITLE, false);
        }
    }

    public static final void onChanged$12(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        ((InfiniLivePhotoComponentV3) aObjectS351S0200000_17.l0).z0(((InfiniWindowsPreviewApi) aObjectS351S0200000_17.l1).r5());
        if (CreationReviewerExtKt.j(((InfiniLivePhotoComponentV3) aObjectS351S0200000_17.l0).getCreationData())) {
            List<InterfaceC741680SwN> listLJJIJLIJ = ((InfiniWindowsPreviewApi) aObjectS351S0200000_17.l1).Ae().LJJIJLIJ();
            InfiniLivePhotoComponentV3 infiniLivePhotoComponentV3 = (InfiniLivePhotoComponentV3) aObjectS351S0200000_17.l0;
            for (InterfaceC741680SwN interfaceC741680SwN : listLJJIJLIJ) {
                InfiniPackLivePhotoData livePhotoData = interfaceC741680SwN.getData().getLivePhotoData();
                if (livePhotoData != null) {
                    infiniLivePhotoComponentV3.x0(livePhotoData.getMode(), interfaceC741680SwN);
                }
            }
        }
    }

    public static final void onChanged$5(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        NLETrackType nLETrackTypeLJIILJJIL;
        C0SLF c0slf = (C0SLF) obj;
        NLETrack nLETrack = c0slf.LIZ;
        NLETrackType nLETrackTypeLJIILJJIL2 = null;
        if (nLETrack != null) {
            nLETrackTypeLJIILJJIL = C722920SHf.LJIILJJIL(nLETrack);
        } else {
            nLETrackTypeLJIILJJIL = null;
        }
        if (nLETrackTypeLJIILJJIL == NLETrackType.AUDIO) {
            ((ADVEditorBottomBarComponent) aObjectS351S0200000_17.l0).setState(new ALambdaS901S0100000_17((String[]) aObjectS351S0200000_17.l1, 342));
            return;
        }
        NLETrack nLETrack2 = c0slf.LIZ;
        if (nLETrack2 != null) {
            nLETrackTypeLJIILJJIL2 = C722920SHf.LJIILJJIL(nLETrack2);
        }
        if (nLETrackTypeLJIILJJIL2 != NLETrackType.VIDEO) {
            return;
        }
        NLETrackSlot nLETrackSlot = c0slf.LIZIZ;
        if (nLETrackSlot != null && C721520SBv.LJIILL(nLETrackSlot)) {
            ((ADVEditorBottomBarComponent) aObjectS351S0200000_17.l0).setState(AFLambdaS373S0000000_17.get$arr$(111));
        } else {
            ((ADVEditorBottomBarComponent) aObjectS351S0200000_17.l0).setState(AFLambdaS373S0000000_17.get$arr$(112));
        }
    }

    public static final void onChanged$15(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        boolean z;
        InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) ((InfiniEditStickerAdaptComponent) aObjectS351S0200000_17.l0).O0().Ae().LJJIJLIJ());
        if (interfaceC741680SwN != null) {
            Ref.IntRef intRef = (Ref.IntRef) aObjectS351S0200000_17.l1;
            InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = (InfiniEditStickerAdaptComponent) aObjectS351S0200000_17.l0;
            if (InfiniPackDataReviewerExtKt.LJJJLZIJ(interfaceC741680SwN.getData())) {
                boolean z2 = false;
                if (intRef.element == 1 && infiniEditStickerAdaptComponent.O0().Ae().LJJIJLIJ().size() != 1) {
                    z = true;
                } else {
                    z = false;
                }
                if (intRef.element != 1 && infiniEditStickerAdaptComponent.O0().Ae().LJJIJLIJ().size() == 1) {
                    z2 = true;
                }
                if (z || z2) {
                    infiniEditStickerAdaptComponent.T.LJI(Unit.INSTANCE);
                }
            }
        }
        ((Ref.IntRef) aObjectS351S0200000_17.l1).element = ((InfiniEditStickerAdaptComponent) aObjectS351S0200000_17.l0).O0().Ae().LJJIJLIJ().size();
    }

    public static final void onChanged$4(AObjectS351S0200000_17 aObjectS351S0200000_17, Object obj) {
        Pair pair;
        String str = (String) obj;
        TextStickerRestoreComponent textStickerRestoreComponent = (TextStickerRestoreComponent) aObjectS351S0200000_17.l0;
        if (!textStickerRestoreComponent.l) {
            textStickerRestoreComponent.l = true;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            Float fValueOf = Float.valueOf(-1.0f);
            if (zIsEmpty) {
                pair = new Pair(fValueOf, fValueOf);
            } else {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    double dOptDouble = jSONObject.optDouble("totalWidth", -1.0d);
                    double dOptDouble2 = jSONObject.optDouble("totalHeight", -1.0d);
                    int i = textStickerRestoreComponent.t0().LIZIZ.invoke(null).width;
                    int i2 = textStickerRestoreComponent.t0().LIZIZ.invoke(null).height;
                    pair = new Pair(Float.valueOf((float) ((dOptDouble / i) * textStickerRestoreComponent.u0().getFirst().intValue())), Float.valueOf((float) ((dOptDouble2 / i2) * r1.getSecond().intValue())));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex8.res3.tex13", "paviwid1andhe", "java/lang/Exception", ProfileManager.VERSION);
                    pair = new Pair(fValueOf, fValueOf);
                }
            }
            C1395270mIs.LIZLLL(0L, new ALambdaS291S0300000_17((TextStickerRestoreComponent) aObjectS351S0200000_17.l0, (TextStickerRestoreComponent) aObjectS351S0200000_17.l1, (StickerItemModel) pair, (Pair<Float, Float>) 7));
        }
    }

    public AObjectS351S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
