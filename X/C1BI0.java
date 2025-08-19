package X;

import android.content.Context;
import android.util.Size;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BI0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BI0 extends ViewModel {
    public static final /* synthetic */ int i = 0;
    public final MutableLiveData<C1682640tmN> a = new MutableLiveData<>();
    public final MutableLiveData<C1682660tmP> b = new MutableLiveData<>();
    public final MutableLiveData<C1682640tmN> c = new MutableLiveData<>();
    public final NextLiveData<C0MFC> d = new NextLiveData<>();
    public final MutableLiveData<Boolean> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<C2206681BHz> g = new MutableLiveData<>();
    public final MutableLiveData<Size> h = new MutableLiveData<>();

    public final void Yk1(Context context) {
        View tabView;
        Intrinsics.checkNotNullParameter(context, "context");
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null && (tabView = bottomTabAbility.getTabView("homepage_home")) != null && tabView.getWidth() > 0 && 1 != 0) {
            this.d.setValue(new C0MFC(null, new int[]{1, 1, (tabView.getRight() - tabView.getLeft()) / 2, ScreenUtils.getScreenHeight(context) - tabView.getHeight()}));
        }
    }
}
