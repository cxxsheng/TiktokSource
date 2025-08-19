package X;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.contact.ContactServiceImpl;
import com.ss.android.ugc.aweme.contact.api.IContactService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10fH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19343610fH implements IContactService {
    public static final C19343610fH LIZIZ = new C19343610fH();
    public final /* synthetic */ IContactService LIZ;

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC19333710dg LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final C0W3K LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC821080W2t LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC1149710fuo LJ(Fragment fragment, String enterFrom, Function1<? super Triple<String, String, String>, Unit> function1, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        return this.LIZ.LJ(fragment, enterFrom, function1, function0);
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final void LJFF() {
        this.LIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJI(C0FGY emptyAdapter, RecyclerView.Adapter<?> adapter) {
        Intrinsics.checkNotNullParameter(emptyAdapter, "emptyAdapter");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        return this.LIZ.LJI(emptyAdapter, adapter);
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC1021050cZI LJII() {
        return this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC192227102c LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final int LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final boolean LJIIJ(Aweme aweme) {
        return this.LIZ.LJIIJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC1682470tm6 LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final String LJIIL(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.LIZ.LJIIL(eventType);
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final void LJIILIIL(int i) {
        this.LIZ.LJIILIIL(i);
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC1161740gED LJIILJJIL() {
        return this.LIZ.LJIILJJIL();
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final C105T getMobService() {
        return this.LIZ.getMobService();
    }

    @Override // com.ss.android.ugc.aweme.contact.api.IContactService
    public final InterfaceC821240W3j getMonitorService() {
        return this.LIZ.getMonitorService();
    }

    public C19343610fH() {
        IContactService iContactServiceLIZJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IContactService.class, false);
        if (serviceFromMap != null) {
            iContactServiceLIZJ = (IContactService) serviceFromMap;
        } else {
            iContactServiceLIZJ = ContactServiceImpl.LIZJ();
        }
        this.LIZ = iContactServiceLIZJ;
    }
}
