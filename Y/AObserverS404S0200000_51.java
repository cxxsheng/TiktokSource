package Y;

import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragment;
import com.ss.android.ugc.aweme.profile.ui.ProfileEditNicknameFragmentV2;
import java.util.List;

/* loaded from: classes48.dex */
public class AObserverS404S0200000_51 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onChanged$0(AObserverS404S0200000_51 aObserverS404S0200000_51, Object obj) {
        ((ProfileEditNicknameFragment) aObserverS404S0200000_51.l0).lambda$initNameListView$11((List) aObserverS404S0200000_51.l1, (String) obj);
    }

    public static final void onChanged$1(AObserverS404S0200000_51 aObserverS404S0200000_51, Object obj) {
        ((ProfileEditNicknameFragmentV2) aObserverS404S0200000_51.l0).lambda$initNameListView$7((List) aObserverS404S0200000_51.l1, (String) obj);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public AObserverS404S0200000_51(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
