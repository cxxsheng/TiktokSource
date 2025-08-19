package X;

import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import com.dragon.reader.lib.support.navigation.IRedirectProcessor;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1Bgi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2215531Bgi implements IRedirectProcessor {
    @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
    public final boolean isRedirectTargetPage(IDragonPage iDragonPage) {
        return false;
    }

    public String toString() {
        return "LoadFinishRedirectProcessor";
    }

    @Override // com.dragon.reader.lib.support.navigation.IRedirectProcessor
    public IDragonPage getRedirectTargetPage(List<? extends IDragonPage> list) {
        return (IDragonPage) CollectionsKt___CollectionsKt.firstOrNull((List) list);
    }
}
