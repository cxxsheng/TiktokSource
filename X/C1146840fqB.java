package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146840fqB {
    public static final void LJ(NLETrack nLETrack) {
        Intrinsics.checkNotNullParameter(nLETrack, "<this>");
        nLETrack.setExtra("__DEFAULT__", "__DEFAULT__");
    }

    public static final String LIZJ(Throwable th) {
        String string;
        Intrinsics.checkNotNullParameter(th, "<this>");
        StringWriter stringWriter = new StringWriter();
        try {
            th.printStackTrace(new PrintWriter(stringWriter));
            string = stringWriter.toString();
            Intrinsics.checkNotNullExpressionValue(string, "{\n        printStackTrac…      sw.toString()\n    }");
        } finally {
            try {
                return string;
            } finally {
            }
        }
        return string;
    }

    public static final <T> long LIZLLL(T t2) throws NoSuchFieldException, SecurityException {
        Intrinsics.checkNotNullParameter(t2, "<this>");
        try {
            Field declaredField = t2.getClass().getDeclaredField("swigCPtr");
            declaredField.setAccessible(true);
            return declaredField.getLong(t2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.nleeditor.NLEExtKt", "getSwigCPtr", "java/lang/Exception", ProfileManager.VERSION);
            return 0L;
        }
    }

    public static final NLETrackSlot LIZ(NLEModel workingModel, String uuid) {
        Intrinsics.checkNotNullParameter(workingModel, "workingModel");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ArrayList<NLETrack> arrayListLJJLIIIJL = workingModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "workingModel.tracks");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it.next().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "track.slots");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next = it2.next();
                if (Intrinsics.areEqual(next.getUUID(), uuid)) {
                    return next;
                }
            }
        }
        return null;
    }

    public static final Pair<NLETrack, NLETrackSlot> LIZIZ(NLEModel workingModel, String uuid) {
        Intrinsics.checkNotNullParameter(workingModel, "workingModel");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        ArrayList<NLETrack> arrayListLJJLIIIJL = workingModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "workingModel.tracks");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "track.slots");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next2 = it2.next();
                if (Intrinsics.areEqual(next2.getUUID(), uuid)) {
                    return new Pair<>(next, next2);
                }
            }
        }
        return null;
    }
}
