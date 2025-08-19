package X;

import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.helper.ambient.PropertyHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gbj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1176320gbj {
    public final ImageView LIZ;
    public final MultiColumnViewModel LIZIZ;
    public final Drawable LIZJ;
    public final Drawable LIZLLL;
    public final C1176330gbk LJ;
    public final C1176340gbl LJFF;

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0gbl] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0gbk] */
    public C1176320gbj(ImageView multiColumnIcon, int i, MultiColumnViewModel multiColumnViewModel) {
        Intrinsics.checkNotNullParameter(multiColumnIcon, "multiColumnIcon");
        this.LIZ = multiColumnIcon;
        this.LIZIZ = multiColumnViewModel;
        Drawable drawable = ContextCompat.getDrawable(multiColumnIcon.getContext(), i);
        Drawable drawableLIZLLL = C1170870gSw.LIZLLL(multiColumnIcon.getContext(), i);
        if (drawableLIZLLL != null) {
            this.LIZLLL = drawableLIZLLL;
        }
        Drawable drawable2 = ContextCompat.getDrawable(multiColumnIcon.getContext(), R.drawable.__res_0x7f0856c7);
        Drawable drawableLIZLLL2 = C1170870gSw.LIZLLL(multiColumnIcon.getContext(), R.drawable.__res_0x7f0856c7);
        if (drawableLIZLLL2 != null) {
            this.LIZJ = drawableLIZLLL2;
        }
        final C963420b4L c963420b4L = new C963420b4L(drawable2);
        final C963420b4L c963420b4L2 = new C963420b4L(this.LIZJ);
        this.LJ = new PropertyHolder<C963420b4L>(c963420b4L, c963420b4L2) { // from class: X.0gbk
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(C963420b4L c963420b4L3) {
                NextLiveData<Integer> nextLiveData;
                Integer value;
                C963420b4L property = c963420b4L3;
                Intrinsics.checkNotNullParameter(property, "property");
                MultiColumnViewModel multiColumnViewModel2 = this.LJII.LIZIZ;
                if (multiColumnViewModel2 != null && (nextLiveData = multiColumnViewModel2.b) != null && (value = nextLiveData.getValue()) != null && value.intValue() != 1) {
                    return;
                }
                this.LJII.LIZ.setImageDrawable(property.LIZ);
            }
        };
        final C963420b4L c963420b4L3 = new C963420b4L(drawable);
        final C963420b4L c963420b4L4 = new C963420b4L(this.LIZLLL);
        this.LJFF = new PropertyHolder<C963420b4L>(c963420b4L3, c963420b4L4) { // from class: X.0gbl
            @Override // com.ss.android.ugc.aweme.helper.ambient.PropertyHolder
            public final void LJIIIIZZ(C963420b4L c963420b4L5) {
                NextLiveData<Integer> nextLiveData;
                Integer value;
                C963420b4L property = c963420b4L5;
                Intrinsics.checkNotNullParameter(property, "property");
                MultiColumnViewModel multiColumnViewModel2 = this.LJII.LIZIZ;
                if (multiColumnViewModel2 != null && (nextLiveData = multiColumnViewModel2.b) != null && (value = nextLiveData.getValue()) != null && value.intValue() == 2) {
                    this.LJII.LIZ.setImageDrawable(property.LIZ);
                }
            }
        };
    }
}
