package androidx.core.app;

import X.C1C9W;
import X.C2229951C9m;
import android.app.RemoteInput;
import android.os.Build;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes43.dex */
public final class RemoteInput {
    public final String LIZ;
    public final CharSequence LIZIZ;
    public final CharSequence[] LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final Bundle LJFF;
    public final Set<String> LJI;

    public static android.app.RemoteInput LIZ(RemoteInput remoteInput) {
        Set<String> set;
        RemoteInput.Builder builderAddExtras = new RemoteInput.Builder(remoteInput.LIZ).setLabel(remoteInput.LIZIZ).setChoices(remoteInput.LIZJ).setAllowFreeFormInput(remoteInput.LIZLLL).addExtras(remoteInput.LJFF);
        if (Build.VERSION.SDK_INT >= 26 && (set = remoteInput.LJI) != null) {
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                C1C9W.LIZLLL(builderAddExtras, it.next(), true);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            C2229951C9m.LIZIZ(builderAddExtras, remoteInput.LJ);
        }
        return builderAddExtras.build();
    }

    public RemoteInput(String str, CharSequence charSequence, CharSequence[] charSequenceArr, boolean z, int i, Bundle bundle, Set<String> set) {
        this.LIZ = str;
        this.LIZIZ = charSequence;
        this.LIZJ = charSequenceArr;
        this.LIZLLL = z;
        this.LJ = i;
        this.LJFF = bundle;
        this.LJI = set;
        if (i == 2 && !z) {
            throw new IllegalArgumentException("setEditChoicesBeforeSending requires setAllowFreeFormInput");
        }
    }
}
