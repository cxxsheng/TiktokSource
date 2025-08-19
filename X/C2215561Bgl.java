package X;

import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1Bgl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215561Bgl {
    public static final /* synthetic */ C2215561Bgl LIZJ = new C2215561Bgl();
    public static final C2215531Bgi LIZ = new C2215531Bgi();
    public static final C2215551Bgk LIZIZ = new C2215531Bgi() { // from class: X.1Bgk
        @Override // X.C2215531Bgi
        public final String toString() {
            return "IRedirectProcessor$LAST_ON_COMPLETE";
        }

        @Override // X.C2215531Bgi, com.dragon.reader.lib.support.navigation.IRedirectProcessor
        public final IDragonPage getRedirectTargetPage(List<? extends IDragonPage> list) {
            return (IDragonPage) CollectionsKt___CollectionsKt.lastOrNull((List) list);
        }
    };
}
