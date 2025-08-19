package X;

import android.text.TextUtils;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.model.HotSearchAwemeListModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YDS, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YDS extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public String a = "";
    public HotSearchAwemeListModel b;

    public final HotSearchAwemeListModel Yk1(String hotWord) {
        Intrinsics.checkNotNullParameter(hotWord, "hotWord");
        if (!TextUtils.equals(this.a, hotWord)) {
            this.a = hotWord;
            this.b = null;
        }
        HotSearchAwemeListModel hotSearchAwemeListModel = this.b;
        if (hotSearchAwemeListModel == null) {
            hotSearchAwemeListModel = new HotSearchAwemeListModel();
        }
        this.b = hotSearchAwemeListModel;
        return hotSearchAwemeListModel;
    }
}
