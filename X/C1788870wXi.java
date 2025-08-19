package X;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.repo.ai.LLMShoppingAIDatabase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wXi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1788870wXi implements InterfaceC2326161Ful {
    public final String LIZ;

    @Override // X.InterfaceC2326161Ful
    public final LLMShoppingAIDatabase LIZ() {
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('_');
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId == null) {
            curUserId = "";
        }
        sb.append(curUserId);
        RoomDatabase roomDatabaseBuild = Room.databaseBuilder(applicationContext, LLMShoppingAIDatabase.class, StringBuilderCache.release(sb)).build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        return (LLMShoppingAIDatabase) roomDatabaseBuild;
    }

    public C1788870wXi(String dbName) {
        Intrinsics.checkNotNullParameter(dbName, "dbName");
        this.LIZ = dbName;
    }
}
