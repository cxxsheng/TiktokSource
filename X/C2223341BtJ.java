package X;

import com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.JsonUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.reader.IBdpReaderService;
import com.tt.miniapp.reader.model.NovelDataApiResult;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1BtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223341BtJ implements IBdpReaderService {
    @Override // com.tt.miniapp.reader.IBdpReaderService
    public final boolean isSupportReader() {
        return true;
    }

    @Override // com.tt.miniapp.reader.IBdpReaderService
    public final StatefulNativeComponent createComponent(MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return new C2223111Bsw(appContext);
    }

    @Override // com.tt.miniapp.reader.IBdpReaderService
    public final void deleteSharedPreferences(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        String value = new C2223361BtL("").getValue("__user_storages_book_ids__");
        if (value != null) {
            JSONArray jSONArraySafeToJsonArray = JsonUtils.Companion.safeToJsonArray(value);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("deleteSharedPreferences rawJson=");
            sb.append(value);
            BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb));
            int length = jSONArraySafeToJsonArray.length();
            for (int i = 0; i < length; i++) {
                String bookId = jSONArraySafeToJsonArray.optString(i);
                Intrinsics.checkNotNullExpressionValue(bookId, "bookId");
                if (!StringsKt__StringsKt.isBlank(bookId)) {
                    C2223351BtK c2223351BtK = new C2223351BtK(bookId, appId);
                    long currentSize = c2223351BtK.getCurrentSize();
                    c2223351BtK.clear();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("deleteSharedPreferences NovelUserStorage bookId=");
                    sb2.append(bookId);
                    sb2.append(" size=");
                    sb2.append(currentSize);
                    BdpLogger.i("ReaderDataStorageService", StringBuilderCache.release(sb2));
                }
            }
        }
        BdpLogger.i("ReaderDataStorageService", "deleteSharedPreferences done");
    }

    @Override // com.tt.miniapp.reader.IBdpReaderService
    public final NovelDataApiResult deleteNovelData(BdpAppContext appContext, String cacheType, String bookId, String dataType, String key) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(key, "key");
        return ((ReaderDataStorageService) appContext.getService(ReaderDataStorageService.class)).deleteNovelData(cacheType, bookId, dataType, key);
    }

    @Override // com.tt.miniapp.reader.IBdpReaderService
    public final NovelDataApiResult readNovelData(BdpAppContext appContext, String cacheType, String bookId, String dataType, String key, JSONObject extra) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return ((ReaderDataStorageService) appContext.getService(ReaderDataStorageService.class)).readNovelData(cacheType, bookId, dataType, key, extra);
    }

    @Override // com.tt.miniapp.reader.IBdpReaderService
    public final NovelDataApiResult writeNovelData(BdpAppContext appContext, String cacheType, String bookId, String dataType, String key, JSONObject data, JSONObject extra) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cacheType, "cacheType");
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return ((ReaderDataStorageService) appContext.getService(ReaderDataStorageService.class)).writeNovelData(cacheType, bookId, dataType, key, data, extra);
    }
}
