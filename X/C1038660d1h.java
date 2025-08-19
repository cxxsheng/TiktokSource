package X;

import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d1h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1038660d1h {
    public final ArrayList<InterfaceC1038690d1k> LIZ;
    public final Map<InterfaceC1038690d1k, InterfaceC1038700d1l> LIZIZ;

    public C1038660d1h() {
        ArrayList<InterfaceC1038690d1k> arrayList = new ArrayList<>();
        arrayList.add(new InterfaceC1038690d1k() { // from class: X.0d1i
            public final String LIZ = "related_video_comment";

            @Override // X.InterfaceC1038690d1k
            public final String getTagName() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1038690d1k
            public final C1048620dHl LIZ(C1038720d1n param) {
                Intrinsics.checkNotNullParameter(param, "param");
                return new C1048620dHl();
            }

            @Override // X.InterfaceC1038690d1k
            public final boolean LIZIZ(VideoCommentPageParam videoCommentPageParam) {
                return Intrinsics.areEqual(videoCommentPageParam.getEventType(), "related_video_page");
            }
        });
        this.LIZ = arrayList;
        this.LIZIZ = new LinkedHashMap();
    }
}
