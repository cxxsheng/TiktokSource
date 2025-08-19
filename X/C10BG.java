package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_impl.channel.common.config.PadChannelCardDataType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.api.PadCardChannelApi;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.bean.card.DataTypeMapToCardData;
import com.ss.android.ugc.aweme.pad_impl.channel.common.data.response.ChannelPageResponse;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10BG, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10BG extends AbstractC1023460cdB<Aweme, C10BJ> {
    public final List<Aweme> a;
    public final String b;
    public final String c;
    public final PadCardChannelApi d;
    public boolean e;
    public int f;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return this.a;
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.e;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        PadCardChannelApi padCardChannelApi = this.d;
        String str = this.b;
        padCardChannelApi.refreshData(str, 1, this.f, AnonymousClass1090.LIZ(str), this.c).continueWith(new C888750Yn0(this.mHandler, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0G80
    public final void handleData(Object obj) {
        boolean hasMore;
        ChannelPageResponse channelPageResponseLIZ;
        ChannelPageResponse channelPageResponseLIZ2;
        ArrayList<C19244910Aq> sectionList;
        C19244910Aq c19244910Aq;
        ArrayList<C19244810Ap> arrayListLIZJ;
        ChannelPageResponse channelPageResponseLIZ3;
        super.handleData(obj);
        C10BJ c10bj = (C10BJ) this.mData;
        int offset = 0;
        if (c10bj != null && (channelPageResponseLIZ2 = c10bj.LIZ()) != null && (sectionList = channelPageResponseLIZ2.getSectionList()) != null && (c19244910Aq = sectionList.get(0)) != null && (arrayListLIZJ = c19244910Aq.LIZJ()) != null) {
            int size = arrayListLIZJ.size();
            for (int i = 0; i < size; i++) {
                if (arrayListLIZJ.get(i).LJII() == PadChannelCardDataType.AWEME.getValue()) {
                    List<C10CJ> list = C10CH.LIZ;
                    C10BJ c10bj2 = (C10BJ) this.mData;
                    String pageKey = null;
                    if (c10bj2 != null && (channelPageResponseLIZ3 = c10bj2.LIZ()) != null) {
                        pageKey = channelPageResponseLIZ3.getPageKey();
                    }
                    if (C10CH.LIZ(pageKey)) {
                        Object objLIZJ = arrayListLIZJ.get(i).LIZJ();
                        if ((objLIZJ instanceof Aweme) && objLIZJ != null) {
                            this.a.add(objLIZJ);
                        }
                    }
                }
            }
        }
        ChannelPageResponse channelPageResponseLIZ4 = ((C10BJ) this.mData).LIZ();
        if (channelPageResponseLIZ4 != null) {
            offset = channelPageResponseLIZ4.getOffset();
        }
        this.f = offset;
        C10BJ c10bj3 = (C10BJ) this.mData;
        if (c10bj3 != null && (channelPageResponseLIZ = c10bj3.LIZ()) != null) {
            hasMore = channelPageResponseLIZ.getHasMore();
        } else {
            hasMore = true;
        }
        this.e = hasMore;
    }

    public C10BG(List<Aweme> awemeList, String pageKey, String sectionId, int i) {
        Intrinsics.checkNotNullParameter(awemeList, "awemeList");
        Intrinsics.checkNotNullParameter(pageKey, "pageKey");
        Intrinsics.checkNotNullParameter(sectionId, "sectionId");
        this.a = awemeList;
        this.b = pageKey;
        this.c = sectionId;
        Lazy lazy = DataTypeMapToCardData.LIZ;
        this.d = (PadCardChannelApi) DataTypeMapToCardData.LIZ(PadCardChannelApi.class);
        this.e = true;
        this.f = i;
    }
}
