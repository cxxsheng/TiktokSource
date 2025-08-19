package X;

import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C745050T4i extends C0T5U {
    public C745140T4r LIZLLL;
    public PublishModel LJ;

    @Override // X.C0T5U
    public final void LIZLLL(C0T4Y fields, Object nodeTag, WaveException error) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.C0T5U
    public final void LJI(C0T4Y fields, Object nodeTag, Object obj, int i) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
    }

    public C745050T4i(Object obj) {
        super(obj, 2);
    }

    @Override // X.C0T5U
    public final void LIZ(C0T4Y fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        C745140T4r c745140T4r = this.LIZLLL;
        PublishModel publishModel = null;
        if (c745140T4r == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishId");
            c745140T4r = null;
        }
        fields.LIZLLL("publish_id", c745140T4r.LIZ);
        PublishModel publishModel2 = this.LJ;
        if (publishModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishModel");
        } else {
            publishModel = publishModel2;
        }
        fields.LIZLLL("creation_id", publishModel.getCreationId());
    }

    @Override // X.C0T5U
    public final void LJFF(C0T4Y fields, Object nodeTag, C0T42 args) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof PublishModel) {
                if (next != null) {
                    this.LJ = (PublishModel) next;
                    Iterator<T> it2 = args.LIZ.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (next2 instanceof C745140T4r) {
                            if (next2 != null) {
                                this.LIZLLL = (C745140T4r) next2;
                                return;
                            }
                        }
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.wavepublish.PublishId");
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
    }
}
