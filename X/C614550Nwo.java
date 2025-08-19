package X;

import android.content.Context;
import androidx.room.Room;
import com.bytedance.android.shopping.store.repository.searchhistorydb.StoreSearchHistoryDatabase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nwo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614550Nwo {
    public static final C614540Nwn LIZIZ = new C614540Nwn();
    public static volatile C614550Nwo LIZJ;
    public volatile StoreSearchHistoryDatabase LIZ;

    public final synchronized void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ != null) {
            return;
        }
        this.LIZ = (StoreSearchHistoryDatabase) Room.databaseBuilder(context, StoreSearchHistoryDatabase.class, "search_history").build();
    }
}
