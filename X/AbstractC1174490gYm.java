package X;

import android.content.res.Configuration;
import androidx.lifecycle.ViewModel;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.search.common.ambient.property.ECPropertyManager;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1174490gYm<T> extends ViewModel implements C0YHP, InterfaceC901630ZIo {
    public ECPropertyManager a;
    public String b;
    public String c;
    public InterfaceC1174560gYt d;
    public final Set<InterfaceC1177850geC> e;

    public InterfaceC1174500gYn Yk1() {
        return null;
    }

    public abstract void Zk1();

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
    }

    public AbstractC1174490gYm() {
        UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        C0YHO.d.LIZ(this);
        this.e = new LinkedHashSet();
    }

    @Override // X.InterfaceC901630ZIo
    public final void Mq(float f) {
        InterfaceC1174500gYn interfaceC1174500gYnYk1 = Yk1();
        if (interfaceC1174500gYnYk1 != null) {
            interfaceC1174500gYnYk1.LIZ(f);
        }
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C0YHO.d.getClass();
        Zk1();
    }
}
