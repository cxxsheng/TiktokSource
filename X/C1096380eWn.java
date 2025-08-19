package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEBrushSaveCallback;
import com.bytedance.ies.nle.editor_jni.INLEMediaSession;
import com.bytedance.ies.nle.editor_jni.NLEBrushOption;
import com.bytedance.ies.nle.editor_jni.NLEBrushStickerState;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLESegmentBrushSticker;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.brush.BrushContextData;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.ugc.android.editor.preview.defaultmaterial.brush.data.BrushParam;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1096380eWn implements InterfaceC1396280mKV {
    public static final /* synthetic */ int LJIIZILJ = 0;
    public final NLEEditor LIZ;
    public final INLEMediaSession LIZIZ;
    public final Function1<NLEBrushStickerState, Unit> LIZJ;
    public final MutableLiveData<Boolean> LIZLLL;
    public final MutableLiveData<Boolean> LJ;
    public NLESegmentBrushSticker LJFF;
    public NLETrackSlot LJI;
    public NLETrack LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public boolean LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public String LJIILL;
    public Integer LJIILLIIL;

    @Override // X.InterfaceC1396280mKV
    public final MutableLiveData LJFF() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1396280mKV
    public final MutableLiveData LJI() {
        return this.LJ;
    }

    @Override // X.InterfaceC1396280mKV
    public final NLESegmentBrushSticker LJIILJJIL() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1396280mKV
    public final String LJIIZILJ() {
        String uuid = this.LJFF.getUUID();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
        return uuid;
    }

    @Override // X.InterfaceC1396280mKV
    public final void LJIJJLI() {
        this.LJFF.LJIJJ(NLEBrushOption.BrushEnd);
        this.LIZ.LIZJ();
        LJJIIZI();
    }

    @Override // X.InterfaceC1396340mKb
    public final boolean LIZIZ() {
        if (this.LIZIZ.LJIIL().LJJJJJL(this.LJI.getUUID()).LJ() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1396320mKZ
    public final void LJII() {
        this.LJFF.LJJI(this.LJFF.LJIILLIIL() + 1);
        this.LJIILIIL = 0;
        this.LJ.setValue(Boolean.FALSE);
        this.LIZLLL.setValue(Boolean.TRUE);
    }

    @Override // X.InterfaceC1396280mKV
    public final boolean LJIIJJI() {
        Integer num = this.LJIILLIIL;
        if (num != null && num.intValue() == 0 && this.LJFF.LJIILLIIL() == 0) {
            return true;
        }
        return false;
    }

    public final void LJJIIZI() {
        NLEBrushStickerState nLEBrushStickerStateLJJJJJL = this.LIZIZ.LJIIL().LJJJJJL(this.LJI.getUUID());
        if (nLEBrushStickerStateLJJJJJL != null) {
            this.LIZJ.invoke(nLEBrushStickerStateLJJJJJL);
        }
    }

    @Override // X.InterfaceC1396280mKV
    public final void release() {
        this.LIZ.LJIIIZ().LJJLIIIJLLLLLLLZ(this.LJII);
        this.LIZ.LIZJ();
        LJJIIZI();
    }

    @Override // X.InterfaceC1396280mKV
    public final void LJ() {
        int iLJIILLIIL = this.LJFF.LJIILLIIL();
        if (iLJIILLIIL <= 0) {
            return;
        }
        this.LJIILIIL++;
        this.LJFF.LJJI(iLJIILLIIL - 1);
        this.LJFF.LJIJJ(NLEBrushOption.BrushUndo);
        this.LIZ.LIZJ();
        LJJIIZI();
        if (this.LJFF.LJIILLIIL() <= 0) {
            this.LIZLLL.setValue(Boolean.FALSE);
        }
        if (this.LJIILIIL > 0) {
            this.LJ.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1396280mKV
    public final void LJIIIIZZ() {
        this.LJFF.LJIJI(this.LJFF.LJIILLIIL());
        this.LJFF.LJJI(0);
        this.LJFF.LJIJJ(NLEBrushOption.BrushMultiUndo);
        this.LIZ.LIZJ();
        LJJIIZI();
        this.LIZLLL.setValue(Boolean.FALSE);
    }

    @Override // X.InterfaceC1396280mKV
    public final void LJIJ() {
        int i = this.LJIILIIL;
        if (i <= 0) {
            return;
        }
        this.LJIILIIL = i - 1;
        NLESegmentBrushSticker nLESegmentBrushSticker = this.LJFF;
        nLESegmentBrushSticker.LJJI(nLESegmentBrushSticker.LJIILLIIL() + 1);
        this.LJFF.LJIJJ(NLEBrushOption.BrushRedo);
        this.LIZ.LIZJ();
        LJJIIZI();
        if (this.LJIILIIL <= 0) {
            this.LJ.setValue(Boolean.FALSE);
        }
        if (this.LJFF.LJIILLIIL() > 0) {
            this.LIZLLL.setValue(Boolean.TRUE);
        }
    }

    @Override // X.InterfaceC1396340mKb
    public final boolean LJJI() {
        NLETrackSlot nLETrackSlotLIZ;
        NLEModel nLEModelLJIIIZ = this.LIZ.LJIIIZ();
        if (nLEModelLJIIIZ == null || (nLETrackSlotLIZ = C768060Txp.LIZ(nLEModelLJIIIZ)) == null) {
            return false;
        }
        this.LJI = nLETrackSlotLIZ;
        NLETrack nLETrackLJJJJI = nLEModelLJIIIZ.LJJJJI("brush_track_key", "brush_track_tag");
        if (nLETrackLJJJJI == null) {
            return false;
        }
        this.LJII = nLETrackLJJJJI;
        NLESegmentBrushSticker nLESegmentBrushStickerLJIIIZ = NLESegmentBrushSticker.LJIIIZ(this.LJI.LJJLIIIJILLIZJL());
        if (nLESegmentBrushStickerLJIIIZ == null) {
            return false;
        }
        this.LJFF = nLESegmentBrushStickerLJIIIZ;
        return true;
    }

    public final BrushParam LJJIII() {
        boolean z;
        String strLJIILIIL = this.LJFF.LJIILIIL();
        if (strLJIILIIL != null && strLJIILIIL.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            return (BrushParam) GsonUtil.getGson().fromJson(strLJIILIIL, BrushParam.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bru.bru3", "gbruparfnle", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // X.InterfaceC1396280mKV
    public final void LJJII() {
        NLETrack next;
        if (!this.LJIILJJIL) {
            return;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = this.LIZ.LJIIIZ().LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getUUID(), this.LJII.getUUID())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack = next;
        if (nLETrack != null) {
            this.LJII = nLETrack;
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ, 0);
            if (nLETrackSlot == null) {
                nLETrackSlot = new NLETrackSlot();
            }
            this.LJI = nLETrackSlot;
            NLESegmentBrushSticker nLESegmentBrushStickerLJIIIZ = NLESegmentBrushSticker.LJIIIZ(nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentBrushStickerLJIIIZ == null) {
                nLESegmentBrushStickerLJIIIZ = new NLESegmentBrushSticker();
            }
            this.LJFF = nLESegmentBrushStickerLJIIIZ;
        }
        this.LJFF.LJIJJ(NLEBrushOption.BrushBegin);
        this.LIZ.LIZJ();
        LJJIIZI();
    }

    @Override // X.InterfaceC1396280mKV
    public final void LJIILLIIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LJIILL = path;
    }

    @Override // X.InterfaceC1396280mKV
    public final void LIZ(int i) {
        BrushParam brushParamLJJIII = LJJIII();
        if (brushParamLJJIII != null) {
            brushParamLJJIII.setBrush_size(i);
            LJJIIJ(brushParamLJJIII);
        }
    }

    @Override // X.InterfaceC1396340mKb
    public final void LJIIL(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LJI.setExtra("extra_paint_name", name);
    }

    @Override // X.InterfaceC1396340mKb
    public final void LJIILL(int i) {
        this.LJI.setExtra("extra_stroke_progress", String.valueOf(i));
    }

    @Override // X.InterfaceC1396340mKb
    public final void LJIJJ(int i) {
        this.LJI.setExtra("extra_brush_color", String.valueOf(i));
    }

    @Override // X.InterfaceC1396280mKV
    public final void LJJIFFI(int i) {
        List<Float> listLJJIIZ = LJJIIZ(i);
        this.LJIIL = i;
        BrushParam brushParamLJJIII = LJJIII();
        if (brushParamLJJIII != null) {
            brushParamLJJIII.setBrush_color(listLJJIIZ);
            LJJIIJ(brushParamLJJIII);
        }
    }

    public final void LJJIIJ(BrushParam brushParam) {
        this.LJFF.LJIJJ(NLEBrushOption.BrushSetParam);
        this.LJFF.LJIJJLI(GsonProtectorUtils.toJson(GsonUtil.getGson(), brushParam, BrushParam.class));
        this.LIZ.LIZJ();
        LJJIIZI();
    }

    public final void LJJIIJZLJL(String str) {
        this.LJFF.LJIJJ(NLEBrushOption.BrushSetResource);
        this.LJFF.LJIL(str);
        this.LIZ.LIZJ();
        LJJIIZI();
    }

    @Override // X.InterfaceC1396280mKV
    public final void LIZJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        new File(path).mkdirs();
        this.LJFF.LJIJ(GsonProtectorUtils.toJson(GsonUtil.getGson(), new BrushContextData(path), BrushContextData.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0eWo] */
    @Override // X.InterfaceC1396340mKb
    public final void LIZLLL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        System.currentTimeMillis();
        new File(path).mkdirs();
        this.LIZIZ.LJIIL().LJLIIIL(this.LJI.getUUID(), path, new INLEBrushSaveCallback() { // from class: X.0eWo
            @Override // com.bytedance.ies.nle.editor_jni.INLEBrushSaveCallback
            public final void LIZ(boolean z) {
            }
        });
        this.LJFF.LJIJ(GsonProtectorUtils.toJson(GsonUtil.getGson(), new BrushContextData(path), BrushContextData.class));
    }

    public final List<Float> LJJIIZ(int i) {
        float f;
        float f2 = ((i >> 16) & 255) / 255.0f;
        float f3 = ((i >> 8) & 255) / 255.0f;
        float f4 = (i & 255) / 255.0f;
        if (this.LJIIJJI) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4), Float.valueOf(f)});
    }

    @Override // X.InterfaceC1396280mKV
    public final void LJIILIIL(String type, String path) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(path, "path");
        LJJIIJZLJL(path);
        this.LJIIJJI = Intrinsics.areEqual(type, "HIGHLIGHT");
        LJJIFFI(this.LJIIL);
    }

    @Override // X.InterfaceC1396280mKV
    public final void LJIJI(String cachePath, NLESegmentBrushSticker enterSegment) {
        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        Intrinsics.checkNotNullParameter(enterSegment, "enterSegment");
        NLEModel nLEModelLJIIIZ = this.LIZ.LJIIIZ();
        if (nLEModelLJIIIZ == null) {
            return;
        }
        NLETrack nLETrack = new NLETrack();
        NLETrackSlot nLETrackSlot = new NLETrackSlot();
        NLESegmentBrushSticker nLESegmentBrushSticker = new NLESegmentBrushSticker();
        nLETrackSlot.LJJIJLIJ(this.LJI.LJIIJJI());
        nLETrackSlot.LJJIII(this.LJI.LIZIZ());
        nLETrackSlot.LJJJ(19999);
        nLESegmentBrushSticker.LJJI(enterSegment.LJIILLIIL());
        nLESegmentBrushSticker.LJIIZILJ(enterSegment.LJIIJ());
        nLESegmentBrushSticker.LJIJJ(enterSegment.LJIIL());
        nLESegmentBrushSticker.LJIJ(enterSegment.LJIIJJI());
        nLESegmentBrushSticker.LJIJJLI(enterSegment.LJIILIIL());
        nLESegmentBrushSticker.LJJ(enterSegment.LJIILL());
        nLETrackSlot.LJLIIL(nLESegmentBrushSticker);
        nLETrack.setExtra("brush_track_key", "brush_track_tag");
        nLETrack.LJJJJ(nLETrackSlot);
        nLEModelLJIIIZ.LJJJI(nLETrack);
        this.LJFF = nLESegmentBrushSticker;
        this.LJIILLIIL = Integer.valueOf(enterSegment.LJIILLIIL());
        this.LJII = nLETrack;
        this.LJI = nLETrackSlot;
        this.LIZ.LIZJ();
    }

    @Override // X.InterfaceC1396320mKZ
    public final void LJIIJ(float f, float f2, float f3) {
        if (f > 0.0f) {
            this.LJIIIIZZ = f;
        } else {
            this.LJIIIIZZ = 1.0f;
        }
        this.LIZIZ.LJI().LJJJJLL(f2, f3, f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1096380eWn(NLEEditor editor, INLEMediaSession session, Function1<? super NLEBrushStickerState, Unit> onUpdateBrushData) {
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(onUpdateBrushData, "onUpdateBrushData");
        this.LIZ = editor;
        this.LIZIZ = session;
        this.LIZJ = onUpdateBrushData;
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData2 = new MutableLiveData<>();
        this.LIZLLL = mutableLiveData;
        this.LJ = mutableLiveData2;
        this.LJFF = new NLESegmentBrushSticker();
        this.LJI = new NLETrackSlot();
        this.LJII = new NLETrack();
        this.LJIIIIZZ = 1.0f;
        this.LJIIL = -1;
        this.LJIILL = "";
    }

    @Override // X.InterfaceC1396320mKZ
    public final void LJJ(float f, float f2, NLEBrushOption touchEventOption) {
        Intrinsics.checkNotNullParameter(touchEventOption, "touchEventOption");
        float f3 = this.LJIIIIZZ;
        float f4 = f / f3;
        float f5 = f2 / f3;
        if (Math.abs(f4) > 1.0f) {
            if (f > 0.0f) {
                f4 = 1.0f;
            } else {
                f4 = -1.0f;
            }
        }
        if (Math.abs(f5) > 1.0f) {
            if (f2 > 0.0f) {
                f5 = 1.0f;
            } else {
                f5 = -1.0f;
            }
        }
        this.LJFF.LJIJJ(touchEventOption);
        NLESegmentBrushSticker nLESegmentBrushSticker = this.LJFF;
        NLEPoint nLEPoint = new NLEPoint();
        nLEPoint.LIZLLL(f4);
        nLEPoint.LJ(f5);
        nLESegmentBrushSticker.LJJ(nLEPoint);
        System.currentTimeMillis();
        if (touchEventOption == NLEBrushOption.BrushTouchPan) {
            this.LIZIZ.LJI().LJJJJL(this.LJI.getUUID(), this.LJFF);
        } else {
            this.LIZ.LIZJ();
        }
    }

    @Override // X.InterfaceC1396320mKZ
    public final void LJIIIZ(float f, float f2, NLEBrushOption touchEventOption, float f3) {
        Intrinsics.checkNotNullParameter(touchEventOption, "touchEventOption");
        C1096410eWq c1096410eWq = C1096410eWq.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBrushManiferTouchEvent: x = ");
        sb.append(f);
        sb.append(", y = ");
        sb.append(f2);
        sb.append(", previewScale ");
        sb.append(f3);
        c1096410eWq.LIZ(StringBuilderCache.release(sb));
        if (f < -0.5f) {
            f = -0.5f;
        } else if (f > 0.5f) {
            f = 0.5f;
        }
        this.LJIIIZ = f;
        if (f2 < -0.5f) {
            f2 = -0.5f;
        } else if (f2 > 0.5f) {
            f2 = 0.5f;
        }
        this.LJIIJ = f2;
        if (touchEventOption != NLEBrushOption.BrushTouchDown && touchEventOption != NLEBrushOption.BrushTouchPan) {
            if (touchEventOption == NLEBrushOption.BrushTouchUp) {
                this.LIZIZ.LJI().LJJJJIZL(this.LJIIIZ, this.LJIIJ, -1.0d);
            }
        } else {
            double d = this.LJIIIIZZ * f3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setBrushManiferTouchEvent: finalScale ");
            sb2.append(d);
            c1096410eWq.LIZ(StringBuilderCache.release(sb2));
            this.LIZIZ.LJI().LJJJJIZL(this.LJIIIZ, this.LJIIJ, d);
        }
    }

    @Override // X.InterfaceC1396280mKV
    public final void LJIL(Integer num, Integer num2, int i, int i2, boolean z, String cachePath, String brushPath) {
        final int iIntValue;
        Intrinsics.checkNotNullParameter(cachePath, "cachePath");
        Intrinsics.checkNotNullParameter(brushPath, "brushPath");
        final int iIntValue2 = -1;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        if (num != null) {
            iIntValue2 = num.intValue();
        }
        Object obj = new Object(iIntValue, iIntValue2) { // from class: X.01M5
            public final int LIZ;
            public final int LIZIZ;
            public final int LIZJ = 2;
            public final String LIZLLL = "";

            public final boolean equals(Object obj2) {
                if (this == obj2) {
                    return true;
                }
                if (!(obj2 instanceof C01M5)) {
                    return false;
                }
                C01M5 c01m5 = (C01M5) obj2;
                c01m5.getClass();
                return Intrinsics.areEqual((Object) null, (Object) null) && this.LIZ == c01m5.LIZ && this.LIZIZ == c01m5.LIZIZ && this.LIZJ == c01m5.LIZJ && Intrinsics.areEqual(this.LIZLLL, c01m5.LIZLLL);
            }

            public final int hashCode() {
                return ((((((0 + this.LIZ) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode();
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BrushInitParam(background=");
                sb.append((Object) null);
                sb.append(", canvas_height=");
                sb.append(this.LIZ);
                sb.append(", canvas_width=");
                sb.append(this.LIZIZ);
                sb.append(", history_mode=");
                sb.append(this.LIZJ);
                sb.append(", sticker_path=");
                sb.append(this.LIZLLL);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                this.LIZ = iIntValue;
                this.LIZIZ = iIntValue2;
            }
        };
        this.LJIIJJI = z;
        List<Float> listLJJIIZ = LJJIIZ(i2);
        this.LJIIL = i2;
        Float fValueOf = Float.valueOf(1.0f);
        BrushParam brushParam = new BrushParam(1, listLJJIIZ, 1, i, 1, 0, CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf, Float.valueOf(0.75f)}), false, 0.0f, 0.0f);
        this.LJIILIIL = 0;
        if (this.LJIILJJIL) {
            this.LJIILLIIL = Integer.valueOf(this.LJFF.LJIILLIIL());
            return;
        }
        if (LJJI()) {
            this.LJIILJJIL = true;
            LJJIIJ(brushParam);
            this.LJIILLIIL = Integer.valueOf(this.LJFF.LJIILLIIL());
            if (C414570G7g.LIZ(brushPath) && !Intrinsics.areEqual(brushPath, this.LJFF.LJIILJJIL())) {
                LJJIIJZLJL(brushPath);
            }
            LJJIFFI(this.LJIIL);
            LJJII();
            return;
        }
        this.LJIILJJIL = true;
        new File(cachePath).mkdirs();
        NLEModel nLEModelLJIIIZ = this.LIZ.LJIIIZ();
        if (nLEModelLJIIIZ == null) {
            return;
        }
        NLETrackSlot nLETrackSlot = this.LJI;
        nLETrackSlot.LJJIJLIJ(0L);
        nLETrackSlot.LJJIII(-2L);
        nLETrackSlot.LJJJ(19999);
        NLESegmentBrushSticker nLESegmentBrushSticker = this.LJFF;
        nLESegmentBrushSticker.LJIIZILJ(cachePath);
        nLESegmentBrushSticker.LJIJ(GsonProtectorUtils.toJson(GsonUtil.getGson(), obj, C01M5.class));
        String str = this.LJIILL;
        if (str != null && str.length() != 0) {
            new File(this.LJIILL).mkdirs();
        }
        nLETrackSlot.LJLIIL(nLESegmentBrushSticker);
        NLETrack nLETrack = this.LJII;
        nLETrack.setExtra("brush_track_key", "brush_track_tag");
        nLETrack.LJJJJ(this.LJI);
        nLEModelLJIIIZ.LJJJI(nLETrack);
        this.LIZ.LIZJ();
        LJJIIJZLJL(brushPath);
        LJJIIJ(brushParam);
        LJJIIZI();
        this.LJIILLIIL = Integer.valueOf(this.LJFF.LJIILLIIL());
    }
}
