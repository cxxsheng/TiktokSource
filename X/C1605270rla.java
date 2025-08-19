package X;

import android.content.Context;
import com.bytedance.android.live.base.model.message.IRoomIndicatorMessage;
import com.bytedance.android.live.room.incentiveinfo.model.CarouselTabType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rla, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605270rla extends AbstractC1605180rlR {
    public final C1605160rlP h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final HashMap<Long, C1605160rlP> l;

    /* renamed from: m, reason: collision with root package name */
    public final HashMap<Long, Boolean> f3491m;
    public final HashMap<Long, C1605160rlP> n;
    public final HashMap<Long, Disposable> o;
    public final HashMap<Long, Long> p;

    @Override // X.AbstractC1605180rlR
    public final List<String> LIZLLL() {
        return CollectionsKt__CollectionsJVMKt.listOf("WebcastRoomIndicatorMessage");
    }

    public final void LJI(IRoomIndicatorMessage iRoomIndicatorMessage) {
        Long l = iRoomIndicatorMessage.b;
        if (l != null) {
            HashMap<Long, C1605160rlP> map = this.l;
            C1605160rlP c1605160rlP = new C1605160rlP(CarouselTabType.ROOM_INDICATOR);
            c1605160rlP.LIZIZ = iRoomIndicatorMessage;
            c1605160rlP.LJ = Integer.valueOf((int) l.longValue());
            map.put(l, c1605160rlP);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0081  */
    @Override // X.AbstractC1605180rlR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.ugc.live.sdk.message.data.IMessage r10) {
        /*
            Method dump skipped, instructions count: 720
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1605270rla.LJ(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1605270rla(Context context, IRoom iRoom, DataCenter dataCenter) {
        super(context, iRoom, dataCenter);
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.h = new C1605160rlP(CarouselTabType.ROOM_INDICATOR);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 40));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 41));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 42));
        this.l = new HashMap<>();
        this.f3491m = new HashMap<>();
        this.n = new HashMap<>();
        this.o = new HashMap<>();
        this.p = new HashMap<>();
    }
}
