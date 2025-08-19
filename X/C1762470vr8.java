package X;

import com.ss.android.ugc.asve.recorder.effect.composer.ComposerInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vr8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762470vr8 implements InterfaceC1773750w9K {
    public final InterfaceC1762070vqU LIZ;
    public final ArrayList<C1762480vr9> LIZIZ;
    public final ArrayList<C1762480vr9> LIZJ;

    @Override // X.InterfaceC1773750w9K
    public final C1762470vr8 LIZJ() {
        this.LIZIZ.add(new C1762480vr9());
        return this;
    }

    @Override // X.InterfaceC1773750w9K
    public final void commit() {
        this.LIZ.LJJII(this);
        this.LIZIZ.clear();
        this.LIZJ.clear();
    }

    public C1762470vr8(InterfaceC1762070vqU composerService) {
        Intrinsics.checkNotNullParameter(composerService, "composerService");
        this.LIZ = composerService;
        this.LIZIZ = new ArrayList<>();
        this.LIZJ = new ArrayList<>();
    }

    public final C1762470vr8 LIZLLL(List paths) {
        Intrinsics.checkNotNullParameter(paths, "paths");
        Iterator it = paths.iterator();
        while (it.hasNext()) {
            ComposerInfo composerInfo = (ComposerInfo) it.next();
            String path = composerInfo.a;
            String extra = composerInfo.getExtra();
            Intrinsics.checkNotNullParameter(path, "path");
            Intrinsics.checkNotNullParameter(extra, "extra");
            this.LIZIZ.add(new C1762480vr9(path, extra));
        }
        return this;
    }

    @Override // X.InterfaceC1773750w9K
    public final C1762470vr8 LIZ(String path, float f, String featureTag) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(featureTag, "featureTag");
        this.LIZJ.add(new C1762480vr9(path, featureTag, f));
        return this;
    }

    @Override // X.InterfaceC1773750w9K
    public final C1762470vr8 LIZIZ(float f, int i, String path, String featureTag) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(featureTag, "featureTag");
        this.LIZJ.add(new C1762480vr9(i, path, featureTag, f));
        return this;
    }
}
