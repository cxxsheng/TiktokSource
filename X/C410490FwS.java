package X;

import Y.AConsumerS97S0100000_9;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionListResponse;
import com.ss.android.ugc.aweme.interaction.mention.list.api.MentionListApi;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FwS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410490FwS extends AbstractC1023460cdB<Aweme, MentionListResponse> {
    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        MentionListResponse mentionListResponse = (MentionListResponse) this.mData;
        if (mentionListResponse == null || mentionListResponse.getHasMore() != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        List<C407620Frp> arrayList;
        Aweme awemeLIZ;
        ArrayList arrayList2 = new ArrayList();
        MentionListResponse mentionListResponse = (MentionListResponse) this.mData;
        if (mentionListResponse == null || (arrayList = mentionListResponse.LJJLIIIJLJLI()) == null) {
            arrayList = new ArrayList<>();
        }
        for (C407620Frp c407620Frp : arrayList) {
            if (c407620Frp != null) {
                awemeLIZ = c407620Frp.LIZ();
            } else {
                awemeLIZ = null;
            }
            arrayList2.add(awemeLIZ);
        }
        return arrayList2;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIJJI(((MentionListResponse) this.mData).getCursor());
    }

    public final void LJIIJJI(long j) {
        MentionListApi.LIZ(j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 216), 33), new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 217), 33));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [T, com.ss.android.ugc.aweme.interaction.mention.feed.bean.MentionListResponse] */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        List<C407620Frp> listLJJLIIIJLJLI;
        int hasMore;
        ?? r4 = (MentionListResponse) obj;
        int i = this.mListQueryType;
        if (i != 1) {
            if (i == 4) {
                T t2 = this.mData;
                if (t2 == 0) {
                    this.mData = r4;
                } else {
                    List<C407620Frp> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C0G0D.LIZ(((MentionListResponse) t2).LJJLIIIJLJLI()));
                    if (r4 != 0) {
                        listLJJLIIIJLJLI = r4.LJJLIIIJLJLI();
                    } else {
                        listLJJLIIIJLJLI = null;
                    }
                    if (mutableList.addAll(C0G0D.LIZ(listLJJLIIIJLJLI))) {
                        ((MentionListResponse) this.mData).LJJLIIIJLLLLLLLZ(mutableList);
                        MentionListResponse mentionListResponse = (MentionListResponse) this.mData;
                        if (r4 != 0) {
                            hasMore = r4.getHasMore();
                        } else {
                            hasMore = 0;
                        }
                        mentionListResponse.setHasMore(hasMore);
                    }
                }
            }
        } else {
            this.mData = r4;
        }
        if (r4 != 0) {
            ((MentionListResponse) this.mData).setCursor(r4.getCursor());
        }
    }
}
