package com.bytedance.android.live.effect;

import X.C1637570sbg;
import X.C945080aal;
import X.InterfaceC212618182j;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.effect.LiveEffectSQLHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.functions.BiConsumer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveEffectSQLHelper extends SQLiteOpenHelper {
    public long a;

    public static int LIZ(Cursor cursor) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex("count");
        }
        Object[] objArr = {"count"};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex("count");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1994183357);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex("count");
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveEffectSQLHelper(Context context) {
        super(context, "live_effect.db", (SQLiteDatabase.CursorFactory) null, 1);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) throws SQLException {
        LIZLLL("", true);
        if (sQLiteDatabase != null) {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS live_effect_count (id INTEGER NOT NULL PRIMARY KEY AUTOINCREMENT ,effect_id TEXT,count INTEGER)");
        }
        LIZLLL("onCreate", false);
    }

    public final int LIZJ(String str) {
        int i;
        LIZLLL("", true);
        SQLiteDatabase readableDatabase = getReadableDatabase();
        Cursor cursorQuery = null;
        try {
            cursorQuery = readableDatabase.query("live_effect_count", null, "effect_id=?", new String[]{str}, null, null, null);
            if (cursorQuery.moveToFirst()) {
                i = cursorQuery.getInt(LIZ(cursorQuery));
            } else {
                i = 0;
            }
            cursorQuery.close();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.a.l.ef.liv298", "loefusecou", "java/lang/Throwable", ProfileManager.VERSION);
                ALogger.e("LiveEffectSQLHelper", th);
                i = 0;
            } finally {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            }
        }
        readableDatabase.close();
        LIZLLL("findEffectUseCount", false);
        return i;
    }

    public final void LIZLLL(final String str, boolean z) {
        if (z) {
            this.a = System.currentTimeMillis();
        } else {
            ALogger.d("LiveUxTracer", new InterfaceC212618182j(this) { // from class: X.0nP5
                public final /* synthetic */ LiveEffectSQLHelper LIZIZ;

                {
                    this.LIZIZ = this;
                }

                @Override // X.InterfaceC212618182j
                public final String generate() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("effect sql, duration of ");
                    sb.append(str);
                    sb.append(": ");
                    sb.append(System.currentTimeMillis() - this.LIZIZ.a);
                    sb.append(", thread: ");
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    return StringBuilderCache.release(sb);
                }
            });
        }
    }

    public final void LIZIZ(final String effectId, final Function1<? super Integer, Unit> callback) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.0nP6
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<Integer> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onSuccess(Integer.valueOf(this.LIZ.LIZJ(effectId)));
            }
        });
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Single singleCompose = singleCreate.compose(new C945080aal());
        final Function2<Integer, Throwable, Unit> function2 = new Function2<Integer, Throwable, Unit>() { // from class: com.bytedance.android.live.effect.LiveEffectSQLHelper$findEffectUseCount$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, Throwable th) {
                Integer num2 = num;
                Function1<Integer, Unit> function1 = callback;
                Intrinsics.checkNotNull(num2);
                function1.invoke(num2);
                return Unit.INSTANCE;
            }
        };
        singleCompose.subscribe(new BiConsumer(function2) { // from class: X.0nP7
            public final /* synthetic */ Function2 a;

            {
                Intrinsics.checkNotNullParameter(function2, "function");
                this.a = function2;
            }

            @Override // io.reactivex.functions.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                this.a.invoke(obj, obj2);
            }
        });
    }
}
