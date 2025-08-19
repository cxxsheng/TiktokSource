package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS46S0000000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.api.IPkLinkUserInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.16eZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20868016eZ extends C20868316ec implements Observer<IBaseUser> {
    public final IRoom a;
    public C0BZX b;
    public Disposable c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(377));

    public C20868016eZ(IRoom iRoom) {
        C20883716h6 c20883716h6;
        MutableLiveData<IBaseUser> mutableLiveData;
        this.a = iRoom;
        InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
        if (interfaceC20941316qOLJ != null) {
            interfaceC20941316qOLJ.LJIJ(this);
        }
        C20905416kb c20905416kbLJJJJL = C20901916k2.LJJJJL();
        if (c20905416kbLJJJJL != null && (c20883716h6 = c20905416kbLJJJJL.LIZJ) != null && (mutableLiveData = c20883716h6.c) != null) {
            mutableLiveData.observeForever(this);
        }
    }

    public final void LJIIIZ(List<String> list) {
        long jNextLong = Random.Default.nextLong(0L, 5L);
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = Observable.timer(jNextLong, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, list, 102), 943));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        IBaseUserBase iBaseUserBase = (IBaseUserBase) obj;
        if (((Boolean) this.d.getValue()).booleanValue() && this.b != null && iBaseUserBase != null && iBaseUserBase.getIdString() != null) {
            LJIIIZ(CollectionsKt__CollectionsJVMKt.listOf(iBaseUserBase.getIdString()));
        }
    }

    @Override // X.C20868316ec, X.InterfaceC20939616q7
    public final void LIZJ(int i, List<? extends IAnchorLinkUser> list) {
        String idString;
        String idString2;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(list, "list");
        if (((Boolean) this.d.getValue()).booleanValue() && this.b != null) {
            ArrayList arrayList = new ArrayList();
            for (IAnchorLinkUser iAnchorLinkUser : list) {
                IAnchorLinkUser iAnchorLinkUser2 = iAnchorLinkUser;
                IBaseUser user = iAnchorLinkUser2.getUser();
                String idString3 = null;
                if (user != null && user.getIdString() != null) {
                    IBaseUser user2 = iAnchorLinkUser2.getUser();
                    if (user2 != null) {
                        idString2 = user2.getIdString();
                    } else {
                        idString2 = null;
                    }
                    IRoom iRoom = this.a;
                    if (iRoom != null && (owner = iRoom.getOwner()) != null) {
                        idString3 = owner.getIdString();
                    }
                    if (Intrinsics.areEqual(idString2, idString3)) {
                    }
                }
                arrayList.add(iAnchorLinkUser);
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IBaseUser user3 = ((IPkLinkUserInfo) it.next()).getUser();
                if (user3 == null || (idString = user3.getIdString()) == null) {
                    idString = "";
                }
                arrayList2.add(idString);
            }
            LJIIIZ(arrayList2);
        }
    }
}
