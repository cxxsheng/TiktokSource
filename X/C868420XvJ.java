package X;

import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XvJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C868420XvJ extends ScrollStateObserver implements InterfaceC868680Xvj {
    public final ViewOnAttachStateChangeListenerC868360XvD j;

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
    public final void LJ() {
        this.j.W3();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final int LJIIJJI() {
        return this.j.V2();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJ() {
        this.j.B3();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJI() {
        this.j.getClass();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJ() {
        this.j.C3();
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final View LJIILIIL() {
        View view = this.j.itemView;
        if (view != null) {
            return C0YN2.LIZ(view);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final Rect getLocation() {
        Rect location = this.j.getLocation();
        Intrinsics.checkNotNullExpressionValue(location, "getLocation(...)");
        return location;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final String LJIIL() {
        Aweme aweme;
        String strA3 = this.j.a3();
        Intrinsics.checkNotNullExpressionValue(strA3, "getName(...)");
        if (TextUtils.isEmpty(strA3) && (aweme = this.j.b) != null) {
            Intrinsics.checkNotNull(aweme);
            if (aweme.getAuthor() != null) {
                Aweme aweme2 = this.j.b;
                Intrinsics.checkNotNull(aweme2);
                User author = aweme2.getAuthor();
                Intrinsics.checkNotNull(author);
                return UserNameUtils.LIZIZ(author, "");
            }
            return strA3;
        }
        return strA3;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJIJJLI(int i) {
        this.j.D3(i);
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJI(int i) {
        this.j.F3(i);
    }

    public C868420XvJ(ViewOnAttachStateChangeListenerC868360XvD holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.j = holder;
    }

    @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
    public final void LJJIIJ(int i) {
        super.LJJIIJ(i);
        this.j.P3(i);
    }
}
