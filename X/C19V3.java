package X;

import com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19V3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19V3 {
    public static ChapterListFragment LIZ(Aweme aweme, C21590619Uv chapterListParams, List chapterBeanList, InterfaceC21590319Us interfaceC21590319Us, Function1 function1) {
        Intrinsics.checkNotNullParameter(chapterListParams, "chapterListParams");
        Intrinsics.checkNotNullParameter(chapterBeanList, "chapterBeanList");
        ChapterListFragment chapterListFragment = new ChapterListFragment();
        chapterListFragment.f = aweme;
        chapterListFragment.g = chapterListParams;
        chapterListFragment.d = chapterBeanList;
        chapterListFragment.o = interfaceC21590319Us;
        chapterListFragment.p = function1;
        return chapterListFragment;
    }
}
