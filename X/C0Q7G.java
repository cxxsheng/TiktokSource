package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;

/* renamed from: X.0Q7G, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0Q7G extends C0Q7B {
    public static final C0Q7J LIZIZ = C0Q7J.LIZ;

    void LIZIZ();

    void LIZLLL(Observer<ArrayList<IVoiceLiveTheme>> observer, int i);

    IVoiceLiveTheme LJI(int i);

    void LJIIJ(long j, String str, String str2, IThemeShowArea iThemeShowArea, int i);

    void LJIIL(FragmentActivity fragmentActivity, long j, String str, IThemeShowArea iThemeShowArea, int i, C0QAJ c0qaj);
}
