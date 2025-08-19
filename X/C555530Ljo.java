package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ljo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555530Ljo extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int b = 0;
    public final GroupSessionInfo a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C555530Ljo(View view, GroupSessionInfo session) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(session, "session");
        this.a = session;
    }
}
