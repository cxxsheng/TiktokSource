package X;

import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.unreadsessions.model.FilteredSessionDataModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1836180xm1 extends NewSessionListAdapter {
    public final InterfaceC1838070xp4 F;
    public final Function1<AbstractC1859050yMu, Unit> G;

    public void LLLLZLLLI(AbstractC1859050yMu session) {
        Intrinsics.checkNotNullParameter(session, "session");
        if (session.LJIIIIZZ() == null) {
            session.LJJJIL(new HashMap<>());
        }
        HashMap<String, String> mapLJIIIIZZ = session.LJIIIIZZ();
        if (mapLJIIIIZZ != null) {
            mapLJIIIIZZ.put("enter_method", "chat_manage");
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter
    public C1859030yMs LLLLZIL(View view, C0B7U callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return new C1838050xp2(view, callback, this.F);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1836180xm1(LifecycleOwner lifecycleOwner, FilteredSessionDataModel sessionManageDataProvider, Function1 function1) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(sessionManageDataProvider, "sessionManageDataProvider");
        this.F = sessionManageDataProvider;
        this.G = function1;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.newstyle.adapter.NewSessionListAdapter, X.C0B7U
    public final void LLILII(int i, int i2, Context context, AbstractC1859050yMu session) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        LLLLZLLLI(session);
        if (i2 != 0) {
            super.LLILII(i, i2, context, session);
        }
    }
}
