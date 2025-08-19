package X;

import android.view.View;
import com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.controllers.ButtonControllerPriority;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.196a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC215261196a {
    public final C146D a;
    public final C196U b;
    public final InterfaceC215275196o c;
    public final Aweme d;
    public final View e;

    public void LJ() {
    }

    public void LJFF() {
    }

    public void LJI() {
    }

    public void LJII() {
    }

    public void LJIIIIZZ(InterfaceC951730alU interfaceC951730alU) {
    }

    public void LIZJ() {
        LJII();
    }

    public void LIZLLL() {
        LJI();
    }

    public int LIZ() {
        return ButtonControllerPriority.AFTER_SECONDS_CHANGE_PRIORITY.getValue();
    }

    public List<View> LIZIZ() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public AbstractC215261196a(C146D provider, C196U buttonData, InterfaceC215275196o nativeButtonComponentView) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        this.a = provider;
        this.b = buttonData;
        this.c = nativeButtonComponentView;
        this.d = buttonData.LIZ();
        this.e = nativeButtonComponentView.getContainerView();
    }
}
