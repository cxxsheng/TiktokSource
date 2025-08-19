package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dEJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046480dEJ {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0dEK, X.0dEL, java.lang.Object] */
    public static void LIZ(final Comment comment, final Map map) {
        ?? r4 = new AbstractC1046500dEL(comment, map) { // from class: X.0dEK
            public final boolean LIZIZ() {
                List<TextExtraStruct> textExtra = this.LIZ.getTextExtra();
                boolean z = false;
                if (textExtra != null && textExtra.size() == 0) {
                    z = true;
                }
                return !z;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1046500dEL
            public final void LIZ(Comment targetComment) {
                Intrinsics.checkNotNullParameter(targetComment, "targetComment");
                List<TextExtraStruct> textExtra = this.LIZ.getTextExtra();
                if (textExtra != null) {
                    for (Object obj : textExtra) {
                        List<TextExtraStruct> textExtra2 = targetComment.getTextExtra();
                        if (textExtra2 != 0) {
                            textExtra2.add(obj);
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(comment, map);
                Intrinsics.checkNotNullParameter(comment, "comment");
            }
        };
        if (r4.LIZIZ()) {
            Map<String, List<AbstractC1046500dEL>> map2 = r4.LIZIZ;
            if (map2 != null && map2.get(r4.LIZ.getCid()) != null) {
                List list = r4.LIZIZ.get(r4.LIZ.getCid());
                if (list != null) {
                    list.add(r4);
                    return;
                }
                return;
            }
            Map<String, List<AbstractC1046500dEL>> map3 = r4.LIZIZ;
            if (map3 == null) {
                return;
            }
            map3.put(r4.LIZ.getCid(), CollectionsKt__CollectionsKt.mutableListOf(r4));
        }
    }
}
