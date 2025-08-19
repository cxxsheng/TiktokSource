package X;

import Y.AConsumerS121S0100000_34;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.store.ListViewModel;
import com.ss.android.ugc.aweme.emoji.store.store.search.model.EmojiStoreSearchRequest;
import com.ss.android.ugc.aweme.emoji.store.store.search.model.EmojiStoreSearchResponse;
import com.ss.android.ugc.aweme.emoji.store.store.search.model.StickerSearchResponse;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import kotlin.jvm.internal.ALambdaS102S0110000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742900vLZ extends ListViewModel<C1742780vLN> {
    public StickerSearchResponse e;
    public List<? extends Emoji> f;

    public C1742900vLZ() {
        if (Yk1().getValue() == null) {
            Yk1().setValue(new ArrayList());
        }
    }

    public final void dl1(final String str, final boolean z) {
        C1742970vLg<C1742780vLN> c1742970vLgAl1;
        if (z) {
            c1742970vLgAl1 = Zk1();
        } else {
            c1742970vLgAl1 = al1();
        }
        c1742970vLgAl1.LIZJ();
        Observable.create(new ObservableOnSubscribe() { // from class: X.0vLb
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<EmojiStoreSearchResponse> it) throws ExecutionException, InterruptedException {
                Object obj;
                StickerSearchResponse stickerSearchResponse;
                StickerSearchResponse stickerSearchResponse2;
                String searchId;
                Intrinsics.checkNotNullParameter(it, "it");
                String str2 = "";
                if (z) {
                    obj = "";
                } else {
                    EmojiStoreSearchRequest emojiStoreSearchRequest = new EmojiStoreSearchRequest();
                    emojiStoreSearchRequest.setKeyword(str);
                    emojiStoreSearchRequest.setCount(50);
                    obj = emojiStoreSearchRequest;
                }
                EmojiStoreSearchRequest emojiStoreSearchRequest2 = new EmojiStoreSearchRequest();
                boolean z2 = z;
                C1742900vLZ c1742900vLZ = this;
                String str3 = str;
                if (z2 && (stickerSearchResponse2 = c1742900vLZ.e) != null && (searchId = stickerSearchResponse2.getSearchId()) != null) {
                    str2 = searchId;
                }
                emojiStoreSearchRequest2.setSearchId(str2);
                emojiStoreSearchRequest2.setKeyword(str3);
                int nextOffset = 0;
                if (z2 && (stickerSearchResponse = c1742900vLZ.e) != null) {
                    nextOffset = stickerSearchResponse.getNextOffset();
                }
                emojiStoreSearchRequest2.setOffset(nextOffset);
                emojiStoreSearchRequest2.setCount(50);
                EmojiStoreSearchResponse emojiStoreSearchResponse = EmojiApiUtil.LIZIZ.searchStoreEmoji(C1742360vKh.LIZJ(obj), C1742360vKh.LIZJ(emojiStoreSearchRequest2)).get();
                if (!z && Intrinsics.areEqual(str, C1742810vLQ.LIZLLL.LIZ)) {
                    C1742810vLQ.LIZJ = System.currentTimeMillis();
                }
                it.onNext(emojiStoreSearchResponse);
                it.onComplete();
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS102S0110000_34(this, z, 0), 17), new AConsumerS121S0100000_34(new ALambdaS102S0110000_34(z, this, 1), 17));
    }
}
