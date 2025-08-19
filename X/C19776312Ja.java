package X;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.mime.TypedInput;

/* renamed from: X.12Ja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19776312Ja implements InterfaceC19776912Jg<C19776412Jb> {
    public final Call<TypedInput> LIZ;
    public final boolean LIZIZ;

    @Override // X.InterfaceC19776912Jg
    public final void cancel() {
        Call<TypedInput> call = this.LIZ;
        if (call != null) {
            call.cancel();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0097 A[Catch: Exception -> 0x00d9, TryCatch #0 {Exception -> 0x00d9, blocks: (B:3:0x0002, B:5:0x0007, B:7:0x000d, B:9:0x0015, B:15:0x002c, B:17:0x0030, B:37:0x0071, B:39:0x0077, B:40:0x008c, B:41:0x0090, B:43:0x0097, B:44:0x009b, B:46:0x00a1, B:47:0x00b8, B:49:0x00d2, B:18:0x0036, B:20:0x003a, B:21:0x0042, B:23:0x004d, B:24:0x0051, B:26:0x0058, B:27:0x005d, B:11:0x001e, B:13:0x0024), top: B:61:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2 A[Catch: Exception -> 0x00d9, TryCatch #0 {Exception -> 0x00d9, blocks: (B:3:0x0002, B:5:0x0007, B:7:0x000d, B:9:0x0015, B:15:0x002c, B:17:0x0030, B:37:0x0071, B:39:0x0077, B:40:0x008c, B:41:0x0090, B:43:0x0097, B:44:0x009b, B:46:0x00a1, B:47:0x00b8, B:49:0x00d2, B:18:0x0036, B:20:0x003a, B:21:0x0042, B:23:0x004d, B:24:0x0051, B:26:0x0058, B:27:0x005d, B:11:0x001e, B:13:0x0024), top: B:61:0x0002 }] */
    @Override // X.InterfaceC19776912Jg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C19776412Jb execute() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19776312Ja.execute():X.12Jb");
    }

    public C19776312Ja(Call<TypedInput> call, boolean z) {
        this.LIZ = call;
        this.LIZIZ = z;
    }
}
