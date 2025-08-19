package X;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.ss.android.ugc.aweme.runtime.behavior.RuntimeBehaviorDataBase;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21291718Dw {
    public static final C21291718Dw LIZIZ = C21291818Dx.LIZ;
    public final RuntimeBehaviorDataBase LIZ;

    public C21291718Dw(Context context) {
        RoomDatabase roomDatabaseBuild = Room.databaseBuilder(context, RuntimeBehaviorDataBase.class, "runtimeBehavior").build();
        Intrinsics.checkNotNullExpressionValue(roomDatabaseBuild, "build(...)");
        this.LIZ = (RuntimeBehaviorDataBase) roomDatabaseBuild;
    }
}
