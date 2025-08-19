package X;

import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishCallback;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T75, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T75 extends C0T6T {
    public final PublishCallback LJ;
    public final Object LJFF;
    public C0T50 LJI;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0T75(Object netTag, PublishCallback callback) {
        super(null, netTag, 2);
        Intrinsics.checkNotNullParameter(netTag, "netTag");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJ = callback;
        this.LJFF = netTag;
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof C0T50) {
                if (next != null) {
                    this.LJI = (C0T50) next;
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishModelContainer");
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
        PublishCallback publishCallback = this.LJ;
        String strValueOf = String.valueOf(error.getCode());
        String string = this.LJFF.toString();
        Throwable t2 = error.getT();
        C753890Tay c753890Tay = UploadException.Companion;
        int code = error.getCode();
        c753890Tay.getClass();
        C520050KKy c520050KKy = new C520050KKy(new C0LC6(strValueOf, string, "", t2, ArraysKt___ArraysKt.contains(UploadException.USER_NETWORK_BAD_CODES, Integer.valueOf(code))));
        C0T50 c0t50 = this.LJI;
        if (c0t50 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
            c0t50 = null;
        }
        publishCallback.onFinish(c520050KKy, c0t50.LIZ);
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.wave.core.Args");
        Iterator<T> it = ((C0T42) obj).LIZ.iterator();
        while (true) {
            C0T50 c0t50 = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof CreateBaseAwemeResponse) {
                if (next != null) {
                    PublishCallback publishCallback = this.LJ;
                    C502410JgK c502410JgK = new C502410JgK((CreateBaseAwemeResponse) next);
                    C0T50 c0t502 = this.LJI;
                    if (c0t502 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("publishModelContainer");
                    } else {
                        c0t50 = c0t502;
                    }
                    publishCallback.onFinish(c502410JgK, c0t50.LIZ);
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.CreateBaseAwemeResponse");
    }
}
