package X;

import android.view.ViewGroup;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a19, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923000a19 {
    public final ViewGroup LIZ;
    public final SmartImageView LIZIZ;
    public final DuxTextView LIZJ;
    public final DuxTextView LIZLLL;
    public final DuxTextView LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C923000a19) {
            return CheckNpe.checkEqual(((C923000a19) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GoldTaskPlatformExtendAreaView$OneLineStyleViews:%s,%s,%s,%s,%s", LIZ());
    }

    public C923000a19(ViewGroup contentRoot, SmartImageView preIcon, DuxTextView mainText, DuxTextView divider, DuxTextView subText) {
        Intrinsics.checkNotNullParameter(contentRoot, "contentRoot");
        Intrinsics.checkNotNullParameter(preIcon, "preIcon");
        Intrinsics.checkNotNullParameter(mainText, "mainText");
        Intrinsics.checkNotNullParameter(divider, "divider");
        Intrinsics.checkNotNullParameter(subText, "subText");
        this.LIZ = contentRoot;
        this.LIZIZ = preIcon;
        this.LIZJ = mainText;
        this.LIZLLL = divider;
        this.LJ = subText;
    }
}
