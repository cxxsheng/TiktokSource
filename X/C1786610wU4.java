package X;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.business.statistics.repo.CollectStatsDatabase;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wU4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1786610wU4 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final CollectStatsDatabase LIZ;

    public static String LIZ(long j) {
        String str = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date(j));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void LIZLLL(final int i) {
        if (!C709802j7.LIZIZ()) {
            return;
        }
        ThreadPoolHelper.getSerialExecutor().execute(new Runnable() { // from class: X.0wU2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Integer numValueOf;
                C1786610wU4 c1786610wU4 = this.a;
                int i2 = i;
                synchronized (c1786610wU4) {
                    try {
                        String strLIZ = C1786610wU4.LIZ(System.currentTimeMillis());
                        InterfaceC1786600wU3 interfaceC1786600wU3LIZJ = c1786610wU4.LIZ.LIZJ();
                        C1785860wSr c1785860wSrLIZIZ = interfaceC1786600wU3LIZJ.LIZIZ(i2, strLIZ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("============= call counter ");
                        Integer numValueOf2 = null;
                        if (c1785860wSrLIZIZ == null) {
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(c1785860wSrLIZIZ.LIZIZ);
                        }
                        sb.append(numValueOf);
                        sb.append(' ');
                        if (c1785860wSrLIZIZ != null) {
                            numValueOf2 = Integer.valueOf(c1785860wSrLIZIZ.LIZJ);
                        }
                        sb.append(numValueOf2);
                        CrashlyticsWrapper.log(3, "lyp", StringBuilderCache.release(sb));
                        if (c1785860wSrLIZIZ == null) {
                            interfaceC1786600wU3LIZJ.LIZLLL(new C1785860wSr(strLIZ, i2, 1));
                        } else {
                            interfaceC1786600wU3LIZJ.LJ(i2, strLIZ);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.sta1.dev11", "doinsorucou2", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.log(5, "lyp", e.getMessage());
                    }
                }
            }
        });
    }

    public C1786610wU4(Context context) {
        C1786630wU6 c1786630wU6 = CollectStatsDatabase.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        CollectStatsDatabase collectStatsDatabase = CollectStatsDatabase.LIZIZ;
        if (collectStatsDatabase == null) {
            synchronized (c1786630wU6) {
                RoomDatabase.Builder builderDatabaseBuilder = Room.databaseBuilder(context.getApplicationContext(), CollectStatsDatabase.class, "deviceinfo_stats");
                builderDatabaseBuilder.addMigrations(CollectStatsDatabase.LIZJ);
                builderDatabaseBuilder.fallbackToDestructiveMigration();
                RoomDatabase roomDatabaseBuild = builderDatabaseBuilder.build();
                Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
                collectStatsDatabase = (CollectStatsDatabase) roomDatabaseBuild;
                CollectStatsDatabase.LIZIZ = collectStatsDatabase;
            }
        }
        this.LIZ = collectStatsDatabase;
    }

    @Deprecated(message = "老版本遗留接口，只供IMEI次数查询使用")
    public final synchronized int LIZIZ(long j) {
        int i;
        i = 0;
        try {
            C1785860wSr c1785860wSrLIZIZ = this.LIZ.LIZJ().LIZIZ(0, LIZ(j));
            if (c1785860wSrLIZIZ != null) {
                i = c1785860wSrLIZIZ.LIZJ;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.sta1.dev11", "gcou2bda", "java/lang/Exception", ProfileManager.VERSION);
        }
        return i;
    }

    public final synchronized List<C1785860wSr> LIZJ(int i) {
        List<C1785860wSr> listLIZJ;
        try {
            if (i <= 0) {
                listLIZJ = this.LIZ.LIZJ().LIZ(LIZ(System.currentTimeMillis()));
            } else {
                listLIZJ = this.LIZ.LIZJ().LIZJ(Constants.ACCEPT_TIME_SEPARATOR_SERVER + i + " days");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.bu.sta1.dev11", "gent12bint6", "java/lang/Exception", ProfileManager.VERSION);
            listLIZJ = null;
        }
        return listLIZJ;
    }
}
