package X;

import com.bytedance.ies.cutsameconsumer.templatemodel.TemplateModel;
import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.ss.android.ugc.cut_ui.MediaItem;
import com.ss.android.ugc.cut_ui.TextItem;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0lqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377930lqu {
    public final Map<String, String> LIZ = new LinkedHashMap();
    public final Map<Long, TemplateModel> LIZIZ = new LinkedHashMap();
    public final Map<Long, NLETemplateModel> LIZJ = new LinkedHashMap();
    public final Map<Long, Pair<ArrayList<MediaItem>, ArrayList<TextItem>>> LIZLLL = new LinkedHashMap();

    public final <T> T LIZ(long j) {
        if (this.LIZIZ.containsKey(Long.valueOf(j))) {
            T t2 = (T) ((LinkedHashMap) this.LIZIZ).get(Long.valueOf(j));
            if (t2 == null) {
                return null;
            }
            return t2;
        }
        if (this.LIZJ.containsKey(Long.valueOf(j))) {
            T t3 = (T) ((LinkedHashMap) this.LIZJ).get(Long.valueOf(j));
            if (t3 != null) {
                return t3;
            }
        }
        return null;
    }

    public final void LIZIZ(long j, Object obj) {
        if (obj instanceof TemplateModel) {
            this.LIZIZ.put(Long.valueOf(j), obj);
        } else {
            if (!(obj instanceof NLETemplateModel)) {
                return;
            }
            this.LIZJ.put(Long.valueOf(j), obj);
        }
    }
}
