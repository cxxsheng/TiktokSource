package X;

import android.text.TextUtils;
import android.util.SparseArray;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0INf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469680INf {
    public VideoModel LIZ;
    public SparseArray<VideoInfo> LIZIZ = new SparseArray<>();
    public List<VideoInfo> LIZJ = new ArrayList();
    public int LIZLLL;

    public static Resolution LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return Resolution.Standard;
        }
        for (Map.Entry entry : ((ConcurrentHashMap) C469690INg.LIZ).entrySet()) {
            if (entry != null && str.equals(entry.getValue())) {
                return (Resolution) entry.getKey();
            }
        }
        return Resolution.Standard;
    }
}
