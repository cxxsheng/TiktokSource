package X;

import X.C2383161IAt;
import Y.ACallableS438S0100000_52;
import bolts.Task;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2383161IAt<T extends C2383161IAt<T>> {
    public final String LIZ;
    public final Map<String, String> LIZIZ;

    public void LIZIZ() {
        this.LIZIZ.put("page_name", "reality_page");
    }

    public final void LJ() {
        Task.callInBackground(new ACallableS438S0100000_52(this, 6));
    }

    public final void LIZJ(String str) {
        LIZ("enter_from_second", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide.VisualSearchImageGuideEvent");
    }

    public final void LIZLLL(String str) {
        LIZ("pic_guide_id", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide.VisualSearchImageGuideEvent");
    }

    public final void LJI(String str) {
        LIZ("words_content", str);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide.VisualSearchImageGuideEvent");
    }

    public C2383161IAt(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = eventName;
        this.LIZIZ = new LinkedHashMap();
    }

    public final void LJFF(Long l) {
        String string;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        LIZ("time_diff", string);
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide.VisualSearchImageGuideEvent");
    }

    public final void LIZ(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (StringExtKt.isNotNullOrEmpty(str)) {
            Map<String, String> map = this.LIZIZ;
            Intrinsics.checkNotNull(str);
            map.put(key, str);
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.shortvideo.scan.scanguide.albumguide.VisualSearchImageGuideEvent");
    }
}
