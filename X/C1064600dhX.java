package X;

import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dhX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1064600dhX {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(CommentActionParams commentActionParams) {
        InterfaceC1051350dMA commentTrackNode;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        VideoCommentPageParam videoCommentPageParam = commentActionParams.LJIIL;
        if (videoCommentPageParam != null) {
            commentTrackNode = videoCommentPageParam.getCommentTrackNode();
        } else {
            commentTrackNode = null;
        }
        SupportedCmtTrackChainEvents event = SupportedCmtTrackChainEvents.SHARE_COMMENT;
        Intrinsics.checkNotNullParameter(event, "event");
        if (commentTrackNode != null) {
            C03B7 c03b7 = new C03B7();
            C1051340dM9.LIZ(commentTrackNode, c03b7, event.getEventName());
            for (Map.Entry entry : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7, CollectionsKt__CollectionsKt.emptyList())).entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Integer) {
                    linkedHashMap.put(key, value);
                } else if (value instanceof Long) {
                    linkedHashMap.put(key, value);
                } else if (value instanceof Double) {
                    linkedHashMap.put(key, value);
                } else if (value instanceof String) {
                    linkedHashMap.put(key, value);
                } else if (value != null) {
                    linkedHashMap.put(key, value);
                }
            }
        }
        List trackContexts = CollectionsKt__CollectionsJVMKt.listOf(new C1054760dRf(commentActionParams.LJIIIIZZ, commentActionParams.LJI));
        Intrinsics.checkNotNullParameter(trackContexts, "trackContexts");
        C03B7 c03b7LIZ = C03BC.LIZ("share_comment", null, trackContexts);
        if (c03b7LIZ != null) {
            for (Map.Entry entry2 : ((LinkedHashMap) C1067440dm7.LIZJ(c03b7LIZ, new ArrayList())).entrySet()) {
                String str = (String) entry2.getKey();
                Object value2 = entry2.getValue();
                if (linkedHashMap.containsKey(str) && !C11IU.LIZ("share_comment", str)) {
                    C1053220dPB.LJI("share_comment", str);
                } else {
                    linkedHashMap.put(str, String.valueOf(value2));
                }
            }
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C1064890di0 r6, com.ss.android.ugc.aweme.comment.CommentActionParams r7) {
        /*
            com.ss.android.ugc.aweme.comment.model.Comment r5 = r7.LJIIIIZZ
            if (r5 == 0) goto L26
            com.ss.android.ugc.aweme.comment.root.CommentRoot<?> r4 = r7.LJI
            java.lang.String r3 = r7.LJIIIZ
            com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam r2 = r7.LJIIL
            if (r4 == 0) goto L29
            boolean r1 = X.C1052020dNF.LJIIZILJ(r4)
            r0 = 1
            if (r1 != r0) goto L29
        L13:
            java.lang.String r1 = X.C1064410dhE.LIZJ(r2, r0, r5)
            java.util.Map r0 = LIZIZ(r7)
            com.ss.android.ugc.aweme.comment.CommentSharePackage r1 = X.C1064430dhG.LIZ(r5, r4, r3, r1, r0)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r7.LIZIZ = r1
        L26:
            r6.l = r7
            return
        L29:
            r0 = 0
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1064600dhX.LIZJ(X.0di0, com.ss.android.ugc.aweme.comment.CommentActionParams):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca A[LOOP:1: B:26:0x00c4->B:28:0x00ca, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00d5  */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.ss.android.ugc.aweme.im.share.aweme.only.comment.ImCommentComponentProvider$createHorizontalModel$imModel$1] */
    /* JADX WARN: Type inference failed for: r2v6, types: [X.0dhg, X.0di0, X.0dok] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1064690dhg LIZ(final com.ss.android.ugc.aweme.comment.CommentActionParams r15, X.InterfaceC1050680dL5 r16) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1064600dhX.LIZ(com.ss.android.ugc.aweme.comment.CommentActionParams, X.0dL5):X.0dhg");
    }
}
