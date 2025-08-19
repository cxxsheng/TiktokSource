package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19OK, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19OK implements QModel {
    public final int a;
    public final C19OR b;
    public final Function0<Aweme> c;
    public String d;
    public String e;
    public String f;
    public boolean g;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C19OK(int i, C19OR eventDelegate, Function0<? extends Aweme> currentAwemeProvider) {
        Intrinsics.checkNotNullParameter(eventDelegate, "eventDelegate");
        Intrinsics.checkNotNullParameter(currentAwemeProvider, "currentAwemeProvider");
        this.a = i;
        this.b = eventDelegate;
        this.c = currentAwemeProvider;
    }
}
