package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.following.reminder.bean.FollowBellPushListResp;
import com.ss.android.ugc.aweme.following.reminder.bean.UpdateSettingDataType;
import com.ss.android.ugc.aweme.following.reminder.setting.FollowVideoUpdateSettingCacheManager;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lou, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558690Lou extends ViewModel {
    public Disposable e;
    public long h;
    public final NextLiveData<List<C556320Ll5>> a = new NextLiveData<>();
    public final NextLiveData<Boolean> b = new NextLiveData<>();
    public final NextLiveData<Boolean> c = new NextLiveData<>();
    public final NextLiveData<C556320Ll5> d = new NextLiveData<>();
    public final List<User> f = new ArrayList();
    public final List<User> g = new ArrayList();
    public final C558720Lox i = new C05GQ() { // from class: X.0Lox
        @Override // X.C05GQ
        public final void LIZ(C556320Ll5 data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.LIZ.d.setValue(data);
        }
    };

    public final void Yk1() {
        ArrayList arrayList = new ArrayList();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (((ArrayList) this.f).size() > 0) {
            arrayList.add(new C556320Ll5(null, C840820Wrt.LIZJ().getString(R.string.__res_0x7f113211), true, UpdateSettingDataType.TITLE, null));
            Iterator it = ((ArrayList) this.f).iterator();
            while (it.hasNext()) {
                User user = (User) it.next();
                if (!CollectionsKt___CollectionsKt.contains(linkedHashSet, user.getUid())) {
                    String uid = user.getUid();
                    if (uid == null) {
                        uid = "";
                    }
                    linkedHashSet.add(uid);
                    arrayList.add(new C556320Ll5(user, null, true, UpdateSettingDataType.USER, this.i));
                }
            }
        }
        if (((ArrayList) this.g).size() > 0) {
            arrayList.add(new C556320Ll5(null, C840820Wrt.LIZJ().getString(R.string.__res_0x7f113203), false, UpdateSettingDataType.TITLE, null));
            Iterator it2 = ((ArrayList) this.g).iterator();
            while (it2.hasNext()) {
                User user2 = (User) it2.next();
                if (!CollectionsKt___CollectionsKt.contains(linkedHashSet, user2.getUid())) {
                    String uid2 = user2.getUid();
                    if (uid2 == null) {
                        uid2 = "";
                    }
                    linkedHashSet.add(uid2);
                    arrayList.add(new C556320Ll5(user2, null, false, UpdateSettingDataType.USER, this.i));
                }
            }
        }
        this.a.setValue(arrayList);
        boolean zBooleanValue = false;
        FollowVideoUpdateSettingCacheManager.LIZ = new FollowBellPushListResp(this.f, false, 0L);
        List<User> list = this.g;
        Boolean value = this.b.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        }
        FollowVideoUpdateSettingCacheManager.LIZIZ = new FollowBellPushListResp(list, zBooleanValue, this.h);
    }
}
