package X;

import com.ss.android.ugc.aweme.comment.CommentActionParams;
import com.ss.android.ugc.aweme.comment.merge.CommentListMergeManager;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Un5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786880Un5 {
    public static final C786880Un5 LIZ = new C786880Un5();
    public static final Map<String, List<String>> LIZIZ;
    public static final List<InterfaceC786940UnB> LIZJ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (InterfaceC786910Un8 interfaceC786910Un8 : CollectionsKt__CollectionsKt.mutableListOf(new C786920Un9(), new InterfaceC786910Un8() { // from class: X.0Un3
            @Override // X.InterfaceC786910Un8
            public final String LIZ() {
                return "ad";
            }

            @Override // X.InterfaceC786910Un8
            public final List<String> whiteList() {
                return CollectionsKt__CollectionsKt.mutableListOf("delete", "copy", "report");
            }
        }, new InterfaceC786910Un8() { // from class: X.0Un7
            @Override // X.InterfaceC786910Un8
            public final String LIZ() {
                return "hotspot";
            }

            @Override // X.InterfaceC786910Un8
            public final List<String> whiteList() {
                return CollectionsKt__CollectionsKt.mutableListOf("delete", "copy", "common", "share_in_app", "share_out_app");
            }
        }, new InterfaceC786910Un8() { // from class: X.0Un4
            @Override // X.InterfaceC786910Un8
            public final String LIZ() {
                return "luna";
            }

            @Override // X.InterfaceC786910Un8
            public final List<String> whiteList() {
                return CollectionsKt__CollectionsKt.mutableListOf("delete", "copy", "report", "search", "visual_search");
            }
        }, new InterfaceC786910Un8() { // from class: X.0Un6
            @Override // X.InterfaceC786910Un8
            public final String LIZ() {
                return "noaweme";
            }

            @Override // X.InterfaceC786910Un8
            public final List<String> whiteList() {
                return CollectionsKt__CollectionsKt.mutableListOf("delete", "copy", "report", "search", "visual_search", "common");
            }
        }, new InterfaceC786910Un8() { // from class: X.0Un2
            @Override // X.InterfaceC786910Un8
            public final String LIZ() {
                return "product";
            }

            @Override // X.InterfaceC786910Un8
            public final List<String> whiteList() {
                return CollectionsKt__CollectionsKt.mutableListOf("delete", "copy", "report");
            }
        })) {
            linkedHashMap.put(interfaceC786910Un8.LIZ(), interfaceC786910Un8.whiteList());
        }
        LIZIZ = linkedHashMap;
        LIZ.getClass();
        ArrayList arrayList = new ArrayList();
        if (CommentFeatureSettingsForCommentMerge.LIZ()) {
            arrayList.add(new InterfaceC786940UnB() { // from class: X.0UnD
                @Override // X.InterfaceC786940UnB
                public final void LIZIZ(CommentActionParams actionParams) {
                    Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                }

                @Override // X.InterfaceC786940UnB
                public final List<String> whiteList() {
                    return CollectionsKt__CollectionsKt.mutableListOf("report");
                }

                @Override // X.InterfaceC786940UnB
                public final boolean LIZ(CommentActionParams actionParams) {
                    Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                    Lazy lazy = CommentListMergeManager.LIZ;
                    return CommentListMergeManager.LIZLLL(actionParams.LJIIIIZZ);
                }
            });
            arrayList.add(new InterfaceC786940UnB() { // from class: X.0UnC
                @Override // X.InterfaceC786940UnB
                public final void LIZIZ(CommentActionParams actionParams) {
                    Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                }

                @Override // X.InterfaceC786940UnB
                public final List<String> whiteList() {
                    return CollectionsKt__CollectionsKt.mutableListOf("report", "copy", "delete");
                }

                @Override // X.InterfaceC786940UnB
                public final boolean LIZ(CommentActionParams actionParams) {
                    Intrinsics.checkNotNullParameter(actionParams, "actionParams");
                    Lazy lazy = CommentListMergeManager.LIZ;
                    return CommentListMergeManager.LJFF(actionParams.LJIIIIZZ);
                }
            });
        }
        LIZJ = arrayList;
    }
}
