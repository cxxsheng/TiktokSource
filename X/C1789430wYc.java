package X;

import androidx.arch.core.util.Function;
import androidx.sqlite.db.SupportSQLiteDatabase;

/* renamed from: X.0wYc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final /* synthetic */ class C1789430wYc implements Function {
    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return Boolean.valueOf(((SupportSQLiteDatabase) obj).yieldIfContendedSafely());
    }
}
