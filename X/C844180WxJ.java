package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.classroom.bean.AwemeLessonNoteInfo;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844180WxJ extends ViewModel {
    public final Map<String, Integer> a = new LinkedHashMap();
    public final Map<String, Integer> b = new LinkedHashMap();

    public final boolean al1(LessonState lessonState) {
        if (lessonState != null && Zk1(lessonState) >= 50) {
            return true;
        }
        return false;
    }

    public final int Yk1(LessonState lessonState) {
        int numAllNotes;
        Intrinsics.checkNotNullParameter(lessonState, "lessonState");
        Map<String, Integer> map = this.b;
        String uniqueId = lessonState.getUniqueId();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object objValueOf = linkedHashMap.get(uniqueId);
        if (objValueOf == null) {
            AwemeLessonNoteInfo noteInfo = lessonState.getNoteInfo();
            if (noteInfo != null) {
                numAllNotes = noteInfo.getNumAllNotes();
            } else {
                numAllNotes = 0;
            }
            objValueOf = Integer.valueOf(numAllNotes);
            linkedHashMap.put(uniqueId, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    public final int Zk1(LessonState lessonState) {
        int numMyNotes;
        Intrinsics.checkNotNullParameter(lessonState, "lessonState");
        Map<String, Integer> map = this.a;
        String uniqueId = lessonState.getUniqueId();
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Object objValueOf = linkedHashMap.get(uniqueId);
        if (objValueOf == null) {
            AwemeLessonNoteInfo noteInfo = lessonState.getNoteInfo();
            if (noteInfo != null) {
                numMyNotes = noteInfo.getNumMyNotes();
            } else {
                numMyNotes = 0;
            }
            objValueOf = Integer.valueOf(numMyNotes);
            linkedHashMap.put(uniqueId, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }
}
