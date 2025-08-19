package X;

import com.bytedance.jedi.arch.ext.list.Payload;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HNw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361091HNw extends Payload {
    public final String LIZ;
    public final ISearchBusinessModel LIZIZ;

    public C2361091HNw() {
        this(0);
    }

    public /* synthetic */ C2361091HNw(int i) {
        this("", true, 0, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2361091HNw(String searchId, boolean z, int i, ISearchBusinessModel iSearchBusinessModel) {
        super(z, i);
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        this.LIZ = searchId;
        this.LIZIZ = iSearchBusinessModel;
    }
}
