package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.UCException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0EpQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380650EpQ {
    public static final ConcurrentHashMap<UCTable, ReentrantReadWriteLock> LIZ = new ConcurrentHashMap<>();
    public static final ReentrantReadWriteLock LIZIZ = new ReentrantReadWriteLock();

    public static Object LIZ() {
        UCException.Companion.getClass();
        Object objCreateFailure = ResultKt.createFailure(new UCException(1, "db dao invalid", null));
        Result.m1866constructorimpl(objCreateFailure);
        return objCreateFailure;
    }
}
