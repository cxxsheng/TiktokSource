package X;

import com.ss.android.ugc.closefriends.recorder.extractor.MomentExtractFramesModel;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;

/* renamed from: X.03AS, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03AS {
    public static final ConcurrentHashMap<String, Pair<MomentExtractFramesModel, Boolean>> LIZ = new ConcurrentHashMap<>();

    public static void LIZ() {
        Iterator<Map.Entry<String, Pair<MomentExtractFramesModel, Boolean>>> it = LIZ.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<String, Pair<MomentExtractFramesModel, Boolean>> next = it.next();
            if (!next.getValue().getSecond().booleanValue()) {
                next.getValue().getFirst().removeFileAndResetData();
                it.remove();
            }
        }
    }
}
