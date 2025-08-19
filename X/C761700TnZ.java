package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TnZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761700TnZ extends C0T5U {
    public final InterfaceC761720Tnb LIZLLL;

    @Override // X.C0T5U
    public final void LJFF(C0T4Y fields, Object nodeTag, C0T42 args) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(args, "args");
    }

    @Override // X.C0T5U
    public final void LJI(C0T4Y fields, Object nodeTag, Object obj, int i) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C761700TnZ(InterfaceC761720Tnb commonParams) {
        super((Object) null, 3);
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        this.LIZLLL = commonParams;
    }

    @Override // X.C0T5U
    public final void LIZ(C0T4Y fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        C745550T6g.LIZ(fields, "sticker_id", this.LIZLLL.ne());
        C745550T6g.LIZ(fields, "music_id", this.LIZLLL.LIZ());
        C745550T6g.LIZ(fields, "jump_id", this.LIZLLL.LJFF());
        C745550T6g.LIZ(fields, "creation_id", this.LIZLLL.LIZLLL());
        C745550T6g.LIZ(fields, "enter_from", this.LIZLLL.LJI());
        C745550T6g.LIZ(fields, "content_source", this.LIZLLL.LIZIZ());
        C745550T6g.LIZ(fields, "content_type", this.LIZLLL.contentType());
        C745550T6g.LIZ(fields, "pre_net_name", this.LIZLLL.LJ());
        C745550T6g.LIZ(fields, "pre_net_code", this.LIZLLL.LIZJ());
        C745550T6g.LIZ(fields, "is_cold_boot", this.LIZLLL.isColdBoot());
        C745550T6g.LIZ(fields, "is_draft", this.LIZLLL.isDraft());
    }
}
