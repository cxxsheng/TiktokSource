package X;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment;
import kotlinx.coroutines.flow.MutableStateFlow;

/* renamed from: X.1B1H, reason: invalid class name */
/* loaded from: classes42.dex */
public interface C1B1H {
    MutableStateFlow LIZ();

    Context getContext();

    PlayletCinemaFragment getFragment();

    String getFrom();

    LifecycleOwner getLifecycleOwner();

    String getPageName();

    String getPreviousPage();

    C1B1A getViewModel();
}
