package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.16jV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20898616jV implements InterfaceC20897816jN, C07VH {
    public final InterfaceC1636450sZs a;
    public final InterfaceC20901816k1 b;
    public final C20869916es c;
    public final C20905716ke d;
    public final C20898416jT e;
    public final C20897916jO f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC20897816jN
    public final C20897916jO YF0() {
        return this.f;
    }

    @Override // X.InterfaceC20897816jN
    public final C20898416jT Yi1() {
        return this.e;
    }

    @Override // X.InterfaceC20897816jN
    public final C20905716ke getPkService() {
        return this.d;
    }

    @Override // X.InterfaceC20897816jN
    public final C20869916es mh0() {
        return this.c;
    }

    public final long LIZ() {
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(this.a.k6().getIdStr());
        if (longOrNull != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }

    public C20898616jV(InterfaceC1636450sZs revRoomDataService, InterfaceC20901816k1 linkFakeGlobalService, C20883716h6 c20883716h6) {
        Intrinsics.checkNotNullParameter(revRoomDataService, "revRoomDataService");
        Intrinsics.checkNotNullParameter(linkFakeGlobalService, "linkFakeGlobalService");
        this.a = revRoomDataService;
        this.b = linkFakeGlobalService;
        LIZ();
        this.c = new C20869916es(linkFakeGlobalService, this);
        this.d = new C20905716ke(LIZ(), linkFakeGlobalService, c20883716h6);
        LIZ();
        this.e = new C20898416jT(linkFakeGlobalService, this);
        LIZ();
        this.f = new C20897916jO(linkFakeGlobalService, this);
    }
}
