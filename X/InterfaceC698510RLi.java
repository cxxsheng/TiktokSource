package X;

import android.app.Activity;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.services.external.ScanHistory;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* renamed from: X.0RLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC698510RLi {
    Observable<List<ScanHistory>> LIZ();

    Observable<Unit> LIZIZ(List<String> list);

    Class<? extends FragmentActivity> LIZJ();

    void LIZLLL(Activity activity, String str, String str2, String str3, List<ScanResultCrop> list, ShortVideoContext shortVideoContext, boolean z);

    boolean LJ();

    Observable<ArrayList<?>> LJFF(FragmentActivity fragmentActivity, String str, String str2, String str3, Bitmap bitmap, boolean z);

    void LJI(FragmentActivity fragmentActivity, Object obj, String str, String str2);

    Observable<Unit> LJII(FragmentActivity fragmentActivity, String str, String str2, String str3, Bitmap bitmap, boolean z);

    boolean isEnable();
}
