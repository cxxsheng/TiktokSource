package X;

import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FE6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FE6 implements C0LU6<IMMember> {
    public final String LIZ;
    public final List<IMMember> LIZIZ;

    @Override // X.C0LU6
    public final void onInit() {
    }

    @Override // X.C0LU6
    public final void onRelease() {
    }

    @Override // X.C0LU6
    public final Unit LIZIZ() {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Unit LIZJ() {
        return Unit.INSTANCE;
    }

    public C0FE6(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        this.LIZIZ = new ArrayList();
    }

    @Override // X.C0LU6
    public final Object LIZLLL(List list, Continuation continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LU6
    public final Object LJ(String str, List<? extends IMMember> list, Continuation<? super C0LUF<IMMember>> continuation) {
        List listLJFF = C1839270xr0.LIZIZ.LJFF(str, this.LIZIZ, true);
        if (!(listLJFF instanceof List)) {
            listLJFF = null;
        }
        if (listLJFF == null) {
            listLJFF = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C0LUF(str, listLJFF, false, 0L);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[LOOP:0: B:16:0x0056->B:18:0x005c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0137  */
    @Override // X.C0LU6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJFF(int r12, long r13, kotlin.coroutines.Continuation r15) {
        /*
            Method dump skipped, instructions count: 390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0FE6.LJFF(int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // X.C0LU6
    public final Object LIZ(int i, String str, long j, Continuation continuation) {
        List listLJFF = C1839270xr0.LIZIZ.LJFF(str, this.LIZIZ, true);
        if (!(listLJFF instanceof List)) {
            listLJFF = null;
        }
        if (listLJFF == null) {
            listLJFF = CollectionsKt__CollectionsKt.emptyList();
        }
        return new C0LUF(str, listLJFF, false, 0L);
    }
}
