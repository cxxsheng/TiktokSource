package X;

import com.bytedance.android.livesdk.dislike.ItemType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1891507Mg extends C07MS {
    public final C1585380rFV LIZJ;
    public final C06U3 LIZLLL;

    @Override // X.C07MS
    public final boolean LIZ(C07MS item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!(item instanceof C1891507Mg)) {
            return false;
        }
        if (((C1891507Mg) item).LIZJ != null && (!Intrinsics.areEqual(r0.LJII, this.LIZJ.LJII))) {
            return false;
        }
        return super.LIZ(item);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1891507Mg(C1585380rFV contact, C06U3 imShareAction, ItemType identity) {
        super(identity, imShareAction);
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(imShareAction, "imShareAction");
        Intrinsics.checkNotNullParameter(identity, "identity");
        this.LIZJ = contact;
        this.LIZLLL = imShareAction;
    }
}
