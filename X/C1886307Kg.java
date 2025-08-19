package X;

import android.net.Uri;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.TabType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Kg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1886307Kg extends C1886207Kf {
    public final Uri LIZLLL;
    public final boolean LJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1886307Kg(long j, String title, Uri uri, boolean z) {
        super(TabType.IS_WEB_TAB, j, title);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZLLL = uri;
        this.LJ = z;
    }
}
