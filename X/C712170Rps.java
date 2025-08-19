package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712170Rps {
    public static final int LIZ(NLEModel nLEModel, NLETrackType trackType) {
        int iMax;
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        Intrinsics.checkNotNullParameter(trackType, "trackType");
        switch (C712180Rpt.LIZ[trackType.ordinal()]) {
            case 3:
                iMax = 1000;
                break;
            case 4:
                iMax = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                break;
            case 5:
                iMax = 3000;
                break;
            case 6:
                iMax = ReportExperiment.REPORT_RANDOM_MAX;
                break;
            case 7:
                iMax = 5000;
                break;
            case 8:
                iMax = 7000;
                break;
            default:
                iMax = 0;
                break;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        if (arrayListLJJLIIIJL != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                NLETrack nLETrack = next;
                if (nLETrack.LJJLJ() == trackType || nLETrack.LJJJZ() == trackType) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = ((NLETrack) it2.next()).LJJLIIIJLLLLLLLZ();
                if (arrayListLJJLIIIJLLLLLLLZ != null) {
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                    while (it3.hasNext()) {
                        iMax = Math.max(iMax, it3.next().LIZJ());
                    }
                }
            }
        }
        return iMax + 1;
    }
}
