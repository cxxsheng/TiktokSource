package X;

import android.content.Context;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.task.RoomState;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

/* renamed from: X.0uRL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708040uRL {
    public final Context LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public FormatRoom LJ;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(457));
    public RoomState LJI;

    public C1708040uRL(Context context, long j, long j2, String str) {
        this.LIZ = context;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = str;
        new Object() { // from class: X.0uRM
            {
                new MutableLiveData();
                new MutableLiveData();
                new MutableLiveData();
                new MutableLiveData();
                new MutableLiveData();
                new MutableLiveData();
                new MutableLiveData();
            }
        };
        this.LJI = RoomState.IDLE;
    }
}
