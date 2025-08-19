package X;

import android.content.Context;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.emoji.EmojiStrategyV2;
import com.ss.android.ugc.aweme.comment.model.Comment;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dTY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055930dTY {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final InterfaceC1060950dbe LIZ() {
        if (C1055920dTX.LIZ().isEmpty()) {
            return EmojiStrategyV2.LIZ;
        }
        return new InterfaceC1060950dbe() { // from class: X.0dcD
            public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"[赞]", "[玫瑰]", "[捂脸]", "[666]", "[鼓掌]", "[呲牙]", "[微笑]", "[耶]"});

            @Override // X.InterfaceC1060950dbe
            public final void LIZIZ(Context context, Comment comment) {
            }

            @Override // X.InterfaceC1060950dbe
            public final void LIZJ() {
            }

            @Override // X.InterfaceC1060950dbe
            public final C1061310dcE LIZ(String str) {
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C1055920dTX.LIZ());
                int size = mutableList.size();
                if (1 <= size && size <= 8) {
                    for (String str2 : LIZIZ) {
                        if (!mutableList.contains(str2)) {
                            mutableList.add(str2);
                            if (mutableList.size() >= 8) {
                                break;
                            }
                        }
                    }
                }
                return new C1061310dcE(mutableList, false);
            }
        };
    }
}
