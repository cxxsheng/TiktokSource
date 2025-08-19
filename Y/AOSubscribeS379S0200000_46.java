package Y;

import X.C10FM;
import X.C10FP;
import X.C2180481AFf;
import android.graphics.Bitmap;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.ss.android.ugc.aweme.profile.ui.UpdateAvatarDialog;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public class AOSubscribeS379S0200000_46 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void subscribe$1(AOSubscribeS379S0200000_46 aOSubscribeS379S0200000_46, ObservableEmitter observableEmitter) {
        ((UpdateAvatarDialog) aOSubscribeS379S0200000_46.l0).lambda$updateUserInfo$5((Bitmap) aOSubscribeS379S0200000_46.l1, observableEmitter);
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter observableEmitter) throws JSONException {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS379S0200000_46 aOSubscribeS379S0200000_46, ObservableEmitter emitter) throws JSONException {
        C10FP statusType = (C10FP) aOSubscribeS379S0200000_46.l0;
        C2180481AFf this$0 = (C2180481AFf) aOSubscribeS379S0200000_46.l1;
        Intrinsics.checkNotNullParameter(statusType, "$statusType");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        if (statusType instanceof C10FM) {
            emitter.onNext(Unit.INSTANCE);
            emitter.onComplete();
            return;
        }
        ARunnableS378S0100000_42 aRunnableS378S0100000_42 = new ARunnableS378S0100000_42(emitter, 0);
        this$0.getClass();
        LiveData<PagedList<Item>> liveData = this$0.LJFF;
        if (liveData == 0) {
            aRunnableS378S0100000_42.run();
            return;
        }
        PagedList pagedList = (PagedList) liveData.getValue();
        ARunnableS177S0200000_46 aRunnableS177S0200000_46 = new ARunnableS177S0200000_46(this$0, aRunnableS378S0100000_42, 2);
        if (pagedList != null && !pagedList.LJII().LJII()) {
            aRunnableS177S0200000_46.run();
            return;
        }
        synchronized (this$0) {
            ((ArrayList) this$0.LJII).add(new ARunnableS382S0100000_46(aRunnableS177S0200000_46, 2));
        }
    }

    public AOSubscribeS379S0200000_46(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
