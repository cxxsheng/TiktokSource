package X;

import android.content.Context;
import androidx.room.Room;
import com.bytedance.android.ec.window.base.repository.searchhistorydb.WindowSearchHistoryDatabase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nwt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614600Nwt {
    public static final C614610Nwu LIZIZ = new C614610Nwu();
    public static volatile C614600Nwt LIZJ;
    public volatile WindowSearchHistoryDatabase LIZ;

    public final synchronized void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LIZ != null) {
            return;
        }
        this.LIZ = (WindowSearchHistoryDatabase) Room.databaseBuilder(context, WindowSearchHistoryDatabase.class, "search_history").build();
    }
}
