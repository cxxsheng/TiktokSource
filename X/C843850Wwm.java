package X;

import com.bytedance.classroom.hostapi.platform.IHostAppLog;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostAppLog;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0Wwm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843850Wwm {
    public static final String LIZJ(NotePageType notePageType) {
        Intrinsics.checkNotNullParameter(notePageType, "<this>");
        int i = C843720WwZ.LIZIZ[notePageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "note_list";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "my_note_detail";
            }
            return "other_note_detail";
        }
        return "note_edit";
    }

    public static final void LIZ(String eventName, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IBaseHostAppLog iBaseHostAppLog = (IBaseHostAppLog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostAppLog.class));
        if (iBaseHostAppLog != null) {
            iBaseHostAppLog.onEventV3(eventName, map);
        }
    }

    public static final void LIZIZ(String eventName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        IBaseHostAppLog iBaseHostAppLog = (IBaseHostAppLog) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostAppLog.class));
        if (iBaseHostAppLog != null) {
            iBaseHostAppLog.onEventV3(eventName, jSONObject);
        }
    }
}
