package X;

import android.widget.EditText;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.ContentState;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.DialogEvent;
import com.ss.android.ugc.aweme.forward.editdialog.quick.common.DialogState;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2238431CcY extends ViewModel {
    public Function0<? extends EditText> g;
    public Function1<? super User, Boolean> h;
    public Function0<? extends List<String>> i;
    public final MutableLiveData<DialogState> a = new MutableLiveData<>();
    public final MutableLiveData<DialogEvent> b = new MutableLiveData<>();
    public final MutableLiveData<C2238251CcG> c = new MutableLiveData<>();
    public final MutableLiveData<C2238281CcJ> d = new MutableLiveData<>();
    public final MutableLiveData<ContentState> e = new MutableLiveData<>();
    public final MutableLiveData<C2238381CcT> f = new MutableLiveData<>();
    public final MutableLiveData<C2238271CcI> j = new MutableLiveData<>();
    public final MutableLiveData<AbstractC2238501Ccf> k = new MutableLiveData<>();
    public final MutableLiveData<List<String>> l = new MutableLiveData<>();

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<String> f4645m = new MutableLiveData<>();
    public final MutableLiveData<AbstractC2238461Ccb> n = new MutableLiveData<>();

    public final void Yk1(AbstractC2238461Ccb abstractC2238461Ccb) {
        AbstractC2238461Ccb value = this.n.getValue();
        if (value == null || !Intrinsics.areEqual(abstractC2238461Ccb.getClass(), value.getClass())) {
            this.n.postValue(abstractC2238461Ccb);
        }
    }
}
