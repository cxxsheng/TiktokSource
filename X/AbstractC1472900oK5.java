package X;

import Y.AConsumerS117S0100000_30;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oK5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1472900oK5 extends ViewModel {
    public final /* synthetic */ C639570Ow4 a = new C639570Ow4();
    public MiniAppChooseScope b;

    public abstract void Yk1();

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        this.a.LIZIZ();
    }

    public final long getRoomId() {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (!C1468990oDm.LIZLLL(this.b) || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null) {
            return 0L;
        }
        return value.getId();
    }

    public final void Zk1(final MutableLiveData mutableLiveData, Observable observable, final Function1 transform) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(mutableLiveData, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (observable != null && (disposableSubscribe = observable.subscribe(new AConsumerS117S0100000_30((Function1) new Function1<Object, Unit>() { // from class: com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.base.MiniAppChooseBaseViewModel$subscribe$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                mutableLiveData.setValue(transform.invoke(obj));
                return Unit.INSTANCE;
            }
        }, 383))) != null) {
            this.a.LIZ(disposableSubscribe);
        }
    }
}
