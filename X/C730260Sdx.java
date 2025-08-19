package X;

import Y.AComparatorS70S0000000_17;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NLEVideoFrameModel;
import com.ss.ugc.android.editor.preview.PreviewPanelViewModel;
import com.ss.ugc.android.editor.preview.RefreshLevel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sdx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730260Sdx extends C1IQG {
    public boolean LJIILL;
    public Pair<Float, Float> LJIILLIIL;
    public RectF LJIIZILJ;
    public Pair<Float, Float> LJIJ;
    public boolean LJIJI;
    public Function1<? super Boolean, Unit> LJIJJ;
    public boolean LJIJJLI;
    public Function0<Unit> LJIL;
    public Function1<? super Boolean, Unit> LJJ;
    public Function0<Unit> LJJI;
    public Function1<? super Float, Unit> LJJIFFI;
    public boolean LJJII;

    public C730260Sdx() {
        super(new C1IQI(0, RefreshLevel.PREVIEW_PANEL_INTERNAL, 10224));
        Float fValueOf = Float.valueOf(0.0f);
        this.LJIILLIIL = new Pair<>(fValueOf, fValueOf);
        this.LJIJ = new Pair<>(fValueOf, fValueOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01e4  */
    @Override // X.C1IQG, X.InterfaceC730350Se6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 693
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C730260Sdx.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public final Triple<NLETrack, NLETrackSlot, Integer> LJIIJ(float f, float f2) {
        NLEModel value;
        NLEModel value2;
        C730210Sds c730210SdsDl1;
        NLEVideoFrameModel nLEVideoFrameModelLJJJJLL;
        PreviewPanelViewModel previewPanelViewModel = this.LJIIJ;
        if (previewPanelViewModel != null && (value = previewPanelViewModel.a.getValue()) != null && (value2 = previewPanelViewModel.a.getValue()) != null) {
            Float fValueOf = Float.valueOf(value2.LJJJJLI());
            if (fValueOf.floatValue() != 0.0f) {
                fValueOf.floatValue();
                ArrayList<NLETrack> arrayListLJJLIIIJL = value.LJJLIIIJL();
                NLEModel value3 = previewPanelViewModel.a.getValue();
                if (value3 != null && (nLEVideoFrameModelLJJJJLL = value3.LJJJJLL()) != null && nLEVideoFrameModelLJJJJLL.getEnable()) {
                    arrayListLJJLIIIJL = value.LJJJJLL().LJJJJ();
                }
                HashMap map = new HashMap();
                Intrinsics.checkNotNull(arrayListLJJLIIIJL);
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    if (next.LJJLJ() == NLETrackType.STICKER) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                        ArrayList arrayList = new ArrayList();
                        Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                        while (it2.hasNext()) {
                            NLETrackSlot next2 = it2.next();
                            NLETrackSlot nLETrackSlot = next2;
                            Intrinsics.checkNotNull(nLETrackSlot);
                            if (C721520SBv.LJIJ(nLETrackSlot)) {
                                arrayList.add(next2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            map.put(next, arrayList);
                        }
                    }
                }
                Set setKeySet = map.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                for (Object obj : CollectionsKt___CollectionsKt.sortedWith(setKeySet, new AComparatorS70S0000000_17(1))) {
                    List<NLETrackSlot> list = (List) map.get(obj);
                    if (list != null) {
                        for (NLETrackSlot nLETrackSlot2 : list) {
                            InterfaceC730200Sdr interfaceC730200Sdr = this.LJIIIZ;
                            if (interfaceC730200Sdr != null && (c730210SdsDl1 = previewPanelViewModel.dl1(interfaceC730200Sdr, this.LJIIIIZZ, nLETrackSlot2)) != null && LJIILIIL(c730210SdsDl1, f, f2, nLETrackSlot2)) {
                                return new Triple<>(obj, nLETrackSlot2, 0);
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @Override // X.C1IQG, X.InterfaceC730350Se6
    public final boolean LJIJJ(NLETrack track, NLETrackSlot slot, int i) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.LJJII = true;
        if (!this.LJIJJLI) {
            this.LJIJJLI = true;
            Function0<Unit> function0 = this.LJIL;
            if (function0 != null) {
                function0.invoke();
            }
        }
        super.LJIJJ(track, slot, i);
        return true;
    }

    @Override // X.C1IQG, X.InterfaceC730350Se6
    public final boolean LJIIL(NLETrack track, NLETrackSlot slot, float f) {
        Intrinsics.checkNotNullParameter(track, "track");
        Intrinsics.checkNotNullParameter(slot, "slot");
        this.LJJII = true;
        if (!this.LJIJJLI) {
            this.LJIJJLI = true;
            Function0<Unit> function0 = this.LJIL;
            if (function0 != null) {
                function0.invoke();
            }
        }
        float fLJIIJ = slot.LJIIJ() * f;
        if (fLJIIJ < 0.4f) {
            super.LJIIL(track, slot, 0.4f / slot.LJIIJ());
            return true;
        }
        if (fLJIIJ > 11.0f) {
            super.LJIIL(track, slot, 11.0f / slot.LJIIJ());
            return true;
        }
        super.LJIIL(track, slot, f);
        return true;
    }

    public static boolean LJIILIIL(C730210Sds c730210Sds, float f, float f2, NLETrackSlot nLETrackSlot) {
        if (nLETrackSlot == null) {
            return false;
        }
        float f3 = f - c730210Sds.LIZJ;
        float f4 = f2 - c730210Sds.LIZLLL;
        Matrix matrix = new Matrix();
        matrix.setRotate(-c730210Sds.LJ);
        float[] fArr = {f3, f4};
        matrix.mapPoints(fArr);
        float f5 = fArr[0];
        float f6 = fArr[1];
        float f7 = c730210Sds.LIZ / 2.0f;
        float f8 = c730210Sds.LIZIZ / 2.0f;
        if ((-f7) > f5 || f5 > f7 || (-f8) > f6 || f6 > f8) {
            return false;
        }
        return true;
    }
}
