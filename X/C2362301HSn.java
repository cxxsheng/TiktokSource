package X;

import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.DataSource;
import java.util.Map;

/* renamed from: X.1HSn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2362301HSn implements DataSource {
    public IPlayUrlConstructor LIZ;
    public PlayEntity LIZIZ;

    @Override // com.ss.ttvideoengine.DataSource
    public final String apiForFetcher(Map<String, String> map, int i) {
        IPlayUrlConstructor iPlayUrlConstructor = this.LIZ;
        if (iPlayUrlConstructor != null) {
            return iPlayUrlConstructor.apiForFetcher(this.LIZIZ, map, i);
        }
        return null;
    }
}
