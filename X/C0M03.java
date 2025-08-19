package X;

import com.bytedance.ies.ezlist.paging.EzPagingConfig;
import com.bytedance.ies.ezlist.paging.EzPagingResult;
import com.bytedance.ies.ezlist.paging.EzPagingSource;
import com.bytedance.ies.ezlist.paging.IEzPagingConfig;
import com.bytedance.ies.ezviewmodel.list.EzListViewModel;
import com.bytedance.ies.ugc.aweme.classroom.lesson.viewholder.note.NoteImageViewItem;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;

/* renamed from: X.0M03, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M03 extends EzListViewModel<String, NoteImageViewItem> {
    @Override // com.bytedance.ies.ezviewmodel.list.EzListViewModel
    public final IEzPagingConfig<String, NoteImageViewItem> providePagingConfig() {
        return new EzPagingConfig(0, 0, new EzPagingSource<String, NoteImageViewItem>() { // from class: X.0M02
            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
            public final Object getKey() {
                return EzPagingSource.DefaultImpls.getKey(this);
            }

            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
            public final Object loadLatest(C0XH1<String> c0xh1, Continuation<? super EzPagingResult<String, NoteImageViewItem>> continuation) {
                return EzPagingResult.Companion.success(null, null, CollectionsKt__CollectionsKt.emptyList());
            }

            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
            public final Object loadMore(C0XH1<String> c0xh1, Continuation<? super EzPagingResult<String, NoteImageViewItem>> continuation) {
                return EzPagingResult.Companion.success(null, null, CollectionsKt__CollectionsKt.emptyList());
            }

            @Override // com.bytedance.ies.ezlist.paging.EzPagingSource
            public final Object refresh(C0XH1<String> c0xh1, Continuation<? super EzPagingResult<String, NoteImageViewItem>> continuation) {
                return EzPagingResult.Companion.success(null, null, CollectionsKt__CollectionsKt.emptyList());
            }
        });
    }

    public C0M03() {
        super(new C374370EfI(CollectionsKt__CollectionsKt.emptyList(), new C847670X7a(), false, false, false, false, false));
    }
}
