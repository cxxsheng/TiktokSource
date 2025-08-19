package X;

import android.app.Application;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.interaction.clonex.compose.ComposeUserModel;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10D2, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10D2 extends AndroidViewModel {
    public static final /* synthetic */ int d = 0;
    public final List<ComposeUserModel> a;
    public final MutableLiveData<List<ComposeUserModel>> b;
    public int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10D2(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.a = new ArrayList();
        new LinkedHashMap();
        this.b = new MutableLiveData<>();
    }

    public final void Yk1(List<User> list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new ComposeUserModel((User) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!((ArrayList) this.a).contains(next)) {
                arrayList2.add(next);
            }
        }
        ((ArrayList) this.a).addAll(arrayList2);
        this.b.postValue(this.a);
    }
}
