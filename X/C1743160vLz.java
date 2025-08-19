package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter;
import com.bytedance.ies.xelement.text.emoji.LynxBaseEmoji;
import com.bytedance.ies.xelement.text.emoji.LynxEmoji;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vLz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1743160vLz implements ILynxEmojiAdapter {
    public final ISmallEmojiAdapter LIZ;

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public final int getAllEmojiCount() {
        return this.LIZ.getAllEmojiCount();
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public final String getEmojiResourceMd5() {
        return this.LIZ.getEmojiResourceMd5();
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public final Drawable getTabIcon(Context context) {
        return this.LIZ.getTabIcon(context);
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public final boolean isValidEmojiText(String str) {
        return this.LIZ.isValidEmojiText(str);
    }

    public C1743160vLz(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = EmojiServiceProxy.get().getSmartAdapter();
    }

    public static LynxBaseEmoji LIZ(BaseEmoji from) {
        Intrinsics.checkNotNullParameter(from, "from");
        LynxBaseEmoji lynxBaseEmoji = new LynxBaseEmoji();
        lynxBaseEmoji.setText(from.getText());
        from.getDetailEmoji();
        lynxBaseEmoji.setDetailLynxEmoji(new LynxEmoji());
        lynxBaseEmoji.setLocalFilePath(from.getLocalFilePath());
        lynxBaseEmoji.setIconId(from.LIZ);
        return lynxBaseEmoji;
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public final Drawable getRealDrawable(Context context, String str) {
        return this.LIZ.getRealDrawable(context, str);
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public final List<LynxBaseEmoji> loadBaseEmoji(int i, int i2) {
        List<BaseEmoji> listLoadBaseEmoji = this.LIZ.loadBaseEmoji(i, i2);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLoadBaseEmoji, 10));
        Iterator<T> it = listLoadBaseEmoji.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZ((BaseEmoji) it.next()));
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    @Override // com.bytedance.ies.xelement.text.emoji.ILynxEmojiAdapter
    public final List<LynxBaseEmoji> loadBaseEmojiAndEnsureSize(List<String> list, int i) {
        List<BaseEmoji> listLoadBaseEmojiAndEnsureSize = this.LIZ.loadBaseEmojiAndEnsureSize(list, i);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLoadBaseEmojiAndEnsureSize, 10));
        Iterator<T> it = listLoadBaseEmojiAndEnsureSize.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZ((BaseEmoji) it.next()));
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }
}
