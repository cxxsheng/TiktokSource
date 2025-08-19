package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* renamed from: X.0Ayr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284580Ayr<T> extends SharePrefCacheItem<List<T>> {
    public final Class<T> LIZLLL;

    @Override // com.ss.android.ugc.aweme.app.SharePrefCacheItem
    /* renamed from: LJFF, reason: merged with bridge method [inline-methods] */
    public final List<T> getCache() {
        String string = SharePrefCacheItem.LIZ().getString(this.LIZIZ, "");
        if (TextUtils.isEmpty(string)) {
            return (List) this.LIZ;
        }
        String[] strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str : strArrSplit) {
            Class<T> cls = this.LIZLLL;
            if (cls == String.class) {
                arrayList.add(str);
            } else if (cls == Integer.class) {
                arrayList.add(Integer.valueOf(Integer.parseInt(str)));
            } else if (cls == Float.class) {
                arrayList.add(Float.valueOf(Float.parseFloat(str)));
            } else if (cls == Long.class) {
                arrayList.add(Long.valueOf(Long.parseLong(str)));
            } else if (cls == Boolean.class) {
                arrayList.add(Boolean.valueOf(Boolean.parseBoolean(str)));
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("un support type: ");
                sb.append(this.LIZLLL.getName());
                throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.app.SharePrefCacheItem
    public final void LIZJ(SharedPreferences.Editor editor, Object obj) {
        Collection collection = (Collection) obj;
        if (CollectionUtils.isEmpty(collection)) {
            editor.remove(this.LIZIZ);
        } else {
            editor.putString(this.LIZIZ, TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, collection));
        }
    }

    @Override // com.ss.android.ugc.aweme.app.SharePrefCacheItem
    public final void LIZIZ(Object obj, boolean z) {
        Collection collection = (Collection) obj;
        SharedPreferences.Editor editorEdit = SharePrefCacheItem.LIZ().edit();
        if (CollectionUtils.isEmpty(collection)) {
            editorEdit.remove(this.LIZIZ);
        } else {
            editorEdit.putString(this.LIZIZ, TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, collection));
        }
        editorEdit.apply();
    }

    public C284580Ayr(Class<T> cls, String str, List<T> list) {
        super(str, list);
        this.LIZLLL = cls;
    }
}
