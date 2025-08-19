package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.album.performance.MediaRecycledViewPoolViewModel;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Ggg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426190Ggg {
    @JvmStatic
    public static RecyclerView.RecycledViewPool LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (RecyclerView.RecycledViewPool) ((MediaRecycledViewPoolViewModel) ViewModelProviders.of(fragmentActivity).get(MediaRecycledViewPoolViewModel.class)).a.getValue();
        }
        return null;
    }
}
