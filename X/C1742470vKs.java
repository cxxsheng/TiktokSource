package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0vKs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1742470vKs implements InterfaceC1742480vKt {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0vKr] */
    @Override // X.InterfaceC1742480vKt
    public final C1742460vKr create(Context context) {
        if (context == null) {
            return null;
        }
        final ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
        return new InterfaceC1743180vM1() { // from class: X.0vKr
            @Override // X.InterfaceC1743180vM1
            public final int getAllEmojiCount() {
                return smartAdapter.getAllEmojiCount();
            }

            @Override // X.InterfaceC1743180vM1
            public final String getEmojiResourceMd5() {
                return smartAdapter.getEmojiResourceMd5();
            }

            @Override // X.InterfaceC1743180vM1
            public final Drawable getTabIcon(Context context2) {
                return smartAdapter.getTabIcon(context2);
            }

            @Override // X.InterfaceC1743180vM1
            public final boolean isValidEmojiText(String str) {
                return smartAdapter.isValidEmojiText(str);
            }

            @Override // X.InterfaceC1743180vM1
            public final Drawable getRealDrawable(Context context2, String str) {
                return smartAdapter.getRealDrawable(context2, str);
            }

            @Override // X.InterfaceC1743180vM1
            public final List<C01PJ> loadBaseEmoji(int i, int i2) {
                List<BaseEmoji> listLoadBaseEmoji = smartAdapter.loadBaseEmoji(i, i2);
                C1742470vKs c1742470vKs = this;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLoadBaseEmoji, 10));
                for (BaseEmoji baseEmoji : listLoadBaseEmoji) {
                    c1742470vKs.getClass();
                    arrayList.add(new C01PJ(baseEmoji.LIZ, baseEmoji.getLocalFilePath(), baseEmoji.getText()));
                }
                return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            }

            @Override // X.InterfaceC1743180vM1
            public final List<C01PJ> loadBaseEmojiAndEnsureSize(List<String> list, int i) {
                List<BaseEmoji> listLoadBaseEmojiAndEnsureSize = smartAdapter.loadBaseEmojiAndEnsureSize(list, i);
                C1742470vKs c1742470vKs = this;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLoadBaseEmojiAndEnsureSize, 10));
                for (BaseEmoji baseEmoji : listLoadBaseEmojiAndEnsureSize) {
                    c1742470vKs.getClass();
                    arrayList.add(new C01PJ(baseEmoji.LIZ, baseEmoji.getLocalFilePath(), baseEmoji.getText()));
                }
                return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            }
        };
    }
}
