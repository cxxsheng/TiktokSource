package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SeA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730390SeA {
    public static final int LIZIZ(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        String extra = nLETrackSlot.getExtra("text_align");
        if (extra != null) {
            try {
                objCreateFailure = Integer.valueOf(Integer.parseInt(extra));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.tex34.NLEExtKt", "getTextAlign", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                return num.intValue();
            }
            return 2;
        }
        return 2;
    }

    public static final int LIZJ(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        String extra = nLETrackSlot.getExtra("text_color");
        if (extra != null) {
            try {
                objCreateFailure = Integer.valueOf(Integer.parseInt(extra));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.tex34.NLEExtKt", "gtecol", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                return num.intValue();
            }
            return -1;
        }
        return -1;
    }

    public static final int LJFF(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        String extra = nLETrackSlot.getExtra("text_size");
        if (extra != null) {
            try {
                objCreateFailure = Integer.valueOf(Integer.parseInt(extra));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.tex34.NLEExtKt", "getTextSize", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                return num.intValue();
            }
            return 24;
        }
        return 24;
    }

    public static final List<NLETrack> LJI(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.STICKER && nLETrack.LJJLIIIJJIZ() == NLEResType.TEXT_STICKER) {
                arrayList.add(next);
            }
        }
        return arrayList;
    }

    public static final int LJ(NLETrackSlot nLETrackSlot) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        String extra = nLETrackSlot.getExtra("text_fill_mode");
        if (extra != null) {
            try {
                objCreateFailure = Integer.valueOf(Integer.parseInt(extra));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.tex34.NLEExtKt", "getTextFillModeFlag", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            Integer num = (Integer) objCreateFailure;
            if (num != null) {
                return num.intValue();
            }
        }
        return TextStickerEditText.FillMode.MODE_TEXT_COLOR.getFlag();
    }

    public static final List<String> LIZLLL(NLEModel nLEModel) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList3 = new ArrayList();
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            NLETrack nLETrack = next;
            Intrinsics.checkNotNull(nLETrack);
            if (C722920SHf.LJIILJJIL(nLETrack) == NLETrackType.STICKER && nLETrack.LJJLIIIJJIZ() == NLEResType.TEXT_STICKER) {
                arrayList3.add(next);
            }
        }
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            NLETrack nLETrack2 = (NLETrack) it2.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack2.LJJLIIIJLLLLLLLZ();
            if (arrayListLJJLIIIJLLLLLLLZ != null && !arrayListLJJLIIIJLLLLLLLZ.isEmpty()) {
                arrayList2.addAll(nLETrack2.LJJLIIIJLLLLLLLZ());
            }
        }
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            NLENode nLENode = (NLENode) it3.next();
            Intrinsics.checkNotNullParameter(nLENode, "<this>");
            String extra = nLENode.getExtra("text_content");
            if (extra == null) {
                extra = "";
            }
            if (!StringsKt__StringsKt.isBlank(extra)) {
                arrayList.add(extra);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Triple<com.bytedance.ies.nle.editor_jni.NLETrack, com.bytedance.ies.nle.editor_jni.NLETrackSlot, java.lang.Integer> LIZ(com.bytedance.ies.nle.editor_jni.NLEModel r17, X.C730400SeB r18, int r19) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C730390SeA.LIZ(com.bytedance.ies.nle.editor_jni.NLEModel, X.0SeB, int):kotlin.Triple");
    }
}
