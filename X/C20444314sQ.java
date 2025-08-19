package X;

import android.database.DatabaseUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.storage.base.DBHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.tencent.wcdb.core.Database;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14sQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20444314sQ implements Database.PerformanceTracer {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.tencent.wcdb.core.Database.PerformanceTracer
    public final void onTrace(final long j, final String path, final long j2, final String sql, final Database.PerformanceInfo performanceInfo) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(sql, "sql");
        Intrinsics.checkNotNullParameter(performanceInfo, "performanceInfo");
        ImTask.callInBackground("monitorWCDB2SqlMetric", new Callable() { // from class: X.14sP
            @Override // java.util.concurrent.Callable
            public final Object call() throws JSONException {
                long millis = TimeUnit.NANOSECONDS.toMillis(performanceInfo.costInNanoseconds);
                int sqlStatementType = DatabaseUtils.getSqlStatementType(sql);
                if (millis > 1500) {
                    IMModuleTag iMModuleTag = IMModuleTag.WCDB2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("WCDB2-contact onConnectionPoolBusy-");
                    sb.append(j);
                    sb.append(",cost=");
                    sb.append(millis);
                    sb.append(",sql:");
                    sb.append(sql);
                    sb.append(",path=");
                    sb.append(path);
                    sb.append(",handleId=");
                    sb.append(j2);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
                String str = sql;
                long j3 = j;
                String databasePath = path;
                Intrinsics.checkNotNull(databasePath);
                Intrinsics.checkNotNullParameter(databasePath, "databasePath");
                if (!C1866710yZG.LIZIZ("im_db_sql_cost")) {
                    JSONObject jSONObjectPut = new JSONObject().put("tag", str).put("cost_time", millis).put("type", sqlStatementType).put("database_tag", j3).put("database_path", databasePath);
                    DBHelper dBHelper = DBHelper.LIZ;
                    C1866710yZG.LJI("im_db_sql_cost", jSONObjectPut.put("encrypted", DBHelper.LJFF));
                }
                return Unit.INSTANCE;
            }
        });
    }
}
