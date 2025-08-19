package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* renamed from: X.0vPL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745240vPL extends ViewModel {
    public static final /* synthetic */ int h = 0;
    public int a;
    public boolean b;
    public final List<IMContact> c;
    public final Set<String> d;
    public volatile boolean e;
    public boolean f;
    public String g;

    public C1745240vPL() {
        new MutableLiveData();
        this.c = new ArrayList();
        this.d = new LinkedHashSet();
        this.g = "";
    }
}
