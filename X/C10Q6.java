package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.RecUserListModule;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapter;
import com.ss.android.ugc.aweme.recuserbiz.profile.OtherProfileRecCardBaseDelegate;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Q6, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10Q6 extends OtherProfileRecCardBaseDelegate implements C10Q7 {
    public final void LJIIIZ(User user) {
        if (this.LJFF != null) {
            return;
        }
        InterfaceC19329010cv interfaceC19329010cvLJI = LJI(user);
        this.LJFF = interfaceC19329010cvLJI;
        if (interfaceC19329010cvLJI != null) {
            ((RecUserListModule) interfaceC19329010cvLJI).LJIIIIZZ(new C104Q() { // from class: X.10Q8
                @Override // X.C104Q
                public final void LIZIZ() {
                }

                @Override // X.C104Q
                public final void LIZ(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                }

                @Override // X.C104Q
                public final void LIZJ(boolean z) {
                    List<User> users;
                    RecUserAdapter recUserAdapterAdapter;
                    int i = 0;
                    if (z) {
                        C10Q6 c10q6 = this.LIZ;
                        C2014907o8.LIZ(false, c10q6.LJ, true, c10q6.LJII());
                        return;
                    }
                    InterfaceC19329010cv interfaceC19329010cv = this.LIZ.LJFF;
                    if (interfaceC19329010cv == null || (users = interfaceC19329010cv.LJIILIIL()) == null) {
                        users = CollectionsKt__CollectionsKt.emptyList();
                    }
                    Intrinsics.checkNotNullParameter(users, "users");
                    while (true) {
                        int i2 = i + 20;
                        if (i2 >= users.size()) {
                            break;
                        }
                        ArrayList arrayList = new ArrayList();
                        while (i < i2) {
                            arrayList.add(users.get(i));
                            i++;
                        }
                        C19363210iR.LIZIZ.LIZ().LIZIZ(arrayList);
                        i = i2;
                    }
                    int size = users.size();
                    ArrayList arrayList2 = new ArrayList();
                    while (i < size) {
                        arrayList2.add(users.get(i));
                        i++;
                    }
                    C19363210iR.LIZIZ.LIZ().LIZIZ(arrayList2);
                    InterfaceC19329010cv interfaceC19329010cv2 = this.LIZ.LJFF;
                    if (interfaceC19329010cv2 != null && (recUserAdapterAdapter = interfaceC19329010cv2.adapter()) != null) {
                        C10Q6 c10q62 = this.LIZ;
                        if (c10q62.LJ.isInit()) {
                            c10q62.LJ.setAdapter(recUserAdapterAdapter);
                        } else {
                            c10q62.LJ.LIZJ(recUserAdapterAdapter, null);
                        }
                    }
                    C10Q6 c10q63 = this.LIZ;
                    C2014907o8.LIZ(true, c10q63.LJ, true, c10q63.LJII());
                }
            }, false, false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10Q6(Context context, C10PX c10px, ViewGroup parentView) {
        super(context, c10px, parentView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
    }
}
